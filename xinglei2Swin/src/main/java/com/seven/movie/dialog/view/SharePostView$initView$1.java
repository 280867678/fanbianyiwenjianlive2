package com.seven.movie.dialog.view;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;
import com.seven.movie.dialog.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J*\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0016J*\u0010\r\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016¨\u0006\u000f"}, d2 = {"com/seven/movie/dialog/view/SharePostView$initView$1", "Landroid/text/TextWatcher;", "afterTextChanged", "", "editable", "Landroid/text/Editable;", "beforeTextChanged", "s", "", "start", "", "count", "after", "onTextChanged", "before", "module_dialog_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class SharePostView$initView$1 implements TextWatcher {
    final /* synthetic */ SharePostView this$0;

    public void beforeTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
    }

    public void onTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
    }

    SharePostView$initView$1(SharePostView sharePostView) {
        this.this$0 = sharePostView;
    }

    public void afterTextChanged(@Nullable Editable editable) {
        if (editable != null) {
            TextView textView = (TextView) this.this$0._$_findCachedViewById(R.id.tv_num);
            Intrinsics.checkNotNullExpressionValue(textView, "tv_num");
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append('（');
            stringBuilder.append(editable.length());
            stringBuilder.append("/1000字）");
            textView.setText(stringBuilder.toString());
        }
    }
}
