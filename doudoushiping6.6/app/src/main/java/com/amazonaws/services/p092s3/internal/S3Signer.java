package com.amazonaws.services.p092s3.internal;

import com.amazonaws.Request;
import com.amazonaws.auth.AWSCredentials;
import com.amazonaws.auth.AWSSessionCredentials;
import com.amazonaws.auth.AbstractAWSSigner;
import com.amazonaws.auth.SigningAlgorithm;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.services.p092s3.Headers;
import com.amazonaws.util.HttpUtils;
import com.xiaomi.mipush.sdk.C16737c;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;

/* renamed from: com.amazonaws.services.s3.internal.S3Signer */
/* loaded from: classes2.dex */
public class S3Signer extends AbstractAWSSigner {

    /* renamed from: a */
    private static final Log f8430a = LogFactory.m65837a(S3Signer.class);

    /* renamed from: b */
    private final String f8431b;

    /* renamed from: c */
    private final String f8432c;

    /* renamed from: d */
    private final Set<String> f8433d;

    public S3Signer() {
        this.f8431b = null;
        this.f8432c = null;
        this.f8433d = null;
    }

    public S3Signer(String str, String str2) {
        this(str, str2, null);
    }

    public S3Signer(String str, String str2, Collection<String> collection) {
        if (str2 != null) {
            this.f8431b = str;
            this.f8432c = str2;
            this.f8433d = collection == null ? null : Collections.unmodifiableSet(new HashSet(collection));
            return;
        }
        throw new IllegalArgumentException("Parameter resourcePath is empty");
    }

    /* renamed from: a */
    void m63262a(Request<?> request, AWSCredentials aWSCredentials, Date date) {
        if (this.f8432c == null) {
            throw new UnsupportedOperationException("Cannot sign a request using a dummy S3Signer instance with no resource path");
        } else if (aWSCredentials == null || aWSCredentials.mo66163b() == null) {
            f8430a.mo65850b("Canonical string will not be signed, as no AWS Secret Key was provided");
        } else {
            AWSCredentials a = m66257a(aWSCredentials);
            if (a instanceof AWSSessionCredentials) {
                mo63261a(request, (AWSSessionCredentials) a);
            }
            String a2 = HttpUtils.m61942a(request.mo66318f().getPath(), this.f8432c, true);
            Date a3 = m66258a(m66236n(request));
            if (date == null) {
                date = a3;
            }
            request.mo66330a("Date", ServiceUtils.m63243b(date));
            String a4 = RestUtils.m63283a(this.f8431b, a2, request, null, this.f8433d);
            Log log = f8430a;
            log.mo65850b("Calculated string to sign:\n\"" + a4 + "\"");
            String a5 = super.m66254a(a4, a.mo66163b(), SigningAlgorithm.HmacSHA1);
            request.mo66330a("Authorization", "AWS " + a.mo66164a() + C16737c.f52579I + a5);
        }
    }

    @Override // com.amazonaws.auth.Signer
    /* renamed from: a */
    public void mo63263a(Request<?> request, AWSCredentials aWSCredentials) {
        m63262a(request, aWSCredentials, (Date) null);
    }

    @Override // com.amazonaws.auth.AbstractAWSSigner
    /* renamed from: a */
    protected void mo63261a(Request<?> request, AWSSessionCredentials aWSSessionCredentials) {
        request.mo66330a(Headers.f8300x, aWSSessionCredentials.mo66161d());
    }
}
