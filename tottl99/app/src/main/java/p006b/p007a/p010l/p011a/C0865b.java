package p006b.p007a.p010l.p011a;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.SystemClock;
import android.util.SparseArray;
import androidx.core.graphics.drawable.C0474a;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: b.a.l.a.b */
/* loaded from: classes.dex */
public class C0865b extends Drawable implements Drawable.Callback {

    /* renamed from: a */
    private AbstractC0868c f4688a;

    /* renamed from: b */
    private Rect f4689b;

    /* renamed from: c */
    private Drawable f4690c;

    /* renamed from: d */
    private Drawable f4691d;

    /* renamed from: f */
    private boolean f4693f;

    /* renamed from: h */
    private boolean f4695h;

    /* renamed from: i */
    private Runnable f4696i;

    /* renamed from: j */
    private long f4697j;

    /* renamed from: k */
    private long f4698k;

    /* renamed from: l */
    private C0867b f4699l;

    /* renamed from: e */
    private int f4692e = 255;

    /* renamed from: g */
    private int f4694g = -1;

    /* renamed from: b.a.l.a.b$a */
    /* loaded from: classes.dex */
    class RunnableC0866a implements Runnable {
        RunnableC0866a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C0865b.this.mo5078a(true);
            C0865b.this.invalidateSelf();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b.a.l.a.b$b */
    /* loaded from: classes.dex */
    public static class C0867b implements Drawable.Callback {

        /* renamed from: a */
        private Drawable.Callback f4701a;

        C0867b() {
        }

        /* renamed from: a */
        public Drawable.Callback mo5086a() {
            Drawable.Callback callback = this.f4701a;
            this.f4701a = null;
            return callback;
        }

