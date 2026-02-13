package com.qinghaotech.domain.primitive;

import org.springframework.util.Assert;

/**
 * @author Jinx
 */
public record Size2D(int width, int height) {

    public Size2D {
        Assert.isTrue(width > 0 && height > 0, "尺寸必须为正数");
    }
}
