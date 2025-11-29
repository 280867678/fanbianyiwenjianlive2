package cd;

import android.support.p022v7.widget.SearchView;
import android.text.Editable;
import android.text.TextWatcher;

/* renamed from: cd.̖̙̗̖̗̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22593 implements TextWatcher {

    /* renamed from: ̖̖̙̖̙̙̙  reason: not valid java name and contains not printable characters */
    final /* synthetic */ SearchView f68465;

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    public C22593(SearchView searchView) {
        this.f68465 = searchView;
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        this.f68465.̗̖̗(charSequence);
    }
}
