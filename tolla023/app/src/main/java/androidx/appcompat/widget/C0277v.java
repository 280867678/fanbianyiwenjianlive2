package androidx.appcompat.widget;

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
import android.view.ViewParent;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import androidx.appcompat.view.menu.AbstractC0146p;
import androidx.core.widget.C0506h;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import java.lang.reflect.Method;
import p006b.p007a.C0871a;
import p006b.p007a.C0880j;
import p006b.p028g.p038l.C1158w;

/* renamed from: androidx.appcompat.widget.v */
/* loaded from: classes.dex */
public class C0277v implements AbstractC0146p {

    /* renamed from: a */
    private static Method f1280a;

    /* renamed from: b */
    private static Method f1281b;

    /* renamed from: c */
    private static Method f1282c;

    /* renamed from: A */
    private final View$OnTouchListenerC0283f f1283A;

    /* renamed from: B */
    private final C0282e f1284B;

    /* renamed from: C */
    private final RunnableC0280c f1285C;

    /* renamed from: D */
    private Runnable f1286D;

    /* renamed from: G */
    final Handler f1287G;

    /* renamed from: H */
    private final Rect f1288H;

    /* renamed from: I */
    private Rect f1289I;

    /* renamed from: J */
    private boolean f1290J;

    /* renamed from: K */
    PopupWindow f1291K;

    /* renamed from: d */
    private Context f1292d;

    /* renamed from: e */
    private ListAdapter f1293e;

    /* renamed from: f */
    C0269s f1294f;

    /* renamed from: g */
    private int f1295g;

    /* renamed from: h */
    private int f1296h;

    /* renamed from: i */
    private int f1297i;

    /* renamed from: j */
    private int f1298j;

    /* renamed from: k */
    private int f1299k;

    /* renamed from: l */
    private boolean f1300l;

    /* renamed from: m */
    private boolean f1301m;

    /* renamed from: n */
    private boolean f1302n;

    /* renamed from: o */
    private int f1303o;

    /* renamed from: p */
    private boolean f1304p;

    /* renamed from: q */
    private boolean f1305q;

    /* renamed from: r */
    int f1306r;

    /* renamed from: s */
    private View f1307s;

    /* renamed from: t */
    private int f1308t;

    /* renamed from: u */
    private DataSetObserver f1309u;

    /* renamed from: v */
    private View f1310v;

    /* renamed from: w */
    private Drawable f1311w;

    /* renamed from: x */
    private AdapterView.OnItemClickListener f1312x;

    /* renamed from: y */
    private AdapterView.OnItemSelectedListener f1313y;

    /* renamed from: z */
    final RunnableC0284g f1314z;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.appcompat.widget.v$a */
    /* loaded from: classes.dex */
    public class RunnableC0278a implements Runnable {
        RunnableC0278a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            View m26523s = C0277v.this.m26523s();
            if (m26523s == null || m26523s.getWindowToken() == null) {
                return;
            }
            C0277v.this.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.appcompat.widget.v$b */
    /* loaded from: classes.dex */
    public class C0279b implements AdapterView.OnItemSelectedListener {
        C0279b() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
            C0269s c0269s;
            if (i == -1 || (c0269s = C0277v.this.f1294f) == null) {
                return;
            }
            c0269s.setListSelectionHidden(false);
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.appcompat.widget.v$c */
    /* loaded from: classes.dex */
    public class RunnableC0280c implements Runnable {
        RunnableC0280c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C0277v.this.m26525q();
        }
    }

