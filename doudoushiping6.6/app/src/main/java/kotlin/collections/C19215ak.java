package kotlin.collections;

import android.support.p014f.C0460a;
import com.one.cucumber.constants.C8899c;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.AbstractC19145ae;
import kotlin.AbstractC19148ah;
import kotlin.AbstractC19741t;
import kotlin.TypeCastException;
import kotlin.internal.AbstractC19477f;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.internal.C19576ar;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.p509a.AbstractC19518b;
import org.jetbrains.annotations.AbstractC21186d;

@AbstractC19741t(m10024a = 5, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000&\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010&\n\u0000\u001a0\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\u00030\u0001\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u0002*\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00020\u0005H\u0007\u001aW\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\b0\u0007\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\t\"\u0004\b\u0002\u0010\b*\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\t0\u00072\u001e\u0010\n\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\t0\f\u0012\u0004\u0012\u0002H\b0\u000bH\u0081\b¨\u0006\r"}, m10020e = {"eachCount", "", "K", "", C0460a.f1912er, "Lkotlin/collections/Grouping;", "mapValuesInPlace", "", "R", C0460a.f1906el, C8899c.C8901b.f28961f, "Lkotlin/Function1;", "", "kotlin-stdlib"}, m10019f = "kotlin/collections/GroupingKt", m10017h = 1)
/* renamed from: kotlin.collections.ak */
/* loaded from: classes.dex */
class C19215ak {
    @AbstractC19148ah(m14484a = "1.1")
    @AbstractC21186d
    /* renamed from: a */
    public static final <T, K> Map<K, Integer> m13804a(@AbstractC21186d AbstractC19213ai<T, ? extends K> eachCount) {
        C19563ae.m10736f(eachCount, "$this$eachCount");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<T> a = eachCount.mo9447a();
        while (a.hasNext()) {
            K a2 = eachCount.mo9445a(a.next());
            Object obj = linkedHashMap.get(a2);
            if (obj == null && !linkedHashMap.containsKey(a2)) {
                obj = new Ref.IntRef();
            }
            Ref.IntRef intRef = (Ref.IntRef) obj;
            intRef.element++;
            linkedHashMap.put(a2, intRef);
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (entry != null) {
                C19576ar.m10622w(entry).setValue(Integer.valueOf(((Ref.IntRef) entry.getValue()).element));
            } else {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.MutableMap.MutableEntry<K, R>");
            }
        }
        return C19576ar.m10625t(linkedHashMap);
    }

    @AbstractC19145ae
    @AbstractC19477f
    /* renamed from: a */
    private static final <K, V, R> Map<K, R> m13805a(@AbstractC21186d Map<K, V> map, AbstractC19518b<? super Map.Entry<? extends K, ? extends V>, ? extends R> bVar) {
        Iterator<T> it2 = map.entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it2.next();
            if (entry != null) {
                C19576ar.m10622w(entry).setValue(bVar.invoke(entry));
            } else {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.MutableMap.MutableEntry<K, R>");
            }
        }
        if (map != null) {
            return C19576ar.m10625t(map);
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.MutableMap<K, R>");
    }
}
