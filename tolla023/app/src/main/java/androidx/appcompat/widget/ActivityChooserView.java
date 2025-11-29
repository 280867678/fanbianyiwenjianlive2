package androidx.appcompat.widget;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.view.menu.AbstractC0146p;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import p006b.p007a.C0874d;
import p006b.p007a.C0876f;
import p006b.p007a.C0877g;
import p006b.p007a.C0878h;
import p006b.p007a.C0880j;
import p006b.p028g.p038l.AbstractC1097b;
import p006b.p028g.p038l.C1158w;
import p006b.p028g.p038l.p039f0.C1124c;

/* loaded from: classes.dex */
public class ActivityChooserView extends ViewGroup {

    /* renamed from: a */
    final C0168f f729a;

    /* renamed from: b */
    private final View$OnClickListenerC0169g f730b;

    /* renamed from: c */
    private final View f731c;

    /* renamed from: d */
    private final Drawable f732d;

    /* renamed from: e */
    final FrameLayout f733e;

    /* renamed from: f */
    private final ImageView f734f;

    /* renamed from: g */
    final FrameLayout f735g;

    /* renamed from: h */
    private final ImageView f736h;

    /* renamed from: i */
    private final int f737i;

    /* renamed from: j */
    AbstractC1097b f738j;

    /* renamed from: k */
    final DataSetObserver f739k;

    /* renamed from: l */
    private final ViewTreeObserver.OnGlobalLayoutListener f740l;

    /* renamed from: m */
    private C0277v f741m;

    /* renamed from: n */
    PopupWindow.OnDismissListener f742n;

    /* renamed from: o */
    boolean f743o;

    /* renamed from: p */
    int f744p;

    /* renamed from: q */
    private boolean f745q;

    /* renamed from: r */
    private int f746r;

    /* loaded from: classes.dex */
    public static class InnerLayout extends LinearLayout {

        /* renamed from: a */
        private static final int[] f747a = {16842964};

        public InnerLayout(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            C0242g0 m26736u = C0242g0.m26736u(context, attributeSet, f747a);
            setBackgroundDrawable(m26736u.m26750g(0));
            m26736u.m26734w();
        }
    }

