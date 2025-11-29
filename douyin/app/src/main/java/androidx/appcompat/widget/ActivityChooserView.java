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
import androidx.appcompat.R;
import androidx.appcompat.view.menu.p;
import androidx.appcompat.widget.c;
import androidx.core.view.ViewCompat;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* loaded from: classes.dex */
public class ActivityChooserView extends ViewGroup implements c.a {
    private ListPopupWindow A0;
    PopupWindow.OnDismissListener B0;
    boolean C0;
    int D0;
    private boolean E0;
    private int F0;
    final f o0;
    private final g p0;
    private final View q0;
    private final Drawable r0;
    final FrameLayout s0;
    private final ImageView t0;
    final FrameLayout u0;
    private final ImageView v0;
    private final int w0;
    androidx.core.view.b x0;
    final DataSetObserver y0;
    private final ViewTreeObserver.OnGlobalLayoutListener z0;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* loaded from: classes.dex */
    public static class InnerLayout extends LinearLayout {
        private static final int[] o0 = {16842964};

        public InnerLayout(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            f0 a2 = f0.a(context, attributeSet, o0);
            setBackgroundDrawable(a2.b(0));
            a2.g();
        }
    }

    /* loaded from: classes.dex */
    class a extends DataSetObserver {
        a() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            super.onChanged();
            ActivityChooserView.this.o0.notifyDataSetChanged();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            super.onInvalidated();
            ActivityChooserView.this.o0.notifyDataSetInvalidated();
        }
    }

    /* loaded from: classes.dex */
    class b implements ViewTreeObserver.OnGlobalLayoutListener {
        b() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!ActivityChooserView.this.b()) {
                return;
            }
            if (!ActivityChooserView.this.isShown()) {
                ActivityChooserView.this.getListPopupWindow().dismiss();
                return;
            }
            ActivityChooserView.this.getListPopupWindow().b();
            androidx.core.view.b bVar = ActivityChooserView.this.x0;
            if (bVar != null) {
                bVar.a(true);
            }
        }
    }

    /* loaded from: classes.dex */
    class c extends View.AccessibilityDelegate {
        c() {
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            androidx.core.view.o0.d.a(accessibilityNodeInfo).b(true);
        }
    }

    /* loaded from: classes.dex */
    class d extends s {
        d(View view) {
            super(view);
        }

        @Override // androidx.appcompat.widget.s
        public p a() {
            return ActivityChooserView.this.getListPopupWindow();
        }

        @Override // androidx.appcompat.widget.s
        protected boolean b() {
            ActivityChooserView.this.c();
            return true;
        }

        @Override // androidx.appcompat.widget.s
        protected boolean c() {
            ActivityChooserView.this.a();
            return true;
        }
    }

    /* loaded from: classes.dex */
    class e extends DataSetObserver {
        e() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            super.onChanged();
            ActivityChooserView.this.d();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class g implements AdapterView.OnItemClickListener, View.OnClickListener, View.OnLongClickListener, PopupWindow.OnDismissListener {
        g() {
        }

        private void a() {
            PopupWindow.OnDismissListener onDismissListener = ActivityChooserView.this.B0;
            if (onDismissListener != null) {
                onDismissListener.onDismiss();
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ActivityChooserView activityChooserView = ActivityChooserView.this;
            if (view == activityChooserView.u0) {
                activityChooserView.a();
                Intent a2 = ActivityChooserView.this.o0.b().a(ActivityChooserView.this.o0.b().a(ActivityChooserView.this.o0.c()));
                if (a2 != null) {
                    a2.addFlags(524288);
                    ActivityChooserView.this.getContext().startActivity(a2);
                }
            } else if (view == activityChooserView.s0) {
                activityChooserView.C0 = false;
                activityChooserView.a(activityChooserView.D0);
            } else {
                throw new IllegalArgumentException();
            }
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            a();
            androidx.core.view.b bVar = ActivityChooserView.this.x0;
            if (bVar != null) {
                bVar.a(false);
            }
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            int itemViewType = ((f) adapterView.getAdapter()).getItemViewType(i);
            if (itemViewType == 0) {
                ActivityChooserView.this.a();
                ActivityChooserView activityChooserView = ActivityChooserView.this;
                if (!activityChooserView.C0) {
                    if (!activityChooserView.o0.e()) {
                        i++;
                    }
                    Intent a2 = ActivityChooserView.this.o0.b().a(i);
                    if (a2 != null) {
                        a2.addFlags(524288);
                        ActivityChooserView.this.getContext().startActivity(a2);
                    }
                } else if (i > 0) {
                    activityChooserView.o0.b().c(i);
                }
            } else if (itemViewType == 1) {
                ActivityChooserView.this.a(Integer.MAX_VALUE);
            } else {
                throw new IllegalArgumentException();
            }
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            ActivityChooserView activityChooserView = ActivityChooserView.this;
            if (view == activityChooserView.u0) {
                if (activityChooserView.o0.getCount() > 0) {
                    ActivityChooserView activityChooserView2 = ActivityChooserView.this;
                    activityChooserView2.C0 = true;
                    activityChooserView2.a(activityChooserView2.D0);
                }
                return true;
            }
            throw new IllegalArgumentException();
        }
    }

    public ActivityChooserView(@NonNull Context context) {
        this(context, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void a(int r6) {
        /*
            r5 = this;
            androidx.appcompat.widget.ActivityChooserView$f r0 = r5.o0
            androidx.appcompat.widget.c r0 = r0.b()
            if (r0 == 0) goto L_0x0096
            android.view.ViewTreeObserver r0 = r5.getViewTreeObserver()
            android.view.ViewTreeObserver$OnGlobalLayoutListener r1 = r5.z0
            r0.addOnGlobalLayoutListener(r1)
            android.widget.FrameLayout r0 = r5.u0
            int r0 = r0.getVisibility()
            r1 = 1
            r2 = 0
            if (r0 != 0) goto L_0x001d
            r0 = 1
            goto L_0x001e
        L_0x001d:
            r0 = 0
        L_0x001e:
            androidx.appcompat.widget.ActivityChooserView$f r3 = r5.o0
            int r3 = r3.a()
            r4 = 2147483647(0x7fffffff, float:NaN)
            if (r6 == r4) goto L_0x0039
            int r4 = r6 + r0
            if (r3 <= r4) goto L_0x0039
            androidx.appcompat.widget.ActivityChooserView$f r3 = r5.o0
            r3.a(r1)
            androidx.appcompat.widget.ActivityChooserView$f r3 = r5.o0
            int r6 = r6 - r1
            r3.a(r6)
            goto L_0x0043
        L_0x0039:
            androidx.appcompat.widget.ActivityChooserView$f r3 = r5.o0
            r3.a(r2)
            androidx.appcompat.widget.ActivityChooserView$f r3 = r5.o0
            r3.a(r6)
        L_0x0043:
            androidx.appcompat.widget.ListPopupWindow r6 = r5.getListPopupWindow()
            boolean r3 = r6.e()
            if (r3 != 0) goto L_0x0095
            boolean r3 = r5.C0
            if (r3 != 0) goto L_0x005a
            if (r0 != 0) goto L_0x0054
            goto L_0x005a
        L_0x0054:
            androidx.appcompat.widget.ActivityChooserView$f r0 = r5.o0
            r0.a(r2, r2)
            goto L_0x005f
        L_0x005a:
            androidx.appcompat.widget.ActivityChooserView$f r3 = r5.o0
            r3.a(r1, r0)
        L_0x005f:
            androidx.appcompat.widget.ActivityChooserView$f r0 = r5.o0
            int r0 = r0.f()
            int r3 = r5.w0
            int r0 = java.lang.Math.min(r0, r3)
            r6.f(r0)
            r6.b()
            androidx.core.view.b r0 = r5.x0
            if (r0 == 0) goto L_0x0078
            r0.a(r1)
        L_0x0078:
            android.widget.ListView r0 = r6.f()
            android.content.Context r1 = r5.getContext()
            int r3 = androidx.appcompat.R.string.abc_activitychooserview_choose_application
            java.lang.String r1 = r1.getString(r3)
            r0.setContentDescription(r1)
            android.widget.ListView r6 = r6.f()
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActivityChooserView.a(int):void");
    }

    public boolean b() {
        return getListPopupWindow().e();
    }

    public boolean c() {
        if (b() || !this.E0) {
            return false;
        }
        this.C0 = false;
        a(this.D0);
        return true;
    }

    void d() {
        if (this.o0.getCount() > 0) {
            this.s0.setEnabled(true);
        } else {
            this.s0.setEnabled(false);
        }
        int a2 = this.o0.a();
        int d2 = this.o0.d();
        if (a2 == 1 || (a2 > 1 && d2 > 0)) {
            this.u0.setVisibility(0);
            ResolveInfo c2 = this.o0.c();
            PackageManager packageManager = getContext().getPackageManager();
            this.v0.setImageDrawable(c2.loadIcon(packageManager));
            if (this.F0 != 0) {
                this.u0.setContentDescription(getContext().getString(this.F0, c2.loadLabel(packageManager)));
            }
        } else {
            this.u0.setVisibility(8);
        }
        if (this.u0.getVisibility() == 0) {
            this.q0.setBackgroundDrawable(this.r0);
        } else {
            this.q0.setBackgroundDrawable(null);
        }
    }

    public androidx.appcompat.widget.c getDataModel() {
        return this.o0.b();
    }

    ListPopupWindow getListPopupWindow() {
        if (this.A0 == null) {
            this.A0 = new ListPopupWindow(getContext());
            this.A0.a(this.o0);
            this.A0.b(this);
            this.A0.c(true);
            this.A0.a((AdapterView.OnItemClickListener) this.p0);
            this.A0.a((PopupWindow.OnDismissListener) this.p0);
        }
        return this.A0;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        androidx.appcompat.widget.c b2 = this.o0.b();
        if (b2 != null) {
            b2.registerObserver(this.y0);
        }
        this.E0 = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        androidx.appcompat.widget.c b2 = this.o0.b();
        if (b2 != null) {
            b2.unregisterObserver(this.y0);
        }
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeGlobalOnLayoutListener(this.z0);
        }
        if (b()) {
            a();
        }
        this.E0 = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.q0.layout(0, 0, i3 - i, i4 - i2);
        if (!b()) {
            a();
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        View view = this.q0;
        if (this.u0.getVisibility() != 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 1073741824);
        }
        measureChild(view, i, i2);
        setMeasuredDimension(view.getMeasuredWidth(), view.getMeasuredHeight());
    }

    @Override // androidx.appcompat.widget.c.a
    public void setActivityChooserModel(androidx.appcompat.widget.c cVar) {
        this.o0.a(cVar);
        if (b()) {
            a();
            c();
        }
    }

    public void setDefaultActionButtonContentDescription(int i) {
        this.F0 = i;
    }

    public void setExpandActivityOverflowButtonContentDescription(int i) {
        this.t0.setContentDescription(getContext().getString(i));
    }

    public void setExpandActivityOverflowButtonDrawable(Drawable drawable) {
        this.t0.setImageDrawable(drawable);
    }

    public void setInitialActivityCount(int i) {
        this.D0 = i;
    }

    public void setOnDismissListener(PopupWindow.OnDismissListener onDismissListener) {
        this.B0 = onDismissListener;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void setProvider(androidx.core.view.b bVar) {
        this.x0 = bVar;
    }

    public ActivityChooserView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ActivityChooserView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.y0 = new a();
        this.z0 = new b();
        this.D0 = 4;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ActivityChooserView, i, 0);
        ViewCompat.a(this, context, R.styleable.ActivityChooserView, attributeSet, obtainStyledAttributes, i, 0);
        this.D0 = obtainStyledAttributes.getInt(R.styleable.ActivityChooserView_initialActivityCount, 4);
        Drawable drawable = obtainStyledAttributes.getDrawable(R.styleable.ActivityChooserView_expandActivityOverflowButtonDrawable);
        obtainStyledAttributes.recycle();
        LayoutInflater.from(getContext()).inflate(R.layout.abc_activity_chooser_view, (ViewGroup) this, true);
        this.p0 = new g();
        this.q0 = findViewById(R.id.activity_chooser_view_content);
        this.r0 = this.q0.getBackground();
        this.u0 = (FrameLayout) findViewById(R.id.default_activity_button);
        this.u0.setOnClickListener(this.p0);
        this.u0.setOnLongClickListener(this.p0);
        this.v0 = (ImageView) this.u0.findViewById(R.id.image);
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.expand_activities_button);
        frameLayout.setOnClickListener(this.p0);
        frameLayout.setAccessibilityDelegate(new c());
        frameLayout.setOnTouchListener(new d(frameLayout));
        this.s0 = frameLayout;
        this.t0 = (ImageView) frameLayout.findViewById(R.id.image);
        this.t0.setImageDrawable(drawable);
        this.o0 = new f();
        this.o0.registerDataSetObserver(new e());
        Resources resources = context.getResources();
        this.w0 = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class f extends BaseAdapter {
        public static final int u0 = Integer.MAX_VALUE;
        public static final int v0 = 4;
        private static final int w0 = 0;
        private static final int x0 = 1;
        private static final int y0 = 3;
        private androidx.appcompat.widget.c o0;
        private int p0 = 4;
        private boolean q0;
        private boolean r0;
        private boolean s0;

        f() {
        }

        public void a(androidx.appcompat.widget.c cVar) {
            androidx.appcompat.widget.c b2 = ActivityChooserView.this.o0.b();
            if (b2 != null && ActivityChooserView.this.isShown()) {
                b2.unregisterObserver(ActivityChooserView.this.y0);
            }
            this.o0 = cVar;
            if (cVar != null && ActivityChooserView.this.isShown()) {
                cVar.registerObserver(ActivityChooserView.this.y0);
            }
            notifyDataSetChanged();
        }

        public androidx.appcompat.widget.c b() {
            return this.o0;
        }

        public ResolveInfo c() {
            return this.o0.b();
        }

        public int d() {
            return this.o0.d();
        }

        public boolean e() {
            return this.q0;
        }

        public int f() {
            int i = this.p0;
            this.p0 = Integer.MAX_VALUE;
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
            this.p0 = i;
            return i2;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            int a2 = this.o0.a();
            if (!this.q0 && this.o0.b() != null) {
                a2--;
            }
            int min = Math.min(a2, this.p0);
            return this.s0 ? min + 1 : min;
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            int itemViewType = getItemViewType(i);
            if (itemViewType == 0) {
                if (!this.q0 && this.o0.b() != null) {
                    i++;
                }
                return this.o0.b(i);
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
            return (!this.s0 || i != getCount() - 1) ? 0 : 1;
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            int itemViewType = getItemViewType(i);
            if (itemViewType == 0) {
                if (view == null || view.getId() != R.id.list_item) {
                    view = LayoutInflater.from(ActivityChooserView.this.getContext()).inflate(R.layout.abc_activity_chooser_view_list_item, viewGroup, false);
                }
                PackageManager packageManager = ActivityChooserView.this.getContext().getPackageManager();
                ResolveInfo resolveInfo = (ResolveInfo) getItem(i);
                ((ImageView) view.findViewById(R.id.icon)).setImageDrawable(resolveInfo.loadIcon(packageManager));
                ((TextView) view.findViewById(R.id.title)).setText(resolveInfo.loadLabel(packageManager));
                if (!this.q0 || i != 0 || !this.r0) {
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
                View inflate = LayoutInflater.from(ActivityChooserView.this.getContext()).inflate(R.layout.abc_activity_chooser_view_list_item, viewGroup, false);
                inflate.setId(1);
                ((TextView) inflate.findViewById(R.id.title)).setText(ActivityChooserView.this.getContext().getString(R.string.abc_activity_chooser_view_see_all));
                return inflate;
            }
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public int getViewTypeCount() {
            return 3;
        }

        public void a(int i) {
            if (this.p0 != i) {
                this.p0 = i;
                notifyDataSetChanged();
            }
        }

        public void a(boolean z) {
            if (this.s0 != z) {
                this.s0 = z;
                notifyDataSetChanged();
            }
        }

        public int a() {
            return this.o0.a();
        }

        public void a(boolean z, boolean z2) {
            if (this.q0 != z || this.r0 != z2) {
                this.q0 = z;
                this.r0 = z2;
                notifyDataSetChanged();
            }
        }
    }

    public boolean a() {
        if (!b()) {
            return true;
        }
        getListPopupWindow().dismiss();
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (!viewTreeObserver.isAlive()) {
            return true;
        }
        viewTreeObserver.removeGlobalOnLayoutListener(this.z0);
        return true;
    }
}
