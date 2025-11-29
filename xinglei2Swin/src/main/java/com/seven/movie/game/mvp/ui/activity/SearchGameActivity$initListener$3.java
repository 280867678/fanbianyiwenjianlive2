package com.seven.movie.game.mvp.ui.activity;

import android.view.KeyEvent;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.TextView.OnEditorActionListener;
import com.seven.movie.game.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"com/seven/movie/game/mvp/ui/activity/SearchGameActivity$initListener$3", "Landroid/widget/TextView$OnEditorActionListener;", "onEditorAction", "", "v", "Landroid/widget/TextView;", "actionId", "", "event", "Landroid/view/KeyEvent;", "module_game_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class SearchGameActivity$initListener$3 implements OnEditorActionListener {
    final /* synthetic */ SearchGameActivity this$0;

    SearchGameActivity$initListener$3(SearchGameActivity searchGameActivity) {
        this.this$0 = searchGameActivity;
    }

    public boolean onEditorAction(@Nullable TextView textView, int i, @Nullable KeyEvent keyEvent) {
        if (i == 3) {
            i = SearchGameActivity.access$getMPresenter$p(this.this$0);
            if (i != 0) {
                EditText editText = (EditText) this.this$0._$_findCachedViewById(R.id.et_search);
                Intrinsics.checkNotNullExpressionValue(editText, "et_search");
                i.searchText(editText.getText().toString());
            }
        }
        return true;
    }
}
