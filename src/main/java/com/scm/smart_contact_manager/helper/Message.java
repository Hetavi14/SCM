package com.scm.smart_contact_manager.helper;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Message {


    public String content;
    @Builder.Default
    public MessageType type=MessageType.blue;
}
