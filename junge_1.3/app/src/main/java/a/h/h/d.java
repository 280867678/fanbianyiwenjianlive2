package a.h.h;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    public static final a.h.h.c f878a = new C0015d(null, false);

    /* renamed from: b  reason: collision with root package name */
    public static final a.h.h.c f879b = new C0015d(null, true);

    /* renamed from: c  reason: collision with root package name */
    public static final a.h.h.c f880c;

    /* renamed from: d  reason: collision with root package name */
    public static final a.h.h.c f881d;

    /* loaded from: classes.dex */
    public static class a implements b {

        /* renamed from: a  reason: collision with root package name */
        public static final a f882a = new a();

        @Override // a.h.h.d.b
        public int a(CharSequence charSequence, int i, int i2) {
            int i3 = i2 + i;
            int i4 = 2;
            while (i < i3 && i4 == 2) {
                byte directionality = Character.getDirectionality(charSequence.charAt(i));
                a.h.h.c cVar = d.f878a;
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

    /* loaded from: classes.dex */
    public interface b {
        int a(CharSequence charSequence, int i, int i2);
    }

    /* loaded from: classes.dex */
    public static abstract class c implements a.h.h.c {

        /* renamed from: a  reason: collision with root package name */
        public final b f883a;

        public c(b bVar) {
            this.f883a = bVar;
        }

        public abstract boolean a();

        public boolean b(CharSequence charSequence, int i, int i2) {
            if (i < 0 || i2 < 0 || charSequence.length() - i2 < i) {
                throw new IllegalArgumentException();
            }
            b bVar = this.f883a;
            if (bVar == null) {
                return a();
            }
            int a2 = bVar.a(charSequence, i, i2);
            if (a2 == 0) {
                return true;
            }
            if (a2 != 1) {
                return a();
            }
            return false;
        }
    }

    /* renamed from: a.h.h.d$d  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0015d extends c {

        /* renamed from: b  reason: collision with root package name */
        public final boolean f884b;

        public C0015d(b bVar, boolean z) {
            super(bVar);
            this.f884b = z;
        }

        @Override // a.h.h.d.c
        public boolean a() {
            return this.f884b;
        }
    }

    static {
        a aVar = a.f882a;
        f880c = new C0015d(aVar, false);
        f881d = new C0015d(aVar, true);
    }
}
