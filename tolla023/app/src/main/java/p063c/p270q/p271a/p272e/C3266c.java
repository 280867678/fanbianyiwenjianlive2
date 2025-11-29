package p063c.p270q.p271a.p272e;

import p063c.p270q.p271a.C3259b;
import p063c.p270q.p271a.C3260c;
import p063c.p270q.p271a.C3261d;
import p397d.p398a.AbstractC7252g;
import p397d.p398a.p404q.AbstractC7287e;

/* renamed from: c.q.a.e.c */
/* loaded from: classes.dex */
public class C3266c {

    /* renamed from: a */
    private static final AbstractC7287e<EnumC3264a, EnumC3264a> f13344a = new C3267a();

    /* renamed from: b */
    private static final AbstractC7287e<EnumC3265b, EnumC3265b> f13345b = new C3268b();

    /* renamed from: c.q.a.e.c$a */
    /* loaded from: classes.dex */
    static class C3267a implements AbstractC7287e<EnumC3264a, EnumC3264a> {
        C3267a() {
        }

        @Override // p397d.p398a.p404q.AbstractC7287e
        /* renamed from: a */
        public EnumC3264a apply(EnumC3264a enumC3264a) {
            switch (C3269c.f13346a[enumC3264a.ordinal()]) {
                case 1:
                    return EnumC3264a.DESTROY;
                case 2:
                    return EnumC3264a.STOP;
                case 3:
                    return EnumC3264a.PAUSE;
                case 4:
                    return EnumC3264a.STOP;
                case 5:
                    return EnumC3264a.DESTROY;
                case 6:
                    throw new C3260c("Cannot bind to Activity lifecycle when outside of it.");
                default:
                    throw new UnsupportedOperationException("Binding to " + enumC3264a + " not yet implemented");
            }
        }
    }

    /* renamed from: c.q.a.e.c$b */
    /* loaded from: classes.dex */
    static class C3268b implements AbstractC7287e<EnumC3265b, EnumC3265b> {
        C3268b() {
        }

        @Override // p397d.p398a.p404q.AbstractC7287e
        /* renamed from: a */
        public EnumC3265b apply(EnumC3265b enumC3265b) {
            switch (C3269c.f13347b[enumC3265b.ordinal()]) {
                case 1:
                    return EnumC3265b.DETACH;
                case 2:
                    return EnumC3265b.DESTROY;
                case 3:
                    return EnumC3265b.DESTROY_VIEW;
                case 4:
                    return EnumC3265b.STOP;
                case 5:
                    return EnumC3265b.PAUSE;
                case 6:
                    return EnumC3265b.STOP;
                case 7:
                    return EnumC3265b.DESTROY_VIEW;
                case 8:
                    return EnumC3265b.DESTROY;
                case 9:
                    return EnumC3265b.DETACH;
                case 10:
                    throw new C3260c("Cannot bind to Fragment lifecycle when outside of it.");
                default:
                    throw new UnsupportedOperationException("Binding to " + enumC3265b + " not yet implemented");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.q.a.e.c$c */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C3269c {

        /* renamed from: a */
        static final /* synthetic */ int[] f13346a;

        /* renamed from: b */
        static final /* synthetic */ int[] f13347b;

        static {
            int[] iArr = new int[EnumC3265b.values().length];
            f13347b = iArr;
            try {
                iArr[EnumC3265b.ATTACH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13347b[EnumC3265b.CREATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f13347b[EnumC3265b.CREATE_VIEW.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f13347b[EnumC3265b.START.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f13347b[EnumC3265b.RESUME.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f13347b[EnumC3265b.PAUSE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f13347b[EnumC3265b.STOP.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f13347b[EnumC3265b.DESTROY_VIEW.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f13347b[EnumC3265b.DESTROY.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f13347b[EnumC3265b.DETACH.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            int[] iArr2 = new int[EnumC3264a.values().length];
            f13346a = iArr2;
            try {
                iArr2[EnumC3264a.CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f13346a[EnumC3264a.START.ordinal()] = 2;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f13346a[EnumC3264a.RESUME.ordinal()] = 3;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f13346a[EnumC3264a.PAUSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f13346a[EnumC3264a.STOP.ordinal()] = 5;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f13346a[EnumC3264a.DESTROY.ordinal()] = 6;
            } catch (NoSuchFieldError unused16) {
            }
        }
    }

    /* renamed from: a */
    public static <T> C3259b<T> m15719a(AbstractC7252g<EnumC3264a> abstractC7252g) {
        return C3261d.m15724b(abstractC7252g, f13344a);
    }

    /* renamed from: b */
    public static <T> C3259b<T> m15718b(AbstractC7252g<EnumC3265b> abstractC7252g) {
        return C3261d.m15724b(abstractC7252g, f13345b);
    }
}
