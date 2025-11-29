package d.b.a.q.p;

import a.b.a.g0;
import d.b.a.q.a;
import d.b.a.q.h;
import d.b.a.q.o.d;
import d.b.a.q.p.e;
import d.b.a.q.q.n;
import java.io.File;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: DataCacheGenerator.java */
/* loaded from: classes.dex */
public class b implements e, d.a<Object> {

    /* renamed from: a  reason: collision with root package name */
    private final List<h> f6544a;

    /* renamed from: b  reason: collision with root package name */
    private final f<?> f6545b;

    /* renamed from: c  reason: collision with root package name */
    private final e.a f6546c;

    /* renamed from: d  reason: collision with root package name */
    private int f6547d;

    /* renamed from: e  reason: collision with root package name */
    private h f6548e;

    /* renamed from: f  reason: collision with root package name */
    private List<n<File, ?>> f6549f;

    /* renamed from: g  reason: collision with root package name */
    private int f6550g;

    /* renamed from: h  reason: collision with root package name */
    private volatile n.a<?> f6551h;

    /* renamed from: i  reason: collision with root package name */
    private File f6552i;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(f<?> fVar, e.a aVar) {
        this(fVar.c(), fVar, aVar);
    }

    private boolean b() {
        return this.f6550g < this.f6549f.size();
    }

    @Override // d.b.a.q.p.e
    public boolean a() {
        while (true) {
            boolean z = false;
            if (this.f6549f == null || !b()) {
                this.f6547d++;
                if (this.f6547d >= this.f6544a.size()) {
                    return false;
                }
                h hVar = this.f6544a.get(this.f6547d);
                this.f6552i = this.f6545b.d().a(new c(hVar, this.f6545b.l()));
                File file = this.f6552i;
                if (file != null) {
                    this.f6548e = hVar;
                    this.f6549f = this.f6545b.a(file);
                    this.f6550g = 0;
                }
            } else {
                this.f6551h = null;
                while (!z && b()) {
                    List<n<File, ?>> list = this.f6549f;
                    int i2 = this.f6550g;
                    this.f6550g = i2 + 1;
                    this.f6551h = list.get(i2).a(this.f6552i, this.f6545b.n(), this.f6545b.f(), this.f6545b.i());
                    if (this.f6551h != null && this.f6545b.c(this.f6551h.f6872c.a())) {
                        this.f6551h.f6872c.a(this.f6545b.j(), this);
                        z = true;
                    }
                }
                return z;
            }
        }
    }

    @Override // d.b.a.q.p.e
    public void cancel() {
        n.a<?> aVar = this.f6551h;
        if (aVar != null) {
            aVar.f6872c.cancel();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(List<h> list, f<?> fVar, e.a aVar) {
        this.f6547d = -1;
        this.f6544a = list;
        this.f6545b = fVar;
        this.f6546c = aVar;
    }

    @Override // d.b.a.q.o.d.a
    public void a(Object obj) {
        this.f6546c.a(this.f6548e, obj, this.f6551h.f6872c, a.DATA_DISK_CACHE, this.f6548e);
    }

    @Override // d.b.a.q.o.d.a
    public void a(@g0 Exception exc) {
        this.f6546c.a(this.f6548e, exc, this.f6551h.f6872c, a.DATA_DISK_CACHE);
    }
}
