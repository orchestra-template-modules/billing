package com.sample


import ir.moke.microfox.api.http.annotation.Path
import ir.moke.orchestra.api.ModuleLogger
import ir.moke.orchestra.api.annotation.Rest

@Rest
@Path("/api/")
class BillingResources {
    private static final ModuleLogger logger = ModuleLogger.getLogger(BillingResources)

    @Path("/billing")
    static String sayHello() {
        return "Billing service called"
    }
}
