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
import androidx.appcompat.view.menu.AbstractC0136p;
import androidx.core.widget.C0495h;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import java.lang.reflect.Method;
import p006b.p007a.C0845a;
import p006b.p007a.C0854j;
import p006b.p028g.p038l.C1132w;

/* renamed from: androidx.appcompat.widget.v */
/* loaded from: classes.dex */
public class C0266v implements AbstractC0136p {

    /* renamed from: a */
    private static Method f1280a;

    /* renamed from: b */
    private static Method f1281b;

    /* renamed from: c */
    private static Method f1282c;

    /* renamed from: A */
    private final View$OnTouchListenerC0272f f1283A;

    /* renamed from: B */
    private final C0271e f1284B;

    /* renamed from: C */
    private final RunnableC0269c f1285C;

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
    C0258s f1294f;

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
    final RunnableC0273g f1314z;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.appcompat.widget.v$a */
    /* loaded from: classes.dex */
    public class RunnableC0267a implements Runnable {
        RunnableC0267a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            View mo1872s = C0266v.this.mo1872s();
            if (mo1872s == null || mo1872s.getWindowToken() == null) {
                return;
            }
            C0266v.this.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.appcompat.widget.v$b */
    /* loaded from: classes.dex */
    public class C0268b implements AdapterView.OnItemSelectedListener {
        C0268b() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
            C0258s c0258s;
            if (i == -1 || (c0258s = C0266v.this.f1294f) == null) {
                return;
            }
            c0258s.setListSelectionHidden(false);
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.appcompat.widget.v$c */
    /* loaded from: classes.dex */
    public class RunnableC0269c implements Runnable {
        RunnableC0269c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C0266v.this.mo1871q();
        }
    }

