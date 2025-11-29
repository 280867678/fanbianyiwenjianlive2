package com.google.firebase.crashlytics.internal.common;

import com.google.firebase.crashlytics.internal.network.HttpMethod;
import com.google.firebase.crashlytics.internal.network.HttpRequest;
import com.google.firebase.crashlytics.internal.network.HttpRequestFactory;
import java.util.Collections;
import java.util.Map;
import java.util.regex.Pattern;

/* loaded from: classes2.dex */
public abstract class AbstractSpiCall {

    /* renamed from: a */
    public static final Pattern f26852a = Pattern.compile("http(s?)://[^\\/]+", 2);

    /* renamed from: b */
    public final String f26853b;

    /* renamed from: c */
    public final HttpRequestFactory f26854c;

    /* renamed from: d */
    public final HttpMethod f26855d;

    /* renamed from: e */
    public final String f26856e;

    public AbstractSpiCall(String str, String str2, HttpRequestFactory httpRequestFactory, HttpMethod httpMethod) {
        if (str2 == null) {
            throw new IllegalArgumentException("url must not be null.");
        } else if (httpRequestFactory != null) {
            this.f26856e = str;
            this.f26853b = m16505a(str2);
            this.f26854c = httpRequestFactory;
            this.f26855d = httpMethod;
        } else {
            throw new IllegalArgumentException("requestFactory must not be null.");
        }
    }

    /* renamed from: a */
    public HttpRequest m16506a() {
        return m16504a(Collections.emptyMap());
    }

    /* renamed from: b */
    public String m16503b() {
        return this.f26853b;
    }

    /* renamed from: a */
    public HttpRequest m16504a(Map<String, String> map) {
        HttpRequest a = this.f26854c.m15873a(this.f26855d, m16503b(), map);
        return a.m15880a("User-Agent", "Crashlytics Android SDK/" + CrashlyticsCore.m16333c()).m15880a("X-CRASHLYTICS-DEVELOPER-TOKEN", "470fa2b4ae81cd56ecbcda9735803434cec591fa");
    }

    /* renamed from: a */
    public final String m16505a(String str) {
        return !CommonUtils.m16466b(this.f26856e) ? f26852a.matcher(str).replaceFirst(this.f26856e) : str;
    }
}
