package android.support.p036v7.app;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.support.p025v4.view.ViewCompat;
import android.support.p025v4.widget.NestedScrollView;
import android.support.p036v7.p037a.C0512a;
import android.support.p036v7.widget.LinearLayoutCompat;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.Window;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckedTextView;
import android.widget.CursorAdapter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.SimpleCursorAdapter;
import android.widget.TextView;
import java.lang.ref.WeakReference;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: android.support.v7.app.AlertController */
/* loaded from: classes.dex */
public class AlertController {

    /* renamed from: A */
    private int f2650A;

    /* renamed from: C */
    private CharSequence f2652C;

    /* renamed from: D */
    private Drawable f2653D;

    /* renamed from: E */
    private CharSequence f2654E;

    /* renamed from: F */
    private Drawable f2655F;

    /* renamed from: G */
    private CharSequence f2656G;

    /* renamed from: H */
    private Drawable f2657H;

    /* renamed from: J */
    private Drawable f2659J;

    /* renamed from: K */
    private ImageView f2660K;

    /* renamed from: L */
    private TextView f2661L;

    /* renamed from: M */
    private TextView f2662M;

    /* renamed from: N */
    private View f2663N;

    /* renamed from: O */
    private int f2664O;

    /* renamed from: P */
    private int f2665P;

    /* renamed from: Q */
    private boolean f2666Q;

    /* renamed from: a */
    final AppCompatDialog f2669a;

    /* renamed from: b */
    ListView f2670b;

    /* renamed from: c */
    Button f2671c;

    /* renamed from: d */
    Message f2672d;

    /* renamed from: e */
    Button f2673e;

    /* renamed from: f */
    Message f2674f;

    /* renamed from: g */
    Button f2675g;

    /* renamed from: h */
    Message f2676h;

    /* renamed from: i */
    NestedScrollView f2677i;

    /* renamed from: j */
    ListAdapter f2678j;

    /* renamed from: l */
    int f2680l;

    /* renamed from: m */
    int f2681m;

    /* renamed from: n */
    int f2682n;

    /* renamed from: o */
    int f2683o;

    /* renamed from: p */
    Handler f2684p;

    /* renamed from: q */
    private final Context f2685q;

    /* renamed from: r */
    private final Window f2686r;

    /* renamed from: s */
    private final int f2687s;

    /* renamed from: t */
    private CharSequence f2688t;

    /* renamed from: u */
    private CharSequence f2689u;

    /* renamed from: v */
    private View f2690v;

    /* renamed from: w */
    private int f2691w;

    /* renamed from: x */
    private int f2692x;

    /* renamed from: y */
    private int f2693y;

    /* renamed from: z */
    private int f2694z;

    /* renamed from: B */
    private boolean f2651B = false;

    /* renamed from: I */
    private int f2658I = 0;

    /* renamed from: k */
    int f2679k = -1;

    /* renamed from: R */
    private int f2667R = 0;

