package com.seven.movie.commonres.widget;

import com.seven.movie.commonservice.dialog.service.OnSelect;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "", "select"}, k = 3, mv = {1, 4, 0})
final class SelectPicOrVideoView$showPostFileType$1 implements OnSelect {
    final /* synthetic */ SelectPicOrVideoView this$0;

    SelectPicOrVideoView$showPostFileType$1(SelectPicOrVideoView selectPicOrVideoView) {
        this.this$0 = selectPicOrVideoView;
    }

    public final void select(int i) {
        i = i == 0 ? 1 : 2;
        SelectPicOrVideoView selectPicOrVideoView = this.this$0;
        selectPicOrVideoView.showPostFileView(selectPicOrVideoView.getPhoneMedia(), i);
    }
}
