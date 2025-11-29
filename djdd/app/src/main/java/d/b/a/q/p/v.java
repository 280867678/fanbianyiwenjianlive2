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
/* compiled from: ResourceCacheGenerator.java */
/* loaded from: classes.dex */
public class v implements e, d.a<Object> {

    /* renamed from: a  reason: collision with root package name */
    private final e.a f6723a;

    /* renamed from: b  reason: collision with root package name */
    private final f<?> f6724b;

    /* renamed from: c  reason: collision with root package name */
    private int f6725c;

    /* renamed from: d  reason: collision with root package name */
    private int f6726d = -1;

    /* renamed from: e  reason: collision with root package name */
    private h f6727e;

    /* renamed from: f  reason: collision with root package name */
    private List<n<File, ?>> f6728f;

    /* renamed from: g  reason: collision with root package name */
    private int f6729g;

    /* renamed from: h  reason: collision with root package name */
    private volatile n.a<?> f6730h;

    /* renamed from: i  reason: collision with root package name */
    private File f6731i;

    /* renamed from: j  reason: collision with root package name */
    private w f6732j;

    /* JADX INFO: Access modifiers changed from: package-private */
    public v(f<?> fVar, e.a aVar) {
        this.f6724b = fVar;
        this.f6723a = aVar;
    }

    private boolean b() {
        return this.f6729g < this.f6728f.size();
    }

    @Override // d.b.a.q.p.e
    public boolean a() {
        List<h> c2 = this.f6724b.c();
        boolean z = false;
        if (c2.isEmpty()) {
            return false;
        }
        List<Class<?>> k2 = this.f6724b.k();
        if (k2.isEmpty() && File.class.equals(this.f6724b.m())) {
            return false;
        }
        while (true) {
            if (this.f6728f == null || !b()) {
                this.f6726d++;
                if (this.f6726d >= k2.size()) {
                    this.f6725c++;
                    if (this.f6725c >= c2.size()) {
                        return false;
                    }
                    this.f6726d = 0;
                }
                h hVar = c2.get(this.f6725c);
                Class<?> cls = k2.get(this.f6726d);
                this.f6732j = new w(this.f6724b.b(), hVar, this.f6724b.l(), this.f6724b.n(), this.f6724b.f(), this.f6724b.b(cls), cls, this.f6724b.i());
                this.f6731i = this.f6724b.d().a(this.f6732j);
                File file = this.f6731i;
                if (file != null) {
                    this.f6727e = hVar;
                    this.f6728f = this.f6724b.a(file);
                    this.f6729g = 0;
                }
            } else {
                this.f6730h = null;
                while (!z && b()) {
                    List<n<File, ?>> list = this.f6728f;
                    int i2 = this.f6729g;
                    this.f6729g = i2 + 1;
                    this.f6730h = list.get(i2).a(this.f6731i, this.f6724b.n(), this.f6724b.f(), this.f6724b.i());
                    if (this.f6730h != null && this.f6724b.c(this.f6730h.f6872c.a())) {
                        this.f6730h.f6872c.a(this.f6724b.j(), this);
                        z = true;
                    }
                }
                return z;
            }
        }
    }

    @Override // d.b.a.q.p.e
    public void cancel() {
        n.a<?> aVar = this.f6730h;
        if (aVar != null) {
            aVar.f6872c.cancel();
        }
    }

    @Override // d.b.a.q.o.d.a
    public void a(Object obj) {
        this.f6723a.a(this.f6727e, obj, this.f6730h.f6872c, a.RESOURCE_DISK_CACHE, this.f6732j);
    }

    @Override // d.b.a.q.o.d.a
    public void a(@g0 Exception exc) {
        this.f6723a.a(this.f6732j, exc, this.f6730h.f6872c, a.RESOURCE_DISK_CACHE);
    }
}
