package androidx.appcompat.widget;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.drawable.Drawable;
import android.os.Build;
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
import androidx.annotation.RestrictTo;
import androidx.appcompat.C0060R;
import androidx.appcompat.view.menu.ShowableListMenu;
import androidx.appcompat.widget.ActivityChooserModel;
import androidx.core.view.ActionProvider;
import androidx.core.view.p031a.AccessibilityNodeInfoCompat;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* loaded from: classes.dex */
public class ActivityChooserView extends ViewGroup implements ActivityChooserModel.AbstractC0243a {

    /* renamed from: i */
    private static final String f1017i = "ActivityChooserView";

    /* renamed from: a */
    final C0185a f1018a;

    /* renamed from: b */
    final FrameLayout f1019b;

    /* renamed from: c */
    final FrameLayout f1020c;

    /* renamed from: d */
    ActionProvider f1021d;

    /* renamed from: e */
    final DataSetObserver f1022e;

    /* renamed from: f */
    PopupWindow.OnDismissListener f1023f;

    /* renamed from: g */
    boolean f1024g;

    /* renamed from: h */
    int f1025h;

    /* renamed from: j */
    private final View$OnClickListenerC0186b f1026j;

    /* renamed from: k */
    private final View f1027k;

    /* renamed from: l */
    private final Drawable f1028l;

    /* renamed from: m */
    private final ImageView f1029m;

    /* renamed from: n */
    private final ImageView f1030n;

    /* renamed from: o */
    private final int f1031o;

    /* renamed from: p */
    private final ViewTreeObserver.OnGlobalLayoutListener f1032p;

    /* renamed from: q */
    private ListPopupWindow f1033q;

    /* renamed from: r */
    private boolean f1034r;

    /* renamed from: s */
    private int f1035s;

    public ActivityChooserView(Context context) {
        this(context, null);
    }

