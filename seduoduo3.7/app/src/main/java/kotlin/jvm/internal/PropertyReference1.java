package kotlin.jvm.internal;

import kotlin.reflect.KCallable;
import kotlin.reflect.KProperty1;

/* loaded from: classes.dex */
public abstract class PropertyReference1 extends PropertyReference implements KProperty1 {
    public PropertyReference1() {
    }

    @Override // kotlin.jvm.functions.Function1
    /* renamed from: a */
    public Object mo238a(Object obj) {
        return get(obj);
    }

    @Override // kotlin.reflect.KProperty1
    /* renamed from: b */
    public KProperty1.Getter mo3827b() {
        return ((KProperty1) mo3912i()).mo3827b();
    }

    @Override // kotlin.jvm.internal.CallableReference
    /* renamed from: f */
    public KCallable mo3911f() {
        return Reflection.m3902a(this);
    }

    public PropertyReference1(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, i);
    }
}
