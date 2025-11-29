package tencent.p085c2;

import android.content.Context;
import android.content.ContextWrapper;
import java.util.List;
import java.util.Map;
import tencent.p023a3.ImageViewTargetFactory;
import tencent.p085c2.Glide;
import tencent.p305j2.Engine;
import tencent.p336k2.ArrayPool;
import tencent.p801z2.RequestListener;
import tencent.p801z2.RequestOptions;

/* renamed from: tencent.c2.e */
/* loaded from: classes.dex */
public class GlideContext extends ContextWrapper {

    /* renamed from: k */
    public static final TransitionOptions<?, ?> f6441k = new GenericTransitionOptions();

    /* renamed from: a */
    public final ArrayPool f6442a;

    /* renamed from: b */
    public final Registry f6443b;

    /* renamed from: c */
    public final ImageViewTargetFactory f6444c;

    /* renamed from: d */
    public final Glide.AbstractC1225a f6445d;

    /* renamed from: e */
    public final List<RequestListener<Object>> f6446e;

    /* renamed from: f */
    public final Map<Class<?>, TransitionOptions<?, ?>> f6447f;

    /* renamed from: g */
    public final Engine f6448g;

    /* renamed from: h */
    public final GlideExperiments f6449h;

    /* renamed from: i */
    public final int f6450i;

    /* renamed from: j */
    public RequestOptions f6451j;

    public GlideContext(Context context, ArrayPool bVar, Registry hVar, ImageViewTargetFactory fVar, Glide.AbstractC1225a aVar, Map<Class<?>, TransitionOptions<?, ?>> map, List<RequestListener<Object>> list, Engine lVar, GlideExperiments fVar2, int i) {
        super(context.getApplicationContext());
        this.f6442a = bVar;
        this.f6443b = hVar;
        this.f6444c = fVar;
        this.f6445d = aVar;
        this.f6446e = list;
        this.f6447f = map;
        this.f6448g = lVar;
        this.f6449h = fVar2;
        this.f6450i = i;
    }
}
