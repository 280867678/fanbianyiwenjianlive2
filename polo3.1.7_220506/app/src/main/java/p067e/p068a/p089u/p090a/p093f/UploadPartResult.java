package p067e.p068a.p089u.p090a.p093f;

import p067e.p068a.p089u.p090a.p091d.S3RequesterChargedResult;
import p067e.p068a.p089u.p090a.p091d.SSEResultBase;

/* renamed from: e.a.u.a.f.q */
/* loaded from: classes.dex */
public class UploadPartResult extends SSEResultBase implements S3RequesterChargedResult {

    /* renamed from: b */
    public int f12061b;

    /* renamed from: c */
    public String f12062c;

    /* renamed from: a */
    public int m10546a() {
        return this.f12061b;
    }

    public String getETag() {
        return this.f12062c;
    }

    public void setETag(String str) {
        this.f12062c = str;
    }

    @Override // p067e.p068a.p089u.p090a.p091d.S3RequesterChargedResult
    public void setRequesterCharged(boolean z) {
    }

    /* renamed from: a */
    public void m10545a(int i) {
        this.f12061b = i;
    }
}
