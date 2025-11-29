package androidx.lifecycle;

import androidx.lifecycle.AbstractC0618e;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class FullLifecycleObserverAdapter implements AbstractC0621f {

    /* renamed from: a */
    private final AbstractC0616c f3290a;

    /* renamed from: b */
    private final AbstractC0621f f3291b;

    /* renamed from: androidx.lifecycle.FullLifecycleObserverAdapter$a */
    /* loaded from: classes.dex */
    static /* synthetic */ class C0606a {

        /* renamed from: a */
        static final /* synthetic */ int[] f3292a;

        static {
            int[] iArr = new int[AbstractC0618e.EnumC0619a.values().length];
            f3292a = iArr;
            try {
                iArr[AbstractC0618e.EnumC0619a.ON_CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3292a[AbstractC0618e.EnumC0619a.ON_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3292a[AbstractC0618e.EnumC0619a.ON_RESUME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f3292a[AbstractC0618e.EnumC0619a.ON_PAUSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f3292a[AbstractC0618e.EnumC0619a.ON_STOP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f3292a[AbstractC0618e.EnumC0619a.ON_DESTROY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f3292a[AbstractC0618e.EnumC0619a.ON_ANY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public FullLifecycleObserverAdapter(AbstractC0616c abstractC0616c, AbstractC0621f abstractC0621f) {
        this.f3290a = abstractC0616c;
        this.f3291b = abstractC0621f;
    }

    @Override // androidx.lifecycle.AbstractC0621f
    /* renamed from: c */
    public void mo22826c(AbstractC0623h abstractC0623h, AbstractC0618e.EnumC0619a enumC0619a) {
        switch (C0606a.f3292a[enumC0619a.ordinal()]) {
            case 1:
                this.f3290a.m23968b(abstractC0623h);
                break;
            case 2:
                this.f3290a.m23964g(abstractC0623h);
                break;
            case 3:
                this.f3290a.m23969a(abstractC0623h);
                break;
            case 4:
                this.f3290a.m23967d(abstractC0623h);
                break;
            case 5:
                this.f3290a.m23966e(abstractC0623h);
                break;
            case 6:
                this.f3290a.m23965f(abstractC0623h);
                break;
            case 7:
                throw new IllegalArgumentException("ON_ANY must not been send by anybody");
        }
        AbstractC0621f abstractC0621f = this.f3291b;
        if (abstractC0621f != null) {
            abstractC0621f.mo22826c(abstractC0623h, enumC0619a);
        }
    }
}
