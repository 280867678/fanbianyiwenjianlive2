package kotlin.jvm.internal;

import kotlin.reflect.KCallable;
import kotlin.reflect.KMutableProperty0;
import kotlin.reflect.KProperty0;

/* loaded from: classes.dex */
public abstract class MutablePropertyReference0 extends MutablePropertyReference implements KMutableProperty0 {
    @Override // kotlin.reflect.KProperty0
    /* renamed from: b */
    public KProperty0.Getter mo3828b() {
        return ((KMutableProperty0) mo3912i()).mo3828b();
    }

    @Override // kotlin.jvm.functions.Functions
    /* renamed from: c */
    public Object mo3658c() {
        return get();
    }

    @Override // kotlin.jvm.internal.CallableReference
    /* renamed from: f */
    public KCallable mo3911f() {
        return Reflection.m3906a(this);
    }
}
