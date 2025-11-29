package com.google.firebase.crashlytics.internal.settings.network;

import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.common.AbstractSpiCall;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import com.google.firebase.crashlytics.internal.common.ResponseParser;
import com.google.firebase.crashlytics.internal.network.HttpMethod;
import com.google.firebase.crashlytics.internal.network.HttpRequest;
import com.google.firebase.crashlytics.internal.network.HttpRequestFactory;
import com.google.firebase.crashlytics.internal.network.HttpResponse;
import com.google.firebase.crashlytics.internal.settings.model.AppRequestData;
import java.io.IOException;

/* loaded from: classes2.dex */
public abstract class AbstractAppSpiCall extends AbstractSpiCall implements AppSpiCall {

    /* renamed from: f */
    public final String f27467f;

    public AbstractAppSpiCall(String str, String str2, HttpRequestFactory httpRequestFactory, HttpMethod httpMethod, String str3) {
        super(str, str2, httpRequestFactory, httpMethod);
        this.f27467f = str3;
    }

    /* renamed from: a */
    public boolean m15664a(AppRequestData appRequestData, boolean z) {
        if (z) {
            HttpRequest b = m15663b(m15665a(m16506a(), appRequestData), appRequestData);
            Logger a = Logger.m16548a();
            a.m16546a("Sending app info to " + m16503b());
            try {
                HttpResponse b2 = b.m15877b();
                int b3 = b2.m15869b();
                String str = "POST".equalsIgnoreCase(b.m15874d()) ? "Create" : "Update";
                Logger a2 = Logger.m16548a();
                a2.m16546a(str + " app request ID: " + b2.m15871a("X-REQUEST-ID"));
                Logger a3 = Logger.m16548a();
                a3.m16546a("Result was " + b3);
                return ResponseParser.m16254a(b3) == 0;
            } catch (IOException e) {
                Logger.m16548a().m16543b("HTTP request failed.", e);
                throw new RuntimeException(e);
            }
        } else {
            throw new RuntimeException("An invalid data collection token was used.");
        }
    }

    /* renamed from: b */
    public final HttpRequest m15663b(HttpRequest httpRequest, AppRequestData appRequestData) {
        HttpRequest b = httpRequest.m15876b("org_id", appRequestData.f27430a).m15876b("app[identifier]", appRequestData.f27432c).m15876b("app[name]", appRequestData.f27436g).m15876b("app[display_version]", appRequestData.f27433d).m15876b("app[build_version]", appRequestData.f27434e).m15876b("app[source]", Integer.toString(appRequestData.f27437h)).m15876b("app[minimum_sdk_version]", appRequestData.f27438i).m15876b("app[built_sdk_version]", appRequestData.f27439j);
        if (!CommonUtils.m16466b(appRequestData.f27435f)) {
            b.m15876b("app[instance_identifier]", appRequestData.f27435f);
        }
        return b;
    }

    /* renamed from: a */
    public final HttpRequest m15665a(HttpRequest httpRequest, AppRequestData appRequestData) {
        return httpRequest.m15880a("X-CRASHLYTICS-ORG-ID", appRequestData.f27430a).m15880a("X-CRASHLYTICS-GOOGLE-APP-ID", appRequestData.f27431b).m15880a("X-CRASHLYTICS-API-CLIENT-TYPE", "android").m15880a("X-CRASHLYTICS-API-CLIENT-VERSION", this.f27467f);
    }
}
