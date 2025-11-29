package f.c.g;

import com.taobao.tao.remotebusiness.b.e;
import f.a.b.b;
import f.a.c.a;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: MtopBuilder.java */
/* loaded from: classes.dex */
public final class k implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    private /* synthetic */ e f11594a;

    /* renamed from: b  reason: collision with root package name */
    private /* synthetic */ b f11595b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public k(b bVar, e eVar) {
        this.f11595b = bVar;
        this.f11594a = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f11594a.g.I = System.currentTimeMillis();
        this.f11594a.g.z = this.f11595b.f11584a.b();
        this.f11595b.f11585b.b();
        b bVar = this.f11595b.f11585b.e().L;
        if (bVar != null) {
            bVar.a(null, this.f11594a);
        }
        a.a(bVar, this.f11594a);
    }
}
