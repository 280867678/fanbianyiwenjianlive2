package com.amazonaws;

import com.amazonaws.internal.config.InternalConfig.Factory;

enum ServiceNameFactory {
    ;

    static String getServiceName(String str) {
        str = Factory.getInternalConfig().getHttpClientConfig(str);
        if (str == null) {
            return null;
        }
        return str.getServiceName();
    }
}
