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
import androidx.appcompat.view.menu.AbstractC0136p;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import p006b.p007a.C0848d;
import p006b.p007a.C0850f;
import p006b.p007a.C0851g;
import p006b.p007a.C0852h;
import p006b.p007a.C0854j;
import p006b.p028g.p038l.AbstractC1071b;
import p006b.p028g.p038l.C1132w;
import p006b.p028g.p038l.p039f0.C1098c;

/* loaded from: classes.dex */
public class ActivityChooserView extends ViewGroup {

    /* renamed from: a */
    final C0158f f729a;

    /* renamed from: b */
    private final View$OnClickListenerC0159g f730b;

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
    AbstractC1071b f738j;

    /* renamed from: k */
    final DataSetObserver f739k;

    /* renamed from: l */
    private final ViewTreeObserver.OnGlobalLayoutListener f740l;

    /* renamed from: m */
    private C0266v f741m;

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
            C0231g0 m1192u = C0231g0.m1192u(context, attributeSet, f747a);
            setBackgroundDrawable(m1192u.mo1706g(0));
            m1192u.mo1719w();
        }
    }

    /* renamed from: androidx.appcompat.widget.ActivityChooserView$a */
    /* loaded from: classes.dex */
    class C0153a extends DataSetObserver {
        C0153a() {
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
    class ViewTreeObserver$OnGlobalLayoutListenerC0154b implements ViewTreeObserver.OnGlobalLayoutListener {
        ViewTreeObserver$OnGlobalLayoutListenerC0154b() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (ActivityChooserView.this.mo1018b()) {
                if (!ActivityChooserView.this.isShown()) {
                    ActivityChooserView.this.getListPopupWindow().dismiss();
                    return;
                }
                ActivityChooserView.this.getListPopupWindow().show();
                AbstractC1071b abstractC1071b = ActivityChooserView.this.f738j;
                if (abstractC1071b == null) {
                    return;
                }
                abstractC1071b.mo5942k(true);
            }
        }
    }

    /* renamed from: androidx.appcompat.widget.ActivityChooserView$c */
    /* loaded from: classes.dex */
    class C0155c extends View.AccessibilityDelegate {
        C0155c() {
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            C1098c.m6090H0(accessibilityNodeInfo).mo6012Z(true);
        }
    }

    /* renamed from: androidx.appcompat.widget.ActivityChooserView$d */
    /* loaded from: classes.dex */
    class C0156d extends AbstractView$OnTouchListenerC0263u {
        C0156d(View view) {
            super(view);
        }

        @Override // androidx.appcompat.widget.AbstractView$OnTouchListenerC0263u
        /* renamed from: b */
        public AbstractC0136p mo459b() {
            return ActivityChooserView.this.getListPopupWindow();
        }

        @Override // androidx.appcompat.widget.AbstractView$OnTouchListenerC0263u
        /* renamed from: c */
        protected boolean mo460c() {
            ActivityChooserView.this.mo1019c();
            return true;
        }

        @Override // androidx.appcompat.widget.AbstractView$OnTouchListenerC0263u
        /* renamed from: d */
        protected boolean mo1039d() {
            ActivityChooserView.this.mo1017a();
            return true;
        }
    }

    /* renamed from: androidx.appcompat.widget.ActivityChooserView$e */
    /* loaded from: classes.dex */
    class C0157e extends DataSetObserver {
        C0157e() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            super.onChanged();
            ActivityChooserView.this.mo1021e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.appcompat.widget.ActivityChooserView$f */
    /* loaded from: classes.dex */
    public class C0158f extends BaseAdapter {

        /* renamed from: a */
        private C0223d f753a;

        /* renamed from: b */
        private int f754b = 4;

        /* renamed from: c */
        private boolean f755c;

        /* renamed from: d */
        private boolean f756d;

        /* renamed from: e */
        private boolean f757e;

        C0158f() {
        }

        /* renamed from: a */
        public int mo1041a() {
            throw null;
        }

        /* renamed from: b */
        public C0223d mo1042b() {
            return this.f753a;
        }

        /* renamed from: c */
        public ResolveInfo mo1043c() {
            throw null;
        }

        /* renamed from: d */
        public int mo1044d() {
            throw null;
        }

        /* renamed from: e */
        public boolean mo1045e() {
            return this.f755c;
        }

        /* renamed from: f */
        public int mo1046f() {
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
        public void mo1047g(C0223d c0223d) {
            if (ActivityChooserView.this.f729a.mo1042b() != null && ActivityChooserView.this.isShown()) {
                DataSetObserver dataSetObserver = ActivityChooserView.this.f739k;
                throw null;
            } else if (c0223d == null || !ActivityChooserView.this.isShown()) {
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
                View inflate = LayoutInflater.from(ActivityChooserView.this.getContext()).inflate(C0851g.f4371f, viewGroup, false);
                inflate.setId(1);
                ((TextView) inflate.findViewById(C0850f.f4336S)).setText(ActivityChooserView.this.getContext().getString(C0852h.f4389b));
                return inflate;
            }
            if (view == null || view.getId() != C0850f.f4363x) {
                view = LayoutInflater.from(ActivityChooserView.this.getContext()).inflate(C0851g.f4371f, viewGroup, false);
            }
            PackageManager packageManager = ActivityChooserView.this.getContext().getPackageManager();
            ResolveInfo resolveInfo = (ResolveInfo) getItem(i);
            ((ImageView) view.findViewById(C0850f.f4361v)).setImageDrawable(resolveInfo.loadIcon(packageManager));
            ((TextView) view.findViewById(C0850f.f4336S)).setText(resolveInfo.loadLabel(packageManager));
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
        public void mo1054h(int i) {
            if (this.f754b != i) {
                this.f754b = i;
                notifyDataSetChanged();
            }
        }

        /* renamed from: i */
        public void mo1055i(boolean z, boolean z2) {
            if (this.f755c == z && this.f756d == z2) {
                return;
            }
            this.f755c = z;
            this.f756d = z2;
            notifyDataSetChanged();
        }

        /* renamed from: j */
        public void mo1056j(boolean z) {
            if (this.f757e != z) {
                this.f757e = z;
                notifyDataSetChanged();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.appcompat.widget.ActivityChooserView$g */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC0159g implements AdapterView.OnItemClickListener, View.OnClickListener, View.OnLongClickListener, PopupWindow.OnDismissListener {
        View$OnClickListenerC0159g() {
        }

        /* renamed from: a */
        private void m848a() {
            PopupWindow.OnDismissListener onDismissListener = ActivityChooserView.this.f742n;
            if (onDismissListener != null) {
                onDismissListener.onDismiss();
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ActivityChooserView activityChooserView = ActivityChooserView.this;
            if (view == activityChooserView.f735g) {
                activityChooserView.mo1017a();
                ActivityChooserView.this.f729a.mo1043c();
                ActivityChooserView.this.f729a.mo1042b();
                throw null;
            } else if (view != activityChooserView.f733e) {
                throw new IllegalArgumentException();
            } else {
                activityChooserView.f743o = false;
                activityChooserView.mo1020d(activityChooserView.f744p);
            }
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            m848a();
            AbstractC1071b abstractC1071b = ActivityChooserView.this.f738j;
            if (abstractC1071b != null) {
                abstractC1071b.mo5942k(false);
            }
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            int itemViewType = ((C0158f) adapterView.getAdapter()).getItemViewType(i);
            if (itemViewType != 0) {
                if (itemViewType != 1) {
                    throw new IllegalArgumentException();
                }
                ActivityChooserView.this.mo1020d(SubsamplingScaleImageView.TILE_SIZE_AUTO);
                return;
            }
            ActivityChooserView.this.mo1017a();
            ActivityChooserView activityChooserView = ActivityChooserView.this;
            if (!activityChooserView.f743o) {
                activityChooserView.f729a.mo1045e();
                ActivityChooserView.this.f729a.mo1042b();
                throw null;
            } else if (i <= 0) {
            } else {
                activityChooserView.f729a.mo1042b();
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
                    activityChooserView2.mo1020d(activityChooserView2.f744p);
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
        this.f739k = new C0153a();
        this.f740l = new ViewTreeObserver$OnGlobalLayoutListenerC0154b();
        this.f744p = 4;
        int[] iArr = C0854j.f4427E;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i, 0);
        C1132w.m6315l0(this, context, iArr, attributeSet, obtainStyledAttributes, i, 0);
        this.f744p = obtainStyledAttributes.getInt(C0854j.f4437G, 4);
        Drawable drawable = obtainStyledAttributes.getDrawable(C0854j.f4432F);
        obtainStyledAttributes.recycle();
        LayoutInflater.from(getContext()).inflate(C0851g.f4370e, (ViewGroup) this, true);
        View$OnClickListenerC0159g view$OnClickListenerC0159g = new View$OnClickListenerC0159g();
        this.f730b = view$OnClickListenerC0159g;
        View findViewById = findViewById(C0850f.f4349j);
        this.f731c = findViewById;
        this.f732d = findViewById.getBackground();
        FrameLayout frameLayout = (FrameLayout) findViewById(C0850f.f4357r);
        this.f735g = frameLayout;
        frameLayout.setOnClickListener(view$OnClickListenerC0159g);
        frameLayout.setOnLongClickListener(view$OnClickListenerC0159g);
        int i2 = C0850f.f4362w;
        this.f736h = (ImageView) frameLayout.findViewById(i2);
        FrameLayout frameLayout2 = (FrameLayout) findViewById(C0850f.f4359t);
        frameLayout2.setOnClickListener(view$OnClickListenerC0159g);
        frameLayout2.setAccessibilityDelegate(new C0155c());
        frameLayout2.setOnTouchListener(new C0156d(frameLayout2));
        this.f733e = frameLayout2;
        ImageView imageView = (ImageView) frameLayout2.findViewById(i2);
        this.f734f = imageView;
        imageView.setImageDrawable(drawable);
        C0158f c0158f = new C0158f();
        this.f729a = c0158f;
        c0158f.registerDataSetObserver(new C0157e());
        Resources resources = context.getResources();
        this.f737i = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(C0848d.f4263d));
    }

    /* renamed from: a */
    public boolean mo1017a() {
        if (mo1018b()) {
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
    public boolean mo1018b() {
        return getListPopupWindow().mo558a();
    }

    /* renamed from: c */
    public boolean mo1019c() {
        if (mo1018b() || !this.f745q) {
            return false;
        }
        this.f743o = false;
        mo1020d(this.f744p);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void mo1020d(int i) {
        C0158f c0158f;
        C0266v listPopupWindow;
        if (this.f729a.mo1042b() != null) {
            getViewTreeObserver().addOnGlobalLayoutListener(this.f740l);
            boolean z = this.f735g.getVisibility() == 0;
            int mo1041a = this.f729a.mo1041a();
            if (i != Integer.MAX_VALUE) {
                int i2 = z ? 1 : 0;
                int i3 = z ? 1 : 0;
                if (mo1041a > i + i2) {
                    this.f729a.mo1056j(true);
                    c0158f = this.f729a;
                    i--;
                    c0158f.mo1054h(i);
                    listPopupWindow = getListPopupWindow();
                    if (!listPopupWindow.mo558a()) {
                        return;
                    }
                    if (this.f743o || !z) {
                        this.f729a.mo1055i(true, z);
                    } else {
                        this.f729a.mo1055i(false, false);
                    }
                    listPopupWindow.mo1854E(Math.min(this.f729a.mo1046f(), this.f737i));
                    listPopupWindow.show();
                    AbstractC1071b abstractC1071b = this.f738j;
                    if (abstractC1071b != null) {
                        abstractC1071b.mo5942k(true);
                    }
                    listPopupWindow.mo562k().setContentDescription(getContext().getString(C0852h.f4390c));
                    listPopupWindow.mo562k().setSelector(new ColorDrawable(0));
                    return;
                }
            }
            this.f729a.mo1056j(false);
            c0158f = this.f729a;
            c0158f.mo1054h(i);
            listPopupWindow = getListPopupWindow();
            if (!listPopupWindow.mo558a()) {
            }
        } else {
            throw new IllegalStateException("No data model. Did you call #setDataModel?");
        }
    }

    /* renamed from: e */
    void mo1021e() {
        View view;
        Drawable drawable;
        if (this.f729a.getCount() > 0) {
            this.f733e.setEnabled(true);
        } else {
            this.f733e.setEnabled(false);
        }
        int mo1041a = this.f729a.mo1041a();
        int mo1044d = this.f729a.mo1044d();
        if (mo1041a == 1 || (mo1041a > 1 && mo1044d > 0)) {
            this.f735g.setVisibility(0);
            ResolveInfo mo1043c = this.f729a.mo1043c();
            PackageManager packageManager = getContext().getPackageManager();
            this.f736h.setImageDrawable(mo1043c.loadIcon(packageManager));
            if (this.f746r != 0) {
                this.f735g.setContentDescription(getContext().getString(this.f746r, mo1043c.loadLabel(packageManager)));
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

    public C0223d getDataModel() {
        return this.f729a.mo1042b();
    }

    C0266v getListPopupWindow() {
        if (this.f741m == null) {
            C0266v c0266v = new C0266v(getContext());
            this.f741m = c0266v;
            c0266v.mo1195o(this.f729a);
            this.f741m.mo1852C(this);
            this.f741m.mo1858I(true);
            this.f741m.mo1860K(this.f730b);
            this.f741m.mo1859J(this.f730b);
        }
        return this.f741m;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f729a.mo1042b() == null) {
            this.f745q = true;
            return;
        }
        throw null;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.f729a.mo1042b() == null) {
            ViewTreeObserver viewTreeObserver = getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeGlobalOnLayoutListener(this.f740l);
            }
            if (mo1018b()) {
                mo1017a();
            }
            this.f745q = false;
            return;
        }
        throw null;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.f731c.layout(0, 0, i3 - i, i4 - i2);
        if (!mo1018b()) {
            mo1017a();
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

    public void setActivityChooserModel(C0223d c0223d) {
        this.f729a.mo1047g(c0223d);
        if (mo1018b()) {
            mo1017a();
            mo1019c();
        }
    }

    /* renamed from: setDefaultActionButtonContentDescription */
    public void m33025xf83c04a(int i) {
        this.f746r = i;
    }

    /* renamed from: setExpandActivityOverflowButtonContentDescription */
    public void m33024xb1e097a2(int i) {
        this.f734f.setContentDescription(getContext().getString(i));
    }

    /* renamed from: setExpandActivityOverflowButtonDrawable */
    public void m33023x3767713d(Drawable drawable) {
        this.f734f.setImageDrawable(drawable);
    }

    public void setInitialActivityCount(int i) {
        this.f744p = i;
    }

    public void setOnDismissListener(PopupWindow.OnDismissListener onDismissListener) {
        this.f742n = onDismissListener;
    }

    public void setProvider(AbstractC1071b abstractC1071b) {
        this.f738j = abstractC1071b;
    }
}
