package kotlin.p504h;

import android.support.p014f.C0460a;
import kotlin.AbstractC19741t;
import kotlin.jvm.internal.C19563ae;
import kotlin.reflect.AbstractC19672k;
import org.jetbrains.annotations.AbstractC21186d;
import org.jetbrains.annotations.AbstractC21187e;

@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u0002H\u00010\u0003B\u0005¢\u0006\u0002\u0010\u0004J$\u0010\u0007\u001a\u00028\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u00022\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\nH\u0096\u0002¢\u0006\u0002\u0010\u000bJ,\u0010\f\u001a\u00020\r2\b\u0010\b\u001a\u0004\u0018\u00010\u00022\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\n2\u0006\u0010\u0005\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0002\u0010\u000eR\u0012\u0010\u0005\u001a\u0004\u0018\u00018\u0000X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0006¨\u0006\u000f"}, m10020e = {"Lkotlin/properties/NotNullVar;", C0460a.f1912er, "", "Lkotlin/properties/ReadWriteProperty;", "()V", "value", "Ljava/lang/Object;", "getValue", "thisRef", "property", "Lkotlin/reflect/KProperty;", "(Ljava/lang/Object;Lkotlin/reflect/KProperty;)Ljava/lang/Object;", "setValue", "", "(Ljava/lang/Object;Lkotlin/reflect/KProperty;Ljava/lang/Object;)V", "kotlin-stdlib"})
/* renamed from: kotlin.h.b */
/* loaded from: classes.dex */
final class C19428b<T> implements AbstractC19431e<Object, T> {

    /* renamed from: a */
    private T f59982a;

    @Override // kotlin.p504h.AbstractC19431e
    @AbstractC21186d
    /* renamed from: a */
    public T mo11225a(@AbstractC21187e Object obj, @AbstractC21186d AbstractC19672k<?> property) {
        C19563ae.m10736f(property, "property");
        T t = this.f59982a;
        if (t != null) {
            return t;
        }
        throw new IllegalStateException("Property " + property.getName() + " should be initialized before get.");
    }

    @Override // kotlin.p504h.AbstractC19431e
    /* renamed from: a */
    public void mo11224a(@AbstractC21187e Object obj, @AbstractC21186d AbstractC19672k<?> property, @AbstractC21186d T value) {
        C19563ae.m10736f(property, "property");
        C19563ae.m10736f(value, "value");
        this.f59982a = value;
    }
}
