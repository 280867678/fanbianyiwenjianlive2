package com.seven.movie.dialog.view;

import com.seven.movie.commonres.widget.SwitchButton;
import com.seven.movie.commonres.widget.SwitchButton.OnCheckedChangeListener;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "view", "Lcom/seven/movie/commonres/widget/SwitchButton;", "kotlin.jvm.PlatformType", "isChecked", "", "onCheckedChanged"}, k = 3, mv = {1, 4, 0})
final class ChatMorePopView$init$2 implements OnCheckedChangeListener {
    final /* synthetic */ ChatMorePopView this$0;

    ChatMorePopView$init$2(ChatMorePopView chatMorePopView) {
        this.this$0 = chatMorePopView;
    }

    public final void onCheckedChanged(SwitchButton switchButton, boolean z) {
        this.this$0.setBlackoutChange(z);
    }
}
