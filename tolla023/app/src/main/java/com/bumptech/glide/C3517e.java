package com.bumptech.glide;

import android.content.Context;
import android.content.ContextWrapper;
import android.widget.ImageView;
import com.bumptech.glide.ComponentCallbacks2C3509c;
import com.bumptech.glide.load.p279o.C3706k;
import com.bumptech.glide.load.p279o.p280a0.AbstractC3627b;
import com.bumptech.glide.p296r.AbstractC3984e;
import com.bumptech.glide.p296r.C3985f;
import com.bumptech.glide.p296r.p297j.AbstractC4000j;
import com.bumptech.glide.p296r.p297j.C3995f;
import java.util.List;
import java.util.Map;

/* renamed from: com.bumptech.glide.e */
/* loaded from: classes.dex */
public class C3517e extends ContextWrapper {

    /* renamed from: a */
    static final AbstractC3925m<?, ?> f14047a = new C3508b();

    /* renamed from: b */
    private final AbstractC3627b f14048b;

    /* renamed from: c */
    private final C3557j f14049c;

    /* renamed from: d */
    private final C3995f f14050d;

    /* renamed from: e */
    private final ComponentCallbacks2C3509c.AbstractC3510a f14051e;

    /* renamed from: f */
    private final List<AbstractC3984e<Object>> f14052f;

    /* renamed from: g */
    private final Map<Class<?>, AbstractC3925m<?, ?>> f14053g;

    /* renamed from: h */
    private final C3706k f14054h;

    /* renamed from: i */
    private final C3518f f14055i;

    /* renamed from: j */
    private final int f14056j;

    /* renamed from: k */
    private C3985f f14057k;

    public C3517e(Context context, AbstractC3627b abstractC3627b, C3557j c3557j, C3995f c3995f, ComponentCallbacks2C3509c.AbstractC3510a abstractC3510a, Map<Class<?>, AbstractC3925m<?, ?>> map, List<AbstractC3984e<Object>> list, C3706k c3706k, C3518f c3518f, int i) {
        super(context.getApplicationContext());
        this.f14048b = abstractC3627b;
        this.f14049c = c3557j;
        this.f14050d = c3995f;
        this.f14051e = abstractC3510a;
        this.f14052f = list;
        this.f14053g = map;
        this.f14054h = c3706k;
        this.f14055i = c3518f;
        this.f14056j = i;
    }

    /* renamed from: a */
    public <X> AbstractC4000j<ImageView, X> m15072a(ImageView imageView, Class<X> cls) {
        return this.f14050d.m13948a(imageView, cls);
    }

    /* renamed from: b */
    public AbstractC3627b m15071b() {
        return this.f14048b;
    }

    /* renamed from: c */
    public List<AbstractC3984e<Object>> m15070c() {
        return this.f14052f;
    }

    /* renamed from: d */
    public synchronized C3985f m15069d() {
        if (this.f14057k == null) {
            this.f14057k = this.f14051e.mo15073a().mo8446Q();
        }
        return this.f14057k;
    }

    /* renamed from: e */
    public <T> AbstractC3925m<?, T> m15068e(Class<T> cls) {
        AbstractC3925m<?, T> abstractC3925m = (AbstractC3925m<?, T>) this.f14053g.get(cls);
        if (abstractC3925m == null) {
            for (Map.Entry<Class<?>, AbstractC3925m<?, ?>> entry : this.f14053g.entrySet()) {
                if (entry.getKey().isAssignableFrom(cls)) {
                    abstractC3925m = (AbstractC3925m<?, T>) entry.getValue();
                }
            }
        }
        return abstractC3925m == null ? (AbstractC3925m<?, T>) f14047a : abstractC3925m;
    }

    /* renamed from: f */
    public C3706k m15067f() {
        return this.f14054h;
    }

    /* renamed from: g */
    public C3518f m15066g() {
        return this.f14055i;
    }

    /* renamed from: h */
    public int m15065h() {
        return this.f14056j;
    }

    /* renamed from: i */
    public C3557j m15064i() {
        return this.f14049c;
    }
}