    /* renamed from: S */
    private final View.OnClickListener f2668S = new View.OnClickListener() { // from class: android.support.v7.app.AlertController.1
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Message message;
            if (view == AlertController.this.f2671c && AlertController.this.f2672d != null) {
                message = Message.obtain(AlertController.this.f2672d);
            } else if (view != AlertController.this.f2673e || AlertController.this.f2674f == null) {
                message = (view != AlertController.this.f2675g || AlertController.this.f2676h == null) ? null : Message.obtain(AlertController.this.f2676h);
            } else {
                message = Message.obtain(AlertController.this.f2674f);
            }
            if (message != null) {
                message.sendToTarget();
            }
            AlertController.this.f2684p.obtainMessage(1, AlertController.this.f2669a).sendToTarget();
        }
    };

    /* renamed from: android.support.v7.app.AlertController$b */
    /* loaded from: classes.dex */
    private static final class HandlerC0534b extends Handler {

        /* renamed from: a */
        private WeakReference<DialogInterface> f2764a;

        public HandlerC0534b(DialogInterface dialogInterface) {
            this.f2764a = new WeakReference<>(dialogInterface);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i = message.what;
            if (i != 1) {
                switch (i) {
                    case -3:
                    case -2:
                    case -1:
                        ((DialogInterface.OnClickListener) message.obj).onClick(this.f2764a.get(), message.what);
                        return;
                    default:
                        return;
                }
            } else {
                ((DialogInterface) message.obj).dismiss();
            }
        }
    }

    /* renamed from: a */
    private static boolean m23385a(Context context) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(C0512a.C0513a.alertDialogCenterButtons, typedValue, true);
        return typedValue.data != 0;
    }

    public AlertController(Context context, AppCompatDialog gVar, Window window) {
        this.f2685q = context;
        this.f2669a = gVar;
        this.f2686r = window;
        this.f2684p = new HandlerC0534b(gVar);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(null, C0512a.C0522j.AlertDialog, C0512a.C0513a.alertDialogStyle, 0);
        this.f2664O = obtainStyledAttributes.getResourceId(C0512a.C0522j.AlertDialog_android_layout, 0);
        this.f2665P = obtainStyledAttributes.getResourceId(C0512a.C0522j.AlertDialog_buttonPanelSideLayout, 0);
        this.f2680l = obtainStyledAttributes.getResourceId(C0512a.C0522j.AlertDialog_listLayout, 0);
        this.f2681m = obtainStyledAttributes.getResourceId(C0512a.C0522j.AlertDialog_multiChoiceItemLayout, 0);
        this.f2682n = obtainStyledAttributes.getResourceId(C0512a.C0522j.AlertDialog_singleChoiceItemLayout, 0);
        this.f2683o = obtainStyledAttributes.getResourceId(C0512a.C0522j.AlertDialog_listItemLayout, 0);
        this.f2666Q = obtainStyledAttributes.getBoolean(C0512a.C0522j.AlertDialog_showTitle, true);
        this.f2687s = obtainStyledAttributes.getDimensionPixelSize(C0512a.C0522j.AlertDialog_buttonIconDimen, 0);
        obtainStyledAttributes.recycle();
        gVar.m23248a(1);
    }

    /* renamed from: a */
    static boolean m23383a(View view) {
        if (view.onCheckIsTextEditor()) {
            return true;
        }
        if (!(view instanceof ViewGroup)) {
            return false;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        while (childCount > 0) {
            childCount--;
            if (m23383a(viewGroup.getChildAt(childCount))) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public void m23389a() {
        this.f2669a.setContentView(m23375b());
        m23369c();
    }

    /* renamed from: b */
    private int m23375b() {
        int i = this.f2665P;
        if (i == 0) {
            return this.f2664O;
        }
        return this.f2667R == 1 ? i : this.f2664O;
    }

    /* renamed from: a */
    public void m23376a(CharSequence charSequence) {
        this.f2688t = charSequence;
        TextView textView = this.f2661L;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    /* renamed from: b */
    public void m23372b(View view) {
        this.f2663N = view;
    }

    /* renamed from: b */
    public void m23370b(CharSequence charSequence) {
        this.f2689u = charSequence;
        TextView textView = this.f2662M;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    /* renamed from: a */
    public void m23388a(int i) {
        this.f2690v = null;
        this.f2691w = i;
        this.f2651B = false;
    }

    /* renamed from: c */
    public void m23367c(View view) {
        this.f2690v = view;
        this.f2691w = 0;
        this.f2651B = false;
    }

    /* renamed from: a */
    public void m23382a(View view, int i, int i2, int i3, int i4) {
        this.f2690v = view;
        this.f2691w = 0;
        this.f2651B = true;
        this.f2692x = i;
        this.f2693y = i2;
        this.f2694z = i3;
        this.f2650A = i4;
    }

    /* renamed from: a */
    public void m23386a(int i, CharSequence charSequence, DialogInterface.OnClickListener onClickListener, Message message, Drawable drawable) {
        if (message == null && onClickListener != null) {
            message = this.f2684p.obtainMessage(i, onClickListener);
        }
        switch (i) {
            case -3:
                this.f2656G = charSequence;
                this.f2676h = message;
                this.f2657H = drawable;
                return;
            case -2:
                this.f2654E = charSequence;
                this.f2674f = message;
                this.f2655F = drawable;
                return;
            case -1:
                this.f2652C = charSequence;
                this.f2672d = message;
                this.f2653D = drawable;
                return;
            default:
                throw new IllegalArgumentException("Button does not exist");
        }
    }

    /* renamed from: b */
    public void m23374b(int i) {
        this.f2659J = null;
        this.f2658I = i;
        ImageView imageView = this.f2660K;
        if (imageView == null) {
            return;
        }
        if (i != 0) {
            imageView.setVisibility(0);
            this.f2660K.setImageResource(this.f2658I);
            return;
        }
        imageView.setVisibility(8);
    }

    /* renamed from: a */
    public void m23384a(Drawable drawable) {
        this.f2659J = drawable;
        this.f2658I = 0;
        ImageView imageView = this.f2660K;
        if (imageView == null) {
            return;
        }
        if (drawable != null) {
            imageView.setVisibility(0);
            this.f2660K.setImageDrawable(drawable);
            return;
        }
        imageView.setVisibility(8);
    }

    /* renamed from: c */
    public int m23368c(int i) {
        TypedValue typedValue = new TypedValue();
        this.f2685q.getTheme().resolveAttribute(i, typedValue, true);
        return typedValue.resourceId;
    }

    /* renamed from: a */
    public boolean m23387a(int i, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f2677i;
        return nestedScrollView != null && nestedScrollView.m23606a(keyEvent);
    }

    /* renamed from: b */
    public boolean m23373b(int i, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f2677i;
        return nestedScrollView != null && nestedScrollView.m23606a(keyEvent);
    }

    /* renamed from: a */
    private ViewGroup m23381a(View view, View view2) {
        if (view == null) {
            if (view2 instanceof ViewStub) {
                view2 = ((ViewStub) view2).inflate();
            }
            return (ViewGroup) view2;
        }
        if (view2 != null) {
            ViewParent parent = view2.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view2);
            }
        }
        if (view instanceof ViewStub) {
            view = ((ViewStub) view).inflate();
        }
        return (ViewGroup) view;
    }

    /* renamed from: c */
    private void m23369c() {
        ListAdapter listAdapter;
        View findViewById;
        View findViewById2;
        View findViewById3 = this.f2686r.findViewById(C0512a.C0518f.parentPanel);
        View findViewById4 = findViewById3.findViewById(C0512a.C0518f.topPanel);
        View findViewById5 = findViewById3.findViewById(C0512a.C0518f.contentPanel);
        View findViewById6 = findViewById3.findViewById(C0512a.C0518f.buttonPanel);
        ViewGroup viewGroup = (ViewGroup) findViewById3.findViewById(C0512a.C0518f.customPanel);
        m23379a(viewGroup);
        View findViewById7 = viewGroup.findViewById(C0512a.C0518f.topPanel);
        View findViewById8 = viewGroup.findViewById(C0512a.C0518f.contentPanel);
        View findViewById9 = viewGroup.findViewById(C0512a.C0518f.buttonPanel);
        ViewGroup a = m23381a(findViewById7, findViewById4);
        ViewGroup a2 = m23381a(findViewById8, findViewById5);
        ViewGroup a3 = m23381a(findViewById9, findViewById6);
        m23366c(a2);
        m23365d(a3);
        m23371b(a);
        int i = 0;
        boolean z = (viewGroup == null || viewGroup.getVisibility() == 8) ? false : true;
        boolean z2 = (a == null || a.getVisibility() == 8) ? false : true;
        boolean z3 = (a3 == null || a3.getVisibility() == 8) ? false : true;
        if (!(z3 || a2 == null || (findViewById2 = a2.findViewById(C0512a.C0518f.textSpacerNoButtons)) == null)) {
            findViewById2.setVisibility(0);
        }
        if (z2) {
            NestedScrollView nestedScrollView = this.f2677i;
            if (nestedScrollView != null) {
                nestedScrollView.setClipToPadding(true);
            }
            View view = null;
            if (!(this.f2689u == null && this.f2670b == null)) {
                view = a.findViewById(C0512a.C0518f.titleDividerNoCustom);
            }
            if (view != null) {
                view.setVisibility(0);
            }
        } else if (!(a2 == null || (findViewById = a2.findViewById(C0512a.C0518f.textSpacerNoTitle)) == null)) {
            findViewById.setVisibility(0);
        }
        ListView listView = this.f2670b;
        if (listView instanceof RecycleListView) {
            ((RecycleListView) listView).m23363a(z2, z3);
        }
        if (!z) {
            View view2 = this.f2670b;
            if (view2 == null) {
                view2 = this.f2677i;
            }
            if (view2 != null) {
                if (z3) {
                    i = 2;
                }
                int i2 = z2 ? 1 : 0;
                char c = z2 ? 1 : 0;
                m23378a(a2, view2, i2 | i, 3);
            }
        }
        ListView listView2 = this.f2670b;
        if (listView2 != null && (listAdapter = this.f2678j) != null) {
            listView2.setAdapter(listAdapter);
            int i3 = this.f2679k;
            if (i3 > -1) {
                listView2.setItemChecked(i3, true);
                listView2.setSelection(i3);
            }
        }
    }

    /* renamed from: a */
    private void m23378a(ViewGroup viewGroup, View view, int i, int i2) {
        final View findViewById = this.f2686r.findViewById(C0512a.C0518f.scrollIndicatorUp);
        View findViewById2 = this.f2686r.findViewById(C0512a.C0518f.scrollIndicatorDown);
        if (Build.VERSION.SDK_INT >= 23) {
            ViewCompat.m23698a(view, i, i2);
            if (findViewById != null) {
                viewGroup.removeView(findViewById);
            }
            if (findViewById2 != null) {
                viewGroup.removeView(findViewById2);
                return;
            }
            return;
        }
        final View view2 = null;
        if (findViewById != null && (i & 1) == 0) {
            viewGroup.removeView(findViewById);
            findViewById = null;
        }
        if (findViewById2 == null || (i & 2) != 0) {
            view2 = findViewById2;
        } else {
            viewGroup.removeView(findViewById2);
        }
        if (findViewById != null || view2 != null) {
            if (this.f2689u != null) {
                this.f2677i.setOnScrollChangeListener(new NestedScrollView.AbstractC0493b() { // from class: android.support.v7.app.AlertController.2
                    @Override // android.support.p025v4.widget.NestedScrollView.AbstractC0493b
                    /* renamed from: a */
                    public void mo23364a(NestedScrollView nestedScrollView, int i3, int i4, int i5, int i6) {
                        AlertController.m23380a(nestedScrollView, findViewById, view2);
                    }
                });
                this.f2677i.post(new Runnable() { // from class: android.support.v7.app.AlertController.3
                    @Override // java.lang.Runnable
                    public void run() {
                        AlertController.m23380a(AlertController.this.f2677i, findViewById, view2);
                    }
                });
                return;
            }
            ListView listView = this.f2670b;
            if (listView != null) {
                listView.setOnScrollListener(new AbsListView.OnScrollListener() { // from class: android.support.v7.app.AlertController.4
                    @Override // android.widget.AbsListView.OnScrollListener
                    public void onScrollStateChanged(AbsListView absListView, int i3) {
                    }

                    @Override // android.widget.AbsListView.OnScrollListener
                    public void onScroll(AbsListView absListView, int i3, int i4, int i5) {
                        AlertController.m23380a(absListView, findViewById, view2);
                    }
                });
                this.f2670b.post(new Runnable() { // from class: android.support.v7.app.AlertController.5
                    @Override // java.lang.Runnable
                    public void run() {
                        AlertController.m23380a(AlertController.this.f2670b, findViewById, view2);
                    }
                });
                return;
            }
            if (findViewById != null) {
                viewGroup.removeView(findViewById);
            }
            if (view2 != null) {
                viewGroup.removeView(view2);
            }
        }
    }

    /* renamed from: a */
    private void m23379a(ViewGroup viewGroup) {
        View view = this.f2690v;
        boolean z = false;
        if (view == null) {
            view = this.f2691w != 0 ? LayoutInflater.from(this.f2685q).inflate(this.f2691w, viewGroup, false) : null;
        }
        if (view != null) {
            z = true;
        }
        if (!z || !m23383a(view)) {
            this.f2686r.setFlags(131072, 131072);
        }
        if (z) {
            FrameLayout frameLayout = (FrameLayout) this.f2686r.findViewById(C0512a.C0518f.custom);
            frameLayout.addView(view, new ViewGroup.LayoutParams(-1, -1));
            if (this.f2651B) {
                frameLayout.setPadding(this.f2692x, this.f2693y, this.f2694z, this.f2650A);
            }
            if (this.f2670b != null) {
                ((LinearLayoutCompat.C0745a) viewGroup.getLayoutParams()).f3956g = 0.0f;
                return;
            }
            return;
        }
        viewGroup.setVisibility(8);
    }

    /* renamed from: b */
    private void m23371b(ViewGroup viewGroup) {
        if (this.f2663N != null) {
            viewGroup.addView(this.f2663N, 0, new ViewGroup.LayoutParams(-1, -2));
            this.f2686r.findViewById(C0512a.C0518f.title_template).setVisibility(8);
            return;
        }
        this.f2660K = (ImageView) this.f2686r.findViewById(16908294);
        if (!(!TextUtils.isEmpty(this.f2688t)) || !this.f2666Q) {
            this.f2686r.findViewById(C0512a.C0518f.title_template).setVisibility(8);
            this.f2660K.setVisibility(8);
            viewGroup.setVisibility(8);
            return;
        }
        this.f2661L = (TextView) this.f2686r.findViewById(C0512a.C0518f.alertTitle);
        this.f2661L.setText(this.f2688t);
        int i = this.f2658I;
        if (i != 0) {
            this.f2660K.setImageResource(i);
            return;
        }
        Drawable drawable = this.f2659J;
        if (drawable != null) {
            this.f2660K.setImageDrawable(drawable);
            return;
        }
        this.f2661L.setPadding(this.f2660K.getPaddingLeft(), this.f2660K.getPaddingTop(), this.f2660K.getPaddingRight(), this.f2660K.getPaddingBottom());
        this.f2660K.setVisibility(8);
    }

    /* renamed from: c */
    private void m23366c(ViewGroup viewGroup) {
        this.f2677i = (NestedScrollView) this.f2686r.findViewById(C0512a.C0518f.scrollView);
        this.f2677i.setFocusable(false);
        this.f2677i.setNestedScrollingEnabled(false);
        this.f2662M = (TextView) viewGroup.findViewById(16908299);
        TextView textView = this.f2662M;
        if (textView != null) {
            CharSequence charSequence = this.f2689u;
            if (charSequence != null) {
                textView.setText(charSequence);
                return;
            }
            textView.setVisibility(8);
            this.f2677i.removeView(this.f2662M);
            if (this.f2670b != null) {
                ViewGroup viewGroup2 = (ViewGroup) this.f2677i.getParent();
                int indexOfChild = viewGroup2.indexOfChild(this.f2677i);
                viewGroup2.removeViewAt(indexOfChild);
                viewGroup2.addView(this.f2670b, indexOfChild, new ViewGroup.LayoutParams(-1, -1));
                return;
            }
            viewGroup.setVisibility(8);
        }
    }

    /* renamed from: a */
    static void m23380a(View view, View view2, View view3) {
        int i = 0;
        if (view2 != null) {
            view2.setVisibility(view.canScrollVertically(-1) ? 0 : 4);
        }
        if (view3 != null) {
            if (!view.canScrollVertically(1)) {
                i = 4;
            }
            view3.setVisibility(i);
        }
    }

    /* renamed from: d */
    private void m23365d(ViewGroup viewGroup) {
        boolean z;
        this.f2671c = (Button) viewGroup.findViewById(16908313);
        this.f2671c.setOnClickListener(this.f2668S);
        boolean z2 = true;
        if (!TextUtils.isEmpty(this.f2652C) || this.f2653D != null) {
            this.f2671c.setText(this.f2652C);
            Drawable drawable = this.f2653D;
            if (drawable != null) {
                int i = this.f2687s;
                drawable.setBounds(0, 0, i, i);
                this.f2671c.setCompoundDrawables(this.f2653D, null, null, null);
            }
            this.f2671c.setVisibility(0);
            z = true;
        } else {
            this.f2671c.setVisibility(8);
            z = false;
        }
        this.f2673e = (Button) viewGroup.findViewById(16908314);
        this.f2673e.setOnClickListener(this.f2668S);
        if (!TextUtils.isEmpty(this.f2654E) || this.f2655F != null) {
            this.f2673e.setText(this.f2654E);
            Drawable drawable2 = this.f2655F;
            if (drawable2 != null) {
                int i2 = this.f2687s;
                drawable2.setBounds(0, 0, i2, i2);
                this.f2673e.setCompoundDrawables(this.f2655F, null, null, null);
            }
            this.f2673e.setVisibility(0);
            z |= true;
        } else {
            this.f2673e.setVisibility(8);
        }
        this.f2675g = (Button) viewGroup.findViewById(16908315);
        this.f2675g.setOnClickListener(this.f2668S);
        if (!TextUtils.isEmpty(this.f2656G) || this.f2657H != null) {
            this.f2675g.setText(this.f2656G);
            Drawable drawable3 = this.f2653D;
            if (drawable3 != null) {
                int i3 = this.f2687s;
                drawable3.setBounds(0, 0, i3, i3);
                this.f2671c.setCompoundDrawables(this.f2653D, null, null, null);
            }
            this.f2675g.setVisibility(0);
            z |= true;
        } else {
            this.f2675g.setVisibility(8);
        }
        if (m23385a(this.f2685q)) {
            if (z) {
                m23377a(this.f2671c);
            } else if (z) {
                m23377a(this.f2673e);
            } else if (z) {
                m23377a(this.f2675g);
            }
        }
        if (!z) {
            z2 = false;
        }
        if (!z2) {
            viewGroup.setVisibility(8);
        }
    }

    /* renamed from: a */
    private void m23377a(Button button) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button.getLayoutParams();
        layoutParams.gravity = 1;
        layoutParams.weight = 0.5f;
        button.setLayoutParams(layoutParams);
    }

    /* renamed from: android.support.v7.app.AlertController$RecycleListView */
    /* loaded from: classes.dex */
    public static class RecycleListView extends ListView {

        /* renamed from: a */
        private final int f2708a;

        /* renamed from: b */
        private final int f2709b;

        public RecycleListView(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0512a.C0522j.RecycleListView);
            this.f2709b = obtainStyledAttributes.getDimensionPixelOffset(C0512a.C0522j.RecycleListView_paddingBottomNoButtons, -1);
            this.f2708a = obtainStyledAttributes.getDimensionPixelOffset(C0512a.C0522j.RecycleListView_paddingTopNoTitle, -1);
        }

        /* renamed from: a */
        public void m23363a(boolean z, boolean z2) {
            if (!z2 || !z) {
                setPadding(getPaddingLeft(), z ? getPaddingTop() : this.f2708a, getPaddingRight(), z2 ? getPaddingBottom() : this.f2709b);
            }
        }
    }

    /* renamed from: android.support.v7.app.AlertController$a */
    /* loaded from: classes.dex */
    public static class C0528a {

        /* renamed from: A */
        public int f2710A;

        /* renamed from: B */
        public int f2711B;

        /* renamed from: C */
        public int f2712C;

        /* renamed from: D */
        public int f2713D;

        /* renamed from: F */
        public boolean[] f2715F;

        /* renamed from: G */
        public boolean f2716G;

        /* renamed from: H */
        public boolean f2717H;

        /* renamed from: J */
        public DialogInterface.OnMultiChoiceClickListener f2719J;

        /* renamed from: K */
        public Cursor f2720K;

        /* renamed from: L */
        public String f2721L;

        /* renamed from: M */
        public String f2722M;

        /* renamed from: N */
        public AdapterView.OnItemSelectedListener f2723N;

        /* renamed from: O */
        public AbstractC0533a f2724O;

        /* renamed from: a */
        public final Context f2726a;

        /* renamed from: b */
        public final LayoutInflater f2727b;

        /* renamed from: d */
        public Drawable f2729d;

        /* renamed from: f */
        public CharSequence f2731f;

        /* renamed from: g */
        public View f2732g;

        /* renamed from: h */
        public CharSequence f2733h;

        /* renamed from: i */
        public CharSequence f2734i;

        /* renamed from: j */
        public Drawable f2735j;

        /* renamed from: k */
        public DialogInterface.OnClickListener f2736k;

        /* renamed from: l */
        public CharSequence f2737l;

        /* renamed from: m */
        public Drawable f2738m;

        /* renamed from: n */
        public DialogInterface.OnClickListener f2739n;

        /* renamed from: o */
        public CharSequence f2740o;

        /* renamed from: p */
        public Drawable f2741p;

        /* renamed from: q */
        public DialogInterface.OnClickListener f2742q;

        /* renamed from: s */
        public DialogInterface.OnCancelListener f2744s;

        /* renamed from: t */
        public DialogInterface.OnDismissListener f2745t;

        /* renamed from: u */
        public DialogInterface.OnKeyListener f2746u;

        /* renamed from: v */
        public CharSequence[] f2747v;

        /* renamed from: w */
        public ListAdapter f2748w;

        /* renamed from: x */
        public DialogInterface.OnClickListener f2749x;

        /* renamed from: y */
        public int f2750y;

        /* renamed from: z */
        public View f2751z;

        /* renamed from: c */
        public int f2728c = 0;

        /* renamed from: e */
        public int f2730e = 0;

        /* renamed from: E */
        public boolean f2714E = false;

        /* renamed from: I */
        public int f2718I = -1;

        /* renamed from: P */
        public boolean f2725P = true;

        /* renamed from: r */
        public boolean f2743r = true;

        /* renamed from: android.support.v7.app.AlertController$a$a */
        /* loaded from: classes.dex */
        public interface AbstractC0533a {
            /* renamed from: a */
            void m23360a(ListView listView);
        }

        public C0528a(Context context) {
            this.f2726a = context;
            this.f2727b = (LayoutInflater) context.getSystemService("layout_inflater");
        }

        /* renamed from: a */
        public void m23362a(AlertController alertController) {
            View view = this.f2732g;
            if (view != null) {
                alertController.m23372b(view);
            } else {
                CharSequence charSequence = this.f2731f;
                if (charSequence != null) {
                    alertController.m23376a(charSequence);
                }
                Drawable drawable = this.f2729d;
                if (drawable != null) {
                    alertController.m23384a(drawable);
                }
                int i = this.f2728c;
                if (i != 0) {
                    alertController.m23374b(i);
                }
                int i2 = this.f2730e;
                if (i2 != 0) {
                    alertController.m23374b(alertController.m23368c(i2));
                }
            }
            CharSequence charSequence2 = this.f2733h;
            if (charSequence2 != null) {
                alertController.m23370b(charSequence2);
            }
            if (!(this.f2734i == null && this.f2735j == null)) {
                alertController.m23386a(-1, this.f2734i, this.f2736k, (Message) null, this.f2735j);
            }
            if (!(this.f2737l == null && this.f2738m == null)) {
                alertController.m23386a(-2, this.f2737l, this.f2739n, (Message) null, this.f2738m);
            }
            if (!(this.f2740o == null && this.f2741p == null)) {
                alertController.m23386a(-3, this.f2740o, this.f2742q, (Message) null, this.f2741p);
            }
            if (!(this.f2747v == null && this.f2720K == null && this.f2748w == null)) {
                m23361b(alertController);
            }
            View view2 = this.f2751z;
            if (view2 == null) {
                int i3 = this.f2750y;
                if (i3 != 0) {
                    alertController.m23388a(i3);
                }
            } else if (this.f2714E) {
                alertController.m23382a(view2, this.f2710A, this.f2711B, this.f2712C, this.f2713D);
            } else {
                alertController.m23367c(view2);
            }
        }

        /* renamed from: b */
        private void m23361b(final AlertController alertController) {
            ListAdapter listAdapter;
            int i;
            final RecycleListView recycleListView = (RecycleListView) this.f2727b.inflate(alertController.f2680l, (ViewGroup) null);
            if (this.f2716G) {
                Cursor cursor = this.f2720K;
                if (cursor == null) {
                    listAdapter = new ArrayAdapter<CharSequence>(this.f2726a, alertController.f2681m, 16908308, this.f2747v) { // from class: android.support.v7.app.AlertController.a.1
                        @Override // android.widget.ArrayAdapter, android.widget.Adapter
                        public View getView(int i2, View view, ViewGroup viewGroup) {
                            View view2 = super.getView(i2, view, viewGroup);
                            if (C0528a.this.f2715F != null && C0528a.this.f2715F[i2]) {
                                recycleListView.setItemChecked(i2, true);
                            }
                            return view2;
                        }
                    };
                } else {
                    listAdapter = new CursorAdapter(this.f2726a, cursor, false) { // from class: android.support.v7.app.AlertController.a.2

                        /* renamed from: d */
                        private final int f2757d;

                        /* renamed from: e */
                        private final int f2758e;

                        {
                            Cursor cursor2 = getCursor();
                            this.f2757d = cursor2.getColumnIndexOrThrow(C0528a.this.f2721L);
                            this.f2758e = cursor2.getColumnIndexOrThrow(C0528a.this.f2722M);
                        }

                        @Override // android.widget.CursorAdapter
                        public void bindView(View view, Context context, Cursor cursor2) {
                            ((CheckedTextView) view.findViewById(16908308)).setText(cursor2.getString(this.f2757d));
                            RecycleListView recycleListView2 = recycleListView;
                            int position = cursor2.getPosition();
                            boolean z = true;
                            if (cursor2.getInt(this.f2758e) != 1) {
                                z = false;
                            }
                            recycleListView2.setItemChecked(position, z);
                        }

                        @Override // android.widget.CursorAdapter
                        public View newView(Context context, Cursor cursor2, ViewGroup viewGroup) {
                            return C0528a.this.f2727b.inflate(alertController.f2681m, viewGroup, false);
                        }
                    };
                }
            } else {
                if (this.f2717H) {
                    i = alertController.f2682n;
                } else {
                    i = alertController.f2683o;
                }
                Cursor cursor2 = this.f2720K;
                if (cursor2 != null) {
                    listAdapter = new SimpleCursorAdapter(this.f2726a, i, cursor2, new String[]{this.f2721L}, new int[]{16908308});
                } else {
                    listAdapter = this.f2748w;
                    if (listAdapter == null) {
                        listAdapter = new C0535c(this.f2726a, i, 16908308, this.f2747v);
                    }
                }
            }
            AbstractC0533a aVar = this.f2724O;
            if (aVar != null) {
                aVar.m23360a(recycleListView);
            }
            alertController.f2678j = listAdapter;
            alertController.f2679k = this.f2718I;
            if (this.f2749x != null) {
                recycleListView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: android.support.v7.app.AlertController.a.3
                    @Override // android.widget.AdapterView.OnItemClickListener
                    public void onItemClick(AdapterView<?> adapterView, View view, int i2, long j) {
                        C0528a.this.f2749x.onClick(alertController.f2669a, i2);
                        if (!C0528a.this.f2717H) {
                            alertController.f2669a.dismiss();
                        }
                    }
                });
            } else if (this.f2719J != null) {
                recycleListView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: android.support.v7.app.AlertController.a.4
                    @Override // android.widget.AdapterView.OnItemClickListener
                    public void onItemClick(AdapterView<?> adapterView, View view, int i2, long j) {
                        if (C0528a.this.f2715F != null) {
                            C0528a.this.f2715F[i2] = recycleListView.isItemChecked(i2);
                        }
                        C0528a.this.f2719J.onClick(alertController.f2669a, i2, recycleListView.isItemChecked(i2));
                    }
                });
            }
            AdapterView.OnItemSelectedListener onItemSelectedListener = this.f2723N;
            if (onItemSelectedListener != null) {
                recycleListView.setOnItemSelectedListener(onItemSelectedListener);
            }
            if (this.f2717H) {
                recycleListView.setChoiceMode(1);
            } else if (this.f2716G) {
                recycleListView.setChoiceMode(2);
            }
            alertController.f2670b = recycleListView;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: android.support.v7.app.AlertController$c */
    /* loaded from: classes.dex */
    public static class C0535c extends ArrayAdapter<CharSequence> {
        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public boolean hasStableIds() {
            return true;
        }

        public C0535c(Context context, int i, int i2, CharSequence[] charSequenceArr) {
            super(context, i, i2, charSequenceArr);
        }
    }
}
