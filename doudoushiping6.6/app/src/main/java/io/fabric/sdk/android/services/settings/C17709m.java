package io.fabric.sdk.android.services.settings;

import io.fabric.sdk.android.AbstractC17568i;
import io.fabric.sdk.android.AbstractC17571l;
import io.fabric.sdk.android.C17558d;
import io.fabric.sdk.android.services.common.AbstractC17607a;
import io.fabric.sdk.android.services.common.CommonUtils;
import io.fabric.sdk.android.services.network.AbstractC17691c;
import io.fabric.sdk.android.services.network.HttpMethod;
import io.fabric.sdk.android.services.network.HttpRequest;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: io.fabric.sdk.android.services.settings.m */
/* loaded from: classes.dex */
public class C17709m extends AbstractC17607a implements AbstractC17723x {

    /* renamed from: a */
    static final String f56219a = "build_version";

    /* renamed from: b */
    static final String f56220b = "display_version";

    /* renamed from: c */
    static final String f56221c = "instance";

    /* renamed from: d */
    static final String f56222d = "source";

    /* renamed from: r */
    static final String f56223r = "icon_hash";

    /* renamed from: s */
    static final String f56224s = "X-CRASHLYTICS-DEVICE-MODEL";

    /* renamed from: t */
    static final String f56225t = "X-CRASHLYTICS-OS-BUILD-VERSION";

    /* renamed from: u */
    static final String f56226u = "X-CRASHLYTICS-OS-DISPLAY-VERSION";

    /* renamed from: v */
    static final String f56227v = "X-CRASHLYTICS-INSTALLATION-ID";

    /* renamed from: a */
    boolean m17448a(int i) {
        return i == 200 || i == 201 || i == 202 || i == 203;
    }

    public C17709m(AbstractC17568i iVar, String str, String str2, AbstractC17691c cVar) {
        this(iVar, str, str2, cVar, HttpMethod.GET);
    }

