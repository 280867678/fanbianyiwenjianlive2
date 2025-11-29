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
public class C0891b extends Drawable implements Drawable.Callback {

    /* renamed from: a */
    private AbstractC0894c f4679a;

    /* renamed from: b */
    private Rect f4680b;

    /* renamed from: c */
    private Drawable f4681c;

    /* renamed from: d */
    private Drawable f4682d;

    /* renamed from: f */
    private boolean f4684f;

    /* renamed from: h */
    private boolean f4686h;

    /* renamed from: i */
    private Runnable f4687i;

    /* renamed from: j */
    private long f4688j;

    /* renamed from: k */
    private long f4689k;

    /* renamed from: l */
    private C0893b f4690l;

    /* renamed from: e */
    private int f4683e = 255;

    /* renamed from: g */
    private int f4685g = -1;

    /* renamed from: b.a.l.a.b$a */
    /* loaded from: classes.dex */
    class RunnableC0892a implements Runnable {
        RunnableC0892a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C0891b.this.m23758a(true);
            C0891b.this.invalidateSelf();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b.a.l.a.b$b */
    /* loaded from: classes.dex */
    public static class C0893b implements Drawable.Callback {

        /* renamed from: a */
        private Drawable.Callback f4692a;

        C0893b() {
        }

        /* renamed from: a */
        public Drawable.Callback m23751a() {
            Drawable.Callback callback = this.f4692a;
            this.f4692a = null;
            return callback;
        }

