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
import android.view.KeyEvent;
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
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleRes;
import androidx.appcompat.R;
import androidx.appcompat.view.menu.p;
import androidx.core.view.ViewCompat;
import androidx.core.widget.j;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public class ListPopupWindow implements p {
    private static final String U0 = "ListPopupWindow";
    private static final boolean V0 = false;
    static final int W0 = 250;
    private static Method X0 = null;
    private static Method Y0 = null;
    private static Method Z0 = null;
    public static final int a1 = 0;
    public static final int b1 = 1;
    public static final int c1 = -1;
    public static final int d1 = -2;
    public static final int e1 = 0;
    public static final int f1 = 1;
    public static final int g1 = 2;
    private boolean A0;
    private boolean B0;
    int C0;
    private View D0;
    private int E0;
    private DataSetObserver F0;
    private View G0;
    private Drawable H0;
    private AdapterView.OnItemClickListener I0;
    private AdapterView.OnItemSelectedListener J0;
    final h K0;
    private final g L0;
    private final f M0;
    private final d N0;
    private Runnable O0;
    final Handler P0;
    private final Rect Q0;
    private Rect R0;
    private boolean S0;
    PopupWindow T0;
    private Context o0;
    private ListAdapter p0;
    q q0;
    private int r0;
    private int s0;
    private int t0;
    private int u0;
    private int v0;
    private boolean w0;
    private boolean x0;
    private boolean y0;
    private int z0;

    /* loaded from: classes.dex */
    class a extends s {
        a(View view) {
            super(view);
        }

        @Override // androidx.appcompat.widget.s
        public ListPopupWindow a() {
            return ListPopupWindow.this;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            View j = ListPopupWindow.this.j();
            if (j != null && j.getWindowToken() != null) {
                ListPopupWindow.this.b();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class c implements AdapterView.OnItemSelectedListener {
        c() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
            q qVar;
            if (i != -1 && (qVar = ListPopupWindow.this.q0) != null) {
                qVar.setListSelectionHidden(false);
            }
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ListPopupWindow.this.i();
        }
    }

    /* loaded from: classes.dex */
    private class e extends DataSetObserver {
        e() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            if (ListPopupWindow.this.e()) {
                ListPopupWindow.this.b();
            }
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            ListPopupWindow.this.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class f implements AbsListView.OnScrollListener {
        f() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i, int i2, int i3) {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i) {
            if (i == 1 && !ListPopupWindow.this.w() && ListPopupWindow.this.T0.getContentView() != null) {
                ListPopupWindow listPopupWindow = ListPopupWindow.this;
                listPopupWindow.P0.removeCallbacks(listPopupWindow.K0);
                ListPopupWindow.this.K0.run();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class g implements View.OnTouchListener {
        g() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            PopupWindow popupWindow;
            int action = motionEvent.getAction();
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            if (action == 0 && (popupWindow = ListPopupWindow.this.T0) != null && popupWindow.isShowing() && x >= 0 && x < ListPopupWindow.this.T0.getWidth() && y >= 0 && y < ListPopupWindow.this.T0.getHeight()) {
                ListPopupWindow listPopupWindow = ListPopupWindow.this;
                listPopupWindow.P0.postDelayed(listPopupWindow.K0, 250L);
                return false;
            } else if (action != 1) {
                return false;
            } else {
                ListPopupWindow listPopupWindow2 = ListPopupWindow.this;
                listPopupWindow2.P0.removeCallbacks(listPopupWindow2.K0);
                return false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class h implements Runnable {
        h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            q qVar = ListPopupWindow.this.q0;
            if (qVar != null && ViewCompat.k0(qVar) && ListPopupWindow.this.q0.getCount() > ListPopupWindow.this.q0.getChildCount()) {
                int childCount = ListPopupWindow.this.q0.getChildCount();
                ListPopupWindow listPopupWindow = ListPopupWindow.this;
                if (childCount <= listPopupWindow.C0) {
                    listPopupWindow.T0.setInputMethodMode(2);
                    ListPopupWindow.this.b();
                }
            }
        }
    }

    static {
        if (Build.VERSION.SDK_INT <= 28) {
            try {
                X0 = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", Boolean.TYPE);
            } catch (NoSuchMethodException unused) {
                Log.i(U0, "Could not find method setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
            try {
                Z0 = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
            } catch (NoSuchMethodException unused2) {
                Log.i(U0, "Could not find method setEpicenterBounds(Rect) on PopupWindow. Oh well.");
            }
        }
        if (Build.VERSION.SDK_INT <= 23) {
            try {
                Y0 = PopupWindow.class.getDeclaredMethod("getMaxAvailableHeight", View.class, Integer.TYPE, Boolean.TYPE);
            } catch (NoSuchMethodException unused3) {
                Log.i(U0, "Could not find method getMaxAvailableHeight(View, int, boolean) on PopupWindow. Oh well.");
            }
        }
    }

    public ListPopupWindow(@NonNull Context context) {
        this(context, null, R.attr.listPopupWindowStyle);
    }

    private void A() {
        View view = this.D0;
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.D0);
            }
        }
    }

    private static boolean p(int i) {
        return i == 66 || i == 23;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private int z() {
        int i;
        int i2;
        int makeMeasureSpec;
        int i3;
        boolean z = true;
        if (this.q0 == null) {
            Context context = this.o0;
            this.O0 = new b();
            this.q0 = a(context, !this.S0);
            Drawable drawable = this.H0;
            if (drawable != null) {
                this.q0.setSelector(drawable);
            }
            this.q0.setAdapter(this.p0);
            this.q0.setOnItemClickListener(this.I0);
            this.q0.setFocusable(true);
            this.q0.setFocusableInTouchMode(true);
            this.q0.setOnItemSelectedListener(new c());
            this.q0.setOnScrollListener(this.M0);
            AdapterView.OnItemSelectedListener onItemSelectedListener = this.J0;
            if (onItemSelectedListener != null) {
                this.q0.setOnItemSelectedListener(onItemSelectedListener);
            }
            q qVar = this.q0;
            View view = this.D0;
            if (view != null) {
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0, 1.0f);
                int i4 = this.E0;
                if (i4 == 0) {
                    linearLayout.addView(view);
                    linearLayout.addView(qVar, layoutParams);
                } else if (i4 != 1) {
                    Log.e(U0, "Invalid hint position " + this.E0);
                } else {
                    linearLayout.addView(qVar, layoutParams);
                    linearLayout.addView(view);
                }
                int i5 = this.s0;
                if (i5 >= 0) {
                    i3 = Integer.MIN_VALUE;
                } else {
                    i5 = 0;
                    i3 = 0;
                }
                view.measure(View.MeasureSpec.makeMeasureSpec(i5, i3), 0);
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) view.getLayoutParams();
                i = view.getMeasuredHeight() + layoutParams2.topMargin + layoutParams2.bottomMargin;
                qVar = linearLayout;
            } else {
                i = 0;
            }
            this.T0.setContentView(qVar);
        } else {
            ViewGroup viewGroup = (ViewGroup) this.T0.getContentView();
            View view2 = this.D0;
            if (view2 != null) {
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) view2.getLayoutParams();
                i = view2.getMeasuredHeight() + layoutParams3.topMargin + layoutParams3.bottomMargin;
            } else {
                i = 0;
            }
        }
        Drawable background = this.T0.getBackground();
        if (background != null) {
            background.getPadding(this.Q0);
            Rect rect = this.Q0;
            int i6 = rect.top;
            i2 = rect.bottom + i6;
            if (!this.w0) {
                this.u0 = -i6;
            }
        } else {
            this.Q0.setEmpty();
            i2 = 0;
        }
        if (this.T0.getInputMethodMode() != 2) {
            z = false;
        }
        int a2 = a(j(), this.u0, z);
        if (this.A0 || this.r0 == -1) {
            return a2 + i2;
        }
        int i7 = this.s0;
        if (i7 == -2) {
            int i8 = this.o0.getResources().getDisplayMetrics().widthPixels;
            Rect rect2 = this.Q0;
            makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i8 - (rect2.left + rect2.right), Integer.MIN_VALUE);
        } else if (i7 != -1) {
            makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i7, 1073741824);
        } else {
            int i9 = this.o0.getResources().getDisplayMetrics().widthPixels;
            Rect rect3 = this.Q0;
            makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i9 - (rect3.left + rect3.right), 1073741824);
        }
        int a3 = this.q0.a(makeMeasureSpec, 0, -1, a2 - i, -1);
        if (a3 > 0) {
            i += i2 + this.q0.getPaddingTop() + this.q0.getPaddingBottom();
        }
        return a3 + i;
    }

    public void a(@Nullable ListAdapter listAdapter) {
        DataSetObserver dataSetObserver = this.F0;
        if (dataSetObserver == null) {
            this.F0 = new e();
        } else {
            ListAdapter listAdapter2 = this.p0;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.p0 = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.F0);
        }
        q qVar = this.q0;
        if (qVar != null) {
            qVar.setAdapter(this.p0);
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void b(boolean z) {
        this.B0 = z;
    }

    public void c(boolean z) {
        this.S0 = z;
        this.T0.setFocusable(z);
    }

    @Nullable
    public Drawable d() {
        return this.T0.getBackground();
    }

    @Override // androidx.appcompat.view.menu.p
    public void dismiss() {
        this.T0.dismiss();
        A();
        this.T0.setContentView(null);
        this.q0 = null;
        this.P0.removeCallbacks(this.K0);
    }

    public void e(@StyleRes int i) {
        this.T0.setAnimationStyle(i);
    }

    public void f(int i) {
        Drawable background = this.T0.getBackground();
        if (background != null) {
            background.getPadding(this.Q0);
            Rect rect = this.Q0;
            this.s0 = rect.left + rect.right + i;
            return;
        }
        n(i);
    }

    public int g() {
        if (!this.w0) {
            return 0;
        }
        return this.u0;
    }

    public void h(int i) {
        if (i >= 0 || -2 == i || -1 == i) {
            this.r0 = i;
            return;
        }
        throw new IllegalArgumentException("Invalid height. Must be a positive value, MATCH_PARENT, or WRAP_CONTENT.");
    }

    public void i(int i) {
        this.T0.setInputMethodMode(i);
    }

    @Nullable
    public View j() {
        return this.G0;
    }

    public void k(int i) {
        this.E0 = i;
    }

    @Nullable
    public Rect l() {
        Rect rect = this.R0;
        if (rect != null) {
            return new Rect(rect);
        }
        return null;
    }

    public void m(int i) {
        this.T0.setSoftInputMode(i);
    }

    public void n(int i) {
        this.s0 = i;
    }

    public int o() {
        return this.E0;
    }

    @Nullable
    public Object p() {
        if (!e()) {
            return null;
        }
        return this.q0.getSelectedItem();
    }

    public long q() {
        if (!e()) {
            return Long.MIN_VALUE;
        }
        return this.q0.getSelectedItemId();
    }

    public int r() {
        if (!e()) {
            return -1;
        }
        return this.q0.getSelectedItemPosition();
    }

    @Nullable
    public View s() {
        if (!e()) {
            return null;
        }
        return this.q0.getSelectedView();
    }

    public int t() {
        return this.T0.getSoftInputMode();
    }

    public int u() {
        return this.s0;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public boolean v() {
        return this.A0;
    }

    public boolean w() {
        return this.T0.getInputMethodMode() == 2;
    }

    public boolean x() {
        return this.S0;
    }

    public void y() {
        this.P0.post(this.O0);
    }

    public ListPopupWindow(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.listPopupWindowStyle);
    }

    public void b(Drawable drawable) {
        this.H0 = drawable;
    }

    public boolean d(int i) {
        if (!e()) {
            return false;
        }
        if (this.I0 == null) {
            return true;
        }
        q qVar = this.q0;
        this.I0.onItemClick(qVar, qVar.getChildAt(i - qVar.getFirstVisiblePosition()), i, qVar.getAdapter().getItemId(i));
        return true;
    }

    @Override // androidx.appcompat.view.menu.p
    public boolean e() {
        return this.T0.isShowing();
    }

    public void i() {
        q qVar = this.q0;
        if (qVar != null) {
            qVar.setListSelectionHidden(true);
            qVar.requestLayout();
        }
    }

    void j(int i) {
        this.C0 = i;
    }

    @StyleRes
    public int k() {
        return this.T0.getAnimationStyle();
    }

    public void l(int i) {
        q qVar = this.q0;
        if (e() && qVar != null) {
            qVar.setListSelectionHidden(false);
            qVar.setSelection(i);
            if (qVar.getChoiceMode() != 0) {
                qVar.setItemChecked(i, true);
            }
        }
    }

    public int m() {
        return this.r0;
    }

    public int n() {
        return this.T0.getInputMethodMode();
    }

    public void o(int i) {
        this.v0 = i;
    }

    public ListPopupWindow(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i) {
        this(context, attributeSet, i, 0);
    }

    private void e(boolean z) {
        if (Build.VERSION.SDK_INT <= 28) {
            Method method = X0;
            if (method != null) {
                try {
                    method.invoke(this.T0, Boolean.valueOf(z));
                } catch (Exception unused) {
                    Log.i(U0, "Could not call setClipToScreenEnabled() on PopupWindow. Oh well.");
                }
            }
        } else {
            this.T0.setIsClippedToScreen(z);
        }
    }

    public void b(@Nullable View view) {
        this.G0 = view;
    }

    public void c(@Nullable View view) {
        boolean e2 = e();
        if (e2) {
            A();
        }
        this.D0 = view;
        if (e2) {
            b();
        }
    }

    public void g(int i) {
        this.z0 = i;
    }

    public ListPopupWindow(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i, @StyleRes int i2) {
        this.r0 = -2;
        this.s0 = -2;
        this.v0 = 1002;
        this.z0 = 0;
        this.A0 = false;
        this.B0 = false;
        this.C0 = Integer.MAX_VALUE;
        this.E0 = 0;
        this.K0 = new h();
        this.L0 = new g();
        this.M0 = new f();
        this.N0 = new d();
        this.Q0 = new Rect();
        this.o0 = context;
        this.P0 = new Handler(context.getMainLooper());
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ListPopupWindow, i, i2);
        this.t0 = obtainStyledAttributes.getDimensionPixelOffset(R.styleable.ListPopupWindow_android_dropDownHorizontalOffset, 0);
        this.u0 = obtainStyledAttributes.getDimensionPixelOffset(R.styleable.ListPopupWindow_android_dropDownVerticalOffset, 0);
        if (this.u0 != 0) {
            this.w0 = true;
        }
        obtainStyledAttributes.recycle();
        this.T0 = new AppCompatPopupWindow(context, attributeSet, i, i2);
        this.T0.setInputMethodMode(1);
    }

    public void b(int i) {
        this.u0 = i;
        this.w0 = true;
    }

    @Override // androidx.appcompat.view.menu.p
    @Nullable
    public ListView f() {
        return this.q0;
    }

    @Override // androidx.appcompat.view.menu.p
    public void b() {
        int z = z();
        boolean w = w();
        j.a(this.T0, this.v0);
        boolean z2 = true;
        if (!this.T0.isShowing()) {
            int i = this.s0;
            if (i == -1) {
                i = -1;
            } else if (i == -2) {
                i = j().getWidth();
            }
            int i2 = this.r0;
            if (i2 == -1) {
                z = -1;
            } else if (i2 != -2) {
                z = i2;
            }
            this.T0.setWidth(i);
            this.T0.setHeight(z);
            e(true);
            this.T0.setOutsideTouchable(!this.B0 && !this.A0);
            this.T0.setTouchInterceptor(this.L0);
            if (this.y0) {
                j.a(this.T0, this.x0);
            }
            if (Build.VERSION.SDK_INT <= 28) {
                Method method = Z0;
                if (method != null) {
                    try {
                        method.invoke(this.T0, this.R0);
                    } catch (Exception e2) {
                        Log.e(U0, "Could not invoke setEpicenterBounds on PopupWindow", e2);
                    }
                }
            } else {
                this.T0.setEpicenterBounds(this.R0);
            }
            j.a(this.T0, j(), this.t0, this.u0, this.z0);
            this.q0.setSelection(-1);
            if (!this.S0 || this.q0.isInTouchMode()) {
                i();
            }
            if (!this.S0) {
                this.P0.post(this.N0);
            }
        } else if (ViewCompat.k0(j())) {
            int i3 = this.s0;
            if (i3 == -1) {
                i3 = -1;
            } else if (i3 == -2) {
                i3 = j().getWidth();
            }
            int i4 = this.r0;
            if (i4 == -1) {
                if (!w) {
                    z = -1;
                }
                if (w) {
                    this.T0.setWidth(this.s0 == -1 ? -1 : 0);
                    this.T0.setHeight(0);
                } else {
                    this.T0.setWidth(this.s0 == -1 ? -1 : 0);
                    this.T0.setHeight(-1);
                }
            } else if (i4 != -2) {
                z = i4;
            }
            PopupWindow popupWindow = this.T0;
            if (this.B0 || this.A0) {
                z2 = false;
            }
            popupWindow.setOutsideTouchable(z2);
            this.T0.update(j(), this.t0, this.u0, i3 < 0 ? -1 : i3, z < 0 ? -1 : z);
        }
    }

    public boolean c(int i, @NonNull KeyEvent keyEvent) {
        if (!e() || this.q0.getSelectedItemPosition() < 0) {
            return false;
        }
        boolean onKeyUp = this.q0.onKeyUp(i, keyEvent);
        if (onKeyUp && p(i)) {
            dismiss();
        }
        return onKeyUp;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void d(boolean z) {
        this.y0 = true;
        this.x0 = z;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void a(boolean z) {
        this.A0 = z;
    }

    public void a(@Nullable Drawable drawable) {
        this.T0.setBackgroundDrawable(drawable);
    }

    public int a() {
        return this.t0;
    }

    public void a(int i) {
        this.t0 = i;
    }

    public void a(@Nullable Rect rect) {
        this.R0 = rect != null ? new Rect(rect) : null;
    }

    public void a(@Nullable AdapterView.OnItemClickListener onItemClickListener) {
        this.I0 = onItemClickListener;
    }

    public void a(@Nullable AdapterView.OnItemSelectedListener onItemSelectedListener) {
        this.J0 = onItemSelectedListener;
    }

    public void a(@Nullable PopupWindow.OnDismissListener onDismissListener) {
        this.T0.setOnDismissListener(onDismissListener);
    }

    @NonNull
    q a(Context context, boolean z) {
        return new q(context, z);
    }

    public boolean a(int i, @NonNull KeyEvent keyEvent) {
        int i2;
        if (e() && i != 62 && (this.q0.getSelectedItemPosition() >= 0 || !p(i))) {
            int selectedItemPosition = this.q0.getSelectedItemPosition();
            boolean z = !this.T0.isAboveAnchor();
            ListAdapter listAdapter = this.p0;
            int i3 = Integer.MAX_VALUE;
            if (listAdapter != null) {
                boolean areAllItemsEnabled = listAdapter.areAllItemsEnabled();
                i3 = areAllItemsEnabled ? 0 : this.q0.a(0, true);
                if (areAllItemsEnabled) {
                    i2 = listAdapter.getCount() - 1;
                } else {
                    i2 = this.q0.a(listAdapter.getCount() - 1, false);
                }
            } else {
                i2 = Integer.MIN_VALUE;
            }
            if ((!z || i != 19 || selectedItemPosition > i3) && (z || i != 20 || selectedItemPosition < i2)) {
                this.q0.setListSelectionHidden(false);
                if (this.q0.onKeyDown(i, keyEvent)) {
                    this.T0.setInputMethodMode(2);
                    this.q0.requestFocusFromTouch();
                    b();
                    if (i == 19 || i == 20 || i == 23 || i == 66) {
                        return true;
                    }
                } else if (!z || i != 20) {
                    if (!z && i == 19 && selectedItemPosition == i3) {
                        return true;
                    }
                } else if (selectedItemPosition == i2) {
                    return true;
                }
            } else {
                i();
                this.T0.setInputMethodMode(1);
                b();
                return true;
            }
        }
        return false;
    }

    public View.OnTouchListener a(View view) {
        return new a(view);
    }

    private int a(View view, int i, boolean z) {
        if (Build.VERSION.SDK_INT > 23) {
            return this.T0.getMaxAvailableHeight(view, i, z);
        }
        Method method = Y0;
        if (method != null) {
            try {
                return ((Integer) method.invoke(this.T0, view, Integer.valueOf(i), Boolean.valueOf(z))).intValue();
            } catch (Exception unused) {
                Log.i(U0, "Could not call getMaxAvailableHeightMethod(View, int, boolean) on PopupWindow. Using the public version.");
            }
        }
        return this.T0.getMaxAvailableHeight(view, i);
    }

    public boolean b(int i, @NonNull KeyEvent keyEvent) {
        if (i != 4 || !e()) {
            return false;
        }
        View view = this.G0;
        if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
            KeyEvent.DispatcherState keyDispatcherState = view.getKeyDispatcherState();
            if (keyDispatcherState != null) {
                keyDispatcherState.startTracking(keyEvent, this);
            }
            return true;
        } else if (keyEvent.getAction() != 1) {
            return false;
        } else {
            KeyEvent.DispatcherState keyDispatcherState2 = view.getKeyDispatcherState();
            if (keyDispatcherState2 != null) {
                keyDispatcherState2.handleUpEvent(keyEvent);
            }
            if (!keyEvent.isTracking() || keyEvent.isCanceled()) {
                return false;
            }
            dismiss();
            return true;
        }
    }
}
