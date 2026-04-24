package com.ayao.ai.controller;


import com.ayao.ai.constants.SessionType;
import com.ayao.ai.repository.ChatHistoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.content.Media;
import org.springframework.util.MimeType;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import reactor.core.publisher.Flux;

import java.util.List;
import java.util.Objects;

import static org.springframework.ai.chat.memory.ChatMemory.CONVERSATION_ID;

@RequiredArgsConstructor
@RestController
@RequestMapping("/ai")
public class ChatController {

//    private final ChatClient chatClient;

    private final ChatClient chatClientPro;

    private final ChatHistoryRepository chatHistoryRepository;

//    @RequestMapping(value = "/chat", produces = "text/html;charset=UTF-8")
//    public Flux<String> chat(String prompt, String chatId) {
//        //1.保存会话id
//        chatHistoryRepository.save(SessionType.CHAT.getKey(), chatId);
//
//        //2.请求模型
//        return chatClient.prompt()
//                .user(prompt)
//                .advisors(a -> a.param(CONVERSATION_ID, chatId)) // 关键：把chatId传给Advisor
//                .stream()
//                .content();
//
//    }

    @RequestMapping(value = "/chat", produces = "text/html;charset=UTF-8")
    public Flux<String> chatPro(
            @RequestParam("prompt") String prompt,
            @RequestParam("chatId") String chatId,
            @RequestParam(value = "files", required = false)List<MultipartFile> files) {
        //1.保存会话id
        chatHistoryRepository.save(SessionType.CHAT.getKey(), chatId);

        //2.请求模型
        if (files == null || files.isEmpty()) {
            // 没有附件，纯文本聊天
            return textChat(prompt, chatId);
        }else{
            // 处理附件，例如将文件内容转换为文本并添加到聊天上下文中
            return multiModalChat(prompt, chatId, files);
        }


    }

    private Flux<String> textChat(String prompt, String chatId) {
        return chatClientPro.prompt()
                .user(prompt)
                .advisors(a -> a.param(CONVERSATION_ID, chatId))
                .stream()
                .content();
    }

    private Flux<String> multiModalChat(String prompt, String chatId, List<MultipartFile> files) {
        //1.解析多模态
        List<Media> medias = files
                .stream()
                .map(file -> new Media(
                        MimeType.valueOf(Objects.requireNonNull(file.getContentType())),
                        file.getResource()))
                .toList();

        //2.请求模型
        return chatClientPro.prompt()
                .user(p -> p.text(prompt).media(medias.toArray(Media[]::new)))
                .advisors(a -> a.param(CONVERSATION_ID, chatId))
                .stream()
                .content();
    }

}
