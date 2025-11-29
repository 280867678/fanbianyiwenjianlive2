package d.b.a;

import a.b.a.g0;
import a.b.a.w0;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Handler;
import android.os.Looper;
import android.widget.ImageView;
import com.stub.StubApp;
import d.b.a.q.p.j;
import d.b.a.q.p.z.b;
import d.b.a.u.g;
import d.b.a.u.k.i;
import d.b.a.u.k.p;
import java.util.Map;

/* compiled from: GlideContext.java */
/* loaded from: classes.dex */
public class e extends ContextWrapper {
    @w0

    /* renamed from: i  reason: collision with root package name */
    static final m<?, ?> f6254i = new b();

    /* renamed from: a  reason: collision with root package name */
    private final Handler f6255a = new Handler(Looper.getMainLooper());

    /* renamed from: b  reason: collision with root package name */
    private final b f6256b;

    /* renamed from: c  reason: collision with root package name */
    private final j f6257c;

    /* renamed from: d  reason: collision with root package name */
    private final i f6258d;

    /* renamed from: e  reason: collision with root package name */
    private final g f6259e;

    /* renamed from: f  reason: collision with root package name */
    private final Map<Class<?>, m<?, ?>> f6260f;

    /* renamed from: g  reason: collision with root package name */
    private final j f6261g;

    /* renamed from: h  reason: collision with root package name */
    private final int f6262h;

    public e(@g0 Context context, @g0 b bVar, @g0 j jVar, @g0 i iVar, @g0 g gVar, @g0 Map<Class<?>, m<?, ?>> map, @g0 j jVar2, int i2) {
        super(StubApp.getOrigApplicationContext(context.getApplicationContext()));
        this.f6256b = bVar;
        this.f6257c = jVar;
        this.f6258d = iVar;
        this.f6259e = gVar;
        this.f6260f = map;
        this.f6261g = jVar2;
        this.f6262h = i2;
    }

    @g0
    public <T> m<?, T> a(@g0 Class<T> cls) {
        m<?, T> mVar = (m<?, T>) this.f6260f.get(cls);
        if (mVar == null) {
            for (Map.Entry<Class<?>, m<?, ?>> entry : this.f6260f.entrySet()) {
                if (entry.getKey().isAssignableFrom(cls)) {
                    mVar = (m<?, T>) entry.getValue();
                }
            }
        }
        return mVar == null ? (m<?, T>) f6254i : mVar;
    }

    public g b() {
        return this.f6259e;
    }

    @g0
    public j c() {
        return this.f6261g;
    }

    public int d() {
        return this.f6262h;
    }

    @g0
    public Handler e() {
        return this.f6255a;
    }

    @g0
    public j f() {
        return this.f6257c;
    }

    @g0
    public <X> p<ImageView, X> a(@g0 ImageView imageView, @g0 Class<X> cls) {
        return this.f6258d.a(imageView, cls);
    }

    @g0
    public b a() {
        return this.f6256b;
    }
}
