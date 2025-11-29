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
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StyleRes;
import androidx.appcompat.C0072R;
import androidx.appcompat.view.menu.ShowableListMenu;
import androidx.core.view.ViewCompat;
import androidx.core.widget.PopupWindowCompat;
import com.lody.virtual.remote.InstalledAppInfo;
import com.p380ut.device.AidConstants;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public class ListPopupWindow implements ShowableListMenu {

    /* renamed from: a */
    public static Method f1121a;

    /* renamed from: b */
    public static Method f1122b;

    /* renamed from: c */
    public static Method f1123c;

    /* renamed from: A */
    public final PopupTouchInterceptor f1124A;

    /* renamed from: B */
    public final PopupScrollListener f1125B;

    /* renamed from: C */
    public final ListSelectorHider f1126C;

    /* renamed from: D */
    public Runnable f1127D;

    /* renamed from: E */
    public final Handler f1128E;

    /* renamed from: F */
    public final Rect f1129F;

    /* renamed from: G */
    public Rect f1130G;

    /* renamed from: H */
    public boolean f1131H;

    /* renamed from: I */
    public PopupWindow f1132I;

    /* renamed from: d */
    public Context f1133d;

    /* renamed from: e */
    public ListAdapter f1134e;

    /* renamed from: f */
    public DropDownListView f1135f;

    /* renamed from: g */
    public int f1136g;

    /* renamed from: h */
    public int f1137h;

    /* renamed from: i */
    public int f1138i;

    /* renamed from: j */
    public int f1139j;

    /* renamed from: k */
    public int f1140k;

    /* renamed from: l */
    public boolean f1141l;

    /* renamed from: m */
    public boolean f1142m;

    /* renamed from: n */
    public boolean f1143n;

    /* renamed from: o */
    public int f1144o;

    /* renamed from: p */
    public boolean f1145p;

    /* renamed from: q */
    public boolean f1146q;

    /* renamed from: r */
    public int f1147r;

    /* renamed from: s */
    public View f1148s;

    /* renamed from: t */
    public int f1149t;

    /* renamed from: u */
    public DataSetObserver f1150u;

    /* renamed from: v */
    public View f1151v;

    /* renamed from: w */
    public Drawable f1152w;

    /* renamed from: x */
    public AdapterView.OnItemClickListener f1153x;

    /* renamed from: y */
    public AdapterView.OnItemSelectedListener f1154y;

    /* renamed from: z */
    public final ResizePopupRunnable f1155z;

    /* renamed from: androidx.appcompat.widget.ListPopupWindow$1 */
    /* loaded from: classes.dex */
    public class C01481 extends ForwardingListener {
        public final /* synthetic */ ListPopupWindow this$0;

        @Override // androidx.appcompat.widget.ForwardingListener
        /* renamed from: b */
        public ListPopupWindow mo41832b() {
            return this.this$0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class ListSelectorHider implements Runnable {
        public ListSelectorHider() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ListPopupWindow.this.m41855g();
        }
    }

    /* loaded from: classes.dex */
    private class PopupDataSetObserver extends DataSetObserver {
        public PopupDataSetObserver() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            if (ListPopupWindow.this.isShowing()) {
                ListPopupWindow.this.show();
            }
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            ListPopupWindow.this.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class PopupScrollListener implements AbsListView.OnScrollListener {
        public PopupScrollListener() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i, int i2, int i3) {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i) {
            if (i == 1 && !ListPopupWindow.this.m41844n() && ListPopupWindow.this.f1132I.getContentView() != null) {
                ListPopupWindow listPopupWindow = ListPopupWindow.this;
                listPopupWindow.f1128E.removeCallbacks(listPopupWindow.f1155z);
                ListPopupWindow.this.f1155z.run();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class PopupTouchInterceptor implements View.OnTouchListener {
        public PopupTouchInterceptor() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            PopupWindow popupWindow;
            int action = motionEvent.getAction();
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            if (action == 0 && (popupWindow = ListPopupWindow.this.f1132I) != null && popupWindow.isShowing() && x >= 0 && x < ListPopupWindow.this.f1132I.getWidth() && y >= 0 && y < ListPopupWindow.this.f1132I.getHeight()) {
                ListPopupWindow listPopupWindow = ListPopupWindow.this;
                listPopupWindow.f1128E.postDelayed(listPopupWindow.f1155z, 250L);
                return false;
            } else if (action != 1) {
                return false;
            } else {
                ListPopupWindow listPopupWindow2 = ListPopupWindow.this;
                listPopupWindow2.f1128E.removeCallbacks(listPopupWindow2.f1155z);
                return false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class ResizePopupRunnable implements Runnable {
        public ResizePopupRunnable() {
        }

        @Override // java.lang.Runnable
        public void run() {
            DropDownListView dropDownListView = ListPopupWindow.this.f1135f;
            if (dropDownListView != null && ViewCompat.m39667J(dropDownListView) && ListPopupWindow.this.f1135f.getCount() > ListPopupWindow.this.f1135f.getChildCount()) {
                int childCount = ListPopupWindow.this.f1135f.getChildCount();
                ListPopupWindow listPopupWindow = ListPopupWindow.this;
                if (childCount <= listPopupWindow.f1147r) {
                    listPopupWindow.f1132I.setInputMethodMode(2);
                    ListPopupWindow.this.show();
                }
            }
        }
    }

    static {
        if (Build.VERSION.SDK_INT <= 28) {
            try {
                f1121a = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", Boolean.TYPE);
            } catch (NoSuchMethodException unused) {
                Log.i("ListPopupWindow", "Could not find method setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
            try {
                f1123c = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
            } catch (NoSuchMethodException unused2) {
                Log.i("ListPopupWindow", "Could not find method setEpicenterBounds(Rect) on PopupWindow. Oh well.");
            }
        }
        if (Build.VERSION.SDK_INT <= 23) {
            try {
                f1122b = PopupWindow.class.getDeclaredMethod("getMaxAvailableHeight", View.class, Integer.TYPE, Boolean.TYPE);
            } catch (NoSuchMethodException unused3) {
                Log.i("ListPopupWindow", "Could not find method getMaxAvailableHeight(View, int, boolean) on PopupWindow. Oh well.");
            }
        }
    }

    public ListPopupWindow(@NonNull Context context) {
        this(context, null, C0072R.attr.listPopupWindowStyle);
    }

    /* renamed from: a */
    public void mo41868a(@Nullable ListAdapter listAdapter) {
        DataSetObserver dataSetObserver = this.f1150u;
        if (dataSetObserver == null) {
            this.f1150u = new PopupDataSetObserver();
        } else {
            ListAdapter listAdapter2 = this.f1134e;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.f1134e = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.f1150u);
        }
        DropDownListView dropDownListView = this.f1135f;
        if (dropDownListView != null) {
            dropDownListView.setAdapter(this.f1134e);
        }
    }

    /* renamed from: b */
    public void m41865b(int i) {
        this.f1139j = i;
        this.f1141l = true;
    }

    @Nullable
    /* renamed from: c */
    public Drawable m41863c() {
        return this.f1132I.getBackground();
    }

    /* renamed from: d */
    public void m41860d(@StyleRes int i) {
        this.f1132I.setAnimationStyle(i);
    }

    @Override // androidx.appcompat.view.menu.ShowableListMenu
    public void dismiss() {
        this.f1132I.dismiss();
        m41842p();
        this.f1132I.setContentView(null);
        this.f1135f = null;
        this.f1128E.removeCallbacks(this.f1155z);
    }

    /* renamed from: e */
    public void m41858e(int i) {
        Drawable background = this.f1132I.getBackground();
        if (background != null) {
            background.getPadding(this.f1129F);
            Rect rect = this.f1129F;
            this.f1137h = rect.left + rect.right + i;
            return;
        }
        m41848j(i);
    }

    /* renamed from: f */
    public void m41856f(int i) {
        this.f1144o = i;
    }

    /* renamed from: g */
    public void m41854g(int i) {
        this.f1132I.setInputMethodMode(i);
    }

    /* renamed from: h */
    public void m41852h(int i) {
        this.f1149t = i;
    }

    /* renamed from: i */
    public void m41850i(int i) {
        DropDownListView dropDownListView = this.f1135f;
        if (isShowing() && dropDownListView != null) {
            dropDownListView.setListSelectionHidden(false);
            dropDownListView.setSelection(i);
            if (dropDownListView.getChoiceMode() != 0) {
                dropDownListView.setItemChecked(i, true);
            }
        }
    }

    @Override // androidx.appcompat.view.menu.ShowableListMenu
    public boolean isShowing() {
        return this.f1132I.isShowing();
    }

    /* renamed from: j */
    public void m41848j(int i) {
        this.f1137h = i;
    }

    /* renamed from: k */
    public int m41847k() {
        if (!isShowing()) {
            return -1;
        }
        return this.f1135f.getSelectedItemPosition();
    }

    @Nullable
    /* renamed from: l */
    public View m41846l() {
        if (!isShowing()) {
            return null;
        }
        return this.f1135f.getSelectedView();
    }

    /* renamed from: m */
    public int m41845m() {
        return this.f1137h;
    }

    /* renamed from: n */
    public boolean m41844n() {
        return this.f1132I.getInputMethodMode() == 2;
    }

    /* renamed from: o */
    public boolean m41843o() {
        return this.f1131H;
    }

    /* renamed from: p */
    public final void m41842p() {
        View view = this.f1148s;
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.f1148s);
            }
        }
    }

    @Override // androidx.appcompat.view.menu.ShowableListMenu
    public void show() {
        int f = m41857f();
        boolean n = m41844n();
        PopupWindowCompat.m39206a(this.f1132I, this.f1140k);
        boolean z = true;
        if (!this.f1132I.isShowing()) {
            int i = this.f1137h;
            if (i == -1) {
                i = -1;
            } else if (i == -2) {
                i = m41853h().getWidth();
            }
            int i2 = this.f1136g;
            if (i2 == -1) {
                f = -1;
            } else if (i2 != -2) {
                f = i2;
            }
            this.f1132I.setWidth(i);
            this.f1132I.setHeight(f);
            m41862c(true);
            this.f1132I.setOutsideTouchable(!this.f1146q && !this.f1145p);
            this.f1132I.setTouchInterceptor(this.f1124A);
            if (this.f1143n) {
                PopupWindowCompat.m39204a(this.f1132I, this.f1142m);
            }
            if (Build.VERSION.SDK_INT <= 28) {
                Method method = f1123c;
                if (method != null) {
                    try {
                        method.invoke(this.f1132I, this.f1130G);
                    } catch (Exception e) {
                        Log.e("ListPopupWindow", "Could not invoke setEpicenterBounds on PopupWindow", e);
                    }
                }
            } else {
                this.f1132I.setEpicenterBounds(this.f1130G);
            }
            PopupWindowCompat.m39205a(this.f1132I, m41853h(), this.f1138i, this.f1139j, this.f1144o);
            this.f1135f.setSelection(-1);
            if (!this.f1131H || this.f1135f.isInTouchMode()) {
                m41855g();
            }
            if (!this.f1131H) {
                this.f1128E.post(this.f1126C);
            }
        } else if (ViewCompat.m39667J(m41853h())) {
            int i3 = this.f1137h;
            if (i3 == -1) {
                i3 = -1;
            } else if (i3 == -2) {
                i3 = m41853h().getWidth();
            }
            int i4 = this.f1136g;
            if (i4 == -1) {
                if (!n) {
                    f = -1;
                }
                if (n) {
                    this.f1132I.setWidth(this.f1137h == -1 ? -1 : 0);
                    this.f1132I.setHeight(0);
                } else {
                    this.f1132I.setWidth(this.f1137h == -1 ? -1 : 0);
                    this.f1132I.setHeight(-1);
                }
            } else if (i4 != -2) {
                f = i4;
            }
            PopupWindow popupWindow = this.f1132I;
            if (this.f1146q || this.f1145p) {
                z = false;
            }
            popupWindow.setOutsideTouchable(z);
            this.f1132I.update(m41853h(), this.f1138i, this.f1139j, i3 < 0 ? -1 : i3, f < 0 ? -1 : f);
        }
    }

    public ListPopupWindow(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, C0072R.attr.listPopupWindowStyle);
    }

    /* renamed from: c */
    public final void m41862c(boolean z) {
        if (Build.VERSION.SDK_INT <= 28) {
            Method method = f1121a;
            if (method != null) {
                try {
                    method.invoke(this.f1132I, Boolean.valueOf(z));
                } catch (Exception unused) {
                    Log.i("ListPopupWindow", "Could not call setClipToScreenEnabled() on PopupWindow. Oh well.");
                }
            }
        } else {
            this.f1132I.setIsClippedToScreen(z);
        }
    }

    /* renamed from: d */
    public int m41861d() {
        if (!this.f1141l) {
            return 0;
        }
        return this.f1139j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: f */
    public final int m41857f() {
        int i;
        int i2;
        int makeMeasureSpec;
        int i3;
        boolean z = true;
        if (this.f1135f == null) {
            Context context = this.f1133d;
            this.f1127D = new Runnable() { // from class: androidx.appcompat.widget.ListPopupWindow.2
                @Override // java.lang.Runnable
                public void run() {
                    View h = ListPopupWindow.this.m41853h();
                    if (h != null && h.getWindowToken() != null) {
                        ListPopupWindow.this.show();
                    }
                }
            };
            this.f1135f = mo41841a(context, !this.f1131H);
            Drawable drawable = this.f1152w;
            if (drawable != null) {
                this.f1135f.setSelector(drawable);
            }
            this.f1135f.setAdapter(this.f1134e);
            this.f1135f.setOnItemClickListener(this.f1153x);
            this.f1135f.setFocusable(true);
            this.f1135f.setFocusableInTouchMode(true);
            this.f1135f.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() { // from class: androidx.appcompat.widget.ListPopupWindow.3
                @Override // android.widget.AdapterView.OnItemSelectedListener
                public void onItemSelected(AdapterView<?> adapterView, View view, int i4, long j) {
                    DropDownListView dropDownListView;
                    if (i4 != -1 && (dropDownListView = ListPopupWindow.this.f1135f) != null) {
                        dropDownListView.setListSelectionHidden(false);
                    }
                }

                @Override // android.widget.AdapterView.OnItemSelectedListener
                public void onNothingSelected(AdapterView<?> adapterView) {
                }
            });
            this.f1135f.setOnScrollListener(this.f1125B);
            AdapterView.OnItemSelectedListener onItemSelectedListener = this.f1154y;
            if (onItemSelectedListener != null) {
                this.f1135f.setOnItemSelectedListener(onItemSelectedListener);
            }
            DropDownListView dropDownListView = this.f1135f;
            View view = this.f1148s;
            if (view != null) {
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0, 1.0f);
                int i4 = this.f1149t;
                if (i4 == 0) {
                    linearLayout.addView(view);
                    linearLayout.addView(dropDownListView, layoutParams);
                } else if (i4 != 1) {
                    Log.e("ListPopupWindow", "Invalid hint position " + this.f1149t);
                } else {
                    linearLayout.addView(dropDownListView, layoutParams);
                    linearLayout.addView(view);
                }
                int i5 = this.f1137h;
                if (i5 >= 0) {
                    i3 = Integer.MIN_VALUE;
                } else {
                    i5 = 0;
                    i3 = 0;
                }
                view.measure(View.MeasureSpec.makeMeasureSpec(i5, i3), 0);
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) view.getLayoutParams();
                i = view.getMeasuredHeight() + layoutParams2.topMargin + layoutParams2.bottomMargin;
                dropDownListView = linearLayout;
            } else {
                i = 0;
            }
            this.f1132I.setContentView(dropDownListView);
        } else {
            ViewGroup viewGroup = (ViewGroup) this.f1132I.getContentView();
            View view2 = this.f1148s;
            if (view2 != null) {
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) view2.getLayoutParams();
                i = view2.getMeasuredHeight() + layoutParams3.topMargin + layoutParams3.bottomMargin;
            } else {
                i = 0;
            }
        }
        Drawable background = this.f1132I.getBackground();
        if (background != null) {
            background.getPadding(this.f1129F);
            Rect rect = this.f1129F;
            int i6 = rect.top;
            i2 = rect.bottom + i6;
            if (!this.f1141l) {
                this.f1139j = -i6;
            }
        } else {
            this.f1129F.setEmpty();
            i2 = 0;
        }
        if (this.f1132I.getInputMethodMode() != 2) {
            z = false;
        }
        int a = m41870a(m41853h(), this.f1139j, z);
        if (this.f1145p || this.f1136g == -1) {
            return a + i2;
        }
        int i7 = this.f1137h;
        if (i7 == -2) {
            int i8 = this.f1133d.getResources().getDisplayMetrics().widthPixels;
            Rect rect2 = this.f1129F;
            makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i8 - (rect2.left + rect2.right), Integer.MIN_VALUE);
        } else if (i7 != -1) {
            makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i7, InstalledAppInfo.FLAG_ENABLED_XPOSED_MODULE);
        } else {
            int i9 = this.f1133d.getResources().getDisplayMetrics().widthPixels;
            Rect rect3 = this.f1129F;
            makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i9 - (rect3.left + rect3.right), InstalledAppInfo.FLAG_ENABLED_XPOSED_MODULE);
        }
        int a2 = this.f1135f.m41914a(makeMeasureSpec, 0, -1, a - i, -1);
        if (a2 > 0) {
            i += i2 + this.f1135f.getPaddingTop() + this.f1135f.getPaddingBottom();
        }
        return a2 + i;
    }

    /* renamed from: g */
    public void m41855g() {
        DropDownListView dropDownListView = this.f1135f;
        if (dropDownListView != null) {
            dropDownListView.setListSelectionHidden(true);
            dropDownListView.requestLayout();
        }
    }

    @Nullable
    /* renamed from: h */
    public View m41853h() {
        return this.f1151v;
    }

    /* renamed from: j */
    public long m41849j() {
        if (!isShowing()) {
            return Long.MIN_VALUE;
        }
        return this.f1135f.getSelectedItemId();
    }

    public ListPopupWindow(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i) {
        this(context, attributeSet, i, 0);
    }

    /* renamed from: b */
    public void m41864b(boolean z) {
        this.f1143n = true;
        this.f1142m = z;
    }

    public ListPopupWindow(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i, @StyleRes int i2) {
        this.f1136g = -2;
        this.f1137h = -2;
        this.f1140k = AidConstants.EVENT_REQUEST_FAILED;
        this.f1144o = 0;
        this.f1145p = false;
        this.f1146q = false;
        this.f1147r = Integer.MAX_VALUE;
        this.f1149t = 0;
        this.f1155z = new ResizePopupRunnable();
        this.f1124A = new PopupTouchInterceptor();
        this.f1125B = new PopupScrollListener();
        this.f1126C = new ListSelectorHider();
        this.f1129F = new Rect();
        this.f1133d = context;
        this.f1128E = new Handler(context.getMainLooper());
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0072R.styleable.ListPopupWindow, i, i2);
        this.f1138i = obtainStyledAttributes.getDimensionPixelOffset(C0072R.styleable.ListPopupWindow_android_dropDownHorizontalOffset, 0);
        this.f1139j = obtainStyledAttributes.getDimensionPixelOffset(C0072R.styleable.ListPopupWindow_android_dropDownVerticalOffset, 0);
        if (this.f1139j != 0) {
            this.f1141l = true;
        }
        obtainStyledAttributes.recycle();
        this.f1132I = new AppCompatPopupWindow(context, attributeSet, i, i2);
        this.f1132I.setInputMethodMode(1);
    }

    @Override // androidx.appcompat.view.menu.ShowableListMenu
    @Nullable
    /* renamed from: e */
    public ListView mo41859e() {
        return this.f1135f;
    }

    @Nullable
    /* renamed from: i */
    public Object m41851i() {
        if (!isShowing()) {
            return null;
        }
        return this.f1135f.getSelectedItem();
    }

    /* renamed from: a */
    public void m41866a(boolean z) {
        this.f1131H = z;
        this.f1132I.setFocusable(z);
    }

    /* renamed from: a */
    public void m41872a(@Nullable Drawable drawable) {
        this.f1132I.setBackgroundDrawable(drawable);
    }

    /* renamed from: a */
    public void m41871a(@Nullable View view) {
        this.f1151v = view;
    }

    /* renamed from: a */
    public int m41875a() {
        return this.f1138i;
    }

    /* renamed from: a */
    public void m41874a(int i) {
        this.f1138i = i;
    }

    /* renamed from: a */
    public void m41873a(@Nullable Rect rect) {
        this.f1130G = rect != null ? new Rect(rect) : null;
    }

    /* renamed from: a */
    public void m41869a(@Nullable AdapterView.OnItemClickListener onItemClickListener) {
        this.f1153x = onItemClickListener;
    }

    /* renamed from: a */
    public void m41867a(@Nullable PopupWindow.OnDismissListener onDismissListener) {
        this.f1132I.setOnDismissListener(onDismissListener);
    }

    @NonNull
    /* renamed from: a */
    public DropDownListView mo41841a(Context context, boolean z) {
        return new DropDownListView(context, z);
    }

    /* renamed from: a */
    public final int m41870a(View view, int i, boolean z) {
        if (Build.VERSION.SDK_INT > 23) {
            return this.f1132I.getMaxAvailableHeight(view, i, z);
        }
        Method method = f1122b;
        if (method != null) {
            try {
                return ((Integer) method.invoke(this.f1132I, view, Integer.valueOf(i), Boolean.valueOf(z))).intValue();
            } catch (Exception unused) {
                Log.i("ListPopupWindow", "Could not call getMaxAvailableHeightMethod(View, int, boolean) on PopupWindow. Using the public version.");
            }
        }
        return this.f1132I.getMaxAvailableHeight(view, i);
    }
}