    /* renamed from: androidx.appcompat.widget.v$d */
    /* loaded from: classes.dex */
    private class C0281d extends DataSetObserver {
        C0281d() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            if (C0277v.this.mo26535a()) {
                C0277v.this.show();
            }
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            C0277v.this.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.appcompat.widget.v$e */
    /* loaded from: classes.dex */
    public class C0282e implements AbsListView.OnScrollListener {
        C0282e() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i, int i2, int i3) {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i) {
            if (i != 1 || C0277v.this.m26516z() || C0277v.this.f1291K.getContentView() == null) {
                return;
            }
            C0277v c0277v = C0277v.this;
            c0277v.f1287G.removeCallbacks(c0277v.f1314z);
            C0277v.this.f1314z.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.appcompat.widget.v$f */
    /* loaded from: classes.dex */
    public class View$OnTouchListenerC0283f implements View.OnTouchListener {
        View$OnTouchListenerC0283f() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            PopupWindow popupWindow;
            int action = motionEvent.getAction();
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            if (action == 0 && (popupWindow = C0277v.this.f1291K) != null && popupWindow.isShowing() && x >= 0 && x < C0277v.this.f1291K.getWidth() && y >= 0 && y < C0277v.this.f1291K.getHeight()) {
                C0277v c0277v = C0277v.this;
                c0277v.f1287G.postDelayed(c0277v.f1314z, 250L);
                return false;
            } else if (action != 1) {
                return false;
            } else {
                C0277v c0277v2 = C0277v.this;
                c0277v2.f1287G.removeCallbacks(c0277v2.f1314z);
                return false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.appcompat.widget.v$g */
    /* loaded from: classes.dex */
    public class RunnableC0284g implements Runnable {
        RunnableC0284g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C0269s c0269s = C0277v.this.f1294f;
            if (c0269s == null || !C1158w.m22612R(c0269s) || C0277v.this.f1294f.getCount() <= C0277v.this.f1294f.getChildCount()) {
                return;
            }
            int childCount = C0277v.this.f1294f.getChildCount();
            C0277v c0277v = C0277v.this;
            if (childCount > c0277v.f1306r) {
                return;
            }
            c0277v.f1291K.setInputMethodMode(2);
            C0277v.this.show();
        }
    }

    static {
        if (Build.VERSION.SDK_INT <= 28) {
            try {
                f1280a = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", Boolean.TYPE);
            } catch (NoSuchMethodException unused) {
                Log.i("ListPopupWindow", "Could not find method setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
            try {
                f1282c = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
            } catch (NoSuchMethodException unused2) {
                Log.i("ListPopupWindow", "Could not find method setEpicenterBounds(Rect) on PopupWindow. Oh well.");
            }
        }
        if (Build.VERSION.SDK_INT <= 23) {
            try {
                f1281b = PopupWindow.class.getDeclaredMethod("getMaxAvailableHeight", View.class, Integer.TYPE, Boolean.TYPE);
            } catch (NoSuchMethodException unused3) {
                Log.i("ListPopupWindow", "Could not find method getMaxAvailableHeight(View, int, boolean) on PopupWindow. Oh well.");
            }
        }
    }

    public C0277v(Context context) {
        this(context, null, C0871a.f4205F);
    }

    public C0277v(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public C0277v(Context context, AttributeSet attributeSet, int i, int i2) {
        this.f1295g = -2;
        this.f1296h = -2;
        this.f1299k = 1002;
        this.f1303o = 0;
        this.f1304p = false;
        this.f1305q = false;
        this.f1306r = SubsamplingScaleImageView.TILE_SIZE_AUTO;
        this.f1308t = 0;
        this.f1314z = new RunnableC0284g();
        this.f1283A = new View$OnTouchListenerC0283f();
        this.f1284B = new C0282e();
        this.f1285C = new RunnableC0280c();
        this.f1288H = new Rect();
        this.f1292d = context;
        this.f1287G = new Handler(context.getMainLooper());
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0880j.f4611q1, i, i2);
        this.f1297i = obtainStyledAttributes.getDimensionPixelOffset(C0880j.f4616r1, 0);
        int dimensionPixelOffset = obtainStyledAttributes.getDimensionPixelOffset(C0880j.f4621s1, 0);
        this.f1298j = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.f1300l = true;
        }
        obtainStyledAttributes.recycle();
        C0249j c0249j = new C0249j(context, attributeSet, i, i2);
        this.f1291K = c0249j;
        c0249j.setInputMethodMode(1);
    }

    /* renamed from: B */
    private void m26550B() {
        View view = this.f1307s;
        if (view != null) {
            ViewParent parent = view.getParent();
            if (!(parent instanceof ViewGroup)) {
                return;
            }
            ((ViewGroup) parent).removeView(this.f1307s);
        }
    }

    /* renamed from: M */
    private void m26539M(boolean z) {
        if (Build.VERSION.SDK_INT > 28) {
            this.f1291K.setIsClippedToScreen(z);
            return;
        }
        Method method = f1280a;
        if (method == null) {
            return;
        }
        try {
            method.invoke(this.f1291K, Boolean.valueOf(z));
        } catch (Exception unused) {
            Log.i("ListPopupWindow", "Could not call setClipToScreenEnabled() on PopupWindow. Oh well.");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0151  */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int m26526p() {
        int i;
        int i2;
        int makeMeasureSpec;
        int mo26572d;
        int i3;
        int i4 = Integer.MIN_VALUE;
        boolean z = true;
        if (this.f1294f == null) {
            Context context = this.f1292d;
            this.f1286D = new RunnableC0278a();
            C0269s mo26524r = mo26524r(context, !this.f1290J);
            this.f1294f = mo26524r;
            Drawable drawable = this.f1311w;
            if (drawable != null) {
                mo26524r.setSelector(drawable);
            }
            this.f1294f.setAdapter(this.f1293e);
            this.f1294f.setOnItemClickListener(this.f1312x);
            this.f1294f.setFocusable(true);
            this.f1294f.setFocusableInTouchMode(true);
            this.f1294f.setOnItemSelectedListener(new C0279b());
            this.f1294f.setOnScrollListener(this.f1284B);
            AdapterView.OnItemSelectedListener onItemSelectedListener = this.f1313y;
            if (onItemSelectedListener != null) {
                this.f1294f.setOnItemSelectedListener(onItemSelectedListener);
            }
            C0269s c0269s = this.f1294f;
            View view = this.f1307s;
            if (view != null) {
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0, 1.0f);
                int i5 = this.f1308t;
                if (i5 == 0) {
                    linearLayout.addView(view);
                    linearLayout.addView(c0269s, layoutParams);
                } else if (i5 != 1) {
                    Log.e("ListPopupWindow", "Invalid hint position " + this.f1308t);
                } else {
                    linearLayout.addView(c0269s, layoutParams);
                    linearLayout.addView(view);
                }
                int i6 = this.f1296h;
                if (i6 >= 0) {
                    i3 = Integer.MIN_VALUE;
                } else {
                    i6 = 0;
                    i3 = 0;
                }
                view.measure(View.MeasureSpec.makeMeasureSpec(i6, i3), 0);
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) view.getLayoutParams();
                i = view.getMeasuredHeight() + layoutParams2.topMargin + layoutParams2.bottomMargin;
                c0269s = linearLayout;
            } else {
                i = 0;
            }
            this.f1291K.setContentView(c0269s);
        } else {
            ViewGroup viewGroup = (ViewGroup) this.f1291K.getContentView();
            View view2 = this.f1307s;
            if (view2 != null) {
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) view2.getLayoutParams();
                i = view2.getMeasuredHeight() + layoutParams3.topMargin + layoutParams3.bottomMargin;
            } else {
                i = 0;
            }
        }
        Drawable background = this.f1291K.getBackground();
        if (background != null) {
            background.getPadding(this.f1288H);
            Rect rect = this.f1288H;
            int i7 = rect.top;
            i2 = rect.bottom + i7;
            if (!this.f1300l) {
                this.f1298j = -i7;
            }
        } else {
            this.f1288H.setEmpty();
            i2 = 0;
        }
        if (this.f1291K.getInputMethodMode() != 2) {
            z = false;
        }
        int m26522t = m26522t(m26523s(), this.f1298j, z);
        if (this.f1304p || this.f1295g == -1) {
            return m26522t + i2;
        }
        int i8 = this.f1296h;
        if (i8 != -2) {
            i4 = 1073741824;
            if (i8 != -1) {
                makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i8, 1073741824);
                mo26572d = this.f1294f.mo26572d(makeMeasureSpec, 0, -1, m26522t - i, -1);
                if (mo26572d > 0) {
                    i += i2 + this.f1294f.getPaddingTop() + this.f1294f.getPaddingBottom();
                }
                return mo26572d + i;
            }
        }
        int i9 = this.f1292d.getResources().getDisplayMetrics().widthPixels;
        Rect rect2 = this.f1288H;
        makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i9 - (rect2.left + rect2.right), i4);
        mo26572d = this.f1294f.mo26572d(makeMeasureSpec, 0, -1, m26522t - i, -1);
        if (mo26572d > 0) {
        }
        return mo26572d + i;
    }

