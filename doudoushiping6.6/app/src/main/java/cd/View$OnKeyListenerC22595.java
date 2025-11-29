package cd;

import android.support.p022v7.widget.SearchView;
import android.view.KeyEvent;
import android.view.View;

/* renamed from: cd.̖̙̗̖̙̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class View$OnKeyListenerC22595 implements View.OnKeyListener {

    /* renamed from: ̖̖̙̖̙̙̙  reason: not valid java name and contains not printable characters */
    final /* synthetic */ SearchView f68466;

    public View$OnKeyListenerC22595(SearchView searchView) {
        this.f68466 = searchView;
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (this.f68466.̗̗̗̗̗̗̙ == null) {
            return false;
        }
        if (this.f68466.̗̗̗̖̙̗̖.isPopupShowing() && this.f68466.̗̗̗̖̙̗̖.getListSelection() != -1) {
            return this.f68466.̗(view, i, keyEvent);
        }
        if (SearchView.SearchAutoComplete.̗(this.f68466.̗̗̗̖̙̗̖) || !keyEvent.hasNoModifiers() || keyEvent.getAction() != 1 || i != 66) {
            return false;
        }
        view.cancelLongPress();
        SearchView searchView = this.f68466;
        searchView.̗(0, null, searchView.̗̗̗̖̙̗̖.getText().toString());
        return true;
    }
}
