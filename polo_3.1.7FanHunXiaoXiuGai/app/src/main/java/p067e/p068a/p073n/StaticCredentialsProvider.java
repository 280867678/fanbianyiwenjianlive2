package p067e.p068a.p073n;

import p067e.p068a.p069j.AWSCredentials;
import p067e.p068a.p069j.AWSCredentialsProvider;

/* renamed from: e.a.n.e */
/* loaded from: classes.dex */
public class StaticCredentialsProvider implements AWSCredentialsProvider {

    /* renamed from: a */
    public final AWSCredentials f11851a;

    public StaticCredentialsProvider(AWSCredentials cVar) {
        this.f11851a = cVar;
    }

    @Override // p067e.p068a.p069j.AWSCredentialsProvider
    public AWSCredentials getCredentials() {
        return this.f11851a;
    }
}