    /* renamed from: t */
    private int m26522t(View view, int i, boolean z) {
        if (Build.VERSION.SDK_INT <= 23) {
            Method method = f1281b;
            if (method != null) {
                try {
                    return ((Integer) method.invoke(this.f1291K, view, Integer.valueOf(i), Boolean.valueOf(z))).intValue();
                } catch (Exception unused) {
                    Log.i("ListPopupWindow", "Could not call getMaxAvailableHeightMethod(View, int, boolean) on PopupWindow. Using the public version.");
                }
            }
            return this.f1291K.getMaxAvailableHeight(view, i);
        }
        return this.f1291K.getMaxAvailableHeight(view, i, z);
    }

    /* renamed from: A */
    public boolean m26551A() {
        return this.f1290J;
    }

    /* renamed from: C */
    public void m26549C(View view) {
        this.f1310v = view;
    }

    /* renamed from: D */
    public void m26548D(int i) {
        this.f1291K.setAnimationStyle(i);
    }

    /* renamed from: E */
    public void m26547E(int i) {
        Drawable background = this.f1291K.getBackground();
        if (background == null) {
            m26536P(i);
            return;
        }
        background.getPadding(this.f1288H);
        Rect rect = this.f1288H;
        this.f1296h = rect.left + rect.right + i;
    }

