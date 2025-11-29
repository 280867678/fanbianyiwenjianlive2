package kotlin.collections;

import android.support.p014f.C0460a;
import java.util.Map;
import kotlin.AbstractC19199c;
import kotlin.AbstractC19741t;
import kotlin.DeprecationLevel;
import kotlin.internal.AbstractC19477f;
import kotlin.internal.AbstractC19478g;
import kotlin.jvm.AbstractC19544e;
import kotlin.jvm.internal.C19563ae;
import kotlin.reflect.AbstractC19672k;
import org.jetbrains.annotations.AbstractC21186d;

@AbstractC19741t(m10024a = 2, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000.\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u001aK\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0002\"\b\b\u0001\u0010\u0001*\u0002H\u0002*\u0015\u0012\u0006\b\u0000\u0012\u00020\u0004\u0012\t\u0012\u0007H\u0002¢\u0006\u0002\b\u00050\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\tH\u0087\n¢\u0006\u0002\u0010\n\u001a@\u0010\u0000\u001a\u0002H\u0002\"\u0004\b\u0000\u0010\u0002*\u0012\u0012\u0006\b\u0000\u0012\u00020\u0004\u0012\u0006\b\u0000\u0012\u0002H\u00020\u000b2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\tH\u0087\b¢\u0006\u0004\b\f\u0010\n\u001aO\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0002\"\b\b\u0001\u0010\u0001*\u0002H\u0002*\u0017\u0012\u0006\b\u0000\u0012\u00020\u0004\u0012\u000b\b\u0001\u0012\u0007H\u0002¢\u0006\u0002\b\u00050\u000b2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\tH\u0087\n¢\u0006\u0004\b\r\u0010\n\u001aF\u0010\u000e\u001a\u00020\u000f\"\u0004\b\u0000\u0010\u0002*\u0012\u0012\u0006\b\u0000\u0012\u00020\u0004\u0012\u0006\b\u0000\u0012\u0002H\u00020\u000b2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\t2\u0006\u0010\u0010\u001a\u0002H\u0002H\u0087\n¢\u0006\u0002\u0010\u0011¨\u0006\u0012"}, m10020e = {"getValue", "V1", C0460a.f1906el, "", "", "Lkotlin/internal/Exact;", "thisRef", "", "property", "Lkotlin/reflect/KProperty;", "(Ljava/util/Map;Ljava/lang/Object;Lkotlin/reflect/KProperty;)Ljava/lang/Object;", "", "getVarContravariant", "getVar", "setValue", "", "value", "(Ljava/util/Map;Ljava/lang/Object;Lkotlin/reflect/KProperty;Ljava/lang/Object;)V", "kotlin-stdlib"})
@AbstractC19544e(m10785a = "MapAccessorsKt")
/* renamed from: kotlin.collections.ar */
/* loaded from: classes3.dex */
public final class C19222ar {
    @AbstractC19477f
    /* renamed from: a */
    private static final <V, V1 extends V> V1 m13785a(@AbstractC21186d Map<? super String, ? extends V> getValue, Object obj, AbstractC19672k<?> kVar) {
        C19563ae.m10736f(getValue, "$this$getValue");
        return (V1) C19225au.m13777a((Map<String, ? extends Object>) getValue, kVar.getName());
    }

    @AbstractC19477f
    @AbstractC19544e(m10785a = "getVar")
    /* renamed from: b */
    private static final <V, V1 extends V> V1 m13783b(@AbstractC21186d Map<? super String, ? extends V> getValue, Object obj, AbstractC19672k<?> kVar) {
        C19563ae.m10736f(getValue, "$this$getValue");
        return (V1) C19225au.m13777a((Map<String, ? extends Object>) getValue, kVar.getName());
    }

    @AbstractC19199c(m14071a = "Use getValue() with two type parameters instead", m14069c = DeprecationLevel.ERROR)
    @AbstractC19478g
    @AbstractC19477f
    @AbstractC19544e(m10785a = "getVarContravariant")
    /* renamed from: c */
    private static final <V> V m13782c(@AbstractC21186d Map<? super String, ? super V> map, Object obj, AbstractC19672k<?> kVar) {
        return (V) C19225au.m13777a((Map<String, ? extends Object>) map, kVar.getName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @AbstractC19477f
    /* renamed from: a */
    private static final <V> void m13784a(@AbstractC21186d Map<? super String, ? super V> setValue, Object obj, AbstractC19672k<?> kVar, V v) {
        C19563ae.m10736f(setValue, "$this$setValue");
        setValue.put(kVar.getName(), v);
    }
}
