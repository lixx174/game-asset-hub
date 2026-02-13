package com.qinghaotech.domain;

import com.qinghaotech.domain.primitive.QRCode;
import com.qinghaotech.domain.primitive.Size2D;

/**
 * @author Jinx
 */
public interface QRCodeGenerator {

    /**
     * 创建二维码
     *
     * @param content 二维码内容
     * @param size2D  二维尺寸
     * @return 二维码
     */
    QRCode create(QRCodeContent content, Size2D size2D);
}
