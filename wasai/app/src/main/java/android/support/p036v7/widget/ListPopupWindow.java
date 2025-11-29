package android.support.p036v7.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.support.p025v4.view.ViewCompat;
import android.support.p025v4.widget.PopupWindowCompat;
import android.support.p036v7.p037a.C0512a;
import android.support.p036v7.view.menu.ShowableListMenu;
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
import com.zhihu.matisse.filter.Filter;
import java.lang.reflect.Method;
import org.apache.mina.proxy.handlers.http.ntlm.NTLMConstants;

/* renamed from: android.support.v7.widget.av */
/* loaded from: classes.dex */
public class ListPopupWindow implements ShowableListMenu {

    /* renamed from: a */
    private static Method f3966a;

    /* renamed from: b */
    private static Method f3967b;

    /* renamed from: h */
    private static Method f3968h;

    /* renamed from: A */
    private Drawable f3969A;

    /* renamed from: B */
    private AdapterView.OnItemClickListener f3970B;

    /* renamed from: C */
    private AdapterView.OnItemSelectedListener f3971C;

    /* renamed from: D */
    private final View$OnTouchListenerC0752d f3972D;

    /* renamed from: E */
    private final C0751c f3973E;

    /* renamed from: F */
    private final RunnableC0749a f3974F;

    /* renamed from: G */
    private Runnable f3975G;

    /* renamed from: H */
    private final Rect f3976H;

    /* renamed from: I */
    private Rect f3977I;

    /* renamed from: J */
    private boolean f3978J;

    /* renamed from: c */
    DropDownListView f3979c;

    /* renamed from: d */
    int f3980d;

    /* renamed from: e */
    final RunnableC0753e f3981e;

    /* renamed from: f */
    final Handler f3982f;

    /* renamed from: g */
    PopupWindow f3983g;

    /* renamed from: i */
    private Context f3984i;

    /* renamed from: j */
    private ListAdapter f3985j;

    /* renamed from: k */
    private int f3986k;

    /* renamed from: l */
    private int f3987l;

    /* renamed from: m */
    private int f3988m;

    /* renamed from: n */
    private int f3989n;

    /* renamed from: o */
    private int f3990o;

    /* renamed from: p */
    private boolean f3991p;

    /* renamed from: q */
    private boolean f3992q;

    /* renamed from: r */
    private boolean f3993r;

    /* renamed from: s */
    private boolean f3994s;

    /* renamed from: t */
    private int f3995t;

    /* renamed from: u */
    private boolean f3996u;

    /* renamed from: v */
    private boolean f3997v;

    /* renamed from: w */
    private View f3998w;

    /* renamed from: x */
    private int f3999x;

    /* renamed from: y */
    private DataSetObserver f4000y;

    /* renamed from: z */
    private View f4001z;

    static {
        try {
            f3966a = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", Boolean.TYPE);
        } catch (NoSuchMethodException unused) {
            Log.i("ListPopupWindow", "Could not find method setClipToScreenEnabled() on PopupWindow. Oh well.");
        }
        try {
            f3967b = PopupWindow.class.getDeclaredMethod("getMaxAvailableHeight", View.class, Integer.TYPE, Boolean.TYPE);
        } catch (NoSuchMethodException unused2) {
            Log.i("ListPopupWindow", "Could not find method getMaxAvailableHeight(View, int, boolean) on PopupWindow. Oh well.");
        }
        try {
            f3968h = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
        } catch (NoSuchMethodException unused3) {
            Log.i("ListPopupWindow", "Could not find method setEpicenterBounds(Rect) on PopupWindow. Oh well.");
        }
    }

    public ListPopupWindow(Context context) {
        this(context, null, C0512a.C0513a.listPopupWindowStyle);
    }