    /* renamed from: androidx.appcompat.widget.v$d */
    /* loaded from: classes.dex */
    private class C0270d extends DataSetObserver {
        C0270d() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            if (C0266v.this.mo558a()) {
                C0266v.this.show();
            }
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            C0266v.this.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.appcompat.widget.v$e */
    /* loaded from: classes.dex */
    public class C0271e implements AbsListView.OnScrollListener {
        C0271e() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i, int i2, int i3) {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i) {
            if (i != 1 || C0266v.this.mo1878z() || C0266v.this.f1291K.getContentView() == null) {
                return;
            }
            C0266v c0266v = C0266v.this;
            c0266v.f1287G.removeCallbacks(c0266v.f1314z);
            C0266v.this.f1314z.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.appcompat.widget.v$f */
    /* loaded from: classes.dex */
    public class View$OnTouchListenerC0272f implements View.OnTouchListener {
        View$OnTouchListenerC0272f() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            PopupWindow popupWindow;
            int action = motionEvent.getAction();
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            if (action == 0 && (popupWindow = C0266v.this.f1291K) != null && popupWindow.isShowing() && x >= 0 && x < C0266v.this.f1291K.getWidth() && y >= 0 && y < C0266v.this.f1291K.getHeight()) {
                C0266v c0266v = C0266v.this;
                c0266v.f1287G.postDelayed(c0266v.f1314z, 250L);
                return false;
            } else if (action != 1) {
                return false;
            } else {
                C0266v c0266v2 = C0266v.this;
                c0266v2.f1287G.removeCallbacks(c0266v2.f1314z);
                return false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.appcompat.widget.v$g */
    /* loaded from: classes.dex */
    public class RunnableC0273g implements Runnable {
        RunnableC0273g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C0258s c0258s = C0266v.this.f1294f;
            if (c0258s == null || !C1132w.m6281R(c0258s) || C0266v.this.f1294f.getCount() <= C0266v.this.f1294f.getChildCount()) {
                return;
            }
            int childCount = C0266v.this.f1294f.getChildCount();
            C0266v c0266v = C0266v.this;
            if (childCount > c0266v.f1306r) {
                return;
            }
            c0266v.f1291K.setInputMethodMode(2);
            C0266v.this.show();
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

    public C0266v(Context context) {
        this(context, null, C0845a.f4214F);
    }

    public C0266v(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public C0266v(Context context, AttributeSet attributeSet, int i, int i2) {
        this.f1295g = -2;
        this.f1296h = -2;
        this.f1299k = 1002;
        this.f1303o = 0;
        this.f1304p = false;
        this.f1305q = false;
        this.f1306r = SubsamplingScaleImageView.TILE_SIZE_AUTO;
        this.f1308t = 0;
        this.f1314z = new RunnableC0273g();
        this.f1283A = new View$OnTouchListenerC0272f();
        this.f1284B = new C0271e();
        this.f1285C = new RunnableC0269c();
        this.f1288H = new Rect();
        this.f1292d = context;
        this.f1287G = new Handler(context.getMainLooper());
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0854j.f4620q1, i, i2);
        this.f1297i = obtainStyledAttributes.getDimensionPixelOffset(C0854j.f4625r1, 0);
        int dimensionPixelOffset = obtainStyledAttributes.getDimensionPixelOffset(C0854j.f4630s1, 0);
        this.f1298j = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.f1300l = true;
        }
        obtainStyledAttributes.recycle();
        C0238j c0238j = new C0238j(context, attributeSet, i, i2);
        this.f1291K = c0238j;
        c0238j.setInputMethodMode(1);
    }

    /* renamed from: B */
    private void m1429B() {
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
    private void m1430M(boolean z) {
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
    private int m1431p() {
        int i;
        int i2;
        int makeMeasureSpec;
        int mo1322d;
        int i3;
        int i4 = Integer.MIN_VALUE;
        boolean z = true;
        if (this.f1294f == null) {
            Context context = this.f1292d;
            this.f1286D = new RunnableC0267a();
            C0258s mo1321r = mo1321r(context, !this.f1290J);
            this.f1294f = mo1321r;
            Drawable drawable = this.f1311w;
            if (drawable != null) {
                mo1321r.setSelector(drawable);
            }
            this.f1294f.setAdapter(this.f1293e);
            this.f1294f.setOnItemClickListener(this.f1312x);
            this.f1294f.setFocusable(true);
            this.f1294f.setFocusableInTouchMode(true);
            this.f1294f.setOnItemSelectedListener(new C0268b());
            this.f1294f.setOnScrollListener(this.f1284B);
            AdapterView.OnItemSelectedListener onItemSelectedListener = this.f1313y;
            if (onItemSelectedListener != null) {
                this.f1294f.setOnItemSelectedListener(onItemSelectedListener);
            }
            C0258s c0258s = this.f1294f;
            View view = this.f1307s;
            if (view != null) {
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0, 1.0f);
                int i5 = this.f1308t;
                if (i5 == 0) {
                    linearLayout.addView(view);
                    linearLayout.addView(c0258s, layoutParams);
                } else if (i5 != 1) {
                    Log.e("ListPopupWindow", "Invalid hint position " + this.f1308t);
                } else {
                    linearLayout.addView(c0258s, layoutParams);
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
                c0258s = linearLayout;
            } else {
                i = 0;
            }
            this.f1291K.setContentView(c0258s);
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
        int m1432t = m1432t(mo1872s(), this.f1298j, z);
        if (this.f1304p || this.f1295g == -1) {
            return m1432t + i2;
        }
        int i8 = this.f1296h;
        if (i8 != -2) {
            i4 = 1073741824;
            if (i8 != -1) {
                makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i8, 1073741824);
                mo1322d = this.f1294f.mo1322d(makeMeasureSpec, 0, -1, m1432t - i, -1);
                if (mo1322d > 0) {
                    i += i2 + this.f1294f.getPaddingTop() + this.f1294f.getPaddingBottom();
                }
                return mo1322d + i;
            }
        }
        int i9 = this.f1292d.getResources().getDisplayMetrics().widthPixels;
        Rect rect2 = this.f1288H;
        makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i9 - (rect2.left + rect2.right), i4);
        mo1322d = this.f1294f.mo1322d(makeMeasureSpec, 0, -1, m1432t - i, -1);
        if (mo1322d > 0) {
        }
        return mo1322d + i;
    }

    /* renamed from: t */
    private int m1432t(View view, int i, boolean z) {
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
    public boolean mo1851A() {
        return this.f1290J;
    }

    /* renamed from: C */
    public void mo1852C(View view) {
        this.f1310v = view;
    }

    /* renamed from: D */
    public void mo1853D(int i) {
        this.f1291K.setAnimationStyle(i);
    }

    /* renamed from: E */
    public void mo1854E(int i) {
        Drawable background = this.f1291K.getBackground();
        if (background == null) {
            mo1864P(i);
            return;
        }
        background.getPadding(this.f1288H);
        Rect rect = this.f1288H;
        this.f1296h = rect.left + rect.right + i;
    }

    /* renamed from: F */
    public void mo1855F(int i) {
        this.f1303o = i;
    }

    /* renamed from: G */
    public void mo1856G(Rect rect) {
        this.f1289I = rect != null ? new Rect(rect) : null;
    }

    /* renamed from: H */
    public void mo1857H(int i) {
        this.f1291K.setInputMethodMode(i);
    }

    /* renamed from: I */
    public void mo1858I(boolean z) {
        this.f1290J = z;
        this.f1291K.setFocusable(z);
    }

    /* renamed from: J */
    public void mo1859J(PopupWindow.OnDismissListener onDismissListener) {
        this.f1291K.setOnDismissListener(onDismissListener);
    }

    /* renamed from: K */
    public void mo1860K(AdapterView.OnItemClickListener onItemClickListener) {
        this.f1312x = onItemClickListener;
    }

    /* renamed from: L */
    public void mo1861L(boolean z) {
        this.f1302n = true;
        this.f1301m = z;
    }

    /* renamed from: N */
    public void mo1862N(int i) {
        this.f1308t = i;
    }

    /* renamed from: O */
    public void mo1863O(int i) {
        C0258s c0258s = this.f1294f;
        if (!mo558a() || c0258s == null) {
            return;
        }
        c0258s.setListSelectionHidden(false);
        c0258s.setSelection(i);
        if (c0258s.getChoiceMode() == 0) {
            return;
        }
        c0258s.setItemChecked(i, true);
    }

    /* renamed from: P */
    public void mo1864P(int i) {
        this.f1296h = i;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0136p
    /* renamed from: a */
    public boolean mo558a() {
        return this.f1291K.isShowing();
    }

    /* renamed from: b */
    public void mo1865b(Drawable drawable) {
        this.f1291K.setBackgroundDrawable(drawable);
    }

    /* renamed from: c */
    public int mo1866c() {
        return this.f1297i;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0136p
    public void dismiss() {
        this.f1291K.dismiss();
        m1429B();
        this.f1291K.setContentView(null);
        this.f1294f = null;
        this.f1287G.removeCallbacks(this.f1314z);
    }

    /* renamed from: e */
    public void mo1867e(int i) {
        this.f1297i = i;
    }

    /* renamed from: h */
    public Drawable mo1868h() {
        return this.f1291K.getBackground();
    }

    /* renamed from: j */
    public void mo1869j(int i) {
        this.f1298j = i;
        this.f1300l = true;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0136p
    /* renamed from: k */
    public ListView mo562k() {
        return this.f1294f;
    }

    /* renamed from: n */
    public int mo1870n() {
        if (!this.f1300l) {
            return 0;
        }
        return this.f1298j;
    }

    /* renamed from: o */
    public void mo1195o(ListAdapter listAdapter) {
        DataSetObserver dataSetObserver = this.f1309u;
        if (dataSetObserver == null) {
            this.f1309u = new C0270d();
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
        C0258s c0258s = this.f1294f;
        if (c0258s != null) {
            c0258s.setAdapter(this.f1293e);
        }
    }

    /* renamed from: q */
    public void mo1871q() {
        C0258s c0258s = this.f1294f;
        if (c0258s != null) {
            c0258s.setListSelectionHidden(true);
            c0258s.requestLayout();
        }
    }

    /* renamed from: r */
    C0258s mo1321r(Context context, boolean z) {
        return new C0258s(context, z);
    }

    /* renamed from: s */
    public View mo1872s() {
        return this.f1310v;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0136p
    public void show() {
        int m1431p = m1431p();
        boolean mo1878z = mo1878z();
        C0495h.m2690b(this.f1291K, this.f1299k);
        boolean z = true;
        if (this.f1291K.isShowing()) {
            if (!C1132w.m6281R(mo1872s())) {
                return;
            }
            int i = this.f1296h;
            if (i == -1) {
                i = -1;
            } else if (i == -2) {
                i = mo1872s().getWidth();
            }
            int i2 = this.f1295g;
            if (i2 == -1) {
                if (!mo1878z) {
                    m1431p = -1;
                }
                if (mo1878z) {
                    this.f1291K.setWidth(this.f1296h == -1 ? -1 : 0);
                    this.f1291K.setHeight(0);
                } else {
                    this.f1291K.setWidth(this.f1296h == -1 ? -1 : 0);
                    this.f1291K.setHeight(-1);
                }
            } else if (i2 != -2) {
                m1431p = i2;
            }
            PopupWindow popupWindow = this.f1291K;
            if (this.f1305q || this.f1304p) {
                z = false;
            }
            popupWindow.setOutsideTouchable(z);
            this.f1291K.update(mo1872s(), this.f1297i, this.f1298j, i < 0 ? -1 : i, m1431p < 0 ? -1 : m1431p);
            return;
        }
        int i3 = this.f1296h;
        if (i3 == -1) {
            i3 = -1;
        } else if (i3 == -2) {
            i3 = mo1872s().getWidth();
        }
        int i4 = this.f1295g;
        if (i4 == -1) {
            m1431p = -1;
        } else if (i4 != -2) {
            m1431p = i4;
        }
        this.f1291K.setWidth(i3);
        this.f1291K.setHeight(m1431p);
        m1430M(true);
        this.f1291K.setOutsideTouchable(!this.f1305q && !this.f1304p);
        this.f1291K.setTouchInterceptor(this.f1283A);
        if (this.f1302n) {
            C0495h.m2689a(this.f1291K, this.f1301m);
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
        C0495h.m2691c(this.f1291K, mo1872s(), this.f1297i, this.f1298j, this.f1303o);
        this.f1294f.setSelection(-1);
        if (!this.f1290J || this.f1294f.isInTouchMode()) {
            mo1871q();
        }
        if (this.f1290J) {
            return;
        }
        this.f1287G.post(this.f1285C);
    }

    /* renamed from: u */
    public Object mo1873u() {
        if (!mo558a()) {
            return null;
        }
        return this.f1294f.getSelectedItem();
    }

    /* renamed from: v */
    public long mo1874v() {
        if (!mo558a()) {
            return Long.MIN_VALUE;
        }
        return this.f1294f.getSelectedItemId();
    }

    /* renamed from: w */
    public int mo1875w() {
        if (!mo558a()) {
            return -1;
        }
        return this.f1294f.getSelectedItemPosition();
    }

    /* renamed from: x */
    public View mo1876x() {
        if (!mo558a()) {
            return null;
        }
        return this.f1294f.getSelectedView();
    }

    /* renamed from: y */
    public int mo1877y() {
        return this.f1296h;
    }

    /* renamed from: z */
    public boolean mo1878z() {
        return this.f1291K.getInputMethodMode() == 2;
    }
}
