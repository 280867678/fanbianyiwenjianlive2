package com.amazonaws;

import p067e.p068a.p073n.p074f.HttpClientConfig;
import p067e.p068a.p073n.p074f.InternalConfig;

/* loaded from: classes.dex */
public enum ServiceNameFactory {
    ;

    public static String getServiceName(String str) {
        HttpClientConfig a = InternalConfig.C3920a.m10797a().m10805a(str);
        if (a == null) {
            return null;
        }
        return a.m10807a();
    }
}
