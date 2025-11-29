package kotlin.collections;

import android.support.p014f.C0460a;
import com.amazonaws.mobileconnectors.p091s3.transferutility.TransferTable;
import java.util.AbstractMap;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import kotlin.AbstractC19148ah;
import kotlin.AbstractC19741t;
import kotlin.jvm.internal.p510a.AbstractC19556g;
import org.jetbrains.annotations.AbstractC21187e;

@AbstractC19148ah(m14484a = "1.1")
@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0006\b'\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u00032\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u0004B\u0007\b\u0004¢\u0006\u0002\u0010\u0005J\u001f\u0010\u0006\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0007\u001a\u00028\u00002\u0006\u0010\b\u001a\u00028\u0001H&¢\u0006\u0002\u0010\t¨\u0006\n"}, m10020e = {"Lkotlin/collections/AbstractMutableMap;", "K", C0460a.f1906el, "", "Ljava/util/AbstractMap;", "()V", "put", TransferTable.f7663g, "value", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "kotlin-stdlib"})
/* renamed from: kotlin.collections.h */
/* loaded from: classes.dex */
public abstract class AbstractC19268h<K, V> extends AbstractMap<K, V> implements Map<K, V>, AbstractC19556g {
    /* renamed from: a */
    public abstract Set m13550a();

    @Override // java.util.AbstractMap, java.util.Map
    @AbstractC21187e
    public abstract V put(K k, V v);

    protected AbstractC19268h() {
    }

    /* renamed from: b */
    public Set m13549b() {
        return super.keySet();
    }

    /* renamed from: c */
    public int m13548c() {
        return super.size();
    }

    /* renamed from: d */
    public Collection m13547d() {
        return super.values();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        return m13550a();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<K> keySet() {
        return m13549b();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return m13548c();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection<V> values() {
        return m13547d();
    }
}
