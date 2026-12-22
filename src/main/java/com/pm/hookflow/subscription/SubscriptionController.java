package com.pm.hookflow.subscription;

import com.pm.hookflow.subscription.dto.SubscriptionRequest;
import com.pm.hookflow.subscription.dto.SubscriptionResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/endpoints/{endpointId}/subscriptions")
@SecurityRequirement(name = "bearerAuth")
public class SubscriptionController {

    private final SubscriptionService subscriptionService;
    public SubscriptionController(SubscriptionService subscriptionService) {
        this.subscriptionService = subscriptionService;
    }

    @PostMapping
    public SubscriptionResponse subscribe(@RequestBody @Valid SubscriptionRequest subscriptionRequest,
                              Authentication authentication, @PathVariable Long endpointId) {
        Long userId = (Long)  authentication.getPrincipal();
        return subscriptionService.createSubscription(subscriptionRequest,userId,endpointId);

    }

}
