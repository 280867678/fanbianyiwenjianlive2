package com.amazonaws.util;

import com.alipay.sdk.p086g.C2773a;
import com.amazonaws.AmazonClientException;
import com.amazonaws.ClientConfiguration;
import com.amazonaws.Protocol;
import com.amazonaws.Request;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Map;

/* loaded from: classes2.dex */
public class RuntimeHttpUtils {

    /* renamed from: a */
    private static final String f9197a = ", ";

    /* renamed from: b */
    private static final String f9198b = " ";

    /* renamed from: a */
    public static URI m61910a(String str, ClientConfiguration clientConfiguration) {
        if (clientConfiguration != null) {
            return m61909a(str, clientConfiguration.m66399a());
        }
        throw new IllegalArgumentException("ClientConfiguration cannot be null");
    }

    /* renamed from: a */
    public static URI m61909a(String str, Protocol protocol) {
        if (str != null) {
            if (!str.contains("://")) {
                str = protocol.toString() + "://" + str;
            }
            try {
                return new URI(str);
            } catch (URISyntaxException e) {
                throw new IllegalArgumentException(e);
            }
        } else {
            throw new IllegalArgumentException("endpoint cannot be null");
        }
    }

    /* renamed from: a */
    public static URL m61911a(Request<?> request, boolean z, boolean z2) {
        String str;
        if (z2) {
            str = HttpUtils.m61941a(request.mo66322c(), true);
        } else {
            str = request.mo66322c();
        }
        if (z && str.startsWith("/")) {
            str = str.substring(1);
        }
        String replaceAll = ("/" + str).replaceAll("(?<=/)/", "%2F");
        StringBuilder sb = new StringBuilder(request.mo66318f().toString());
        sb.append(replaceAll);
        StringBuilder sb2 = new StringBuilder();
        for (Map.Entry<String, String> entry : request.mo66320d().entrySet()) {
            sb2.append(sb2.length() > 0 ? C2773a.f5664b : "?");
            sb2.append(HttpUtils.m61941a(entry.getKey(), false));
            sb2.append("=");
            sb2.append(HttpUtils.m61941a(entry.getValue(), false));
        }
        sb.append(sb2.toString());
        try {
            return new URL(sb.toString());
        } catch (MalformedURLException e) {
            throw new AmazonClientException("Unable to convert request to well formed URL: " + e.getMessage(), e);
        }
    }
}
