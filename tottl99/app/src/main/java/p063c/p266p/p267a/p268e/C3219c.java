package p063c.p266p.p267a.p268e;

import p063c.p266p.p267a.C3212b;
import p063c.p266p.p267a.C3213c;
import p063c.p266p.p267a.C3214d;
import p393d.p394a.AbstractC6883g;
import p393d.p394a.p400q.AbstractC6918e;

/* renamed from: c.p.a.e.c */
/* loaded from: classes.dex */
public class C3219c {

    /* renamed from: a */
    private static final AbstractC6918e<EnumC3217a, EnumC3217a> f13283a = new C3220a();

    /* renamed from: b */
    private static final AbstractC6918e<EnumC3218b, EnumC3218b> f13284b = new C3221b();

    /* renamed from: c.p.a.e.c$a */
    /* loaded from: classes.dex */
    static class C3220a implements AbstractC6918e<EnumC3217a, EnumC3217a> {
        C3220a() {
        }

        @Override // p393d.p394a.p400q.AbstractC6918e
        /* renamed from: a */
        public EnumC3217a apply(EnumC3217a enumC3217a) {
            switch (C3222c.f13285a[enumC3217a.ordinal()]) {
                case 1:
                    return EnumC3217a.DESTROY;
                case 2:
                    return EnumC3217a.STOP;
                case 3:
                    return EnumC3217a.PAUSE;
                case 4:
                    return EnumC3217a.STOP;
                case 5:
                    return EnumC3217a.DESTROY;
                case 6:
                    throw new C3213c("Cannot bind to Activity lifecycle when outside of it.");
                default:
                    throw new UnsupportedOperationException("Binding to " + enumC3217a + " not yet implemented");
            }
        }
    }

    /* renamed from: c.p.a.e.c$b */
    /* loaded from: classes.dex */
    static class C3221b implements AbstractC6918e<EnumC3218b, EnumC3218b> {
        C3221b() {
        }

        @Override // p393d.p394a.p400q.AbstractC6918e
        /* renamed from: a */
        public EnumC3218b apply(EnumC3218b enumC3218b) {
            switch (C3222c.f13286b[enumC3218b.ordinal()]) {
                case 1:
                    return EnumC3218b.DETACH;
                case 2:
                    return EnumC3218b.DESTROY;
                case 3:
                    return EnumC3218b.DESTROY_VIEW;
                case 4:
                    return EnumC3218b.STOP;
                case 5:
                    return EnumC3218b.PAUSE;
                case 6:
                    return EnumC3218b.STOP;
                case 7:
                    return EnumC3218b.DESTROY_VIEW;
                case 8:
                    return EnumC3218b.DESTROY;
                case 9:
                    return EnumC3218b.DETACH;
                case 10:
                    throw new C3213c("Cannot bind to Fragment lifecycle when outside of it.");
                default:
                    throw new UnsupportedOperationException("Binding to " + enumC3218b + " not yet implemented");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.p.a.e.c$c */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C3222c {

        /* renamed from: a */
        static final /* synthetic */ int[] f13285a;

        /* renamed from: b */
        static final /* synthetic */ int[] f13286b;

        static {
            int[] iArr = new int[EnumC3218b.values().length];
            f13286b = iArr;
            try {
                iArr[EnumC3218b.ATTACH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13286b[EnumC3218b.CREATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f13286b[EnumC3218b.CREATE_VIEW.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f13286b[EnumC3218b.START.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f13286b[EnumC3218b.RESUME.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f13286b[EnumC3218b.PAUSE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f13286b[EnumC3218b.STOP.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f13286b[EnumC3218b.DESTROY_VIEW.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f13286b[EnumC3218b.DESTROY.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f13286b[EnumC3218b.DETACH.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            int[] iArr2 = new int[EnumC3217a.values().length];
            f13285a = iArr2;
            try {
                iArr2[EnumC3217a.CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f13285a[EnumC3217a.START.ordinal()] = 2;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f13285a[EnumC3217a.RESUME.ordinal()] = 3;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f13285a[EnumC3217a.PAUSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f13285a[EnumC3217a.STOP.ordinal()] = 5;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f13285a[EnumC3217a.DESTROY.ordinal()] = 6;
            } catch (NoSuchFieldError unused16) {
            }
        }
    }

    /* renamed from: a */
    public static <T> C3212b<T> m15056a(AbstractC6883g<EnumC3217a> abstractC6883g) {
        return C3214d.m15049b(abstractC6883g, f13283a);
    }

    /* renamed from: b */
    public static <T> C3212b<T> m15057b(AbstractC6883g<EnumC3218b> abstractC6883g) {
        return C3214d.m15049b(abstractC6883g, f13284b);
    }
}
