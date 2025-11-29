package com.seven.movie.agent.mvp.ui.fragment;

import android.text.Editable;
import android.text.TextWatcher;
import com.seven.movie.agent.mvp.presenter.MyCashPresenter;

class MyCashFragment$7 implements TextWatcher {
    final /* synthetic */ MyCashFragment this$0;

    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    MyCashFragment$7(MyCashFragment myCashFragment) {
        this.this$0 = myCashFragment;
    }

    public void afterTextChanged(Editable editable) {
        ((MyCashPresenter) MyCashFragment.access$500(this.this$0)).inputPotato(editable);
        MyCashFragment.access$600(this.this$0);
    }
}
