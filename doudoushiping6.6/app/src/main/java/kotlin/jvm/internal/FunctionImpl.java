package kotlin.jvm.internal;

import java.io.Serializable;
import kotlin.AbstractC19199c;
import kotlin.AbstractC19613k;
import kotlin.DeprecationLevel;
import kotlin.jvm.p509a.AbstractC19517a;
import kotlin.jvm.p509a.AbstractC19518b;
import kotlin.jvm.p509a.AbstractC19519c;
import kotlin.jvm.p509a.AbstractC19520d;
import kotlin.jvm.p509a.AbstractC19521e;
import kotlin.jvm.p509a.AbstractC19522f;
import kotlin.jvm.p509a.AbstractC19523g;
import kotlin.jvm.p509a.AbstractC19524h;
import kotlin.jvm.p509a.AbstractC19525i;
import kotlin.jvm.p509a.AbstractC19526j;
import kotlin.jvm.p509a.AbstractC19527k;
import kotlin.jvm.p509a.AbstractC19528l;
import kotlin.jvm.p509a.AbstractC19529m;
import kotlin.jvm.p509a.AbstractC19530n;
import kotlin.jvm.p509a.AbstractC19531o;
import kotlin.jvm.p509a.AbstractC19532p;
import kotlin.jvm.p509a.AbstractC19533q;
import kotlin.jvm.p509a.AbstractC19534r;
import kotlin.jvm.p509a.AbstractC19535s;
import kotlin.jvm.p509a.AbstractC19536t;
import kotlin.jvm.p509a.AbstractC19537u;
import kotlin.jvm.p509a.AbstractC19538v;
import kotlin.jvm.p509a.AbstractC19539w;

@AbstractC19199c(m14071a = "This class is no longer supported, do not use it.", m14069c = DeprecationLevel.ERROR)
@Deprecated
/* loaded from: classes3.dex */
public abstract class FunctionImpl implements Serializable, AbstractC19517a, AbstractC19518b, AbstractC19519c, AbstractC19520d, AbstractC19521e, AbstractC19522f, AbstractC19523g, AbstractC19524h, AbstractC19525i, AbstractC19526j, AbstractC19527k, AbstractC19528l, AbstractC19529m, AbstractC19530n, AbstractC19531o, AbstractC19532p, AbstractC19533q, AbstractC19534r, AbstractC19535s, AbstractC19536t, AbstractC19537u, AbstractC19538v, AbstractC19539w, AbstractC19613k {
    public abstract int getArity();

    public Object invokeVararg(Object... objArr) {
        throw new UnsupportedOperationException();
    }

    /* renamed from: a */
    private void m10782a(int i) {
        if (getArity() != i) {
            m10781b(i);
        }
    }

    /* renamed from: b */
    private void m10781b(int i) {
        throw new IllegalStateException("Wrong function arity, expected: " + i + ", actual: " + getArity());
    }

    @Override // kotlin.jvm.p509a.AbstractC19517a
    public Object invoke() {
        m10782a(0);
        return invokeVararg(new Object[0]);
    }

    @Override // kotlin.jvm.p509a.AbstractC19518b
    public Object invoke(Object obj) {
        m10782a(1);
        return invokeVararg(obj);
    }

    @Override // kotlin.jvm.p509a.AbstractC19529m
    public Object invoke(Object obj, Object obj2) {
        m10782a(2);
        return invokeVararg(obj, obj2);
    }

