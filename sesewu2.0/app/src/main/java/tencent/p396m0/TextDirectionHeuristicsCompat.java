package tencent.p396m0;

/* renamed from: tencent.m0.d */
/* loaded from: classes.dex */
public final class TextDirectionHeuristicsCompat {

    /* renamed from: a */
    public static final TextDirectionHeuristicCompat f13626a = new C3211d(null, false);

    /* renamed from: b */
    public static final TextDirectionHeuristicCompat f13627b = new C3211d(null, true);

    /* renamed from: c */
    public static final TextDirectionHeuristicCompat f13628c;

    /* renamed from: d */
    public static final TextDirectionHeuristicCompat f13629d;

    /* compiled from: TextDirectionHeuristicsCompat.java */
    /* renamed from: tencent.m0.d$a */
    /* loaded from: classes.dex */
    public static class C3208a implements AbstractC3209b {

        /* renamed from: a */
        public static final C3208a f13630a = new C3208a();

        @Override // tencent.p396m0.TextDirectionHeuristicsCompat.AbstractC3209b
        /* renamed from: a */
        public int mo7080a(CharSequence charSequence, int i, int i2) {
            int i3 = i2 + i;
            int i4 = 2;
            while (i < i3 && i4 == 2) {
                byte directionality = Character.getDirectionality(charSequence.charAt(i));
                TextDirectionHeuristicCompat cVar = TextDirectionHeuristicsCompat.f13626a;
                if (directionality != 0) {
                    if (!(directionality == 1 || directionality == 2)) {
                        switch (directionality) {
                            case 14:
                            case 15:
                                break;
                            case 16:
                            case 17:
                                break;
                            default:
                                i4 = 2;
                                break;
                        }
                        i++;
                    }
                    i4 = 0;
                    i++;
                }
                i4 = 1;
                i++;
            }
            return i4;
        }
    }

    /* compiled from: TextDirectionHeuristicsCompat.java */
    /* renamed from: tencent.m0.d$b */
    /* loaded from: classes.dex */
    public interface AbstractC3209b {
        /* renamed from: a */
        int mo7080a(CharSequence charSequence, int i, int i2);
    }

    /* compiled from: TextDirectionHeuristicsCompat.java */
    /* renamed from: tencent.m0.d$c */
    /* loaded from: classes.dex */
    public static abstract class AbstractC3210c implements TextDirectionHeuristicCompat {

        /* renamed from: a */
        public final AbstractC3209b f13631a;

        public AbstractC3210c(AbstractC3209b bVar) {
            this.f13631a = bVar;
        }

        /* renamed from: a */
        public abstract boolean mo7078a();

        /* renamed from: b */
        public boolean m7079b(CharSequence charSequence, int i, int i2) {
            if (i < 0 || i2 < 0 || charSequence.length() - i2 < i) {
                throw new IllegalArgumentException();
            }
            AbstractC3209b bVar = this.f13631a;
            if (bVar == null) {
                return mo7078a();
            }
            int a = bVar.mo7080a(charSequence, i, i2);
            if (a == 0) {
                return true;
            }
            if (a != 1) {
                return mo7078a();
            }
            return false;
        }
    }

    /* compiled from: TextDirectionHeuristicsCompat.java */
    /* renamed from: tencent.m0.d$d */
    /* loaded from: classes.dex */
    public static class C3211d extends AbstractC3210c {

        /* renamed from: b */
        public final boolean f13632b;

        public C3211d(AbstractC3209b bVar, boolean z) {
            super(bVar);
            this.f13632b = z;
        }

        @Override // tencent.p396m0.TextDirectionHeuristicsCompat.AbstractC3210c
        /* renamed from: a */
        public boolean mo7078a() {
            return this.f13632b;
        }
    }

    static {
        C3208a aVar = C3208a.f13630a;
        f13628c = new C3211d(aVar, false);
        f13629d = new C3211d(aVar, true);
    }
}
