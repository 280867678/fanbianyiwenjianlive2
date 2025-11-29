package b.b.a.c.a;

import b.b.a.a.a;
import b.b.a.n;
import com.koushikdutta.async.http.Multimap;

/* loaded from: classes2.dex */
public class m implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ n f74a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ a f75b;
    public final /* synthetic */ n c;

    public m(n nVar, n nVar2, a aVar) {
        this.c = nVar;
        this.f74a = nVar2;
        this.f75b = aVar;
    }

    @Override // b.b.a.a.a
    public void a(Exception exc) {
        try {
            if (exc == null) {
                this.c.f76a = Multimap.d(this.f74a.k());
                this.f75b.a(null);
                return;
            }
            throw exc;
        } catch (Exception e) {
            this.f75b.a(e);
        }
    }
}
