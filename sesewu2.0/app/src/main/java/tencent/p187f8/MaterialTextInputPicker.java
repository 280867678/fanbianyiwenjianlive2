package tencent.p187f8;

import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;

/* renamed from: tencent.f8.r */
/* loaded from: classes.dex */
public final class MaterialTextInputPicker<S> extends PickerFragment<S> {

    /* renamed from: f0 */
    public int f9113f0;

    /* renamed from: g0 */
    public DateSelector<S> f9114g0;

    /* renamed from: h0 */
    public CalendarConstraints f9115h0;

    /* compiled from: MaterialTextInputPicker.java */
    /* renamed from: tencent.f8.r$a */
    /* loaded from: classes.dex */
    public class C1925a extends OnSelectionChangedListener<S> {
        public C1925a() {
        }

        @Override // tencent.p187f8.OnSelectionChangedListener
        /* renamed from: a */
        public void mo8610a(S s) {
            Iterator<OnSelectionChangedListener<S>> it = MaterialTextInputPicker.this.f9137e0.iterator();
            while (it.hasNext()) {
                it.next().mo8610a(s);
            }
        }
    }

    @Override // tencent.p768y0.Fragment
    /* renamed from: A0 */
    public void mo969A0(Bundle bundle) {
        bundle.putInt("THEME_RES_ID_KEY", this.f9113f0);
        bundle.putParcelable("DATE_SELECTOR_KEY", this.f9114g0);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f9115h0);
    }

    @Override // tencent.p768y0.Fragment
    /* renamed from: f0 */
    public void mo491f0(Bundle bundle) {
        super.mo491f0(bundle);
        if (bundle == null) {
            bundle = this.f26013f;
        }
        this.f9113f0 = bundle.getInt("THEME_RES_ID_KEY");
        this.f9114g0 = (DateSelector) bundle.getParcelable("DATE_SELECTOR_KEY");
        this.f9115h0 = (CalendarConstraints) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
    }

    @Override // tencent.p768y0.Fragment
    /* renamed from: j0 */
    public View mo490j0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return this.f9114g0.m8638v(layoutInflater.cloneInContext(new ContextThemeWrapper(m968B(), this.f9113f0)), viewGroup, bundle, this.f9115h0, new C1925a());
    }
}
