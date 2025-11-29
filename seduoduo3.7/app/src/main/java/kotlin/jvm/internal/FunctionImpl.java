package kotlin.jvm.internal;

import java.io.Serializable;
import kotlin.Function;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function10;
import kotlin.jvm.functions.Function11;
import kotlin.jvm.functions.Function12;
import kotlin.jvm.functions.Function13;
import kotlin.jvm.functions.Function14;
import kotlin.jvm.functions.Function15;
import kotlin.jvm.functions.Function16;
import kotlin.jvm.functions.Function17;
import kotlin.jvm.functions.Function18;
import kotlin.jvm.functions.Function19;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function20;
import kotlin.jvm.functions.Function21;
import kotlin.jvm.functions.Function22;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.functions.Function7;
import kotlin.jvm.functions.Function8;
import kotlin.jvm.functions.Function9;
import kotlin.jvm.functions.Functions;

@Deprecated
/* loaded from: classes.dex */
public abstract class FunctionImpl implements Function, Serializable, Functions, Function1, Function2, Function3, Function4, Function5, Function6, Function7, Function8, Function9, Function10, Function11, Function12, Function13, Function14, Function15, Function16, Function17, Function18, Function19, Function20, Function21, Function22 {
    /* renamed from: a */
    public Object m3940a(Object... objArr) {
        throw new UnsupportedOperationException();
    }

    /* renamed from: b */
    public final void m3939b(int i) {
        throw new IllegalStateException("Wrong function arity, expected: " + i + ", actual: " + m3938d());
    }

    @Override // kotlin.jvm.functions.Functions
    /* renamed from: c */
    public Object mo3658c() {
        m3942a(0);
        return m3940a(new Object[0]);
    }

    /* renamed from: d */
    public abstract int m3938d();

    /* renamed from: a */
    public final void m3942a(int i) {
        if (m3938d() != i) {
            m3939b(i);
            throw null;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    /* renamed from: b */
    public Object mo3665b(Object obj, Object obj2) {
        m3942a(2);
        return m3940a(obj, obj2);
    }

    @Override // kotlin.jvm.functions.Function1
    /* renamed from: a */
    public Object mo238a(Object obj) {
        m3942a(1);
        return m3940a(obj);
    }

    @Override // kotlin.jvm.functions.Function3
    /* renamed from: a */
    public Object mo3941a(Object obj, Object obj2, Object obj3) {
        m3942a(3);
        return m3940a(obj, obj2, obj3);
    }
}