    @Override // kotlin.jvm.p509a.AbstractC19533q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        m10782a(3);
        return invokeVararg(obj, obj2, obj3);
    }

    @Override // kotlin.jvm.p509a.AbstractC19534r
    public Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        m10782a(4);
        return invokeVararg(obj, obj2, obj3, obj4);
    }

    @Override // kotlin.jvm.p509a.AbstractC19535s
    public Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        m10782a(5);
        return invokeVararg(obj, obj2, obj3, obj4, obj5);
    }

    @Override // kotlin.jvm.p509a.AbstractC19536t
    public Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        m10782a(6);
        return invokeVararg(obj, obj2, obj3, obj4, obj5, obj6);
    }

    @Override // kotlin.jvm.p509a.AbstractC19537u
    public Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7) {
        m10782a(7);
        return invokeVararg(obj, obj2, obj3, obj4, obj5, obj6, obj7);
    }

    @Override // kotlin.jvm.p509a.AbstractC19538v
    public Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8) {
        m10782a(8);
        return invokeVararg(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8);
    }

    @Override // kotlin.jvm.p509a.AbstractC19539w
    public Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9) {
        m10782a(9);
        return invokeVararg(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9);
    }

    @Override // kotlin.jvm.p509a.AbstractC19519c
    public Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10) {
        m10782a(10);
        return invokeVararg(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10);
    }

    @Override // kotlin.jvm.p509a.AbstractC19520d
    public Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11) {
        m10782a(11);
        return invokeVararg(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11);
    }

    @Override // kotlin.jvm.p509a.AbstractC19521e
    public Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12) {
        m10782a(12);
        return invokeVararg(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12);
    }

    @Override // kotlin.jvm.p509a.AbstractC19522f
    public Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object obj13) {
        m10782a(13);
        return invokeVararg(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, obj13);
    }

    @Override // kotlin.jvm.p509a.AbstractC19523g
    public Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object obj13, Object obj14) {
        m10782a(14);
        return invokeVararg(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, obj13, obj14);
    }

    @Override // kotlin.jvm.p509a.AbstractC19524h
    public Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object obj13, Object obj14, Object obj15) {
        m10782a(15);
        return invokeVararg(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, obj13, obj14, obj15);
    }

    @Override // kotlin.jvm.p509a.AbstractC19525i
    public Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object obj13, Object obj14, Object obj15, Object obj16) {
        m10782a(16);
        return invokeVararg(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, obj13, obj14, obj15, obj16);
    }

    @Override // kotlin.jvm.p509a.AbstractC19526j
    public Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object obj13, Object obj14, Object obj15, Object obj16, Object obj17) {
        m10782a(17);
        return invokeVararg(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, obj13, obj14, obj15, obj16, obj17);
    }

    @Override // kotlin.jvm.p509a.AbstractC19527k
    public Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object obj13, Object obj14, Object obj15, Object obj16, Object obj17, Object obj18) {
        m10782a(18);
        return invokeVararg(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, obj13, obj14, obj15, obj16, obj17, obj18);
    }

    @Override // kotlin.jvm.p509a.AbstractC19528l
    public Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object obj13, Object obj14, Object obj15, Object obj16, Object obj17, Object obj18, Object obj19) {
        m10782a(19);
        return invokeVararg(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, obj13, obj14, obj15, obj16, obj17, obj18, obj19);
    }

    @Override // kotlin.jvm.p509a.AbstractC19530n
    public Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object obj13, Object obj14, Object obj15, Object obj16, Object obj17, Object obj18, Object obj19, Object obj20) {
        m10782a(20);
        return invokeVararg(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, obj13, obj14, obj15, obj16, obj17, obj18, obj19, obj20);
    }

    @Override // kotlin.jvm.p509a.AbstractC19531o
    public Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object obj13, Object obj14, Object obj15, Object obj16, Object obj17, Object obj18, Object obj19, Object obj20, Object obj21) {
        m10782a(21);
        return invokeVararg(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, obj13, obj14, obj15, obj16, obj17, obj18, obj19, obj20, obj21);
    }

    @Override // kotlin.jvm.p509a.AbstractC19532p
    public Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object obj13, Object obj14, Object obj15, Object obj16, Object obj17, Object obj18, Object obj19, Object obj20, Object obj21, Object obj22) {
        m10782a(22);
        return invokeVararg(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, obj13, obj14, obj15, obj16, obj17, obj18, obj19, obj20, obj21, obj22);
    }
}
