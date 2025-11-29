package com.alipay.sdk.app;

import android.os.Bundle;
import com.alipay.sdk.util.C0986c;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class OpenAuthTask {

    /* renamed from: a */
    private static final Map<String, Callback> f911a = new ConcurrentHashMap();

    public interface Callback {
        void onResult(int i, String str, Bundle bundle);
    }

    public enum BizType {
        Invoice("20000920"),
        AccountAuth("20000067"),
        Deduct("60000157");
        
        private String appId;

        private BizType(String str) {
            this.appId = str;
        }
    }

    /* renamed from: a */
    static void m1054a(String str, int i, String str2, Bundle bundle) {
        Callback remove = f911a.remove(str);
        if (remove != null) {
            try {
                remove.onResult(i, str2, bundle);
            } catch (Throwable th) {
                C0986c.m1317a(th);
            }
        }
    }
}
