package com.qinghaotech.application.model.command;

import lombok.Getter;
import lombok.Setter;

/**
 * @author Jinx
 */
@Getter
@Setter
public class CreateQRCodeCommand {

    /**
     * 二维码长度 高度
     */
    private int width = 400, height = 400;
}
