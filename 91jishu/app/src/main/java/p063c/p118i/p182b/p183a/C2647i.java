package p063c.p118i.p182b.p183a;

import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* renamed from: c.i.b.a.i */
/* loaded from: classes.dex */
public final class C2647i {

    /* renamed from: a */
    private final AbstractC2636b f11992a;

    /* renamed from: b */
    private final boolean f11993b;

    /* renamed from: c */
    private final AbstractC2651c f11994c;

    /* renamed from: d */
    private final int f11995d;

    /* renamed from: c.i.b.a.i$a */
    /* loaded from: classes.dex */
    public static class C2648a implements AbstractC2651c {

        /* renamed from: a */
        final /* synthetic */ AbstractC2636b f11996a;

        /* renamed from: c.i.b.a.i$a$a */
        /* loaded from: classes.dex */
        public class C2649a extends AbstractC2650b {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C2649a(C2647i c2647i, CharSequence charSequence) {
                super(c2647i, charSequence);
                C2648a.this = r1;
            }

            @Override // p063c.p118i.p182b.p183a.C2647i.AbstractC2650b
            /* renamed from: e */
            int mo16370e(int i) {
                return i + 1;
            }

            @Override // p063c.p118i.p182b.p183a.C2647i.AbstractC2650b
            /* renamed from: f */
            int mo16369f(int i) {
                return C2648a.this.f11996a.mo16398c(this.f11998c, i);
            }
        }

        C2648a(AbstractC2636b abstractC2636b) {
            this.f11996a = abstractC2636b;
        }

        @Override // p063c.p118i.p182b.p183a.C2647i.AbstractC2651c
        /* renamed from: b */
        public AbstractC2650b mo16368a(C2647i c2647i, CharSequence charSequence) {
            return new C2649a(c2647i, charSequence);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.b.a.i$b */
    /* loaded from: classes.dex */
    public static abstract class AbstractC2650b extends AbstractC2633a<String> {

        /* renamed from: c */
        final CharSequence f11998c;

        /* renamed from: d */
        final AbstractC2636b f11999d;

        /* renamed from: e */
        final boolean f12000e;

        /* renamed from: f */
        int f12001f = 0;

        /* renamed from: g */
        int f12002g;

        protected AbstractC2650b(C2647i c2647i, CharSequence charSequence) {
            this.f11999d = c2647i.f11992a;
            this.f12000e = c2647i.f11993b;
            this.f12002g = c2647i.f11995d;
            this.f11998c = charSequence;
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x002f, code lost:
            if (r0 >= r1) goto L47;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x003d, code lost:
            if (r6.f11999d.mo16397e(r6.f11998c.charAt(r0)) == false) goto L21;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x003f, code lost:
            r0 = r0 + 1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0042, code lost:
            if (r1 <= r0) goto L46;
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x0052, code lost:
            if (r6.f11999d.mo16397e(r6.f11998c.charAt(r1 - 1)) == false) goto L27;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x0054, code lost:
            r1 = r1 - 1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x0059, code lost:
            if (r6.f12000e == false) goto L45;
         */
        @Override // p063c.p118i.p182b.p183a.AbstractC2633a
        /* renamed from: d */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public String mo16372a() {
            int i;
            int mo16369f;
            do {
                i = this.f12001f;
                while (true) {
                    int i2 = this.f12001f;
                    if (i2 == -1) {
                        return m16405b();
                    }
                    mo16369f = mo16369f(i2);
                    if (mo16369f == -1) {
                        mo16369f = this.f11998c.length();
                        this.f12001f = -1;
                    } else {
                        this.f12001f = mo16370e(mo16369f);
                    }
                    int i3 = this.f12001f;
                    if (i3 == i) {
                        int i4 = i3 + 1;
                        this.f12001f = i4;
                        if (i4 > this.f11998c.length()) {
                            this.f12001f = -1;
                        }
                    }
                }
            } while (i == mo16369f);
            int i5 = this.f12002g;
            if (i5 == 1) {
                mo16369f = this.f11998c.length();
                this.f12001f = -1;
                while (mo16369f > i && this.f11999d.mo16397e(this.f11998c.charAt(mo16369f - 1))) {
                    mo16369f--;
                }
            } else {
                this.f12002g = i5 - 1;
            }
            return this.f11998c.subSequence(i, mo16369f).toString();
        }

        /* renamed from: e */
        abstract int mo16370e(int i);

        /* renamed from: f */
        abstract int mo16369f(int i);
    }

    /* renamed from: c.i.b.a.i$c */
    /* loaded from: classes.dex */
    public interface AbstractC2651c {
        /* renamed from: a */
        Iterator<String> mo16368a(C2647i c2647i, CharSequence charSequence);
    }

    private C2647i(AbstractC2651c abstractC2651c) {
        this(abstractC2651c, false, AbstractC2636b.m16400f(), SubsamplingScaleImageView.TILE_SIZE_AUTO);
    }

    private C2647i(AbstractC2651c abstractC2651c, boolean z, AbstractC2636b abstractC2636b, int i) {
        this.f11994c = abstractC2651c;
        this.f11993b = z;
        this.f11992a = abstractC2636b;
        this.f11995d = i;
    }

    /* renamed from: d */
    public static C2647i m16377d(char c) {
        return m16376e(AbstractC2636b.m16401d(c));
    }

    /* renamed from: e */
    public static C2647i m16376e(AbstractC2636b abstractC2636b) {
        C2645g.m16386i(abstractC2636b);
        return new C2647i(new C2648a(abstractC2636b));
    }

    /* renamed from: g */
    private Iterator<String> m16374g(CharSequence charSequence) {
        return this.f11994c.mo16368a(this, charSequence);
    }

    /* renamed from: f */
    public List<String> m16375f(CharSequence charSequence) {
        C2645g.m16386i(charSequence);
        Iterator<String> m16374g = m16374g(charSequence);
        ArrayList arrayList = new ArrayList();
        while (m16374g.hasNext()) {
            arrayList.add(m16374g.next());
        }
        return Collections.unmodifiableList(arrayList);
    }
}
