package com.mycompany.myfirstapp.service.interfaces.impl;

import com.mycompany.myfirstapp.service.interfaces.AddService;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.health.actuate.endpoint.HealthEndpoint;
import org.springframework.stereotype.Component;

import java.util.Random;

@Component
@RequiredArgsConstructor
public class AddServiceImpl implements AddService {

    private static final Logger logger = LoggerFactory.getLogger(AddServiceImpl.class);

    // read server.port from property file ans asign to serverport variable
    @Value("${server.port}")
    private String serverPort;

    private final Random random;
    private final HealthEndpoint healthEndpoint;

    @Override
    public int add(int val1, int val2) {
        logger.info("AddServiceImpl.add() reference this :{}", this);
        logger.info("AddserviceImpl.add() serverPort:{}", serverPort);

        int result = val1 + val2 + random.nextInt(100);
        logger.info("AddServiceImpl.add() result:{}", result);
        return result;
    }
    @PostConstruct
    public void init(){
        logger.info("AddServiceImpl.init() called this:{}", this);
        logger.info("AddServiceImpl.init() serverPort:{}", serverPort);
        logger.info("AddServiceImpl.init() random:{}", random);
    }

}
