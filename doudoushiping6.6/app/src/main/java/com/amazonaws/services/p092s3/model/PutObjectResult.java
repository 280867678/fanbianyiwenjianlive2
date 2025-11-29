package com.amazonaws.services.p092s3.model;

import com.amazonaws.services.p092s3.internal.ObjectExpirationResult;
import com.amazonaws.services.p092s3.internal.S3RequesterChargedResult;
import com.amazonaws.services.p092s3.internal.S3VersionResult;
import com.amazonaws.services.p092s3.internal.SSEResultBase;
import java.util.Date;

/* renamed from: com.amazonaws.services.s3.model.PutObjectResult */
/* loaded from: classes2.dex */
public class PutObjectResult extends SSEResultBase implements ObjectExpirationResult, S3RequesterChargedResult, S3VersionResult {

    /* renamed from: a */
    private String f8749a;

    /* renamed from: b */
    private String f8750b;

    /* renamed from: c */
    private Date f8751c;

    /* renamed from: d */
    private String f8752d;

    /* renamed from: e */
    private String f8753e;

    /* renamed from: f */
    private ObjectMetadata f8754f;

    /* renamed from: g */
    private boolean f8755g;

    @Override // com.amazonaws.services.p092s3.internal.S3VersionResult
    public String getVersionId() {
        return this.f8749a;
    }

    @Override // com.amazonaws.services.p092s3.internal.S3VersionResult
    public void setVersionId(String str) {
        this.f8749a = str;
    }

    /* renamed from: a */
    public String m62621a() {
        return this.f8750b;
    }

    /* renamed from: a */
    public void m62619a(String str) {
        this.f8750b = str;
    }

    @Override // com.amazonaws.services.p092s3.internal.ObjectExpirationResult
    public Date getExpirationTime() {
        return this.f8751c;
    }

    @Override // com.amazonaws.services.p092s3.internal.ObjectExpirationResult
    public void setExpirationTime(Date date) {
        this.f8751c = date;
    }

    @Override // com.amazonaws.services.p092s3.internal.ObjectExpirationResult
    public String getExpirationTimeRuleId() {
        return this.f8752d;
    }

    @Override // com.amazonaws.services.p092s3.internal.ObjectExpirationResult
    public void setExpirationTimeRuleId(String str) {
        this.f8752d = str;
    }

    /* renamed from: b */
    public void m62617b(String str) {
        this.f8753e = str;
    }

    /* renamed from: b */
    public String m62618b() {
        return this.f8753e;
    }

    /* renamed from: c */
    public ObjectMetadata m62616c() {
        return this.f8754f;
    }

    /* renamed from: a */
    public void m62620a(ObjectMetadata objectMetadata) {
        this.f8754f = objectMetadata;
    }

    @Override // com.amazonaws.services.p092s3.internal.S3RequesterChargedResult
    public boolean isRequesterCharged() {
        return this.f8755g;
    }

    @Override // com.amazonaws.services.p092s3.internal.S3RequesterChargedResult
    public void setRequesterCharged(boolean z) {
        this.f8755g = z;
    }
}
