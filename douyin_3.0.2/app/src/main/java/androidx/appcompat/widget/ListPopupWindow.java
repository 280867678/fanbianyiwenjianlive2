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
    private static final String f1163a = "ListPopupWindow";

    /* renamed from: b */
    private static final boolean f1164b = false;

    /* renamed from: c */
    static final int f1165c = 250;

    /* renamed from: i */
    public static final int f1166i = 0;

    /* renamed from: j */
    public static final int f1167j = 1;

    /* renamed from: k */
    public static final int f1168k = -1;

    /* renamed from: l */
    public static final int f1169l = -2;

    /* renamed from: m */
    public static final int f1170m = 0;

    /* renamed from: n */
    public static final int f1171n = 1;

    /* renamed from: o */
    public static final int f1172o = 2;

    /* renamed from: p */
    private static Method f1173p;

    /* renamed from: q */
    private static Method f1174q;

    /* renamed from: r */
    private static Method f1175r;

    /* renamed from: A */
    private boolean f1176A;

    /* renamed from: B */
    private boolean f1177B;

    /* renamed from: C */
    private boolean f1178C;

    /* renamed from: D */
    private int f1179D;

    /* renamed from: E */
    private boolean f1180E;

    /* renamed from: F */
    private boolean f1181F;

    /* renamed from: G */
    private View f1182G;

    /* renamed from: H */
    private int f1183H;

    /* renamed from: I */
    private DataSetObserver f1184I;

    /* renamed from: J */
    private View f1185J;

    /* renamed from: K */
    private Drawable f1186K;

    /* renamed from: L */
    private AdapterView.OnItemClickListener f1187L;

    /* renamed from: M */
    private AdapterView.OnItemSelectedListener f1188M;

    /* renamed from: N */
    private final View$OnTouchListenerC0204d f1189N;

    /* renamed from: O */
    private final C0203c f1190O;

    /* renamed from: P */
    private final RunnableC0201a f1191P;

    /* renamed from: Q */
    private Runnable f1192Q;

    /* renamed from: R */
    private final Rect f1193R;

    /* renamed from: S */
    private Rect f1194S;

    /* renamed from: T */
    private boolean f1195T;

    /* renamed from: d */
    DropDownListView f1196d;

    /* renamed from: e */
    int f1197e;

    /* renamed from: f */
    final RunnableC0205e f1198f;

    /* renamed from: g */
    final Handler f1199g;

    /* renamed from: h */
    PopupWindow f1200h;

    /* renamed from: s */
    private Context f1201s;

    /* renamed from: t */
    private ListAdapter f1202t;

    /* renamed from: u */
    private int f1203u;

    /* renamed from: v */
    private int f1204v;

    /* renamed from: w */
    private int f1205w;

    /* renamed from: x */
    private int f1206x;

    /* renamed from: y */
    private int f1207y;

    /* renamed from: z */
    private boolean f1208z;

    /* renamed from: c */
    private static boolean m38016c(int i) {
        return i == 66 || i == 23;
    }

    static {
        if (Build.VERSION.SDK_INT <= 28) {
            try {
                f1173p = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", Boolean.TYPE);
            } catch (NoSuchMethodException unused) {
                Log.i(f1163a, "Could not find method setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
            try {
                f1175r = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
            } catch (NoSuchMethodException unused2) {
                Log.i(f1163a, "Could not find method setEpicenterBounds(Rect) on PopupWindow. Oh well.");
            }
        }
        if (Build.VERSION.SDK_INT <= 23) {
            try {
                f1174q = PopupWindow.class.getDeclaredMethod("getMaxAvailableHeight", View.class, Integer.TYPE, Boolean.TYPE);
            } catch (NoSuchMethodException unused3) {
                Log.i(f1163a, "Could not find method getMaxAvailableHeight(View, int, boolean) on PopupWindow. Oh well.");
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
        this.f1203u = -2;
        this.f1204v = -2;
        this.f1207y = 1002;
        this.f1176A = true;
        this.f1179D = 0;
        this.f1180E = false;
        this.f1181F = false;
        this.f1197e = Integer.MAX_VALUE;
        this.f1183H = 0;
        this.f1198f = new RunnableC0205e();
        this.f1189N = new View$OnTouchListenerC0204d();
        this.f1190O = new C0203c();
        this.f1191P = new RunnableC0201a();
        this.f1193R = new Rect();
        this.f1201s = context;
        this.f1199g = new Handler(context.getMainLooper());
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0060R.styleable.ListPopupWindow, i, i2);
        this.f1205w = obtainStyledAttributes.getDimensionPixelOffset(C0060R.styleable.ListPopupWindow_android_dropDownHorizontalOffset, 0);
        this.f1206x = obtainStyledAttributes.getDimensionPixelOffset(C0060R.styleable.ListPopupWindow_android_dropDownVerticalOffset, 0);
        if (this.f1206x != 0) {
            this.f1208z = true;
        }
        obtainStyledAttributes.recycle();
        this.f1200h = new AppCompatPopupWindow(context, attributeSet, i, i2);
        this.f1200h.setInputMethodMode(1);
    }

    /* renamed from: a */
    public void mo38028a(@Nullable ListAdapter listAdapter) {
        DataSetObserver dataSetObserver = this.f1184I;
        if (dataSetObserver == null) {
            this.f1184I = new C0202b();
        } else {
            ListAdapter listAdapter2 = this.f1202t;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.f1202t = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.f1184I);
        }
        DropDownListView qVar = this.f1196d;
        if (qVar != null) {
            qVar.setAdapter(this.f1202t);
        }
    }

    /* renamed from: d */
    public void m38011d(int i) {
        this.f1183H = i;
    }

    /* renamed from: i */
    public int m38000i() {
        return this.f1183H;
    }

    /* renamed from: a */
    public void m38026a(boolean z) {
        this.f1195T = z;
        this.f1200h.setFocusable(z);
    }

    /* renamed from: j */
    public boolean m37998j() {
        return this.f1195T;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: b */
    public void m38019b(boolean z) {
        this.f1181F = z;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: c */
    public void m38013c(boolean z) {
        this.f1180E = z;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: k */
    public boolean m37996k() {
        return this.f1180E;
    }

    /* renamed from: e */
    public void m38007e(int i) {
        this.f1200h.setSoftInputMode(i);
    }

    /* renamed from: l */
    public int m37994l() {
        return this.f1200h.getSoftInputMode();
    }

    /* renamed from: b */
    public void m38021b(Drawable drawable) {
        this.f1186K = drawable;
    }

    @Nullable
    /* renamed from: b */
    public Drawable m38024b() {
        return this.f1200h.getBackground();
    }

    /* renamed from: a */
    public void m38032a(@Nullable Drawable drawable) {
        this.f1200h.setBackgroundDrawable(drawable);
    }

    /* renamed from: f */
    public void m38004f(@StyleRes int i) {
        this.f1200h.setAnimationStyle(i);
    }

    @StyleRes
    /* renamed from: m */
    public int m37992m() {
        return this.f1200h.getAnimationStyle();
    }

    @Nullable
    /* renamed from: n */
    public View m37990n() {
        return this.f1185J;
    }

    /* renamed from: b */
    public void m38020b(@Nullable View view) {
        this.f1185J = view;
    }

    /* renamed from: f */
    public int m38005f() {
        return this.f1205w;
    }

    /* renamed from: b */
    public void m38023b(int i) {
        this.f1205w = i;
    }

    /* renamed from: c */
    public int m38017c() {
        if (!this.f1208z) {
            return 0;
        }
        return this.f1206x;
    }

    /* renamed from: a */
    public void m38035a(int i) {
        this.f1206x = i;
        this.f1208z = true;
    }

    /* renamed from: a */
    public void m38033a(@Nullable Rect rect) {
        this.f1194S = rect != null ? new Rect(rect) : null;
    }

    @Nullable
    /* renamed from: o */
    public Rect m37988o() {
        Rect rect = this.f1194S;
        if (rect != null) {
            return new Rect(rect);
        }
        return null;
    }

    /* renamed from: g */
    public void m38003g(int i) {
        this.f1179D = i;
    }

    /* renamed from: p */
    public int m37986p() {
        return this.f1204v;
    }

    /* renamed from: h */
    public void m38001h(int i) {
        this.f1204v = i;
    }

    /* renamed from: i */
    public void m37999i(int i) {
        Drawable background = this.f1200h.getBackground();
        if (background != null) {
            background.getPadding(this.f1193R);
            this.f1204v = this.f1193R.left + this.f1193R.right + i;
            return;
        }
        m38001h(i);
    }

    /* renamed from: q */
    public int m37985q() {
        return this.f1203u;
    }

    /* renamed from: j */
    public void m37997j(int i) {
        if (i >= 0 || -2 == i || -1 == i) {
            this.f1203u = i;
            return;
        }
        throw new IllegalArgumentException("Invalid height. Must be a positive value, MATCH_PARENT, or WRAP_CONTENT.");
    }

    /* renamed from: k */
    public void m37995k(int i) {
        this.f1207y = i;
    }

    /* renamed from: a */
    public void m38030a(@Nullable AdapterView.OnItemClickListener onItemClickListener) {
        this.f1187L = onItemClickListener;
    }

    /* renamed from: a */
    public void m38029a(@Nullable AdapterView.OnItemSelectedListener onItemSelectedListener) {
        this.f1188M = onItemSelectedListener;
    }

    /* renamed from: c */
    public void m38014c(@Nullable View view) {
        boolean e = mo38008e();
        if (e) {
            m38002h();
        }
        this.f1182G = view;
        if (e) {
            mo38025a_();
        }
    }

    /* renamed from: r */
    public void m37984r() {
        this.f1199g.post(this.f1192Q);
    }

    @Override // androidx.appcompat.view.menu.ShowableListMenu
    /* renamed from: a_ */
    public void mo38025a_() {
        int z = m37976z();
        boolean u = m37981u();
        PopupWindowCompat.m34462a(this.f1200h, this.f1207y);
        boolean z2 = true;
        if (!this.f1200h.isShowing()) {
            int i = this.f1204v;
            if (i == -1) {
                i = -1;
            } else if (i == -2) {
                i = m37990n().getWidth();
            }
            int i2 = this.f1203u;
            if (i2 == -1) {
                z = -1;
            } else if (i2 != -2) {
                z = i2;
            }
            this.f1200h.setWidth(i);
            this.f1200h.setHeight(z);
            m38006e(true);
            this.f1200h.setOutsideTouchable(!this.f1181F && !this.f1180E);
            this.f1200h.setTouchInterceptor(this.f1189N);
            if (this.f1178C) {
                PopupWindowCompat.m34460a(this.f1200h, this.f1177B);
            }
            if (Build.VERSION.SDK_INT <= 28) {
                Method method = f1175r;
                if (method != null) {
                    try {
                        method.invoke(this.f1200h, this.f1194S);
                    } catch (Exception e) {
                        Log.e(f1163a, "Could not invoke setEpicenterBounds on PopupWindow", e);
                    }
                }
            } else {
                this.f1200h.setEpicenterBounds(this.f1194S);
            }
            PopupWindowCompat.m34461a(this.f1200h, m37990n(), this.f1205w, this.f1206x, this.f1179D);
            this.f1196d.setSelection(-1);
            if (!this.f1195T || this.f1196d.isInTouchMode()) {
                m37982t();
            }
            if (!this.f1195T) {
                this.f1199g.post(this.f1191P);
            }
        } else if (ViewCompat.m35270ai(m37990n())) {
            int i3 = this.f1204v;
            if (i3 == -1) {
                i3 = -1;
            } else if (i3 == -2) {
                i3 = m37990n().getWidth();
            }
            int i4 = this.f1203u;
            if (i4 == -1) {
                if (!u) {
                    z = -1;
                }
                if (u) {
                    this.f1200h.setWidth(this.f1204v == -1 ? -1 : 0);
                    this.f1200h.setHeight(0);
                } else {
                    this.f1200h.setWidth(this.f1204v == -1 ? -1 : 0);
                    this.f1200h.setHeight(-1);
                }
            } else if (i4 != -2) {
                z = i4;
            }
            PopupWindow popupWindow = this.f1200h;
            if (this.f1181F || this.f1180E) {
                z2 = false;
            }
            popupWindow.setOutsideTouchable(z2);
            this.f1200h.update(m37990n(), this.f1205w, this.f1206x, i3 < 0 ? -1 : i3, z < 0 ? -1 : z);
        }
    }

    @Override // androidx.appcompat.view.menu.ShowableListMenu
    /* renamed from: d */
    public void mo38012d() {
        this.f1200h.dismiss();
        m38002h();
        this.f1200h.setContentView(null);
        this.f1196d = null;
        this.f1199g.removeCallbacks(this.f1198f);
    }

    /* renamed from: a */
    public void m38027a(@Nullable PopupWindow.OnDismissListener onDismissListener) {
        this.f1200h.setOnDismissListener(onDismissListener);
    }

    /* renamed from: h */
    private void m38002h() {
        View view = this.f1182G;
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.f1182G);
            }
        }
    }

    /* renamed from: l */
    public void m37993l(int i) {
        this.f1200h.setInputMethodMode(i);
    }

    /* renamed from: s */
    public int m37983s() {
        return this.f1200h.getInputMethodMode();
    }

    /* renamed from: m */
    public void m37991m(int i) {
        DropDownListView qVar = this.f1196d;
        if (mo38008e() && qVar != null) {
            qVar.setListSelectionHidden(false);
            qVar.setSelection(i);
            if (qVar.getChoiceMode() != 0) {
                qVar.setItemChecked(i, true);
            }
        }
    }

    /* renamed from: t */
    public void m37982t() {
        DropDownListView qVar = this.f1196d;
        if (qVar != null) {
            qVar.setListSelectionHidden(true);
            qVar.requestLayout();
        }
    }

    @Override // androidx.appcompat.view.menu.ShowableListMenu
    /* renamed from: e */
    public boolean mo38008e() {
        return this.f1200h.isShowing();
    }

    /* renamed from: u */
    public boolean m37981u() {
        return this.f1200h.getInputMethodMode() == 2;
    }

    /* renamed from: n */
    public boolean m37989n(int i) {
        if (!mo38008e()) {
            return false;
        }
        if (this.f1187L == null) {
            return true;
        }
        DropDownListView qVar = this.f1196d;
        this.f1187L.onItemClick(qVar, qVar.getChildAt(i - qVar.getFirstVisiblePosition()), i, qVar.getAdapter().getItemId(i));
        return true;
    }

    @Nullable
    /* renamed from: v */
    public Object m37980v() {
        if (!mo38008e()) {
            return null;
        }
        return this.f1196d.getSelectedItem();
    }

    /* renamed from: w */
    public int m37979w() {
        if (!mo38008e()) {
            return -1;
        }
        return this.f1196d.getSelectedItemPosition();
    }

    /* renamed from: x */
    public long m37978x() {
        if (!mo38008e()) {
            return Long.MIN_VALUE;
        }
        return this.f1196d.getSelectedItemId();
    }

    @Nullable
    /* renamed from: y */
    public View m37977y() {
        if (!mo38008e()) {
            return null;
        }
        return this.f1196d.getSelectedView();
    }

    @Override // androidx.appcompat.view.menu.ShowableListMenu
    @Nullable
    /* renamed from: b_ */
    public ListView mo38018b_() {
        return this.f1196d;
    }

    @NonNull
    /* renamed from: a */
    DropDownListView mo37974a(Context context, boolean z) {
        return new DropDownListView(context, z);
    }

    /* renamed from: o */
    void m37987o(int i) {
        this.f1197e = i;
    }

    /* renamed from: a */
    public boolean m38034a(int i, @NonNull KeyEvent keyEvent) {
        int i2;
        if (mo38008e() && i != 62 && (this.f1196d.getSelectedItemPosition() >= 0 || !m38016c(i))) {
            int selectedItemPosition = this.f1196d.getSelectedItemPosition();
            boolean z = !this.f1200h.isAboveAnchor();
            ListAdapter listAdapter = this.f1202t;
            int i3 = Integer.MAX_VALUE;
            if (listAdapter != null) {
                boolean areAllItemsEnabled = listAdapter.areAllItemsEnabled();
                i3 = areAllItemsEnabled ? 0 : this.f1196d.mo37505a(0, true);
                if (areAllItemsEnabled) {
                    i2 = listAdapter.getCount() - 1;
                } else {
                    i2 = this.f1196d.mo37505a(listAdapter.getCount() - 1, false);
                }
            } else {
                i2 = Integer.MIN_VALUE;
            }
            if ((!z || i != 19 || selectedItemPosition > i3) && (z || i != 20 || selectedItemPosition < i2)) {
                this.f1196d.setListSelectionHidden(false);
                if (this.f1196d.onKeyDown(i, keyEvent)) {
                    this.f1200h.setInputMethodMode(2);
                    this.f1196d.requestFocusFromTouch();
                    mo38025a_();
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
                m37982t();
                this.f1200h.setInputMethodMode(1);
                mo38025a_();
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    public boolean m38022b(int i, @NonNull KeyEvent keyEvent) {
        if (!mo38008e() || this.f1196d.getSelectedItemPosition() < 0) {
            return false;
        }
        boolean onKeyUp = this.f1196d.onKeyUp(i, keyEvent);
        if (onKeyUp && m38016c(i)) {
            mo38012d();
        }
        return onKeyUp;
    }

    /* renamed from: c */
    public boolean m38015c(int i, @NonNull KeyEvent keyEvent) {
        if (i != 4 || !mo38008e()) {
            return false;
        }
        View view = this.f1185J;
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
            mo38012d();
            return true;
        }
    }

    /* renamed from: d */
    public View.OnTouchListener m38010d(View view) {
        return new ForwardingListener(view) { // from class: androidx.appcompat.widget.ListPopupWindow.1
            /* renamed from: e */
            public ListPopupWindow mo37473a() {
                return ListPopupWindow.this;
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: z */
    private int m37976z() {
        int i;
        int i2;
        int i3;
        int i4;
        boolean z = true;
        if (this.f1196d == null) {
            Context context = this.f1201s;
            this.f1192Q = new Runnable() { // from class: androidx.appcompat.widget.ListPopupWindow.2
                @Override // java.lang.Runnable
                public void run() {
                    View n = ListPopupWindow.this.m37990n();
                    if (n != null && n.getWindowToken() != null) {
                        ListPopupWindow.this.mo38025a_();
                    }
                }
            };
            this.f1196d = mo37974a(context, !this.f1195T);
            Drawable drawable = this.f1186K;
            if (drawable != null) {
                this.f1196d.setSelector(drawable);
            }
            this.f1196d.setAdapter(this.f1202t);
            this.f1196d.setOnItemClickListener(this.f1187L);
            this.f1196d.setFocusable(true);
            this.f1196d.setFocusableInTouchMode(true);
            this.f1196d.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() { // from class: androidx.appcompat.widget.ListPopupWindow.3
                @Override // android.widget.AdapterView.OnItemSelectedListener
                public void onNothingSelected(AdapterView<?> adapterView) {
                }

                @Override // android.widget.AdapterView.OnItemSelectedListener
                public void onItemSelected(AdapterView<?> adapterView, View view, int i5, long j) {
                    DropDownListView qVar;
                    if (i5 != -1 && (qVar = ListPopupWindow.this.f1196d) != null) {
                        qVar.setListSelectionHidden(false);
                    }
                }
            });
            this.f1196d.setOnScrollListener(this.f1190O);
            AdapterView.OnItemSelectedListener onItemSelectedListener = this.f1188M;
            if (onItemSelectedListener != null) {
                this.f1196d.setOnItemSelectedListener(onItemSelectedListener);
            }
            DropDownListView qVar = this.f1196d;
            View view = this.f1182G;
            if (view != null) {
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0, 1.0f);
                switch (this.f1183H) {
                    case 0:
                        linearLayout.addView(view);
                        linearLayout.addView(qVar, layoutParams);
                        break;
                    case 1:
                        linearLayout.addView(qVar, layoutParams);
                        linearLayout.addView(view);
                        break;
                    default:
                        Log.e(f1163a, "Invalid hint position " + this.f1183H);
                        break;
                }
                int i5 = this.f1204v;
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
            this.f1200h.setContentView(qVar);
        } else {
            ViewGroup viewGroup = (ViewGroup) this.f1200h.getContentView();
            View view2 = this.f1182G;
            if (view2 != null) {
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) view2.getLayoutParams();
                i = view2.getMeasuredHeight() + layoutParams3.topMargin + layoutParams3.bottomMargin;
            } else {
                i = 0;
            }
        }
        Drawable background = this.f1200h.getBackground();
        if (background != null) {
            background.getPadding(this.f1193R);
            i2 = this.f1193R.top + this.f1193R.bottom;
            if (!this.f1208z) {
                this.f1206x = -this.f1193R.top;
            }
        } else {
            this.f1193R.setEmpty();
            i2 = 0;
        }
        if (this.f1200h.getInputMethodMode() != 2) {
            z = false;
        }
        int a = m38031a(m37990n(), this.f1206x, z);
        if (this.f1180E || this.f1203u == -1) {
            return a + i2;
        }
        int i6 = this.f1204v;
        switch (i6) {
            case -2:
                i3 = View.MeasureSpec.makeMeasureSpec(this.f1201s.getResources().getDisplayMetrics().widthPixels - (this.f1193R.left + this.f1193R.right), Integer.MIN_VALUE);
                break;
            case -1:
                i3 = View.MeasureSpec.makeMeasureSpec(this.f1201s.getResources().getDisplayMetrics().widthPixels - (this.f1193R.left + this.f1193R.right), 1073741824);
                break;
            default:
                i3 = View.MeasureSpec.makeMeasureSpec(i6, 1073741824);
                break;
        }
        int a2 = this.f1196d.mo37508a(i3, 0, -1, a - i, -1);
        if (a2 > 0) {
            i += i2 + this.f1196d.getPaddingTop() + this.f1196d.getPaddingBottom();
        }
        return a2 + i;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: d */
    public void m38009d(boolean z) {
        this.f1178C = true;
        this.f1177B = z;
    }

    /* renamed from: androidx.appcompat.widget.ListPopupWindow$b */
    /* loaded from: classes.dex */
    private class C0202b extends DataSetObserver {
        C0202b() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            if (ListPopupWindow.this.mo38008e()) {
                ListPopupWindow.this.mo38025a_();
            }
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            ListPopupWindow.this.mo38012d();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.appcompat.widget.ListPopupWindow$a */
    /* loaded from: classes.dex */
    public class RunnableC0201a implements Runnable {
        RunnableC0201a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ListPopupWindow.this.m37982t();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.appcompat.widget.ListPopupWindow$e */
    /* loaded from: classes.dex */
    public class RunnableC0205e implements Runnable {
        RunnableC0205e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ListPopupWindow.this.f1196d != null && ViewCompat.m35270ai(ListPopupWindow.this.f1196d) && ListPopupWindow.this.f1196d.getCount() > ListPopupWindow.this.f1196d.getChildCount() && ListPopupWindow.this.f1196d.getChildCount() <= ListPopupWindow.this.f1197e) {
                ListPopupWindow.this.f1200h.setInputMethodMode(2);
                ListPopupWindow.this.mo38025a_();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.appcompat.widget.ListPopupWindow$d */
    /* loaded from: classes.dex */
    public class View$OnTouchListenerC0204d implements View.OnTouchListener {
        View$OnTouchListenerC0204d() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            int action = motionEvent.getAction();
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            if (action == 0 && ListPopupWindow.this.f1200h != null && ListPopupWindow.this.f1200h.isShowing() && x >= 0 && x < ListPopupWindow.this.f1200h.getWidth() && y >= 0 && y < ListPopupWindow.this.f1200h.getHeight()) {
                ListPopupWindow.this.f1199g.postDelayed(ListPopupWindow.this.f1198f, 250L);
                return false;
            } else if (action != 1) {
                return false;
            } else {
                ListPopupWindow.this.f1199g.removeCallbacks(ListPopupWindow.this.f1198f);
                return false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.appcompat.widget.ListPopupWindow$c */
    /* loaded from: classes.dex */
    public class C0203c implements AbsListView.OnScrollListener {
        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i, int i2, int i3) {
        }

        C0203c() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i) {
            if (i == 1 && !ListPopupWindow.this.m37981u() && ListPopupWindow.this.f1200h.getContentView() != null) {
                ListPopupWindow.this.f1199g.removeCallbacks(ListPopupWindow.this.f1198f);
                ListPopupWindow.this.f1198f.run();
            }
        }
    }

    /* renamed from: e */
    private void m38006e(boolean z) {
        if (Build.VERSION.SDK_INT <= 28) {
            Method method = f1173p;
            if (method != null) {
                try {
                    method.invoke(this.f1200h, Boolean.valueOf(z));
                } catch (Exception unused) {
                    Log.i(f1163a, "Could not call setClipToScreenEnabled() on PopupWindow. Oh well.");
                }
            }
        } else {
            this.f1200h.setIsClippedToScreen(z);
        }
    }

    /* renamed from: a */
    private int m38031a(View view, int i, boolean z) {
        if (Build.VERSION.SDK_INT > 23) {
            return this.f1200h.getMaxAvailableHeight(view, i, z);
        }
        Method method = f1174q;
        if (method != null) {
            try {
                return ((Integer) method.invoke(this.f1200h, view, Integer.valueOf(i), Boolean.valueOf(z))).intValue();
            } catch (Exception unused) {
                Log.i(f1163a, "Could not call getMaxAvailableHeightMethod(View, int, boolean) on PopupWindow. Using the public version.");
            }
        }
        return this.f1200h.getMaxAvailableHeight(view, i);
    }
}
