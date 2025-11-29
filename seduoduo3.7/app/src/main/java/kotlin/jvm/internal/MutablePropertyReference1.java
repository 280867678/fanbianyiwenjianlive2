package kotlin.jvm.internal;

import kotlin.reflect.KCallable;
import kotlin.reflect.KMutableProperty1;
import kotlin.reflect.KProperty1;

/* loaded from: classes.dex */
public abstract class MutablePropertyReference1 extends MutablePropertyReference implements KMutableProperty1 {
    @Override // kotlin.jvm.functions.Function1
    /* renamed from: a */
    public Object mo238a(Object obj) {
        return get(obj);
    }

    @Override // kotlin.reflect.KProperty1
    /* renamed from: b */
    public KProperty1.Getter mo3827b() {
        return ((KMutableProperty1) mo3912i()).mo3827b();
    }

    @Override // kotlin.jvm.internal.CallableReference
    /* renamed from: f */
    public KCallable mo3911f() {
        return Reflection.m3905a(this);
    }
}
