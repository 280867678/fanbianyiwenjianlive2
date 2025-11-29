package org.aspectj.p539a.p540a.p542b;

import org.aspectj.lang.reflect.AbstractC20354w;
import org.aspectj.lang.reflect.AbstractC20355x;
import org.aspectj.lang.reflect.PerClauseKind;

/* renamed from: org.aspectj.a.a.b.m */
/* loaded from: classes.dex */
public class C20257m extends C20256l implements AbstractC20354w {

    /* renamed from: a */
    private final AbstractC20355x f62552a;

    public C20257m(PerClauseKind perClauseKind, String str) {
        super(perClauseKind);
        this.f62552a = new C20259n(str);
    }

    @Override // org.aspectj.lang.reflect.AbstractC20354w
    /* renamed from: b */
    public AbstractC20355x mo6901b() {
        return this.f62552a;
    }

    /* renamed from: org.aspectj.a.a.b.m$1 */
    /* loaded from: classes.dex */
    static /* synthetic */ class C202581 {

        /* renamed from: a */
        static final /* synthetic */ int[] f62553a = new int[PerClauseKind.values().length];

        static {
            try {
                f62553a[PerClauseKind.PERCFLOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f62553a[PerClauseKind.PERCFLOWBELOW.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f62553a[PerClauseKind.PERTARGET.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f62553a[PerClauseKind.PERTHIS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    @Override // org.aspectj.p539a.p540a.p542b.C20256l
    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        int i = C202581.f62553a[mo6908a().ordinal()];
        if (i == 1) {
            stringBuffer.append("percflow(");
        } else if (i == 2) {
            stringBuffer.append("percflowbelow(");
        } else if (i == 3) {
            stringBuffer.append("pertarget(");
        } else if (i == 4) {
            stringBuffer.append("perthis(");
        }
        stringBuffer.append(this.f62552a.mo6900a());
        stringBuffer.append(")");
        return stringBuffer.toString();
    }
}
