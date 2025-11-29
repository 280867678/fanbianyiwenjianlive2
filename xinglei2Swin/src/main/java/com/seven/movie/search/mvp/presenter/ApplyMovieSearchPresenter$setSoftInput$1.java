package com.seven.movie.search.mvp.presenter;

import android.view.inputmethod.InputMethodManager;
import com.jess.arms.mvp.IView;
import java.util.TimerTask;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"com/seven/movie/search/mvp/presenter/ApplyMovieSearchPresenter$setSoftInput$1", "Ljava/util/TimerTask;", "run", "", "module_search_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class ApplyMovieSearchPresenter$setSoftInput$1 extends TimerTask {
    final /* synthetic */ boolean $isFocusable;
    final /* synthetic */ ApplyMovieSearchPresenter this$0;

    ApplyMovieSearchPresenter$setSoftInput$1(ApplyMovieSearchPresenter applyMovieSearchPresenter, boolean z) {
        this.this$0 = applyMovieSearchPresenter;
        this.$isFocusable = z;
    }

    public void run() {
        IView access$getMRootView$p = ApplyMovieSearchPresenter.access$getMRootView$p(this.this$0);
        Intrinsics.checkNotNullExpressionValue(access$getMRootView$p, "mRootView");
        Object systemService = access$getMRootView$p.getHActivity().getSystemService("input_method");
        if (systemService != null) {
            InputMethodManager inputMethodManager = (InputMethodManager) systemService;
            if (this.$isFocusable) {
                inputMethodManager.showSoftInput(ApplyMovieSearchPresenter.access$getMRootView$p(this.this$0).getEditText(), 2);
                return;
            } else {
                inputMethodManager.hideSoftInputFromWindow(ApplyMovieSearchPresenter.access$getMRootView$p(this.this$0).getEditText().getWindowToken(), 0);
                return;
            }
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
    }
}