    public ActivityChooserView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ActivityChooserView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f1022e = new DataSetObserver() { // from class: androidx.appcompat.widget.ActivityChooserView.1
            @Override // android.database.DataSetObserver
            public void onChanged() {
                super.onChanged();
                ActivityChooserView.this.f1018a.notifyDataSetChanged();
            }

            @Override // android.database.DataSetObserver
            public void onInvalidated() {
                super.onInvalidated();
                ActivityChooserView.this.f1018a.notifyDataSetInvalidated();
            }
        };
        this.f1032p = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: androidx.appcompat.widget.ActivityChooserView.2
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                if (!ActivityChooserView.this.m38104c()) {
                    return;
                }
                if (!ActivityChooserView.this.isShown()) {
                    ActivityChooserView.this.getListPopupWindow().mo38012d();
                    return;
                }
                ActivityChooserView.this.getListPopupWindow().mo38025a_();
                if (ActivityChooserView.this.f1021d != null) {
                    ActivityChooserView.this.f1021d.m34764a(true);
                }
            }
        };
        this.f1025h = 4;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0060R.styleable.ActivityChooserView, i, 0);
        if (Build.VERSION.SDK_INT >= 29) {
            saveAttributeDataForStyleable(context, C0060R.styleable.ActivityChooserView, attributeSet, obtainStyledAttributes, i, 0);
        }
        this.f1025h = obtainStyledAttributes.getInt(C0060R.styleable.ActivityChooserView_initialActivityCount, 4);
        Drawable drawable = obtainStyledAttributes.getDrawable(C0060R.styleable.ActivityChooserView_expandActivityOverflowButtonDrawable);
        obtainStyledAttributes.recycle();
        LayoutInflater.from(getContext()).inflate(C0060R.C0063layout.abc_activity_chooser_view, (ViewGroup) this, true);
        this.f1026j = new View$OnClickListenerC0186b();
        this.f1027k = findViewById(C0060R.C0062id.activity_chooser_view_content);
        this.f1028l = this.f1027k.getBackground();
        this.f1020c = (FrameLayout) findViewById(C0060R.C0062id.default_activity_button);
        this.f1020c.setOnClickListener(this.f1026j);
        this.f1020c.setOnLongClickListener(this.f1026j);
        this.f1030n = (ImageView) this.f1020c.findViewById(C0060R.C0062id.image);
        FrameLayout frameLayout = (FrameLayout) findViewById(C0060R.C0062id.expand_activities_button);
        frameLayout.setOnClickListener(this.f1026j);
        frameLayout.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: androidx.appcompat.widget.ActivityChooserView.3
            @Override // android.view.View.AccessibilityDelegate
            public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                AccessibilityNodeInfoCompat.m35089a(accessibilityNodeInfo).m34993p(true);
            }
        });
        frameLayout.setOnTouchListener(new ForwardingListener(frameLayout) { // from class: androidx.appcompat.widget.ActivityChooserView.4
            @Override // androidx.appcompat.widget.ForwardingListener
            /* renamed from: a */
            public ShowableListMenu mo37473a() {
                return ActivityChooserView.this.getListPopupWindow();
            }

            @Override // androidx.appcompat.widget.ForwardingListener
            /* renamed from: b */
            protected boolean mo37472b() {
                ActivityChooserView.this.m38107a();
                return true;
            }

            @Override // androidx.appcompat.widget.ForwardingListener
            /* renamed from: c */
            protected boolean mo37471c() {
                ActivityChooserView.this.m38105b();
                return true;
            }
        });
        this.f1019b = frameLayout;
        this.f1029m = (ImageView) frameLayout.findViewById(C0060R.C0062id.image);
        this.f1029m.setImageDrawable(drawable);
        this.f1018a = new C0185a();
        this.f1018a.registerDataSetObserver(new DataSetObserver() { // from class: androidx.appcompat.widget.ActivityChooserView.5
            @Override // android.database.DataSetObserver
            public void onChanged() {
                super.onChanged();
                ActivityChooserView.this.m38103d();
            }
        });
        Resources resources = context.getResources();
        this.f1031o = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(C0060R.dimen.abc_config_prefDialogWidth));
    }

    @Override // androidx.appcompat.widget.ActivityChooserModel.AbstractC0243a
    public void setActivityChooserModel(ActivityChooserModel cVar) {
        this.f1018a.m38100a(cVar);
        if (m38104c()) {
            m38105b();
            m38107a();
        }
    }

    public void setExpandActivityOverflowButtonDrawable(Drawable drawable) {
        this.f1029m.setImageDrawable(drawable);
    }

    public void setExpandActivityOverflowButtonContentDescription(int i) {
        this.f1029m.setContentDescription(getContext().getString(i));
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void setProvider(ActionProvider bVar) {
        this.f1021d = bVar;
    }

    /* renamed from: a */
    public boolean m38107a() {
        if (m38104c() || !this.f1034r) {
            return false;
        }
        this.f1024g = false;
        m38106a(this.f1025h);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void m38106a(int r6) {
        /*
            r5 = this;
            androidx.appcompat.widget.ActivityChooserView$a r0 = r5.f1018a
            androidx.appcompat.widget.c r0 = r0.m38094e()
            if (r0 == 0) goto L_0x0096
            android.view.ViewTreeObserver r0 = r5.getViewTreeObserver()
            android.view.ViewTreeObserver$OnGlobalLayoutListener r1 = r5.f1032p
            r0.addOnGlobalLayoutListener(r1)
            android.widget.FrameLayout r0 = r5.f1020c
            int r0 = r0.getVisibility()
            r1 = 1
            r2 = 0
            if (r0 != 0) goto L_0x001d
            r0 = 1
            goto L_0x001e
        L_0x001d:
            r0 = 0
        L_0x001e:
            androidx.appcompat.widget.ActivityChooserView$a r3 = r5.f1018a
            int r3 = r3.m38096c()
            r4 = 2147483647(0x7fffffff, float:NaN)
            if (r6 == r4) goto L_0x0039
            int r4 = r6 + r0
            if (r3 <= r4) goto L_0x0039
            androidx.appcompat.widget.ActivityChooserView$a r3 = r5.f1018a
            r3.m38099a(r1)
            androidx.appcompat.widget.ActivityChooserView$a r3 = r5.f1018a
            int r6 = r6 - r1
            r3.m38101a(r6)
            goto L_0x0043
        L_0x0039:
            androidx.appcompat.widget.ActivityChooserView$a r3 = r5.f1018a
            r3.m38099a(r2)
            androidx.appcompat.widget.ActivityChooserView$a r3 = r5.f1018a
            r3.m38101a(r6)
        L_0x0043:
            androidx.appcompat.widget.ListPopupWindow r6 = r5.getListPopupWindow()
            boolean r3 = r6.mo38008e()
            if (r3 != 0) goto L_0x0095
            boolean r3 = r5.f1024g
            if (r3 != 0) goto L_0x005a
            if (r0 != 0) goto L_0x0054
            goto L_0x005a
        L_0x0054:
            androidx.appcompat.widget.ActivityChooserView$a r0 = r5.f1018a
            r0.m38098a(r2, r2)
            goto L_0x005f
        L_0x005a:
            androidx.appcompat.widget.ActivityChooserView$a r3 = r5.f1018a
            r3.m38098a(r1, r0)
        L_0x005f:
            androidx.appcompat.widget.ActivityChooserView$a r0 = r5.f1018a
            int r0 = r0.m38102a()
            int r3 = r5.f1031o
            int r0 = java.lang.Math.min(r0, r3)
            r6.m37999i(r0)
            r6.mo38025a_()
            androidx.core.view.b r0 = r5.f1021d
            if (r0 == 0) goto L_0x0078
            r0.m34764a(r1)
        L_0x0078:
            android.widget.ListView r0 = r6.mo38018b_()
            android.content.Context r1 = r5.getContext()
            int r3 = androidx.appcompat.C0060R.string.abc_activitychooserview_choose_application
            java.lang.String r1 = r1.getString(r3)
            r0.setContentDescription(r1)
            android.widget.ListView r6 = r6.mo38018b_()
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActivityChooserView.m38106a(int):void");
    }

    /* renamed from: b */
    public boolean m38105b() {
        if (!m38104c()) {
            return true;
        }
        getListPopupWindow().mo38012d();
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (!viewTreeObserver.isAlive()) {
            return true;
        }
        viewTreeObserver.removeGlobalOnLayoutListener(this.f1032p);
        return true;
    }

    /* renamed from: c */
    public boolean m38104c() {
        return getListPopupWindow().mo38008e();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        ActivityChooserModel e = this.f1018a.m38094e();
        if (e != null) {
            e.registerObserver(this.f1022e);
        }
        this.f1034r = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ActivityChooserModel e = this.f1018a.m38094e();
        if (e != null) {
            e.unregisterObserver(this.f1022e);
        }
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeGlobalOnLayoutListener(this.f1032p);
        }
        if (m38104c()) {
            m38105b();
        }
        this.f1034r = false;
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        View view = this.f1027k;
        if (this.f1020c.getVisibility() != 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 1073741824);
        }
        measureChild(view, i, i2);
        setMeasuredDimension(view.getMeasuredWidth(), view.getMeasuredHeight());
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.f1027k.layout(0, 0, i3 - i, i4 - i2);
        if (!m38104c()) {
            m38105b();
        }
    }

    public ActivityChooserModel getDataModel() {
        return this.f1018a.m38094e();
    }

    public void setOnDismissListener(PopupWindow.OnDismissListener onDismissListener) {
        this.f1023f = onDismissListener;
    }

    public void setInitialActivityCount(int i) {
        this.f1025h = i;
    }

    public void setDefaultActionButtonContentDescription(int i) {
        this.f1035s = i;
    }

    ListPopupWindow getListPopupWindow() {
        if (this.f1033q == null) {
            this.f1033q = new ListPopupWindow(getContext());
            this.f1033q.mo38028a(this.f1018a);
            this.f1033q.m38020b(this);
            this.f1033q.m38026a(true);
            this.f1033q.m38030a((AdapterView.OnItemClickListener) this.f1026j);
            this.f1033q.m38027a((PopupWindow.OnDismissListener) this.f1026j);
        }
        return this.f1033q;
    }

    /* renamed from: d */
    void m38103d() {
        if (this.f1018a.getCount() > 0) {
            this.f1019b.setEnabled(true);
        } else {
            this.f1019b.setEnabled(false);
        }
        int c = this.f1018a.m38096c();
        int d = this.f1018a.m38095d();
        if (c == 1 || (c > 1 && d > 0)) {
            this.f1020c.setVisibility(0);
            ResolveInfo b = this.f1018a.m38097b();
            PackageManager packageManager = getContext().getPackageManager();
            this.f1030n.setImageDrawable(b.loadIcon(packageManager));
            if (this.f1035s != 0) {
                this.f1020c.setContentDescription(getContext().getString(this.f1035s, b.loadLabel(packageManager)));
            }
        } else {
            this.f1020c.setVisibility(8);
        }
        if (this.f1020c.getVisibility() == 0) {
            this.f1027k.setBackgroundDrawable(this.f1028l);
        } else {
            this.f1027k.setBackgroundDrawable(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.appcompat.widget.ActivityChooserView$b */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC0186b implements View.OnClickListener, View.OnLongClickListener, AdapterView.OnItemClickListener, PopupWindow.OnDismissListener {
        View$OnClickListenerC0186b() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            switch (((C0185a) adapterView.getAdapter()).getItemViewType(i)) {
                case 0:
                    ActivityChooserView.this.m38105b();
                    if (!ActivityChooserView.this.f1024g) {
                        if (!ActivityChooserView.this.f1018a.m38093f()) {
                            i++;
                        }
                        Intent b = ActivityChooserView.this.f1018a.m38094e().m37727b(i);
                        if (b != null) {
                            b.addFlags(524288);
                            ActivityChooserView.this.getContext().startActivity(b);
                            return;
                        }
                        return;
                    } else if (i > 0) {
                        ActivityChooserView.this.f1018a.m38094e().m37725c(i);
                        return;
                    } else {
                        return;
                    }
                case 1:
                    ActivityChooserView.this.m38106a(Integer.MAX_VALUE);
                    return;
                default:
                    throw new IllegalArgumentException();
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (view == ActivityChooserView.this.f1020c) {
                ActivityChooserView.this.m38105b();
                Intent b = ActivityChooserView.this.f1018a.m38094e().m37727b(ActivityChooserView.this.f1018a.m38094e().m37732a(ActivityChooserView.this.f1018a.m38097b()));
                if (b != null) {
                    b.addFlags(524288);
                    ActivityChooserView.this.getContext().startActivity(b);
                }
            } else if (view == ActivityChooserView.this.f1019b) {
                ActivityChooserView activityChooserView = ActivityChooserView.this;
                activityChooserView.f1024g = false;
                activityChooserView.m38106a(activityChooserView.f1025h);
            } else {
                throw new IllegalArgumentException();
            }
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            if (view == ActivityChooserView.this.f1020c) {
                if (ActivityChooserView.this.f1018a.getCount() > 0) {
                    ActivityChooserView activityChooserView = ActivityChooserView.this;
                    activityChooserView.f1024g = true;
                    activityChooserView.m38106a(activityChooserView.f1025h);
                }
                return true;
            }
            throw new IllegalArgumentException();
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            m38092a();
            if (ActivityChooserView.this.f1021d != null) {
                ActivityChooserView.this.f1021d.m34764a(false);
            }
        }

        /* renamed from: a */
        private void m38092a() {
            if (ActivityChooserView.this.f1023f != null) {
                ActivityChooserView.this.f1023f.onDismiss();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.appcompat.widget.ActivityChooserView$a */
    /* loaded from: classes.dex */
    public class C0185a extends BaseAdapter {

        /* renamed from: a */
        public static final int f1042a = Integer.MAX_VALUE;

        /* renamed from: b */
        public static final int f1043b = 4;

        /* renamed from: d */
        private static final int f1044d = 0;

        /* renamed from: e */
        private static final int f1045e = 1;

        /* renamed from: f */
        private static final int f1046f = 3;

        /* renamed from: g */
        private ActivityChooserModel f1048g;

        /* renamed from: h */
        private int f1049h = 4;

        /* renamed from: i */
        private boolean f1050i;

        /* renamed from: j */
        private boolean f1051j;

        /* renamed from: k */
        private boolean f1052k;

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public int getViewTypeCount() {
            return 3;
        }

        C0185a() {
        }

        /* renamed from: a */
        public void m38100a(ActivityChooserModel cVar) {
            ActivityChooserModel e = ActivityChooserView.this.f1018a.m38094e();
            if (e != null && ActivityChooserView.this.isShown()) {
                e.unregisterObserver(ActivityChooserView.this.f1022e);
            }
            this.f1048g = cVar;
            if (cVar != null && ActivityChooserView.this.isShown()) {
                cVar.registerObserver(ActivityChooserView.this.f1022e);
            }
            notifyDataSetChanged();
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public int getItemViewType(int i) {
            return (!this.f1052k || i != getCount() - 1) ? 0 : 1;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            int b = this.f1048g.m37728b();
            if (!this.f1050i && this.f1048g.m37726c() != null) {
                b--;
            }
            int min = Math.min(b, this.f1049h);
            return this.f1052k ? min + 1 : min;
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            switch (getItemViewType(i)) {
                case 0:
                    if (!this.f1050i && this.f1048g.m37726c() != null) {
                        i++;
                    }
                    return this.f1048g.m37735a(i);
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
                    if (!this.f1050i || i != 0 || !this.f1051j) {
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
        public int m38102a() {
            int i = this.f1049h;
            this.f1049h = Integer.MAX_VALUE;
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
            this.f1049h = i;
            return i2;
        }

        /* renamed from: a */
        public void m38101a(int i) {
            if (this.f1049h != i) {
                this.f1049h = i;
                notifyDataSetChanged();
            }
        }

        /* renamed from: b */
        public ResolveInfo m38097b() {
            return this.f1048g.m37726c();
        }

        /* renamed from: a */
        public void m38099a(boolean z) {
            if (this.f1052k != z) {
                this.f1052k = z;
                notifyDataSetChanged();
            }
        }

        /* renamed from: c */
        public int m38096c() {
            return this.f1048g.m37728b();
        }

        /* renamed from: d */
        public int m38095d() {
            return this.f1048g.m37722e();
        }

        /* renamed from: e */
        public ActivityChooserModel m38094e() {
            return this.f1048g;
        }

        /* renamed from: a */
        public void m38098a(boolean z, boolean z2) {
            if (this.f1050i != z || this.f1051j != z2) {
                this.f1050i = z;
                this.f1051j = z2;
                notifyDataSetChanged();
            }
        }

        /* renamed from: f */
        public boolean m38093f() {
            return this.f1050i;
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* loaded from: classes.dex */
    public static class InnerLayout extends LinearLayout {

        /* renamed from: a */
        private static final int[] f1041a = {16842964};

        public InnerLayout(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TintTypedArray a = TintTypedArray.m37788a(context, attributeSet, f1041a);
            setBackgroundDrawable(a.m37797a(0));
            a.m37776e();
        }
    }
}
