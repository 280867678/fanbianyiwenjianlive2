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
import androidx.appcompat.C0072R;
import androidx.appcompat.view.menu.ShowableListMenu;
import androidx.appcompat.widget.ActivityChooserModel;
import androidx.core.view.ActionProvider;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.lody.virtual.helper.memory.SKWinNTUtils;
import com.lody.virtual.remote.InstalledAppInfo;

/* loaded from: classes.dex */
public class ActivityChooserView extends ViewGroup implements ActivityChooserModel.ActivityChooserModelClient {

    /* renamed from: a */
    public final ActivityChooserViewAdapter f915a;

    /* renamed from: b */
    public final Callbacks f916b;

    /* renamed from: c */
    public final View f917c;

    /* renamed from: d */
    public final Drawable f918d;

    /* renamed from: e */
    public final FrameLayout f919e;

    /* renamed from: f */
    public final ImageView f920f;

    /* renamed from: g */
    public final FrameLayout f921g;

    /* renamed from: h */
    public final ImageView f922h;

    /* renamed from: i */
    public final int f923i;

    /* renamed from: j */
    public ActionProvider f924j;

    /* renamed from: k */
    public final DataSetObserver f925k;

    /* renamed from: l */
    public final ViewTreeObserver.OnGlobalLayoutListener f926l;

    /* renamed from: m */
    public ListPopupWindow f927m;

    /* renamed from: n */
    public PopupWindow.OnDismissListener f928n;

    /* renamed from: o */
    public boolean f929o;

    /* renamed from: p */
    public int f930p;

    /* renamed from: q */
    public boolean f931q;

