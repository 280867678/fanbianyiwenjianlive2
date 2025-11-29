package com.seven.movie.search.mvp.ui.fragment;

import android.view.KeyEvent;
import android.widget.TextView;
import android.widget.TextView.OnEditorActionListener;
import com.seven.movie.search.mvp.presenter.SearchNewPresenter;

class SearchNewFragment$1 implements OnEditorActionListener {
    final /* synthetic */ SearchNewFragment this$0;

    SearchNewFragment$1(SearchNewFragment searchNewFragment) {
        this.this$0 = searchNewFragment;
    }

    public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        if (SearchNewFragment.access$000(this.this$0) == null) {
            return null;
        }
        return ((SearchNewPresenter) SearchNewFragment.access$100(this.this$0)).isActionSearch(i);
    }
}
