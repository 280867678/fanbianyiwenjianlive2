package com.qq.ssw.v2.nidongde.p010kh.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: KHActor.kt */
/* renamed from: com.qq.ssw.v2.nidongde.kh.api.model.KHActor */
/* loaded from: classes.dex */
public final class KHActor {
    private final String actorId;
    private final String actorName;
    private final String actorUrl;

    public KHActor(String str, String str2, String str3) {
        outline.m3612n0(str, "actorId", str2, "actorName", str3, "actorUrl");
        this.actorId = str;
        this.actorName = str2;
        this.actorUrl = str3;
    }

    public static /* synthetic */ KHActor copy$default(KHActor kHActor, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = kHActor.actorId;
        }
        if ((i & 2) != 0) {
            str2 = kHActor.actorName;
        }
        if ((i & 4) != 0) {
            str3 = kHActor.actorUrl;
        }
        return kHActor.copy(str, str2, str3);
    }

    public final String component1() {
        return this.actorId;
    }

    public final String component2() {
        return this.actorName;
    }

    public final String component3() {
        return this.actorUrl;
    }

    public final KHActor copy(String str, String str2, String str3) {
        C5964j.m2153e(str, "actorId");
        C5964j.m2153e(str2, "actorName");
        C5964j.m2153e(str3, "actorUrl");
        return new KHActor(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KHActor)) {
            return false;
        }
        KHActor kHActor = (KHActor) obj;
        return C5964j.m2157a(this.actorId, kHActor.actorId) && C5964j.m2157a(this.actorName, kHActor.actorName) && C5964j.m2157a(this.actorUrl, kHActor.actorUrl);
    }

    public final String getActorId() {
        return this.actorId;
    }

    public final String getActorName() {
        return this.actorName;
    }

    public final String getActorUrl() {
        return this.actorUrl;
    }

    public int hashCode() {
        return this.actorUrl.hashCode() + outline.m3647S(this.actorName, this.actorId.hashCode() * 31, 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("KHActor(actorId=");
        T.append(this.actorId);
        T.append(", actorName=");
        T.append(this.actorName);
        T.append(", actorUrl=");
        return outline.m3654L(T, this.actorUrl, ')');
    }
}
