package com.amazonaws.services.p092s3.model;

/* renamed from: com.amazonaws.services.s3.model.ReplicationDestinationConfig */
/* loaded from: classes2.dex */
public class ReplicationDestinationConfig {

    /* renamed from: a */
    private String f8762a;

    /* renamed from: b */
    private String f8763b;

    /* renamed from: a */
    public String m62599a() {
        return this.f8762a;
    }

    /* renamed from: a */
    public void m62597a(String str) {
        if (str != null) {
            this.f8762a = str;
            return;
        }
        throw new IllegalArgumentException("Bucket name cannot be null");
    }

    /* renamed from: b */
    public ReplicationDestinationConfig m62594b(String str) {
        m62597a(str);
        return this;
    }

    /* renamed from: c */
    public void m62593c(String str) {
        this.f8763b = str;
    }

    /* renamed from: a */
    public void m62598a(StorageClass storageClass) {
        m62593c(storageClass == null ? null : storageClass.toString());
    }

    /* renamed from: d */
    public ReplicationDestinationConfig m62592d(String str) {
        m62593c(str);
        return this;
    }

    /* renamed from: b */
    public ReplicationDestinationConfig m62595b(StorageClass storageClass) {
        m62593c(storageClass == null ? null : storageClass.toString());
        return this;
    }

    /* renamed from: b */
    public String m62596b() {
        return this.f8763b;
    }
}
