package com.bumptech.glide;

import android.content.Context;
import android.content.ContextWrapper;
import android.widget.ImageView;
import com.bumptech.glide.load.p245b.Engine;
import com.bumptech.glide.load.p245b.p246a.ArrayPool;
import com.bumptech.glide.p237e.RequestListener;
import com.bumptech.glide.p237e.RequestOptions;
import com.bumptech.glide.p237e.p238a.ImageViewTargetFactory;
import com.bumptech.glide.p237e.p238a.ViewTarget;
import java.util.List;
import java.util.Map;

/* renamed from: com.bumptech.glide.e */
/* loaded from: classes.dex */
public class GlideContext extends ContextWrapper {

    /* renamed from: a */
    static final TransitionOptions<?, ?> f13500a = new GenericTransitionOptions();

    /* renamed from: b */
    private final ArrayPool f13501b;

    /* renamed from: c */
    private final Registry f13502c;

    /* renamed from: d */
    private final ImageViewTargetFactory f13503d;

    /* renamed from: e */
    private final RequestOptions f13504e;

    /* renamed from: f */
    private final List<RequestListener<Object>> f13505f;

    /* renamed from: g */
    private final Map<Class<?>, TransitionOptions<?, ?>> f13506g;

    /* renamed from: h */
    private final Engine f13507h;

    /* renamed from: i */
    private final boolean f13508i;

    /* renamed from: j */
    private final int f13509j;

    public GlideContext(Context context, ArrayPool bVar, Registry hVar, ImageViewTargetFactory eVar, RequestOptions hVar2, Map<Class<?>, TransitionOptions<?, ?>> map, List<RequestListener<Object>> list, Engine kVar, boolean z, int i) {
        super(context.getApplicationContext());
        this.f13501b = bVar;
        this.f13502c = hVar;
        this.f13503d = eVar;
        this.f13504e = hVar2;
        this.f13505f = list;
        this.f13506g = map;
        this.f13507h = kVar;
        this.f13508i = z;
        this.f13509j = i;
    }

    /* renamed from: a */
    public List<RequestListener<Object>> m11430a() {
        return this.f13505f;
    }

    /* renamed from: b */
    public RequestOptions m11427b() {
        return this.f13504e;
    }

    /* renamed from: a */
    public <T> TransitionOptions<?, T> m11428a(Class<T> cls) {
        TransitionOptions<?, T> kVar = (TransitionOptions<?, T>) this.f13506g.get(cls);
        if (kVar == null) {
            for (Map.Entry<Class<?>, TransitionOptions<?, ?>> entry : this.f13506g.entrySet()) {
                if (entry.getKey().isAssignableFrom(cls)) {
                    kVar = (TransitionOptions<?, T>) entry.getValue();
                }
            }
        }
        return kVar == null ? (TransitionOptions<?, T>) f13500a : kVar;
    }

    /* renamed from: a */
    public <X> ViewTarget<ImageView, X> m11429a(ImageView imageView, Class<X> cls) {
        return this.f13503d.m11354a(imageView, cls);
    }

    /* renamed from: c */
    public Engine m11426c() {
        return this.f13507h;
    }

    /* renamed from: d */
    public Registry m11425d() {
        return this.f13502c;
    }

    /* renamed from: e */
    public int m11424e() {
        return this.f13509j;
    }

    /* renamed from: f */
    public ArrayPool m11423f() {
        return this.f13501b;
    }

    /* renamed from: g */
    public boolean m11422g() {
        return this.f13508i;
    }
}
