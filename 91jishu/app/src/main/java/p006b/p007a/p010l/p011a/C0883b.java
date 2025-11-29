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
import androidx.core.graphics.drawable.C0485a;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: b.a.l.a.b */
/* loaded from: classes.dex */
public class C0883b extends Drawable implements Drawable.Callback {

    /* renamed from: a */
    private AbstractC0886c f4694a;

    /* renamed from: b */
    private Rect f4695b;

    /* renamed from: c */
    private Drawable f4696c;

    /* renamed from: d */
    private Drawable f4697d;

    /* renamed from: f */
    private boolean f4699f;

    /* renamed from: h */
    private boolean f4701h;

    /* renamed from: i */
    private Runnable f4702i;

    /* renamed from: j */
    private long f4703j;

    /* renamed from: k */
    private long f4704k;

    /* renamed from: l */
    private C0885b f4705l;

    /* renamed from: e */
    private int f4698e = 255;

    /* renamed from: g */
    private int f4700g = -1;

    /* renamed from: b.a.l.a.b$a */
    /* loaded from: classes.dex */
    class RunnableC0884a implements Runnable {
        RunnableC0884a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C0883b.this.m22713a(true);
            C0883b.this.invalidateSelf();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b.a.l.a.b$b */
    /* loaded from: classes.dex */
    public static class C0885b implements Drawable.Callback {

        /* renamed from: a */
        private Drawable.Callback f4707a;

        C0885b() {
        }

        /* renamed from: a */
        public Drawable.Callback m22706a() {
            Drawable.Callback callback = this.f4707a;
            this.f4707a = null;
            return callback;
        }

