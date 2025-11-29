package android.databinding.p008a;

import android.databinding.AbstractC0170d;
import android.databinding.AbstractC0173g;
import android.databinding.AbstractC0174h;
import android.databinding.p008a.C0121e;
import android.support.annotation.RestrictTo;
import android.widget.AutoCompleteTextView;

@AbstractC0174h(m72308a = {@AbstractC0173g(m72311a = AutoCompleteTextView.class, m72310b = "android:completionThreshold", m72309c = "setThreshold"), @AbstractC0173g(m72311a = AutoCompleteTextView.class, m72310b = "android:popupBackground", m72309c = "setDropDownBackgroundDrawable"), @AbstractC0173g(m72311a = AutoCompleteTextView.class, m72310b = "android:onDismiss", m72309c = "setOnDismissListener"), @AbstractC0173g(m72311a = AutoCompleteTextView.class, m72310b = "android:onItemClick", m72309c = "setOnItemClickListener")})
@RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY})
/* renamed from: android.databinding.a.f */
/* loaded from: classes3.dex */
public class C0125f {

    /* renamed from: android.databinding.a.f$a */
    /* loaded from: classes3.dex */
    public interface AbstractC0127a {
        /* renamed from: a */
        CharSequence m72354a(CharSequence charSequence);
    }

    /* renamed from: android.databinding.a.f$b */
    /* loaded from: classes3.dex */
    public interface AbstractC0128b {
        /* renamed from: a */
        boolean m72353a(CharSequence charSequence);
    }

    @AbstractC0170d(m72314a = {"android:fixText", "android:isValid"}, m72313b = false)
    /* renamed from: a */
    public static void m72355a(AutoCompleteTextView autoCompleteTextView, final AbstractC0127a aVar, final AbstractC0128b bVar) {
        if (aVar == null && bVar == null) {
            autoCompleteTextView.setValidator(null);
        } else {
            autoCompleteTextView.setValidator(new AutoCompleteTextView.Validator() { // from class: android.databinding.a.f.1
                @Override // android.widget.AutoCompleteTextView.Validator
                public boolean isValid(CharSequence charSequence) {
                    AbstractC0128b bVar2 = AbstractC0128b.this;
                    if (bVar2 != null) {
                        return bVar2.m72353a(charSequence);
                    }
                    return true;
                }

                @Override // android.widget.AutoCompleteTextView.Validator
                public CharSequence fixText(CharSequence charSequence) {
                    AbstractC0127a aVar2 = aVar;
                    return aVar2 != null ? aVar2.m72354a(charSequence) : charSequence;
                }
            });
        }
    }

    @AbstractC0170d(m72314a = {"android:onItemSelected", "android:onNothingSelected"}, m72313b = false)
    /* renamed from: a */
    public static void m72356a(AutoCompleteTextView autoCompleteTextView, C0121e.AbstractC0122a aVar, C0121e.AbstractC0124c cVar) {
        if (aVar == null && cVar == null) {
            autoCompleteTextView.setOnItemSelectedListener(null);
        } else {
            autoCompleteTextView.setOnItemSelectedListener(new C0121e.C0123b(aVar, cVar, null));
        }
    }
}
