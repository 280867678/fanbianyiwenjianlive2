package com.seven.movie.search.mvp.ui.activity;

import android.view.KeyEvent;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.TextView.OnEditorActionListener;
import com.seven.movie.search.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u000e\u0010\u0007\u001a\n \u0004*\u0004\u0018\u00010\b0\bH\n¢\u0006\u0002\b\t"}, d2 = {"<anonymous>", "", "v", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "actionId", "", "event", "Landroid/view/KeyEvent;", "onEditorAction"}, k = 3, mv = {1, 4, 0})
final class SearchMcnResultActivity$initSearchView$1 implements OnEditorActionListener {
    final /* synthetic */ SearchMcnResultActivity this$0;

    SearchMcnResultActivity$initSearchView$1(SearchMcnResultActivity searchMcnResultActivity) {
        this.this$0 = searchMcnResultActivity;
    }

    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        if (SearchMcnResultActivity.access$getMPresenter$p(this.this$0) == null) {
            return false;
        }
        textView = SearchMcnResultActivity.access$getMPresenter$p(this.this$0);
        if (textView == null) {
            return false;
        }
        EditText editText = (EditText) this.this$0._$_findCachedViewById(R.id.et_search);
        Intrinsics.checkNotNullExpressionValue(editText, "et_search");
        return textView.isActionSearch(i, editText.getText().toString());
    }
}
