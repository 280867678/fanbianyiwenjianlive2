package android.databinding.p008a;

import android.databinding.AbstractC0170d;
import android.databinding.AbstractC0173g;
import android.databinding.AbstractC0174h;
import android.databinding.AbstractC0180m;
import android.databinding.AbstractC0181n;
import android.databinding.AbstractC0182o;
import android.support.annotation.RestrictTo;
import android.widget.CompoundButton;

@AbstractC0174h(m72308a = {@AbstractC0173g(m72311a = CompoundButton.class, m72310b = "android:buttonTint", m72309c = "setButtonTintList"), @AbstractC0173g(m72311a = CompoundButton.class, m72310b = "android:onCheckedChanged", m72309c = "setOnCheckedChangeListener")})
@AbstractC0182o(m72272a = {@AbstractC0181n(m72276a = CompoundButton.class, m72275b = "android:checked")})
@RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY})
/* renamed from: android.databinding.a.k */
/* loaded from: classes3.dex */
public class C0134k {
    @AbstractC0170d(m72314a = {"android:checked"})
    /* renamed from: a */
    public static void m72344a(CompoundButton compoundButton, boolean z) {
        if (compoundButton.isChecked() != z) {
            compoundButton.setChecked(z);
        }
    }

    @AbstractC0170d(m72314a = {"android:onCheckedChanged", "android:checkedAttrChanged"}, m72313b = false)
    /* renamed from: a */
    public static void m72345a(CompoundButton compoundButton, final CompoundButton.OnCheckedChangeListener onCheckedChangeListener, final AbstractC0180m mVar) {
        if (mVar == null) {
            compoundButton.setOnCheckedChangeListener(onCheckedChangeListener);
        } else {
            compoundButton.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: android.databinding.a.k.1
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public void onCheckedChanged(CompoundButton compoundButton2, boolean z) {
                    CompoundButton.OnCheckedChangeListener onCheckedChangeListener2 = onCheckedChangeListener;
                    if (onCheckedChangeListener2 != null) {
                        onCheckedChangeListener2.onCheckedChanged(compoundButton2, z);
                    }
                    mVar.m72277a();
                }
            });
        }
    }
}
