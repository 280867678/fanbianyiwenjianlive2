package a.b.i;

import a.b.h.i.p;
import a.h.b.g;
import a.h.j.m;
import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import java.lang.reflect.Method;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class k0 implements p {
    public static Method B;
    public static Method C;
    public static Method D;
    public PopupWindow A;

    /* renamed from: b  reason: collision with root package name */
    public Context f393b;

    /* renamed from: c  reason: collision with root package name */
    public ListAdapter f394c;

    /* renamed from: d  reason: collision with root package name */
    public f0 f395d;

    /* renamed from: g  reason: collision with root package name */
    public int f398g;
    public int h;
    public boolean j;
    public boolean k;
    public boolean l;
    public DataSetObserver p;
    public View q;
    public AdapterView.OnItemClickListener r;
    public final Handler w;
    public Rect y;
    public boolean z;

    /* renamed from: e  reason: collision with root package name */
    public int f396e = -2;

    /* renamed from: f  reason: collision with root package name */
    public int f397f = -2;
    public int i = 1002;
    public int m = 0;
    public int n = Integer.MAX_VALUE;
    public int o = 0;
    public final e s = new e();
    public final d t = new d();
    public final c u = new c();
    public final a v = new a();
    public final Rect x = new Rect();

    /* loaded from: classes.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            f0 f0Var = k0.this.f395d;
            if (f0Var != null) {
                f0Var.setListSelectionHidden(true);
                f0Var.requestLayout();
            }
        }
    }

    /* loaded from: classes.dex */
    public class b extends DataSetObserver {
        public b() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            if (k0.this.b()) {
                k0.this.f();
            }
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            k0.this.dismiss();
        }
    }

    /* loaded from: classes.dex */
    public class c implements AbsListView.OnScrollListener {
        public c() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i, int i2, int i3) {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i) {
            boolean z = true;
            if (i == 1) {
                if (k0.this.A.getInputMethodMode() != 2) {
                    z = false;
                }
                if (!z && k0.this.A.getContentView() != null) {
                    k0 k0Var = k0.this;
                    k0Var.w.removeCallbacks(k0Var.s);
                    k0.this.s.run();
                }
            }
        }
    }

    /* loaded from: classes.dex */
    public class d implements View.OnTouchListener {
        public d() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            PopupWindow popupWindow;
            int action = motionEvent.getAction();
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            if (action == 0 && (popupWindow = k0.this.A) != null && popupWindow.isShowing() && x >= 0 && x < k0.this.A.getWidth() && y >= 0 && y < k0.this.A.getHeight()) {
                k0 k0Var = k0.this;
                k0Var.w.postDelayed(k0Var.s, 250L);
                return false;
            } else if (action != 1) {
                return false;
            } else {
                k0 k0Var2 = k0.this;
                k0Var2.w.removeCallbacks(k0Var2.s);
                return false;
            }
        }
    }

    /* loaded from: classes.dex */
    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            f0 f0Var = k0.this.f395d;
            if (f0Var != null && m.l(f0Var) && k0.this.f395d.getCount() > k0.this.f395d.getChildCount()) {
                int childCount = k0.this.f395d.getChildCount();
                k0 k0Var = k0.this;
                if (childCount <= k0Var.n) {
                    k0Var.A.setInputMethodMode(2);
                    k0.this.f();
                }
            }
        }
    }

    static {
        Class cls = Boolean.TYPE;
        int i = Build.VERSION.SDK_INT;
        if (i <= 28) {
            try {
                B = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", cls);
            } catch (NoSuchMethodException unused) {
                Log.i("ListPopupWindow", "Could not find method setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
            try {
                D = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
            } catch (NoSuchMethodException unused2) {
                Log.i("ListPopupWindow", "Could not find method setEpicenterBounds(Rect) on PopupWindow. Oh well.");
            }
        }
        if (i <= 23) {
            try {
                C = PopupWindow.class.getDeclaredMethod("getMaxAvailableHeight", View.class, Integer.TYPE, cls);
            } catch (NoSuchMethodException unused3) {
                Log.i("ListPopupWindow", "Could not find method getMaxAvailableHeight(View, int, boolean) on PopupWindow. Oh well.");
            }
        }
    }

    public k0(Context context, AttributeSet attributeSet, int i, int i2) {
        this.f393b = context;
        this.w = new Handler(context.getMainLooper());
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.b.b.p, i, i2);
        this.f398g = obtainStyledAttributes.getDimensionPixelOffset(0, 0);
        int dimensionPixelOffset = obtainStyledAttributes.getDimensionPixelOffset(1, 0);
        this.h = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.j = true;
        }
        obtainStyledAttributes.recycle();
        p pVar = new p(context, attributeSet, i, i2);
        this.A = pVar;
        pVar.setInputMethodMode(1);
    }

    public void a(int i) {
        this.f398g = i;
    }

    @Override // a.b.h.i.p
    public boolean b() {
        return this.A.isShowing();
    }

    public int c() {
        return this.f398g;
    }

    @Override // a.b.h.i.p
    public void dismiss() {
        this.A.dismiss();
        this.A.setContentView(null);
        this.f395d = null;
        this.w.removeCallbacks(this.s);
    }

    @Override // a.b.h.i.p
    public void f() {
        int i;
        int i2;
        int i3;
        f0 f0Var;
        int i4;
        int i5 = Build.VERSION.SDK_INT;
        if (this.f395d == null) {
            f0 q = q(this.f393b, !this.z);
            this.f395d = q;
            q.setAdapter(this.f394c);
            this.f395d.setOnItemClickListener(this.r);
            this.f395d.setFocusable(true);
            this.f395d.setFocusableInTouchMode(true);
            this.f395d.setOnItemSelectedListener(new j0(this));
            this.f395d.setOnScrollListener(this.u);
            this.A.setContentView(this.f395d);
        } else {
            ViewGroup viewGroup = (ViewGroup) this.A.getContentView();
        }
        Drawable background = this.A.getBackground();
        int i6 = 0;
        if (background != null) {
            background.getPadding(this.x);
            Rect rect = this.x;
            int i7 = rect.top;
            i = rect.bottom + i7;
            if (!this.j) {
                this.h = -i7;
            }
        } else {
            this.x.setEmpty();
            i = 0;
        }
        boolean z = this.A.getInputMethodMode() == 2;
        View view = this.q;
        int i8 = this.h;
        if (i5 <= 23) {
            Method method = C;
            if (method != null) {
                try {
                    i2 = ((Integer) method.invoke(this.A, view, Integer.valueOf(i8), Boolean.valueOf(z))).intValue();
                } catch (Exception unused) {
                    Log.i("ListPopupWindow", "Could not call getMaxAvailableHeightMethod(View, int, boolean) on PopupWindow. Using the public version.");
                }
            }
            i2 = this.A.getMaxAvailableHeight(view, i8);
        } else {
            i2 = this.A.getMaxAvailableHeight(view, i8, z);
        }
        if (this.f396e == -1) {
            i3 = i2 + i;
        } else {
            int i9 = this.f397f;
            if (i9 != -2) {
                i4 = 1073741824;
                if (i9 == -1) {
                    int i10 = this.f393b.getResources().getDisplayMetrics().widthPixels;
                    Rect rect2 = this.x;
                    i9 = i10 - (rect2.left + rect2.right);
                }
            } else {
                int i11 = this.f393b.getResources().getDisplayMetrics().widthPixels;
                Rect rect3 = this.x;
                i9 = i11 - (rect3.left + rect3.right);
                i4 = Integer.MIN_VALUE;
            }
            int a2 = this.f395d.a(View.MeasureSpec.makeMeasureSpec(i9, i4), i2 - 0, -1);
            i3 = a2 + (a2 > 0 ? this.f395d.getPaddingBottom() + this.f395d.getPaddingTop() + i + 0 : 0);
        }
        boolean z2 = this.A.getInputMethodMode() == 2;
        g.b0(this.A, this.i);
        if (!this.A.isShowing()) {
            int i12 = this.f397f;
            if (i12 == -1) {
                i12 = -1;
            } else if (i12 == -2) {
                i12 = this.q.getWidth();
            }
            int i13 = this.f396e;
            if (i13 == -1) {
                i3 = -1;
            } else if (i13 != -2) {
                i3 = i13;
            }
            this.A.setWidth(i12);
            this.A.setHeight(i3);
            if (i5 <= 28) {
                Method method2 = B;
                if (method2 != null) {
                    try {
                        method2.invoke(this.A, Boolean.TRUE);
                    } catch (Exception unused2) {
                        Log.i("ListPopupWindow", "Could not call setClipToScreenEnabled() on PopupWindow. Oh well.");
                    }
                }
            } else {
                this.A.setIsClippedToScreen(true);
            }
            this.A.setOutsideTouchable(true);
            this.A.setTouchInterceptor(this.t);
            if (this.l) {
                g.V(this.A, this.k);
            }
            if (i5 <= 28) {
                Method method3 = D;
                if (method3 != null) {
                    try {
                        method3.invoke(this.A, this.y);
                    } catch (Exception e2) {
                        Log.e("ListPopupWindow", "Could not invoke setEpicenterBounds on PopupWindow", e2);
                    }
                }
            } else {
                this.A.setEpicenterBounds(this.y);
            }
            PopupWindow popupWindow = this.A;
            View view2 = this.q;
            int i14 = this.f398g;
            int i15 = this.h;
            int i16 = this.m;
            if (i5 >= 19) {
                popupWindow.showAsDropDown(view2, i14, i15, i16);
            } else {
                WeakHashMap<View, String> weakHashMap = m.f910a;
                if ((Gravity.getAbsoluteGravity(i16, view2.getLayoutDirection()) & 7) == 5) {
                    i14 -= popupWindow.getWidth() - view2.getWidth();
                }
                popupWindow.showAsDropDown(view2, i14, i15);
            }
            this.f395d.setSelection(-1);
            if ((!this.z || this.f395d.isInTouchMode()) && (f0Var = this.f395d) != null) {
                f0Var.setListSelectionHidden(true);
                f0Var.requestLayout();
            }
            if (!this.z) {
                this.w.post(this.v);
            }
        } else if (m.l(this.q)) {
            int i17 = this.f397f;
            if (i17 == -1) {
                i17 = -1;
            } else if (i17 == -2) {
                i17 = this.q.getWidth();
            }
            int i18 = this.f396e;
            if (i18 == -1) {
                if (!z2) {
                    i3 = -1;
                }
                if (z2) {
                    this.A.setWidth(this.f397f == -1 ? -1 : 0);
                    this.A.setHeight(0);
                } else {
                    PopupWindow popupWindow2 = this.A;
                    if (this.f397f == -1) {
                        i6 = -1;
                    }
                    popupWindow2.setWidth(i6);
                    this.A.setHeight(-1);
                }
            } else if (i18 != -2) {
                i3 = i18;
            }
            this.A.setOutsideTouchable(true);
            this.A.update(this.q, this.f398g, this.h, i17 < 0 ? -1 : i17, i3 < 0 ? -1 : i3);
        }
    }

    public int g() {
        if (!this.j) {
            return 0;
        }
        return this.h;
    }

    public Drawable i() {
        return this.A.getBackground();
    }

    @Override // a.b.h.i.p
    public ListView k() {
        return this.f395d;
    }

    public void m(Drawable drawable) {
        this.A.setBackgroundDrawable(drawable);
    }

    public void n(int i) {
        this.h = i;
        this.j = true;
    }

    public void o(ListAdapter listAdapter) {
        DataSetObserver dataSetObserver = this.p;
        if (dataSetObserver == null) {
            this.p = new b();
        } else {
            ListAdapter listAdapter2 = this.f394c;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.f394c = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.p);
        }
        f0 f0Var = this.f395d;
        if (f0Var != null) {
            f0Var.setAdapter(this.f394c);
        }
    }

    public f0 q(Context context, boolean z) {
        return new f0(context, z);
    }

    public void r(int i) {
        Drawable background = this.A.getBackground();
        if (background != null) {
            background.getPadding(this.x);
            Rect rect = this.x;
            this.f397f = rect.left + rect.right + i;
            return;
        }
        this.f397f = i;
    }

    public void s(boolean z) {
        this.z = z;
        this.A.setFocusable(z);
    }
}