    /* renamed from: r */
    public int f932r;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class Callbacks implements AdapterView.OnItemClickListener, View.OnClickListener, View.OnLongClickListener, PopupWindow.OnDismissListener {
        public Callbacks() {
        }

        /* renamed from: a */
        public final void m42085a() {
            PopupWindow.OnDismissListener onDismissListener = ActivityChooserView.this.f928n;
            if (onDismissListener != null) {
                onDismissListener.onDismiss();
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ActivityChooserView activityChooserView = ActivityChooserView.this;
            if (view == activityChooserView.f921g) {
                activityChooserView.m42100a();
                Intent a = ActivityChooserView.this.f915a.m42090b().m42117a(ActivityChooserView.this.f915a.m42090b().m42115a(ActivityChooserView.this.f915a.m42089c()));
                if (a != null) {
                    a.addFlags(SKWinNTUtils.MEM_RESET);
                    ActivityChooserView.this.getContext().startActivity(a);
                }
            } else if (view == activityChooserView.f919e) {
                activityChooserView.f929o = false;
                activityChooserView.m42099a(activityChooserView.f930p);
            } else {
                throw new IllegalArgumentException();
            }
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            m42085a();
            ActionProvider actionProvider = ActivityChooserView.this.f924j;
            if (actionProvider != null) {
                actionProvider.m39765a(false);
            }
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            int itemViewType = ((ActivityChooserViewAdapter) adapterView.getAdapter()).getItemViewType(i);
            if (itemViewType == 0) {
                ActivityChooserView.this.m42100a();
                ActivityChooserView activityChooserView = ActivityChooserView.this;
                if (!activityChooserView.f929o) {
                    if (!activityChooserView.f915a.m42087e()) {
                        i++;
                    }
                    Intent a = ActivityChooserView.this.f915a.m42090b().m42117a(i);
                    if (a != null) {
                        a.addFlags(SKWinNTUtils.MEM_RESET);
                        ActivityChooserView.this.getContext().startActivity(a);
                    }
                } else if (i > 0) {
                    activityChooserView.f915a.m42090b().m42110c(i);
                }
            } else if (itemViewType == 1) {
                ActivityChooserView.this.m42099a(Integer.MAX_VALUE);
            } else {
                throw new IllegalArgumentException();
            }
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            ActivityChooserView activityChooserView = ActivityChooserView.this;
            if (view == activityChooserView.f921g) {
                if (activityChooserView.f915a.getCount() > 0) {
                    ActivityChooserView activityChooserView2 = ActivityChooserView.this;
                    activityChooserView2.f929o = true;
                    activityChooserView2.m42099a(activityChooserView2.f930p);
                }
                return true;
            }
            throw new IllegalArgumentException();
        }
    }

    /* loaded from: classes.dex */
    public static class InnerLayout extends LinearLayout {

        /* renamed from: a */
        public static final int[] f938a = {16842964};

        public InnerLayout(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TintTypedArray a = TintTypedArray.m41680a(context, attributeSet, f938a);
            setBackgroundDrawable(a.m41677b(0));
            a.m41678b();
        }
    }

    public ActivityChooserView(@NonNull Context context) {
        this(context, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m42099a(int r6) {
        /*
            r5 = this;
            androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter r0 = r5.f915a
            androidx.appcompat.widget.ActivityChooserModel r0 = r0.m42090b()
            if (r0 == 0) goto L96
            android.view.ViewTreeObserver r0 = r5.getViewTreeObserver()
            android.view.ViewTreeObserver$OnGlobalLayoutListener r1 = r5.f926l
            r0.addOnGlobalLayoutListener(r1)
            android.widget.FrameLayout r0 = r5.f921g
            int r0 = r0.getVisibility()
            r1 = 1
            r2 = 0
            if (r0 != 0) goto L1d
            r0 = 1
            goto L1e
        L1d:
            r0 = 0
        L1e:
            androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter r3 = r5.f915a
            int r3 = r3.m42095a()
            r4 = 2147483647(0x7fffffff, float:NaN)
            if (r6 == r4) goto L39
            int r4 = r6 + r0
            if (r3 <= r4) goto L39
            androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter r3 = r5.f915a
            r3.m42092a(r1)
            androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter r3 = r5.f915a
            int r6 = r6 - r1
            r3.m42094a(r6)
            goto L43
        L39:
            androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter r3 = r5.f915a
            r3.m42092a(r2)
            androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter r3 = r5.f915a
            r3.m42094a(r6)
        L43:
            androidx.appcompat.widget.ListPopupWindow r6 = r5.getListPopupWindow()
            boolean r3 = r6.isShowing()
            if (r3 != 0) goto L95
            boolean r3 = r5.f929o
            if (r3 != 0) goto L5a
            if (r0 != 0) goto L54
            goto L5a
        L54:
            androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter r0 = r5.f915a
            r0.m42091a(r2, r2)
            goto L5f
        L5a:
            androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter r3 = r5.f915a
            r3.m42091a(r1, r0)
        L5f:
            androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter r0 = r5.f915a
            int r0 = r0.m42086f()
            int r3 = r5.f923i
            int r0 = java.lang.Math.min(r0, r3)
            r6.m41858e(r0)
            r6.show()
            androidx.core.view.ActionProvider r0 = r5.f924j
            if (r0 == 0) goto L78
            r0.m39765a(r1)
        L78:
            android.widget.ListView r0 = r6.mo41859e()
            android.content.Context r1 = r5.getContext()
            int r3 = androidx.appcompat.C0072R.string.abc_activitychooserview_choose_application
            java.lang.String r1 = r1.getString(r3)
            r0.setContentDescription(r1)
            android.widget.ListView r6 = r6.mo41859e()
            android.graphics.drawable.ColorDrawable r0 = new android.graphics.drawable.ColorDrawable
            r0.<init>(r2)
            r6.setSelector(r0)
        L95:
            return
        L96:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "No data model. Did you call #setDataModel?"
            r6.<init>(r0)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActivityChooserView.m42099a(int):void");
    }

    /* renamed from: b */
    public boolean m42098b() {
        return getListPopupWindow().isShowing();
    }

    /* renamed from: c */
    public boolean m42097c() {
        if (m42098b() || !this.f931q) {
            return false;
        }
        this.f929o = false;
        m42099a(this.f930p);
        return true;
    }

    /* renamed from: d */
    public void m42096d() {
        if (this.f915a.getCount() > 0) {
            this.f919e.setEnabled(true);
        } else {
            this.f919e.setEnabled(false);
        }
        int a = this.f915a.m42095a();
        int d = this.f915a.m42088d();
        if (a == 1 || (a > 1 && d > 0)) {
            this.f921g.setVisibility(0);
            ResolveInfo c = this.f915a.m42089c();
            PackageManager packageManager = getContext().getPackageManager();
            this.f922h.setImageDrawable(c.loadIcon(packageManager));
            if (this.f932r != 0) {
                this.f921g.setContentDescription(getContext().getString(this.f932r, c.loadLabel(packageManager)));
            }
        } else {
            this.f921g.setVisibility(8);
        }
        if (this.f921g.getVisibility() == 0) {
            this.f917c.setBackgroundDrawable(this.f918d);
        } else {
            this.f917c.setBackgroundDrawable(null);
        }
    }

    public ActivityChooserModel getDataModel() {
        return this.f915a.m42090b();
    }

    public ListPopupWindow getListPopupWindow() {
        if (this.f927m == null) {
            this.f927m = new ListPopupWindow(getContext());
            this.f927m.mo41868a(this.f915a);
            this.f927m.m41871a(this);
            this.f927m.m41866a(true);
            this.f927m.m41869a((AdapterView.OnItemClickListener) this.f916b);
            this.f927m.m41867a((PopupWindow.OnDismissListener) this.f916b);
        }
        return this.f927m;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        ActivityChooserModel b = this.f915a.m42090b();
        if (b != null) {
            b.registerObserver(this.f925k);
        }
        this.f931q = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ActivityChooserModel b = this.f915a.m42090b();
        if (b != null) {
            b.unregisterObserver(this.f925k);
        }
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeGlobalOnLayoutListener(this.f926l);
        }
        if (m42098b()) {
            m42100a();
        }
        this.f931q = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.f917c.layout(0, 0, i3 - i, i4 - i2);
        if (!m42098b()) {
            m42100a();
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        View view = this.f917c;
        if (this.f921g.getVisibility() != 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), InstalledAppInfo.FLAG_ENABLED_XPOSED_MODULE);
        }
        measureChild(view, i, i2);
        setMeasuredDimension(view.getMeasuredWidth(), view.getMeasuredHeight());
    }

    public void setActivityChooserModel(ActivityChooserModel activityChooserModel) {
        this.f915a.m42093a(activityChooserModel);
        if (m42098b()) {
            m42100a();
            m42097c();
        }
    }

    public void setDefaultActionButtonContentDescription(int i) {
        this.f932r = i;
    }

    public void setExpandActivityOverflowButtonContentDescription(int i) {
        this.f920f.setContentDescription(getContext().getString(i));
    }

    public void setExpandActivityOverflowButtonDrawable(Drawable drawable) {
        this.f920f.setImageDrawable(drawable);
    }

    public void setInitialActivityCount(int i) {
        this.f930p = i;
    }

    public void setOnDismissListener(PopupWindow.OnDismissListener onDismissListener) {
        this.f928n = onDismissListener;
    }

    public void setProvider(ActionProvider actionProvider) {
        this.f924j = actionProvider;
    }

    public ActivityChooserView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ActivityChooserView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f925k = new DataSetObserver() { // from class: androidx.appcompat.widget.ActivityChooserView.1
            @Override // android.database.DataSetObserver
            public void onChanged() {
                super.onChanged();
                ActivityChooserView.this.f915a.notifyDataSetChanged();
            }

            @Override // android.database.DataSetObserver
            public void onInvalidated() {
                super.onInvalidated();
                ActivityChooserView.this.f915a.notifyDataSetInvalidated();
            }
        };
        this.f926l = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: androidx.appcompat.widget.ActivityChooserView.2
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                if (!ActivityChooserView.this.m42098b()) {
                    return;
                }
                if (!ActivityChooserView.this.isShown()) {
                    ActivityChooserView.this.getListPopupWindow().dismiss();
                    return;
                }
                ActivityChooserView.this.getListPopupWindow().show();
                ActionProvider actionProvider = ActivityChooserView.this.f924j;
                if (actionProvider != null) {
                    actionProvider.m39765a(true);
                }
            }
        };
        this.f930p = 4;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0072R.styleable.ActivityChooserView, i, 0);
        ViewCompat.m39649a(this, context, C0072R.styleable.ActivityChooserView, attributeSet, obtainStyledAttributes, i, 0);
        this.f930p = obtainStyledAttributes.getInt(C0072R.styleable.ActivityChooserView_initialActivityCount, 4);
        Drawable drawable = obtainStyledAttributes.getDrawable(C0072R.styleable.ActivityChooserView_expandActivityOverflowButtonDrawable);
        obtainStyledAttributes.recycle();
        LayoutInflater.from(getContext()).inflate(C0072R.C0078layout.abc_activity_chooser_view, (ViewGroup) this, true);
        this.f916b = new Callbacks();
        this.f917c = findViewById(C0072R.C0076id.activity_chooser_view_content);
        this.f918d = this.f917c.getBackground();
        this.f921g = (FrameLayout) findViewById(C0072R.C0076id.default_activity_button);
        this.f921g.setOnClickListener(this.f916b);
        this.f921g.setOnLongClickListener(this.f916b);
        this.f922h = (ImageView) this.f921g.findViewById(C0072R.C0076id.image);
        FrameLayout frameLayout = (FrameLayout) findViewById(C0072R.C0076id.expand_activities_button);
        frameLayout.setOnClickListener(this.f916b);
        frameLayout.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: androidx.appcompat.widget.ActivityChooserView.3
            @Override // android.view.View.AccessibilityDelegate
            public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                AccessibilityNodeInfoCompat.m39424a(accessibilityNodeInfo).m39407b(true);
            }
        });
        frameLayout.setOnTouchListener(new ForwardingListener(frameLayout) { // from class: androidx.appcompat.widget.ActivityChooserView.4
            @Override // androidx.appcompat.widget.ForwardingListener
            /* renamed from: b */
            public ShowableListMenu mo41832b() {
                return ActivityChooserView.this.getListPopupWindow();
            }

            @Override // androidx.appcompat.widget.ForwardingListener
            /* renamed from: c */
            public boolean mo41831c() {
                ActivityChooserView.this.m42097c();
                return true;
            }

            @Override // androidx.appcompat.widget.ForwardingListener
            /* renamed from: d */
            public boolean mo41830d() {
                ActivityChooserView.this.m42100a();
                return true;
            }
        });
        this.f919e = frameLayout;
        this.f920f = (ImageView) frameLayout.findViewById(C0072R.C0076id.image);
        this.f920f.setImageDrawable(drawable);
        this.f915a = new ActivityChooserViewAdapter();
        this.f915a.registerDataSetObserver(new DataSetObserver() { // from class: androidx.appcompat.widget.ActivityChooserView.5
            @Override // android.database.DataSetObserver
            public void onChanged() {
                super.onChanged();
                ActivityChooserView.this.m42096d();
            }
        });
        Resources resources = context.getResources();
        this.f923i = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(C0072R.dimen.abc_config_prefDialogWidth));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class ActivityChooserViewAdapter extends BaseAdapter {

        /* renamed from: a */
        public ActivityChooserModel f933a;

        /* renamed from: b */
        public int f934b = 4;

        /* renamed from: c */
        public boolean f935c;

        /* renamed from: d */
        public boolean f936d;

        /* renamed from: e */
        public boolean f937e;

        public ActivityChooserViewAdapter() {
        }

        /* renamed from: a */
        public void m42093a(ActivityChooserModel activityChooserModel) {
            ActivityChooserModel b = ActivityChooserView.this.f915a.m42090b();
            if (b != null && ActivityChooserView.this.isShown()) {
                b.unregisterObserver(ActivityChooserView.this.f925k);
            }
            this.f933a = activityChooserModel;
            if (activityChooserModel != null && ActivityChooserView.this.isShown()) {
                activityChooserModel.registerObserver(ActivityChooserView.this.f925k);
            }
            notifyDataSetChanged();
        }

        /* renamed from: b */
        public ActivityChooserModel m42090b() {
            return this.f933a;
        }

        /* renamed from: c */
        public ResolveInfo m42089c() {
            return this.f933a.m42111c();
        }

        /* renamed from: d */
        public int m42088d() {
            return this.f933a.m42109d();
        }

        /* renamed from: e */
        public boolean m42087e() {
            return this.f935c;
        }

        /* renamed from: f */
        public int m42086f() {
            int i = this.f934b;
            this.f934b = Integer.MAX_VALUE;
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
            this.f934b = i;
            return i2;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            int b = this.f933a.m42113b();
            if (!this.f935c && this.f933a.m42111c() != null) {
                b--;
            }
            int min = Math.min(b, this.f934b);
            return this.f937e ? min + 1 : min;
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            int itemViewType = getItemViewType(i);
            if (itemViewType == 0) {
                if (!this.f935c && this.f933a.m42111c() != null) {
                    i++;
                }
                return this.f933a.m42112b(i);
            } else if (itemViewType == 1) {
                return null;
            } else {
                throw new IllegalArgumentException();
            }
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public int getItemViewType(int i) {
            return (!this.f937e || i != getCount() - 1) ? 0 : 1;
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            int itemViewType = getItemViewType(i);
            if (itemViewType == 0) {
                if (view == null || view.getId() != C0072R.C0076id.list_item) {
                    view = LayoutInflater.from(ActivityChooserView.this.getContext()).inflate(C0072R.C0078layout.abc_activity_chooser_view_list_item, viewGroup, false);
                }
                PackageManager packageManager = ActivityChooserView.this.getContext().getPackageManager();
                ResolveInfo resolveInfo = (ResolveInfo) getItem(i);
                ((ImageView) view.findViewById(C0072R.C0076id.icon)).setImageDrawable(resolveInfo.loadIcon(packageManager));
                ((TextView) view.findViewById(C0072R.C0076id.title)).setText(resolveInfo.loadLabel(packageManager));
                if (!this.f935c || i != 0 || !this.f936d) {
                    view.setActivated(false);
                } else {
                    view.setActivated(true);
                }
                return view;
            } else if (itemViewType != 1) {
                throw new IllegalArgumentException();
            } else if (view != null && view.getId() == 1) {
                return view;
            } else {
                View inflate = LayoutInflater.from(ActivityChooserView.this.getContext()).inflate(C0072R.C0078layout.abc_activity_chooser_view_list_item, viewGroup, false);
                inflate.setId(1);
                ((TextView) inflate.findViewById(C0072R.C0076id.title)).setText(ActivityChooserView.this.getContext().getString(C0072R.string.abc_activity_chooser_view_see_all));
                return inflate;
            }
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public int getViewTypeCount() {
            return 3;
        }

        /* renamed from: a */
        public void m42094a(int i) {
            if (this.f934b != i) {
                this.f934b = i;
                notifyDataSetChanged();
            }
        }

        /* renamed from: a */
        public void m42092a(boolean z) {
            if (this.f937e != z) {
                this.f937e = z;
                notifyDataSetChanged();
            }
        }

        /* renamed from: a */
        public int m42095a() {
            return this.f933a.m42113b();
        }

        /* renamed from: a */
        public void m42091a(boolean z, boolean z2) {
            if (this.f935c != z || this.f936d != z2) {
                this.f935c = z;
                this.f936d = z2;
                notifyDataSetChanged();
            }
        }
    }

    /* renamed from: a */
    public boolean m42100a() {
        if (!m42098b()) {
            return true;
        }
        getListPopupWindow().dismiss();
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (!viewTreeObserver.isAlive()) {
            return true;
        }
        viewTreeObserver.removeGlobalOnLayoutListener(this.f926l);
        return true;
    }
}