        /* renamed from: b */
        public C0885b m22705b(Drawable.Callback callback) {
            this.f4707a = callback;
            return this;
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(Drawable drawable) {
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
            Drawable.Callback callback = this.f4707a;
            if (callback != null) {
                callback.scheduleDrawable(drawable, runnable, j);
            }
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
            Drawable.Callback callback = this.f4707a;
            if (callback != null) {
                callback.unscheduleDrawable(drawable, runnable);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b.a.l.a.b$c */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0886c extends Drawable.ConstantState {

        /* renamed from: A */
        int f4708A;

        /* renamed from: B */
        int f4709B;

        /* renamed from: C */
        boolean f4710C;

        /* renamed from: D */
        ColorFilter f4711D;

        /* renamed from: E */
        boolean f4712E;

        /* renamed from: F */
        ColorStateList f4713F;

        /* renamed from: G */
        PorterDuff.Mode f4714G;

        /* renamed from: H */
        boolean f4715H;

        /* renamed from: I */
        boolean f4716I;

        /* renamed from: a */
        final C0883b f4717a;

        /* renamed from: b */
        Resources f4718b;

        /* renamed from: c */
        int f4719c;

        /* renamed from: d */
        int f4720d;

        /* renamed from: e */
        int f4721e;

        /* renamed from: f */
        SparseArray<Drawable.ConstantState> f4722f;

        /* renamed from: g */
        Drawable[] f4723g;

        /* renamed from: h */
        int f4724h;

        /* renamed from: i */
        boolean f4725i;

        /* renamed from: j */
        boolean f4726j;

        /* renamed from: k */
        Rect f4727k;

        /* renamed from: l */
        boolean f4728l;

        /* renamed from: m */
        boolean f4729m;

        /* renamed from: n */
        int f4730n;

        /* renamed from: o */
        int f4731o;

        /* renamed from: p */
        int f4732p;

        /* renamed from: q */
        int f4733q;

        /* renamed from: r */
        boolean f4734r;

        /* renamed from: s */
        int f4735s;

        /* renamed from: t */
        boolean f4736t;

        /* renamed from: u */
        boolean f4737u;

        /* renamed from: v */
        boolean f4738v;

        /* renamed from: w */
        boolean f4739w;

        /* renamed from: x */
        boolean f4740x;

        /* renamed from: y */
        boolean f4741y;

        /* renamed from: z */
        int f4742z;

        /* JADX INFO: Access modifiers changed from: package-private */
        public AbstractC0886c(AbstractC0886c abstractC0886c, C0883b c0883b, Resources resources) {
            this.f4719c = 160;
            this.f4725i = false;
            this.f4728l = false;
            this.f4740x = true;
            this.f4708A = 0;
            this.f4709B = 0;
            this.f4717a = c0883b;
            this.f4718b = resources != null ? resources : abstractC0886c != null ? abstractC0886c.f4718b : null;
            int m22709f = C0883b.m22709f(resources, abstractC0886c != null ? abstractC0886c.f4719c : 0);
            this.f4719c = m22709f;
            if (abstractC0886c == null) {
                this.f4723g = new Drawable[10];
                this.f4724h = 0;
                return;
            }
            this.f4720d = abstractC0886c.f4720d;
            this.f4721e = abstractC0886c.f4721e;
            this.f4738v = true;
            this.f4739w = true;
            this.f4725i = abstractC0886c.f4725i;
            this.f4728l = abstractC0886c.f4728l;
            this.f4740x = abstractC0886c.f4740x;
            this.f4741y = abstractC0886c.f4741y;
            this.f4742z = abstractC0886c.f4742z;
            this.f4708A = abstractC0886c.f4708A;
            this.f4709B = abstractC0886c.f4709B;
            this.f4710C = abstractC0886c.f4710C;
            this.f4711D = abstractC0886c.f4711D;
            this.f4712E = abstractC0886c.f4712E;
            this.f4713F = abstractC0886c.f4713F;
            this.f4714G = abstractC0886c.f4714G;
            this.f4715H = abstractC0886c.f4715H;
            this.f4716I = abstractC0886c.f4716I;
            if (abstractC0886c.f4719c == m22709f) {
                if (abstractC0886c.f4726j) {
                    this.f4727k = new Rect(abstractC0886c.f4727k);
                    this.f4726j = true;
                }
                if (abstractC0886c.f4729m) {
                    this.f4730n = abstractC0886c.f4730n;
                    this.f4731o = abstractC0886c.f4731o;
                    this.f4732p = abstractC0886c.f4732p;
                    this.f4733q = abstractC0886c.f4733q;
                    this.f4729m = true;
                }
            }
            if (abstractC0886c.f4734r) {
                this.f4735s = abstractC0886c.f4735s;
                this.f4734r = true;
            }
            if (abstractC0886c.f4736t) {
                this.f4737u = abstractC0886c.f4737u;
                this.f4736t = true;
            }
            Drawable[] drawableArr = abstractC0886c.f4723g;
            this.f4723g = new Drawable[drawableArr.length];
            this.f4724h = abstractC0886c.f4724h;
            SparseArray<Drawable.ConstantState> sparseArray = abstractC0886c.f4722f;
            this.f4722f = sparseArray != null ? sparseArray.clone() : new SparseArray<>(this.f4724h);
            int i = this.f4724h;
            for (int i2 = 0; i2 < i; i2++) {
                if (drawableArr[i2] != null) {
                    Drawable.ConstantState constantState = drawableArr[i2].getConstantState();
                    if (constantState != null) {
                        this.f4722f.put(i2, constantState);
                    } else {
                        this.f4723g[i2] = drawableArr[i2];
                    }
                }
            }
        }

        /* renamed from: e */
        private void m22700e() {
            SparseArray<Drawable.ConstantState> sparseArray = this.f4722f;
            if (sparseArray != null) {
                int size = sparseArray.size();
                for (int i = 0; i < size; i++) {
                    this.f4723g[this.f4722f.keyAt(i)] = m22688s(this.f4722f.valueAt(i).newDrawable(this.f4718b));
                }
                this.f4722f = null;
            }
        }

        /* renamed from: s */
        private Drawable m22688s(Drawable drawable) {
            if (Build.VERSION.SDK_INT >= 23) {
                drawable.setLayoutDirection(this.f4742z);
            }
            Drawable mutate = drawable.mutate();
            mutate.setCallback(this.f4717a);
            return mutate;
        }

        /* renamed from: a */
        public final int m22704a(Drawable drawable) {
            int i = this.f4724h;
            if (i >= this.f4723g.length) {
                mo22674o(i, i + 10);
            }
            drawable.mutate();
            drawable.setVisible(false, true);
            drawable.setCallback(this.f4717a);
            this.f4723g[i] = drawable;
            this.f4724h++;
            this.f4721e = drawable.getChangingConfigurations() | this.f4721e;
            m22690p();
            this.f4727k = null;
            this.f4726j = false;
            this.f4729m = false;
            this.f4738v = false;
            return i;
        }

        /* renamed from: b */
        final void m22703b(Resources.Theme theme) {
            if (theme != null) {
                m22700e();
                int i = this.f4724h;
                Drawable[] drawableArr = this.f4723g;
                for (int i2 = 0; i2 < i; i2++) {
                    if (drawableArr[i2] != null && drawableArr[i2].canApplyTheme()) {
                        drawableArr[i2].applyTheme(theme);
                        this.f4721e |= drawableArr[i2].getChangingConfigurations();
                    }
                }
                m22682y(theme.getResources());
            }
        }

        /* renamed from: c */
        public synchronized boolean m22702c() {
            if (this.f4738v) {
                return this.f4739w;
            }
            m22700e();
            this.f4738v = true;
            int i = this.f4724h;
            Drawable[] drawableArr = this.f4723g;
            for (int i2 = 0; i2 < i; i2++) {
                if (drawableArr[i2].getConstantState() == null) {
                    this.f4739w = false;
                    return false;
                }
            }
            this.f4739w = true;
            return true;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            int i = this.f4724h;
            Drawable[] drawableArr = this.f4723g;
            for (int i2 = 0; i2 < i; i2++) {
                Drawable drawable = drawableArr[i2];
                if (drawable == null) {
                    Drawable.ConstantState constantState = this.f4722f.get(i2);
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
        protected void m22701d() {
            this.f4729m = true;
            m22700e();
            int i = this.f4724h;
            Drawable[] drawableArr = this.f4723g;
            this.f4731o = -1;
            this.f4730n = -1;
            this.f4733q = 0;
            this.f4732p = 0;
            for (int i2 = 0; i2 < i; i2++) {
                Drawable drawable = drawableArr[i2];
                int intrinsicWidth = drawable.getIntrinsicWidth();
                if (intrinsicWidth > this.f4730n) {
                    this.f4730n = intrinsicWidth;
                }
                int intrinsicHeight = drawable.getIntrinsicHeight();
                if (intrinsicHeight > this.f4731o) {
                    this.f4731o = intrinsicHeight;
                }
                int minimumWidth = drawable.getMinimumWidth();
                if (minimumWidth > this.f4732p) {
                    this.f4732p = minimumWidth;
                }
                int minimumHeight = drawable.getMinimumHeight();
                if (minimumHeight > this.f4733q) {
                    this.f4733q = minimumHeight;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: f */
        public final int m22699f() {
            return this.f4723g.length;
        }

        /* renamed from: g */
        public final Drawable m22698g(int i) {
            int indexOfKey;
            Drawable drawable = this.f4723g[i];
            if (drawable != null) {
                return drawable;
            }
            SparseArray<Drawable.ConstantState> sparseArray = this.f4722f;
            if (sparseArray == null || (indexOfKey = sparseArray.indexOfKey(i)) < 0) {
                return null;
            }
            Drawable m22688s = m22688s(this.f4722f.valueAt(indexOfKey).newDrawable(this.f4718b));
            this.f4723g[i] = m22688s;
            this.f4722f.removeAt(indexOfKey);
            if (this.f4722f.size() == 0) {
                this.f4722f = null;
            }
            return m22688s;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f4720d | this.f4721e;
        }

        /* renamed from: h */
        public final int m22697h() {
            return this.f4724h;
        }

        /* renamed from: i */
        public final int m22696i() {
            if (!this.f4729m) {
                m22701d();
            }
            return this.f4731o;
        }

        /* renamed from: j */
        public final int m22695j() {
            if (!this.f4729m) {
                m22701d();
            }
            return this.f4733q;
        }

        /* renamed from: k */
        public final int m22694k() {
            if (!this.f4729m) {
                m22701d();
            }
            return this.f4732p;
        }

        /* renamed from: l */
        public final Rect m22693l() {
            Rect rect = null;
            if (this.f4725i) {
                return null;
            }
            Rect rect2 = this.f4727k;
            if (rect2 != null || this.f4726j) {
                return rect2;
            }
            m22700e();
            Rect rect3 = new Rect();
            int i = this.f4724h;
            Drawable[] drawableArr = this.f4723g;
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
            this.f4726j = true;
            this.f4727k = rect;
            return rect;
        }

        /* renamed from: m */
        public final int m22692m() {
            if (!this.f4729m) {
                m22701d();
            }
            return this.f4730n;
        }

        /* renamed from: n */
        public final int m22691n() {
            if (this.f4734r) {
                return this.f4735s;
            }
            m22700e();
            int i = this.f4724h;
            Drawable[] drawableArr = this.f4723g;
            int opacity = i > 0 ? drawableArr[0].getOpacity() : -2;
            for (int i2 = 1; i2 < i; i2++) {
                opacity = Drawable.resolveOpacity(opacity, drawableArr[i2].getOpacity());
            }
            this.f4735s = opacity;
            this.f4734r = true;
            return opacity;
        }

        /* renamed from: o */
        public void mo22674o(int i, int i2) {
            Drawable[] drawableArr = new Drawable[i2];
            System.arraycopy(this.f4723g, 0, drawableArr, 0, i);
            this.f4723g = drawableArr;
        }

        /* renamed from: p */
        void m22690p() {
            this.f4734r = false;
            this.f4736t = false;
        }

        /* renamed from: q */
        public final boolean m22689q() {
            return this.f4728l;
        }

        /* renamed from: r */
        abstract void mo22673r();

        /* renamed from: t */
        public final void m22687t(boolean z) {
            this.f4728l = z;
        }

        /* renamed from: u */
        public final void m22686u(int i) {
            this.f4708A = i;
        }

        /* renamed from: v */
        public final void m22685v(int i) {
            this.f4709B = i;
        }

        /* renamed from: w */
        final boolean m22684w(int i, int i2) {
            int i3 = this.f4724h;
            Drawable[] drawableArr = this.f4723g;
            boolean z = false;
            for (int i4 = 0; i4 < i3; i4++) {
                if (drawableArr[i4] != null) {
                    boolean layoutDirection = Build.VERSION.SDK_INT >= 23 ? drawableArr[i4].setLayoutDirection(i) : false;
                    if (i4 == i2) {
                        z = layoutDirection;
                    }
                }
            }
            this.f4742z = i;
            return z;
        }

        /* renamed from: x */
        public final void m22683x(boolean z) {
            this.f4725i = z;
        }

        /* renamed from: y */
        final void m22682y(Resources resources) {
            if (resources != null) {
                this.f4718b = resources;
                int m22709f = C0883b.m22709f(resources, this.f4719c);
                int i = this.f4719c;
                this.f4719c = m22709f;
                if (i == m22709f) {
                    return;
                }
                this.f4729m = false;
                this.f4726j = false;
            }
        }
    }

    /* renamed from: d */
    private void m22711d(Drawable drawable) {
        if (this.f4705l == null) {
            this.f4705l = new C0885b();
        }
        drawable.setCallback(this.f4705l.m22705b(drawable.getCallback()));
        try {
            if (this.f4694a.f4708A <= 0 && this.f4699f) {
                drawable.setAlpha(this.f4698e);
            }
            AbstractC0886c abstractC0886c = this.f4694a;
            if (abstractC0886c.f4712E) {
                drawable.setColorFilter(abstractC0886c.f4711D);
            } else {
                if (abstractC0886c.f4715H) {
                    C0485a.m24540o(drawable, abstractC0886c.f4713F);
                }
                AbstractC0886c abstractC0886c2 = this.f4694a;
                if (abstractC0886c2.f4716I) {
                    C0485a.m24539p(drawable, abstractC0886c2.f4714G);
                }
            }
            drawable.setVisible(isVisible(), true);
            drawable.setDither(this.f4694a.f4740x);
            drawable.setState(getState());
            drawable.setLevel(getLevel());
            drawable.setBounds(getBounds());
            int i = Build.VERSION.SDK_INT;
            if (i >= 23) {
                drawable.setLayoutDirection(getLayoutDirection());
            }
            if (i >= 19) {
                drawable.setAutoMirrored(this.f4694a.f4710C);
            }
            Rect rect = this.f4695b;
            if (i >= 21 && rect != null) {
                drawable.setHotspotBounds(rect.left, rect.top, rect.right, rect.bottom);
            }
        } finally {
            drawable.setCallback(this.f4705l.m22706a());
        }
    }

    /* renamed from: e */
    private boolean m22710e() {
        return isAutoMirrored() && C0485a.m24549f(this) == 1;
    }

    /* renamed from: f */
    static int m22709f(Resources resources, int i) {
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
    void m22713a(boolean z) {
        boolean z2;
        Drawable drawable;
        boolean z3 = true;
        this.f4699f = true;
        long uptimeMillis = SystemClock.uptimeMillis();
        Drawable drawable2 = this.f4696c;
        if (drawable2 != null) {
            long j = this.f4703j;
            if (j != 0) {
                if (j <= uptimeMillis) {
                    drawable2.setAlpha(this.f4698e);
                } else {
                    drawable2.setAlpha(((255 - (((int) ((j - uptimeMillis) * 255)) / this.f4694a.f4708A)) * this.f4698e) / 255);
                    z2 = true;
                    drawable = this.f4697d;
                    if (drawable != null) {
                        long j2 = this.f4704k;
                        if (j2 != 0) {
                            if (j2 > uptimeMillis) {
                                drawable.setAlpha(((((int) ((j2 - uptimeMillis) * 255)) / this.f4694a.f4709B) * this.f4698e) / 255);
                                if (z || !z3) {
                                    return;
                                }
                                scheduleSelf(this.f4702i, uptimeMillis + 16);
                                return;
                            }
                            drawable.setVisible(false, false);
                            this.f4697d = null;
                        }
                        z3 = z2;
                        if (z) {
                            return;
                        }
                        return;
                    }
                    this.f4704k = 0L;
                    z3 = z2;
                    if (z) {
                    }
                }
            }
            z2 = false;
            drawable = this.f4697d;
            if (drawable != null) {
            }
            this.f4704k = 0L;
            z3 = z2;
            if (z) {
            }
        }
        this.f4703j = 0L;
        z2 = false;
        drawable = this.f4697d;
        if (drawable != null) {
        }
        this.f4704k = 0L;
        z3 = z2;
        if (z) {
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void applyTheme(Resources.Theme theme) {
        this.f4694a.m22703b(theme);
    }

    /* renamed from: b */
    AbstractC0886c mo22679b() {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public int m22712c() {
        return this.f4700g;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        return this.f4694a.canApplyTheme();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.f4696c;
        if (drawable != null) {
            drawable.draw(canvas);
        }
        Drawable drawable2 = this.f4697d;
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
    public boolean m22708g(int i) {
        Runnable runnable;
        if (i == this.f4700g) {
            return false;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        if (this.f4694a.f4709B > 0) {
            Drawable drawable = this.f4697d;
            if (drawable != null) {
                drawable.setVisible(false, false);
            }
            Drawable drawable2 = this.f4696c;
            if (drawable2 != null) {
                this.f4697d = drawable2;
                this.f4704k = this.f4694a.f4709B + uptimeMillis;
            } else {
                this.f4697d = null;
                this.f4704k = 0L;
            }
        } else {
            Drawable drawable3 = this.f4696c;
            if (drawable3 != null) {
                drawable3.setVisible(false, false);
            }
        }
        if (i >= 0) {
            AbstractC0886c abstractC0886c = this.f4694a;
            if (i < abstractC0886c.f4724h) {
                Drawable m22698g = abstractC0886c.m22698g(i);
                this.f4696c = m22698g;
                this.f4700g = i;
                if (m22698g != null) {
                    int i2 = this.f4694a.f4708A;
                    if (i2 > 0) {
                        this.f4703j = uptimeMillis + i2;
                    }
                    m22711d(m22698g);
                }
                if (this.f4703j == 0 || this.f4704k != 0) {
                    runnable = this.f4702i;
                    if (runnable != null) {
                        this.f4702i = new RunnableC0884a();
                    } else {
                        unscheduleSelf(runnable);
                    }
                    m22713a(true);
                }
                invalidateSelf();
                return true;
            }
        }
        this.f4696c = null;
        this.f4700g = -1;
        if (this.f4703j == 0) {
        }
        runnable = this.f4702i;
        if (runnable != null) {
        }
        m22713a(true);
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f4698e;
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        return super.getChangingConfigurations() | this.f4694a.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (this.f4694a.m22702c()) {
            this.f4694a.f4720d = getChangingConfigurations();
            return this.f4694a;
        }
        return null;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable getCurrent() {
        return this.f4696c;
    }

    @Override // android.graphics.drawable.Drawable
    public void getHotspotBounds(Rect rect) {
        Rect rect2 = this.f4695b;
        if (rect2 != null) {
            rect.set(rect2);
        } else {
            super.getHotspotBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        if (this.f4694a.m22689q()) {
            return this.f4694a.m22696i();
        }
        Drawable drawable = this.f4696c;
        if (drawable == null) {
            return -1;
        }
        return drawable.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        if (this.f4694a.m22689q()) {
            return this.f4694a.m22692m();
        }
        Drawable drawable = this.f4696c;
        if (drawable == null) {
            return -1;
        }
        return drawable.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        if (this.f4694a.m22689q()) {
            return this.f4694a.m22695j();
        }
        Drawable drawable = this.f4696c;
        if (drawable == null) {
            return 0;
        }
        return drawable.getMinimumHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        if (this.f4694a.m22689q()) {
            return this.f4694a.m22694k();
        }
        Drawable drawable = this.f4696c;
        if (drawable == null) {
            return 0;
        }
        return drawable.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f4696c;
        if (drawable == null || !drawable.isVisible()) {
            return -2;
        }
        return this.f4694a.m22691n();
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        Drawable drawable = this.f4696c;
        if (drawable != null) {
            drawable.getOutline(outline);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        boolean padding;
        Rect m22693l = this.f4694a.m22693l();
        if (m22693l != null) {
            rect.set(m22693l);
            padding = (m22693l.right | ((m22693l.left | m22693l.top) | m22693l.bottom)) != 0;
        } else {
            Drawable drawable = this.f4696c;
            padding = drawable != null ? drawable.getPadding(rect) : super.getPadding(rect);
        }
        if (m22710e()) {
            int i = rect.left;
            rect.left = rect.right;
            rect.right = i;
        }
        return padding;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public void mo22678h(AbstractC0886c abstractC0886c) {
        this.f4694a = abstractC0886c;
        int i = this.f4700g;
        if (i >= 0) {
            Drawable m22698g = abstractC0886c.m22698g(i);
            this.f4696c = m22698g;
            if (m22698g != null) {
                m22711d(m22698g);
            }
        }
        this.f4697d = null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public final void m22707i(Resources resources) {
        this.f4694a.m22682y(resources);
    }

    public void invalidateDrawable(Drawable drawable) {
        AbstractC0886c abstractC0886c = this.f4694a;
        if (abstractC0886c != null) {
            abstractC0886c.m22690p();
        }
        if (drawable != this.f4696c || getCallback() == null) {
            return;
        }
        getCallback().invalidateDrawable(this);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        return this.f4694a.f4710C;
    }

    @Override // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        boolean z;
        Drawable drawable = this.f4697d;
        boolean z2 = true;
        if (drawable != null) {
            drawable.jumpToCurrentState();
            this.f4697d = null;
            z = true;
        } else {
            z = false;
        }
        Drawable drawable2 = this.f4696c;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
            if (this.f4699f) {
                this.f4696c.setAlpha(this.f4698e);
            }
        }
        if (this.f4704k != 0) {
            this.f4704k = 0L;
            z = true;
        }
        if (this.f4703j != 0) {
            this.f4703j = 0L;
        } else {
            z2 = z;
        }
        if (z2) {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.f4701h && super.mutate() == this) {
            AbstractC0886c mo22679b = mo22679b();
            mo22679b.mo22673r();
            mo22678h(mo22679b);
            this.f4701h = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        Drawable drawable = this.f4697d;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
        Drawable drawable2 = this.f4696c;
        if (drawable2 != null) {
            drawable2.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i) {
        return this.f4694a.m22684w(i, m22712c());
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i) {
        Drawable drawable = this.f4697d;
        if (drawable != null) {
            return drawable.setLevel(i);
        }
        Drawable drawable2 = this.f4696c;
        if (drawable2 == null) {
            return false;
        }
        return drawable2.setLevel(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        Drawable drawable = this.f4697d;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        Drawable drawable2 = this.f4696c;
        if (drawable2 == null) {
            return false;
        }
        return drawable2.setState(iArr);
    }

    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        if (drawable != this.f4696c || getCallback() == null) {
            return;
        }
        getCallback().scheduleDrawable(this, runnable, j);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (!this.f4699f || this.f4698e != i) {
            this.f4699f = true;
            this.f4698e = i;
            Drawable drawable = this.f4696c;
            if (drawable == null) {
                return;
            }
            if (this.f4703j == 0) {
                drawable.setAlpha(i);
            } else {
                m22713a(false);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z) {
        AbstractC0886c abstractC0886c = this.f4694a;
        if (abstractC0886c.f4710C != z) {
            abstractC0886c.f4710C = z;
            Drawable drawable = this.f4696c;
            if (drawable == null) {
                return;
            }
            C0485a.m24545j(drawable, z);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        AbstractC0886c abstractC0886c = this.f4694a;
        abstractC0886c.f4712E = true;
        if (abstractC0886c.f4711D != colorFilter) {
            abstractC0886c.f4711D = colorFilter;
            Drawable drawable = this.f4696c;
            if (drawable == null) {
                return;
            }
            drawable.setColorFilter(colorFilter);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z) {
        AbstractC0886c abstractC0886c = this.f4694a;
        if (abstractC0886c.f4740x != z) {
            abstractC0886c.f4740x = z;
            Drawable drawable = this.f4696c;
            if (drawable == null) {
                return;
            }
            drawable.setDither(z);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspot(float f, float f2) {
        Drawable drawable = this.f4696c;
        if (drawable != null) {
            C0485a.m24544k(drawable, f, f2);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspotBounds(int i, int i2, int i3, int i4) {
        Rect rect = this.f4695b;
        if (rect == null) {
            this.f4695b = new Rect(i, i2, i3, i4);
        } else {
            rect.set(i, i2, i3, i4);
        }
        Drawable drawable = this.f4696c;
        if (drawable != null) {
            C0485a.m24543l(drawable, i, i2, i3, i4);
        }
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.AbstractC0486b
    public void setTintList(ColorStateList colorStateList) {
        AbstractC0886c abstractC0886c = this.f4694a;
        abstractC0886c.f4715H = true;
        if (abstractC0886c.f4713F != colorStateList) {
            abstractC0886c.f4713F = colorStateList;
            C0485a.m24540o(this.f4696c, colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.AbstractC0486b
    public void setTintMode(PorterDuff.Mode mode) {
        AbstractC0886c abstractC0886c = this.f4694a;
        abstractC0886c.f4716I = true;
        if (abstractC0886c.f4714G != mode) {
            abstractC0886c.f4714G = mode;
            C0485a.m24539p(this.f4696c, mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        Drawable drawable = this.f4697d;
        if (drawable != null) {
            drawable.setVisible(z, z2);
        }
        Drawable drawable2 = this.f4696c;
        if (drawable2 != null) {
            drawable2.setVisible(z, z2);
        }
        return visible;
    }

    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        if (drawable != this.f4696c || getCallback() == null) {
            return;
        }
        getCallback().unscheduleDrawable(this, runnable);
    }
}
