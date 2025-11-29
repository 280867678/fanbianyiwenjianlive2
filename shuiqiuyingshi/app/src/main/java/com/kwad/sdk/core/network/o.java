package com.kwad.sdk.core.network;

import android.text.TextUtils;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes6.dex */
public class o {

    /* renamed from: a  reason: collision with root package name */
    private static volatile o f3351a;

    /* renamed from: b  reason: collision with root package name */
    private final Map<String, String> f3352b = new ConcurrentHashMap();

    private o() {
    }

    public static o a() {
        if (f3351a == null) {
            synchronized (o.class) {
                if (f3351a == null) {
                    f3351a = new o();
                }
            }
        }
        return f3351a;
    }

    public final String a(String str) {
        return this.f3352b.get(str);
    }

    public final void a(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        this.f3352b.put(str, str2);
    }
}