    C17709m(AbstractC17568i iVar, String str, String str2, AbstractC17691c cVar, HttpMethod httpMethod) {
        super(iVar, str, str2, cVar, httpMethod);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0090  */
    @Override // io.fabric.sdk.android.services.settings.AbstractC17723x
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public org.json.JSONObject mo17425a(io.fabric.sdk.android.services.settings.C17722w r10) {
        /*
            r9 = this;
            java.lang.String r0 = "X-REQUEST-ID"
            java.lang.String r1 = "Settings request ID: "
            java.lang.String r2 = "Fabric"
            r3 = 0
            java.util.Map r4 = r9.m17443b(r10)     // Catch: java.lang.Throwable -> L70 io.fabric.sdk.android.services.network.HttpRequest.HttpRequestException -> L75
            io.fabric.sdk.android.services.network.HttpRequest r5 = r9.m17838a(r4)     // Catch: java.lang.Throwable -> L70 io.fabric.sdk.android.services.network.HttpRequest.HttpRequestException -> L75
            io.fabric.sdk.android.services.network.HttpRequest r10 = r9.m17446a(r5, r10)     // Catch: java.lang.Throwable -> L6a io.fabric.sdk.android.services.network.HttpRequest.HttpRequestException -> L6d
            io.fabric.sdk.android.l r5 = io.fabric.sdk.android.C17558d.m18063i()     // Catch: io.fabric.sdk.android.services.network.HttpRequest.HttpRequestException -> L68 java.lang.Throwable -> L8d
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: io.fabric.sdk.android.services.network.HttpRequest.HttpRequestException -> L68 java.lang.Throwable -> L8d
            r6.<init>()     // Catch: io.fabric.sdk.android.services.network.HttpRequest.HttpRequestException -> L68 java.lang.Throwable -> L8d
            java.lang.String r7 = "Requesting settings from "
            r6.append(r7)     // Catch: io.fabric.sdk.android.services.network.HttpRequest.HttpRequestException -> L68 java.lang.Throwable -> L8d
            java.lang.String r7 = r9.m17840a()     // Catch: io.fabric.sdk.android.services.network.HttpRequest.HttpRequestException -> L68 java.lang.Throwable -> L8d
            r6.append(r7)     // Catch: io.fabric.sdk.android.services.network.HttpRequest.HttpRequestException -> L68 java.lang.Throwable -> L8d
            java.lang.String r6 = r6.toString()     // Catch: io.fabric.sdk.android.services.network.HttpRequest.HttpRequestException -> L68 java.lang.Throwable -> L8d
            r5.mo18001a(r2, r6)     // Catch: io.fabric.sdk.android.services.network.HttpRequest.HttpRequestException -> L68 java.lang.Throwable -> L8d
            io.fabric.sdk.android.l r5 = io.fabric.sdk.android.C17558d.m18063i()     // Catch: io.fabric.sdk.android.services.network.HttpRequest.HttpRequestException -> L68 java.lang.Throwable -> L8d
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: io.fabric.sdk.android.services.network.HttpRequest.HttpRequestException -> L68 java.lang.Throwable -> L8d
            r6.<init>()     // Catch: io.fabric.sdk.android.services.network.HttpRequest.HttpRequestException -> L68 java.lang.Throwable -> L8d
            java.lang.String r7 = "Settings query params were: "
            r6.append(r7)     // Catch: io.fabric.sdk.android.services.network.HttpRequest.HttpRequestException -> L68 java.lang.Throwable -> L8d
            r6.append(r4)     // Catch: io.fabric.sdk.android.services.network.HttpRequest.HttpRequestException -> L68 java.lang.Throwable -> L8d
            java.lang.String r4 = r6.toString()     // Catch: io.fabric.sdk.android.services.network.HttpRequest.HttpRequestException -> L68 java.lang.Throwable -> L8d
            r5.mo18001a(r2, r4)     // Catch: io.fabric.sdk.android.services.network.HttpRequest.HttpRequestException -> L68 java.lang.Throwable -> L8d
            org.json.JSONObject r3 = r9.m17447a(r10)     // Catch: io.fabric.sdk.android.services.network.HttpRequest.HttpRequestException -> L68 java.lang.Throwable -> L8d
            if (r10 == 0) goto L8c
            io.fabric.sdk.android.l r4 = io.fabric.sdk.android.C17558d.m18063i()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
        L56:
            r5.append(r1)
            java.lang.String r10 = r10.m17577e(r0)
            r5.append(r10)
            java.lang.String r10 = r5.toString()
            r4.mo18001a(r2, r10)
            goto L8c
        L68:
            r4 = move-exception
            goto L77
        L6a:
            r3 = move-exception
            r10 = r5
            goto L8e
        L6d:
            r4 = move-exception
            r10 = r5
            goto L77
        L70:
            r10 = move-exception
            r8 = r3
            r3 = r10
            r10 = r8
            goto L8e
        L75:
            r4 = move-exception
            r10 = r3
        L77:
            io.fabric.sdk.android.l r5 = io.fabric.sdk.android.C17558d.m18063i()     // Catch: java.lang.Throwable -> L8d
            java.lang.String r6 = "Settings request failed."
            r5.mo17992e(r2, r6, r4)     // Catch: java.lang.Throwable -> L8d
            if (r10 == 0) goto L8c
            io.fabric.sdk.android.l r4 = io.fabric.sdk.android.C17558d.m18063i()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            goto L56
        L8c:
            return r3
        L8d:
            r3 = move-exception
        L8e:
            if (r10 == 0) goto Laa
            io.fabric.sdk.android.l r4 = io.fabric.sdk.android.C17558d.m18063i()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r1)
            java.lang.String r10 = r10.m17577e(r0)
            r5.append(r10)
            java.lang.String r10 = r5.toString()
            r4.mo18001a(r2, r10)
        Laa:
            goto Lac
        Lab:
            throw r3
        Lac:
            goto Lab
        */
        throw new UnsupportedOperationException("Method not decompiled: io.fabric.sdk.android.services.settings.C17709m.mo17425a(io.fabric.sdk.android.services.settings.w):org.json.JSONObject");
    }

    /* renamed from: a */
    JSONObject m17447a(HttpRequest httpRequest) {
        int c = httpRequest.m17600c();
        AbstractC17571l i = C17558d.m18063i();
        i.mo18001a(C17558d.f55732a, "Settings result was: " + c);
        if (m17448a(c)) {
            return m17444a(httpRequest.m17545n());
        }
        AbstractC17571l i2 = C17558d.m18063i();
        i2.mo17993e(C17558d.f55732a, "Failed to retrieve settings from " + m17840a());
        return null;
    }

    /* renamed from: a */
    private JSONObject m17444a(String str) {
        try {
            return new JSONObject(str);
        } catch (Exception e) {
            AbstractC17571l i = C17558d.m18063i();
            i.mo18000a(C17558d.f55732a, "Failed to parse settings JSON from " + m17840a(), e);
            AbstractC17571l i2 = C17558d.m18063i();
            i2.mo18001a(C17558d.f55732a, "Settings response " + str);
            return null;
        }
    }

    /* renamed from: b */
    private Map<String, String> m17443b(C17722w wVar) {
        HashMap hashMap = new HashMap();
        hashMap.put(f56219a, wVar.f56361h);
        hashMap.put(f56220b, wVar.f56360g);
        hashMap.put("source", Integer.toString(wVar.f56362i));
        if (wVar.f56363j != null) {
            hashMap.put(f56223r, wVar.f56363j);
        }
        String str = wVar.f56359f;
        if (!CommonUtils.m17878e(str)) {
            hashMap.put(f56221c, str);
        }
        return hashMap;
    }

    /* renamed from: a */
    private HttpRequest m17446a(HttpRequest httpRequest, C17722w wVar) {
        m17445a(httpRequest, AbstractC17607a.f55902e, wVar.f56354a);
        m17445a(httpRequest, AbstractC17607a.f55904g, "android");
        m17445a(httpRequest, AbstractC17607a.f55905h, this.f55917q.mo18019a());
        m17445a(httpRequest, "Accept", "application/json");
        m17445a(httpRequest, f56224s, wVar.f56355b);
        m17445a(httpRequest, f56225t, wVar.f56356c);
        m17445a(httpRequest, f56226u, wVar.f56357d);
        m17445a(httpRequest, f56227v, wVar.f56358e);
        return httpRequest;
    }

    /* renamed from: a */
    private void m17445a(HttpRequest httpRequest, String str, String str2) {
        if (str2 != null) {
            httpRequest.m17635a(str, str2);
        }
    }
}
