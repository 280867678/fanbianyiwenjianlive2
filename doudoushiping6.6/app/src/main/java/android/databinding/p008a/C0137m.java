package android.databinding.p008a;

import android.databinding.AbstractC0170d;
import android.databinding.AbstractC0180m;
import android.databinding.AbstractC0181n;
import android.databinding.AbstractC0182o;
import android.support.annotation.RestrictTo;
import android.widget.DatePicker;
import com.android.databinding.library.baseAdapters.C3090R;

@AbstractC0182o(m72272a = {@AbstractC0181n(m72276a = DatePicker.class, m72275b = "android:year"), @AbstractC0181n(m72276a = DatePicker.class, m72275b = "android:month"), @AbstractC0181n(m72276a = DatePicker.class, m72275b = "android:day", m72273d = "getDayOfMonth")})
@RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY})
/* renamed from: android.databinding.a.m */
/* loaded from: classes3.dex */
public class C0137m {
    @AbstractC0170d(m72314a = {"android:year", "android:month", "android:day", "android:onDateChanged", "android:yearAttrChanged", "android:monthAttrChanged", "android:dayAttrChanged"}, m72313b = false)
    /* renamed from: a */
    public static void m72341a(DatePicker datePicker, int i, int i2, int i3, DatePicker.OnDateChangedListener onDateChangedListener, AbstractC0180m mVar, AbstractC0180m mVar2, AbstractC0180m mVar3) {
        if (i == 0) {
            i = datePicker.getYear();
        }
        if (i3 == 0) {
            i3 = datePicker.getDayOfMonth();
        }
        if (mVar == null && mVar2 == null && mVar3 == null) {
            datePicker.init(i, i2, i3, onDateChangedListener);
            return;
        }
        C0139a aVar = (C0139a) C0144r.m72336a(datePicker, C3090R.C3092id.onDateChanged);
        if (aVar == null) {
            aVar = new C0139a();
            C0144r.m72335a(datePicker, aVar, C3090R.C3092id.onDateChanged);
        }
        aVar.m72340a(onDateChangedListener, mVar, mVar2, mVar3);
        datePicker.init(i, i2, i3, aVar);
    }

    /* renamed from: android.databinding.a.m$a */
    /* loaded from: classes3.dex */
    private static class C0139a implements DatePicker.OnDateChangedListener {

        /* renamed from: a */
        DatePicker.OnDateChangedListener f168a;

        /* renamed from: b */
        AbstractC0180m f169b;

        /* renamed from: c */
        AbstractC0180m f170c;

        /* renamed from: d */
        AbstractC0180m f171d;

        private C0139a() {
        }

        /* renamed from: a */
        public void m72340a(DatePicker.OnDateChangedListener onDateChangedListener, AbstractC0180m mVar, AbstractC0180m mVar2, AbstractC0180m mVar3) {
            this.f168a = onDateChangedListener;
            this.f169b = mVar;
            this.f170c = mVar2;
            this.f171d = mVar3;
        }

        @Override // android.widget.DatePicker.OnDateChangedListener
        public void onDateChanged(DatePicker datePicker, int i, int i2, int i3) {
            DatePicker.OnDateChangedListener onDateChangedListener = this.f168a;
            if (onDateChangedListener != null) {
                onDateChangedListener.onDateChanged(datePicker, i, i2, i3);
            }
            AbstractC0180m mVar = this.f169b;
            if (mVar != null) {
                mVar.m72277a();
            }
            AbstractC0180m mVar2 = this.f170c;
            if (mVar2 != null) {
                mVar2.m72277a();
            }
            AbstractC0180m mVar3 = this.f171d;
            if (mVar3 != null) {
                mVar3.m72277a();
            }
        }
    }
}
