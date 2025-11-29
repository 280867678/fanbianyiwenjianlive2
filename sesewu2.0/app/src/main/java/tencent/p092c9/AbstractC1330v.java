package tencent.p092c9;

import com.umeng.commonsdk.proguard.UMCommonContent;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;
import tencent.p149e2.StandardGifDecoder;

/* compiled from: ImmutableMultimap.java */
/* renamed from: tencent.c9.v */
/* loaded from: classes.dex */
public abstract class AbstractC1330v<K, V> extends BaseImmutableMultimap<K, V> implements Serializable {
    private static final long serialVersionUID = 0;

    /* renamed from: d */
    public final transient ImmutableMap<K, ? extends ImmutableCollection<V>> f6759d;

    /* renamed from: e */
    public final transient int f6760e;

    /* compiled from: ImmutableMultimap.java */
    /* renamed from: tencent.c9.v$a */
    /* loaded from: classes.dex */
    public static class C1331a<K, V> {

        /* renamed from: a */
        public Map<K, Collection<V>> f6761a = new C1306l();
    }

    /* compiled from: ImmutableMultimap.java */
    /* renamed from: tencent.c9.v$b */
    /* loaded from: classes.dex */
    public static class C1332b {

        /* renamed from: a */
        public static final C1324r0<AbstractC1330v> f6762a;

        /* renamed from: b */
        public static final C1324r0<AbstractC1330v> f6763b;

        static {
            try {
                f6762a = new C1324r0<>(AbstractC1330v.class.getDeclaredField(UMCommonContent.f4350am), null);
                try {
                    f6763b = new C1324r0<>(AbstractC1330v.class.getDeclaredField(StandardGifDecoder.f8180u), null);
                } catch (NoSuchFieldException e) {
                    throw new AssertionError(e);
                }
            } catch (NoSuchFieldException e2) {
                throw new AssertionError(e2);
            }
        }
    }

    public AbstractC1330v(ImmutableMap<K, ? extends ImmutableCollection<V>> tVar, int i) {
        this.f6759d = tVar;
        this.f6760e = i;
    }

    @Override // tencent.p092c9.AbstractMultimap, tencent.p092c9.Multimap
    /* renamed from: a */
    public Map mo9401a() {
        return this.f6759d;
    }

    @Override // tencent.p092c9.AbstractMultimap
    /* renamed from: b */
    public boolean mo9400b(@NullableDecl Object obj) {
        return obj != null && super.mo9400b(obj);
    }

    @Override // tencent.p092c9.AbstractMultimap
    /* renamed from: c */
    public Map<K, Collection<V>> mo9399c() {
        throw new AssertionError("should never be called");
    }

    @Override // tencent.p092c9.Multimap
    @Deprecated
    public void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // tencent.p092c9.AbstractMultimap
    /* renamed from: d */
    public Set<K> mo9398d() {
        throw new AssertionError("unreachable");
    }

    @Override // tencent.p092c9.AbstractMultimap
    /* renamed from: e */
    public Iterator mo9397e() {
        return new ImmutableMultimap(this);
    }

    @Override // tencent.p092c9.Multimap
    public int size() {
        return this.f6760e;
    }
}
