package com.seven.movie.community.mvp.ui.widget;

import android.text.Layout;
import android.widget.TextView;
import com.seven.movie.commonres.widget.EllipsizeTextView;
import com.seven.movie.commonservice.community.bean.rep.PageResponse;
import com.seven.movie.community.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 4, 0})
final class CommunityItemView$showCheckAll$1 implements Runnable {
    final /* synthetic */ boolean $isLess;
    final /* synthetic */ EllipsizeTextView $tv_content;
    final /* synthetic */ CommunityItemView this$0;

    CommunityItemView$showCheckAll$1(CommunityItemView communityItemView, EllipsizeTextView ellipsizeTextView, boolean z) {
        this.this$0 = communityItemView;
        this.$tv_content = ellipsizeTextView;
        this.$isLess = z;
    }

    public final void run() {
        Layout layout = this.$tv_content.getLayout();
        if (layout != null) {
            TextView textView;
            int lineCount = layout.getLineCount();
            int i = 0;
            if (lineCount == 1) {
                PageResponse model = this.this$0.getModel();
                if (model != null) {
                    CommunityItemView communityItemView = this.this$0;
                    String postsLess = model.getPostsLess();
                    if (postsLess == null) {
                        postsLess = "";
                    }
                    communityItemView.initContentText(postsLess, (model != null ? Integer.valueOf(model.getTopNum()) : null).intValue() > 0, model.getLessFlag() == 0, true, model.isVideo());
                }
            }
            String str = "tv_community_text_all";
            if (lineCount > 0) {
                if (this.$tv_content.isMaxlines()) {
                    textView = (TextView) this.this$0._$_findCachedViewById(R.id.tv_community_text_all);
                    Intrinsics.checkNotNullExpressionValue(textView, str);
                    textView.setVisibility(0);
                } else if (layout.getEllipsisCount(lineCount - 1) > 0) {
                    textView = (TextView) this.this$0._$_findCachedViewById(R.id.tv_community_text_all);
                    Intrinsics.checkNotNullExpressionValue(textView, str);
                    textView.setVisibility(0);
                } else {
                    textView = (TextView) this.this$0._$_findCachedViewById(R.id.tv_community_text_all);
                    Intrinsics.checkNotNullExpressionValue(textView, str);
                    textView.setVisibility(8);
                    textView = (TextView) this.this$0._$_findCachedViewById(R.id.tv_community_text_all);
                    Intrinsics.checkNotNullExpressionValue(textView, str);
                    if (this.$isLess) {
                        i = 8;
                    }
                    textView.setVisibility(i);
                }
            }
            if (this.this$0.isDetail()) {
                textView = (TextView) this.this$0._$_findCachedViewById(R.id.tv_community_text_all);
                Intrinsics.checkNotNullExpressionValue(textView, str);
                textView.setVisibility(8);
            }
            if (this.this$0.isEdit()) {
                textView = (TextView) this.this$0._$_findCachedViewById(R.id.tv_community_text_all);
                Intrinsics.checkNotNullExpressionValue(textView, str);
                textView.setVisibility(8);
            }
        }
    }
}
