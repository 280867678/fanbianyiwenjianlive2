package p063c.p118i.p182b.p183a;

import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* renamed from: c.i.b.a.i */
/* loaded from: classes.dex */
public final class C2629i {

    /* renamed from: a */
    private final AbstractC2618b f11986a;

    /* renamed from: b */
    private final boolean f11987b;

    /* renamed from: c */
    private final AbstractC2633c f11988c;

    /* renamed from: d */
    private final int f11989d;

    /* renamed from: c.i.b.a.i$a */
    /* loaded from: classes.dex */
    public static class C2630a implements AbstractC2633c {

        /* renamed from: a */
        final /* synthetic */ AbstractC2618b f11990a;

        /* renamed from: c.i.b.a.i$a$a */
        /* loaded from: classes.dex */
        public class C2631a extends AbstractC2632b {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C2631a(C2629i c2629i, CharSequence charSequence) {
                super(c2629i, charSequence);
                C2630a.this = r1;
            }

            @Override // p063c.p118i.p182b.p183a.C2629i.AbstractC2632b
            /* renamed from: e */
            int mo9422e(int i) {
                return i + 1;
            }

            @Override // p063c.p118i.p182b.p183a.C2629i.AbstractC2632b
            /* renamed from: f */
            int mo9423f(int i) {
                return C2630a.this.f11990a.mo9413c(this.f11992c, i);
            }
        }

        C2630a(AbstractC2618b abstractC2618b) {
            this.f11990a = abstractC2618b;
        }

        @Override // p063c.p118i.p182b.p183a.C2629i.AbstractC2633c
        /* renamed from: b */
        public AbstractC2632b mo9420a(C2629i c2629i, CharSequence charSequence) {
            return new C2631a(c2629i, charSequence);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.b.a.i$b */
    /* loaded from: classes.dex */
    public static abstract class AbstractC2632b extends AbstractC2615a<String> {

        /* renamed from: c */
        final CharSequence f11992c;

        /* renamed from: d */
        final AbstractC2618b f11993d;

        /* renamed from: e */
        final boolean f11994e;

        /* renamed from: f */
        int f11995f = 0;

        /* renamed from: g */
        int f11996g;

        protected AbstractC2632b(C2629i c2629i, CharSequence charSequence) {
            this.f11993d = c2629i.f11986a;
            this.f11994e = c2629i.f11987b;
            this.f11996g = c2629i.f11989d;
            this.f11992c = charSequence;
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x002f, code lost:
            if (r0 >= r1) goto L47;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x003d, code lost:
            if (r6.f11993d.mo9414e(r6.f11992c.charAt(r0)) == false) goto L21;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x003f, code lost:
            r0 = r0 + 1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0042, code lost:
            if (r1 <= r0) goto L46;
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x0052, code lost:
            if (r6.f11993d.mo9414e(r6.f11992c.charAt(r1 - 1)) == false) goto L27;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x0054, code lost:
            r1 = r1 - 1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x0059, code lost:
            if (r6.f11994e == false) goto L45;
         */
        @Override // p063c.p118i.p182b.p183a.AbstractC2615a
        /* renamed from: d */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public String mo9407a() {
            int i;
            int mo9423f;
            do {
                i = this.f11995f;
                while (true) {
                    int i2 = this.f11995f;
                    if (i2 == -1) {
                        return mo9408b();
                    }
                    mo9423f = mo9423f(i2);
                    if (mo9423f == -1) {
                        mo9423f = this.f11992c.length();
                        this.f11995f = -1;
                    } else {
                        this.f11995f = mo9422e(mo9423f);
                    }
                    int i3 = this.f11995f;
                    if (i3 == i) {
                        int i4 = i3 + 1;
                        this.f11995f = i4;
                        if (i4 > this.f11992c.length()) {
                            this.f11995f = -1;
                        }
                    }
                }
            } while (i == mo9423f);
            int i5 = this.f11996g;
            if (i5 == 1) {
                mo9423f = this.f11992c.length();
                this.f11995f = -1;
                while (mo9423f > i && this.f11993d.mo9414e(this.f11992c.charAt(mo9423f - 1))) {
                    mo9423f--;
                }
            } else {
                this.f11996g = i5 - 1;
            }
            return this.f11992c.subSequence(i, mo9423f).toString();
        }

        /* renamed from: e */
        abstract int mo9422e(int i);

        /* renamed from: f */
        abstract int mo9423f(int i);
    }

    /* renamed from: c.i.b.a.i$c */
    /* loaded from: classes.dex */
    public interface AbstractC2633c {
        /* renamed from: a */
        Iterator<String> mo9420a(C2629i c2629i, CharSequence charSequence);
    }

    private C2629i(AbstractC2633c abstractC2633c) {
        this(abstractC2633c, false, AbstractC2618b.m13044f(), SubsamplingScaleImageView.TILE_SIZE_AUTO);
    }

    private C2629i(AbstractC2633c abstractC2633c, boolean z, AbstractC2618b abstractC2618b, int i) {
        this.f11988c = abstractC2633c;
        this.f11987b = z;
        this.f11986a = abstractC2618b;
        this.f11989d = i;
    }

    /* renamed from: d */
    public static C2629i m13071d(char c) {
        return m13072e(AbstractC2618b.m13043d(c));
    }

    /* renamed from: e */
    public static C2629i m13072e(AbstractC2618b abstractC2618b) {
        C2627g.m13062i(abstractC2618b);
        return new C2629i(new C2630a(abstractC2618b));
    }

    /* renamed from: g */
    private Iterator<String> m13073g(CharSequence charSequence) {
        return this.f11988c.mo9420a(this, charSequence);
    }

    /* renamed from: f */
    public List<String> mo9419f(CharSequence charSequence) {
        C2627g.m13062i(charSequence);
        Iterator<String> m13073g = m13073g(charSequence);
        ArrayList arrayList = new ArrayList();
        while (m13073g.hasNext()) {
            arrayList.add(m13073g.next());
        }
        return Collections.unmodifiableList(arrayList);
    }
}
