package com.google.firebase.crashlytics.internal.common;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes2.dex */
public class UserMetadata {

    /* renamed from: a */
    public String f27052a = null;

    /* renamed from: b */
    public final ConcurrentHashMap<String, String> f27053b = new ConcurrentHashMap<>();

    @NonNull
    /* renamed from: a */
    public Map<String, String> m16235a() {
        return Collections.unmodifiableMap(this.f27053b);
    }

    @Nullable
    /* renamed from: b */
    public String m16233b() {
        return this.f27052a;
    }

    /* renamed from: a */
    public static String m16234a(String str) {
        if (str == null) {
            return str;
        }
        String trim = str.trim();
        return trim.length() > 1024 ? trim.substring(0, 1024) : trim;
    }

    /* renamed from: b */
    public void m16232b(String str) {
        this.f27052a = m16234a(str);
    }
}
