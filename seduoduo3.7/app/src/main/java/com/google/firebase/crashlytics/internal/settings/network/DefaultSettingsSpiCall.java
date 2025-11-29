package com.google.firebase.crashlytics.internal.settings.network;

import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.common.AbstractSpiCall;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import com.google.firebase.crashlytics.internal.common.CrashlyticsCore;
import com.google.firebase.crashlytics.internal.network.HttpMethod;
import com.google.firebase.crashlytics.internal.network.HttpRequest;
import com.google.firebase.crashlytics.internal.network.HttpRequestFactory;
import com.google.firebase.crashlytics.internal.network.HttpResponse;
import com.google.firebase.crashlytics.internal.settings.model.SettingsRequest;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class DefaultSettingsSpiCall extends AbstractSpiCall implements SettingsSpiCall {

    /* renamed from: f */
    public Logger f27468f;

    public DefaultSettingsSpiCall(String str, String str2, HttpRequestFactory httpRequestFactory) {
        this(str, str2, httpRequestFactory, HttpMethod.GET, Logger.m16548a());
    }

    @Override // com.google.firebase.crashlytics.internal.settings.network.SettingsSpiCall
    /* renamed from: a */
    public JSONObject mo15656a(SettingsRequest settingsRequest, boolean z) {
        if (z) {
            try {
                Map<String, String> a = m15658a(settingsRequest);
                HttpRequest a2 = m16504a(a);
                m15661a(a2, settingsRequest);
                Logger logger = this.f27468f;
                logger.m16546a("Requesting settings from " + m16503b());
                Logger logger2 = this.f27468f;
                logger2.m16546a("Settings query params were: " + a);
                HttpResponse b = a2.m15877b();
                Logger logger3 = this.f27468f;
                logger3.m16546a("Settings request ID: " + b.m15871a("X-REQUEST-ID"));
                return m15659a(b);
            } catch (IOException e) {
                this.f27468f.m16543b("Settings request failed.", e);
                return null;
            }
        } else {
            throw new RuntimeException("An invalid data collection token was used.");
        }
    }

    /* renamed from: a */
    public boolean m15662a(int i) {
        return i == 200 || i == 201 || i == 202 || i == 203;
    }

    /* renamed from: b */
    public final JSONObject m15657b(String str) {
        try {
            return new JSONObject(str);
        } catch (Exception e) {
            Logger logger = this.f27468f;
            logger.m16545a("Failed to parse settings JSON from " + m16503b(), e);
            Logger logger2 = this.f27468f;
            logger2.m16546a("Settings response " + str);
            return null;
        }
    }

    public DefaultSettingsSpiCall(String str, String str2, HttpRequestFactory httpRequestFactory, HttpMethod httpMethod, Logger logger) {
        super(str, str2, httpRequestFactory, httpMethod);
        this.f27468f = logger;
    }

    /* renamed from: a */
    public JSONObject m15659a(HttpResponse httpResponse) {
        int b = httpResponse.m15869b();
        Logger logger = this.f27468f;
        logger.m16546a("Settings result was: " + b);
        if (m15662a(b)) {
            return m15657b(httpResponse.m15872a());
        }
        Logger logger2 = this.f27468f;
        logger2.m16544b("Failed to retrieve settings from " + m16503b());
        return null;
    }

    /* renamed from: a */
    public final Map<String, String> m15658a(SettingsRequest settingsRequest) {
        HashMap hashMap = new HashMap();
        hashMap.put("build_version", settingsRequest.f27465h);
        hashMap.put("display_version", settingsRequest.f27464g);
        hashMap.put("source", Integer.toString(settingsRequest.f27466i));
        String str = settingsRequest.f27463f;
        if (!CommonUtils.m16466b(str)) {
            hashMap.put("instance", str);
        }
        return hashMap;
    }

    /* renamed from: a */
    public final HttpRequest m15661a(HttpRequest httpRequest, SettingsRequest settingsRequest) {
        m15660a(httpRequest, "X-CRASHLYTICS-GOOGLE-APP-ID", settingsRequest.f27458a);
        m15660a(httpRequest, "X-CRASHLYTICS-API-CLIENT-TYPE", "android");
        m15660a(httpRequest, "X-CRASHLYTICS-API-CLIENT-VERSION", CrashlyticsCore.m16333c());
        m15660a(httpRequest, "Accept", "application/json");
        m15660a(httpRequest, "X-CRASHLYTICS-DEVICE-MODEL", settingsRequest.f27459b);
        m15660a(httpRequest, "X-CRASHLYTICS-OS-BUILD-VERSION", settingsRequest.f27460c);
        m15660a(httpRequest, "X-CRASHLYTICS-OS-DISPLAY-VERSION", settingsRequest.f27461d);
        m15660a(httpRequest, "X-CRASHLYTICS-INSTALLATION-ID", settingsRequest.f27462e.mo16271a());
        return httpRequest;
    }

    /* renamed from: a */
    public final void m15660a(HttpRequest httpRequest, String str, String str2) {
        if (str2 != null) {
            httpRequest.m15880a(str, str2);
        }
    }
}
