package com.seven.movie.player.mvp.ui.widget.player;

import android.os.Bundle;
import android.view.View;
import android.view.View.OnClickListener;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Utils;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 4, 0})
final class UpPlayerVideoView$showUserLoadingDialog$2 implements OnClickListener {
    final /* synthetic */ UpPlayerVideoView this$0;

    UpPlayerVideoView$showUserLoadingDialog$2(UpPlayerVideoView upPlayerVideoView) {
        this.this$0 = upPlayerVideoView;
    }

    public final void onClick(View view) {
        this.this$0.getBackButton().callOnClick();
        this.this$0.getBackButton().postDelayed(new Runnable() {
            public final void run() {
                Bundle bundle = new Bundle();
                bundle.putInt("type", 1);
                Utils.navigation(UpPlayerVideoView.access$getMContext$p(this.this$0), RouterHub.USER_NEW_LOGIN_ACTIVITY, bundle);
            }
        }, 400);
    }
}
