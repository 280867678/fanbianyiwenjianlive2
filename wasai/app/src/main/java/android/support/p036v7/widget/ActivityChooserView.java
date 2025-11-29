package android.support.p036v7.widget;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.database.DataSetObserver;
import android.graphics.drawable.Drawable;
import android.support.p025v4.view.ActionProvider;
import android.support.p036v7.p037a.C0512a;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.zhihu.matisse.filter.Filter;
import org.apache.mina.proxy.handlers.http.ntlm.NTLMConstants;

/* renamed from: android.support.v7.widget.ActivityChooserView */
/* loaded from: classes.dex */
public class ActivityChooserView extends ViewGroup {

    /* renamed from: a */
    final C0629a f3413a;

    /* renamed from: b */
    final FrameLayout f3414b;

    /* renamed from: c */
    final FrameLayout f3415c;

    /* renamed from: d */
    ActionProvider f3416d;

    /* renamed from: e */
    final DataSetObserver f3417e;

    /* renamed from: f */
    PopupWindow.OnDismissListener f3418f;

    /* renamed from: g */
    boolean f3419g;

    /* renamed from: h */
    int f3420h;

    /* renamed from: i */
    private final View$OnClickListenerC0630b f3421i;

    /* renamed from: j */
    private final View f3422j;

    /* renamed from: k */
    private final ImageView f3423k;

    /* renamed from: l */
    private final int f3424l;

    /* renamed from: m */
    private final ViewTreeObserver.OnGlobalLayoutListener f3425m;

    /* renamed from: n */
    private ListPopupWindow f3426n;

    /* renamed from: o */
    private boolean f3427o;

    /* renamed from: p */
    private int f3428p;

    public void setActivityChooserModel(ActivityChooserModel dVar) {
        this.f3413a.m22832a(dVar);
        if (m22835c()) {
            m22836b();
            m22838a();
        }
    }

    public void setExpandActivityOverflowButtonDrawable(Drawable drawable) {
        this.f3423k.setImageDrawable(drawable);
    }

    public void setExpandActivityOverflowButtonContentDescription(int i) {
        this.f3423k.setContentDescription(getContext().getString(i));
    }

    public void setProvider(ActionProvider cVar) {
        this.f3416d = cVar;
    }

