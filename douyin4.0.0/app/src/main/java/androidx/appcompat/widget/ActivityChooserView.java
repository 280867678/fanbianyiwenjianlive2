package androidx.appcompat.widget;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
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
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.appcompat.C0060R;
import androidx.appcompat.view.menu.ShowableListMenu;
import androidx.appcompat.widget.ActivityChooserModel;
import androidx.core.view.ActionProvider;
import androidx.core.view.ViewCompat;
import androidx.core.view.p034a.AccessibilityNodeInfoCompat;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* loaded from: classes.dex */
public class ActivityChooserView extends ViewGroup implements ActivityChooserModel.AbstractC0247a {

    /* renamed from: a */
    final C0189a f1012a;

    /* renamed from: b */
    final FrameLayout f1013b;

    /* renamed from: c */
    final FrameLayout f1014c;

    /* renamed from: d */
    ActionProvider f1015d;

    /* renamed from: e */
    final DataSetObserver f1016e;

    /* renamed from: f */
    PopupWindow.OnDismissListener f1017f;

    /* renamed from: g */
    boolean f1018g;

    /* renamed from: h */
    int f1019h;

    /* renamed from: i */
    private final View$OnClickListenerC0190b f1020i;

    /* renamed from: j */
    private final View f1021j;

    /* renamed from: k */
    private final Drawable f1022k;

    /* renamed from: l */
    private final ImageView f1023l;

    /* renamed from: m */
    private final ImageView f1024m;

    /* renamed from: n */
    private final int f1025n;

    /* renamed from: o */
    private final ViewTreeObserver.OnGlobalLayoutListener f1026o;

    /* renamed from: p */
    private ListPopupWindow f1027p;

    /* renamed from: q */
    private boolean f1028q;

    /* renamed from: r */
    private int f1029r;

    public ActivityChooserView(@NonNull Context context) {
        this(context, null);
    }

