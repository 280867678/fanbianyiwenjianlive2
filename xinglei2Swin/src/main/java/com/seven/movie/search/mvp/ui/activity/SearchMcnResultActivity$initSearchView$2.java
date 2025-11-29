package com.seven.movie.search.mvp.ui.activity;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.ImageView;
import com.seven.movie.search.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J(\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016J(\u0010\f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016¨\u0006\u000e"}, d2 = {"com/seven/movie/search/mvp/ui/activity/SearchMcnResultActivity$initSearchView$2", "Landroid/text/TextWatcher;", "afterTextChanged", "", "s", "Landroid/text/Editable;", "beforeTextChanged", "", "start", "", "count", "after", "onTextChanged", "before", "module_search_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class SearchMcnResultActivity$initSearchView$2 implements TextWatcher {
    final /* synthetic */ SearchMcnResultActivity this$0;

    public void beforeTextChanged(@NotNull CharSequence charSequence, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(charSequence, "s");
    }

    public void onTextChanged(@NotNull CharSequence charSequence, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(charSequence, "s");
    }

    SearchMcnResultActivity$initSearchView$2(SearchMcnResultActivity searchMcnResultActivity) {
        this.this$0 = searchMcnResultActivity;
    }

    public void afterTextChanged(@NotNull Editable editable) {
        Intrinsics.checkNotNullParameter(editable, "s");
        ImageView imageView = (ImageView) this.this$0._$_findCachedViewById(R.id.iv_cancel);
        Intrinsics.checkNotNullExpressionValue(imageView, "iv_cancel");
        Object obj = 1;
        imageView.setVisibility((editable.toString().length() > 0 ? 1 : null) != null ? 0 : 8);
        if (editable.toString().length() != null) {
            obj = null;
        }
        if (obj != null) {
            this.this$0.showData(false);
        }
    }
}
