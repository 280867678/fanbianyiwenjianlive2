package tencent.p085c2;

import java.util.List;
import java.util.Map;
import tencent.p085c2.Glide;
import tencent.p085c2.GlideExperiments;
import tencent.p305j2.Engine;
import tencent.p336k2.ArrayPool;
import tencent.p336k2.BitmapPool;
import tencent.p367l2.DiskCache;
import tencent.p367l2.MemoryCache;
import tencent.p367l2.MemorySizeCalculator;
import tencent.p398m2.GlideExecutor;
import tencent.p643u.ArrayMap;
import tencent.p708w2.ConnectivityMonitorFactory;
import tencent.p708w2.RequestManagerRetriever;
import tencent.p801z2.RequestListener;

/* renamed from: tencent.c2.d */
/* loaded from: classes.dex */
public final class GlideBuilder {

    /* renamed from: c */
    public Engine f6427c;

    /* renamed from: d */
    public BitmapPool f6428d;

    /* renamed from: e */
    public ArrayPool f6429e;

    /* renamed from: f */
    public MemoryCache f6430f;

    /* renamed from: g */
    public GlideExecutor f6431g;

    /* renamed from: h */
    public GlideExecutor f6432h;

    /* renamed from: i */
    public DiskCache.AbstractC3020a f6433i;

    /* renamed from: j */
    public MemorySizeCalculator f6434j;

    /* renamed from: k */
    public ConnectivityMonitorFactory f6435k;

    /* renamed from: n */
    public RequestManagerRetriever.AbstractC6044b f6438n;

    /* renamed from: o */
    public GlideExecutor f6439o;

    /* renamed from: p */
    public List<RequestListener<Object>> f6440p;

    /* renamed from: a */
    public final Map<Class<?>, TransitionOptions<?, ?>> f6425a = new ArrayMap();

    /* renamed from: b */
    public final GlideExperiments.C1230a f6426b = new GlideExperiments.C1230a();

    /* renamed from: l */
    public int f6436l = 4;

    /* renamed from: m */
    public Glide.AbstractC1225a f6437m = new C1226a(this);

    /* compiled from: GlideBuilder.java */
    /* renamed from: tencent.c2.d$a */
    /* loaded from: classes.dex */
    public class C1226a implements Glide.AbstractC1225a {
        public C1226a(GlideBuilder dVar) {
        }
    }

    /* compiled from: GlideBuilder.java */
    /* renamed from: tencent.c2.d$b */
    /* loaded from: classes.dex */
    public static final class C1227b {
    }

    /* compiled from: GlideBuilder.java */
    /* renamed from: tencent.c2.d$c */
    /* loaded from: classes.dex */
    public static final class C1228c {
    }

    /* compiled from: GlideBuilder.java */
    /* renamed from: tencent.c2.d$d */
    /* loaded from: classes.dex */
    public static final class C1229d {
    }
}
