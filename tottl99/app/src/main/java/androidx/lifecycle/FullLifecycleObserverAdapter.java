package androidx.lifecycle;

import androidx.lifecycle.AbstractC0605e;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class FullLifecycleObserverAdapter implements AbstractC0608f {

    /* renamed from: a */
    private final AbstractC0603c f3289a;

    /* renamed from: b */
    private final AbstractC0608f f3290b;

    /* renamed from: androidx.lifecycle.FullLifecycleObserverAdapter$a */
    /* loaded from: classes.dex */
    static /* synthetic */ class C0594a {

        /* renamed from: a */
        static final /* synthetic */ int[] f3291a;

        static {
            int[] iArr = new int[AbstractC0605e.EnumC0606a.values().length];
            f3291a = iArr;
            try {
                iArr[AbstractC0605e.EnumC0606a.ON_CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3291a[AbstractC0605e.EnumC0606a.ON_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3291a[AbstractC0605e.EnumC0606a.ON_RESUME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f3291a[AbstractC0605e.EnumC0606a.ON_PAUSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f3291a[AbstractC0605e.EnumC0606a.ON_STOP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f3291a[AbstractC0605e.EnumC0606a.ON_DESTROY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f3291a[AbstractC0605e.EnumC0606a.ON_ANY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public FullLifecycleObserverAdapter(AbstractC0603c abstractC0603c, AbstractC0608f abstractC0608f) {
        this.f3289a = abstractC0603c;
        this.f3290b = abstractC0608f;
    }

    @Override // androidx.lifecycle.AbstractC0608f
    /* renamed from: c */
    public void mo140c(AbstractC0610h abstractC0610h, AbstractC0605e.EnumC0606a enumC0606a) {
        switch (C0594a.f3291a[enumC0606a.ordinal()]) {
            case 1:
                this.f3289a.mo3572b(abstractC0610h);
                break;
            case 2:
                this.f3289a.mo3576g(abstractC0610h);
                break;
            case 3:
                this.f3289a.mo3571a(abstractC0610h);
                break;
            case 4:
                this.f3289a.mo3573d(abstractC0610h);
                break;
            case 5:
                this.f3289a.mo3574e(abstractC0610h);
                break;
            case 6:
                this.f3289a.mo3575f(abstractC0610h);
                break;
            case 7:
                throw new IllegalArgumentException("ON_ANY must not been send by anybody");
        }
        AbstractC0608f abstractC0608f = this.f3290b;
        if (abstractC0608f != null) {
            abstractC0608f.mo140c(abstractC0610h, enumC0606a);
        }
    }
}
