package tencent.p488p;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import java.lang.reflect.Method;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p271i.C2348b;
import tencent.p457o.ShowableListMenu;
import tencent.p458o0.ViewCompat;

/* compiled from: ListPopupWindow.java */
/* renamed from: tencent.p.y */
/* loaded from: classes.dex */
public class C4251y implements ShowableListMenu {

    /* renamed from: A */
    public static Method f16823A;

    /* renamed from: B */
    public static Method f16824B;

    /* renamed from: a */
    public Context f16825a;

    /* renamed from: b */
    public ListAdapter f16826b;

    /* renamed from: c */
    public DropDownListView f16827c;

    /* renamed from: f */
    public int f16830f;

    /* renamed from: g */
    public int f16831g;

    /* renamed from: i */
    public boolean f16833i;

    /* renamed from: j */
    public boolean f16834j;

    /* renamed from: k */
    public boolean f16835k;

    /* renamed from: o */
    public DataSetObserver f16839o;

    /* renamed from: p */
    public View f16840p;

    /* renamed from: q */
    public AdapterView.OnItemClickListener f16841q;

    /* renamed from: v */
    public final Handler f16846v;

    /* renamed from: x */
    public Rect f16848x;

    /* renamed from: y */
    public boolean f16849y;

    /* renamed from: z */
    public PopupWindow f16850z;

    /* renamed from: d */
    public int f16828d = -2;

    /* renamed from: e */
    public int f16829e = -2;

    /* renamed from: h */
    public int f16832h = 1002;

    /* renamed from: l */
    public int f16836l = 0;

    /* renamed from: m */
    public int f16837m = Integer.MAX_VALUE;

    /* renamed from: n */
    public int f16838n = 0;

    /* renamed from: r */
    public final RunnableC4256e f16842r = new RunnableC4256e();

    /* renamed from: s */
    public final View$OnTouchListenerC4255d f16843s = new View$OnTouchListenerC4255d();

    /* renamed from: t */
    public final C4254c f16844t = new C4254c();

    /* renamed from: u */
    public final RunnableC4252a f16845u = new RunnableC4252a();

    /* renamed from: w */
    public final Rect f16847w = new Rect();