    /* renamed from: androidx.appcompat.widget.ActivityChooserView$a */
    /* loaded from: classes.dex */
    class C0163a extends DataSetObserver {
        C0163a() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            super.onChanged();
            ActivityChooserView.this.f729a.notifyDataSetChanged();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            super.onInvalidated();
            ActivityChooserView.this.f729a.notifyDataSetInvalidated();
        }
    }

    /* renamed from: androidx.appcompat.widget.ActivityChooserView$b */
    /* loaded from: classes.dex */
    class ViewTreeObserver$OnGlobalLayoutListenerC0164b implements ViewTreeObserver.OnGlobalLayoutListener {
        ViewTreeObserver$OnGlobalLayoutListenerC0164b() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (ActivityChooserView.this.m27065b()) {
                if (!ActivityChooserView.this.isShown()) {
                    ActivityChooserView.this.getListPopupWindow().dismiss();
                    return;
                }
                ActivityChooserView.this.getListPopupWindow().show();
                AbstractC1097b abstractC1097b = ActivityChooserView.this.f738j;
                if (abstractC1097b == null) {
                    return;
                }
                abstractC1097b.m22859k(true);
            }
        }
    }

    /* renamed from: androidx.appcompat.widget.ActivityChooserView$c */
    /* loaded from: classes.dex */
    class C0165c extends View.AccessibilityDelegate {
        C0165c() {
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            C1124c.m22784H0(accessibilityNodeInfo).m22766Z(true);
        }
    }

    /* renamed from: androidx.appcompat.widget.ActivityChooserView$d */
    /* loaded from: classes.dex */
    class C0166d extends AbstractView$OnTouchListenerC0274u {
        C0166d(View view) {
            super(view);
        }

        @Override // androidx.appcompat.widget.AbstractView$OnTouchListenerC0274u
        /* renamed from: b */
        public AbstractC0146p mo26560b() {
            return ActivityChooserView.this.getListPopupWindow();
        }

        @Override // androidx.appcompat.widget.AbstractView$OnTouchListenerC0274u
        /* renamed from: c */
        protected boolean mo26559c() {
            ActivityChooserView.this.m27064c();
            return true;
        }

        @Override // androidx.appcompat.widget.AbstractView$OnTouchListenerC0274u
        /* renamed from: d */
        protected boolean mo26558d() {
            ActivityChooserView.this.m27066a();
            return true;
        }
    }

    /* renamed from: androidx.appcompat.widget.ActivityChooserView$e */
    /* loaded from: classes.dex */
    class C0167e extends DataSetObserver {
        C0167e() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            super.onChanged();
            ActivityChooserView.this.m27062e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.appcompat.widget.ActivityChooserView$f */
    /* loaded from: classes.dex */
    public class C0168f extends BaseAdapter {

        /* renamed from: a */
        private C0234d f753a;

        /* renamed from: b */
        private int f754b = 4;

        /* renamed from: c */
        private boolean f755c;

        /* renamed from: d */
        private boolean f756d;

        /* renamed from: e */
        private boolean f757e;

        C0168f() {
        }

        /* renamed from: a */
        public int m27058a() {
            throw null;
        }

        /* renamed from: b */
        public C0234d m27057b() {
            return this.f753a;
        }

        /* renamed from: c */
        public ResolveInfo m27056c() {
            throw null;
        }

        /* renamed from: d */
        public int m27055d() {
            throw null;
        }

        /* renamed from: e */
        public boolean m27054e() {
            return this.f755c;
        }

        /* renamed from: f */
        public int m27053f() {
            int i = this.f754b;
            this.f754b = SubsamplingScaleImageView.TILE_SIZE_AUTO;
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
            int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
            int count = getCount();
            View view = null;
            int i2 = 0;
            for (int i3 = 0; i3 < count; i3++) {
                view = getView(i3, view, null);
                view.measure(makeMeasureSpec, makeMeasureSpec2);
                i2 = Math.max(i2, view.getMeasuredWidth());
            }
            this.f754b = i;
            return i2;
        }

        /* renamed from: g */
        public void m27052g(C0234d c0234d) {
            if (ActivityChooserView.this.f729a.m27057b() != null && ActivityChooserView.this.isShown()) {
                DataSetObserver dataSetObserver = ActivityChooserView.this.f739k;
                throw null;
            } else if (c0234d == null || !ActivityChooserView.this.isShown()) {
                notifyDataSetChanged();
            } else {
                DataSetObserver dataSetObserver2 = ActivityChooserView.this.f739k;
                throw null;
            }
        }

        @Override // android.widget.Adapter
        public int getCount() {
            throw null;
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            int itemViewType = getItemViewType(i);
            if (itemViewType == 0) {
                boolean z = this.f755c;
                throw null;
            } else if (itemViewType != 1) {
                throw new IllegalArgumentException();
            } else {
                return null;
            }
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public int getItemViewType(int i) {
            return (!this.f757e || i != getCount() - 1) ? 0 : 1;
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            int itemViewType = getItemViewType(i);
            if (itemViewType != 0) {
                if (itemViewType != 1) {
                    throw new IllegalArgumentException();
                }
                if (view != null && view.getId() == 1) {
                    return view;
                }
                View inflate = LayoutInflater.from(ActivityChooserView.this.getContext()).inflate(C0877g.f4362f, viewGroup, false);
                inflate.setId(1);
                ((TextView) inflate.findViewById(C0876f.f4327S)).setText(ActivityChooserView.this.getContext().getString(C0878h.f4380b));
                return inflate;
            }
            if (view == null || view.getId() != C0876f.f4354x) {
                view = LayoutInflater.from(ActivityChooserView.this.getContext()).inflate(C0877g.f4362f, viewGroup, false);
            }
            PackageManager packageManager = ActivityChooserView.this.getContext().getPackageManager();
            ResolveInfo resolveInfo = (ResolveInfo) getItem(i);
            ((ImageView) view.findViewById(C0876f.f4352v)).setImageDrawable(resolveInfo.loadIcon(packageManager));
            ((TextView) view.findViewById(C0876f.f4327S)).setText(resolveInfo.loadLabel(packageManager));
            if (!this.f755c || i != 0 || !this.f756d) {
                view.setActivated(false);
            } else {
                view.setActivated(true);
            }
            return view;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public int getViewTypeCount() {
            return 3;
        }

        /* renamed from: h */
        public void m27051h(int i) {
            if (this.f754b != i) {
                this.f754b = i;
                notifyDataSetChanged();
            }
        }

        /* renamed from: i */
        public void m27050i(boolean z, boolean z2) {
            if (this.f755c == z && this.f756d == z2) {
                return;
            }
            this.f755c = z;
            this.f756d = z2;
            notifyDataSetChanged();
        }

        /* renamed from: j */
        public void m27049j(boolean z) {
            if (this.f757e != z) {
                this.f757e = z;
                notifyDataSetChanged();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.appcompat.widget.ActivityChooserView$g */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC0169g implements AdapterView.OnItemClickListener, View.OnClickListener, View.OnLongClickListener, PopupWindow.OnDismissListener {
        View$OnClickListenerC0169g() {
        }

        /* renamed from: a */
        private void m27048a() {
            PopupWindow.OnDismissListener onDismissListener = ActivityChooserView.this.f742n;
            if (onDismissListener != null) {
                onDismissListener.onDismiss();
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ActivityChooserView activityChooserView = ActivityChooserView.this;
            if (view == activityChooserView.f735g) {
                activityChooserView.m27066a();
                ActivityChooserView.this.f729a.m27056c();
                ActivityChooserView.this.f729a.m27057b();
                throw null;
            } else if (view != activityChooserView.f733e) {
                throw new IllegalArgumentException();
            } else {
                activityChooserView.f743o = false;
                activityChooserView.m27063d(activityChooserView.f744p);
            }
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            m27048a();
            AbstractC1097b abstractC1097b = ActivityChooserView.this.f738j;
            if (abstractC1097b != null) {
                abstractC1097b.m22859k(false);
            }
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            int itemViewType = ((C0168f) adapterView.getAdapter()).getItemViewType(i);
            if (itemViewType != 0) {
                if (itemViewType != 1) {
                    throw new IllegalArgumentException();
                }
                ActivityChooserView.this.m27063d(SubsamplingScaleImageView.TILE_SIZE_AUTO);
                return;
            }
            ActivityChooserView.this.m27066a();
            ActivityChooserView activityChooserView = ActivityChooserView.this;
            if (!activityChooserView.f743o) {
                activityChooserView.f729a.m27054e();
                ActivityChooserView.this.f729a.m27057b();
                throw null;
            } else if (i <= 0) {
            } else {
                activityChooserView.f729a.m27057b();
                throw null;
            }
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            ActivityChooserView activityChooserView = ActivityChooserView.this;
            if (view == activityChooserView.f735g) {
                if (activityChooserView.f729a.getCount() > 0) {
                    ActivityChooserView activityChooserView2 = ActivityChooserView.this;
                    activityChooserView2.f743o = true;
                    activityChooserView2.m27063d(activityChooserView2.f744p);
                }
                return true;
            }
            throw new IllegalArgumentException();
        }
    }

    public ActivityChooserView(Context context) {
        this(context, null);
    }

    public ActivityChooserView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ActivityChooserView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f739k = new C0163a();
        this.f740l = new ViewTreeObserver$OnGlobalLayoutListenerC0164b();
        this.f744p = 4;
        int[] iArr = C0880j.f4418E;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i, 0);
        C1158w.m22578l0(this, context, iArr, attributeSet, obtainStyledAttributes, i, 0);
        this.f744p = obtainStyledAttributes.getInt(C0880j.f4428G, 4);
        Drawable drawable = obtainStyledAttributes.getDrawable(C0880j.f4423F);
        obtainStyledAttributes.recycle();
        LayoutInflater.from(getContext()).inflate(C0877g.f4361e, (ViewGroup) this, true);
        View$OnClickListenerC0169g view$OnClickListenerC0169g = new View$OnClickListenerC0169g();
        this.f730b = view$OnClickListenerC0169g;
        View findViewById = findViewById(C0876f.f4340j);
        this.f731c = findViewById;
        this.f732d = findViewById.getBackground();
        FrameLayout frameLayout = (FrameLayout) findViewById(C0876f.f4348r);
        this.f735g = frameLayout;
        frameLayout.setOnClickListener(view$OnClickListenerC0169g);
        frameLayout.setOnLongClickListener(view$OnClickListenerC0169g);
        int i2 = C0876f.f4353w;
        this.f736h = (ImageView) frameLayout.findViewById(i2);
        FrameLayout frameLayout2 = (FrameLayout) findViewById(C0876f.f4350t);
        frameLayout2.setOnClickListener(view$OnClickListenerC0169g);
        frameLayout2.setAccessibilityDelegate(new C0165c());
        frameLayout2.setOnTouchListener(new C0166d(frameLayout2));
        this.f733e = frameLayout2;
        ImageView imageView = (ImageView) frameLayout2.findViewById(i2);
        this.f734f = imageView;
        imageView.setImageDrawable(drawable);
        C0168f c0168f = new C0168f();
        this.f729a = c0168f;
        c0168f.registerDataSetObserver(new C0167e());
        Resources resources = context.getResources();
        this.f737i = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(C0874d.f4254d));
    }

    /* renamed from: a */
    public boolean m27066a() {
        if (m27065b()) {
            getListPopupWindow().dismiss();
            ViewTreeObserver viewTreeObserver = getViewTreeObserver();
            if (!viewTreeObserver.isAlive()) {
                return true;
            }
            viewTreeObserver.removeGlobalOnLayoutListener(this.f740l);
            return true;
        }
        return true;
    }

    /* renamed from: b */
    public boolean m27065b() {
        return getListPopupWindow().mo26535a();
    }

    /* renamed from: c */
    public boolean m27064c() {
        if (m27065b() || !this.f745q) {
            return false;
        }
        this.f743o = false;
        m27063d(this.f744p);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void m27063d(int i) {
        C0168f c0168f;
        C0277v listPopupWindow;
        if (this.f729a.m27057b() != null) {
            getViewTreeObserver().addOnGlobalLayoutListener(this.f740l);
            boolean z = this.f735g.getVisibility() == 0;
            int m27058a = this.f729a.m27058a();
            if (i != Integer.MAX_VALUE) {
                int i2 = z ? 1 : 0;
                int i3 = z ? 1 : 0;
                if (m27058a > i + i2) {
                    this.f729a.m27049j(true);
                    c0168f = this.f729a;
                    i--;
                    c0168f.m27051h(i);
                    listPopupWindow = getListPopupWindow();
                    if (!listPopupWindow.mo26535a()) {
                        return;
                    }
                    if (this.f743o || !z) {
                        this.f729a.m27050i(true, z);
                    } else {
                        this.f729a.m27050i(false, false);
                    }
                    listPopupWindow.m26547E(Math.min(this.f729a.m27053f(), this.f737i));
                    listPopupWindow.show();
                    AbstractC1097b abstractC1097b = this.f738j;
                    if (abstractC1097b != null) {
                        abstractC1097b.m22859k(true);
                    }
                    listPopupWindow.mo26529k().setContentDescription(getContext().getString(C0878h.f4381c));
                    listPopupWindow.mo26529k().setSelector(new ColorDrawable(0));
                    return;
                }
            }
            this.f729a.m27049j(false);
            c0168f = this.f729a;
            c0168f.m27051h(i);
            listPopupWindow = getListPopupWindow();
            if (!listPopupWindow.mo26535a()) {
            }
        } else {
            throw new IllegalStateException("No data model. Did you call #setDataModel?");
        }
    }

    /* renamed from: e */
    void m27062e() {
        View view;
        Drawable drawable;
        if (this.f729a.getCount() > 0) {
            this.f733e.setEnabled(true);
        } else {
            this.f733e.setEnabled(false);
        }
        int m27058a = this.f729a.m27058a();
        int m27055d = this.f729a.m27055d();
        if (m27058a == 1 || (m27058a > 1 && m27055d > 0)) {
            this.f735g.setVisibility(0);
            ResolveInfo m27056c = this.f729a.m27056c();
            PackageManager packageManager = getContext().getPackageManager();
            this.f736h.setImageDrawable(m27056c.loadIcon(packageManager));
            if (this.f746r != 0) {
                this.f735g.setContentDescription(getContext().getString(this.f746r, m27056c.loadLabel(packageManager)));
            }
        } else {
            this.f735g.setVisibility(8);
        }
        if (this.f735g.getVisibility() == 0) {
            view = this.f731c;
            drawable = this.f732d;
        } else {
            view = this.f731c;
            drawable = null;
        }
        view.setBackgroundDrawable(drawable);
    }

    public C0234d getDataModel() {
        return this.f729a.m27057b();
    }

    C0277v getListPopupWindow() {
        if (this.f741m == null) {
            C0277v c0277v = new C0277v(getContext());
            this.f741m = c0277v;
            c0277v.mo26527o(this.f729a);
            this.f741m.m26549C(this);
            this.f741m.m26543I(true);
            this.f741m.m26541K(this.f730b);
            this.f741m.m26542J(this.f730b);
        }
        return this.f741m;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f729a.m27057b() == null) {
            this.f745q = true;
            return;
        }
        throw null;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.f729a.m27057b() == null) {
            ViewTreeObserver viewTreeObserver = getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeGlobalOnLayoutListener(this.f740l);
            }
            if (m27065b()) {
                m27066a();
            }
            this.f745q = false;
            return;
        }
        throw null;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.f731c.layout(0, 0, i3 - i, i4 - i2);
        if (!m27065b()) {
            m27066a();
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        View view = this.f731c;
        if (this.f735g.getVisibility() != 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 1073741824);
        }
        measureChild(view, i, i2);
        setMeasuredDimension(view.getMeasuredWidth(), view.getMeasuredHeight());
    }

    public void setActivityChooserModel(C0234d c0234d) {
        this.f729a.m27052g(c0234d);
        if (m27065b()) {
            m27066a();
            m27064c();
        }
    }

    /* renamed from: setDefaultActionButtonContentDescription */
    public void m27061xf83c04a(int i) {
        this.f746r = i;
    }

    /* renamed from: setExpandActivityOverflowButtonContentDescription */
    public void m27060xb1e097a2(int i) {
        this.f734f.setContentDescription(getContext().getString(i));
    }

    /* renamed from: setExpandActivityOverflowButtonDrawable */
    public void m27059x3767713d(Drawable drawable) {
        this.f734f.setImageDrawable(drawable);
    }

    public void setInitialActivityCount(int i) {
        this.f744p = i;
    }

    public void setOnDismissListener(PopupWindow.OnDismissListener onDismissListener) {
        this.f742n = onDismissListener;
    }

    public void setProvider(AbstractC1097b abstractC1097b) {
        this.f738j = abstractC1097b;
    }
}