        /* renamed from: b */
        public C0893b m23750b(Drawable.Callback callback) {
            this.f4692a = callback;
            return this;
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(Drawable drawable) {
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
            Drawable.Callback callback = this.f4692a;
            if (callback != null) {
                callback.scheduleDrawable(drawable, runnable, j);
            }
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
            Drawable.Callback callback = this.f4692a;
            if (callback != null) {
                callback.unscheduleDrawable(drawable, runnable);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b.a.l.a.b$c */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0894c extends Drawable.ConstantState {

        /* renamed from: A */
        int f4693A;

        /* renamed from: B */
        int f4694B;

        /* renamed from: C */
        boolean f4695C;

        /* renamed from: D */
        ColorFilter f4696D;

        /* renamed from: E */
        boolean f4697E;

        /* renamed from: F */
        ColorStateList f4698F;

        /* renamed from: G */
        PorterDuff.Mode f4699G;

        /* renamed from: H */
        boolean f4700H;

        /* renamed from: I */
        boolean f4701I;

        /* renamed from: a */
        final C0891b f4702a;

        /* renamed from: b */
        Resources f4703b;

        /* renamed from: c */
        int f4704c;

        /* renamed from: d */
        int f4705d;

        /* renamed from: e */
        int f4706e;

        /* renamed from: f */
        SparseArray<Drawable.ConstantState> f4707f;

        /* renamed from: g */
        Drawable[] f4708g;

        /* renamed from: h */
        int f4709h;

        /* renamed from: i */
        boolean f4710i;

        /* renamed from: j */
        boolean f4711j;

        /* renamed from: k */
        Rect f4712k;

        /* renamed from: l */
        boolean f4713l;

        /* renamed from: m */
        boolean f4714m;

        /* renamed from: n */
        int f4715n;

        /* renamed from: o */
        int f4716o;

        /* renamed from: p */
        int f4717p;

        /* renamed from: q */
        int f4718q;

        /* renamed from: r */
        boolean f4719r;

        /* renamed from: s */
        int f4720s;

        /* renamed from: t */
        boolean f4721t;

        /* renamed from: u */
        boolean f4722u;

        /* renamed from: v */
        boolean f4723v;

        /* renamed from: w */
        boolean f4724w;

        /* renamed from: x */
        boolean f4725x;

        /* renamed from: y */
        boolean f4726y;

        /* renamed from: z */
        int f4727z;

        /* JADX INFO: Access modifiers changed from: package-private */
        public AbstractC0894c(AbstractC0894c abstractC0894c, C0891b c0891b, Resources resources) {
            this.f4704c = 160;
            this.f4710i = false;
            this.f4713l = false;
            this.f4725x = true;
            this.f4693A = 0;
            this.f4694B = 0;
            this.f4702a = c0891b;
            this.f4703b = resources != null ? resources : abstractC0894c != null ? abstractC0894c.f4703b : null;
            int m23754f = C0891b.m23754f(resources, abstractC0894c != null ? abstractC0894c.f4704c : 0);
            this.f4704c = m23754f;
            if (abstractC0894c == null) {
                this.f4708g = new Drawable[10];
                this.f4709h = 0;
                return;
            }
            this.f4705d = abstractC0894c.f4705d;
            this.f4706e = abstractC0894c.f4706e;
            this.f4723v = true;
            this.f4724w = true;
            this.f4710i = abstractC0894c.f4710i;
            this.f4713l = abstractC0894c.f4713l;
            this.f4725x = abstractC0894c.f4725x;
            this.f4726y = abstractC0894c.f4726y;
            this.f4727z = abstractC0894c.f4727z;
            this.f4693A = abstractC0894c.f4693A;
            this.f4694B = abstractC0894c.f4694B;
            this.f4695C = abstractC0894c.f4695C;
            this.f4696D = abstractC0894c.f4696D;
            this.f4697E = abstractC0894c.f4697E;
            this.f4698F = abstractC0894c.f4698F;
            this.f4699G = abstractC0894c.f4699G;
            this.f4700H = abstractC0894c.f4700H;
            this.f4701I = abstractC0894c.f4701I;
            if (abstractC0894c.f4704c == m23754f) {
                if (abstractC0894c.f4711j) {
                    this.f4712k = new Rect(abstractC0894c.f4712k);
                    this.f4711j = true;
                }
                if (abstractC0894c.f4714m) {
                    this.f4715n = abstractC0894c.f4715n;
                    this.f4716o = abstractC0894c.f4716o;
                    this.f4717p = abstractC0894c.f4717p;
                    this.f4718q = abstractC0894c.f4718q;
                    this.f4714m = true;
                }
            }
            if (abstractC0894c.f4719r) {
                this.f4720s = abstractC0894c.f4720s;
                this.f4719r = true;
            }
            if (abstractC0894c.f4721t) {
                this.f4722u = abstractC0894c.f4722u;
                this.f4721t = true;
            }
            Drawable[] drawableArr = abstractC0894c.f4708g;
            this.f4708g = new Drawable[drawableArr.length];
            this.f4709h = abstractC0894c.f4709h;
            SparseArray<Drawable.ConstantState> sparseArray = abstractC0894c.f4707f;
            this.f4707f = sparseArray != null ? sparseArray.clone() : new SparseArray<>(this.f4709h);
            int i = this.f4709h;
            for (int i2 = 0; i2 < i; i2++) {
                if (drawableArr[i2] != null) {
                    Drawable.ConstantState constantState = drawableArr[i2].getConstantState();
                    if (constantState != null) {
                        this.f4707f.put(i2, constantState);
                    } else {
                        this.f4708g[i2] = drawableArr[i2];
                    }
                }
            }
        }

        /* renamed from: e */
        private void m23745e() {
            SparseArray<Drawable.ConstantState> sparseArray = this.f4707f;
            if (sparseArray != null) {
                int size = sparseArray.size();
                for (int i = 0; i < size; i++) {
                    this.f4708g[this.f4707f.keyAt(i)] = m23733s(this.f4707f.valueAt(i).newDrawable(this.f4703b));
                }
                this.f4707f = null;
            }
        }

        /* renamed from: s */
        private Drawable m23733s(Drawable drawable) {
            if (Build.VERSION.SDK_INT >= 23) {
                drawable.setLayoutDirection(this.f4727z);
            }
            Drawable mutate = drawable.mutate();
            mutate.setCallback(this.f4702a);
            return mutate;
        }

        /* renamed from: a */
        public final int m23749a(Drawable drawable) {
            int i = this.f4709h;
            if (i >= this.f4708g.length) {
                mo23719o(i, i + 10);
            }
            drawable.mutate();
            drawable.setVisible(false, true);
            drawable.setCallback(this.f4702a);
            this.f4708g[i] = drawable;
            this.f4709h++;
            this.f4706e = drawable.getChangingConfigurations() | this.f4706e;
            m23735p();
            this.f4712k = null;
            this.f4711j = false;
            this.f4714m = false;
            this.f4723v = false;
            return i;
        }

        /* renamed from: b */
        final void m23748b(Resources.Theme theme) {
            if (theme != null) {
                m23745e();
                int i = this.f4709h;
                Drawable[] drawableArr = this.f4708g;
                for (int i2 = 0; i2 < i; i2++) {
                    if (drawableArr[i2] != null && drawableArr[i2].canApplyTheme()) {
                        drawableArr[i2].applyTheme(theme);
                        this.f4706e |= drawableArr[i2].getChangingConfigurations();
                    }
                }
                m23727y(theme.getResources());
            }
        }

        /* renamed from: c */
        public synchronized boolean m23747c() {
            if (this.f4723v) {
                return this.f4724w;
            }
            m23745e();
            this.f4723v = true;
            int i = this.f4709h;
            Drawable[] drawableArr = this.f4708g;
            for (int i2 = 0; i2 < i; i2++) {
                if (drawableArr[i2].getConstantState() == null) {
                    this.f4724w = false;
                    return false;
                }
            }
            this.f4724w = true;
            return true;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            int i = this.f4709h;
            Drawable[] drawableArr = this.f4708g;
            for (int i2 = 0; i2 < i; i2++) {
                Drawable drawable = drawableArr[i2];
                if (drawable == null) {
                    Drawable.ConstantState constantState = this.f4707f.get(i2);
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
        protected void m23746d() {
            this.f4714m = true;
            m23745e();
            int i = this.f4709h;
            Drawable[] drawableArr = this.f4708g;
            this.f4716o = -1;
            this.f4715n = -1;
            this.f4718q = 0;
            this.f4717p = 0;
            for (int i2 = 0; i2 < i; i2++) {
                Drawable drawable = drawableArr[i2];
                int intrinsicWidth = drawable.getIntrinsicWidth();
                if (intrinsicWidth > this.f4715n) {
                    this.f4715n = intrinsicWidth;
                }
                int intrinsicHeight = drawable.getIntrinsicHeight();
                if (intrinsicHeight > this.f4716o) {
                    this.f4716o = intrinsicHeight;
                }
                int minimumWidth = drawable.getMinimumWidth();
                if (minimumWidth > this.f4717p) {
                    this.f4717p = minimumWidth;
                }
                int minimumHeight = drawable.getMinimumHeight();
                if (minimumHeight > this.f4718q) {
                    this.f4718q = minimumHeight;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: f */
        public final int m23744f() {
            return this.f4708g.length;
        }

        /* renamed from: g */
        public final Drawable m23743g(int i) {
            int indexOfKey;
            Drawable drawable = this.f4708g[i];
            if (drawable != null) {
                return drawable;
            }
            SparseArray<Drawable.ConstantState> sparseArray = this.f4707f;
            if (sparseArray == null || (indexOfKey = sparseArray.indexOfKey(i)) < 0) {
                return null;
            }
            Drawable m23733s = m23733s(this.f4707f.valueAt(indexOfKey).newDrawable(this.f4703b));
            this.f4708g[i] = m23733s;
            this.f4707f.removeAt(indexOfKey);
            if (this.f4707f.size() == 0) {
                this.f4707f = null;
            }
            return m23733s;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f4705d | this.f4706e;
        }

        /* renamed from: h */
        public final int m23742h() {
            return this.f4709h;
        }

        /* renamed from: i */
        public final int m23741i() {
            if (!this.f4714m) {
                m23746d();
            }
            return this.f4716o;
        }

        /* renamed from: j */
        public final int m23740j() {
            if (!this.f4714m) {
                m23746d();
            }
            return this.f4718q;
        }

        /* renamed from: k */
        public final int m23739k() {
            if (!this.f4714m) {
                m23746d();
            }
            return this.f4717p;
        }

        /* renamed from: l */
        public final Rect m23738l() {
            Rect rect = null;
            if (this.f4710i) {
                return null;
            }
            Rect rect2 = this.f4712k;
            if (rect2 != null || this.f4711j) {
                return rect2;
            }
            m23745e();
            Rect rect3 = new Rect();
            int i = this.f4709h;
            Drawable[] drawableArr = this.f4708g;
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
            this.f4711j = true;
            this.f4712k = rect;
            return rect;
        }

        /* renamed from: m */
        public final int m23737m() {
            if (!this.f4714m) {
                m23746d();
            }
            return this.f4715n;
        }

        /* renamed from: n */
        public final int m23736n() {
            if (this.f4719r) {
                return this.f4720s;
            }
            m23745e();
            int i = this.f4709h;
            Drawable[] drawableArr = this.f4708g;
            int opacity = i > 0 ? drawableArr[0].getOpacity() : -2;
            for (int i2 = 1; i2 < i; i2++) {
                opacity = Drawable.resolveOpacity(opacity, drawableArr[i2].getOpacity());
            }
            this.f4720s = opacity;
            this.f4719r = true;
            return opacity;
        }

        /* renamed from: o */
        public void mo23719o(int i, int i2) {
            Drawable[] drawableArr = new Drawable[i2];
            System.arraycopy(this.f4708g, 0, drawableArr, 0, i);
            this.f4708g = drawableArr;
        }

        /* renamed from: p */
        void m23735p() {
            this.f4719r = false;
            this.f4721t = false;
        }

        /* renamed from: q */
        public final boolean m23734q() {
            return this.f4713l;
        }

        /* renamed from: r */
        abstract void mo23718r();

        /* renamed from: t */
        public final void m23732t(boolean z) {
            this.f4713l = z;
        }

        /* renamed from: u */
        public final void m23731u(int i) {
            this.f4693A = i;
        }

        /* renamed from: v */
        public final void m23730v(int i) {
            this.f4694B = i;
        }

        /* renamed from: w */
        final boolean m23729w(int i, int i2) {
            int i3 = this.f4709h;
            Drawable[] drawableArr = this.f4708g;
            boolean z = false;
            for (int i4 = 0; i4 < i3; i4++) {
                if (drawableArr[i4] != null) {
                    boolean layoutDirection = Build.VERSION.SDK_INT >= 23 ? drawableArr[i4].setLayoutDirection(i) : false;
                    if (i4 == i2) {
                        z = layoutDirection;
                    }
                }
            }
            this.f4727z = i;
            return z;
        }

        /* renamed from: x */
        public final void m23728x(boolean z) {
            this.f4710i = z;
        }

        /* renamed from: y */
        final void m23727y(Resources resources) {
            if (resources != null) {
                this.f4703b = resources;
                int m23754f = C0891b.m23754f(resources, this.f4704c);
                int i = this.f4704c;
                this.f4704c = m23754f;
                if (i == m23754f) {
                    return;
                }
                this.f4714m = false;
                this.f4711j = false;
            }
        }
    }

    /* renamed from: d */
    private void m23756d(Drawable drawable) {
        if (this.f4690l == null) {
            this.f4690l = new C0893b();
        }
        drawable.setCallback(this.f4690l.m23750b(drawable.getCallback()));
        try {
            if (this.f4679a.f4693A <= 0 && this.f4684f) {
                drawable.setAlpha(this.f4683e);
            }
            AbstractC0894c abstractC0894c = this.f4679a;
            if (abstractC0894c.f4697E) {
                drawable.setColorFilter(abstractC0894c.f4696D);
            } else {
                if (abstractC0894c.f4700H) {
                    C0485a.m25575o(drawable, abstractC0894c.f4698F);
                }
                AbstractC0894c abstractC0894c2 = this.f4679a;
                if (abstractC0894c2.f4701I) {
                    C0485a.m25574p(drawable, abstractC0894c2.f4699G);
                }
            }
            drawable.setVisible(isVisible(), true);
            drawable.setDither(this.f4679a.f4725x);
            drawable.setState(getState());
            drawable.setLevel(getLevel());
            drawable.setBounds(getBounds());
            int i = Build.VERSION.SDK_INT;
            if (i >= 23) {
                drawable.setLayoutDirection(getLayoutDirection());
            }
            if (i >= 19) {
                drawable.setAutoMirrored(this.f4679a.f4695C);
            }
            Rect rect = this.f4680b;
            if (i >= 21 && rect != null) {
                drawable.setHotspotBounds(rect.left, rect.top, rect.right, rect.bottom);
            }
        } finally {
            drawable.setCallback(this.f4690l.m23751a());
        }
    }

    /* renamed from: e */
    private boolean m23755e() {
        return isAutoMirrored() && C0485a.m25584f(this) == 1;
    }

    /* renamed from: f */
    static int m23754f(Resources resources, int i) {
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
    void m23758a(boolean z) {
        boolean z2;
        Drawable drawable;
        boolean z3 = true;
        this.f4684f = true;
        long uptimeMillis = SystemClock.uptimeMillis();
        Drawable drawable2 = this.f4681c;
        if (drawable2 != null) {
            long j = this.f4688j;
            if (j != 0) {
                if (j <= uptimeMillis) {
                    drawable2.setAlpha(this.f4683e);
                } else {
                    drawable2.setAlpha(((255 - (((int) ((j - uptimeMillis) * 255)) / this.f4679a.f4693A)) * this.f4683e) / 255);
                    z2 = true;
                    drawable = this.f4682d;
                    if (drawable != null) {
                        long j2 = this.f4689k;
                        if (j2 != 0) {
                            if (j2 > uptimeMillis) {
                                drawable.setAlpha(((((int) ((j2 - uptimeMillis) * 255)) / this.f4679a.f4694B) * this.f4683e) / 255);
                                if (z || !z3) {
                                    return;
                                }
                                scheduleSelf(this.f4687i, uptimeMillis + 16);
                                return;
                            }
                            drawable.setVisible(false, false);
                            this.f4682d = null;
                        }
                        z3 = z2;
                        if (z) {
                            return;
                        }
                        return;
                    }
                    this.f4689k = 0L;
                    z3 = z2;
                    if (z) {
                    }
                }
            }
            z2 = false;
            drawable = this.f4682d;
            if (drawable != null) {
            }
            this.f4689k = 0L;
            z3 = z2;
            if (z) {
            }
        }
        this.f4688j = 0L;
        z2 = false;
        drawable = this.f4682d;
        if (drawable != null) {
        }
        this.f4689k = 0L;
        z3 = z2;
        if (z) {
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void applyTheme(Resources.Theme theme) {
        this.f4679a.m23748b(theme);
    }

    /* renamed from: b */
    AbstractC0894c mo23724b() {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public int m23757c() {
        return this.f4685g;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        return this.f4679a.canApplyTheme();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.f4681c;
        if (drawable != null) {
            drawable.draw(canvas);
        }
        Drawable drawable2 = this.f4682d;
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
    public boolean m23753g(int i) {
        Runnable runnable;
        if (i == this.f4685g) {
            return false;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        if (this.f4679a.f4694B > 0) {
            Drawable drawable = this.f4682d;
            if (drawable != null) {
                drawable.setVisible(false, false);
            }
            Drawable drawable2 = this.f4681c;
            if (drawable2 != null) {
                this.f4682d = drawable2;
                this.f4689k = this.f4679a.f4694B + uptimeMillis;
            } else {
                this.f4682d = null;
                this.f4689k = 0L;
            }
        } else {
            Drawable drawable3 = this.f4681c;
            if (drawable3 != null) {
                drawable3.setVisible(false, false);
            }
        }
        if (i >= 0) {
            AbstractC0894c abstractC0894c = this.f4679a;
            if (i < abstractC0894c.f4709h) {
                Drawable m23743g = abstractC0894c.m23743g(i);
                this.f4681c = m23743g;
                this.f4685g = i;
                if (m23743g != null) {
                    int i2 = this.f4679a.f4693A;
                    if (i2 > 0) {
                        this.f4688j = uptimeMillis + i2;
                    }
                    m23756d(m23743g);
                }
                if (this.f4688j == 0 || this.f4689k != 0) {
                    runnable = this.f4687i;
                    if (runnable != null) {
                        this.f4687i = new RunnableC0892a();
                    } else {
                        unscheduleSelf(runnable);
                    }
                    m23758a(true);
                }
                invalidateSelf();
                return true;
            }
        }
        this.f4681c = null;
        this.f4685g = -1;
        if (this.f4688j == 0) {
        }
        runnable = this.f4687i;
        if (runnable != null) {
        }
        m23758a(true);
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f4683e;
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        return super.getChangingConfigurations() | this.f4679a.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (this.f4679a.m23747c()) {
            this.f4679a.f4705d = getChangingConfigurations();
            return this.f4679a;
        }
        return null;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable getCurrent() {
        return this.f4681c;
    }

    @Override // android.graphics.drawable.Drawable
    public void getHotspotBounds(Rect rect) {
        Rect rect2 = this.f4680b;
        if (rect2 != null) {
            rect.set(rect2);
        } else {
            super.getHotspotBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        if (this.f4679a.m23734q()) {
            return this.f4679a.m23741i();
        }
        Drawable drawable = this.f4681c;
        if (drawable == null) {
            return -1;
        }
        return drawable.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        if (this.f4679a.m23734q()) {
            return this.f4679a.m23737m();
        }
        Drawable drawable = this.f4681c;
        if (drawable == null) {
            return -1;
        }
        return drawable.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        if (this.f4679a.m23734q()) {
            return this.f4679a.m23740j();
        }
        Drawable drawable = this.f4681c;
        if (drawable == null) {
            return 0;
        }
        return drawable.getMinimumHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        if (this.f4679a.m23734q()) {
            return this.f4679a.m23739k();
        }
        Drawable drawable = this.f4681c;
        if (drawable == null) {
            return 0;
        }
        return drawable.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f4681c;
        if (drawable == null || !drawable.isVisible()) {
            return -2;
        }
        return this.f4679a.m23736n();
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        Drawable drawable = this.f4681c;
        if (drawable != null) {
            drawable.getOutline(outline);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        boolean padding;
        Rect m23738l = this.f4679a.m23738l();
        if (m23738l != null) {
            rect.set(m23738l);
            padding = (m23738l.right | ((m23738l.left | m23738l.top) | m23738l.bottom)) != 0;
        } else {
            Drawable drawable = this.f4681c;
            padding = drawable != null ? drawable.getPadding(rect) : super.getPadding(rect);
        }
        if (m23755e()) {
            int i = rect.left;
            rect.left = rect.right;
            rect.right = i;
        }
        return padding;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public void mo23723h(AbstractC0894c abstractC0894c) {
        this.f4679a = abstractC0894c;
        int i = this.f4685g;
        if (i >= 0) {
            Drawable m23743g = abstractC0894c.m23743g(i);
            this.f4681c = m23743g;
            if (m23743g != null) {
                m23756d(m23743g);
            }
        }
        this.f4682d = null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public final void m23752i(Resources resources) {
        this.f4679a.m23727y(resources);
    }

    public void invalidateDrawable(Drawable drawable) {
        AbstractC0894c abstractC0894c = this.f4679a;
        if (abstractC0894c != null) {
            abstractC0894c.m23735p();
        }
        if (drawable != this.f4681c || getCallback() == null) {
            return;
        }
        getCallback().invalidateDrawable(this);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        return this.f4679a.f4695C;
    }

    @Override // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        boolean z;
        Drawable drawable = this.f4682d;
        boolean z2 = true;
        if (drawable != null) {
            drawable.jumpToCurrentState();
            this.f4682d = null;
            z = true;
        } else {
            z = false;
        }
        Drawable drawable2 = this.f4681c;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
            if (this.f4684f) {
                this.f4681c.setAlpha(this.f4683e);
            }
        }
        if (this.f4689k != 0) {
            this.f4689k = 0L;
            z = true;
        }
        if (this.f4688j != 0) {
            this.f4688j = 0L;
        } else {
            z2 = z;
        }
        if (z2) {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.f4686h && super.mutate() == this) {
            AbstractC0894c mo23724b = mo23724b();
            mo23724b.mo23718r();
            mo23723h(mo23724b);
            this.f4686h = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        Drawable drawable = this.f4682d;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
        Drawable drawable2 = this.f4681c;
        if (drawable2 != null) {
            drawable2.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i) {
        return this.f4679a.m23729w(i, m23757c());
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i) {
        Drawable drawable = this.f4682d;
        if (drawable != null) {
            return drawable.setLevel(i);
        }
        Drawable drawable2 = this.f4681c;
        if (drawable2 == null) {
            return false;
        }
        return drawable2.setLevel(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        Drawable drawable = this.f4682d;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        Drawable drawable2 = this.f4681c;
        if (drawable2 == null) {
            return false;
        }
        return drawable2.setState(iArr);
    }

    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        if (drawable != this.f4681c || getCallback() == null) {
            return;
        }
        getCallback().scheduleDrawable(this, runnable, j);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (!this.f4684f || this.f4683e != i) {
            this.f4684f = true;
            this.f4683e = i;
            Drawable drawable = this.f4681c;
            if (drawable == null) {
                return;
            }
            if (this.f4688j == 0) {
                drawable.setAlpha(i);
            } else {
                m23758a(false);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z) {
        AbstractC0894c abstractC0894c = this.f4679a;
        if (abstractC0894c.f4695C != z) {
            abstractC0894c.f4695C = z;
            Drawable drawable = this.f4681c;
            if (drawable == null) {
                return;
            }
            C0485a.m25580j(drawable, z);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        AbstractC0894c abstractC0894c = this.f4679a;
        abstractC0894c.f4697E = true;
        if (abstractC0894c.f4696D != colorFilter) {
            abstractC0894c.f4696D = colorFilter;
            Drawable drawable = this.f4681c;
            if (drawable == null) {
                return;
            }
            drawable.setColorFilter(colorFilter);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z) {
        AbstractC0894c abstractC0894c = this.f4679a;
        if (abstractC0894c.f4725x != z) {
            abstractC0894c.f4725x = z;
            Drawable drawable = this.f4681c;
            if (drawable == null) {
                return;
            }
            drawable.setDither(z);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspot(float f, float f2) {
        Drawable drawable = this.f4681c;
        if (drawable != null) {
            C0485a.m25579k(drawable, f, f2);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspotBounds(int i, int i2, int i3, int i4) {
        Rect rect = this.f4680b;
        if (rect == null) {
            this.f4680b = new Rect(i, i2, i3, i4);
        } else {
            rect.set(i, i2, i3, i4);
        }
        Drawable drawable = this.f4681c;
        if (drawable != null) {
            C0485a.m25578l(drawable, i, i2, i3, i4);
        }
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.AbstractC0486b
    public void setTintList(ColorStateList colorStateList) {
        AbstractC0894c abstractC0894c = this.f4679a;
        abstractC0894c.f4700H = true;
        if (abstractC0894c.f4698F != colorStateList) {
            abstractC0894c.f4698F = colorStateList;
            C0485a.m25575o(this.f4681c, colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.AbstractC0486b
    public void setTintMode(PorterDuff.Mode mode) {
        AbstractC0894c abstractC0894c = this.f4679a;
        abstractC0894c.f4701I = true;
        if (abstractC0894c.f4699G != mode) {
            abstractC0894c.f4699G = mode;
            C0485a.m25574p(this.f4681c, mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        Drawable drawable = this.f4682d;
        if (drawable != null) {
            drawable.setVisible(z, z2);
        }
        Drawable drawable2 = this.f4681c;
        if (drawable2 != null) {
            drawable2.setVisible(z, z2);
        }
        return visible;
    }

    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        if (drawable != this.f4681c || getCallback() == null) {
            return;
        }
        getCallback().unscheduleDrawable(this, runnable);
    }
}