    /* renamed from: F */
    public void m26546F(int i) {
        this.f1303o = i;
    }

    /* renamed from: G */
    public void m26545G(Rect rect) {
        this.f1289I = rect != null ? new Rect(rect) : null;
    }

    /* renamed from: H */
    public void m26544H(int i) {
        this.f1291K.setInputMethodMode(i);
    }

    /* renamed from: I */
    public void m26543I(boolean z) {
        this.f1290J = z;
        this.f1291K.setFocusable(z);
    }

    /* renamed from: J */
    public void m26542J(PopupWindow.OnDismissListener onDismissListener) {
        this.f1291K.setOnDismissListener(onDismissListener);
    }

    /* renamed from: K */
    public void m26541K(AdapterView.OnItemClickListener onItemClickListener) {
        this.f1312x = onItemClickListener;
    }

    /* renamed from: L */
    public void m26540L(boolean z) {
        this.f1302n = true;
        this.f1301m = z;
    }

    /* renamed from: N */
    public void m26538N(int i) {
        this.f1308t = i;
    }

    /* renamed from: O */
    public void m26537O(int i) {
        C0269s c0269s = this.f1294f;
        if (!mo26535a() || c0269s == null) {
            return;
        }
        c0269s.setListSelectionHidden(false);
        c0269s.setSelection(i);
        if (c0269s.getChoiceMode() == 0) {
            return;
        }
        c0269s.setItemChecked(i, true);
    }

