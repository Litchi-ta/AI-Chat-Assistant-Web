package com.example.demo.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

import java.util.Arrays;
import java.util.List;
import java.util.Random;

@RestController
@RequestMapping("ai")
public class AIController {
    private static final List<String> jokeList = Arrays.asList(
            "别人是笑起来很好看，你是看起来很好笑。",
            "虽然我丑，但是我想得美啊。",
            "脑子是个好东西，希望你也有。",
            "遇事不要慌，先发个朋友圈。",
            "你并非一无所有，这不还有病吗。"
    );


    @GetMapping("chat")
    public String chat(String message) {
        if ("营业时间".equals(message)) {
            return "早上9点 ～ 晚上10点";
        }

        if ("学习资料".equals(message)) {
            return "百度网盘xxx";
        }

        //2、随机的回复
        if ("笑话".equals(message)) {
            Random random = new Random();
            int index = random.nextInt(jokeList.size());
            return jokeList.get(index);
        }

        //3、真正接AI

        return "来自 Java 的响应：" + message;
    }
    private final ChatClient chatClient;

    public AIController(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    @GetMapping("/chat-ai")
    public String chatAI(String message) {
        return this.chatClient.prompt()
                .user(message)
                .call()
                .content();
    }

    @GetMapping(value = "/chat-ai-stream", produces = MediaType.TEXT_EVENT_STREAM_VALUE + ";charset=UTF-8")
    public Flux<String> chatAIStream(String prompt){
        return this.chatClient.prompt()
                .user(prompt)
                .stream()
                .content();
    }
}


