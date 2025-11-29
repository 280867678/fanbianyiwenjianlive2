package com.amazonaws.services.p092s3.model;

import com.amazonaws.AmazonWebServiceRequest;

/* renamed from: com.amazonaws.services.s3.model.SetBucketNotificationConfigurationRequest */
/* loaded from: classes2.dex */
public class SetBucketNotificationConfigurationRequest extends AmazonWebServiceRequest {

    /* renamed from: a */
    private BucketNotificationConfiguration f8830a;

    /* renamed from: b */
    private String f8831b;

    @Deprecated
    public SetBucketNotificationConfigurationRequest(BucketNotificationConfiguration bucketNotificationConfiguration, String str) {
        this.f8830a = bucketNotificationConfiguration;
        this.f8831b = str;
    }

    public SetBucketNotificationConfigurationRequest(String str, BucketNotificationConfiguration bucketNotificationConfiguration) {
        this.f8831b = str;
        this.f8830a = bucketNotificationConfiguration;
    }

    @Deprecated
    /* renamed from: a */
    public BucketNotificationConfiguration m62460a() {
        return this.f8830a;
    }

    /* renamed from: b */
    public BucketNotificationConfiguration m62457b() {
        return this.f8830a;
    }

    @Deprecated
    /* renamed from: a */
    public void m62459a(BucketNotificationConfiguration bucketNotificationConfiguration) {
        this.f8830a = bucketNotificationConfiguration;
    }

    /* renamed from: b */
    public void m62456b(BucketNotificationConfiguration bucketNotificationConfiguration) {
        this.f8830a = bucketNotificationConfiguration;
    }

    /* renamed from: c */
    public SetBucketNotificationConfigurationRequest m62453c(BucketNotificationConfiguration bucketNotificationConfiguration) {
        m62456b(bucketNotificationConfiguration);
        return this;
    }

    @Deprecated
    /* renamed from: c */
    public String m62454c() {
        return this.f8831b;
    }

    /* renamed from: d */
    public String m62451d() {
        return this.f8831b;
    }

    @Deprecated
    /* renamed from: a */
    public void m62458a(String str) {
        this.f8831b = str;
    }

    /* renamed from: b */
    public void m62455b(String str) {
        this.f8831b = str;
    }

    /* renamed from: c */
    public SetBucketNotificationConfigurationRequest m62452c(String str) {
        m62455b(str);
        return this;
    }
}
