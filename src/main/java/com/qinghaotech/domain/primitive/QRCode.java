package com.qinghaotech.domain.primitive;

import org.springframework.util.Assert;

/**
 * @author Jinx
 */
public record QRCode(String data) {

    public QRCode {
        Assert.hasText(data, "非法二维码");
    }
}
