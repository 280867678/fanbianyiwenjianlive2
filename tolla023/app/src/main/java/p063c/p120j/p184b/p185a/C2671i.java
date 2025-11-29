package p063c.p120j.p184b.p185a;

import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* renamed from: c.j.b.a.i */
/* loaded from: classes.dex */
public final class C2671i {

    /* renamed from: a */
    private final AbstractC2660b f12020a;

    /* renamed from: b */
    private final boolean f12021b;

    /* renamed from: c */
    private final AbstractC2675c f12022c;

    /* renamed from: d */
    private final int f12023d;

    /* renamed from: c.j.b.a.i$a */
    /* loaded from: classes.dex */
    public static class C2672a implements AbstractC2675c {

        /* renamed from: a */
        final /* synthetic */ AbstractC2660b f12024a;

        /* renamed from: c.j.b.a.i$a$a */
        /* loaded from: classes.dex */
        public class C2673a extends AbstractC2674b {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C2673a(C2671i c2671i, CharSequence charSequence) {
                super(c2671i, charSequence);
                C2672a.this = r1;
            }

            @Override // p063c.p120j.p184b.p185a.C2671i.AbstractC2674b
            /* renamed from: e */
            int mo17377e(int i) {
                return i + 1;
            }

            @Override // p063c.p120j.p184b.p185a.C2671i.AbstractC2674b
            /* renamed from: f */
            int mo17376f(int i) {
                return C2672a.this.f12024a.mo17405c(this.f12026c, i);
            }
        }

        C2672a(AbstractC2660b abstractC2660b) {
            this.f12024a = abstractC2660b;
        }

        @Override // p063c.p120j.p184b.p185a.C2671i.AbstractC2675c
        /* renamed from: b */
        public AbstractC2674b mo17375a(C2671i c2671i, CharSequence charSequence) {
            return new C2673a(c2671i, charSequence);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.j.b.a.i$b */
    /* loaded from: classes.dex */
    public static abstract class AbstractC2674b extends AbstractC2657a<String> {

        /* renamed from: c */
        final CharSequence f12026c;

        /* renamed from: d */
        final AbstractC2660b f12027d;

        /* renamed from: e */
        final boolean f12028e;

        /* renamed from: f */
        int f12029f = 0;

        /* renamed from: g */
        int f12030g;

        protected AbstractC2674b(C2671i c2671i, CharSequence charSequence) {
            this.f12027d = c2671i.f12020a;
            this.f12028e = c2671i.f12021b;
            this.f12030g = c2671i.f12023d;
            this.f12026c = charSequence;
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x002f, code lost:
            if (r0 >= r1) goto L47;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x003d, code lost:
            if (r6.f12027d.mo17404e(r6.f12026c.charAt(r0)) == false) goto L21;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x003f, code lost:
            r0 = r0 + 1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0042, code lost:
            if (r1 <= r0) goto L46;
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x0052, code lost:
            if (r6.f12027d.mo17404e(r6.f12026c.charAt(r1 - 1)) == false) goto L27;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x0054, code lost:
            r1 = r1 - 1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x0059, code lost:
            if (r6.f12028e == false) goto L45;
         */
        @Override // p063c.p120j.p184b.p185a.AbstractC2657a
        /* renamed from: d */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public String mo17379a() {
            int i;
            int mo17376f;
            do {
                i = this.f12029f;
                while (true) {
                    int i2 = this.f12029f;
                    if (i2 == -1) {
                        return m17412b();
                    }
                    mo17376f = mo17376f(i2);
                    if (mo17376f == -1) {
                        mo17376f = this.f12026c.length();
                        this.f12029f = -1;
                    } else {
                        this.f12029f = mo17377e(mo17376f);
                    }
                    int i3 = this.f12029f;
                    if (i3 == i) {
                        int i4 = i3 + 1;
                        this.f12029f = i4;
                        if (i4 > this.f12026c.length()) {
                            this.f12029f = -1;
                        }
                    }
                }
            } while (i == mo17376f);
            int i5 = this.f12030g;
            if (i5 == 1) {
                mo17376f = this.f12026c.length();
                this.f12029f = -1;
                while (mo17376f > i && this.f12027d.mo17404e(this.f12026c.charAt(mo17376f - 1))) {
                    mo17376f--;
                }
            } else {
                this.f12030g = i5 - 1;
            }
            return this.f12026c.subSequence(i, mo17376f).toString();
        }

        /* renamed from: e */
        abstract int mo17377e(int i);

        /* renamed from: f */
        abstract int mo17376f(int i);
    }

    /* renamed from: c.j.b.a.i$c */
    /* loaded from: classes.dex */
    public interface AbstractC2675c {
        /* renamed from: a */
        Iterator<String> mo17375a(C2671i c2671i, CharSequence charSequence);
    }

    private C2671i(AbstractC2675c abstractC2675c) {
        this(abstractC2675c, false, AbstractC2660b.m17407f(), SubsamplingScaleImageView.TILE_SIZE_AUTO);
    }

    private C2671i(AbstractC2675c abstractC2675c, boolean z, AbstractC2660b abstractC2660b, int i) {
        this.f12022c = abstractC2675c;
        this.f12021b = z;
        this.f12020a = abstractC2660b;
        this.f12023d = i;
    }

    /* renamed from: d */
    public static C2671i m17384d(char c) {
        return m17383e(AbstractC2660b.m17408d(c));
    }

    /* renamed from: e */
    public static C2671i m17383e(AbstractC2660b abstractC2660b) {
        C2669g.m17393i(abstractC2660b);
        return new C2671i(new C2672a(abstractC2660b));
    }

    /* renamed from: g */
    private Iterator<String> m17381g(CharSequence charSequence) {
        return this.f12022c.mo17375a(this, charSequence);
    }

    /* renamed from: f */
    public List<String> m17382f(CharSequence charSequence) {
        C2669g.m17393i(charSequence);
        Iterator<String> m17381g = m17381g(charSequence);
        ArrayList arrayList = new ArrayList();
        while (m17381g.hasNext()) {
            arrayList.add(m17381g.next());
        }
        return Collections.unmodifiableList(arrayList);
    }
}
