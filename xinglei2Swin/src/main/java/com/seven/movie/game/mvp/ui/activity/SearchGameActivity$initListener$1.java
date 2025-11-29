package com.seven.movie.game.mvp.ui.activity;

import android.view.View;
import android.widget.EditText;
import com.common.use.delayclick.HOnClickListener;
import com.seven.movie.game.R;
import com.seven.movie.game.mvp.presenter.SearchGamePresenter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/seven/movie/game/mvp/ui/activity/SearchGameActivity$initListener$1", "Lcom/common/use/delayclick/HOnClickListener;", "onMultiClick", "", "view", "Landroid/view/View;", "module_game_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class SearchGameActivity$initListener$1 extends HOnClickListener {
    final /* synthetic */ SearchGameActivity this$0;

    SearchGameActivity$initListener$1(SearchGameActivity searchGameActivity) {
        this.this$0 = searchGameActivity;
    }

    public void onMultiClick(@Nullable View view) {
        view = ((SearchGamePresenter) this.this$0.mPresenter);
        if (view != null) {
            EditText editText = (EditText) this.this$0._$_findCachedViewById(R.id.et_search);
            Intrinsics.checkNotNullExpressionValue(editText, "et_search");
            view.searchText(editText.getText().toString());
        }
    }
}