    public ActivityChooserView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ActivityChooserView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f1016e = new DataSetObserver() { // from class: androidx.appcompat.widget.ActivityChooserView.1
            @Override // android.database.DataSetObserver
            public void onChanged() {
                super.onChanged();
                ActivityChooserView.this.f1012a.notifyDataSetChanged();
            }

            @Override // android.database.DataSetObserver
            public void onInvalidated() {
                super.onInvalidated();
                ActivityChooserView.this.f1012a.notifyDataSetInvalidated();
            }
        };
        this.f1026o = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: androidx.appcompat.widget.ActivityChooserView.2
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                if (!ActivityChooserView.this.m43027c()) {
                    return;
                }
                if (!ActivityChooserView.this.isShown()) {
                    ActivityChooserView.this.getListPopupWindow().mo42935d();
                    return;
                }
                ActivityChooserView.this.getListPopupWindow().mo42948a_();
                if (ActivityChooserView.this.f1015d != null) {
                    ActivityChooserView.this.f1015d.m38481a(true);
                }
            }
        };
        this.f1019h = 4;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0060R.styleable.ActivityChooserView, i, 0);
        ViewCompat.m39072a(this, context, C0060R.styleable.ActivityChooserView, attributeSet, obtainStyledAttributes, i, 0);
        this.f1019h = obtainStyledAttributes.getInt(C0060R.styleable.ActivityChooserView_initialActivityCount, 4);
        Drawable drawable = obtainStyledAttributes.getDrawable(C0060R.styleable.ActivityChooserView_expandActivityOverflowButtonDrawable);
        obtainStyledAttributes.recycle();
        LayoutInflater.from(getContext()).inflate(C0060R.C0063layout.abc_activity_chooser_view, (ViewGroup) this, true);
        this.f1020i = new View$OnClickListenerC0190b();
        this.f1021j = findViewById(C0060R.C0062id.activity_chooser_view_content);
        this.f1022k = this.f1021j.getBackground();
        this.f1014c = (FrameLayout) findViewById(C0060R.C0062id.default_activity_button);
        this.f1014c.setOnClickListener(this.f1020i);
        this.f1014c.setOnLongClickListener(this.f1020i);
        this.f1024m = (ImageView) this.f1014c.findViewById(C0060R.C0062id.image);
        FrameLayout frameLayout = (FrameLayout) findViewById(C0060R.C0062id.expand_activities_button);
        frameLayout.setOnClickListener(this.f1020i);
        frameLayout.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: androidx.appcompat.widget.ActivityChooserView.3
            @Override // android.view.View.AccessibilityDelegate
            public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                AccessibilityNodeInfoCompat.m38848a(accessibilityNodeInfo).m38751p(true);
            }
        });
        frameLayout.setOnTouchListener(new ForwardingListener(frameLayout) { // from class: androidx.appcompat.widget.ActivityChooserView.4
            @Override // androidx.appcompat.widget.ForwardingListener
            /* renamed from: a */
            public ShowableListMenu mo42393a() {
                return ActivityChooserView.this.getListPopupWindow();
            }

            @Override // androidx.appcompat.widget.ForwardingListener
            /* renamed from: b */
            protected boolean mo42392b() {
                ActivityChooserView.this.m43030a();
                return true;
            }

            @Override // androidx.appcompat.widget.ForwardingListener
            /* renamed from: c */
            protected boolean mo42391c() {
                ActivityChooserView.this.m43028b();
                return true;
            }
        });
        this.f1013b = frameLayout;
        this.f1023l = (ImageView) frameLayout.findViewById(C0060R.C0062id.image);
        this.f1023l.setImageDrawable(drawable);
        this.f1012a = new C0189a();
        this.f1012a.registerDataSetObserver(new DataSetObserver() { // from class: androidx.appcompat.widget.ActivityChooserView.5
            @Override // android.database.DataSetObserver
            public void onChanged() {
                super.onChanged();
                ActivityChooserView.this.m43026d();
            }
        });
        Resources resources = context.getResources();
        this.f1025n = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(C0060R.dimen.abc_config_prefDialogWidth));
    }

    @Override // androidx.appcompat.widget.ActivityChooserModel.AbstractC0247a
    public void setActivityChooserModel(ActivityChooserModel cVar) {
        this.f1012a.m43023a(cVar);
        if (m43027c()) {
            m43028b();
            m43030a();
        }
    }

    public void setExpandActivityOverflowButtonDrawable(Drawable drawable) {
        this.f1023l.setImageDrawable(drawable);
    }

    public void setExpandActivityOverflowButtonContentDescription(int i) {
        this.f1023l.setContentDescription(getContext().getString(i));
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void setProvider(ActionProvider bVar) {
        this.f1015d = bVar;
    }

    /* renamed from: a */
    public boolean m43030a() {
        if (m43027c() || !this.f1028q) {
            return false;
        }
        this.f1018g = false;
        m43029a(this.f1019h);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void m43029a(int r6) {
        /*
            r5 = this;
            androidx.appcompat.widget.ActivityChooserView$a r0 = r5.f1012a
            androidx.appcompat.widget.c r0 = r0.m43017e()
            if (r0 == 0) goto L_0x0096
            android.view.ViewTreeObserver r0 = r5.getViewTreeObserver()
            android.view.ViewTreeObserver$OnGlobalLayoutListener r1 = r5.f1026o
            r0.addOnGlobalLayoutListener(r1)
            android.widget.FrameLayout r0 = r5.f1014c
            int r0 = r0.getVisibility()
            r1 = 1
            r2 = 0
            if (r0 != 0) goto L_0x001d
            r0 = 1
            goto L_0x001e
        L_0x001d:
            r0 = 0
        L_0x001e:
            androidx.appcompat.widget.ActivityChooserView$a r3 = r5.f1012a
            int r3 = r3.m43019c()
            r4 = 2147483647(0x7fffffff, float:NaN)
            if (r6 == r4) goto L_0x0039
            int r4 = r6 + r0
            if (r3 <= r4) goto L_0x0039
            androidx.appcompat.widget.ActivityChooserView$a r3 = r5.f1012a
            r3.m43022a(r1)
            androidx.appcompat.widget.ActivityChooserView$a r3 = r5.f1012a
            int r6 = r6 - r1
            r3.m43024a(r6)
            goto L_0x0043
        L_0x0039:
            androidx.appcompat.widget.ActivityChooserView$a r3 = r5.f1012a
            r3.m43022a(r2)
            androidx.appcompat.widget.ActivityChooserView$a r3 = r5.f1012a
            r3.m43024a(r6)
        L_0x0043:
            androidx.appcompat.widget.ListPopupWindow r6 = r5.getListPopupWindow()
            boolean r3 = r6.mo42931e()
            if (r3 != 0) goto L_0x0095
            boolean r3 = r5.f1018g
            if (r3 != 0) goto L_0x005a
            if (r0 != 0) goto L_0x0054
            goto L_0x005a
        L_0x0054:
            androidx.appcompat.widget.ActivityChooserView$a r0 = r5.f1012a
            r0.m43021a(r2, r2)
            goto L_0x005f
        L_0x005a:
            androidx.appcompat.widget.ActivityChooserView$a r3 = r5.f1012a
            r3.m43021a(r1, r0)
        L_0x005f:
            androidx.appcompat.widget.ActivityChooserView$a r0 = r5.f1012a
            int r0 = r0.m43025a()
            int r3 = r5.f1025n
            int r0 = java.lang.Math.min(r0, r3)
            r6.m42922i(r0)
            r6.mo42948a_()
            androidx.core.view.b r0 = r5.f1015d
            if (r0 == 0) goto L_0x0078
            r0.m38481a(r1)
        L_0x0078:
            android.widget.ListView r0 = r6.mo42941b_()
            android.content.Context r1 = r5.getContext()
            int r3 = androidx.appcompat.C0060R.string.abc_activitychooserview_choose_application
            java.lang.String r1 = r1.getString(r3)
            r0.setContentDescription(r1)
            android.widget.ListView r6 = r6.mo42941b_()
            android.graphics.drawable.ColorDrawable r0 = new android.graphics.drawable.ColorDrawable
            r0.<init>(r2)
            r6.setSelector(r0)
        L_0x0095:
            return
        L_0x0096:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "No data model. Did you call #setDataModel?"
            r6.<init>(r0)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActivityChooserView.m43029a(int):void");
    }

    /* renamed from: b */
    public boolean m43028b() {
        if (!m43027c()) {
            return true;
        }
        getListPopupWindow().mo42935d();
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (!viewTreeObserver.isAlive()) {
            return true;
        }
        viewTreeObserver.removeGlobalOnLayoutListener(this.f1026o);
        return true;
    }

    /* renamed from: c */
    public boolean m43027c() {
        return getListPopupWindow().mo42931e();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        ActivityChooserModel e = this.f1012a.m43017e();
        if (e != null) {
            e.registerObserver(this.f1016e);
        }
        this.f1028q = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ActivityChooserModel e = this.f1012a.m43017e();
        if (e != null) {
            e.unregisterObserver(this.f1016e);
        }
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeGlobalOnLayoutListener(this.f1026o);
        }
        if (m43027c()) {
            m43028b();
        }
        this.f1028q = false;
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        View view = this.f1021j;
        if (this.f1014c.getVisibility() != 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 1073741824);
        }
        measureChild(view, i, i2);
        setMeasuredDimension(view.getMeasuredWidth(), view.getMeasuredHeight());
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.f1021j.layout(0, 0, i3 - i, i4 - i2);
        if (!m43027c()) {
            m43028b();
        }
    }

    public ActivityChooserModel getDataModel() {
        return this.f1012a.m43017e();
    }

    public void setOnDismissListener(PopupWindow.OnDismissListener onDismissListener) {
        this.f1017f = onDismissListener;
    }

    public void setInitialActivityCount(int i) {
        this.f1019h = i;
    }

    public void setDefaultActionButtonContentDescription(int i) {
        this.f1029r = i;
    }

    ListPopupWindow getListPopupWindow() {
        if (this.f1027p == null) {
            this.f1027p = new ListPopupWindow(getContext());
            this.f1027p.mo42951a(this.f1012a);
            this.f1027p.m42943b(this);
            this.f1027p.m42949a(true);
            this.f1027p.m42953a((AdapterView.OnItemClickListener) this.f1020i);
            this.f1027p.m42950a((PopupWindow.OnDismissListener) this.f1020i);
        }
        return this.f1027p;
    }

    /* renamed from: d */
    void m43026d() {
        if (this.f1012a.getCount() > 0) {
            this.f1013b.setEnabled(true);
        } else {
            this.f1013b.setEnabled(false);
        }
        int c = this.f1012a.m43019c();
        int d = this.f1012a.m43018d();
        if (c == 1 || (c > 1 && d > 0)) {
            this.f1014c.setVisibility(0);
            ResolveInfo b = this.f1012a.m43020b();
            PackageManager packageManager = getContext().getPackageManager();
            this.f1024m.setImageDrawable(b.loadIcon(packageManager));
            if (this.f1029r != 0) {
                this.f1014c.setContentDescription(getContext().getString(this.f1029r, b.loadLabel(packageManager)));
            }
        } else {
            this.f1014c.setVisibility(8);
        }
        if (this.f1014c.getVisibility() == 0) {
            this.f1021j.setBackgroundDrawable(this.f1022k);
        } else {
            this.f1021j.setBackgroundDrawable(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.appcompat.widget.ActivityChooserView$b */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC0190b implements View.OnClickListener, View.OnLongClickListener, AdapterView.OnItemClickListener, PopupWindow.OnDismissListener {
        View$OnClickListenerC0190b() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            switch (((C0189a) adapterView.getAdapter()).getItemViewType(i)) {
                case 0:
                    ActivityChooserView.this.m43028b();
                    if (!ActivityChooserView.this.f1018g) {
                        if (!ActivityChooserView.this.f1012a.m43016f()) {
                            i++;
                        }
                        Intent b = ActivityChooserView.this.f1012a.m43017e().m42647b(i);
                        if (b != null) {
                            b.addFlags(524288);
                            ActivityChooserView.this.getContext().startActivity(b);
                            return;
                        }
                        return;
                    } else if (i > 0) {
                        ActivityChooserView.this.f1012a.m43017e().m42645c(i);
                        return;
                    } else {
                        return;
                    }
                case 1:
                    ActivityChooserView.this.m43029a(Integer.MAX_VALUE);
                    return;
                default:
                    throw new IllegalArgumentException();
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (view == ActivityChooserView.this.f1014c) {
                ActivityChooserView.this.m43028b();
                Intent b = ActivityChooserView.this.f1012a.m43017e().m42647b(ActivityChooserView.this.f1012a.m43017e().m42652a(ActivityChooserView.this.f1012a.m43020b()));
                if (b != null) {
                    b.addFlags(524288);
                    ActivityChooserView.this.getContext().startActivity(b);
                }
            } else if (view == ActivityChooserView.this.f1013b) {
                ActivityChooserView activityChooserView = ActivityChooserView.this;
                activityChooserView.f1018g = false;
                activityChooserView.m43029a(activityChooserView.f1019h);
            } else {
                throw new IllegalArgumentException();
            }
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            if (view == ActivityChooserView.this.f1014c) {
                if (ActivityChooserView.this.f1012a.getCount() > 0) {
                    ActivityChooserView activityChooserView = ActivityChooserView.this;
                    activityChooserView.f1018g = true;
                    activityChooserView.m43029a(activityChooserView.f1019h);
                }
                return true;
            }
            throw new IllegalArgumentException();
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            m43015a();
            if (ActivityChooserView.this.f1015d != null) {
                ActivityChooserView.this.f1015d.m38481a(false);
            }
        }

        /* renamed from: a */
        private void m43015a() {
            if (ActivityChooserView.this.f1017f != null) {
                ActivityChooserView.this.f1017f.onDismiss();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.appcompat.widget.ActivityChooserView$a */
    /* loaded from: classes.dex */
    public class C0189a extends BaseAdapter {

        /* renamed from: a */
        public static final int f1036a = Integer.MAX_VALUE;

        /* renamed from: b */
        public static final int f1037b = 4;

        /* renamed from: d */
        private static final int f1038d = 0;

        /* renamed from: e */
        private static final int f1039e = 1;

        /* renamed from: f */
        private static final int f1040f = 3;

        /* renamed from: g */
        private ActivityChooserModel f1042g;

        /* renamed from: h */
        private int f1043h = 4;

        /* renamed from: i */
        private boolean f1044i;

        /* renamed from: j */
        private boolean f1045j;

        /* renamed from: k */
        private boolean f1046k;

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public int getViewTypeCount() {
            return 3;
        }

        C0189a() {
        }

        /* renamed from: a */
        public void m43023a(ActivityChooserModel cVar) {
            ActivityChooserModel e = ActivityChooserView.this.f1012a.m43017e();
            if (e != null && ActivityChooserView.this.isShown()) {
                e.unregisterObserver(ActivityChooserView.this.f1016e);
            }
            this.f1042g = cVar;
            if (cVar != null && ActivityChooserView.this.isShown()) {
                cVar.registerObserver(ActivityChooserView.this.f1016e);
            }
            notifyDataSetChanged();
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public int getItemViewType(int i) {
            return (!this.f1046k || i != getCount() - 1) ? 0 : 1;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            int b = this.f1042g.m42648b();
            if (!this.f1044i && this.f1042g.m42646c() != null) {
                b--;
            }
            int min = Math.min(b, this.f1043h);
            return this.f1046k ? min + 1 : min;
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            switch (getItemViewType(i)) {
                case 0:
                    if (!this.f1044i && this.f1042g.m42646c() != null) {
                        i++;
                    }
                    return this.f1042g.m42655a(i);
                case 1:
                    return null;
                default:
                    throw new IllegalArgumentException();
            }
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            switch (getItemViewType(i)) {
                case 0:
                    if (view == null || view.getId() != C0060R.C0062id.list_item) {
                        view = LayoutInflater.from(ActivityChooserView.this.getContext()).inflate(C0060R.C0063layout.abc_activity_chooser_view_list_item, viewGroup, false);
                    }
                    PackageManager packageManager = ActivityChooserView.this.getContext().getPackageManager();
                    ResolveInfo resolveInfo = (ResolveInfo) getItem(i);
                    ((ImageView) view.findViewById(C0060R.C0062id.icon)).setImageDrawable(resolveInfo.loadIcon(packageManager));
                    ((TextView) view.findViewById(C0060R.C0062id.title)).setText(resolveInfo.loadLabel(packageManager));
                    if (!this.f1044i || i != 0 || !this.f1045j) {
                        view.setActivated(false);
                    } else {
                        view.setActivated(true);
                    }
                    return view;
                case 1:
                    if (view != null && view.getId() == 1) {
                        return view;
                    }
                    View inflate = LayoutInflater.from(ActivityChooserView.this.getContext()).inflate(C0060R.C0063layout.abc_activity_chooser_view_list_item, viewGroup, false);
                    inflate.setId(1);
                    ((TextView) inflate.findViewById(C0060R.C0062id.title)).setText(ActivityChooserView.this.getContext().getString(C0060R.string.abc_activity_chooser_view_see_all));
                    return inflate;
                default:
                    throw new IllegalArgumentException();
            }
        }

        /* renamed from: a */
        public int m43025a() {
            int i = this.f1043h;
            this.f1043h = Integer.MAX_VALUE;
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
            this.f1043h = i;
            return i2;
        }

        /* renamed from: a */
        public void m43024a(int i) {
            if (this.f1043h != i) {
                this.f1043h = i;
                notifyDataSetChanged();
            }
        }

        /* renamed from: b */
        public ResolveInfo m43020b() {
            return this.f1042g.m42646c();
        }

        /* renamed from: a */
        public void m43022a(boolean z) {
            if (this.f1046k != z) {
                this.f1046k = z;
                notifyDataSetChanged();
            }
        }

        /* renamed from: c */
        public int m43019c() {
            return this.f1042g.m42648b();
        }

        /* renamed from: d */
        public int m43018d() {
            return this.f1042g.m42642e();
        }

        /* renamed from: e */
        public ActivityChooserModel m43017e() {
            return this.f1042g;
        }

        /* renamed from: a */
        public void m43021a(boolean z, boolean z2) {
            if (this.f1044i != z || this.f1045j != z2) {
                this.f1044i = z;
                this.f1045j = z2;
                notifyDataSetChanged();
            }
        }

        /* renamed from: f */
        public boolean m43016f() {
            return this.f1044i;
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* loaded from: classes.dex */
    public static class InnerLayout extends LinearLayout {

        /* renamed from: a */
        private static final int[] f1035a = {16842964};

        public InnerLayout(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TintTypedArray a = TintTypedArray.m42709a(context, attributeSet, f1035a);
            setBackgroundDrawable(a.m42718a(0));
            a.m42694f();
        }
    }
}
