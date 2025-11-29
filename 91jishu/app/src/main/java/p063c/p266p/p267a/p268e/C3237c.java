package p063c.p266p.p267a.p268e;

import p063c.p266p.p267a.C3230b;
import p063c.p266p.p267a.C3231c;
import p063c.p266p.p267a.C3232d;
import p392d.p393a.AbstractC6910g;
import p392d.p393a.p399q.AbstractC6945e;

/* renamed from: c.p.a.e.c */
/* loaded from: classes.dex */
public class C3237c {

    /* renamed from: a */
    private static final AbstractC6945e<EnumC3235a, EnumC3235a> f13289a = new C3238a();

    /* renamed from: b */
    private static final AbstractC6945e<EnumC3236b, EnumC3236b> f13290b = new C3239b();

    /* renamed from: c.p.a.e.c$a */
    /* loaded from: classes.dex */
    static class C3238a implements AbstractC6945e<EnumC3235a, EnumC3235a> {
        C3238a() {
        }

        @Override // p392d.p393a.p399q.AbstractC6945e
        /* renamed from: a */
        public EnumC3235a apply(EnumC3235a enumC3235a) {
            switch (C3240c.f13291a[enumC3235a.ordinal()]) {
                case 1:
                    return EnumC3235a.DESTROY;
                case 2:
                    return EnumC3235a.STOP;
                case 3:
                    return EnumC3235a.PAUSE;
                case 4:
                    return EnumC3235a.STOP;
                case 5:
                    return EnumC3235a.DESTROY;
                case 6:
                    throw new C3231c("Cannot bind to Activity lifecycle when outside of it.");
                default:
                    throw new UnsupportedOperationException("Binding to " + enumC3235a + " not yet implemented");
            }
        }
    }

    /* renamed from: c.p.a.e.c$b */
    /* loaded from: classes.dex */
    static class C3239b implements AbstractC6945e<EnumC3236b, EnumC3236b> {
        C3239b() {
        }

        @Override // p392d.p393a.p399q.AbstractC6945e
        /* renamed from: a */
        public EnumC3236b apply(EnumC3236b enumC3236b) {
            switch (C3240c.f13292b[enumC3236b.ordinal()]) {
                case 1:
                    return EnumC3236b.DETACH;
                case 2:
                    return EnumC3236b.DESTROY;
                case 3:
                    return EnumC3236b.DESTROY_VIEW;
                case 4:
                    return EnumC3236b.STOP;
                case 5:
                    return EnumC3236b.PAUSE;
                case 6:
                    return EnumC3236b.STOP;
                case 7:
                    return EnumC3236b.DESTROY_VIEW;
                case 8:
                    return EnumC3236b.DESTROY;
                case 9:
                    return EnumC3236b.DETACH;
                case 10:
                    throw new C3231c("Cannot bind to Fragment lifecycle when outside of it.");
                default:
                    throw new UnsupportedOperationException("Binding to " + enumC3236b + " not yet implemented");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.p.a.e.c$c */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C3240c {

        /* renamed from: a */
        static final /* synthetic */ int[] f13291a;

        /* renamed from: b */
        static final /* synthetic */ int[] f13292b;

        static {
            int[] iArr = new int[EnumC3236b.values().length];
            f13292b = iArr;
            try {
                iArr[EnumC3236b.ATTACH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13292b[EnumC3236b.CREATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f13292b[EnumC3236b.CREATE_VIEW.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f13292b[EnumC3236b.START.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f13292b[EnumC3236b.RESUME.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f13292b[EnumC3236b.PAUSE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f13292b[EnumC3236b.STOP.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f13292b[EnumC3236b.DESTROY_VIEW.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f13292b[EnumC3236b.DESTROY.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f13292b[EnumC3236b.DETACH.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            int[] iArr2 = new int[EnumC3235a.values().length];
            f13291a = iArr2;
            try {
                iArr2[EnumC3235a.CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f13291a[EnumC3235a.START.ordinal()] = 2;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f13291a[EnumC3235a.RESUME.ordinal()] = 3;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f13291a[EnumC3235a.PAUSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f13291a[EnumC3235a.STOP.ordinal()] = 5;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f13291a[EnumC3235a.DESTROY.ordinal()] = 6;
            } catch (NoSuchFieldError unused16) {
            }
        }
    }

    /* renamed from: a */
    public static <T> C3230b<T> m14732a(AbstractC6910g<EnumC3235a> abstractC6910g) {
        return C3232d.m14737b(abstractC6910g, f13289a);
    }

    /* renamed from: b */
    public static <T> C3230b<T> m14731b(AbstractC6910g<EnumC3236b> abstractC6910g) {
        return C3232d.m14737b(abstractC6910g, f13290b);
    }
}
