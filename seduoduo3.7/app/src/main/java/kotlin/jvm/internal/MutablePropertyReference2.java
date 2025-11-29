package kotlin.jvm.internal;

import kotlin.reflect.KCallable;
import kotlin.reflect.KMutableProperty2;
import kotlin.reflect.KProperty2;

/* loaded from: classes.dex */
public abstract class MutablePropertyReference2 extends MutablePropertyReference implements KMutableProperty2 {
    @Override // kotlin.jvm.functions.Function2
    /* renamed from: b */
    public Object mo3665b(Object obj, Object obj2) {
        return mo3826a(obj, obj2);
    }

    @Override // kotlin.jvm.internal.CallableReference
    /* renamed from: f */
    public KCallable mo3911f() {
        return Reflection.m3904a(this);
    }

    @Override // kotlin.reflect.KProperty2
    /* renamed from: b */
    public KProperty2.Getter mo3825b() {
        return ((KMutableProperty2) mo3912i()).mo3825b();
    }
}
