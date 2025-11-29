package com.seven.movie.lvideo.mvp.ui.widget;

import android.view.View;
import com.common.use.delayclick.HOnClickListener;
import com.seven.movie.lvideo.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/seven/movie/lvideo/mvp/ui/widget/LVCommentView$initView$2", "Lcom/common/use/delayclick/HOnClickListener;", "onMultiClick", "", "view", "Landroid/view/View;", "module_little_video_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class LVCommentView$initView$2 extends HOnClickListener {
    final /* synthetic */ LVCommentView this$0;

    LVCommentView$initView$2(LVCommentView lVCommentView) {
        this.this$0 = lVCommentView;
    }

    public void onMultiClick(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.this$0.setAddCommentType(1);
        view = this.this$0;
        String string = view.getContext().getString(R.string.comment_guide_tip);
        Intrinsics.checkNotNullExpressionValue(string, "context.getString(R.string.comment_guide_tip)");
        view.dialogInputView(string);
    }
}
