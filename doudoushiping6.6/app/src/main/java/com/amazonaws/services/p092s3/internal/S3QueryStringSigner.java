package com.amazonaws.services.p092s3.internal;

import com.amazonaws.Request;
import com.amazonaws.auth.AWSCredentials;
import com.amazonaws.auth.AWSSessionCredentials;
import com.amazonaws.auth.AbstractAWSSigner;
import com.amazonaws.auth.SigningAlgorithm;
import com.amazonaws.services.p092s3.Headers;
import java.util.Date;

/* renamed from: com.amazonaws.services.s3.internal.S3QueryStringSigner */
/* loaded from: classes2.dex */
public class S3QueryStringSigner extends AbstractAWSSigner {

    /* renamed from: a */
    private static final Long f8426a = 1000L;

    /* renamed from: b */
    private final String f8427b;

    /* renamed from: c */
    private final String f8428c;

    /* renamed from: d */
    private final Date f8429d;

    public S3QueryStringSigner(String str, String str2, Date date) {
        this.f8427b = str;
        this.f8428c = str2;
        this.f8429d = date;
        if (str2 == null) {
            throw new IllegalArgumentException("Parameter resourcePath is empty");
        }
    }

    @Override // com.amazonaws.auth.Signer
    /* renamed from: a */
    public void mo63263a(Request<?> request, AWSCredentials aWSCredentials) {
        AWSCredentials a = m66257a(aWSCredentials);
        if (a instanceof AWSSessionCredentials) {
            mo63261a(request, (AWSSessionCredentials) a);
        }
        String l = Long.toString(this.f8429d.getTime() / f8426a.longValue());
        String a2 = super.m66254a(RestUtils.m63284a(this.f8427b, this.f8428c, request, l), a.mo66163b(), SigningAlgorithm.HmacSHA1);
        request.mo66324b("AWSAccessKeyId", a.mo66164a());
        request.mo66324b("Expires", l);
        request.mo66324b("Signature", a2);
    }

    @Override // com.amazonaws.auth.AbstractAWSSigner
    /* renamed from: a */
    protected void mo63261a(Request<?> request, AWSSessionCredentials aWSSessionCredentials) {
        request.mo66324b(Headers.f8300x, aWSSessionCredentials.mo66161d());
    }
}
