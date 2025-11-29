package com.bumptech.glide;

import android.content.Context;
import android.content.ContextWrapper;
import android.widget.ImageView;
import com.bumptech.glide.ComponentCallbacks2C3418c;
import com.bumptech.glide.load.p275o.C3615k;
import com.bumptech.glide.load.p275o.p276a0.AbstractC3536b;
import com.bumptech.glide.p292r.AbstractC3893e;
import com.bumptech.glide.p292r.C3894f;
import com.bumptech.glide.p292r.p293j.AbstractC3909j;
import com.bumptech.glide.p292r.p293j.C3904f;
import java.util.List;
import java.util.Map;

/* renamed from: com.bumptech.glide.e */
/* loaded from: classes.dex */
public class C3426e extends ContextWrapper {

    /* renamed from: a */
    static final AbstractC3834m<?, ?> f13868a = new C3417b();

    /* renamed from: b */
    private final AbstractC3536b f13869b;

    /* renamed from: c */
    private final C3466j f13870c;

    /* renamed from: d */
    private final C3904f f13871d;

    /* renamed from: e */
    private final ComponentCallbacks2C3418c.AbstractC3419a f13872e;

    /* renamed from: f */
    private final List<AbstractC3893e<Object>> f13873f;

    /* renamed from: g */
    private final Map<Class<?>, AbstractC3834m<?, ?>> f13874g;

    /* renamed from: h */
    private final C3615k f13875h;

    /* renamed from: i */
    private final C3427f f13876i;

    /* renamed from: j */
    private final int f13877j;

    /* renamed from: k */
    private C3894f f13878k;

    public C3426e(Context context, AbstractC3536b abstractC3536b, C3466j c3466j, C3904f c3904f, ComponentCallbacks2C3418c.AbstractC3419a abstractC3419a, Map<Class<?>, AbstractC3834m<?, ?>> map, List<AbstractC3893e<Object>> list, C3615k c3615k, C3427f c3427f, int i) {
        super(context.getApplicationContext());
        this.f13869b = abstractC3536b;
        this.f13870c = c3466j;
        this.f13871d = c3904f;
        this.f13872e = abstractC3419a;
        this.f13873f = list;
        this.f13874g = map;
        this.f13875h = c3615k;
        this.f13876i = c3427f;
        this.f13877j = i;
    }

    /* renamed from: a */
    public <X> AbstractC3909j<ImageView, X> mo12736a(ImageView imageView, Class<X> cls) {
        return this.f13871d.mo13686a(imageView, cls);
    }

    /* renamed from: b */
    public AbstractC3536b mo12737b() {
        return this.f13869b;
    }

    /* renamed from: c */
    public List<AbstractC3893e<Object>> mo12738c() {
        return this.f13873f;
    }

    /* renamed from: d */
    public synchronized C3894f mo12739d() {
        if (this.f13878k == null) {
            this.f13878k = this.f13872e.mo12728a().mo13611O();
        }
        return this.f13878k;
    }

    /* renamed from: e */
    public <T> AbstractC3834m<?, T> mo12740e(Class<T> cls) {
        AbstractC3834m<?, T> abstractC3834m = (AbstractC3834m<?, T>) this.f13874g.get(cls);
        if (abstractC3834m == null) {
            for (Map.Entry<Class<?>, AbstractC3834m<?, ?>> entry : this.f13874g.entrySet()) {
                if (entry.getKey().isAssignableFrom(cls)) {
                    abstractC3834m = (AbstractC3834m<?, T>) entry.getValue();
                }
            }
        }
        return abstractC3834m == null ? (AbstractC3834m<?, T>) f13868a : abstractC3834m;
    }

    /* renamed from: f */
    public C3615k mo12741f() {
        return this.f13875h;
    }

    /* renamed from: g */
    public C3427f mo12742g() {
        return this.f13876i;
    }

    /* renamed from: h */
    public int mo12743h() {
        return this.f13877j;
    }

    /* renamed from: i */
    public C3466j mo12744i() {
        return this.f13870c;
    }
}
