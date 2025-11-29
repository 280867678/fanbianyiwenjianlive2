package com.seven.movie.search.mvp.ui.activity;

import android.view.KeyEvent;
import android.widget.TextView;
import android.widget.TextView.OnEditorActionListener;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"com/seven/movie/search/mvp/ui/activity/ApplyMovieSearchActivity$initView$5", "Landroid/widget/TextView$OnEditorActionListener;", "onEditorAction", "", "v", "Landroid/widget/TextView;", "actionId", "", "event", "Landroid/view/KeyEvent;", "module_search_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class ApplyMovieSearchActivity$initView$5 implements OnEditorActionListener {
    final /* synthetic */ ApplyMovieSearchActivity this$0;

    ApplyMovieSearchActivity$initView$5(ApplyMovieSearchActivity applyMovieSearchActivity) {
        this.this$0 = applyMovieSearchActivity;
    }

    public boolean onEditorAction(@Nullable TextView textView, int i, @Nullable KeyEvent keyEvent) {
        textView = ApplyMovieSearchActivity.access$getMPresenter$p(this.this$0);
        return textView != null ? textView.isActionSearch(i) : null;
    }
}