    public ListPopupWindow(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public ListPopupWindow(Context context, AttributeSet attributeSet, int i, int i2) {
        this.f3986k = -2;
        this.f3987l = -2;
        this.f3990o = 1002;
        this.f3992q = true;
        this.f3995t = 0;
        this.f3996u = false;
        this.f3997v = false;
        this.f3980d = Filter.MAX;
        this.f3999x = 0;
        this.f3981e = new RunnableC0753e();
        this.f3972D = new View$OnTouchListenerC0752d();
        this.f3973E = new C0751c();
        this.f3974F = new RunnableC0749a();
        this.f3976H = new Rect();
        this.f3984i = context;
        this.f3982f = new Handler(context.getMainLooper());
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0512a.C0522j.ListPopupWindow, i, i2);
        this.f3988m = obtainStyledAttributes.getDimensionPixelOffset(C0512a.C0522j.ListPopupWindow_android_dropDownHorizontalOffset, 0);
        this.f3989n = obtainStyledAttributes.getDimensionPixelOffset(C0512a.C0522j.ListPopupWindow_android_dropDownVerticalOffset, 0);
        if (this.f3989n != 0) {
            this.f3991p = true;
        }
        obtainStyledAttributes.recycle();
        this.f3983g = new AppCompatPopupWindow(context, attributeSet, i, i2);
        this.f3983g.setInputMethodMode(1);
    }