        /* renamed from: b */
        public C0867b mo5087b(Drawable.Callback callback) {
            this.f4701a = callback;
            return this;
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(Drawable drawable) {
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
            Drawable.Callback callback = this.f4701a;
            if (callback != null) {
                callback.scheduleDrawable(drawable, runnable, j);
            }
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
            Drawable.Callback callback = this.f4701a;
            if (callback != null) {
                callback.unscheduleDrawable(drawable, runnable);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b.a.l.a.b$c */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0868c extends Drawable.ConstantState {

        /* renamed from: A */
        int f4702A;

        /* renamed from: B */
        int f4703B;

        /* renamed from: C */
        boolean f4704C;

        /* renamed from: D */
        ColorFilter f4705D;

        /* renamed from: E */
        boolean f4706E;

        /* renamed from: F */
        ColorStateList f4707F;

        /* renamed from: G */
        PorterDuff.Mode f4708G;

        /* renamed from: H */
        boolean f4709H;

        /* renamed from: I */
        boolean f4710I;

        /* renamed from: a */
        final C0865b f4711a;

        /* renamed from: b */
        Resources f4712b;

        /* renamed from: c */
        int f4713c;

        /* renamed from: d */
        int f4714d;

        /* renamed from: e */
        int f4715e;

        /* renamed from: f */
        SparseArray<Drawable.ConstantState> f4716f;

        /* renamed from: g */
        Drawable[] f4717g;

        /* renamed from: h */
        int f4718h;

        /* renamed from: i */
        boolean f4719i;

        /* renamed from: j */
        boolean f4720j;

        /* renamed from: k */
        Rect f4721k;

        /* renamed from: l */
        boolean f4722l;

        /* renamed from: m */
        boolean f4723m;

        /* renamed from: n */
        int f4724n;

        /* renamed from: o */
        int f4725o;

        /* renamed from: p */
        int f4726p;

        /* renamed from: q */
        int f4727q;

        /* renamed from: r */
        boolean f4728r;

        /* renamed from: s */
        int f4729s;

        /* renamed from: t */
        boolean f4730t;

        /* renamed from: u */
        boolean f4731u;

        /* renamed from: v */
        boolean f4732v;

        /* renamed from: w */
        boolean f4733w;

        /* renamed from: x */
        boolean f4734x;

        /* renamed from: y */
        boolean f4735y;

        /* renamed from: z */
        int f4736z;

        /* JADX INFO: Access modifiers changed from: package-private */
        public AbstractC0868c(AbstractC0868c abstractC0868c, C0865b c0865b, Resources resources) {
            this.f4713c = 160;
            this.f4719i = false;
            this.f4722l = false;
            this.f4734x = true;
            this.f4702A = 0;
            this.f4703B = 0;
            this.f4711a = c0865b;
            this.f4712b = resources != null ? resources : abstractC0868c != null ? abstractC0868c.f4712b : null;
            int m4901f = C0865b.m4901f(resources, abstractC0868c != null ? abstractC0868c.f4713c : 0);
            this.f4713c = m4901f;
            if (abstractC0868c == null) {
                this.f4717g = new Drawable[10];
                this.f4718h = 0;
                return;
            }
            this.f4714d = abstractC0868c.f4714d;
            this.f4715e = abstractC0868c.f4715e;
            this.f4732v = true;
            this.f4733w = true;
            this.f4719i = abstractC0868c.f4719i;
            this.f4722l = abstractC0868c.f4722l;
            this.f4734x = abstractC0868c.f4734x;
            this.f4735y = abstractC0868c.f4735y;
            this.f4736z = abstractC0868c.f4736z;
            this.f4702A = abstractC0868c.f4702A;
            this.f4703B = abstractC0868c.f4703B;
            this.f4704C = abstractC0868c.f4704C;
            this.f4705D = abstractC0868c.f4705D;
            this.f4706E = abstractC0868c.f4706E;
            this.f4707F = abstractC0868c.f4707F;
            this.f4708G = abstractC0868c.f4708G;
            this.f4709H = abstractC0868c.f4709H;
            this.f4710I = abstractC0868c.f4710I;
            if (abstractC0868c.f4713c == m4901f) {
                if (abstractC0868c.f4720j) {
                    this.f4721k = new Rect(abstractC0868c.f4721k);
                    this.f4720j = true;
                }
                if (abstractC0868c.f4723m) {
                    this.f4724n = abstractC0868c.f4724n;
                    this.f4725o = abstractC0868c.f4725o;
                    this.f4726p = abstractC0868c.f4726p;
                    this.f4727q = abstractC0868c.f4727q;
                    this.f4723m = true;
                }
            }
            if (abstractC0868c.f4728r) {
                this.f4729s = abstractC0868c.f4729s;
                this.f4728r = true;
            }
            if (abstractC0868c.f4730t) {
                this.f4731u = abstractC0868c.f4731u;
                this.f4730t = true;
            }
            Drawable[] drawableArr = abstractC0868c.f4717g;
            this.f4717g = new Drawable[drawableArr.length];
            this.f4718h = abstractC0868c.f4718h;
            SparseArray<Drawable.ConstantState> sparseArray = abstractC0868c.f4716f;
            this.f4716f = sparseArray != null ? sparseArray.clone() : new SparseArray<>(this.f4718h);
            int i = this.f4718h;
            for (int i2 = 0; i2 < i; i2++) {
                if (drawableArr[i2] != null) {
                    Drawable.ConstantState constantState = drawableArr[i2].getConstantState();
                    if (constantState != null) {
                        this.f4716f.put(i2, constantState);
                    } else {
                        this.f4717g[i2] = drawableArr[i2];
                    }
                }
            }
        }

        /* renamed from: e */
        private void m4910e() {
            SparseArray<Drawable.ConstantState> sparseArray = this.f4716f;
            if (sparseArray != null) {
                int size = sparseArray.size();
                for (int i = 0; i < size; i++) {
                    this.f4717g[this.f4716f.keyAt(i)] = m4911s(this.f4716f.valueAt(i).newDrawable(this.f4712b));
                }
                this.f4716f = null;
            }
        }

        /* renamed from: s */
        private Drawable m4911s(Drawable drawable) {
            if (Build.VERSION.SDK_INT >= 23) {
                drawable.setLayoutDirection(this.f4736z);
            }
            Drawable mutate = drawable.mutate();
            mutate.setCallback(this.f4711a);
            return mutate;
        }

        /* renamed from: a */
        public final int mo5091a(Drawable drawable) {
            int i = this.f4718h;
            if (i >= this.f4717g.length) {
                mo5106o(i, i + 10);
            }
            drawable.mutate();
            drawable.setVisible(false, true);
            drawable.setCallback(this.f4711a);
            this.f4717g[i] = drawable;
            this.f4718h++;
            this.f4715e = drawable.getChangingConfigurations() | this.f4715e;
            mo5107p();
            this.f4721k = null;
            this.f4720j = false;
            this.f4723m = false;
            this.f4732v = false;
            return i;
        }

        /* renamed from: b */
        final void mo5092b(Resources.Theme theme) {
            if (theme != null) {
                m4910e();
                int i = this.f4718h;
                Drawable[] drawableArr = this.f4717g;
                for (int i2 = 0; i2 < i; i2++) {
                    if (drawableArr[i2] != null && drawableArr[i2].canApplyTheme()) {
                        drawableArr[i2].applyTheme(theme);
                        this.f4715e |= drawableArr[i2].getChangingConfigurations();
                    }
                }
                mo5114y(theme.getResources());
            }
        }

        /* renamed from: c */
        public synchronized boolean mo5093c() {
            if (this.f4732v) {
                return this.f4733w;
            }
            m4910e();
            this.f4732v = true;
            int i = this.f4718h;
            Drawable[] drawableArr = this.f4717g;
            for (int i2 = 0; i2 < i; i2++) {
                if (drawableArr[i2].getConstantState() == null) {
                    this.f4733w = false;
                    return false;
                }
            }
            this.f4733w = true;
            return true;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            int i = this.f4718h;
            Drawable[] drawableArr = this.f4717g;
            for (int i2 = 0; i2 < i; i2++) {
                Drawable drawable = drawableArr[i2];
                if (drawable == null) {
                    Drawable.ConstantState constantState = this.f4716f.get(i2);
                    if (constantState != null && constantState.canApplyTheme()) {
                        return true;
                    }
                } else if (drawable.canApplyTheme()) {
                    return true;
                }
            }
            return false;
        }

        /* renamed from: d */
        protected void mo5095d() {
            this.f4723m = true;
            m4910e();
            int i = this.f4718h;
            Drawable[] drawableArr = this.f4717g;
            this.f4725o = -1;
            this.f4724n = -1;
            this.f4727q = 0;
            this.f4726p = 0;
            for (int i2 = 0; i2 < i; i2++) {
                Drawable drawable = drawableArr[i2];
                int intrinsicWidth = drawable.getIntrinsicWidth();
                if (intrinsicWidth > this.f4724n) {
                    this.f4724n = intrinsicWidth;
                }
                int intrinsicHeight = drawable.getIntrinsicHeight();
                if (intrinsicHeight > this.f4725o) {
                    this.f4725o = intrinsicHeight;
                }
                int minimumWidth = drawable.getMinimumWidth();
                if (minimumWidth > this.f4726p) {
                    this.f4726p = minimumWidth;
                }
                int minimumHeight = drawable.getMinimumHeight();
                if (minimumHeight > this.f4727q) {
                    this.f4727q = minimumHeight;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: f */
        public final int mo5096f() {
            return this.f4717g.length;
        }

        /* renamed from: g */
        public final Drawable mo5097g(int i) {
            int indexOfKey;
            Drawable drawable = this.f4717g[i];
            if (drawable != null) {
                return drawable;
            }
            SparseArray<Drawable.ConstantState> sparseArray = this.f4716f;
            if (sparseArray == null || (indexOfKey = sparseArray.indexOfKey(i)) < 0) {
                return null;
            }
            Drawable m4911s = m4911s(this.f4716f.valueAt(indexOfKey).newDrawable(this.f4712b));
            this.f4717g[i] = m4911s;
            this.f4716f.removeAt(indexOfKey);
            if (this.f4716f.size() == 0) {
                this.f4716f = null;
            }
            return m4911s;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f4714d | this.f4715e;
        }

        /* renamed from: h */
        public final int mo5099h() {
            return this.f4718h;
        }

        /* renamed from: i */
        public final int mo5100i() {
            if (!this.f4723m) {
                mo5095d();
            }
            return this.f4725o;
        }

        /* renamed from: j */
        public final int mo5101j() {
            if (!this.f4723m) {
                mo5095d();
            }
            return this.f4727q;
        }

        /* renamed from: k */
        public final int mo5102k() {
            if (!this.f4723m) {
                mo5095d();
            }
            return this.f4726p;
        }

        /* renamed from: l */
        public final Rect mo5103l() {
            Rect rect = null;
            if (this.f4719i) {
                return null;
            }
            Rect rect2 = this.f4721k;
            if (rect2 != null || this.f4720j) {
                return rect2;
            }
            m4910e();
            Rect rect3 = new Rect();
            int i = this.f4718h;
            Drawable[] drawableArr = this.f4717g;
            for (int i2 = 0; i2 < i; i2++) {
                if (drawableArr[i2].getPadding(rect3)) {
                    if (rect == null) {
                        rect = new Rect(0, 0, 0, 0);
                    }
                    int i3 = rect3.left;
                    if (i3 > rect.left) {
                        rect.left = i3;
                    }
                    int i4 = rect3.top;
                    if (i4 > rect.top) {
                        rect.top = i4;
                    }
                    int i5 = rect3.right;
                    if (i5 > rect.right) {
                        rect.right = i5;
                    }
                    int i6 = rect3.bottom;
                    if (i6 > rect.bottom) {
                        rect.bottom = i6;
                    }
                }
            }
            this.f4720j = true;
            this.f4721k = rect;
            return rect;
        }

        /* renamed from: m */
        public final int mo5104m() {
            if (!this.f4723m) {
                mo5095d();
            }
            return this.f4724n;
        }

        /* renamed from: n */
        public final int mo5105n() {
            if (this.f4728r) {
                return this.f4729s;
            }
            m4910e();
            int i = this.f4718h;
            Drawable[] drawableArr = this.f4717g;
            int opacity = i > 0 ? drawableArr[0].getOpacity() : -2;
            for (int i2 = 1; i2 < i; i2++) {
                opacity = Drawable.resolveOpacity(opacity, drawableArr[i2].getOpacity());
            }
            this.f4729s = opacity;
            this.f4728r = true;
            return opacity;
        }

        /* renamed from: o */
        public void mo5106o(int i, int i2) {
            Drawable[] drawableArr = new Drawable[i2];
            System.arraycopy(this.f4717g, 0, drawableArr, 0, i);
            this.f4717g = drawableArr;
        }

        /* renamed from: p */
        void mo5107p() {
            this.f4728r = false;
            this.f4730t = false;
        }

        /* renamed from: q */
        public final boolean mo5108q() {
            return this.f4722l;
        }

        /* renamed from: r */
        abstract void mo5072r();

        /* renamed from: t */
        public final void mo5109t(boolean z) {
            this.f4722l = z;
        }

        /* renamed from: u */
        public final void mo5110u(int i) {
            this.f4702A = i;
        }

        /* renamed from: v */
        public final void mo5111v(int i) {
            this.f4703B = i;
        }

        /* renamed from: w */
        final boolean mo5112w(int i, int i2) {
            int i3 = this.f4718h;
            Drawable[] drawableArr = this.f4717g;
            boolean z = false;
            for (int i4 = 0; i4 < i3; i4++) {
                if (drawableArr[i4] != null) {
                    boolean layoutDirection = Build.VERSION.SDK_INT >= 23 ? drawableArr[i4].setLayoutDirection(i) : false;
                    if (i4 == i2) {
                        z = layoutDirection;
                    }
                }
            }
            this.f4736z = i;
            return z;
        }

        /* renamed from: x */
        public final void mo5113x(boolean z) {
            this.f4719i = z;
        }

        /* renamed from: y */
        final void mo5114y(Resources resources) {
            if (resources != null) {
                this.f4712b = resources;
                int m4901f = C0865b.m4901f(resources, this.f4713c);
                int i = this.f4713c;
                this.f4713c = m4901f;
                if (i == m4901f) {
                    return;
                }
                this.f4723m = false;
                this.f4720j = false;
            }
        }
    }

    /* renamed from: d */
    private void m4899d(Drawable drawable) {
        if (this.f4699l == null) {
            this.f4699l = new C0867b();
        }
        drawable.setCallback(this.f4699l.mo5087b(drawable.getCallback()));
        try {
            if (this.f4688a.f4702A <= 0 && this.f4693f) {
                drawable.setAlpha(this.f4692e);
            }
            AbstractC0868c abstractC0868c = this.f4688a;
            if (abstractC0868c.f4706E) {
                drawable.setColorFilter(abstractC0868c.f4705D);
            } else {
                if (abstractC0868c.f4709H) {
                    C0474a.m2575o(drawable, abstractC0868c.f4707F);
                }
                AbstractC0868c abstractC0868c2 = this.f4688a;
                if (abstractC0868c2.f4710I) {
                    C0474a.m2576p(drawable, abstractC0868c2.f4708G);
                }
            }
            drawable.setVisible(isVisible(), true);
            drawable.setDither(this.f4688a.f4734x);
            drawable.setState(getState());
            drawable.setLevel(getLevel());
            drawable.setBounds(getBounds());
            int i = Build.VERSION.SDK_INT;
            if (i >= 23) {
                drawable.setLayoutDirection(getLayoutDirection());
            }
            if (i >= 19) {
                drawable.setAutoMirrored(this.f4688a.f4704C);
            }
            Rect rect = this.f4689b;
            if (i >= 21 && rect != null) {
                drawable.setHotspotBounds(rect.left, rect.top, rect.right, rect.bottom);
            }
        } finally {
            drawable.setCallback(this.f4699l.mo5086a());
        }
    }

    /* renamed from: e */
    private boolean m4900e() {
        return isAutoMirrored() && C0474a.m2566f(this) == 1;
    }

    /* renamed from: f */
    static int m4901f(Resources resources, int i) {
        if (resources != null) {
            i = resources.getDisplayMetrics().densityDpi;
        }
        if (i == 0) {
            return 160;
        }
        return i;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0066 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void mo5078a(boolean z) {
        boolean z2;
        Drawable drawable;
        boolean z3 = true;
        this.f4693f = true;
        long uptimeMillis = SystemClock.uptimeMillis();
        Drawable drawable2 = this.f4690c;
        if (drawable2 != null) {
            long j = this.f4697j;
            if (j != 0) {
                if (j <= uptimeMillis) {
                    drawable2.setAlpha(this.f4692e);
                } else {
                    drawable2.setAlpha(((255 - (((int) ((j - uptimeMillis) * 255)) / this.f4688a.f4702A)) * this.f4692e) / 255);
                    z2 = true;
                    drawable = this.f4691d;
                    if (drawable != null) {
                        long j2 = this.f4698k;
                        if (j2 != 0) {
                            if (j2 > uptimeMillis) {
                                drawable.setAlpha(((((int) ((j2 - uptimeMillis) * 255)) / this.f4688a.f4703B) * this.f4692e) / 255);
                                if (z || !z3) {
                                    return;
                                }
                                scheduleSelf(this.f4696i, uptimeMillis + 16);
                                return;
                            }
                            drawable.setVisible(false, false);
                            this.f4691d = null;
                        }
                        z3 = z2;
                        if (z) {
                            return;
                        }
                        return;
                    }
                    this.f4698k = 0L;
                    z3 = z2;
                    if (z) {
                    }
                }
            }
            z2 = false;
            drawable = this.f4691d;
            if (drawable != null) {
            }
            this.f4698k = 0L;
            z3 = z2;
            if (z) {
            }
        }
        this.f4697j = 0L;
        z2 = false;
        drawable = this.f4691d;
        if (drawable != null) {
        }
        this.f4698k = 0L;
        z3 = z2;
        if (z) {
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void applyTheme(Resources.Theme theme) {
        this.f4688a.mo5092b(theme);
    }

    /* renamed from: b */
    AbstractC0868c mo5027b() {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public int mo5079c() {
        return this.f4694g;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        return this.f4688a.canApplyTheme();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.f4690c;
        if (drawable != null) {
            drawable.draw(canvas);
        }
        Drawable drawable2 = this.f4691d;
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0073  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean mo5080g(int i) {
        Runnable runnable;
        if (i == this.f4694g) {
            return false;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        if (this.f4688a.f4703B > 0) {
            Drawable drawable = this.f4691d;
            if (drawable != null) {
                drawable.setVisible(false, false);
            }
            Drawable drawable2 = this.f4690c;
            if (drawable2 != null) {
                this.f4691d = drawable2;
                this.f4698k = this.f4688a.f4703B + uptimeMillis;
            } else {
                this.f4691d = null;
                this.f4698k = 0L;
            }
        } else {
            Drawable drawable3 = this.f4690c;
            if (drawable3 != null) {
                drawable3.setVisible(false, false);
            }
        }
        if (i >= 0) {
            AbstractC0868c abstractC0868c = this.f4688a;
            if (i < abstractC0868c.f4718h) {
                Drawable mo5097g = abstractC0868c.mo5097g(i);
                this.f4690c = mo5097g;
                this.f4694g = i;
                if (mo5097g != null) {
                    int i2 = this.f4688a.f4702A;
                    if (i2 > 0) {
                        this.f4697j = uptimeMillis + i2;
                    }
                    m4899d(mo5097g);
                }
                if (this.f4697j == 0 || this.f4698k != 0) {
                    runnable = this.f4696i;
                    if (runnable != null) {
                        this.f4696i = new RunnableC0866a();
                    } else {
                        unscheduleSelf(runnable);
                    }
                    mo5078a(true);
                }
                invalidateSelf();
                return true;
            }
        }
        this.f4690c = null;
        this.f4694g = -1;
        if (this.f4697j == 0) {
        }
        runnable = this.f4696i;
        if (runnable != null) {
        }
        mo5078a(true);
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f4692e;
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        return super.getChangingConfigurations() | this.f4688a.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (this.f4688a.mo5093c()) {
            this.f4688a.f4714d = getChangingConfigurations();
            return this.f4688a;
        }
        return null;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable getCurrent() {
        return this.f4690c;
    }

    @Override // android.graphics.drawable.Drawable
    public void getHotspotBounds(Rect rect) {
        Rect rect2 = this.f4689b;
        if (rect2 != null) {
            rect.set(rect2);
        } else {
            super.getHotspotBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        if (this.f4688a.mo5108q()) {
            return this.f4688a.mo5100i();
        }
        Drawable drawable = this.f4690c;
        if (drawable == null) {
            return -1;
        }
        return drawable.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        if (this.f4688a.mo5108q()) {
            return this.f4688a.mo5104m();
        }
        Drawable drawable = this.f4690c;
        if (drawable == null) {
            return -1;
        }
        return drawable.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        if (this.f4688a.mo5108q()) {
            return this.f4688a.mo5101j();
        }
        Drawable drawable = this.f4690c;
        if (drawable == null) {
            return 0;
        }
        return drawable.getMinimumHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        if (this.f4688a.mo5108q()) {
            return this.f4688a.mo5102k();
        }
        Drawable drawable = this.f4690c;
        if (drawable == null) {
            return 0;
        }
        return drawable.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f4690c;
        if (drawable == null || !drawable.isVisible()) {
            return -2;
        }
        return this.f4688a.mo5105n();
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        Drawable drawable = this.f4690c;
        if (drawable != null) {
            drawable.getOutline(outline);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        boolean padding;
        Rect mo5103l = this.f4688a.mo5103l();
        if (mo5103l != null) {
            rect.set(mo5103l);
            padding = (mo5103l.right | ((mo5103l.left | mo5103l.top) | mo5103l.bottom)) != 0;
        } else {
            Drawable drawable = this.f4690c;
            padding = drawable != null ? drawable.getPadding(rect) : super.getPadding(rect);
        }
        if (m4900e()) {
            int i = rect.left;
            rect.left = rect.right;
            rect.right = i;
        }
        return padding;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public void mo5041h(AbstractC0868c abstractC0868c) {
        this.f4688a = abstractC0868c;
        int i = this.f4694g;
        if (i >= 0) {
            Drawable mo5097g = abstractC0868c.mo5097g(i);
            this.f4690c = mo5097g;
            if (mo5097g != null) {
                m4899d(mo5097g);
            }
        }
        this.f4691d = null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public final void mo5082i(Resources resources) {
        this.f4688a.mo5114y(resources);
    }

    public void invalidateDrawable(Drawable drawable) {
        AbstractC0868c abstractC0868c = this.f4688a;
        if (abstractC0868c != null) {
            abstractC0868c.mo5107p();
        }
        if (drawable != this.f4690c || getCallback() == null) {
            return;
        }
        getCallback().invalidateDrawable(this);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        return this.f4688a.f4704C;
    }

    @Override // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        boolean z;
        Drawable drawable = this.f4691d;
        boolean z2 = true;
        if (drawable != null) {
            drawable.jumpToCurrentState();
            this.f4691d = null;
            z = true;
        } else {
            z = false;
        }
        Drawable drawable2 = this.f4690c;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
            if (this.f4693f) {
                this.f4690c.setAlpha(this.f4692e);
            }
        }
        if (this.f4698k != 0) {
            this.f4698k = 0L;
            z = true;
        }
        if (this.f4697j != 0) {
            this.f4697j = 0L;
        } else {
            z2 = z;
        }
        if (z2) {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.f4695h && super.mutate() == this) {
            AbstractC0868c mo5027b = mo5027b();
            mo5027b.mo5072r();
            mo5041h(mo5027b);
            this.f4695h = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        Drawable drawable = this.f4691d;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
        Drawable drawable2 = this.f4690c;
        if (drawable2 != null) {
            drawable2.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i) {
        return this.f4688a.mo5112w(i, mo5079c());
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i) {
        Drawable drawable = this.f4691d;
        if (drawable != null) {
            return drawable.setLevel(i);
        }
        Drawable drawable2 = this.f4690c;
        if (drawable2 == null) {
            return false;
        }
        return drawable2.setLevel(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        Drawable drawable = this.f4691d;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        Drawable drawable2 = this.f4690c;
        if (drawable2 == null) {
            return false;
        }
        return drawable2.setState(iArr);
    }

    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        if (drawable != this.f4690c || getCallback() == null) {
            return;
        }
        getCallback().scheduleDrawable(this, runnable, j);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (!this.f4693f || this.f4692e != i) {
            this.f4693f = true;
            this.f4692e = i;
            Drawable drawable = this.f4690c;
            if (drawable == null) {
                return;
            }
            if (this.f4697j == 0) {
                drawable.setAlpha(i);
            } else {
                mo5078a(false);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z) {
        AbstractC0868c abstractC0868c = this.f4688a;
        if (abstractC0868c.f4704C != z) {
            abstractC0868c.f4704C = z;
            Drawable drawable = this.f4690c;
            if (drawable == null) {
                return;
            }
            C0474a.m2570j(drawable, z);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        AbstractC0868c abstractC0868c = this.f4688a;
        abstractC0868c.f4706E = true;
        if (abstractC0868c.f4705D != colorFilter) {
            abstractC0868c.f4705D = colorFilter;
            Drawable drawable = this.f4690c;
            if (drawable == null) {
                return;
            }
            drawable.setColorFilter(colorFilter);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z) {
        AbstractC0868c abstractC0868c = this.f4688a;
        if (abstractC0868c.f4734x != z) {
            abstractC0868c.f4734x = z;
            Drawable drawable = this.f4690c;
            if (drawable == null) {
                return;
            }
            drawable.setDither(z);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspot(float f, float f2) {
        Drawable drawable = this.f4690c;
        if (drawable != null) {
            C0474a.m2571k(drawable, f, f2);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspotBounds(int i, int i2, int i3, int i4) {
        Rect rect = this.f4689b;
        if (rect == null) {
            this.f4689b = new Rect(i, i2, i3, i4);
        } else {
            rect.set(i, i2, i3, i4);
        }
        Drawable drawable = this.f4690c;
        if (drawable != null) {
            C0474a.m2572l(drawable, i, i2, i3, i4);
        }
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.AbstractC0475b
    public void setTintList(ColorStateList colorStateList) {
        AbstractC0868c abstractC0868c = this.f4688a;
        abstractC0868c.f4709H = true;
        if (abstractC0868c.f4707F != colorStateList) {
            abstractC0868c.f4707F = colorStateList;
            C0474a.m2575o(this.f4690c, colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.AbstractC0475b
    public void setTintMode(PorterDuff.Mode mode) {
        AbstractC0868c abstractC0868c = this.f4688a;
        abstractC0868c.f4710I = true;
        if (abstractC0868c.f4708G != mode) {
            abstractC0868c.f4708G = mode;
            C0474a.m2576p(this.f4690c, mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        Drawable drawable = this.f4691d;
        if (drawable != null) {
            drawable.setVisible(z, z2);
        }
        Drawable drawable2 = this.f4690c;
        if (drawable2 != null) {
            drawable2.setVisible(z, z2);
        }
        return visible;
    }

    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        if (drawable != this.f4690c || getCallback() == null) {
            return;
        }
        getCallback().unscheduleDrawable(this, runnable);
    }
}
