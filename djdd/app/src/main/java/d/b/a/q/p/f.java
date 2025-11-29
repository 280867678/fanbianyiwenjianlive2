package d.b.a.q.p;

import d.b.a.e;
import d.b.a.i;
import d.b.a.j;
import d.b.a.q.d;
import d.b.a.q.h;
import d.b.a.q.k;
import d.b.a.q.m;
import d.b.a.q.p.a0.a;
import d.b.a.q.p.g;
import d.b.a.q.p.z.b;
import d.b.a.q.q.n;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: DecodeHelper.java */
/* loaded from: classes.dex */
public final class f<Transcode> {

    /* renamed from: a  reason: collision with root package name */
    private final List<n.a<?>> f6607a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private final List<h> f6608b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    private e f6609c;

    /* renamed from: d  reason: collision with root package name */
    private Object f6610d;

    /* renamed from: e  reason: collision with root package name */
    private int f6611e;

    /* renamed from: f  reason: collision with root package name */
    private int f6612f;

    /* renamed from: g  reason: collision with root package name */
    private Class<?> f6613g;

    /* renamed from: h  reason: collision with root package name */
    private g.e f6614h;

    /* renamed from: i  reason: collision with root package name */
    private k f6615i;

    /* renamed from: j  reason: collision with root package name */
    private Map<Class<?>, d.b.a.q.n<?>> f6616j;

    /* renamed from: k  reason: collision with root package name */
    private Class<Transcode> f6617k;
    private boolean l;
    private boolean m;
    private h n;
    private i o;
    private i p;
    private boolean q;
    private boolean r;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    public <R> void a(e eVar, Object obj, h hVar, int i2, int i3, i iVar, Class<?> cls, Class<R> cls2, i iVar2, k kVar, Map<Class<?>, d.b.a.q.n<?>> map, boolean z, boolean z2, g.e eVar2) {
        this.f6609c = eVar;
        this.f6610d = obj;
        this.n = hVar;
        this.f6611e = i2;
        this.f6612f = i3;
        this.p = iVar;
        this.f6613g = cls;
        this.f6614h = eVar2;
        this.f6617k = cls2;
        this.o = iVar2;
        this.f6615i = kVar;
        this.f6616j = map;
        this.q = z;
        this.r = z2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b b() {
        return this.f6609c.a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    public boolean c(Class<?> cls) {
        return a((Class) cls) != null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a d() {
        return this.f6614h.a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public i e() {
        return this.p;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int f() {
        return this.f6612f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List<n.a<?>> g() {
        if (!this.l) {
            this.l = true;
            this.f6607a.clear();
            List a2 = this.f6609c.f().a((j) this.f6610d);
            int size = a2.size();
            for (int i2 = 0; i2 < size; i2++) {
                n.a<?> a3 = ((n) a2.get(i2)).a(this.f6610d, this.f6611e, this.f6612f, this.f6615i);
                if (a3 != null) {
                    this.f6607a.add(a3);
                }
            }
        }
        return this.f6607a;
    }

    Class<?> h() {
        return this.f6610d.getClass();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public k i() {
        return this.f6615i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public i j() {
        return this.o;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List<Class<?>> k() {
        return this.f6609c.f().b(this.f6610d.getClass(), this.f6613g, this.f6617k);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public h l() {
        return this.n;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Class<?> m() {
        return (Class<Transcode>) this.f6617k;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int n() {
        return this.f6611e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean o() {
        return this.r;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public <Z> d.b.a.q.n<Z> b(Class<Z> cls) {
        d.b.a.q.n<Z> nVar = (d.b.a.q.n<Z>) this.f6616j.get(cls);
        if (nVar == null) {
            Iterator<Map.Entry<Class<?>, d.b.a.q.n<?>>> it = this.f6616j.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry<Class<?>, d.b.a.q.n<?>> next = it.next();
                if (next.getKey().isAssignableFrom(cls)) {
                    nVar = (d.b.a.q.n<Z>) next.getValue();
                    break;
                }
            }
        }
        if (nVar != null) {
            return nVar;
        }
        if (!this.f6616j.isEmpty() || !this.q) {
            return d.b.a.q.r.b.a();
        }
        throw new IllegalArgumentException("Missing transformation for " + cls + ". If you wish to ignore unknown resource types, use the optional transformation methods.");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List<h> c() {
        if (!this.m) {
            this.m = true;
            this.f6608b.clear();
            List<n.a<?>> g2 = g();
            int size = g2.size();
            for (int i2 = 0; i2 < size; i2++) {
                n.a<?> aVar = g2.get(i2);
                if (!this.f6608b.contains(aVar.f6870a)) {
                    this.f6608b.add(aVar.f6870a);
                }
                for (int i3 = 0; i3 < aVar.f6871b.size(); i3++) {
                    if (!this.f6608b.contains(aVar.f6871b.get(i3))) {
                        this.f6608b.add(aVar.f6871b.get(i3));
                    }
                }
            }
        }
        return this.f6608b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean b(u<?> uVar) {
        return this.f6609c.f().b(uVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a() {
        this.f6609c = null;
        this.f6610d = null;
        this.n = null;
        this.f6613g = null;
        this.f6617k = null;
        this.f6615i = null;
        this.o = null;
        this.f6616j = null;
        this.p = null;
        this.f6607a.clear();
        this.l = false;
        this.f6608b.clear();
        this.m = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public <Data> s<Data, ?, Transcode> a(Class<Data> cls) {
        return this.f6609c.f().a(cls, this.f6613g, this.f6617k);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public <Z> m<Z> a(u<Z> uVar) {
        return this.f6609c.f().a((u) uVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List<n<File, ?>> a(File file) throws j.c {
        return this.f6609c.f().a((j) file);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean a(h hVar) {
        List<n.a<?>> g2 = g();
        int size = g2.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (g2.get(i2).f6870a.equals(hVar)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public <X> d<X> a(X x) throws j.e {
        return this.f6609c.f().c(x);
    }
}
