package androidx.drawerlayout.widget;

import a.h.j.m;
import a.h.j.w.b;
import a.j.b.e;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class DrawerLayout extends ViewGroup {
    public static final int[] D = {16843828};
    public static final int[] E = {16842931};
    public static final boolean F;
    public static final boolean G;
    public final ArrayList<View> A;
    public Rect B;
    public Matrix C;

    /* renamed from: c  reason: collision with root package name */
    public float f1733c;

    /* renamed from: d  reason: collision with root package name */
    public int f1734d;

    /* renamed from: f  reason: collision with root package name */
    public float f1736f;
    public final a.j.b.e h;
    public final a.j.b.e i;
    public final f j;
    public final f k;
    public int l;
    public boolean m;
    public boolean s;
    public c t;
    public List<c> u;
    public float v;
    public float w;
    public Drawable x;
    public Object y;
    public boolean z;

    /* renamed from: b  reason: collision with root package name */
    public final b f1732b = new b();

    /* renamed from: e  reason: collision with root package name */
    public int f1735e = -1728053248;

    /* renamed from: g  reason: collision with root package name */
    public Paint f1737g = new Paint();
    public boolean n = true;
    public int o = 3;
    public int p = 3;
    public int q = 3;
    public int r = 3;

    /* loaded from: classes.dex */
    public class a extends a.h.j.a {

        /* renamed from: d  reason: collision with root package name */
        public final Rect f1738d = new Rect();

        public a() {
        }

        @Override // a.h.j.a
        public boolean a(View view, AccessibilityEvent accessibilityEvent) {
            if (accessibilityEvent.getEventType() != 32) {
                return this.f892a.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
            }
            accessibilityEvent.getText();
            View g2 = DrawerLayout.this.g();
            if (g2 == null) {
                return true;
            }
            int j = DrawerLayout.this.j(g2);
            DrawerLayout drawerLayout = DrawerLayout.this;
            drawerLayout.getClass();
            WeakHashMap<View, String> weakHashMap = m.f910a;
            Gravity.getAbsoluteGravity(j, drawerLayout.getLayoutDirection());
            return true;
        }

        @Override // a.h.j.a
        public void c(View view, AccessibilityEvent accessibilityEvent) {
            this.f892a.onInitializeAccessibilityEvent(view, accessibilityEvent);
            accessibilityEvent.setClassName(DrawerLayout.class.getName());
        }

        @Override // a.h.j.a
        public void d(View view, a.h.j.w.b bVar) {
            if (DrawerLayout.F) {
                this.f892a.onInitializeAccessibilityNodeInfo(view, bVar.f935a);
            } else {
                AccessibilityNodeInfo obtain = AccessibilityNodeInfo.obtain(bVar.f935a);
                this.f892a.onInitializeAccessibilityNodeInfo(view, obtain);
                bVar.f937c = -1;
                bVar.f935a.setSource(view);
                WeakHashMap<View, String> weakHashMap = m.f910a;
                ViewParent parentForAccessibility = view.getParentForAccessibility();
                if (parentForAccessibility instanceof View) {
                    bVar.q((View) parentForAccessibility);
                }
                Rect rect = this.f1738d;
                obtain.getBoundsInParent(rect);
                bVar.f935a.setBoundsInParent(rect);
                obtain.getBoundsInScreen(rect);
                bVar.f935a.setBoundsInScreen(rect);
                bVar.f935a.setVisibleToUser(obtain.isVisibleToUser());
                bVar.f935a.setPackageName(obtain.getPackageName());
                bVar.f935a.setClassName(obtain.getClassName());
                bVar.f935a.setContentDescription(obtain.getContentDescription());
                bVar.f935a.setEnabled(obtain.isEnabled());
                bVar.f935a.setClickable(obtain.isClickable());
                bVar.f935a.setFocusable(obtain.isFocusable());
                bVar.f935a.setFocused(obtain.isFocused());
                bVar.f935a.setAccessibilityFocused(obtain.isAccessibilityFocused());
                bVar.f935a.setSelected(obtain.isSelected());
                bVar.f935a.setLongClickable(obtain.isLongClickable());
                bVar.f935a.addAction(obtain.getActions());
                obtain.recycle();
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = viewGroup.getChildAt(i);
                    if (DrawerLayout.l(childAt)) {
                        bVar.f935a.addChild(childAt);
                    }
                }
            }
            bVar.f935a.setClassName(DrawerLayout.class.getName());
            bVar.f935a.setFocusable(false);
            bVar.f935a.setFocused(false);
            bVar.l(b.a.f938e);
            bVar.l(b.a.f939f);
        }

        @Override // a.h.j.a
        public boolean f(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            if (DrawerLayout.F || DrawerLayout.l(view)) {
                return this.f892a.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
            }
            return false;
        }
    }

    /* loaded from: classes.dex */
    public static final class b extends a.h.j.a {
        @Override // a.h.j.a
        public void d(View view, a.h.j.w.b bVar) {
            this.f892a.onInitializeAccessibilityNodeInfo(view, bVar.f935a);
            if (!DrawerLayout.l(view)) {
                bVar.q(null);
            }
        }
    }

    /* loaded from: classes.dex */
    public interface c {
        void a(int i);

        void b(View view);

        void c(View view, float f2);

        void d(View view);
    }

    /* loaded from: classes.dex */
    public static class d extends ViewGroup.MarginLayoutParams {

        /* renamed from: a  reason: collision with root package name */
        public int f1740a;

        /* renamed from: b  reason: collision with root package name */
        public float f1741b;

        /* renamed from: c  reason: collision with root package name */
        public boolean f1742c;

        /* renamed from: d  reason: collision with root package name */
        public int f1743d;

        public d(int i, int i2) {
            super(i, i2);
            this.f1740a = 0;
        }

        public d(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f1740a = 0;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, DrawerLayout.E);
            this.f1740a = obtainStyledAttributes.getInt(0, 0);
            obtainStyledAttributes.recycle();
        }

        public d(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f1740a = 0;
        }

        public d(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f1740a = 0;
        }

        public d(d dVar) {
            super((ViewGroup.MarginLayoutParams) dVar);
            this.f1740a = 0;
            this.f1740a = dVar.f1740a;
        }
    }

    /* loaded from: classes.dex */
    public static class e extends a.j.a.a {
        public static final Parcelable.Creator<e> CREATOR = new a();

        /* renamed from: d  reason: collision with root package name */
        public int f1744d;

        /* renamed from: e  reason: collision with root package name */
        public int f1745e;

        /* renamed from: f  reason: collision with root package name */
        public int f1746f;

        /* renamed from: g  reason: collision with root package name */
        public int f1747g;
        public int h;

        /* loaded from: classes.dex */
        public static class a implements Parcelable.ClassLoaderCreator<e> {
            @Override // android.os.Parcelable.Creator
            public Object createFromParcel(Parcel parcel) {
                return new e(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            public Object[] newArray(int i) {
                return new e[i];
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public e createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new e(parcel, classLoader);
            }
        }

        public e(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f1744d = 0;
            this.f1744d = parcel.readInt();
            this.f1745e = parcel.readInt();
            this.f1746f = parcel.readInt();
            this.f1747g = parcel.readInt();
            this.h = parcel.readInt();
        }

        public e(Parcelable parcelable) {
            super(parcelable);
            this.f1744d = 0;
        }

        @Override // a.j.a.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeParcelable(this.f980b, i);
            parcel.writeInt(this.f1744d);
            parcel.writeInt(this.f1745e);
            parcel.writeInt(this.f1746f);
            parcel.writeInt(this.f1747g);
            parcel.writeInt(this.h);
        }
    }

    /* loaded from: classes.dex */
    public class f extends e.c {

        /* renamed from: a  reason: collision with root package name */
        public final int f1748a;

        /* renamed from: b  reason: collision with root package name */
        public a.j.b.e f1749b;

        /* renamed from: c  reason: collision with root package name */
        public final Runnable f1750c = new a();

        /* loaded from: classes.dex */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                int i;
                View view;
                f fVar = f.this;
                int i2 = fVar.f1749b.o;
                boolean z = fVar.f1748a == 3;
                if (z) {
                    view = DrawerLayout.this.e(3);
                    i = (view != null ? -view.getWidth() : 0) + i2;
                } else {
                    view = DrawerLayout.this.e(5);
                    i = DrawerLayout.this.getWidth() - i2;
                }
                if (view == null) {
                    return;
                }
                if (((z && view.getLeft() < i) || (!z && view.getLeft() > i)) && DrawerLayout.this.i(view) == 0) {
                    fVar.f1749b.x(view, i, view.getTop());
                    ((d) view.getLayoutParams()).f1742c = true;
                    DrawerLayout.this.invalidate();
                    fVar.m();
                    DrawerLayout drawerLayout = DrawerLayout.this;
                    if (!drawerLayout.s) {
                        long uptimeMillis = SystemClock.uptimeMillis();
                        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                        int childCount = drawerLayout.getChildCount();
                        for (int i3 = 0; i3 < childCount; i3++) {
                            drawerLayout.getChildAt(i3).dispatchTouchEvent(obtain);
                        }
                        obtain.recycle();
                        drawerLayout.s = true;
                    }
                }
            }
        }

        public f(int i) {
            this.f1748a = i;
        }

        @Override // a.j.b.e.c
        public int a(View view, int i, int i2) {
            int width;
            int width2;
            if (DrawerLayout.this.a(view, 3)) {
                width2 = -view.getWidth();
                width = 0;
            } else {
                width = DrawerLayout.this.getWidth();
                width2 = width - view.getWidth();
            }
            return Math.max(width2, Math.min(i, width));
        }

        @Override // a.j.b.e.c
        public int b(View view, int i, int i2) {
            return view.getTop();
        }

        @Override // a.j.b.e.c
        public int c(View view) {
            if (DrawerLayout.this.o(view)) {
                return view.getWidth();
            }
            return 0;
        }

        @Override // a.j.b.e.c
        public void e(int i, int i2) {
            DrawerLayout drawerLayout;
            int i3;
            if ((i & 1) == 1) {
                drawerLayout = DrawerLayout.this;
                i3 = 3;
            } else {
                drawerLayout = DrawerLayout.this;
                i3 = 5;
            }
            View e2 = drawerLayout.e(i3);
            if (e2 != null && DrawerLayout.this.i(e2) == 0) {
                this.f1749b.b(e2, i2);
            }
        }

        @Override // a.j.b.e.c
        public boolean f(int i) {
            return false;
        }

        @Override // a.j.b.e.c
        public void g(int i, int i2) {
            DrawerLayout.this.postDelayed(this.f1750c, 160L);
        }

        @Override // a.j.b.e.c
        public void h(View view, int i) {
            ((d) view.getLayoutParams()).f1742c = false;
            m();
        }

        @Override // a.j.b.e.c
        public void i(int i) {
            DrawerLayout.this.v(i, this.f1749b.s);
        }

        @Override // a.j.b.e.c
        public void j(View view, int i, int i2, int i3, int i4) {
            int width = view.getWidth();
            float width2 = (DrawerLayout.this.a(view, 3) ? i + width : DrawerLayout.this.getWidth() - i) / width;
            DrawerLayout.this.t(view, width2);
            view.setVisibility(width2 == 0.0f ? 4 : 0);
            DrawerLayout.this.invalidate();
        }

        @Override // a.j.b.e.c
        public void k(View view, float f2, float f3) {
            int i;
            DrawerLayout.this.getClass();
            float f4 = ((d) view.getLayoutParams()).f1741b;
            int width = view.getWidth();
            if (DrawerLayout.this.a(view, 3)) {
                i = (f2 > 0.0f || (f2 == 0.0f && f4 > 0.5f)) ? 0 : -width;
            } else {
                i = DrawerLayout.this.getWidth();
                if (f2 < 0.0f || (f2 == 0.0f && f4 > 0.5f)) {
                    i -= width;
                }
            }
            this.f1749b.v(i, view.getTop());
            DrawerLayout.this.invalidate();
        }

        @Override // a.j.b.e.c
        public boolean l(View view, int i) {
            return DrawerLayout.this.o(view) && DrawerLayout.this.a(view, this.f1748a) && DrawerLayout.this.i(view) == 0;
        }

        public final void m() {
            int i = 3;
            if (this.f1748a == 3) {
                i = 5;
            }
            View e2 = DrawerLayout.this.e(i);
            if (e2 != null) {
                DrawerLayout.this.c(e2, true);
            }
        }

        public void n() {
            DrawerLayout.this.removeCallbacks(this.f1750c);
        }
    }

    static {
        boolean z = true;
        int i = Build.VERSION.SDK_INT;
        F = i >= 19;
        if (i < 21) {
            z = false;
        }
        G = z;
    }

    public DrawerLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        setDescendantFocusability(262144);
        float f2 = getResources().getDisplayMetrics().density;
        this.f1734d = (int) ((64.0f * f2) + 0.5f);
        float f3 = 400.0f * f2;
        f fVar = new f(3);
        this.j = fVar;
        f fVar2 = new f(5);
        this.k = fVar2;
        a.j.b.e j = a.j.b.e.j(this, 1.0f, fVar);
        this.h = j;
        j.p = 1;
        j.n = f3;
        fVar.f1749b = j;
        a.j.b.e j2 = a.j.b.e.j(this, 1.0f, fVar2);
        this.i = j2;
        j2.p = 2;
        j2.n = f3;
        fVar2.f1749b = j2;
        setFocusableInTouchMode(true);
        m.z(this, 1);
        m.v(this, new a());
        setMotionEventSplittingEnabled(false);
        if (getFitsSystemWindows()) {
            if (Build.VERSION.SDK_INT >= 21) {
                setOnApplyWindowInsetsListener(new a.k.a.a(this));
                setSystemUiVisibility(1280);
                TypedArray obtainStyledAttributes = context.obtainStyledAttributes(D);
                try {
                    this.x = obtainStyledAttributes.getDrawable(0);
                } finally {
                    obtainStyledAttributes.recycle();
                }
            } else {
                this.x = null;
            }
        }
        this.f1733c = f2 * 10.0f;
        this.A = new ArrayList<>();
    }

    public static String k(int i) {
        return (i & 3) == 3 ? "LEFT" : (i & 5) == 5 ? "RIGHT" : Integer.toHexString(i);
    }

    public static boolean l(View view) {
        WeakHashMap<View, String> weakHashMap = m.f910a;
        return (view.getImportantForAccessibility() == 4 || view.getImportantForAccessibility() == 2) ? false : true;
    }

    public boolean a(View view, int i) {
        return (j(view) & i) == i;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i, int i2) {
        if (getDescendantFocusability() != 393216) {
            int childCount = getChildCount();
            boolean z = false;
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = getChildAt(i3);
                if (!o(childAt)) {
                    this.A.add(childAt);
                } else if (n(childAt)) {
                    childAt.addFocusables(arrayList, i, i2);
                    z = true;
                }
            }
            if (!z) {
                int size = this.A.size();
                for (int i4 = 0; i4 < size; i4++) {
                    View view = this.A.get(i4);
                    if (view.getVisibility() == 0) {
                        view.addFocusables(arrayList, i, i2);
                    }
                }
            }
            this.A.clear();
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        m.z(view, (f() != null || o(view)) ? 4 : 1);
        if (!F) {
            m.v(view, this.f1732b);
        }
    }

    public void b(int i) {
        View e2 = e(i);
        if (e2 != null) {
            c(e2, true);
            return;
        }
        StringBuilder i2 = b.a.a.a.a.i("No drawer view found with gravity ");
        i2.append(k(i));
        throw new IllegalArgumentException(i2.toString());
    }

    public void c(View view, boolean z) {
        a.j.b.e eVar;
        int i;
        if (o(view)) {
            d dVar = (d) view.getLayoutParams();
            if (this.n) {
                dVar.f1741b = 0.0f;
                dVar.f1743d = 0;
            } else if (z) {
                dVar.f1743d |= 4;
                if (a(view, 3)) {
                    eVar = this.h;
                    i = -view.getWidth();
                } else {
                    eVar = this.i;
                    i = getWidth();
                }
                eVar.x(view, i, view.getTop());
            } else {
                q(view, 0.0f);
                int i2 = dVar.f1740a;
                v(0, view);
                view.setVisibility(4);
            }
            invalidate();
            return;
        }
        throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof d) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public void computeScroll() {
        int childCount = getChildCount();
        float f2 = 0.0f;
        for (int i = 0; i < childCount; i++) {
            f2 = Math.max(f2, ((d) getChildAt(i).getLayoutParams()).f1741b);
        }
        this.f1736f = f2;
        boolean i2 = this.h.i(true);
        boolean i3 = this.i.i(true);
        if (i2 || i3) {
            WeakHashMap<View, String> weakHashMap = m.f910a;
            postInvalidateOnAnimation();
        }
    }

    public void d(boolean z) {
        int childCount = getChildCount();
        boolean z2 = false;
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            d dVar = (d) childAt.getLayoutParams();
            if (o(childAt) && (!z || dVar.f1742c)) {
                z2 |= a(childAt, 3) ? this.h.x(childAt, -childAt.getWidth(), childAt.getTop()) : this.i.x(childAt, getWidth(), childAt.getTop());
                dVar.f1742c = false;
            }
        }
        this.j.n();
        this.k.n();
        if (z2) {
            invalidate();
        }
    }

    @Override // android.view.View
    public boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        boolean z;
        if ((motionEvent.getSource() & 2) == 0 || motionEvent.getAction() == 10 || this.f1736f <= 0.0f) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        int childCount = getChildCount();
        if (childCount == 0) {
            return false;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        for (int i = childCount - 1; i >= 0; i--) {
            View childAt = getChildAt(i);
            if (this.B == null) {
                this.B = new Rect();
            }
            childAt.getHitRect(this.B);
            if (this.B.contains((int) x, (int) y) && !m(childAt)) {
                if (!childAt.getMatrix().isIdentity()) {
                    MotionEvent obtain = MotionEvent.obtain(motionEvent);
                    obtain.offsetLocation(getScrollX() - childAt.getLeft(), getScrollY() - childAt.getTop());
                    Matrix matrix = childAt.getMatrix();
                    if (!matrix.isIdentity()) {
                        if (this.C == null) {
                            this.C = new Matrix();
                        }
                        matrix.invert(this.C);
                        obtain.transform(this.C);
                    }
                    z = childAt.dispatchGenericMotionEvent(obtain);
                    obtain.recycle();
                } else {
                    float scrollX = getScrollX() - childAt.getLeft();
                    float scrollY = getScrollY() - childAt.getTop();
                    motionEvent.offsetLocation(scrollX, scrollY);
                    z = childAt.dispatchGenericMotionEvent(motionEvent);
                    motionEvent.offsetLocation(-scrollX, -scrollY);
                }
                if (z) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        int height = getHeight();
        boolean m = m(view);
        int width = getWidth();
        int save = canvas.save();
        int i = 0;
        if (m) {
            int childCount = getChildCount();
            int i2 = 0;
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = getChildAt(i3);
                if (childAt != view && childAt.getVisibility() == 0) {
                    Drawable background = childAt.getBackground();
                    if ((background != null && background.getOpacity() == -1) && o(childAt) && childAt.getHeight() >= height) {
                        if (a(childAt, 3)) {
                            int right = childAt.getRight();
                            if (right > i2) {
                                i2 = right;
                            }
                        } else {
                            int left = childAt.getLeft();
                            if (left < width) {
                                width = left;
                            }
                        }
                    }
                }
            }
            canvas.clipRect(i2, 0, width, getHeight());
            i = i2;
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restoreToCount(save);
        float f2 = this.f1736f;
        if (f2 > 0.0f && m) {
            int i4 = this.f1735e;
            this.f1737g.setColor((((int) ((((-16777216) & i4) >>> 24) * f2)) << 24) | (i4 & 16777215));
            canvas.drawRect(i, 0.0f, width, getHeight(), this.f1737g);
        }
        return drawChild;
    }

    public View e(int i) {
        WeakHashMap<View, String> weakHashMap = m.f910a;
        int absoluteGravity = Gravity.getAbsoluteGravity(i, getLayoutDirection()) & 7;
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            if ((j(childAt) & 7) == absoluteGravity) {
                return childAt;
            }
        }
        return null;
    }

    public View f() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if ((((d) childAt.getLayoutParams()).f1743d & 1) == 1) {
                return childAt;
            }
        }
        return null;
    }

    public View g() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (o(childAt) && p(childAt)) {
                return childAt;
            }
        }
        return null;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new d(-1, -1);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new d(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof d ? new d((d) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new d((ViewGroup.MarginLayoutParams) layoutParams) : new d(layoutParams);
    }

    public float getDrawerElevation() {
        if (G) {
            return this.f1733c;
        }
        return 0.0f;
    }

    public Drawable getStatusBarBackgroundDrawable() {
        return this.x;
    }

    public int h(int i) {
        WeakHashMap<View, String> weakHashMap = m.f910a;
        int layoutDirection = getLayoutDirection();
        if (i == 3) {
            int i2 = this.o;
            if (i2 != 3) {
                return i2;
            }
            int i3 = layoutDirection == 0 ? this.q : this.r;
            if (i3 != 3) {
                return i3;
            }
            return 0;
        } else if (i == 5) {
            int i4 = this.p;
            if (i4 != 3) {
                return i4;
            }
            int i5 = layoutDirection == 0 ? this.r : this.q;
            if (i5 != 3) {
                return i5;
            }
            return 0;
        } else if (i == 8388611) {
            int i6 = this.q;
            if (i6 != 3) {
                return i6;
            }
            int i7 = layoutDirection == 0 ? this.o : this.p;
            if (i7 != 3) {
                return i7;
            }
            return 0;
        } else if (i != 8388613) {
            return 0;
        } else {
            int i8 = this.r;
            if (i8 != 3) {
                return i8;
            }
            int i9 = layoutDirection == 0 ? this.p : this.o;
            if (i9 != 3) {
                return i9;
            }
            return 0;
        }
    }

    public int i(View view) {
        if (o(view)) {
            return h(((d) view.getLayoutParams()).f1740a);
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    public int j(View view) {
        int i = ((d) view.getLayoutParams()).f1740a;
        WeakHashMap<View, String> weakHashMap = m.f910a;
        return Gravity.getAbsoluteGravity(i, getLayoutDirection());
    }

    public boolean m(View view) {
        return ((d) view.getLayoutParams()).f1740a == 0;
    }

    public boolean n(View view) {
        if (o(view)) {
            return (((d) view.getLayoutParams()).f1743d & 1) == 1;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    public boolean o(View view) {
        int i = ((d) view.getLayoutParams()).f1740a;
        WeakHashMap<View, String> weakHashMap = m.f910a;
        int absoluteGravity = Gravity.getAbsoluteGravity(i, view.getLayoutDirection());
        return ((absoluteGravity & 3) == 0 && (absoluteGravity & 5) == 0) ? false : true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.n = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.n = true;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Object obj;
        super.onDraw(canvas);
        if (this.z && this.x != null) {
            int systemWindowInsetTop = (Build.VERSION.SDK_INT < 21 || (obj = this.y) == null) ? 0 : ((WindowInsets) obj).getSystemWindowInsetTop();
            if (systemWindowInsetTop > 0) {
                this.x.setBounds(0, 0, getWidth(), systemWindowInsetTop);
                this.x.draw(canvas);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x001b, code lost:
        if (r0 != 3) goto L_0x006a;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0054 A[LOOP:0: B:10:0x0024->B:19:0x0054, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0052 A[SYNTHETIC] */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onInterceptTouchEvent(android.view.MotionEvent r9) {
        /*
            r8 = this;
            int r0 = r9.getActionMasked()
            a.j.b.e r1 = r8.h
            boolean r1 = r1.w(r9)
            a.j.b.e r2 = r8.i
            boolean r2 = r2.w(r9)
            r1 = r1 | r2
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L_0x006c
            if (r0 == r2) goto L_0x0065
            r9 = 2
            if (r0 == r9) goto L_0x001e
            r9 = 3
            if (r0 == r9) goto L_0x0065
            goto L_0x006a
        L_0x001e:
            a.j.b.e r9 = r8.h
            float[] r0 = r9.f993d
            int r0 = r0.length
            r4 = 0
        L_0x0024:
            if (r4 >= r0) goto L_0x0057
            boolean r5 = r9.n(r4)
            if (r5 != 0) goto L_0x002d
            goto L_0x004f
        L_0x002d:
            float[] r5 = r9.f995f
            r5 = r5[r4]
            float[] r6 = r9.f993d
            r6 = r6[r4]
            float r5 = r5 - r6
            float[] r6 = r9.f996g
            r6 = r6[r4]
            float[] r7 = r9.f994e
            r7 = r7[r4]
            float r6 = r6 - r7
            float r5 = r5 * r5
            float r6 = r6 * r6
            float r6 = r6 + r5
            int r5 = r9.f991b
            int r5 = r5 * r5
            float r5 = (float) r5
            int r5 = (r6 > r5 ? 1 : (r6 == r5 ? 0 : -1))
            if (r5 <= 0) goto L_0x004f
            r5 = 1
            goto L_0x0050
        L_0x004f:
            r5 = 0
        L_0x0050:
            if (r5 == 0) goto L_0x0054
            r9 = 1
            goto L_0x0058
        L_0x0054:
            int r4 = r4 + 1
            goto L_0x0024
        L_0x0057:
            r9 = 0
        L_0x0058:
            if (r9 == 0) goto L_0x006a
            androidx.drawerlayout.widget.DrawerLayout$f r9 = r8.j
            r9.n()
            androidx.drawerlayout.widget.DrawerLayout$f r9 = r8.k
            r9.n()
            goto L_0x006a
        L_0x0065:
            r8.d(r2)
            r8.s = r3
        L_0x006a:
            r9 = 0
            goto L_0x0094
        L_0x006c:
            float r0 = r9.getX()
            float r9 = r9.getY()
            r8.v = r0
            r8.w = r9
            float r4 = r8.f1736f
            r5 = 0
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 <= 0) goto L_0x0091
            a.j.b.e r4 = r8.h
            int r0 = (int) r0
            int r9 = (int) r9
            android.view.View r9 = r4.l(r0, r9)
            if (r9 == 0) goto L_0x0091
            boolean r9 = r8.m(r9)
            if (r9 == 0) goto L_0x0091
            r9 = 1
            goto L_0x0092
        L_0x0091:
            r9 = 0
        L_0x0092:
            r8.s = r3
        L_0x0094:
            if (r1 != 0) goto L_0x00bb
            if (r9 != 0) goto L_0x00bb
            int r9 = r8.getChildCount()
            r0 = 0
        L_0x009d:
            if (r0 >= r9) goto L_0x00b2
            android.view.View r1 = r8.getChildAt(r0)
            android.view.ViewGroup$LayoutParams r1 = r1.getLayoutParams()
            androidx.drawerlayout.widget.DrawerLayout$d r1 = (androidx.drawerlayout.widget.DrawerLayout.d) r1
            boolean r1 = r1.f1742c
            if (r1 == 0) goto L_0x00af
            r9 = 1
            goto L_0x00b3
        L_0x00af:
            int r0 = r0 + 1
            goto L_0x009d
        L_0x00b2:
            r9 = 0
        L_0x00b3:
            if (r9 != 0) goto L_0x00bb
            boolean r9 = r8.s
            if (r9 == 0) goto L_0x00ba
            goto L_0x00bb
        L_0x00ba:
            r2 = 0
        L_0x00bb:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.drawerlayout.widget.DrawerLayout.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 4) {
            if (g() != null) {
                keyEvent.startTracking();
                return true;
            }
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (i != 4) {
            return super.onKeyUp(i, keyEvent);
        }
        View g2 = g();
        if (g2 != null && i(g2) == 0) {
            d(false);
        }
        return g2 != null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        float f2;
        int i5;
        int measuredHeight;
        int i6;
        int i7;
        int i8;
        this.m = true;
        int i9 = i3 - i;
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() != 8) {
                d dVar = (d) childAt.getLayoutParams();
                if (m(childAt)) {
                    int i11 = ((ViewGroup.MarginLayoutParams) dVar).leftMargin;
                    childAt.layout(i11, ((ViewGroup.MarginLayoutParams) dVar).topMargin, childAt.getMeasuredWidth() + i11, childAt.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) dVar).topMargin);
                } else {
                    int measuredWidth = childAt.getMeasuredWidth();
                    int measuredHeight2 = childAt.getMeasuredHeight();
                    if (a(childAt, 3)) {
                        float f3 = measuredWidth;
                        i5 = (-measuredWidth) + ((int) (dVar.f1741b * f3));
                        f2 = (measuredWidth + i5) / f3;
                    } else {
                        float f4 = measuredWidth;
                        f2 = (i9 - i8) / f4;
                        i5 = i9 - ((int) (dVar.f1741b * f4));
                    }
                    boolean z2 = f2 != dVar.f1741b;
                    int i12 = dVar.f1740a & 112;
                    if (i12 != 16) {
                        if (i12 != 80) {
                            measuredHeight = ((ViewGroup.MarginLayoutParams) dVar).topMargin;
                            i6 = measuredWidth + i5;
                            i7 = measuredHeight2 + measuredHeight;
                        } else {
                            int i13 = i4 - i2;
                            measuredHeight = (i13 - ((ViewGroup.MarginLayoutParams) dVar).bottomMargin) - childAt.getMeasuredHeight();
                            i6 = measuredWidth + i5;
                            i7 = i13 - ((ViewGroup.MarginLayoutParams) dVar).bottomMargin;
                        }
                        childAt.layout(i5, measuredHeight, i6, i7);
                    } else {
                        int i14 = i4 - i2;
                        int i15 = (i14 - measuredHeight2) / 2;
                        int i16 = ((ViewGroup.MarginLayoutParams) dVar).topMargin;
                        if (i15 < i16) {
                            i15 = i16;
                        } else {
                            int i17 = i15 + measuredHeight2;
                            int i18 = ((ViewGroup.MarginLayoutParams) dVar).bottomMargin;
                            if (i17 > i14 - i18) {
                                i15 = (i14 - i18) - measuredHeight2;
                            }
                        }
                        childAt.layout(i5, i15, measuredWidth + i5, measuredHeight2 + i15);
                    }
                    if (z2) {
                        t(childAt, f2);
                    }
                    int i19 = dVar.f1741b > 0.0f ? 0 : 4;
                    if (childAt.getVisibility() != i19) {
                        childAt.setVisibility(i19);
                    }
                }
            }
        }
        this.m = false;
        this.n = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0125  */
    @Override // android.view.View
    @android.annotation.SuppressLint({"WrongConstant"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onMeasure(int r18, int r19) {
        /*
            Method dump skipped, instructions count: 475
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.drawerlayout.widget.DrawerLayout.onMeasure(int, int):void");
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        View e2;
        if (!(parcelable instanceof e)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        e eVar = (e) parcelable;
        super.onRestoreInstanceState(eVar.f980b);
        int i = eVar.f1744d;
        if (!(i == 0 || (e2 = e(i)) == null)) {
            r(e2, true);
        }
        int i2 = eVar.f1745e;
        if (i2 != 3) {
            s(i2, 3);
        }
        int i3 = eVar.f1746f;
        if (i3 != 3) {
            s(i3, 5);
        }
        int i4 = eVar.f1747g;
        if (i4 != 3) {
            s(i4, 8388611);
        }
        int i5 = eVar.h;
        if (i5 != 3) {
            s(i5, 8388613);
        }
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i) {
        if (!G) {
            WeakHashMap<View, String> weakHashMap = m.f910a;
            getLayoutDirection();
            getLayoutDirection();
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        e eVar = new e(super.onSaveInstanceState());
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            d dVar = (d) getChildAt(i).getLayoutParams();
            int i2 = dVar.f1743d;
            boolean z = true;
            boolean z2 = i2 == 1;
            if (i2 != 2) {
                z = false;
            }
            if (z2 || z) {
                eVar.f1744d = dVar.f1740a;
                break;
            }
        }
        eVar.f1745e = this.o;
        eVar.f1746f = this.p;
        eVar.f1747g = this.q;
        eVar.h = this.r;
        return eVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0057, code lost:
        if (i(r7) != 2) goto L_0x005a;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            a.j.b.e r0 = r6.h
            r0.p(r7)
            a.j.b.e r0 = r6.i
            r0.p(r7)
            int r0 = r7.getAction()
            r0 = r0 & 255(0xff, float:3.57E-43)
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L_0x005e
            if (r0 == r2) goto L_0x001e
            r7 = 3
            if (r0 == r7) goto L_0x001a
            goto L_0x006c
        L_0x001a:
            r6.d(r2)
            goto L_0x006a
        L_0x001e:
            float r0 = r7.getX()
            float r7 = r7.getY()
            a.j.b.e r3 = r6.h
            int r4 = (int) r0
            int r5 = (int) r7
            android.view.View r3 = r3.l(r4, r5)
            if (r3 == 0) goto L_0x0059
            boolean r3 = r6.m(r3)
            if (r3 == 0) goto L_0x0059
            float r3 = r6.v
            float r0 = r0 - r3
            float r3 = r6.w
            float r7 = r7 - r3
            a.j.b.e r3 = r6.h
            int r3 = r3.f991b
            float r0 = r0 * r0
            float r7 = r7 * r7
            float r7 = r7 + r0
            int r3 = r3 * r3
            float r0 = (float) r3
            int r7 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r7 >= 0) goto L_0x0059
            android.view.View r7 = r6.f()
            if (r7 == 0) goto L_0x0059
            int r7 = r6.i(r7)
            r0 = 2
            if (r7 != r0) goto L_0x005a
        L_0x0059:
            r1 = 1
        L_0x005a:
            r6.d(r1)
            goto L_0x006c
        L_0x005e:
            float r0 = r7.getX()
            float r7 = r7.getY()
            r6.v = r0
            r6.w = r7
        L_0x006a:
            r6.s = r1
        L_0x006c:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.drawerlayout.widget.DrawerLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public boolean p(View view) {
        if (o(view)) {
            return ((d) view.getLayoutParams()).f1741b > 0.0f;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    public void q(View view, float f2) {
        float f3 = ((d) view.getLayoutParams()).f1741b;
        float width = view.getWidth();
        int i = ((int) (width * f2)) - ((int) (f3 * width));
        if (!a(view, 3)) {
            i = -i;
        }
        view.offsetLeftAndRight(i);
        t(view, f2);
    }

    public void r(View view, boolean z) {
        if (o(view)) {
            d dVar = (d) view.getLayoutParams();
            if (this.n) {
                dVar.f1741b = 1.0f;
                dVar.f1743d = 1;
                u(view, true);
            } else if (z) {
                dVar.f1743d |= 2;
                if (a(view, 3)) {
                    this.h.x(view, 0, view.getTop());
                } else {
                    this.i.x(view, getWidth() - view.getWidth(), view.getTop());
                }
            } else {
                q(view, 1.0f);
                int i = dVar.f1740a;
                v(0, view);
                view.setVisibility(0);
            }
            invalidate();
            return;
        }
        throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        if (z) {
            d(true);
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (!this.m) {
            super.requestLayout();
        }
    }

    public void s(int i, int i2) {
        View e2;
        WeakHashMap<View, String> weakHashMap = m.f910a;
        int absoluteGravity = Gravity.getAbsoluteGravity(i2, getLayoutDirection());
        if (i2 == 3) {
            this.o = i;
        } else if (i2 == 5) {
            this.p = i;
        } else if (i2 == 8388611) {
            this.q = i;
        } else if (i2 == 8388613) {
            this.r = i;
        }
        if (i != 0) {
            (absoluteGravity == 3 ? this.h : this.i).a();
        }
        if (i == 1) {
            View e3 = e(absoluteGravity);
            if (e3 != null) {
                c(e3, true);
            }
        } else if (i == 2 && (e2 = e(absoluteGravity)) != null) {
            r(e2, true);
        }
    }

    public void setDrawerElevation(float f2) {
        this.f1733c = f2;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (o(childAt)) {
                m.y(childAt, this.f1733c);
            }
        }
    }

    @Deprecated
    public void setDrawerListener(c cVar) {
        List<c> list;
        c cVar2 = this.t;
        if (!(cVar2 == null || (list = this.u) == null)) {
            list.remove(cVar2);
        }
        if (cVar != null) {
            if (this.u == null) {
                this.u = new ArrayList();
            }
            this.u.add(cVar);
        }
        this.t = cVar;
    }

    public void setDrawerLockMode(int i) {
        s(i, 3);
        s(i, 5);
    }

    public void setScrimColor(int i) {
        this.f1735e = i;
        invalidate();
    }

    public void setStatusBarBackground(int i) {
        this.x = i != 0 ? a.h.c.a.b(getContext(), i) : null;
        invalidate();
    }

    public void setStatusBarBackground(Drawable drawable) {
        this.x = drawable;
        invalidate();
    }

    public void setStatusBarBackgroundColor(int i) {
        this.x = new ColorDrawable(i);
        invalidate();
    }

    public void t(View view, float f2) {
        d dVar = (d) view.getLayoutParams();
        if (f2 != dVar.f1741b) {
            dVar.f1741b = f2;
            List<c> list = this.u;
            if (list != null) {
                int size = list.size();
                while (true) {
                    size--;
                    if (size >= 0) {
                        this.u.get(size).c(view, f2);
                    } else {
                        return;
                    }
                }
            }
        }
    }

    public final void u(View view, boolean z) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            m.z(childAt, ((z || o(childAt)) && (!z || childAt != view)) ? 4 : 1);
        }
    }

    public void v(int i, View view) {
        View rootView;
        int i2 = this.h.f990a;
        int i3 = this.i.f990a;
        int i4 = 2;
        if (i2 == 1 || i3 == 1) {
            i4 = 1;
        } else if (!(i2 == 2 || i3 == 2)) {
            i4 = 0;
        }
        if (view != null && i == 0) {
            float f2 = ((d) view.getLayoutParams()).f1741b;
            if (f2 == 0.0f) {
                d dVar = (d) view.getLayoutParams();
                if ((dVar.f1743d & 1) == 1) {
                    dVar.f1743d = 0;
                    List<c> list = this.u;
                    if (list != null) {
                        for (int size = list.size() - 1; size >= 0; size--) {
                            this.u.get(size).d(view);
                        }
                    }
                    u(view, false);
                    if (hasWindowFocus() && (rootView = getRootView()) != null) {
                        rootView.sendAccessibilityEvent(32);
                    }
                }
            } else if (f2 == 1.0f) {
                d dVar2 = (d) view.getLayoutParams();
                if ((dVar2.f1743d & 1) == 0) {
                    dVar2.f1743d = 1;
                    List<c> list2 = this.u;
                    if (list2 != null) {
                        for (int size2 = list2.size() - 1; size2 >= 0; size2--) {
                            this.u.get(size2).b(view);
                        }
                    }
                    u(view, true);
                    if (hasWindowFocus()) {
                        sendAccessibilityEvent(32);
                    }
                }
            }
        }
        if (i4 != this.l) {
            this.l = i4;
            List<c> list3 = this.u;
            if (list3 != null) {
                for (int size3 = list3.size() - 1; size3 >= 0; size3--) {
                    this.u.get(size3).a(i4);
                }
            }
        }
    }
}
