package com.amazonaws.services.p092s3.model;

/* renamed from: com.amazonaws.services.s3.model.ReplicationRule */
/* loaded from: classes2.dex */
public class ReplicationRule {

    /* renamed from: a */
    private String f8764a;

    /* renamed from: b */
    private String f8765b;

    /* renamed from: c */
    private ReplicationDestinationConfig f8766c;

    /* renamed from: a */
    public String m62591a() {
        return this.f8764a;
    }

    /* renamed from: a */
    public void m62588a(String str) {
        if (str != null) {
            this.f8764a = str;
            return;
        }
        throw new IllegalArgumentException("Prefix cannot be null for a replication rule");
    }

    /* renamed from: b */
    public ReplicationRule m62584b(String str) {
        m62588a(str);
        return this;
    }

    /* renamed from: b */
    public String m62587b() {
        return this.f8765b;
    }

    /* renamed from: c */
    public void m62582c(String str) {
        this.f8765b = str;
    }

    /* renamed from: d */
    public ReplicationRule m62581d(String str) {
        m62582c(str);
        return this;
    }

    /* renamed from: a */
    public void m62589a(ReplicationRuleStatus replicationRuleStatus) {
        m62582c(replicationRuleStatus.getStatus());
    }

    /* renamed from: b */
    public ReplicationRule m62585b(ReplicationRuleStatus replicationRuleStatus) {
        m62582c(replicationRuleStatus.getStatus());
        return this;
    }

    /* renamed from: c */
    public ReplicationDestinationConfig m62583c() {
        return this.f8766c;
    }

    /* renamed from: a */
    public void m62590a(ReplicationDestinationConfig replicationDestinationConfig) {
        if (replicationDestinationConfig != null) {
            this.f8766c = replicationDestinationConfig;
            return;
        }
        throw new IllegalArgumentException("Destination cannot be null in the replication rule");
    }

    /* renamed from: b */
    public ReplicationRule m62586b(ReplicationDestinationConfig replicationDestinationConfig) {
        m62590a(replicationDestinationConfig);
        return this;
    }
}
