package com.seven.movie.search.mvp.ui.fragment;

import android.text.Editable;
import android.text.TextWatcher;
import com.seven.movie.search.mvp.presenter.SearchNewPresenter;

class SearchNewFragment$2 implements TextWatcher {
    final /* synthetic */ SearchNewFragment this$0;

    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    SearchNewFragment$2(SearchNewFragment searchNewFragment) {
        this.this$0 = searchNewFragment;
    }

    public void afterTextChanged(Editable editable) {
        if (System.currentTimeMillis() - SearchNewFragment.access$200(this.this$0) > 100) {
            SearchNewFragment.access$202(this.this$0, System.currentTimeMillis());
            if (SearchNewFragment.access$300(this.this$0) != null) {
                ((SearchNewPresenter) SearchNewFragment.access$400(this.this$0)).searchTextChange(editable);
            }
        }
    }
}