    /* renamed from: a */
    public void mo21717a(ListAdapter listAdapter) {
        DataSetObserver dataSetObserver = this.f4000y;
        if (dataSetObserver == null) {
            this.f4000y = new C0750b();
        } else {
            ListAdapter listAdapter2 = this.f3985j;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.f3985j = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.f4000y);
        }
        DropDownListView amVar = this.f3979c;
        if (amVar != null) {
            amVar.setAdapter(this.f3985j);
        }
    }

    /* renamed from: a */
    public void m22203a(int i) {
        this.f3999x = i;
    }

    /* renamed from: a */
    public void m22197a(boolean z) {
        this.f3978J = z;
        this.f3983g.setFocusable(z);
    }

    /* renamed from: g */
    public boolean m22182g() {
        return this.f3978J;
    }

    /* renamed from: h */
    public Drawable m22180h() {
        return this.f3983g.getBackground();
    }

    /* renamed from: a */
    public void m22201a(Drawable drawable) {
        this.f3983g.setBackgroundDrawable(drawable);
    }

    /* renamed from: b */
    public void m22195b(int i) {
        this.f3983g.setAnimationStyle(i);
    }

    /* renamed from: i */
    public View m22178i() {
        return this.f4001z;
    }

    /* renamed from: b */
    public void m22194b(View view) {
        this.f4001z = view;
    }

    /* renamed from: j */
    public int m22176j() {
        return this.f3988m;
    }

    /* renamed from: c */
    public void m22191c(int i) {
        this.f3988m = i;
    }

    /* renamed from: k */
    public int m22174k() {
        if (!this.f3991p) {
            return 0;
        }
        return this.f3989n;
    }

    /* renamed from: d */
    public void m22187d(int i) {
        this.f3989n = i;
        this.f3991p = true;
    }

    /* renamed from: a */
    public void m22202a(Rect rect) {
        this.f3977I = rect;
    }

    /* renamed from: e */
    public void m22185e(int i) {
        this.f3995t = i;
    }

    /* renamed from: l */
    public int m22173l() {
        return this.f3987l;
    }

    /* renamed from: f */
    public void m22183f(int i) {
        this.f3987l = i;
    }

    /* renamed from: g */
    public void m22181g(int i) {
        Drawable background = this.f3983g.getBackground();
        if (background != null) {
            background.getPadding(this.f3976H);
            this.f3987l = this.f3976H.left + this.f3976H.right + i;
            return;
        }
        m22183f(i);
    }

    /* renamed from: h */
    public void m22179h(int i) {
        if (i >= 0 || -2 == i || -1 == i) {
            this.f3986k = i;
            return;
        }
        throw new IllegalArgumentException("Invalid height. Must be a positive value, MATCH_PARENT, or WRAP_CONTENT.");
    }

    /* renamed from: a */
    public void m22199a(AdapterView.OnItemClickListener onItemClickListener) {
        this.f3970B = onItemClickListener;
    }

    @Override // android.support.p036v7.view.menu.ShowableListMenu
    /* renamed from: a */
    public void mo21720a() {
        int f = m22184f();
        boolean n = m22171n();
        PopupWindowCompat.m23472a(this.f3983g, this.f3990o);
        boolean z = true;
        if (!this.f3983g.isShowing()) {
            int i = this.f3987l;
            if (i == -1) {
                i = -1;
            } else if (i == -2) {
                i = m22178i().getWidth();
            }
            int i2 = this.f3986k;
            if (i2 == -1) {
                f = -1;
            } else if (i2 != -2) {
                f = i2;
            }
            this.f3983g.setWidth(i);
            this.f3983g.setHeight(f);
            m22189c(true);
            this.f3983g.setOutsideTouchable(!this.f3997v && !this.f3996u);
            this.f3983g.setTouchInterceptor(this.f3972D);
            if (this.f3994s) {
                PopupWindowCompat.m23470a(this.f3983g, this.f3993r);
            }
            Method method = f3968h;
            if (method != null) {
                try {
                    method.invoke(this.f3983g, this.f3977I);
                } catch (Exception e) {
                    Log.e("ListPopupWindow", "Could not invoke setEpicenterBounds on PopupWindow", e);
                }
            }
            PopupWindowCompat.m23471a(this.f3983g, m22178i(), this.f3988m, this.f3989n, this.f3995t);
            this.f3979c.setSelection(-1);
            if (!this.f3978J || this.f3979c.isInTouchMode()) {
                m22172m();
            }
            if (!this.f3978J) {
                this.f3982f.post(this.f3974F);
            }
        } else if (ViewCompat.m23648z(m22178i())) {
            int i3 = this.f3987l;
            if (i3 == -1) {
                i3 = -1;
            } else if (i3 == -2) {
                i3 = m22178i().getWidth();
            }
            int i4 = this.f3986k;
            if (i4 == -1) {
                if (!n) {
                    f = -1;
                }
                if (n) {
                    this.f3983g.setWidth(this.f3987l == -1 ? -1 : 0);
                    this.f3983g.setHeight(0);
                } else {
                    this.f3983g.setWidth(this.f3987l == -1 ? -1 : 0);
                    this.f3983g.setHeight(-1);
                }
            } else if (i4 != -2) {
                f = i4;
            }
            PopupWindow popupWindow = this.f3983g;
            if (this.f3997v || this.f3996u) {
                z = false;
            }
            popupWindow.setOutsideTouchable(z);
            this.f3983g.update(m22178i(), this.f3988m, this.f3989n, i3 < 0 ? -1 : i3, f < 0 ? -1 : f);
        }
    }

    @Override // android.support.p036v7.view.menu.ShowableListMenu
    /* renamed from: c */
    public void mo22192c() {
        this.f3983g.dismiss();
        m22196b();
        this.f3983g.setContentView(null);
        this.f3979c = null;
        this.f3982f.removeCallbacks(this.f3981e);
    }

    /* renamed from: a */
    public void m22198a(PopupWindow.OnDismissListener onDismissListener) {
        this.f3983g.setOnDismissListener(onDismissListener);
    }

    /* renamed from: b */
    private void m22196b() {
        View view = this.f3998w;
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.f3998w);
            }
        }
    }

    /* renamed from: i */
    public void m22177i(int i) {
        this.f3983g.setInputMethodMode(i);
    }

    /* renamed from: j */
    public void m22175j(int i) {
        DropDownListView amVar = this.f3979c;
        if (mo22188d() && amVar != null) {
            amVar.setListSelectionHidden(false);
            amVar.setSelection(i);
            if (amVar.getChoiceMode() != 0) {
                amVar.setItemChecked(i, true);
            }
        }
    }

    /* renamed from: m */
    public void m22172m() {
        DropDownListView amVar = this.f3979c;
        if (amVar != null) {
            amVar.setListSelectionHidden(true);
            amVar.requestLayout();
        }
    }

    @Override // android.support.p036v7.view.menu.ShowableListMenu
    /* renamed from: d */
    public boolean mo22188d() {
        return this.f3983g.isShowing();
    }

    /* renamed from: n */
    public boolean m22171n() {
        return this.f3983g.getInputMethodMode() == 2;
    }

    @Override // android.support.p036v7.view.menu.ShowableListMenu
    /* renamed from: e */
    public ListView mo22186e() {
        return this.f3979c;
    }

    /* renamed from: a */
    DropDownListView mo22169a(Context context, boolean z) {
        return new DropDownListView(context, z);
    }

    /* renamed from: c */
    public View.OnTouchListener m22190c(View view) {
        return new ForwardingListener(view) { // from class: android.support.v7.widget.av.1
            /* renamed from: e */
            public ListPopupWindow mo21722a() {
                return ListPopupWindow.this;
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: f */
    private int m22184f() {
        int i;
        int i2;
        int i3;
        int i4;
        boolean z = true;
        if (this.f3979c == null) {
            Context context = this.f3984i;
            this.f3975G = new Runnable() { // from class: android.support.v7.widget.av.2
                @Override // java.lang.Runnable
                public void run() {
                    View i5 = ListPopupWindow.this.m22178i();
                    if (i5 != null && i5.getWindowToken() != null) {
                        ListPopupWindow.this.mo21720a();
                    }
                }
            };
            this.f3979c = mo22169a(context, !this.f3978J);
            Drawable drawable = this.f3969A;
            if (drawable != null) {
                this.f3979c.setSelector(drawable);
            }
            this.f3979c.setAdapter(this.f3985j);
            this.f3979c.setOnItemClickListener(this.f3970B);
            this.f3979c.setFocusable(true);
            this.f3979c.setFocusableInTouchMode(true);
            this.f3979c.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() { // from class: android.support.v7.widget.av.3
                @Override // android.widget.AdapterView.OnItemSelectedListener
                public void onNothingSelected(AdapterView<?> adapterView) {
                }

                @Override // android.widget.AdapterView.OnItemSelectedListener
                public void onItemSelected(AdapterView<?> adapterView, View view, int i5, long j) {
                    DropDownListView amVar;
                    if (i5 != -1 && (amVar = ListPopupWindow.this.f3979c) != null) {
                        amVar.setListSelectionHidden(false);
                    }
                }
            });
            this.f3979c.setOnScrollListener(this.f3973E);
            AdapterView.OnItemSelectedListener onItemSelectedListener = this.f3971C;
            if (onItemSelectedListener != null) {
                this.f3979c.setOnItemSelectedListener(onItemSelectedListener);
            }
            DropDownListView amVar = this.f3979c;
            View view = this.f3998w;
            if (view != null) {
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0, 1.0f);
                switch (this.f3999x) {
                    case 0:
                        linearLayout.addView(view);
                        linearLayout.addView(amVar, layoutParams);
                        break;
                    case 1:
                        linearLayout.addView(amVar, layoutParams);
                        linearLayout.addView(view);
                        break;
                    default:
                        Log.e("ListPopupWindow", "Invalid hint position " + this.f3999x);
                        break;
                }
                int i5 = this.f3987l;
                if (i5 >= 0) {
                    i4 = Integer.MIN_VALUE;
                } else {
                    i5 = 0;
                    i4 = 0;
                }
                view.measure(View.MeasureSpec.makeMeasureSpec(i5, i4), 0);
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) view.getLayoutParams();
                i = view.getMeasuredHeight() + layoutParams2.topMargin + layoutParams2.bottomMargin;
                amVar = linearLayout;
            } else {
                i = 0;
            }
            this.f3983g.setContentView(amVar);
        } else {
            ViewGroup viewGroup = (ViewGroup) this.f3983g.getContentView();
            View view2 = this.f3998w;
            if (view2 != null) {
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) view2.getLayoutParams();
                i = view2.getMeasuredHeight() + layoutParams3.topMargin + layoutParams3.bottomMargin;
            } else {
                i = 0;
            }
        }
        Drawable background = this.f3983g.getBackground();
        if (background != null) {
            background.getPadding(this.f3976H);
            i2 = this.f3976H.top + this.f3976H.bottom;
            if (!this.f3991p) {
                this.f3989n = -this.f3976H.top;
            }
        } else {
            this.f3976H.setEmpty();
            i2 = 0;
        }
        if (this.f3983g.getInputMethodMode() != 2) {
            z = false;
        }
        int a = m22200a(m22178i(), this.f3989n, z);
        if (this.f3996u || this.f3986k == -1) {
            return a + i2;
        }
        int i6 = this.f3987l;
        switch (i6) {
            case -2:
                i3 = View.MeasureSpec.makeMeasureSpec(this.f3984i.getResources().getDisplayMetrics().widthPixels - (this.f3976H.left + this.f3976H.right), Integer.MIN_VALUE);
                break;
            case -1:
                i3 = View.MeasureSpec.makeMeasureSpec(this.f3984i.getResources().getDisplayMetrics().widthPixels - (this.f3976H.left + this.f3976H.right), NTLMConstants.FLAG_NEGOTIATE_KEY_EXCHANGE);
                break;
            default:
                i3 = View.MeasureSpec.makeMeasureSpec(i6, NTLMConstants.FLAG_NEGOTIATE_KEY_EXCHANGE);
                break;
        }
        int a2 = this.f3979c.mo22162a(i3, 0, -1, a - i, -1);
        if (a2 > 0) {
            i += i2 + this.f3979c.getPaddingTop() + this.f3979c.getPaddingBottom();
        }
        return a2 + i;
    }

    /* renamed from: b */
    public void m22193b(boolean z) {
        this.f3994s = true;
        this.f3993r = z;
    }

    /* compiled from: ListPopupWindow.java */
    /* renamed from: android.support.v7.widget.av$b */
    /* loaded from: classes.dex */
    private class C0750b extends DataSetObserver {
        C0750b() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            if (ListPopupWindow.this.mo22188d()) {
                ListPopupWindow.this.mo21720a();
            }
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            ListPopupWindow.this.mo22192c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ListPopupWindow.java */
    /* renamed from: android.support.v7.widget.av$a */
    /* loaded from: classes.dex */
    public class RunnableC0749a implements Runnable {
        RunnableC0749a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ListPopupWindow.this.m22172m();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ListPopupWindow.java */
    /* renamed from: android.support.v7.widget.av$e */
    /* loaded from: classes.dex */
    public class RunnableC0753e implements Runnable {
        RunnableC0753e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ListPopupWindow.this.f3979c != null && ViewCompat.m23648z(ListPopupWindow.this.f3979c) && ListPopupWindow.this.f3979c.getCount() > ListPopupWindow.this.f3979c.getChildCount() && ListPopupWindow.this.f3979c.getChildCount() <= ListPopupWindow.this.f3980d) {
                ListPopupWindow.this.f3983g.setInputMethodMode(2);
                ListPopupWindow.this.mo21720a();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ListPopupWindow.java */
    /* renamed from: android.support.v7.widget.av$d */
    /* loaded from: classes.dex */
    public class View$OnTouchListenerC0752d implements View.OnTouchListener {
        View$OnTouchListenerC0752d() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            int action = motionEvent.getAction();
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            if (action == 0 && ListPopupWindow.this.f3983g != null && ListPopupWindow.this.f3983g.isShowing() && x >= 0 && x < ListPopupWindow.this.f3983g.getWidth() && y >= 0 && y < ListPopupWindow.this.f3983g.getHeight()) {
                ListPopupWindow.this.f3982f.postDelayed(ListPopupWindow.this.f3981e, 250L);
                return false;
            } else if (action != 1) {
                return false;
            } else {
                ListPopupWindow.this.f3982f.removeCallbacks(ListPopupWindow.this.f3981e);
                return false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ListPopupWindow.java */
    /* renamed from: android.support.v7.widget.av$c */
    /* loaded from: classes.dex */
    public class C0751c implements AbsListView.OnScrollListener {
        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i, int i2, int i3) {
        }

        C0751c() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i) {
            if (i == 1 && !ListPopupWindow.this.m22171n() && ListPopupWindow.this.f3983g.getContentView() != null) {
                ListPopupWindow.this.f3982f.removeCallbacks(ListPopupWindow.this.f3981e);
                ListPopupWindow.this.f3981e.run();
            }
        }
    }

    /* renamed from: c */
    private void m22189c(boolean z) {
        Method method = f3966a;
        if (method != null) {
            try {
                method.invoke(this.f3983g, Boolean.valueOf(z));
            } catch (Exception unused) {
                Log.i("ListPopupWindow", "Could not call setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
        }
    }

    /* renamed from: a */
    private int m22200a(View view, int i, boolean z) {
        Method method = f3967b;
        if (method != null) {
            try {
                return ((Integer) method.invoke(this.f3983g, view, Integer.valueOf(i), Boolean.valueOf(z))).intValue();
            } catch (Exception unused) {
                Log.i("ListPopupWindow", "Could not call getMaxAvailableHeightMethod(View, int, boolean) on PopupWindow. Using the public version.");
            }
        }
        return this.f3983g.getMaxAvailableHeight(view, i);
    }
}
