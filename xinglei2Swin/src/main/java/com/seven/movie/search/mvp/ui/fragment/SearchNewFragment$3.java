package com.seven.movie.search.mvp.ui.fragment;

import com.seven.movie.search.img.SelectImg.ChoosePicListener;
import org.jetbrains.annotations.NotNull;

class SearchNewFragment$3 implements ChoosePicListener {
    final /* synthetic */ SearchNewFragment this$0;

    SearchNewFragment$3(SearchNewFragment searchNewFragment) {
        this.this$0 = searchNewFragment;
    }

    public void selectImg(@NotNull String str) {
        SearchNewFragment.access$500(this.this$0, str);
    }
}
