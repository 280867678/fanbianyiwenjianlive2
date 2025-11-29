package com.google.firebase.crashlytics.internal.report.network;

import androidx.annotation.Nullable;
import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.common.AbstractSpiCall;
import com.google.firebase.crashlytics.internal.common.CrashlyticsCore;
import com.google.firebase.crashlytics.internal.common.ResponseParser;
import com.google.firebase.crashlytics.internal.network.HttpMethod;
import com.google.firebase.crashlytics.internal.network.HttpRequest;
import com.google.firebase.crashlytics.internal.network.HttpRequestFactory;
import com.google.firebase.crashlytics.internal.report.model.CreateReportRequest;
import com.google.firebase.crashlytics.internal.report.model.Report;
import com.lody.virtual.client.ipc.ServiceManagerNative;
import java.io.File;
import java.io.IOException;

/* loaded from: classes2.dex */
public class NativeCreateReportSpiCall extends AbstractSpiCall implements CreateReportSpiCall {

    /* renamed from: f */
    public final String f27405f;

    public NativeCreateReportSpiCall(String str, String str2, HttpRequestFactory httpRequestFactory, String str3) {
        super(str, str2, httpRequestFactory, HttpMethod.POST);
        this.f27405f = str3;
    }

    @Override // com.google.firebase.crashlytics.internal.report.network.CreateReportSpiCall
    /* renamed from: a */
    public boolean mo15713a(CreateReportRequest createReportRequest, boolean z) {
        if (z) {
            HttpRequest a = m16506a();
            m15715a(a, createReportRequest.f27392b);
            m15714a(a, createReportRequest.f27391a, createReportRequest.f27393c);
            Logger a2 = Logger.m16548a();
            a2.m16546a("Sending report to: " + m16503b());
            try {
                int b = a.m15877b().m15869b();
                Logger a3 = Logger.m16548a();
                a3.m16546a("Result was: " + b);
                return ResponseParser.m16254a(b) == 0;
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        } else {
            throw new RuntimeException("An invalid data collection token was used.");
        }
    }

    /* renamed from: a */
    public final HttpRequest m15715a(HttpRequest httpRequest, String str) {
        httpRequest.m15880a("User-Agent", "Crashlytics Android SDK/" + CrashlyticsCore.m16333c()).m15880a("X-CRASHLYTICS-API-CLIENT-TYPE", "android").m15880a("X-CRASHLYTICS-API-CLIENT-VERSION", this.f27405f).m15880a("X-CRASHLYTICS-GOOGLE-APP-ID", str);
        return httpRequest;
    }

    /* renamed from: a */
    public final HttpRequest m15714a(HttpRequest httpRequest, @Nullable String str, Report report) {
        File[] d;
        if (str != null) {
            httpRequest.m15876b("org_id", str);
        }
        httpRequest.m15876b("report_id", report.mo15720b());
        for (File file : report.mo15718d()) {
            if (file.getName().equals("minidump")) {
                httpRequest.m15879a("minidump_file", file.getName(), "application/octet-stream", file);
            } else if (file.getName().equals("metadata")) {
                httpRequest.m15879a("crash_meta_file", file.getName(), "application/octet-stream", file);
            } else if (file.getName().equals("binaryImages")) {
                httpRequest.m15879a("binary_images_file", file.getName(), "application/octet-stream", file);
            } else if (file.getName().equals("session")) {
                httpRequest.m15879a("session_meta_file", file.getName(), "application/octet-stream", file);
            } else if (file.getName().equals(ServiceManagerNative.APP)) {
                httpRequest.m15879a("app_meta_file", file.getName(), "application/octet-stream", file);
            } else if (file.getName().equals(ServiceManagerNative.DEVICE)) {
                httpRequest.m15879a("device_meta_file", file.getName(), "application/octet-stream", file);
            } else if (file.getName().equals("os")) {
                httpRequest.m15879a("os_meta_file", file.getName(), "application/octet-stream", file);
            } else if (file.getName().equals("user")) {
                httpRequest.m15879a("user_meta_file", file.getName(), "application/octet-stream", file);
            } else if (file.getName().equals("logs")) {
                httpRequest.m15879a("logs_file", file.getName(), "application/octet-stream", file);
            } else if (file.getName().equals("keys")) {
                httpRequest.m15879a("keys_file", file.getName(), "application/octet-stream", file);
            }
        }
        return httpRequest;
    }
}
