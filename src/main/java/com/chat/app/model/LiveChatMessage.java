package com.chat.app.model;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LiveChatMessage {
    private Long id;
    private String sender;
    private String content;
}
