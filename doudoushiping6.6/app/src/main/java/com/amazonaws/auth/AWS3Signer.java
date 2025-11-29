package com.amazonaws.auth;

import com.alipay.sdk.util.C2794j;
import com.amazonaws.AmazonClientException;
import com.amazonaws.Request;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.services.p092s3.Headers;
import com.amazonaws.util.DateUtils;
import com.amazonaws.util.HttpUtils;
import com.amazonaws.util.StringUtils;
import com.tomatolive.library.utils.ConstantUtils;
import com.xiaomi.mipush.sdk.C16737c;
import java.net.MalformedURLException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.UUID;

/* loaded from: classes2.dex */
public class AWS3Signer extends AbstractAWSSigner {

    /* renamed from: a */
    private static final String f5948a = "X-Amzn-Authorization";

    /* renamed from: b */
    private static final String f5949b = "x-amz-nonce";

    /* renamed from: c */
    private static final String f5950c = "AWS3";

    /* renamed from: d */
    private static final String f5951d = "AWS3-HTTPS";

    /* renamed from: f */
    private static final Log f5952f = LogFactory.m65837a(AWS3Signer.class);

    /* renamed from: e */
    private String f5953e;

    @Override // com.amazonaws.auth.Signer
    /* renamed from: a */
    public void mo63263a(Request<?> request, AWSCredentials aWSCredentials) {
        if (!(aWSCredentials instanceof AnonymousAWSCredentials)) {
            AWSCredentials a = m66257a(aWSCredentials);
            SigningAlgorithm signingAlgorithm = SigningAlgorithm.HmacSHA256;
            UUID.randomUUID().toString();
            String b = DateUtils.m61951b(m66258a(m66236n(request)));
            String str = this.f5953e;
            if (str != null) {
                b = str;
            }
            request.mo66330a("Date", b);
            request.mo66330a("X-Amz-Date", b);
            String host = request.mo66318f().getHost();
            if (HttpUtils.m61940a(request.mo66318f())) {
                host = host + C16737c.f52579I + request.mo66318f().getPort();
            }
            request.mo66330a("Host", host);
            if (a instanceof AWSSessionCredentials) {
                mo63261a(request, (AWSSessionCredentials) a);
            }
            String a2 = HttpUtils.m61943a(request.mo66318f().getPath(), request.mo66322c());
            String str2 = request.mo66319e().toString() + "\n" + m66244e(a2) + "\n" + m66251a(request.mo66320d()) + "\n" + m66297b(request) + "\n" + m66240j(request);
            byte[] d = m66245d(str2);
            f5952f.mo65850b("Calculated StringToSign: " + str2);
            String a3 = m66249a(d, a.mo66163b(), signingAlgorithm);
            StringBuilder sb = new StringBuilder();
            sb.append(f5950c);
            sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
            sb.append("AWSAccessKeyId=" + a.mo66164a() + C16737c.f52602r);
            sb.append("Algorithm=" + signingAlgorithm.toString() + C16737c.f52602r);
            StringBuilder sb2 = new StringBuilder();
            sb2.append(m66295d(request));
            sb2.append(C16737c.f52602r);
            sb.append(sb2.toString());
            sb.append("Signature=" + a3);
            request.mo66330a(f5948a, sb.toString());
        }
    }

    /* renamed from: d */
    private String m66295d(Request<?> request) {
        StringBuilder sb = new StringBuilder();
        sb.append("SignedHeaders=");
        boolean z = true;
        for (String str : m66299a(request)) {
            if (!z) {
                sb.append(C2794j.f5764b);
            }
            sb.append(str);
            z = false;
        }
        return sb.toString();
    }

    /* renamed from: a */
    protected List<String> m66299a(Request<?> request) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, String> entry : request.mo66326b().entrySet()) {
            String key = entry.getKey();
            String d = StringUtils.m61888d(key);
            if (d.startsWith("x-amz") || "host".equals(d)) {
                arrayList.add(key);
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    /* renamed from: a */
    void m66298a(String str) {
        this.f5953e = str;
    }

    /* renamed from: b */
    protected String m66297b(Request<?> request) {
        List<String> a = m66299a(request);
        for (int i = 0; i < a.size(); i++) {
            a.set(i, StringUtils.m61888d(a.get(i)));
        }
        TreeMap treeMap = new TreeMap();
        for (Map.Entry<String, String> entry : request.mo66326b().entrySet()) {
            if (a.contains(StringUtils.m61888d(entry.getKey()))) {
                treeMap.put(StringUtils.m61888d(entry.getKey()), entry.getValue());
            }
        }
        StringBuilder sb = new StringBuilder();
        for (Map.Entry entry2 : treeMap.entrySet()) {
            sb.append(StringUtils.m61888d((String) entry2.getKey()));
            sb.append(C16737c.f52579I);
            sb.append((String) entry2.getValue());
            sb.append("\n");
        }
        return sb.toString();
    }

    /* renamed from: c */
    boolean m66296c(Request<?> request) {
        try {
            String d = StringUtils.m61888d(request.mo66318f().toURL().getProtocol());
            if ("http".equals(d)) {
                return false;
            }
            if ("https".equals(d)) {
                return true;
            }
            throw new AmazonClientException("Unknown request endpoint protocol encountered while signing request: " + d);
        } catch (MalformedURLException e) {
            throw new AmazonClientException("Unable to parse request endpoint during signing", e);
        }
    }

    @Override // com.amazonaws.auth.AbstractAWSSigner
    /* renamed from: a */
    protected void mo63261a(Request<?> request, AWSSessionCredentials aWSSessionCredentials) {
        request.mo66330a(Headers.f8300x, aWSSessionCredentials.mo66161d());
    }
}
