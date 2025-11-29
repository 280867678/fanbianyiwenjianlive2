package p067e.p068a.p089u.p090a.p091d;

import java.net.URI;
import java.util.List;
import p067e.p068a.AmazonWebServiceClient;
import p067e.p068a.p069j.Signer;
import p067e.p068a.p071l.RequestHandler2;
import p067e.p068a.p072m.ExecutionContext;

/* renamed from: e.a.u.a.d.q */
/* loaded from: classes.dex */
public class S3ExecutionContext extends ExecutionContext {

    /* renamed from: e */
    public Signer f12036e;

    public S3ExecutionContext(List<RequestHandler2> list, boolean z, AmazonWebServiceClient aVar) {
        super(list, z, aVar);
    }

    @Override // p067e.p068a.p072m.ExecutionContext
    /* renamed from: a */
    public void mo10585a(Signer uVar) {
        this.f12036e = uVar;
    }

    @Override // p067e.p068a.p072m.ExecutionContext
    /* renamed from: a */
    public Signer mo10584a(URI uri) {
        return this.f12036e;
    }
}
