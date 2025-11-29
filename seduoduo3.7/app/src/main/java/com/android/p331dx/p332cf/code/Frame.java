package com.android.p331dx.p332cf.code;

import com.android.dex.util.ExceptionWithContext;
import com.android.p331dx.rop.cst.CstType;
import com.android.p331dx.rop.type.StdTypeList;
import com.android.p331dx.rop.type.Type;
import com.android.p331dx.util.IntList;

/* renamed from: com.android.dx.cf.code.Frame */
/* loaded from: classes.dex */
public final class Frame {

    /* renamed from: a */
    public final LocalsArray f9353a;

    /* renamed from: b */
    public final ExecutionStack f9354b;

    /* renamed from: c */
    public final IntList f9355c;

    public Frame(LocalsArray localsArray, ExecutionStack executionStack) {
        this(localsArray, executionStack, IntList.f11136b);
    }

    /* renamed from: a */
    public Frame m34937a() {
        return new Frame(this.f9353a.mo34868q(), this.f9354b.m34940r(), this.f9355c);
    }

    /* renamed from: b */
    public LocalsArray m34927b() {
        return this.f9353a;
    }

    /* renamed from: c */
    public ExecutionStack m34925c() {
        return this.f9354b;
    }

    /* renamed from: d */
    public IntList m34924d() {
        return this.f9355c;
    }

    /* renamed from: e */
    public void m34923e() {
        this.f9353a.mo33273j();
        this.f9354b.mo33273j();
    }

    public Frame(LocalsArray localsArray, ExecutionStack executionStack, IntList intList) {
        if (localsArray == null) {
            throw new NullPointerException("locals == null");
        } else if (executionStack != null) {
            intList.m33271p();
            this.f9353a = localsArray;
            this.f9354b = executionStack;
            this.f9355c = intList;
        } else {
            throw new NullPointerException("stack == null");
        }
    }

    /* renamed from: a */
    public void m34929a(Type type) {
        this.f9353a.mo34870b(type);
        this.f9354b.m34947b(type);
    }

    /* renamed from: b */
    public Frame m34926b(int i, int i2) {
        LocalsArray localsArray = this.f9353a;
        LocalsArray d = localsArray instanceof LocalsArraySet ? ((LocalsArraySet) localsArray).m34900d(i2) : null;
        try {
            IntList r = this.f9355c.m33291r();
            if (r.m33290s() == i) {
                r.mo33273j();
                if (d == null) {
                    return null;
                }
                return new Frame(d, this.f9354b, r);
            }
            throw new RuntimeException("returning from invalid subroutine");
        } catch (IndexOutOfBoundsException unused) {
            throw new RuntimeException("returning from invalid subroutine");
        } catch (NullPointerException unused2) {
            throw new NullPointerException("can't return from non-subroutine");
        }
    }

    /* renamed from: a */
    public void m34930a(StdTypeList stdTypeList) {
        int size = stdTypeList.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            Type type = stdTypeList.get(i2);
            this.f9353a.mo34877a(i, type);
            i += type.m33723h();
        }
    }

    /* renamed from: a */
    public Frame m34934a(Frame frame) {
        LocalsArray a = m34927b().mo34874a(frame.m34927b());
        ExecutionStack a2 = m34925c().m34949a(frame.m34925c());
        IntList a3 = m34928a(frame.f9355c);
        LocalsArray a4 = m34932a(a, a3);
        return (a4 == m34927b() && a2 == m34925c() && this.f9355c == a3) ? this : new Frame(a4, a2, a3);
    }

    public Frame(int i, int i2) {
        this(new OneLocalsArray(i), new ExecutionStack(i2));
    }

    /* renamed from: a */
    public final IntList m34928a(IntList intList) {
        if (this.f9355c.equals(intList)) {
            return this.f9355c;
        }
        IntList intList2 = new IntList();
        int size = this.f9355c.size();
        int size2 = intList.size();
        for (int i = 0; i < size && i < size2 && this.f9355c.get(i) == intList.get(i); i++) {
            intList2.m33300c(i);
        }
        intList2.mo33273j();
        return intList2;
    }

    /* renamed from: a */
    public static LocalsArray m34932a(LocalsArray localsArray, IntList intList) {
        if (!(localsArray instanceof LocalsArraySet)) {
            return localsArray;
        }
        LocalsArraySet localsArraySet = (LocalsArraySet) localsArray;
        return intList.size() == 0 ? localsArraySet.mo34867r() : localsArraySet;
    }

    /* renamed from: a */
    public Frame m34933a(Frame frame, int i, int i2) {
        IntList intList;
        LocalsArraySet a = m34927b().mo34873a(frame.m34927b(), i2);
        ExecutionStack a2 = m34925c().m34949a(frame.m34925c());
        IntList r = frame.f9355c.m33291r();
        r.m33300c(i);
        r.mo33273j();
        if (a == m34927b() && a2 == m34925c() && this.f9355c.equals(r)) {
            return this;
        }
        if (this.f9355c.equals(r)) {
            r = this.f9355c;
        } else {
            if (this.f9355c.size() > r.size()) {
                intList = r;
                r = this.f9355c;
            } else {
                intList = this.f9355c;
            }
            int size = r.size();
            int size2 = intList.size();
            for (int i3 = size2 - 1; i3 >= 0; i3--) {
                if (intList.get(i3) != r.get((size - size2) + i3)) {
                    throw new RuntimeException("Incompatible merged subroutines");
                }
            }
        }
        return new Frame(a, a2, r);
    }

    /* renamed from: a */
    public Frame m34936a(int i, int i2) {
        this.f9355c.m33291r().m33300c(i);
        return new Frame(this.f9353a.mo34867r(), this.f9354b, IntList.m33295g(i)).m34933a(this, i, i2);
    }

    /* renamed from: a */
    public Frame m34931a(CstType cstType) {
        ExecutionStack r = m34925c().m34940r();
        r.m34941q();
        r.m34948a(cstType);
        return new Frame(m34927b(), r, this.f9355c);
    }

    /* renamed from: a */
    public void m34935a(ExceptionWithContext exceptionWithContext) {
        this.f9353a.mo34875a(exceptionWithContext);
        this.f9354b.m34950a(exceptionWithContext);
    }
}
