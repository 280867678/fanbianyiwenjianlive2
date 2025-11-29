package com.google.firebase.crashlytics.internal.report.network;

import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.common.AbstractSpiCall;
import com.google.firebase.crashlytics.internal.common.ResponseParser;
import com.google.firebase.crashlytics.internal.network.HttpMethod;
import com.google.firebase.crashlytics.internal.network.HttpRequest;
import com.google.firebase.crashlytics.internal.network.HttpRequestFactory;
import com.google.firebase.crashlytics.internal.network.HttpResponse;
import com.google.firebase.crashlytics.internal.report.model.CreateReportRequest;
import com.google.firebase.crashlytics.internal.report.model.Report;
import java.io.File;
import java.io.IOException;
import java.util.Map;

/* loaded from: classes2.dex */
public class DefaultCreateReportSpiCall extends AbstractSpiCall implements CreateReportSpiCall {

    /* renamed from: f */
    public final String f27404f;

    public DefaultCreateReportSpiCall(String str, String str2, HttpRequestFactory httpRequestFactory, String str3) {
        this(str, str2, httpRequestFactory, HttpMethod.POST, str3);
    }

    @Override // com.google.firebase.crashlytics.internal.report.network.CreateReportSpiCall
    /* renamed from: a */
    public boolean mo15713a(CreateReportRequest createReportRequest, boolean z) {
        if (z) {
            HttpRequest a = m15716a(m15717a(m16506a(), createReportRequest), createReportRequest.f27393c);
            Logger a2 = Logger.m16548a();
            a2.m16546a("Sending report to: " + m16503b());
            try {
                HttpResponse b = a.m15877b();
                int b2 = b.m15869b();
                Logger a3 = Logger.m16548a();
                a3.m16546a("Create report request ID: " + b.m15871a("X-REQUEST-ID"));
                Logger a4 = Logger.m16548a();
                a4.m16546a("Result was: " + b2);
                return ResponseParser.m16254a(b2) == 0;
            } catch (IOException e) {
                Logger.m16548a().m16543b("Create report HTTP request failed.", e);
                throw new RuntimeException(e);
            }
        } else {
            throw new RuntimeException("An invalid data collection token was used.");
        }
    }

    public DefaultCreateReportSpiCall(String str, String str2, HttpRequestFactory httpRequestFactory, HttpMethod httpMethod, String str3) {
        super(str, str2, httpRequestFactory, httpMethod);
        this.f27404f = str3;
    }

    /* renamed from: a */
    public final HttpRequest m15717a(HttpRequest httpRequest, CreateReportRequest createReportRequest) {
        HttpRequest a = httpRequest.m15880a("X-CRASHLYTICS-GOOGLE-APP-ID", createReportRequest.f27392b).m15880a("X-CRASHLYTICS-API-CLIENT-TYPE", "android").m15880a("X-CRASHLYTICS-API-CLIENT-VERSION", this.f27404f);
        for (Map.Entry<String, String> entry : createReportRequest.f27393c.mo15721a().entrySet()) {
            a = a.m15878a(entry);
        }
        return a;
    }

    /* renamed from: a */
    public final HttpRequest m15716a(HttpRequest httpRequest, Report report) {
        File[] d;
        HttpRequest b = httpRequest.m15876b("report[identifier]", report.mo15720b());
        if (report.mo15718d().length == 1) {
            Logger.m16548a().m16546a("Adding single file " + report.getFileName() + " to report " + report.mo15720b());
            return b.m15879a("report[file]", report.getFileName(), "application/octet-stream", report.mo15719c());
        }
        int i = 0;
        for (File file : report.mo15718d()) {
            Logger.m16548a().m16546a("Adding file " + file.getName() + " to report " + report.mo15720b());
            StringBuilder sb = new StringBuilder();
            sb.append("report[file");
            sb.append(i);
            sb.append("]");
            b = b.m15879a(sb.toString(), file.getName(), "application/octet-stream", file);
            i++;
        }
        return b;
    }
}
