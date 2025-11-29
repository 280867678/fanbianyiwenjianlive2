package com.amazonaws.services.p092s3.model;

import com.amazonaws.AmazonWebServiceRequest;

/* renamed from: com.amazonaws.services.s3.model.SetRequestPaymentConfigurationRequest */
/* loaded from: classes2.dex */
public class SetRequestPaymentConfigurationRequest extends AmazonWebServiceRequest {

    /* renamed from: a */
    private String f8844a;

    /* renamed from: b */
    private RequestPaymentConfiguration f8845b;

    public SetRequestPaymentConfigurationRequest(String str, RequestPaymentConfiguration requestPaymentConfiguration) {
        m62412a(str);
        this.f8845b = requestPaymentConfiguration;
    }

    /* renamed from: a */
    public RequestPaymentConfiguration m62414a() {
        return this.f8845b;
    }

    /* renamed from: a */
    public void m62413a(RequestPaymentConfiguration requestPaymentConfiguration) {
        this.f8845b = requestPaymentConfiguration;
    }

    /* renamed from: b */
    public String m62411b() {
        return this.f8844a;
    }

    /* renamed from: a */
    public void m62412a(String str) {
        this.f8844a = str;
    }
}
