package com.amazonaws.services.p092s3.model;

/* renamed from: com.amazonaws.services.s3.model.RequestPaymentConfiguration */
/* loaded from: classes2.dex */
public class RequestPaymentConfiguration {

    /* renamed from: a */
    private Payer f8768a;

    /* renamed from: com.amazonaws.services.s3.model.RequestPaymentConfiguration$Payer */
    /* loaded from: classes2.dex */
    public enum Payer {
        Requester,
        BucketOwner
    }

    public RequestPaymentConfiguration(Payer payer) {
        this.f8768a = payer;
    }

    /* renamed from: a */
    public Payer m62580a() {
        return this.f8768a;
    }

    /* renamed from: a */
    public void m62579a(Payer payer) {
        this.f8768a = payer;
    }
}
