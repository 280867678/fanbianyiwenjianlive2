package com.seven.movie.common.utils;

import android.app.Activity;
import android.content.Context;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.commonservice.lvideo.service.OnConfirm;

class ChatUitls$1 implements OnConfirm {
    final /* synthetic */ Activity val$context;

    ChatUitls$1(Activity activity) {
        this.val$context = activity;
    }

    public void onConfirm() {
        Context context = this.val$context;
        OtherAppLinkUtils.openURL(context, context, ChannelInfoMgr.getDownPotatoAndroid());
    }
}