    /* renamed from: P */
    public void m26536P(int i) {
        this.f1296h = i;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0146p
    /* renamed from: a */
    public boolean mo26535a() {
        return this.f1291K.isShowing();
    }

    /* renamed from: b */
    public void m26534b(Drawable drawable) {
        this.f1291K.setBackgroundDrawable(drawable);
    }

    /* renamed from: c */
    public int m26533c() {
        return this.f1297i;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0146p
    public void dismiss() {
        this.f1291K.dismiss();
        m26550B();
        this.f1291K.setContentView(null);
        this.f1294f = null;
        this.f1287G.removeCallbacks(this.f1314z);
    }

    /* renamed from: e */
    public void m26532e(int i) {
        this.f1297i = i;
    }

    /* renamed from: h */
    public Drawable m26531h() {
        return this.f1291K.getBackground();
    }

    /* renamed from: j */
    public void m26530j(int i) {
        this.f1298j = i;
        this.f1300l = true;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0146p
    /* renamed from: k */
    public ListView mo26529k() {
        return this.f1294f;
    }

    /* renamed from: n */
    public int m26528n() {
        if (!this.f1300l) {
            return 0;
        }
        return this.f1298j;
    }

    /* renamed from: o */
    public void mo26527o(ListAdapter listAdapter) {
        DataSetObserver dataSetObserver = this.f1309u;
        if (dataSetObserver == null) {
            this.f1309u = new C0281d();
        } else {
            ListAdapter listAdapter2 = this.f1293e;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.f1293e = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.f1309u);
        }
        C0269s c0269s = this.f1294f;
        if (c0269s != null) {
            c0269s.setAdapter(this.f1293e);
        }
    }

    /* renamed from: q */
    public void m26525q() {
        C0269s c0269s = this.f1294f;
        if (c0269s != null) {
            c0269s.setListSelectionHidden(true);
            c0269s.requestLayout();
        }
    }

    /* renamed from: r */
    C0269s mo26524r(Context context, boolean z) {
        return new C0269s(context, z);
    }

    /* renamed from: s */
    public View m26523s() {
        return this.f1310v;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0146p
    public void show() {
        int m26526p = m26526p();
        boolean m26516z = m26516z();
        C0506h.m25475b(this.f1291K, this.f1299k);
        boolean z = true;
        if (this.f1291K.isShowing()) {
            if (!C1158w.m22612R(m26523s())) {
                return;
            }
            int i = this.f1296h;
            if (i == -1) {
                i = -1;
            } else if (i == -2) {
                i = m26523s().getWidth();
            }
            int i2 = this.f1295g;
            if (i2 == -1) {
                if (!m26516z) {
                    m26526p = -1;
                }
                if (m26516z) {
                    this.f1291K.setWidth(this.f1296h == -1 ? -1 : 0);
                    this.f1291K.setHeight(0);
                } else {
                    this.f1291K.setWidth(this.f1296h == -1 ? -1 : 0);
                    this.f1291K.setHeight(-1);
                }
            } else if (i2 != -2) {
                m26526p = i2;
            }
            PopupWindow popupWindow = this.f1291K;
            if (this.f1305q || this.f1304p) {
                z = false;
            }
            popupWindow.setOutsideTouchable(z);
            this.f1291K.update(m26523s(), this.f1297i, this.f1298j, i < 0 ? -1 : i, m26526p < 0 ? -1 : m26526p);
            return;
        }
        int i3 = this.f1296h;
        if (i3 == -1) {
            i3 = -1;
        } else if (i3 == -2) {
            i3 = m26523s().getWidth();
        }
        int i4 = this.f1295g;
        if (i4 == -1) {
            m26526p = -1;
        } else if (i4 != -2) {
            m26526p = i4;
        }
        this.f1291K.setWidth(i3);
        this.f1291K.setHeight(m26526p);
        m26539M(true);
        this.f1291K.setOutsideTouchable(!this.f1305q && !this.f1304p);
        this.f1291K.setTouchInterceptor(this.f1283A);
        if (this.f1302n) {
            C0506h.m25476a(this.f1291K, this.f1301m);
        }
        if (Build.VERSION.SDK_INT <= 28) {
            Method method = f1282c;
            if (method != null) {
                try {
                    method.invoke(this.f1291K, this.f1289I);
                } catch (Exception e) {
                    Log.e("ListPopupWindow", "Could not invoke setEpicenterBounds on PopupWindow", e);
                }
            }
        } else {
            this.f1291K.setEpicenterBounds(this.f1289I);
        }
        C0506h.m25474c(this.f1291K, m26523s(), this.f1297i, this.f1298j, this.f1303o);
        this.f1294f.setSelection(-1);
        if (!this.f1290J || this.f1294f.isInTouchMode()) {
            m26525q();
        }
        if (this.f1290J) {
            return;
        }
        this.f1287G.post(this.f1285C);
    }

    /* renamed from: u */
    public Object m26521u() {
        if (!mo26535a()) {
            return null;
        }
        return this.f1294f.getSelectedItem();
    }

    /* renamed from: v */
    public long m26520v() {
        if (!mo26535a()) {
            return Long.MIN_VALUE;
        }
        return this.f1294f.getSelectedItemId();
    }

    /* renamed from: w */
    public int m26519w() {
        if (!mo26535a()) {
            return -1;
        }
        return this.f1294f.getSelectedItemPosition();
    }

    /* renamed from: x */
    public View m26518x() {
        if (!mo26535a()) {
            return null;
        }
        return this.f1294f.getSelectedView();
    }

    /* renamed from: y */
    public int m26517y() {
        return this.f1296h;
    }

    /* renamed from: z */
    public boolean m26516z() {
        return this.f1291K.getInputMethodMode() == 2;
    }
}
