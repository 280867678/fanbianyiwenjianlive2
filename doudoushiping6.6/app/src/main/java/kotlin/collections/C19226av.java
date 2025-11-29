package kotlin.collections;

import android.support.p014f.C0460a;
import com.amazonaws.mobileconnectors.p091s3.transferutility.TransferTable;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.AbstractC19145ae;
import kotlin.AbstractC19741t;
import kotlin.jvm.AbstractC19544e;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.p509a.AbstractC19518b;
import org.jetbrains.annotations.AbstractC21186d;

@AbstractC19741t(m10024a = 5, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u001e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\b\u0002\u001a3\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0001*\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001aQ\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00010\u0003\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0001*\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00010\u00032!\u0010\b\u001a\u001d\u0012\u0013\u0012\u0011H\u0002¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0004\u0012\u0004\u0012\u0002H\u00010\t\u001aX\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00010\f\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0001*\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00010\f2!\u0010\b\u001a\u001d\u0012\u0013\u0012\u0011H\u0002¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0004\u0012\u0004\u0012\u0002H\u00010\tH\u0007¢\u0006\u0002\b\r¨\u0006\u000e"}, m10020e = {"getOrImplicitDefault", C0460a.f1906el, "K", "", TransferTable.f7663g, "getOrImplicitDefaultNullable", "(Ljava/util/Map;Ljava/lang/Object;)Ljava/lang/Object;", "withDefault", "defaultValue", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "", "withDefaultMutable", "kotlin-stdlib"}, m10019f = "kotlin/collections/MapsKt", m10017h = 1)
/* renamed from: kotlin.collections.av */
/* loaded from: classes.dex */
class C19226av {
    @AbstractC19145ae
    @AbstractC19544e(m10785a = "getOrImplicitDefaultNullable")
    /* renamed from: a */
    public static final <K, V> V m13777a(@AbstractC21186d Map<K, ? extends V> getOrImplicitDefault, K k) {
        C19563ae.m10736f(getOrImplicitDefault, "$this$getOrImplicitDefault");
        if (getOrImplicitDefault instanceof AbstractC19223as) {
            return (V) ((AbstractC19223as) getOrImplicitDefault).mo13669a(k);
        }
        V v = getOrImplicitDefault.get(k);
        if (v != null || getOrImplicitDefault.containsKey(k)) {
            return v;
        }
        throw new NoSuchElementException("Key " + k + " is missing in the map.");
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final <K, V> Map<K, V> m13776a(@AbstractC21186d Map<K, ? extends V> withDefault, @AbstractC21186d AbstractC19518b<? super K, ? extends V> defaultValue) {
        C19563ae.m10736f(withDefault, "$this$withDefault");
        C19563ae.m10736f(defaultValue, "defaultValue");
        return withDefault instanceof AbstractC19223as ? C19225au.m13776a((Map) ((AbstractC19223as) withDefault).mo13670a(), (AbstractC19518b) defaultValue) : new C19224at(withDefault, defaultValue);
    }

    @AbstractC21186d
    @AbstractC19544e(m10785a = "withDefaultMutable")
    /* renamed from: b */
    public static final <K, V> Map<K, V> m13775b(@AbstractC21186d Map<K, V> withDefault, @AbstractC21186d AbstractC19518b<? super K, ? extends V> defaultValue) {
        C19563ae.m10736f(withDefault, "$this$withDefault");
        C19563ae.m10736f(defaultValue, "defaultValue");
        return withDefault instanceof AbstractC19232ba ? C19225au.m13775b((Map) ((AbstractC19232ba) withDefault).mo13670a(), (AbstractC19518b) defaultValue) : new C19233bb(withDefault, defaultValue);
    }
}