    /* compiled from: ListPopupWindow.java */
    /* renamed from: tencent.p.y$a */
    /* loaded from: classes.dex */
    public class RunnableC4252a implements Runnable {
        public RunnableC4252a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            DropDownListView uVar = C4251y.this.f16827c;
            if (uVar != null) {
                uVar.setListSelectionHidden(true);
                uVar.requestLayout();
            }
        }
    }

    /* compiled from: ListPopupWindow.java */
    /* renamed from: tencent.p.y$b */
    /* loaded from: classes.dex */
    public class C4253b extends DataSetObserver {
        public C4253b() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            if (C4251y.this.isShowing()) {
                C4251y.this.show();
            }
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            C4251y.this.dismiss();
        }
    }

    /* compiled from: ListPopupWindow.java */
    /* renamed from: tencent.p.y$c */
    /* loaded from: classes.dex */
    public class C4254c implements AbsListView.OnScrollListener {
        public C4254c() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i, int i2, int i3) {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i) {
            boolean z = true;
            if (i == 1) {
                if (C4251y.this.f16850z.getInputMethodMode() != 2) {
                    z = false;
                }
                if (!z && C4251y.this.f16850z.getContentView() != null) {
                    C4251y yVar = C4251y.this;
                    yVar.f16846v.removeCallbacks(yVar.f16842r);
                    C4251y.this.f16842r.run();
                }
            }
        }
    }

    /* compiled from: ListPopupWindow.java */
    /* renamed from: tencent.p.y$d */
    /* loaded from: classes.dex */
    public class View$OnTouchListenerC4255d implements View.OnTouchListener {
        public View$OnTouchListenerC4255d() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            PopupWindow popupWindow;
            int action = motionEvent.getAction();
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            if (action == 0 && (popupWindow = C4251y.this.f16850z) != null && popupWindow.isShowing() && x >= 0 && x < C4251y.this.f16850z.getWidth() && y >= 0 && y < C4251y.this.f16850z.getHeight()) {
                C4251y yVar = C4251y.this;
                yVar.f16846v.postDelayed(yVar.f16842r, 250L);
                return false;
            } else if (action != 1) {
                return false;
            } else {
                C4251y yVar2 = C4251y.this;
                yVar2.f16846v.removeCallbacks(yVar2.f16842r);
                return false;
            }
        }
    }

    /* compiled from: ListPopupWindow.java */
    /* renamed from: tencent.p.y$e */
    /* loaded from: classes.dex */
    public class RunnableC4256e implements Runnable {
        public RunnableC4256e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            DropDownListView uVar = C4251y.this.f16827c;
            if (uVar != null) {
                AtomicInteger atomicInteger = ViewCompat.f15283a;
                if (uVar.isAttachedToWindow() && C4251y.this.f16827c.getCount() > C4251y.this.f16827c.getChildCount()) {
                    int childCount = C4251y.this.f16827c.getChildCount();
                    C4251y yVar = C4251y.this;
                    if (childCount <= yVar.f16837m) {
                        yVar.f16850z.setInputMethodMode(2);
                        C4251y.this.show();
                    }
                }
            }
        }
    }

    static {
        if (Build.VERSION.SDK_INT <= 28) {
            try {
                f16823A = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", Boolean.TYPE);
            } catch (NoSuchMethodException unused) {
                Log.i("ListPopupWindow", "Could not find method setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
            try {
                f16824B = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
            } catch (NoSuchMethodException unused2) {
                Log.i("ListPopupWindow", "Could not find method setEpicenterBounds(Rect) on PopupWindow. Oh well.");
            }
        }
    }

    public C4251y(Context context, AttributeSet attributeSet, int i, int i2) {
        this.f16825a = context;
        this.f16846v = new Handler(context.getMainLooper());
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2348b.f10454o, i, i2);
        this.f16830f = obtainStyledAttributes.getDimensionPixelOffset(0, 0);
        int dimensionPixelOffset = obtainStyledAttributes.getDimensionPixelOffset(1, 0);
        this.f16831g = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.f16833i = true;
        }
        obtainStyledAttributes.recycle();
        AppCompatPopupWindow iVar = new AppCompatPopupWindow(context, attributeSet, i, i2);
        this.f16850z = iVar;
        iVar.setInputMethodMode(1);
    }

    /* renamed from: a */
    public int m5072a() {
        return this.f16830f;
    }

    /* renamed from: d */
    public Drawable m5071d() {
        return this.f16850z.getBackground();
    }

    @Override // tencent.p457o.ShowableListMenu
    public void dismiss() {
        this.f16850z.dismiss();
        this.f16850z.setContentView(null);
        this.f16827c = null;
        this.f16846v.removeCallbacks(this.f16842r);
    }

    @Override // tencent.p457o.ShowableListMenu
    /* renamed from: e */
    public ListView mo5070e() {
        return this.f16827c;
    }

    /* renamed from: g */
    public void m5069g(Drawable drawable) {
        this.f16850z.setBackgroundDrawable(drawable);
    }

    /* renamed from: h */
    public void m5068h(int i) {
        this.f16831g = i;
        this.f16833i = true;
    }

    @Override // tencent.p457o.ShowableListMenu
    public boolean isShowing() {
        return this.f16850z.isShowing();
    }

    /* renamed from: j */
    public void m5067j(int i) {
        this.f16830f = i;
    }

    /* renamed from: l */
    public int m5066l() {
        if (!this.f16833i) {
            return 0;
        }
        return this.f16831g;
    }

    /* renamed from: n */
    public void mo5065n(ListAdapter listAdapter) {
        DataSetObserver dataSetObserver = this.f16839o;
        if (dataSetObserver == null) {
            this.f16839o = new C4253b();
        } else {
            ListAdapter listAdapter2 = this.f16826b;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.f16826b = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.f16839o);
        }
        DropDownListView uVar = this.f16827c;
        if (uVar != null) {
            uVar.setAdapter(this.f16826b);
        }
    }

    /* renamed from: o */
    public DropDownListView mo5064o(Context context, boolean z) {
        return new DropDownListView(context, z);
    }

    /* renamed from: p */
    public void m5063p(int i) {
        Drawable background = this.f16850z.getBackground();
        if (background != null) {
            background.getPadding(this.f16847w);
            Rect rect = this.f16847w;
            this.f16829e = rect.left + rect.right + i;
            return;
        }
        this.f16829e = i;
    }

    /* renamed from: q */
    public void m5062q(boolean z) {
        this.f16849y = z;
        this.f16850z.setFocusable(z);
    }

    @Override // tencent.p457o.ShowableListMenu
    public void show() {
        int i;
        int i2;
        DropDownListView uVar;
        int i3;
        if (this.f16827c == null) {
            DropDownListView o = mo5064o(this.f16825a, !this.f16849y);
            this.f16827c = o;
            o.setAdapter(this.f16826b);
            this.f16827c.setOnItemClickListener(this.f16841q);
            this.f16827c.setFocusable(true);
            this.f16827c.setFocusableInTouchMode(true);
            this.f16827c.setOnItemSelectedListener(new ListPopupWindow(this));
            this.f16827c.setOnScrollListener(this.f16844t);
            this.f16850z.setContentView(this.f16827c);
        } else {
            ViewGroup viewGroup = (ViewGroup) this.f16850z.getContentView();
        }
        Drawable background = this.f16850z.getBackground();
        int i4 = 0;
        if (background != null) {
            background.getPadding(this.f16847w);
            Rect rect = this.f16847w;
            int i5 = rect.top;
            i = rect.bottom + i5;
            if (!this.f16833i) {
                this.f16831g = -i5;
            }
        } else {
            this.f16847w.setEmpty();
            i = 0;
        }
        int maxAvailableHeight = this.f16850z.getMaxAvailableHeight(this.f16840p, this.f16831g, this.f16850z.getInputMethodMode() == 2);
        if (this.f16828d == -1) {
            i2 = maxAvailableHeight + i;
        } else {
            int i6 = this.f16829e;
            if (i6 == -2) {
                int i7 = this.f16825a.getResources().getDisplayMetrics().widthPixels;
                Rect rect2 = this.f16847w;
                i3 = View.MeasureSpec.makeMeasureSpec(i7 - (rect2.left + rect2.right), Integer.MIN_VALUE);
            } else if (i6 != -1) {
                i3 = View.MeasureSpec.makeMeasureSpec(i6, 1073741824);
            } else {
                int i8 = this.f16825a.getResources().getDisplayMetrics().widthPixels;
                Rect rect3 = this.f16847w;
                i3 = View.MeasureSpec.makeMeasureSpec(i8 - (rect3.left + rect3.right), 1073741824);
            }
            int a = this.f16827c.m5080a(i3, maxAvailableHeight - 0, -1);
            i2 = a + (a > 0 ? this.f16827c.getPaddingBottom() + this.f16827c.getPaddingTop() + i + 0 : 0);
        }
        boolean z = this.f16850z.getInputMethodMode() == 2;
        this.f16850z.setWindowLayoutType(this.f16832h);
        if (this.f16850z.isShowing()) {
            View view = this.f16840p;
            AtomicInteger atomicInteger = ViewCompat.f15283a;
            if (view.isAttachedToWindow()) {
                int i9 = this.f16829e;
                if (i9 == -1) {
                    i9 = -1;
                } else if (i9 == -2) {
                    i9 = this.f16840p.getWidth();
                }
                int i10 = this.f16828d;
                if (i10 == -1) {
                    if (!z) {
                        i2 = -1;
                    }
                    if (z) {
                        this.f16850z.setWidth(this.f16829e == -1 ? -1 : 0);
                        this.f16850z.setHeight(0);
                    } else {
                        PopupWindow popupWindow = this.f16850z;
                        if (this.f16829e == -1) {
                            i4 = -1;
                        }
                        popupWindow.setWidth(i4);
                        this.f16850z.setHeight(-1);
                    }
                } else if (i10 != -2) {
                    i2 = i10;
                }
                this.f16850z.setOutsideTouchable(true);
                this.f16850z.update(this.f16840p, this.f16830f, this.f16831g, i9 < 0 ? -1 : i9, i2 < 0 ? -1 : i2);
                return;
            }
            return;
        }
        int i11 = this.f16829e;
        if (i11 == -1) {
            i11 = -1;
        } else if (i11 == -2) {
            i11 = this.f16840p.getWidth();
        }
        int i12 = this.f16828d;
        if (i12 == -1) {
            i2 = -1;
        } else if (i12 != -2) {
            i2 = i12;
        }
        this.f16850z.setWidth(i11);
        this.f16850z.setHeight(i2);
        if (Build.VERSION.SDK_INT <= 28) {
            Method method = f16823A;
            if (method != null) {
                try {
                    method.invoke(this.f16850z, Boolean.TRUE);
                } catch (Exception unused) {
                    Log.i("ListPopupWindow", "Could not call setClipToScreenEnabled() on PopupWindow. Oh well.");
                }
            }
        } else {
            this.f16850z.setIsClippedToScreen(true);
        }
        this.f16850z.setOutsideTouchable(true);
        this.f16850z.setTouchInterceptor(this.f16843s);
        if (this.f16835k) {
            this.f16850z.setOverlapAnchor(this.f16834j);
        }
        if (Build.VERSION.SDK_INT <= 28) {
            Method method2 = f16824B;
            if (method2 != null) {
                try {
                    method2.invoke(this.f16850z, this.f16848x);
                } catch (Exception e) {
                    Log.e("ListPopupWindow", "Could not invoke setEpicenterBounds on PopupWindow", e);
                }
            }
        } else {
            this.f16850z.setEpicenterBounds(this.f16848x);
        }
        this.f16850z.showAsDropDown(this.f16840p, this.f16830f, this.f16831g, this.f16836l);
        this.f16827c.setSelection(-1);
        if ((!this.f16849y || this.f16827c.isInTouchMode()) && (uVar = this.f16827c) != null) {
            uVar.setListSelectionHidden(true);
            uVar.requestLayout();
        }
        if (!this.f16849y) {
            this.f16846v.post(this.f16845u);
        }
    }
}
