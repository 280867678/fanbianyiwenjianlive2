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
import androidx.appcompat.C0060R;
import androidx.appcompat.view.menu.ShowableListMenu;
import androidx.core.view.ViewCompat;
import androidx.core.widget.PopupWindowCompat;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public class ListPopupWindow implements ShowableListMenu {

    /* renamed from: a */
    private static final String f1157a = "ListPopupWindow";

    /* renamed from: b */
    private static final boolean f1158b = false;

    /* renamed from: c */
    static final int f1159c = 250;

    /* renamed from: i */
    public static final int f1160i = 0;

    /* renamed from: j */
    public static final int f1161j = 1;

    /* renamed from: k */
    public static final int f1162k = -1;

    /* renamed from: l */
    public static final int f1163l = -2;

    /* renamed from: m */
    public static final int f1164m = 0;

    /* renamed from: n */
    public static final int f1165n = 1;

    /* renamed from: o */
    public static final int f1166o = 2;

    /* renamed from: p */
    private static Method f1167p;

    /* renamed from: q */
    private static Method f1168q;

    /* renamed from: r */
    private static Method f1169r;

    /* renamed from: A */
    private boolean f1170A;

    /* renamed from: B */
    private boolean f1171B;

    /* renamed from: C */
    private int f1172C;

    /* renamed from: D */
    private boolean f1173D;

    /* renamed from: E */
    private boolean f1174E;

    /* renamed from: F */
    private View f1175F;

    /* renamed from: G */
    private int f1176G;

    /* renamed from: H */
    private DataSetObserver f1177H;

    /* renamed from: I */
    private View f1178I;

    /* renamed from: J */
    private Drawable f1179J;

    /* renamed from: K */
    private AdapterView.OnItemClickListener f1180K;

    /* renamed from: L */
    private AdapterView.OnItemSelectedListener f1181L;

    /* renamed from: M */
    private final View$OnTouchListenerC0208d f1182M;

    /* renamed from: N */
    private final C0207c f1183N;

    /* renamed from: O */
    private final RunnableC0205a f1184O;

    /* renamed from: P */
    private Runnable f1185P;

    /* renamed from: Q */
    private final Rect f1186Q;

    /* renamed from: R */
    private Rect f1187R;

    /* renamed from: S */
    private boolean f1188S;

    /* renamed from: d */
    DropDownListView f1189d;

    /* renamed from: e */
    int f1190e;

    /* renamed from: f */
    final RunnableC0209e f1191f;

    /* renamed from: g */
    final Handler f1192g;

    /* renamed from: h */
    PopupWindow f1193h;

    /* renamed from: s */
    private Context f1194s;

    /* renamed from: t */
    private ListAdapter f1195t;

    /* renamed from: u */
    private int f1196u;

    /* renamed from: v */
    private int f1197v;

    /* renamed from: w */
    private int f1198w;

    /* renamed from: x */
    private int f1199x;

    /* renamed from: y */
    private int f1200y;

    /* renamed from: z */
    private boolean f1201z;

    /* renamed from: c */
    private static boolean m42939c(int i) {
        return i == 66 || i == 23;
    }

    static {
        if (Build.VERSION.SDK_INT <= 28) {
            try {
                f1167p = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", Boolean.TYPE);
            } catch (NoSuchMethodException unused) {
                Log.i(f1157a, "Could not find method setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
            try {
                f1169r = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
            } catch (NoSuchMethodException unused2) {
                Log.i(f1157a, "Could not find method setEpicenterBounds(Rect) on PopupWindow. Oh well.");
            }
        }
        if (Build.VERSION.SDK_INT <= 23) {
            try {
                f1168q = PopupWindow.class.getDeclaredMethod("getMaxAvailableHeight", View.class, Integer.TYPE, Boolean.TYPE);
            } catch (NoSuchMethodException unused3) {
                Log.i(f1157a, "Could not find method getMaxAvailableHeight(View, int, boolean) on PopupWindow. Oh well.");
            }
        }
    }

    public ListPopupWindow(@NonNull Context context) {
        this(context, null, C0060R.attr.listPopupWindowStyle);
    }

    public ListPopupWindow(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, C0060R.attr.listPopupWindowStyle);
    }

    public ListPopupWindow(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i) {
        this(context, attributeSet, i, 0);
    }

    public ListPopupWindow(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i, @StyleRes int i2) {
        this.f1196u = -2;
        this.f1197v = -2;
        this.f1200y = 1002;
        this.f1172C = 0;
        this.f1173D = false;
        this.f1174E = false;
        this.f1190e = Integer.MAX_VALUE;
        this.f1176G = 0;
        this.f1191f = new RunnableC0209e();
        this.f1182M = new View$OnTouchListenerC0208d();
        this.f1183N = new C0207c();
        this.f1184O = new RunnableC0205a();
        this.f1186Q = new Rect();
        this.f1194s = context;
        this.f1192g = new Handler(context.getMainLooper());
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0060R.styleable.ListPopupWindow, i, i2);
        this.f1198w = obtainStyledAttributes.getDimensionPixelOffset(C0060R.styleable.ListPopupWindow_android_dropDownHorizontalOffset, 0);
        this.f1199x = obtainStyledAttributes.getDimensionPixelOffset(C0060R.styleable.ListPopupWindow_android_dropDownVerticalOffset, 0);
        if (this.f1199x != 0) {
            this.f1201z = true;
        }
        obtainStyledAttributes.recycle();
        this.f1193h = new AppCompatPopupWindow(context, attributeSet, i, i2);
        this.f1193h.setInputMethodMode(1);
    }

    /* renamed from: a */
    public void mo42951a(@Nullable ListAdapter listAdapter) {
        DataSetObserver dataSetObserver = this.f1177H;
        if (dataSetObserver == null) {
            this.f1177H = new C0206b();
        } else {
            ListAdapter listAdapter2 = this.f1195t;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.f1195t = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.f1177H);
        }
        DropDownListView qVar = this.f1189d;
        if (qVar != null) {
            qVar.setAdapter(this.f1195t);
        }
    }

    /* renamed from: d */
    public void m42934d(int i) {
        this.f1176G = i;
    }

    /* renamed from: i */
    public int m42923i() {
        return this.f1176G;
    }

    /* renamed from: a */
    public void m42949a(boolean z) {
        this.f1188S = z;
        this.f1193h.setFocusable(z);
    }

    /* renamed from: j */
    public boolean m42921j() {
        return this.f1188S;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: b */
    public void m42942b(boolean z) {
        this.f1174E = z;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: c */
    public void m42936c(boolean z) {
        this.f1173D = z;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: k */
    public boolean m42919k() {
        return this.f1173D;
    }

    /* renamed from: e */
    public void m42930e(int i) {
        this.f1193h.setSoftInputMode(i);
    }

    /* renamed from: l */
    public int m42917l() {
        return this.f1193h.getSoftInputMode();
    }

    /* renamed from: b */
    public void m42944b(Drawable drawable) {
        this.f1179J = drawable;
    }

    @Nullable
    /* renamed from: b */
    public Drawable m42947b() {
        return this.f1193h.getBackground();
    }

    /* renamed from: a */
    public void m42955a(@Nullable Drawable drawable) {
        this.f1193h.setBackgroundDrawable(drawable);
    }

    /* renamed from: f */
    public void m42927f(@StyleRes int i) {
        this.f1193h.setAnimationStyle(i);
    }

    @StyleRes
    /* renamed from: m */
    public int m42915m() {
        return this.f1193h.getAnimationStyle();
    }

    @Nullable
    /* renamed from: n */
    public View m42913n() {
        return this.f1178I;
    }

    /* renamed from: b */
    public void m42943b(@Nullable View view) {
        this.f1178I = view;
    }

    /* renamed from: f */
    public int m42928f() {
        return this.f1198w;
    }

    /* renamed from: b */
    public void m42946b(int i) {
        this.f1198w = i;
    }

    /* renamed from: c */
    public int m42940c() {
        if (!this.f1201z) {
            return 0;
        }
        return this.f1199x;
    }

    /* renamed from: a */
    public void m42958a(int i) {
        this.f1199x = i;
        this.f1201z = true;
    }

    /* renamed from: a */
    public void m42956a(@Nullable Rect rect) {
        this.f1187R = rect != null ? new Rect(rect) : null;
    }

    @Nullable
    /* renamed from: o */
    public Rect m42911o() {
        Rect rect = this.f1187R;
        if (rect != null) {
            return new Rect(rect);
        }
        return null;
    }

    /* renamed from: g */
    public void m42926g(int i) {
        this.f1172C = i;
    }

    /* renamed from: p */
    public int m42909p() {
        return this.f1197v;
    }

    /* renamed from: h */
    public void m42924h(int i) {
        this.f1197v = i;
    }

    /* renamed from: i */
    public void m42922i(int i) {
        Drawable background = this.f1193h.getBackground();
        if (background != null) {
            background.getPadding(this.f1186Q);
            this.f1197v = this.f1186Q.left + this.f1186Q.right + i;
            return;
        }
        m42924h(i);
    }

    /* renamed from: q */
    public int m42908q() {
        return this.f1196u;
    }

    /* renamed from: j */
    public void m42920j(int i) {
        if (i >= 0 || -2 == i || -1 == i) {
            this.f1196u = i;
            return;
        }
        throw new IllegalArgumentException("Invalid height. Must be a positive value, MATCH_PARENT, or WRAP_CONTENT.");
    }

    /* renamed from: k */
    public void m42918k(int i) {
        this.f1200y = i;
    }

    /* renamed from: a */
    public void m42953a(@Nullable AdapterView.OnItemClickListener onItemClickListener) {
        this.f1180K = onItemClickListener;
    }

    /* renamed from: a */
    public void m42952a(@Nullable AdapterView.OnItemSelectedListener onItemSelectedListener) {
        this.f1181L = onItemSelectedListener;
    }

    /* renamed from: c */
    public void m42937c(@Nullable View view) {
        boolean e = mo42931e();
        if (e) {
            m42925h();
        }
        this.f1175F = view;
        if (e) {
            mo42948a_();
        }
    }

    /* renamed from: r */
    public void m42907r() {
        this.f1192g.post(this.f1185P);
    }

    @Override // androidx.appcompat.view.menu.ShowableListMenu
    /* renamed from: a_ */
    public void mo42948a_() {
        int z = m42899z();
        boolean u = m42904u();
        PopupWindowCompat.m38166a(this.f1193h, this.f1200y);
        boolean z2 = true;
        if (!this.f1193h.isShowing()) {
            int i = this.f1197v;
            if (i == -1) {
                i = -1;
            } else if (i == -2) {
                i = m42913n().getWidth();
            }
            int i2 = this.f1196u;
            if (i2 == -1) {
                z = -1;
            } else if (i2 != -2) {
                z = i2;
            }
            this.f1193h.setWidth(i);
            this.f1193h.setHeight(z);
            m42929e(true);
            this.f1193h.setOutsideTouchable(!this.f1174E && !this.f1173D);
            this.f1193h.setTouchInterceptor(this.f1182M);
            if (this.f1171B) {
                PopupWindowCompat.m38164a(this.f1193h, this.f1170A);
            }
            if (Build.VERSION.SDK_INT <= 28) {
                Method method = f1169r;
                if (method != null) {
                    try {
                        method.invoke(this.f1193h, this.f1187R);
                    } catch (Exception e) {
                        Log.e(f1157a, "Could not invoke setEpicenterBounds on PopupWindow", e);
                    }
                }
            } else {
                this.f1193h.setEpicenterBounds(this.f1187R);
            }
            PopupWindowCompat.m38165a(this.f1193h, m42913n(), this.f1198w, this.f1199x, this.f1172C);
            this.f1189d.setSelection(-1);
            if (!this.f1188S || this.f1189d.isInTouchMode()) {
                m42905t();
            }
            if (!this.f1188S) {
                this.f1192g.post(this.f1184O);
            }
        } else if (ViewCompat.m39031ak(m42913n())) {
            int i3 = this.f1197v;
            if (i3 == -1) {
                i3 = -1;
            } else if (i3 == -2) {
                i3 = m42913n().getWidth();
            }
            int i4 = this.f1196u;
            if (i4 == -1) {
                if (!u) {
                    z = -1;
                }
                if (u) {
                    this.f1193h.setWidth(this.f1197v == -1 ? -1 : 0);
                    this.f1193h.setHeight(0);
                } else {
                    this.f1193h.setWidth(this.f1197v == -1 ? -1 : 0);
                    this.f1193h.setHeight(-1);
                }
            } else if (i4 != -2) {
                z = i4;
            }
            PopupWindow popupWindow = this.f1193h;
            if (this.f1174E || this.f1173D) {
                z2 = false;
            }
            popupWindow.setOutsideTouchable(z2);
            this.f1193h.update(m42913n(), this.f1198w, this.f1199x, i3 < 0 ? -1 : i3, z < 0 ? -1 : z);
        }
    }

    @Override // androidx.appcompat.view.menu.ShowableListMenu
    /* renamed from: d */
    public void mo42935d() {
        this.f1193h.dismiss();
        m42925h();
        this.f1193h.setContentView(null);
        this.f1189d = null;
        this.f1192g.removeCallbacks(this.f1191f);
    }

    /* renamed from: a */
    public void m42950a(@Nullable PopupWindow.OnDismissListener onDismissListener) {
        this.f1193h.setOnDismissListener(onDismissListener);
    }

    /* renamed from: h */
    private void m42925h() {
        View view = this.f1175F;
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.f1175F);
            }
        }
    }

    /* renamed from: l */
    public void m42916l(int i) {
        this.f1193h.setInputMethodMode(i);
    }

    /* renamed from: s */
    public int m42906s() {
        return this.f1193h.getInputMethodMode();
    }

    /* renamed from: m */
    public void m42914m(int i) {
        DropDownListView qVar = this.f1189d;
        if (mo42931e() && qVar != null) {
            qVar.setListSelectionHidden(false);
            qVar.setSelection(i);
            if (qVar.getChoiceMode() != 0) {
                qVar.setItemChecked(i, true);
            }
        }
    }

    /* renamed from: t */
    public void m42905t() {
        DropDownListView qVar = this.f1189d;
        if (qVar != null) {
            qVar.setListSelectionHidden(true);
            qVar.requestLayout();
        }
    }

    @Override // androidx.appcompat.view.menu.ShowableListMenu
    /* renamed from: e */
    public boolean mo42931e() {
        return this.f1193h.isShowing();
    }

    /* renamed from: u */
    public boolean m42904u() {
        return this.f1193h.getInputMethodMode() == 2;
    }

    /* renamed from: n */
    public boolean m42912n(int i) {
        if (!mo42931e()) {
            return false;
        }
        if (this.f1180K == null) {
            return true;
        }
        DropDownListView qVar = this.f1189d;
        this.f1180K.onItemClick(qVar, qVar.getChildAt(i - qVar.getFirstVisiblePosition()), i, qVar.getAdapter().getItemId(i));
        return true;
    }

    @Nullable
    /* renamed from: v */
    public Object m42903v() {
        if (!mo42931e()) {
            return null;
        }
        return this.f1189d.getSelectedItem();
    }

    /* renamed from: w */
    public int m42902w() {
        if (!mo42931e()) {
            return -1;
        }
        return this.f1189d.getSelectedItemPosition();
    }

    /* renamed from: x */
    public long m42901x() {
        if (!mo42931e()) {
            return Long.MIN_VALUE;
        }
        return this.f1189d.getSelectedItemId();
    }

    @Nullable
    /* renamed from: y */
    public View m42900y() {
        if (!mo42931e()) {
            return null;
        }
        return this.f1189d.getSelectedView();
    }

    @Override // androidx.appcompat.view.menu.ShowableListMenu
    @Nullable
    /* renamed from: b_ */
    public ListView mo42941b_() {
        return this.f1189d;
    }

    @NonNull
    /* renamed from: a */
    DropDownListView mo42897a(Context context, boolean z) {
        return new DropDownListView(context, z);
    }

    /* renamed from: o */
    void m42910o(int i) {
        this.f1190e = i;
    }

    /* renamed from: a */
    public boolean m42957a(int i, @NonNull KeyEvent keyEvent) {
        int i2;
        if (mo42931e() && i != 62 && (this.f1189d.getSelectedItemPosition() >= 0 || !m42939c(i))) {
            int selectedItemPosition = this.f1189d.getSelectedItemPosition();
            boolean z = !this.f1193h.isAboveAnchor();
            ListAdapter listAdapter = this.f1195t;
            int i3 = Integer.MAX_VALUE;
            if (listAdapter != null) {
                boolean areAllItemsEnabled = listAdapter.areAllItemsEnabled();
                i3 = areAllItemsEnabled ? 0 : this.f1189d.mo42425a(0, true);
                if (areAllItemsEnabled) {
                    i2 = listAdapter.getCount() - 1;
                } else {
                    i2 = this.f1189d.mo42425a(listAdapter.getCount() - 1, false);
                }
            } else {
                i2 = Integer.MIN_VALUE;
            }
            if ((!z || i != 19 || selectedItemPosition > i3) && (z || i != 20 || selectedItemPosition < i2)) {
                this.f1189d.setListSelectionHidden(false);
                if (this.f1189d.onKeyDown(i, keyEvent)) {
                    this.f1193h.setInputMethodMode(2);
                    this.f1189d.requestFocusFromTouch();
                    mo42948a_();
                    if (!(i == 23 || i == 66)) {
                        switch (i) {
                        }
                    }
                    return true;
                } else if (!z || i != 20) {
                    if (!z && i == 19 && selectedItemPosition == i3) {
                        return true;
                    }
                } else if (selectedItemPosition == i2) {
                    return true;
                }
            } else {
                m42905t();
                this.f1193h.setInputMethodMode(1);
                mo42948a_();
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    public boolean m42945b(int i, @NonNull KeyEvent keyEvent) {
        if (!mo42931e() || this.f1189d.getSelectedItemPosition() < 0) {
            return false;
        }
        boolean onKeyUp = this.f1189d.onKeyUp(i, keyEvent);
        if (onKeyUp && m42939c(i)) {
            mo42935d();
        }
        return onKeyUp;
    }

    /* renamed from: c */
    public boolean m42938c(int i, @NonNull KeyEvent keyEvent) {
        if (i != 4 || !mo42931e()) {
            return false;
        }
        View view = this.f1178I;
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
            mo42935d();
            return true;
        }
    }

    /* renamed from: d */
    public View.OnTouchListener m42933d(View view) {
        return new ForwardingListener(view) { // from class: androidx.appcompat.widget.ListPopupWindow.1
            /* renamed from: e */
            public ListPopupWindow mo42393a() {
                return ListPopupWindow.this;
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: z */
    private int m42899z() {
        int i;
        int i2;
        int i3;
        int i4;
        boolean z = true;
        if (this.f1189d == null) {
            Context context = this.f1194s;
            this.f1185P = new Runnable() { // from class: androidx.appcompat.widget.ListPopupWindow.2
                @Override // java.lang.Runnable
                public void run() {
                    View n = ListPopupWindow.this.m42913n();
                    if (n != null && n.getWindowToken() != null) {
                        ListPopupWindow.this.mo42948a_();
                    }
                }
            };
            this.f1189d = mo42897a(context, !this.f1188S);
            Drawable drawable = this.f1179J;
            if (drawable != null) {
                this.f1189d.setSelector(drawable);
            }
            this.f1189d.setAdapter(this.f1195t);
            this.f1189d.setOnItemClickListener(this.f1180K);
            this.f1189d.setFocusable(true);
            this.f1189d.setFocusableInTouchMode(true);
            this.f1189d.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() { // from class: androidx.appcompat.widget.ListPopupWindow.3
                @Override // android.widget.AdapterView.OnItemSelectedListener
                public void onNothingSelected(AdapterView<?> adapterView) {
                }

                @Override // android.widget.AdapterView.OnItemSelectedListener
                public void onItemSelected(AdapterView<?> adapterView, View view, int i5, long j) {
                    DropDownListView qVar;
                    if (i5 != -1 && (qVar = ListPopupWindow.this.f1189d) != null) {
                        qVar.setListSelectionHidden(false);
                    }
                }
            });
            this.f1189d.setOnScrollListener(this.f1183N);
            AdapterView.OnItemSelectedListener onItemSelectedListener = this.f1181L;
            if (onItemSelectedListener != null) {
                this.f1189d.setOnItemSelectedListener(onItemSelectedListener);
            }
            DropDownListView qVar = this.f1189d;
            View view = this.f1175F;
            if (view != null) {
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0, 1.0f);
                switch (this.f1176G) {
                    case 0:
                        linearLayout.addView(view);
                        linearLayout.addView(qVar, layoutParams);
                        break;
                    case 1:
                        linearLayout.addView(qVar, layoutParams);
                        linearLayout.addView(view);
                        break;
                    default:
                        Log.e(f1157a, "Invalid hint position " + this.f1176G);
                        break;
                }
                int i5 = this.f1197v;
                if (i5 >= 0) {
                    i4 = Integer.MIN_VALUE;
                } else {
                    i5 = 0;
                    i4 = 0;
                }
                view.measure(View.MeasureSpec.makeMeasureSpec(i5, i4), 0);
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) view.getLayoutParams();
                i = view.getMeasuredHeight() + layoutParams2.topMargin + layoutParams2.bottomMargin;
                qVar = linearLayout;
            } else {
                i = 0;
            }
            this.f1193h.setContentView(qVar);
        } else {
            ViewGroup viewGroup = (ViewGroup) this.f1193h.getContentView();
            View view2 = this.f1175F;
            if (view2 != null) {
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) view2.getLayoutParams();
                i = view2.getMeasuredHeight() + layoutParams3.topMargin + layoutParams3.bottomMargin;
            } else {
                i = 0;
            }
        }
        Drawable background = this.f1193h.getBackground();
        if (background != null) {
            background.getPadding(this.f1186Q);
            i2 = this.f1186Q.top + this.f1186Q.bottom;
            if (!this.f1201z) {
                this.f1199x = -this.f1186Q.top;
            }
        } else {
            this.f1186Q.setEmpty();
            i2 = 0;
        }
        if (this.f1193h.getInputMethodMode() != 2) {
            z = false;
        }
        int a = m42954a(m42913n(), this.f1199x, z);
        if (this.f1173D || this.f1196u == -1) {
            return a + i2;
        }
        int i6 = this.f1197v;
        switch (i6) {
            case -2:
                i3 = View.MeasureSpec.makeMeasureSpec(this.f1194s.getResources().getDisplayMetrics().widthPixels - (this.f1186Q.left + this.f1186Q.right), Integer.MIN_VALUE);
                break;
            case -1:
                i3 = View.MeasureSpec.makeMeasureSpec(this.f1194s.getResources().getDisplayMetrics().widthPixels - (this.f1186Q.left + this.f1186Q.right), 1073741824);
                break;
            default:
                i3 = View.MeasureSpec.makeMeasureSpec(i6, 1073741824);
                break;
        }
        int a2 = this.f1189d.mo42428a(i3, 0, -1, a - i, -1);
        if (a2 > 0) {
            i += i2 + this.f1189d.getPaddingTop() + this.f1189d.getPaddingBottom();
        }
        return a2 + i;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: d */
    public void m42932d(boolean z) {
        this.f1171B = true;
        this.f1170A = z;
    }

    /* renamed from: androidx.appcompat.widget.ListPopupWindow$b */
    /* loaded from: classes.dex */
    private class C0206b extends DataSetObserver {
        C0206b() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            if (ListPopupWindow.this.mo42931e()) {
                ListPopupWindow.this.mo42948a_();
            }
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            ListPopupWindow.this.mo42935d();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.appcompat.widget.ListPopupWindow$a */
    /* loaded from: classes.dex */
    public class RunnableC0205a implements Runnable {
        RunnableC0205a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ListPopupWindow.this.m42905t();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.appcompat.widget.ListPopupWindow$e */
    /* loaded from: classes.dex */
    public class RunnableC0209e implements Runnable {
        RunnableC0209e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ListPopupWindow.this.f1189d != null && ViewCompat.m39031ak(ListPopupWindow.this.f1189d) && ListPopupWindow.this.f1189d.getCount() > ListPopupWindow.this.f1189d.getChildCount() && ListPopupWindow.this.f1189d.getChildCount() <= ListPopupWindow.this.f1190e) {
                ListPopupWindow.this.f1193h.setInputMethodMode(2);
                ListPopupWindow.this.mo42948a_();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.appcompat.widget.ListPopupWindow$d */
    /* loaded from: classes.dex */
    public class View$OnTouchListenerC0208d implements View.OnTouchListener {
        View$OnTouchListenerC0208d() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            int action = motionEvent.getAction();
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            if (action == 0 && ListPopupWindow.this.f1193h != null && ListPopupWindow.this.f1193h.isShowing() && x >= 0 && x < ListPopupWindow.this.f1193h.getWidth() && y >= 0 && y < ListPopupWindow.this.f1193h.getHeight()) {
                ListPopupWindow.this.f1192g.postDelayed(ListPopupWindow.this.f1191f, 250L);
                return false;
            } else if (action != 1) {
                return false;
            } else {
                ListPopupWindow.this.f1192g.removeCallbacks(ListPopupWindow.this.f1191f);
                return false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.appcompat.widget.ListPopupWindow$c */
    /* loaded from: classes.dex */
    public class C0207c implements AbsListView.OnScrollListener {
        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i, int i2, int i3) {
        }

        C0207c() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i) {
            if (i == 1 && !ListPopupWindow.this.m42904u() && ListPopupWindow.this.f1193h.getContentView() != null) {
                ListPopupWindow.this.f1192g.removeCallbacks(ListPopupWindow.this.f1191f);
                ListPopupWindow.this.f1191f.run();
            }
        }
    }

    /* renamed from: e */
    private void m42929e(boolean z) {
        if (Build.VERSION.SDK_INT <= 28) {
            Method method = f1167p;
            if (method != null) {
                try {
                    method.invoke(this.f1193h, Boolean.valueOf(z));
                } catch (Exception unused) {
                    Log.i(f1157a, "Could not call setClipToScreenEnabled() on PopupWindow. Oh well.");
                }
            }
        } else {
            this.f1193h.setIsClippedToScreen(z);
        }
    }

    /* renamed from: a */
    private int m42954a(View view, int i, boolean z) {
        if (Build.VERSION.SDK_INT > 23) {
            return this.f1193h.getMaxAvailableHeight(view, i, z);
        }
        Method method = f1168q;
        if (method != null) {
            try {
                return ((Integer) method.invoke(this.f1193h, view, Integer.valueOf(i), Boolean.valueOf(z))).intValue();
            } catch (Exception unused) {
                Log.i(f1157a, "Could not call getMaxAvailableHeightMethod(View, int, boolean) on PopupWindow. Using the public version.");
            }
        }
        return this.f1193h.getMaxAvailableHeight(view, i);
    }
}
