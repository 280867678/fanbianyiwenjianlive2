package cd;

import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.support.p022v7.widget.ActivityChooserView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

/* renamed from: cd.̗̖̗̙̙̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22742 extends BaseAdapter {

    /* renamed from: ̗̖̗̗̙̖̖  reason: not valid java name and contains not printable characters */
    public static final int f68843 = Integer.MAX_VALUE;

    /* renamed from: ̗̖̗̗̙̗̙  reason: not valid java name and contains not printable characters */
    public static final int f68844 = 4;

    /* renamed from: ̗̗̖̙̖̙̙  reason: not valid java name and contains not printable characters */
    private static final int f68845 = 3;

    /* renamed from: ̗̙̗̗̖̖̖  reason: not valid java name and contains not printable characters */
    private static final int f68846 = 1;

    /* renamed from: ̗̙̗̗̖̗̖  reason: not valid java name and contains not printable characters */
    private static final int f68847 = 0;

    /* renamed from: ̗̖̗̗̖̙̗  reason: not valid java name and contains not printable characters */
    private boolean f68848;

    /* renamed from: ̗̖̗̗̖̙̙  reason: not valid java name and contains not printable characters */
    private int f68849 = 4;

    /* renamed from: ̗̖̗̗̙̖̗  reason: not valid java name and contains not printable characters */
    final /* synthetic */ ActivityChooserView f68850;

    /* renamed from: ̗̗̖̖̙̙̙  reason: not valid java name and contains not printable characters */
    private boolean f68851;

    /* renamed from: ̗̗̖̙̙̙̙  reason: not valid java name and contains not printable characters */
    private boolean f68852;

    /* renamed from: ̗̗̙̖̖̙̙  reason: not valid java name and contains not printable characters */
    private C22719 f68853;

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return 3;
    }

    public C22742(ActivityChooserView activityChooserView) {
        this.f68850 = activityChooserView;
    }

    /* renamed from: ̗ */
    public void m69130(C22719 r3) {
        C22719 dataModel = this.f68850.̗̙̗̗̙̗̖.getDataModel();
        if (dataModel != null && this.f68850.isShown()) {
            dataModel.unregisterObserver(this.f68850.̗̖̗̗̙̙̙);
        }
        this.f68853 = r3;
        if (r3 != null && this.f68850.isShown()) {
            r3.registerObserver(this.f68850.̗̖̗̗̙̙̙);
        }
        notifyDataSetChanged();
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int i) {
        return (!this.f68852 || i != getCount() - 1) ? 0 : 1;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        int i = this.f68853.m73129();
        if (!this.f68848 && this.f68853.m73128() != null) {
            i--;
        }
        int min = Math.min(i, this.f68849);
        return this.f68852 ? min + 1 : min;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        switch (getItemViewType(i)) {
            case 0:
                if (!this.f68848 && this.f68853.m73128() != null) {
                    i++;
                }
                return this.f68853.m73130(i);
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
                if (view == null || view.getId() != C22828.list_item) {
                    view = LayoutInflater.from(this.f68850.getContext()).inflate(C22826.abc_activity_chooser_view_list_item, viewGroup, false);
                }
                PackageManager packageManager = this.f68850.getContext().getPackageManager();
                ResolveInfo resolveInfo = (ResolveInfo) getItem(i);
                ((ImageView) view.findViewById(C22828.icon)).setImageDrawable(resolveInfo.loadIcon(packageManager));
                ((TextView) view.findViewById(C22828.title)).setText(resolveInfo.loadLabel(packageManager));
                if (!this.f68848 || i != 0 || !this.f68851) {
                    view.setActivated(false);
                } else {
                    view.setActivated(true);
                }
                return view;
            case 1:
                if (view != null && view.getId() == 1) {
                    return view;
                }
                View inflate = LayoutInflater.from(this.f68850.getContext()).inflate(C22826.abc_activity_chooser_view_list_item, viewGroup, false);
                inflate.setId(1);
                ((TextView) inflate.findViewById(C22828.title)).setText(this.f68850.getContext().getString(C22832.abc_activity_chooser_view_see_all));
                return inflate;
            default:
                throw new IllegalArgumentException();
        }
    }

    /* renamed from: ̗̖̙̙̖̖  reason: not valid java name and contains not printable characters */
    public int m73145() {
        int i = this.f68849;
        this.f68849 = Integer.MAX_VALUE;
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
        this.f68849 = i;
        return i2;
    }

    /* renamed from: ̙̗̙̗  reason: not valid java name and contains not printable characters */
    public void m73148(int i) {
        if (this.f68849 != i) {
            this.f68849 = i;
            notifyDataSetChanged();
        }
    }

    /* renamed from: ̗̖̙̙̙̖  reason: not valid java name and contains not printable characters */
    public ResolveInfo m73146() {
        return this.f68853.m73128();
    }

    /* renamed from: ̗̖̗̗  reason: not valid java name and contains not printable characters */
    public void m73143(boolean z) {
        if (this.f68852 != z) {
            this.f68852 = z;
            notifyDataSetChanged();
        }
    }

    /* renamed from: ̗̖̙̙̙̗  reason: not valid java name and contains not printable characters */
    public int m73147() {
        return this.f68853.m73129();
    }

    public int getHistorySize() {
        return this.f68853.getHistorySize();
    }

    public C22719 getDataModel() {
        return this.f68853;
    }

    /* renamed from: ̖ */
    public void m69131(boolean z, boolean z2) {
        if (this.f68848 != z || this.f68851 != z2) {
            this.f68848 = z;
            this.f68851 = z2;
            notifyDataSetChanged();
        }
    }

    /* renamed from: ̗̖̙̖̗̗  reason: not valid java name and contains not printable characters */
    public boolean m73144() {
        return this.f68848;
    }
}
