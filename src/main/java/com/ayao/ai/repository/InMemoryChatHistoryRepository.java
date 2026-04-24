package com.ayao.ai.repository;

import org.springframework.stereotype.Component;

import java.util.*;

@Component
public class InMemoryChatHistoryRepository implements ChatHistoryRepository {

    private final Map<String, List<String>> chatHistory = new HashMap<>();

    @Override
    public void save(String type, String chatId) {
//        if(!chatHistory.containsKey(type)){
//            chatHistory.put(type, new ArrayList<>());
//        }
//        List<String> chatIds = chatHistory.get(type);
        List<String> chatIds = chatHistory.computeIfAbsent(type, k -> new ArrayList<>());

        if (chatIds.contains(chatId)) {
            return; // 已存在，无需重复添加
        }
        chatIds.add(chatId);
        //chatHistory.computeIfAbsent(type, k -> new ArrayList<>()).add(chatId);
    }

    @Override
    public List<String> getChatIds(String type) {

//        List<String> chatIds = chatHistory.get(type);
//        return chatIds != null ? chatIds : Collections.emptyList();
        return chatHistory.getOrDefault(type, Collections.emptyList());  //list.of()不可变集合，老师用的这个

    }
}
