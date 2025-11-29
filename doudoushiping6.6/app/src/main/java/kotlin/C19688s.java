package kotlin;

import android.support.p014f.C0460a;
import kotlin.internal.AbstractC19477f;
import kotlin.jvm.internal.C19563ae;
import kotlin.reflect.AbstractC19672k;
import org.jetbrains.annotations.AbstractC21186d;

@AbstractC19741t(m10024a = 5, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001f\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u0002¢\u0006\u0002\u0010\u0004\u001a4\u0010\u0005\u001a\u0002H\u0002\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\tH\u0087\n¢\u0006\u0002\u0010\n¨\u0006\u000b"}, m10020e = {"lazyOf", "Lkotlin/Lazy;", C0460a.f1912er, "value", "(Ljava/lang/Object;)Lkotlin/Lazy;", "getValue", "thisRef", "", "property", "Lkotlin/reflect/KProperty;", "(Lkotlin/Lazy;Ljava/lang/Object;Lkotlin/reflect/KProperty;)Ljava/lang/Object;", "kotlin-stdlib"}, m10019f = "kotlin/LazyKt", m10017h = 1)
/* renamed from: kotlin.s */
/* loaded from: classes.dex */
class C19688s extends C19642r {
    @AbstractC21186d
    /* renamed from: a */
    public static final <T> AbstractC19639o<T> m10283a(T t) {
        return new InitializedLazyImpl(t);
    }

    @AbstractC19477f
    /* renamed from: a */
    private static final <T> T m10282a(@AbstractC21186d AbstractC19639o<? extends T> getValue, Object obj, AbstractC19672k<?> kVar) {
        C19563ae.m10736f(getValue, "$this$getValue");
        return getValue.getValue();
    }
}
