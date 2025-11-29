package androidx.appcompat.app;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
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
import androidx.annotation.Nullable;
import androidx.appcompat.C0060R;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.core.view.ViewCompat;
import androidx.core.widget.NestedScrollView;
import java.lang.ref.WeakReference;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class AlertController {

    /* renamed from: A */
    private int f80A;

    /* renamed from: C */
    private CharSequence f82C;

    /* renamed from: D */
    private Drawable f83D;

    /* renamed from: E */
    private CharSequence f84E;

    /* renamed from: F */
    private Drawable f85F;

    /* renamed from: G */
    private CharSequence f86G;

    /* renamed from: H */
    private Drawable f87H;

    /* renamed from: J */
    private Drawable f89J;

    /* renamed from: K */
    private ImageView f90K;

    /* renamed from: L */
    private TextView f91L;

    /* renamed from: M */
    private TextView f92M;

    /* renamed from: N */
    private View f93N;

    /* renamed from: O */
    private int f94O;

    /* renamed from: P */
    private int f95P;

    /* renamed from: Q */
    private boolean f96Q;

    /* renamed from: a */
    final AppCompatDialog f99a;

    /* renamed from: b */
    ListView f100b;

    /* renamed from: c */
    Button f101c;

    /* renamed from: d */
    Message f102d;

    /* renamed from: e */
    Button f103e;

    /* renamed from: f */
    Message f104f;

    /* renamed from: g */
    Button f105g;

    /* renamed from: h */
    Message f106h;

    /* renamed from: i */
    NestedScrollView f107i;

    /* renamed from: j */
    ListAdapter f108j;

    /* renamed from: l */
    int f110l;

    /* renamed from: m */
    int f111m;

    /* renamed from: n */
    int f112n;

    /* renamed from: o */
    int f113o;

    /* renamed from: p */
    Handler f114p;

    /* renamed from: q */
    private final Context f115q;

    /* renamed from: r */
    private final Window f116r;

    /* renamed from: s */
    private final int f117s;

    /* renamed from: t */
    private CharSequence f118t;

    /* renamed from: u */
    private CharSequence f119u;

    /* renamed from: v */
    private View f120v;

    /* renamed from: w */
    private int f121w;

    /* renamed from: x */
    private int f122x;

    /* renamed from: y */
    private int f123y;

    /* renamed from: z */
    private int f124z;

    /* renamed from: B */
    private boolean f81B = false;

    /* renamed from: I */
    private int f88I = 0;

    /* renamed from: k */
    int f109k = -1;

    /* renamed from: R */
    private int f97R = 0;

    /* renamed from: S */
    private final View.OnClickListener f98S = new View.OnClickListener() { // from class: androidx.appcompat.app.AlertController.1
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Message message;
            if (view == AlertController.this.f101c && AlertController.this.f102d != null) {
                message = Message.obtain(AlertController.this.f102d);
            } else if (view != AlertController.this.f103e || AlertController.this.f104f == null) {
                message = (view != AlertController.this.f105g || AlertController.this.f106h == null) ? null : Message.obtain(AlertController.this.f106h);
            } else {
                message = Message.obtain(AlertController.this.f104f);
            }
            if (message != null) {
                message.sendToTarget();
            }
            AlertController.this.f114p.obtainMessage(1, AlertController.this.f99a).sendToTarget();
        }
    };

    /* renamed from: androidx.appcompat.app.AlertController$b */
    /* loaded from: classes.dex */
    private static final class HandlerC0080b extends Handler {

        /* renamed from: a */
        private static final int f195a = 1;

        /* renamed from: b */
        private WeakReference<DialogInterface> f196b;

        public HandlerC0080b(DialogInterface dialogInterface) {
            this.f196b = new WeakReference<>(dialogInterface);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i = message.what;
            if (i != 1) {
                switch (i) {
                    case -3:
                    case -2:
                    case -1:
                        ((DialogInterface.OnClickListener) message.obj).onClick(this.f196b.get(), message.what);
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
    private static boolean m43821a(Context context) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(C0060R.attr.alertDialogCenterButtons, typedValue, true);
        return typedValue.data != 0;
    }

    public AlertController(Context context, AppCompatDialog eVar, Window window) {
        this.f115q = context;
        this.f99a = eVar;
        this.f116r = window;
        this.f114p = new HandlerC0080b(eVar);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(null, C0060R.styleable.AlertDialog, C0060R.attr.alertDialogStyle, 0);
        this.f94O = obtainStyledAttributes.getResourceId(C0060R.styleable.AlertDialog_android_layout, 0);
        this.f95P = obtainStyledAttributes.getResourceId(C0060R.styleable.AlertDialog_buttonPanelSideLayout, 0);
        this.f110l = obtainStyledAttributes.getResourceId(C0060R.styleable.AlertDialog_listLayout, 0);
        this.f111m = obtainStyledAttributes.getResourceId(C0060R.styleable.AlertDialog_multiChoiceItemLayout, 0);
        this.f112n = obtainStyledAttributes.getResourceId(C0060R.styleable.AlertDialog_singleChoiceItemLayout, 0);
        this.f113o = obtainStyledAttributes.getResourceId(C0060R.styleable.AlertDialog_listItemLayout, 0);
        this.f96Q = obtainStyledAttributes.getBoolean(C0060R.styleable.AlertDialog_showTitle, true);
        this.f117s = obtainStyledAttributes.getDimensionPixelSize(C0060R.styleable.AlertDialog_buttonIconDimen, 0);
        obtainStyledAttributes.recycle();
        eVar.m43581e(1);
    }

    /* renamed from: a */
    static boolean m43819a(View view) {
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
            if (m43819a(viewGroup.getChildAt(childCount))) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public void m43825a() {
        this.f99a.setContentView(m43805c());
        m43801d();
    }

    /* renamed from: c */
    private int m43805c() {
        int i = this.f95P;
        if (i == 0) {
            return this.f94O;
        }
        return this.f97R == 1 ? i : this.f94O;
    }

    /* renamed from: a */
    public void m43812a(CharSequence charSequence) {
        this.f118t = charSequence;
        TextView textView = this.f91L;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    /* renamed from: b */
    public void m43808b(View view) {
        this.f93N = view;
    }

    /* renamed from: b */
    public void m43806b(CharSequence charSequence) {
        this.f119u = charSequence;
        TextView textView = this.f92M;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    /* renamed from: a */
    public void m43824a(int i) {
        this.f120v = null;
        this.f121w = i;
        this.f81B = false;
    }

    /* renamed from: c */
    public void m43803c(View view) {
        this.f120v = view;
        this.f121w = 0;
        this.f81B = false;
    }

    /* renamed from: a */
    public void m43818a(View view, int i, int i2, int i3, int i4) {
        this.f120v = view;
        this.f121w = 0;
        this.f81B = true;
        this.f122x = i;
        this.f123y = i2;
        this.f124z = i3;
        this.f80A = i4;
    }

    /* renamed from: b */
    public void m43810b(int i) {
        this.f97R = i;
    }

    /* renamed from: a */
    public void m43822a(int i, CharSequence charSequence, DialogInterface.OnClickListener onClickListener, Message message, Drawable drawable) {
        if (message == null && onClickListener != null) {
            message = this.f114p.obtainMessage(i, onClickListener);
        }
        switch (i) {
            case -3:
                this.f86G = charSequence;
                this.f106h = message;
                this.f87H = drawable;
                return;
            case -2:
                this.f84E = charSequence;
                this.f104f = message;
                this.f85F = drawable;
                return;
            case -1:
                this.f82C = charSequence;
                this.f102d = message;
                this.f83D = drawable;
                return;
            default:
                throw new IllegalArgumentException("Button does not exist");
        }
    }

    /* renamed from: c */
    public void m43804c(int i) {
        this.f89J = null;
        this.f88I = i;
        ImageView imageView = this.f90K;
        if (imageView == null) {
            return;
        }
        if (i != 0) {
            imageView.setVisibility(0);
            this.f90K.setImageResource(this.f88I);
            return;
        }
        imageView.setVisibility(8);
    }

    /* renamed from: a */
    public void m43820a(Drawable drawable) {
        this.f89J = drawable;
        this.f88I = 0;
        ImageView imageView = this.f90K;
        if (imageView == null) {
            return;
        }
        if (drawable != null) {
            imageView.setVisibility(0);
            this.f90K.setImageDrawable(drawable);
            return;
        }
        imageView.setVisibility(8);
    }

    /* renamed from: d */
    public int m43800d(int i) {
        TypedValue typedValue = new TypedValue();
        this.f115q.getTheme().resolveAttribute(i, typedValue, true);
        return typedValue.resourceId;
    }

    /* renamed from: b */
    public ListView m43811b() {
        return this.f100b;
    }

    /* renamed from: e */
    public Button m43798e(int i) {
        switch (i) {
            case -3:
                return this.f105g;
            case -2:
                return this.f103e;
            case -1:
                return this.f101c;
            default:
                return null;
        }
    }

    /* renamed from: a */
    public boolean m43823a(int i, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f107i;
        return nestedScrollView != null && nestedScrollView.m38303a(keyEvent);
    }

    /* renamed from: b */
    public boolean m43809b(int i, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f107i;
        return nestedScrollView != null && nestedScrollView.m38303a(keyEvent);
    }

    @Nullable
    /* renamed from: a */
    private ViewGroup m43817a(@Nullable View view, @Nullable View view2) {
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

    /* renamed from: d */
    private void m43801d() {
        ListAdapter listAdapter;
        View findViewById;
        View findViewById2;
        View findViewById3 = this.f116r.findViewById(C0060R.C0062id.parentPanel);
        View findViewById4 = findViewById3.findViewById(C0060R.C0062id.topPanel);
        View findViewById5 = findViewById3.findViewById(C0060R.C0062id.contentPanel);
        View findViewById6 = findViewById3.findViewById(C0060R.C0062id.buttonPanel);
        ViewGroup viewGroup = (ViewGroup) findViewById3.findViewById(C0060R.C0062id.customPanel);
        m43815a(viewGroup);
        View findViewById7 = viewGroup.findViewById(C0060R.C0062id.topPanel);
        View findViewById8 = viewGroup.findViewById(C0060R.C0062id.contentPanel);
        View findViewById9 = viewGroup.findViewById(C0060R.C0062id.buttonPanel);
        ViewGroup a = m43817a(findViewById7, findViewById4);
        ViewGroup a2 = m43817a(findViewById8, findViewById5);
        ViewGroup a3 = m43817a(findViewById9, findViewById6);
        m43802c(a2);
        m43799d(a3);
        m43807b(a);
        int i = 0;
        boolean z = (viewGroup == null || viewGroup.getVisibility() == 8) ? false : true;
        boolean z2 = (a == null || a.getVisibility() == 8) ? false : true;
        boolean z3 = (a3 == null || a3.getVisibility() == 8) ? false : true;
        if (!(z3 || a2 == null || (findViewById2 = a2.findViewById(C0060R.C0062id.textSpacerNoButtons)) == null)) {
            findViewById2.setVisibility(0);
        }
        if (z2) {
            NestedScrollView nestedScrollView = this.f107i;
            if (nestedScrollView != null) {
                nestedScrollView.setClipToPadding(true);
            }
            View view = null;
            if (!(this.f119u == null && this.f100b == null)) {
                view = a.findViewById(C0060R.C0062id.titleDividerNoCustom);
            }
            if (view != null) {
                view.setVisibility(0);
            }
        } else if (!(a2 == null || (findViewById = a2.findViewById(C0060R.C0062id.textSpacerNoTitle)) == null)) {
            findViewById.setVisibility(0);
        }
        ListView listView = this.f100b;
        if (listView instanceof RecycleListView) {
            ((RecycleListView) listView).m43797a(z2, z3);
        }
        if (!z) {
            View view2 = this.f100b;
            if (view2 == null) {
                view2 = this.f107i;
            }
            if (view2 != null) {
                if (z3) {
                    i = 2;
                }
                int i2 = z2 ? 1 : 0;
                char c = z2 ? 1 : 0;
                m43814a(a2, view2, i2 | i, 3);
            }
        }
        ListView listView2 = this.f100b;
        if (listView2 != null && (listAdapter = this.f108j) != null) {
            listView2.setAdapter(listAdapter);
            int i3 = this.f109k;
            if (i3 > -1) {
                listView2.setItemChecked(i3, true);
                listView2.setSelection(i3);
            }
        }
    }

    /* renamed from: a */
    private void m43814a(ViewGroup viewGroup, View view, int i, int i2) {
        final View findViewById = this.f116r.findViewById(C0060R.C0062id.scrollIndicatorUp);
        View findViewById2 = this.f116r.findViewById(C0060R.C0062id.scrollIndicatorDown);
        if (Build.VERSION.SDK_INT >= 23) {
            ViewCompat.m39011b(view, i, i2);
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
            if (this.f119u != null) {
                this.f107i.setOnScrollChangeListener(new NestedScrollView.AbstractC0648b() { // from class: androidx.appcompat.app.AlertController.2
                    @Override // androidx.core.widget.NestedScrollView.AbstractC0648b
                    /* renamed from: a */
                    public void mo38268a(NestedScrollView nestedScrollView, int i3, int i4, int i5, int i6) {
                        AlertController.m43816a(nestedScrollView, findViewById, view2);
                    }
                });
                this.f107i.post(new Runnable() { // from class: androidx.appcompat.app.AlertController.3
                    @Override // java.lang.Runnable
                    public void run() {
                        AlertController.m43816a(AlertController.this.f107i, findViewById, view2);
                    }
                });
                return;
            }
            ListView listView = this.f100b;
            if (listView != null) {
                listView.setOnScrollListener(new AbsListView.OnScrollListener() { // from class: androidx.appcompat.app.AlertController.4
                    @Override // android.widget.AbsListView.OnScrollListener
                    public void onScrollStateChanged(AbsListView absListView, int i3) {
                    }

                    @Override // android.widget.AbsListView.OnScrollListener
                    public void onScroll(AbsListView absListView, int i3, int i4, int i5) {
                        AlertController.m43816a(absListView, findViewById, view2);
                    }
                });
                this.f100b.post(new Runnable() { // from class: androidx.appcompat.app.AlertController.5
                    @Override // java.lang.Runnable
                    public void run() {
                        AlertController.m43816a(AlertController.this.f100b, findViewById, view2);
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
    private void m43815a(ViewGroup viewGroup) {
        View view = this.f120v;
        boolean z = false;
        if (view == null) {
            view = this.f121w != 0 ? LayoutInflater.from(this.f115q).inflate(this.f121w, viewGroup, false) : null;
        }
        if (view != null) {
            z = true;
        }
        if (!z || !m43819a(view)) {
            this.f116r.setFlags(131072, 131072);
        }
        if (z) {
            FrameLayout frameLayout = (FrameLayout) this.f116r.findViewById(C0060R.C0062id.custom);
            frameLayout.addView(view, new ViewGroup.LayoutParams(-1, -1));
            if (this.f81B) {
                frameLayout.setPadding(this.f122x, this.f123y, this.f124z, this.f80A);
            }
            if (this.f100b != null) {
                ((LinearLayoutCompat.LayoutParams) viewGroup.getLayoutParams()).f1155g = 0.0f;
                return;
            }
            return;
        }
        viewGroup.setVisibility(8);
    }

    /* renamed from: b */
    private void m43807b(ViewGroup viewGroup) {
        if (this.f93N != null) {
            viewGroup.addView(this.f93N, 0, new ViewGroup.LayoutParams(-1, -2));
            this.f116r.findViewById(C0060R.C0062id.title_template).setVisibility(8);
            return;
        }
        this.f90K = (ImageView) this.f116r.findViewById(16908294);
        if (!(!TextUtils.isEmpty(this.f118t)) || !this.f96Q) {
            this.f116r.findViewById(C0060R.C0062id.title_template).setVisibility(8);
            this.f90K.setVisibility(8);
            viewGroup.setVisibility(8);
            return;
        }
        this.f91L = (TextView) this.f116r.findViewById(C0060R.C0062id.alertTitle);
        this.f91L.setText(this.f118t);
        int i = this.f88I;
        if (i != 0) {
            this.f90K.setImageResource(i);
            return;
        }
        Drawable drawable = this.f89J;
        if (drawable != null) {
            this.f90K.setImageDrawable(drawable);
            return;
        }
        this.f91L.setPadding(this.f90K.getPaddingLeft(), this.f90K.getPaddingTop(), this.f90K.getPaddingRight(), this.f90K.getPaddingBottom());
        this.f90K.setVisibility(8);
    }

    /* renamed from: c */
    private void m43802c(ViewGroup viewGroup) {
        this.f107i = (NestedScrollView) this.f116r.findViewById(C0060R.C0062id.scrollView);
        this.f107i.setFocusable(false);
        this.f107i.setNestedScrollingEnabled(false);
        this.f92M = (TextView) viewGroup.findViewById(16908299);
        TextView textView = this.f92M;
        if (textView != null) {
            CharSequence charSequence = this.f119u;
            if (charSequence != null) {
                textView.setText(charSequence);
                return;
            }
            textView.setVisibility(8);
            this.f107i.removeView(this.f92M);
            if (this.f100b != null) {
                ViewGroup viewGroup2 = (ViewGroup) this.f107i.getParent();
                int indexOfChild = viewGroup2.indexOfChild(this.f107i);
                viewGroup2.removeViewAt(indexOfChild);
                viewGroup2.addView(this.f100b, indexOfChild, new ViewGroup.LayoutParams(-1, -1));
                return;
            }
            viewGroup.setVisibility(8);
        }
    }

    /* renamed from: a */
    static void m43816a(View view, View view2, View view3) {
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
    private void m43799d(ViewGroup viewGroup) {
        boolean z;
        this.f101c = (Button) viewGroup.findViewById(16908313);
        this.f101c.setOnClickListener(this.f98S);
        boolean z2 = true;
        if (!TextUtils.isEmpty(this.f82C) || this.f83D != null) {
            this.f101c.setText(this.f82C);
            Drawable drawable = this.f83D;
            if (drawable != null) {
                int i = this.f117s;
                drawable.setBounds(0, 0, i, i);
                this.f101c.setCompoundDrawables(this.f83D, null, null, null);
            }
            this.f101c.setVisibility(0);
            z = true;
        } else {
            this.f101c.setVisibility(8);
            z = false;
        }
        this.f103e = (Button) viewGroup.findViewById(16908314);
        this.f103e.setOnClickListener(this.f98S);
        if (!TextUtils.isEmpty(this.f84E) || this.f85F != null) {
            this.f103e.setText(this.f84E);
            Drawable drawable2 = this.f85F;
            if (drawable2 != null) {
                int i2 = this.f117s;
                drawable2.setBounds(0, 0, i2, i2);
                this.f103e.setCompoundDrawables(this.f85F, null, null, null);
            }
            this.f103e.setVisibility(0);
            z |= true;
        } else {
            this.f103e.setVisibility(8);
        }
        this.f105g = (Button) viewGroup.findViewById(16908315);
        this.f105g.setOnClickListener(this.f98S);
        if (!TextUtils.isEmpty(this.f86G) || this.f87H != null) {
            this.f105g.setText(this.f86G);
            Drawable drawable3 = this.f87H;
            if (drawable3 != null) {
                int i3 = this.f117s;
                drawable3.setBounds(0, 0, i3, i3);
                this.f105g.setCompoundDrawables(this.f87H, null, null, null);
            }
            this.f105g.setVisibility(0);
            z |= true;
        } else {
            this.f105g.setVisibility(8);
        }
        if (m43821a(this.f115q)) {
            if (z) {
                m43813a(this.f101c);
            } else if (z) {
                m43813a(this.f103e);
            } else if (z) {
                m43813a(this.f105g);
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
    private void m43813a(Button button) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button.getLayoutParams();
        layoutParams.gravity = 1;
        layoutParams.weight = 0.5f;
        button.setLayoutParams(layoutParams);
    }

    /* loaded from: classes.dex */
    public static class RecycleListView extends ListView {

        /* renamed from: a */
        private final int f138a;

        /* renamed from: b */
        private final int f139b;

        public RecycleListView(Context context) {
            this(context, null);
        }

        public RecycleListView(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0060R.styleable.RecycleListView);
            this.f139b = obtainStyledAttributes.getDimensionPixelOffset(C0060R.styleable.RecycleListView_paddingBottomNoButtons, -1);
            this.f138a = obtainStyledAttributes.getDimensionPixelOffset(C0060R.styleable.RecycleListView_paddingTopNoTitle, -1);
        }

        /* renamed from: a */
        public void m43797a(boolean z, boolean z2) {
            if (!z2 || !z) {
                setPadding(getPaddingLeft(), z ? getPaddingTop() : this.f138a, getPaddingRight(), z2 ? getPaddingBottom() : this.f139b);
            }
        }
    }

    /* renamed from: androidx.appcompat.app.AlertController$a */
    /* loaded from: classes.dex */
    public static class C0074a {

        /* renamed from: A */
        public int f140A;

        /* renamed from: B */
        public int f141B;

        /* renamed from: C */
        public int f142C;

        /* renamed from: D */
        public int f143D;

        /* renamed from: F */
        public boolean[] f145F;

        /* renamed from: G */
        public boolean f146G;

        /* renamed from: H */
        public boolean f147H;

        /* renamed from: J */
        public DialogInterface.OnMultiChoiceClickListener f149J;

        /* renamed from: K */
        public Cursor f150K;

        /* renamed from: L */
        public String f151L;

        /* renamed from: M */
        public String f152M;

        /* renamed from: N */
        public boolean f153N;

        /* renamed from: O */
        public AdapterView.OnItemSelectedListener f154O;

        /* renamed from: P */
        public AbstractC0079a f155P;

        /* renamed from: a */
        public final Context f157a;

        /* renamed from: b */
        public final LayoutInflater f158b;

        /* renamed from: d */
        public Drawable f160d;

        /* renamed from: f */
        public CharSequence f162f;

        /* renamed from: g */
        public View f163g;

        /* renamed from: h */
        public CharSequence f164h;

        /* renamed from: i */
        public CharSequence f165i;

        /* renamed from: j */
        public Drawable f166j;

        /* renamed from: k */
        public DialogInterface.OnClickListener f167k;

        /* renamed from: l */
        public CharSequence f168l;

        /* renamed from: m */
        public Drawable f169m;

        /* renamed from: n */
        public DialogInterface.OnClickListener f170n;

        /* renamed from: o */
        public CharSequence f171o;

        /* renamed from: p */
        public Drawable f172p;

        /* renamed from: q */
        public DialogInterface.OnClickListener f173q;

        /* renamed from: s */
        public DialogInterface.OnCancelListener f175s;

        /* renamed from: t */
        public DialogInterface.OnDismissListener f176t;

        /* renamed from: u */
        public DialogInterface.OnKeyListener f177u;

        /* renamed from: v */
        public CharSequence[] f178v;

        /* renamed from: w */
        public ListAdapter f179w;

        /* renamed from: x */
        public DialogInterface.OnClickListener f180x;

        /* renamed from: y */
        public int f181y;

        /* renamed from: z */
        public View f182z;

        /* renamed from: c */
        public int f159c = 0;

        /* renamed from: e */
        public int f161e = 0;

        /* renamed from: E */
        public boolean f144E = false;

        /* renamed from: I */
        public int f148I = -1;

        /* renamed from: Q */
        public boolean f156Q = true;

        /* renamed from: r */
        public boolean f174r = true;

        /* renamed from: androidx.appcompat.app.AlertController$a$a */
        /* loaded from: classes.dex */
        public interface AbstractC0079a {
            /* renamed from: a */
            void m43794a(ListView listView);
        }

        public C0074a(Context context) {
            this.f157a = context;
            this.f158b = (LayoutInflater) context.getSystemService("layout_inflater");
        }

        /* renamed from: a */
        public void m43796a(AlertController alertController) {
            View view = this.f163g;
            if (view != null) {
                alertController.m43808b(view);
            } else {
                CharSequence charSequence = this.f162f;
                if (charSequence != null) {
                    alertController.m43812a(charSequence);
                }
                Drawable drawable = this.f160d;
                if (drawable != null) {
                    alertController.m43820a(drawable);
                }
                int i = this.f159c;
                if (i != 0) {
                    alertController.m43804c(i);
                }
                int i2 = this.f161e;
                if (i2 != 0) {
                    alertController.m43804c(alertController.m43800d(i2));
                }
            }
            CharSequence charSequence2 = this.f164h;
            if (charSequence2 != null) {
                alertController.m43806b(charSequence2);
            }
            if (!(this.f165i == null && this.f166j == null)) {
                alertController.m43822a(-1, this.f165i, this.f167k, (Message) null, this.f166j);
            }
            if (!(this.f168l == null && this.f169m == null)) {
                alertController.m43822a(-2, this.f168l, this.f170n, (Message) null, this.f169m);
            }
            if (!(this.f171o == null && this.f172p == null)) {
                alertController.m43822a(-3, this.f171o, this.f173q, (Message) null, this.f172p);
            }
            if (!(this.f178v == null && this.f150K == null && this.f179w == null)) {
                m43795b(alertController);
            }
            View view2 = this.f182z;
            if (view2 == null) {
                int i3 = this.f181y;
                if (i3 != 0) {
                    alertController.m43824a(i3);
                }
            } else if (this.f144E) {
                alertController.m43818a(view2, this.f140A, this.f141B, this.f142C, this.f143D);
            } else {
                alertController.m43803c(view2);
            }
        }

        /* renamed from: b */
        private void m43795b(final AlertController alertController) {
            ListAdapter listAdapter;
            int i;
            final RecycleListView recycleListView = (RecycleListView) this.f158b.inflate(alertController.f110l, (ViewGroup) null);
            if (this.f146G) {
                Cursor cursor = this.f150K;
                if (cursor == null) {
                    listAdapter = new ArrayAdapter<CharSequence>(this.f157a, alertController.f111m, 16908308, this.f178v) { // from class: androidx.appcompat.app.AlertController.a.1
                        @Override // android.widget.ArrayAdapter, android.widget.Adapter
                        public View getView(int i2, View view, ViewGroup viewGroup) {
                            View view2 = super.getView(i2, view, viewGroup);
                            if (C0074a.this.f145F != null && C0074a.this.f145F[i2]) {
                                recycleListView.setItemChecked(i2, true);
                            }
                            return view2;
                        }
                    };
                } else {
                    listAdapter = new CursorAdapter(this.f157a, cursor, false) { // from class: androidx.appcompat.app.AlertController.a.2

                        /* renamed from: d */
                        private final int f188d;

                        /* renamed from: e */
                        private final int f189e;

                        {
                            Cursor cursor2 = getCursor();
                            this.f188d = cursor2.getColumnIndexOrThrow(C0074a.this.f151L);
                            this.f189e = cursor2.getColumnIndexOrThrow(C0074a.this.f152M);
                        }

                        @Override // android.widget.CursorAdapter
                        public void bindView(View view, Context context, Cursor cursor2) {
                            ((CheckedTextView) view.findViewById(16908308)).setText(cursor2.getString(this.f188d));
                            RecycleListView recycleListView2 = recycleListView;
                            int position = cursor2.getPosition();
                            boolean z = true;
                            if (cursor2.getInt(this.f189e) != 1) {
                                z = false;
                            }
                            recycleListView2.setItemChecked(position, z);
                        }

                        @Override // android.widget.CursorAdapter
                        public View newView(Context context, Cursor cursor2, ViewGroup viewGroup) {
                            return C0074a.this.f158b.inflate(alertController.f111m, viewGroup, false);
                        }
                    };
                }
            } else {
                if (this.f147H) {
                    i = alertController.f112n;
                } else {
                    i = alertController.f113o;
                }
                Cursor cursor2 = this.f150K;
                if (cursor2 != null) {
                    listAdapter = new SimpleCursorAdapter(this.f157a, i, cursor2, new String[]{this.f151L}, new int[]{16908308});
                } else {
                    listAdapter = this.f179w;
                    if (listAdapter == null) {
                        listAdapter = new C0081c(this.f157a, i, 16908308, this.f178v);
                    }
                }
            }
            AbstractC0079a aVar = this.f155P;
            if (aVar != null) {
                aVar.m43794a(recycleListView);
            }
            alertController.f108j = listAdapter;
            alertController.f109k = this.f148I;
            if (this.f180x != null) {
                recycleListView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: androidx.appcompat.app.AlertController.a.3
                    @Override // android.widget.AdapterView.OnItemClickListener
                    public void onItemClick(AdapterView<?> adapterView, View view, int i2, long j) {
                        C0074a.this.f180x.onClick(alertController.f99a, i2);
                        if (!C0074a.this.f147H) {
                            alertController.f99a.dismiss();
                        }
                    }
                });
            } else if (this.f149J != null) {
                recycleListView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: androidx.appcompat.app.AlertController.a.4
                    @Override // android.widget.AdapterView.OnItemClickListener
                    public void onItemClick(AdapterView<?> adapterView, View view, int i2, long j) {
                        if (C0074a.this.f145F != null) {
                            C0074a.this.f145F[i2] = recycleListView.isItemChecked(i2);
                        }
                        C0074a.this.f149J.onClick(alertController.f99a, i2, recycleListView.isItemChecked(i2));
                    }
                });
            }
            AdapterView.OnItemSelectedListener onItemSelectedListener = this.f154O;
            if (onItemSelectedListener != null) {
                recycleListView.setOnItemSelectedListener(onItemSelectedListener);
            }
            if (this.f147H) {
                recycleListView.setChoiceMode(1);
            } else if (this.f146G) {
                recycleListView.setChoiceMode(2);
            }
            alertController.f100b = recycleListView;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.appcompat.app.AlertController$c */
    /* loaded from: classes.dex */
    public static class C0081c extends ArrayAdapter<CharSequence> {
        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public boolean hasStableIds() {
            return true;
        }

        public C0081c(Context context, int i, int i2, CharSequence[] charSequenceArr) {
            super(context, i, i2, charSequenceArr);
        }
    }
}
