package com.example.spring.aop.service;


import com.example.spring.aop.aspects.LoggingDefaultAnnotation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class ShipmentService {

    @LoggingDefaultAnnotation
    public String orderPackage(Long orderId)
    {
        log.info("Order package started {}",orderId);
        try
        {
            log.info("Processing the Order");
            Thread.sleep(1000);


        } catch (InterruptedException e) {
            log.error("Error occured while processing the order",e);
        }

        return "Order has been successfully orderd"+ orderId;
    }

    @LoggingDefaultAnnotation
    public String trackPackage(Long orderId)
    {
            log.info("Track Package started {}",orderId);

            try {
                log.info("Tracking the order");
                Thread.sleep(500);

            } catch (InterruptedException e) {

                log.info("Error Occured while tracking the order",e);
            }

            return "Order has been successfully tracked"+ orderId;


    }
}
