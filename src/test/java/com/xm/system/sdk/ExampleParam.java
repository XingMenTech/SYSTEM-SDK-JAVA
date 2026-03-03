package com.xm.system.sdk;

public class ExampleParam {

    public static final ConfigProperties httpConfig = ConfigProperties.builder()
//            .apiUrl("https://system.xmtest.in")
            .apiUrl("http://127.0.0.1:9100")
            .appKey("gVMpmIlA1H2bPe1s")
            .appSecret("BHwrC9nqrHCWQJPC")
            .build();

    public static final ConfigProperties grpcConfig = ConfigProperties.builder()
            .apiUrl("127.0.0.1:9101")
//            .apiUrl("system.xmtest.in:9201")
            .appKey("gVMpmIlA1H2bPe1s")
            .appSecret("BHwrC9nqrHCWQJPC")
            .build();


}
