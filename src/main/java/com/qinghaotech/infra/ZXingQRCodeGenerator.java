package com.qinghaotech.infra;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.qinghaotech.domain.QRCodeContent;
import com.qinghaotech.domain.QRCodeGenerator;
import com.qinghaotech.domain.primitive.QRCode;
import com.qinghaotech.domain.primitive.Size2D;
import lombok.SneakyThrows;
import org.springframework.stereotype.Component;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.Map;

/**
 * @author Jinx
 */
@Component
public class ZXingQRCodeGenerator implements QRCodeGenerator {

    public static final String IMAGE_SUFFIX = "png";

    @Override
    @SneakyThrows
    public QRCode create(QRCodeContent content, Size2D size2D) {
        BufferedImage image = generateQRCodeImage(content, size2D);

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        ImageIO.write(image, IMAGE_SUFFIX, out);

        String encodeString = Base64.getEncoder().encodeToString(out.toByteArray());

        return new QRCode(encodeString);
    }

    @SneakyThrows
    private BufferedImage generateQRCodeImage(QRCodeContent content, Size2D size2D) {
        Map<EncodeHintType, ?> hints = Map.of(
                // 编码
                EncodeHintType.CHARACTER_SET, StandardCharsets.UTF_8.name(),
                // 边距
                EncodeHintType.MARGIN, 1
        );

        BitMatrix bitMatrix = new MultiFormatWriter()
                .encode(content.get(), BarcodeFormat.QR_CODE, size2D.width(), size2D.height(), hints);

        return MatrixToImageWriter.toBufferedImage(bitMatrix);
    }
}
