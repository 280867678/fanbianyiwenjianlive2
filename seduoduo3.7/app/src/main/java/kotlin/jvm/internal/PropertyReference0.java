package kotlin.jvm.internal;

import kotlin.reflect.KCallable;
import kotlin.reflect.KProperty0;

/* loaded from: classes.dex */
public abstract class PropertyReference0 extends PropertyReference implements KProperty0 {
    @Override // kotlin.reflect.KProperty0
    /* renamed from: b */
    public KProperty0.Getter mo3828b() {
        return ((KProperty0) mo3912i()).mo3828b();
    }

    @Override // kotlin.jvm.functions.Functions
    /* renamed from: c */
    public Object mo3658c() {
        return get();
    }

    @Override // kotlin.jvm.internal.CallableReference
    /* renamed from: f */
    public KCallable mo3911f() {
        return Reflection.m3903a(this);
    }
}
