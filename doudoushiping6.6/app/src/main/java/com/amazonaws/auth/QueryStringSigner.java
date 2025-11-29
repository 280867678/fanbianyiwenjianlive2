package com.amazonaws.auth;

import com.amazonaws.AmazonClientException;
import com.amazonaws.Request;
import com.amazonaws.util.DateUtils;
import java.net.URI;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Map;
import java.util.TimeZone;
import java.util.TreeMap;

/* loaded from: classes2.dex */
public class QueryStringSigner extends AbstractAWSSigner implements Signer {

    /* renamed from: a */
    private Date f6056a;

    @Override // com.amazonaws.auth.Signer
    /* renamed from: a */
    public void mo63263a(Request<?> request, AWSCredentials aWSCredentials) {
        m66173a(request, SignatureVersion.V2, SigningAlgorithm.HmacSHA256, aWSCredentials);
    }

    /* renamed from: a */
    public void m66173a(Request<?> request, SignatureVersion signatureVersion, SigningAlgorithm signingAlgorithm, AWSCredentials aWSCredentials) {
        String str;
        if (!(aWSCredentials instanceof AnonymousAWSCredentials)) {
            AWSCredentials a = m66257a(aWSCredentials);
            request.mo66324b("AWSAccessKeyId", a.mo66164a());
            request.mo66324b("SignatureVersion", signatureVersion.toString());
            request.mo66324b("Timestamp", m66171b(m66236n(request)));
            if (a instanceof AWSSessionCredentials) {
                mo63261a(request, (AWSSessionCredentials) a);
            }
            if (signatureVersion.equals(SignatureVersion.V1)) {
                str = m66169b(request.mo66320d());
            } else if (signatureVersion.equals(SignatureVersion.V2)) {
                request.mo66324b("SignatureMethod", signingAlgorithm.toString());
                str = m66174a(request);
            } else {
                throw new AmazonClientException("Invalid Signature Version specified");
            }
            request.mo66324b("Signature", m66254a(str, a.mo66163b(), signingAlgorithm));
        }
    }

    /* renamed from: b */
    private String m66169b(Map<String, String> map) {
        StringBuilder sb = new StringBuilder();
        TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        treeMap.putAll(map);
        for (Map.Entry entry : treeMap.entrySet()) {
            sb.append((String) entry.getKey());
            sb.append((String) entry.getValue());
        }
        return sb.toString();
    }

    /* renamed from: a */
    private String m66174a(Request<?> request) {
        URI f = request.mo66318f();
        Map<String, String> d = request.mo66320d();
        return "POST\n" + m66246c(f) + "\n" + m66170b(request) + "\n" + m66251a(d);
    }

    /* renamed from: b */
    private String m66170b(Request<?> request) {
        String str = "";
        if (request.mo66318f().getPath() != null) {
            str = str + request.mo66318f().getPath();
        }
        if (request.mo66322c() != null) {
            if (str.length() > 0 && !str.endsWith("/") && !request.mo66322c().startsWith("/")) {
                str = str + "/";
            }
            str = str + request.mo66322c();
        } else if (!str.endsWith("/")) {
            str = str + "/";
        }
        if (!str.startsWith("/")) {
            str = "/" + str;
        }
        return str.startsWith("//") ? str.substring(1) : str;
    }

    /* renamed from: b */
    private String m66171b(int i) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(DateUtils.f9162a);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        Date date = this.f6056a;
        if (date != null) {
            return simpleDateFormat.format(date);
        }
        return simpleDateFormat.format(m66258a(i));
    }

    /* renamed from: a */
    void m66172a(Date date) {
        this.f6056a = date;
    }

    @Override // com.amazonaws.auth.AbstractAWSSigner
    /* renamed from: a */
    protected void mo63261a(Request<?> request, AWSSessionCredentials aWSSessionCredentials) {
        request.mo66324b("SecurityToken", aWSSessionCredentials.mo66161d());
    }
}
