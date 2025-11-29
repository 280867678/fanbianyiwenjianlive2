package com.bumptech.glide;

import android.content.Context;
import android.content.ContextWrapper;
import android.widget.ImageView;
import com.bumptech.glide.ComponentCallbacks2C3436c;
import com.bumptech.glide.load.p274o.C3633k;
import com.bumptech.glide.load.p274o.p275a0.AbstractC3554b;
import com.bumptech.glide.p291r.AbstractC3911e;
import com.bumptech.glide.p291r.C3912f;
import com.bumptech.glide.p291r.p292j.AbstractC3927j;
import com.bumptech.glide.p291r.p292j.C3922f;
import java.util.List;
import java.util.Map;

/* renamed from: com.bumptech.glide.e */
/* loaded from: classes.dex */
public class C3444e extends ContextWrapper {

    /* renamed from: a */
    static final AbstractC3852m<?, ?> f13874a = new C3435b();

    /* renamed from: b */
    private final AbstractC3554b f13875b;

    /* renamed from: c */
    private final C3484j f13876c;

    /* renamed from: d */
    private final C3922f f13877d;

    /* renamed from: e */
    private final ComponentCallbacks2C3436c.AbstractC3437a f13878e;

    /* renamed from: f */
    private final List<AbstractC3911e<Object>> f13879f;

    /* renamed from: g */
    private final Map<Class<?>, AbstractC3852m<?, ?>> f13880g;

    /* renamed from: h */
    private final C3633k f13881h;

    /* renamed from: i */
    private final C3445f f13882i;

    /* renamed from: j */
    private final int f13883j;

    /* renamed from: k */
    private C3912f f13884k;

    public C3444e(Context context, AbstractC3554b abstractC3554b, C3484j c3484j, C3922f c3922f, ComponentCallbacks2C3436c.AbstractC3437a abstractC3437a, Map<Class<?>, AbstractC3852m<?, ?>> map, List<AbstractC3911e<Object>> list, C3633k c3633k, C3445f c3445f, int i) {
        super(context.getApplicationContext());
        this.f13875b = abstractC3554b;
        this.f13876c = c3484j;
        this.f13877d = c3922f;
        this.f13878e = abstractC3437a;
        this.f13879f = list;
        this.f13880g = map;
        this.f13881h = c3633k;
        this.f13882i = c3445f;
        this.f13883j = i;
    }

    /* renamed from: a */
    public <X> AbstractC3927j<ImageView, X> m14161a(ImageView imageView, Class<X> cls) {
        return this.f13877d.m13037a(imageView, cls);
    }

    /* renamed from: b */
    public AbstractC3554b m14160b() {
        return this.f13875b;
    }

    /* renamed from: c */
    public List<AbstractC3911e<Object>> m14159c() {
        return this.f13879f;
    }

    /* renamed from: d */
    public synchronized C3912f m14158d() {
        if (this.f13884k == null) {
            this.f13884k = this.f13878e.mo14162a().mo7633O();
        }
        return this.f13884k;
    }

    /* renamed from: e */
    public <T> AbstractC3852m<?, T> m14157e(Class<T> cls) {
        AbstractC3852m<?, T> abstractC3852m = (AbstractC3852m<?, T>) this.f13880g.get(cls);
        if (abstractC3852m == null) {
            for (Map.Entry<Class<?>, AbstractC3852m<?, ?>> entry : this.f13880g.entrySet()) {
                if (entry.getKey().isAssignableFrom(cls)) {
                    abstractC3852m = (AbstractC3852m<?, T>) entry.getValue();
                }
            }
        }
        return abstractC3852m == null ? (AbstractC3852m<?, T>) f13874a : abstractC3852m;
    }

    /* renamed from: f */
    public C3633k m14156f() {
        return this.f13881h;
    }

    /* renamed from: g */
    public C3445f m14155g() {
        return this.f13882i;
    }

    /* renamed from: h */
    public int m14154h() {
        return this.f13883j;
    }

    /* renamed from: i */
    public C3484j m14153i() {
        return this.f13876c;
    }
}