    /* renamed from: a */
    public boolean m22838a() {
        if (m22835c() || !this.f3427o) {
            return false;
        }
        this.f3419g = false;
        m22837a(this.f3420h);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void m22837a(int r6) {
        /*
            r5 = this;
            android.support.v7.widget.ActivityChooserView$a r0 = r5.f3413a
            android.support.v7.widget.d r0 = r0.m22827d()
            if (r0 == 0) goto L_0x0096
            android.view.ViewTreeObserver r0 = r5.getViewTreeObserver()
            android.view.ViewTreeObserver$OnGlobalLayoutListener r1 = r5.f3425m
            r0.addOnGlobalLayoutListener(r1)
            android.widget.FrameLayout r0 = r5.f3415c
            int r0 = r0.getVisibility()
            r1 = 1
            r2 = 0
            if (r0 != 0) goto L_0x001d
            r0 = 1
            goto L_0x001e
        L_0x001d:
            r0 = 0
        L_0x001e:
            android.support.v7.widget.ActivityChooserView$a r3 = r5.f3413a
            int r3 = r3.m22828c()
            r4 = 2147483647(0x7fffffff, float:NaN)
            if (r6 == r4) goto L_0x0039
            int r4 = r6 + r0
            if (r3 <= r4) goto L_0x0039
            android.support.v7.widget.ActivityChooserView$a r3 = r5.f3413a
            r3.m22831a(r1)
            android.support.v7.widget.ActivityChooserView$a r3 = r5.f3413a
            int r6 = r6 - r1
            r3.m22833a(r6)
            goto L_0x0043
        L_0x0039:
            android.support.v7.widget.ActivityChooserView$a r3 = r5.f3413a
            r3.m22831a(r2)
            android.support.v7.widget.ActivityChooserView$a r3 = r5.f3413a
            r3.m22833a(r6)
        L_0x0043:
            android.support.v7.widget.av r6 = r5.getListPopupWindow()
            boolean r3 = r6.mo22188d()
            if (r3 != 0) goto L_0x0095
            boolean r3 = r5.f3419g
            if (r3 != 0) goto L_0x005a
            if (r0 != 0) goto L_0x0054
            goto L_0x005a
        L_0x0054:
            android.support.v7.widget.ActivityChooserView$a r0 = r5.f3413a
            r0.m22830a(r2, r2)
            goto L_0x005f
        L_0x005a:
            android.support.v7.widget.ActivityChooserView$a r3 = r5.f3413a
            r3.m22830a(r1, r0)
        L_0x005f:
            android.support.v7.widget.ActivityChooserView$a r0 = r5.f3413a
            int r0 = r0.m22834a()
            int r3 = r5.f3424l
            int r0 = java.lang.Math.min(r0, r3)
            r6.m22181g(r0)
            r6.mo21720a()
            android.support.v4.view.c r0 = r5.f3416d
            if (r0 == 0) goto L_0x0078
            r0.m23755a(r1)
        L_0x0078:
            android.widget.ListView r0 = r6.mo22186e()
            android.content.Context r1 = r5.getContext()
            int r3 = android.support.p036v7.p037a.C0512a.C0520h.abc_activitychooserview_choose_application
            java.lang.String r1 = r1.getString(r3)
            r0.setContentDescription(r1)
            android.widget.ListView r6 = r6.mo22186e()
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
        throw new UnsupportedOperationException("Method not decompiled: android.support.p036v7.widget.ActivityChooserView.m22837a(int):void");
    }

    /* renamed from: b */
    public boolean m22836b() {
        if (!m22835c()) {
            return true;
        }
        getListPopupWindow().mo22192c();
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (!viewTreeObserver.isAlive()) {
            return true;
        }
        viewTreeObserver.removeGlobalOnLayoutListener(this.f3425m);
        return true;
    }

    /* renamed from: c */
    public boolean m22835c() {
        return getListPopupWindow().mo22188d();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        ActivityChooserModel d = this.f3413a.m22827d();
        if (d != null) {
            d.registerObserver(this.f3417e);
        }
        this.f3427o = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ActivityChooserModel d = this.f3413a.m22827d();
        if (d != null) {
            d.unregisterObserver(this.f3417e);
        }
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeGlobalOnLayoutListener(this.f3425m);
        }
        if (m22835c()) {
            m22836b();
        }
        this.f3427o = false;
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        View view = this.f3422j;
        if (this.f3415c.getVisibility() != 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), NTLMConstants.FLAG_NEGOTIATE_KEY_EXCHANGE);
        }
        measureChild(view, i, i2);
        setMeasuredDimension(view.getMeasuredWidth(), view.getMeasuredHeight());
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.f3422j.layout(0, 0, i3 - i, i4 - i2);
        if (!m22835c()) {
            m22836b();
        }
    }

    public ActivityChooserModel getDataModel() {
        return this.f3413a.m22827d();
    }

    public void setOnDismissListener(PopupWindow.OnDismissListener onDismissListener) {
        this.f3418f = onDismissListener;
    }

    public void setInitialActivityCount(int i) {
        this.f3420h = i;
    }

    public void setDefaultActionButtonContentDescription(int i) {
        this.f3428p = i;
    }

    ListPopupWindow getListPopupWindow() {
        if (this.f3426n == null) {
            this.f3426n = new ListPopupWindow(getContext());
            this.f3426n.mo21717a(this.f3413a);
            this.f3426n.m22194b(this);
            this.f3426n.m22197a(true);
            this.f3426n.m22199a((AdapterView.OnItemClickListener) this.f3421i);
            this.f3426n.m22198a((PopupWindow.OnDismissListener) this.f3421i);
        }
        return this.f3426n;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: android.support.v7.widget.ActivityChooserView$b */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC0630b implements View.OnClickListener, View.OnLongClickListener, AdapterView.OnItemClickListener, PopupWindow.OnDismissListener {

        /* renamed from: a */
        final /* synthetic */ ActivityChooserView f3436a;

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            switch (((C0629a) adapterView.getAdapter()).getItemViewType(i)) {
                case 0:
                    this.f3436a.m22836b();
                    if (!this.f3436a.f3419g) {
                        if (!this.f3436a.f3413a.m22826e()) {
                            i++;
                        }
                        Intent b = this.f3436a.f3413a.m22827d().m21847b(i);
                        if (b != null) {
                            b.addFlags(NTLMConstants.FLAG_NEGOTIATE_NTLM2);
                            this.f3436a.getContext().startActivity(b);
                            return;
                        }
                        return;
                    } else if (i > 0) {
                        this.f3436a.f3413a.m22827d().m21845c(i);
                        return;
                    } else {
                        return;
                    }
                case 1:
                    this.f3436a.m22837a(Filter.MAX);
                    return;
                default:
                    throw new IllegalArgumentException();
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (view == this.f3436a.f3415c) {
                this.f3436a.m22836b();
                Intent b = this.f3436a.f3413a.m22827d().m21847b(this.f3436a.f3413a.m22827d().m21850a(this.f3436a.f3413a.m22829b()));
                if (b != null) {
                    b.addFlags(NTLMConstants.FLAG_NEGOTIATE_NTLM2);
                    this.f3436a.getContext().startActivity(b);
                }
            } else if (view == this.f3436a.f3414b) {
                ActivityChooserView activityChooserView = this.f3436a;
                activityChooserView.f3419g = false;
                activityChooserView.m22837a(activityChooserView.f3420h);
            } else {
                throw new IllegalArgumentException();
            }
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            if (view == this.f3436a.f3415c) {
                if (this.f3436a.f3413a.getCount() > 0) {
                    ActivityChooserView activityChooserView = this.f3436a;
                    activityChooserView.f3419g = true;
                    activityChooserView.m22837a(activityChooserView.f3420h);
                }
                return true;
            }
            throw new IllegalArgumentException();
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            m22825a();
            if (this.f3436a.f3416d != null) {
                this.f3436a.f3416d.m23755a(false);
            }
        }

        /* renamed from: a */
        private void m22825a() {
            if (this.f3436a.f3418f != null) {
                this.f3436a.f3418f.onDismiss();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: android.support.v7.widget.ActivityChooserView$a */
    /* loaded from: classes.dex */
    public class C0629a extends BaseAdapter {

        /* renamed from: a */
        final /* synthetic */ ActivityChooserView f3430a;

        /* renamed from: b */
        private ActivityChooserModel f3431b;

        /* renamed from: c */
        private int f3432c;

        /* renamed from: d */
        private boolean f3433d;

        /* renamed from: e */
        private boolean f3434e;

        /* renamed from: f */
        private boolean f3435f;

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public int getViewTypeCount() {
            return 3;
        }

        /* renamed from: a */
        public void m22832a(ActivityChooserModel dVar) {
            ActivityChooserModel d = this.f3430a.f3413a.m22827d();
            if (d != null && this.f3430a.isShown()) {
                d.unregisterObserver(this.f3430a.f3417e);
            }
            this.f3431b = dVar;
            if (dVar != null && this.f3430a.isShown()) {
                dVar.registerObserver(this.f3430a.f3417e);
            }
            notifyDataSetChanged();
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public int getItemViewType(int i) {
            return (!this.f3435f || i != getCount() - 1) ? 0 : 1;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            int a = this.f3431b.m21852a();
            if (!this.f3433d && this.f3431b.m21848b() != null) {
                a--;
            }
            int min = Math.min(a, this.f3432c);
            return this.f3435f ? min + 1 : min;
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            switch (getItemViewType(i)) {
                case 0:
                    if (!this.f3433d && this.f3431b.m21848b() != null) {
                        i++;
                    }
                    return this.f3431b.m21851a(i);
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
                    if (view == null || view.getId() != C0512a.C0518f.list_item) {
                        view = LayoutInflater.from(this.f3430a.getContext()).inflate(C0512a.C0519g.abc_activity_chooser_view_list_item, viewGroup, false);
                    }
                    PackageManager packageManager = this.f3430a.getContext().getPackageManager();
                    ResolveInfo resolveInfo = (ResolveInfo) getItem(i);
                    ((ImageView) view.findViewById(C0512a.C0518f.icon)).setImageDrawable(resolveInfo.loadIcon(packageManager));
                    ((TextView) view.findViewById(C0512a.C0518f.title)).setText(resolveInfo.loadLabel(packageManager));
                    if (!this.f3433d || i != 0 || !this.f3434e) {
                        view.setActivated(false);
                    } else {
                        view.setActivated(true);
                    }
                    return view;
                case 1:
                    if (view != null && view.getId() == 1) {
                        return view;
                    }
                    View inflate = LayoutInflater.from(this.f3430a.getContext()).inflate(C0512a.C0519g.abc_activity_chooser_view_list_item, viewGroup, false);
                    inflate.setId(1);
                    ((TextView) inflate.findViewById(C0512a.C0518f.title)).setText(this.f3430a.getContext().getString(C0512a.C0520h.abc_activity_chooser_view_see_all));
                    return inflate;
                default:
                    throw new IllegalArgumentException();
            }
        }

        /* renamed from: a */
        public int m22834a() {
            int i = this.f3432c;
            this.f3432c = Filter.MAX;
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
            this.f3432c = i;
            return i2;
        }

        /* renamed from: a */
        public void m22833a(int i) {
            if (this.f3432c != i) {
                this.f3432c = i;
                notifyDataSetChanged();
            }
        }

        /* renamed from: b */
        public ResolveInfo m22829b() {
            return this.f3431b.m21848b();
        }

        /* renamed from: a */
        public void m22831a(boolean z) {
            if (this.f3435f != z) {
                this.f3435f = z;
                notifyDataSetChanged();
            }
        }

        /* renamed from: c */
        public int m22828c() {
            return this.f3431b.m21852a();
        }

        /* renamed from: d */
        public ActivityChooserModel m22827d() {
            return this.f3431b;
        }

        /* renamed from: a */
        public void m22830a(boolean z, boolean z2) {
            if (this.f3433d != z || this.f3434e != z2) {
                this.f3433d = z;
                this.f3434e = z2;
                notifyDataSetChanged();
            }
        }

        /* renamed from: e */
        public boolean m22826e() {
            return this.f3433d;
        }
    }

    /* renamed from: android.support.v7.widget.ActivityChooserView$InnerLayout */
    /* loaded from: classes.dex */
    public static class InnerLayout extends LinearLayout {

        /* renamed from: a */
        private static final int[] f3429a = {16842964};

        public InnerLayout(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TintTypedArray a = TintTypedArray.m22006a(context, attributeSet, f3429a);
            setBackgroundDrawable(a.m22012a(0));
            a.m22013a();
        }
    }
}
