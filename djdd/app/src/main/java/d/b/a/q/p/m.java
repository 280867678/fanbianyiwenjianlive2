package d.b.a.q.p;

import a.b.a.g0;
import d.b.a.q.h;
import d.b.a.q.k;
import d.b.a.q.n;
import d.b.a.w.j;
import java.security.MessageDigest;
import java.util.Map;

/* compiled from: EngineKey.java */
/* loaded from: classes.dex */
class m implements h {

    /* renamed from: a  reason: collision with root package name */
    private final Object f6685a;

    /* renamed from: b  reason: collision with root package name */
    private final int f6686b;

    /* renamed from: c  reason: collision with root package name */
    private final int f6687c;

    /* renamed from: d  reason: collision with root package name */
    private final Class<?> f6688d;

    /* renamed from: e  reason: collision with root package name */
    private final Class<?> f6689e;

    /* renamed from: f  reason: collision with root package name */
    private final h f6690f;

    /* renamed from: g  reason: collision with root package name */
    private final Map<Class<?>, n<?>> f6691g;

    /* renamed from: h  reason: collision with root package name */
    private final k f6692h;

    /* renamed from: i  reason: collision with root package name */
    private int f6693i;

    /* JADX INFO: Access modifiers changed from: package-private */
    public m(Object obj, h hVar, int i2, int i3, Map<Class<?>, n<?>> map, Class<?> cls, Class<?> cls2, k kVar) {
        this.f6685a = j.a(obj);
        this.f6690f = (h) j.a(hVar, "Signature must not be null");
        this.f6686b = i2;
        this.f6687c = i3;
        this.f6691g = (Map) j.a(map);
        this.f6688d = (Class) j.a(cls, "Resource class must not be null");
        this.f6689e = (Class) j.a(cls2, "Transcode class must not be null");
        this.f6692h = (k) j.a(kVar);
    }

    @Override // d.b.a.q.h
    public void a(@g0 MessageDigest messageDigest) {
        throw new UnsupportedOperationException();
    }

    @Override // d.b.a.q.h
    public boolean equals(Object obj) {
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return this.f6685a.equals(mVar.f6685a) && this.f6690f.equals(mVar.f6690f) && this.f6687c == mVar.f6687c && this.f6686b == mVar.f6686b && this.f6691g.equals(mVar.f6691g) && this.f6688d.equals(mVar.f6688d) && this.f6689e.equals(mVar.f6689e) && this.f6692h.equals(mVar.f6692h);
    }

    @Override // d.b.a.q.h
    public int hashCode() {
        if (this.f6693i == 0) {
            this.f6693i = this.f6685a.hashCode();
            this.f6693i = (this.f6693i * 31) + this.f6690f.hashCode();
            this.f6693i = (this.f6693i * 31) + this.f6686b;
            this.f6693i = (this.f6693i * 31) + this.f6687c;
            this.f6693i = (this.f6693i * 31) + this.f6691g.hashCode();
            this.f6693i = (this.f6693i * 31) + this.f6688d.hashCode();
            this.f6693i = (this.f6693i * 31) + this.f6689e.hashCode();
            this.f6693i = (this.f6693i * 31) + this.f6692h.hashCode();
        }
        return this.f6693i;
    }

    public String toString() {
        return "EngineKey{model=" + this.f6685a + ", width=" + this.f6686b + ", height=" + this.f6687c + ", resourceClass=" + this.f6688d + ", transcodeClass=" + this.f6689e + ", signature=" + this.f6690f + ", hashCode=" + this.f6693i + ", transformations=" + this.f6691g + ", options=" + this.f6692h + '}';
    }
}
