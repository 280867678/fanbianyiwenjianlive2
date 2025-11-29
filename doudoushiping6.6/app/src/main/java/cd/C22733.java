package cd;

import android.database.DataSetObserver;
import android.support.p022v7.widget.ActivityChooserView;

/* renamed from: cd.̗̖̗̙̖̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22733 extends DataSetObserver {

    /* renamed from: ̗̖̗̗̙̖̗  reason: not valid java name and contains not printable characters */
    final /* synthetic */ ActivityChooserView f68828;

    public C22733(ActivityChooserView activityChooserView) {
        this.f68828 = activityChooserView;
    }

    @Override // android.database.DataSetObserver
    public void onChanged() {
        super.onChanged();
        this.f68828.̗̙̗̗̙̗̖.notifyDataSetChanged();
    }

    @Override // android.database.DataSetObserver
    public void onInvalidated() {
        super.onInvalidated();
        this.f68828.̗̙̗̗̙̗̖.notifyDataSetInvalidated();
    }
}
