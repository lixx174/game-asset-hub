package com.qinghaotech.application.service;

import com.qinghaotech.ApplicationConfiguration;
import com.qinghaotech.application.converter.QRCodeConverter;
import com.qinghaotech.application.model.command.CreateQRCodeCommand;
import com.qinghaotech.application.model.dto.QRCodeDto;
import com.qinghaotech.domain.QRCodeGenerator;
import com.qinghaotech.domain.UrlQRCodeContent;
import com.qinghaotech.domain.primitive.QRCode;
import com.qinghaotech.domain.primitive.Size2D;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

/**
 * @author Jinx
 */
@Service
@RequiredArgsConstructor
public class GameForPeaceService {

    private final QRCodeGenerator qrCodeGenerator;
    private final QRCodeConverter qrCodeConverter;
    private final ApplicationConfiguration configuration;


    public QRCodeDto createQRCode(CreateQRCodeCommand command) {
        UrlQRCodeContent content = new UrlQRCodeContent(configuration.getGameForPeace().getAuthorizeEndpoint());
        Size2D size2D = new Size2D(command.getWidth(), command.getHeight());

        QRCode qrCode = qrCodeGenerator.create(content, size2D);
        return qrCodeConverter.convert(qrCode);
    }

    public void authorize() {

        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.currentRequestAttributes()).getRequest();
        System.out.println(request);

    }
}
