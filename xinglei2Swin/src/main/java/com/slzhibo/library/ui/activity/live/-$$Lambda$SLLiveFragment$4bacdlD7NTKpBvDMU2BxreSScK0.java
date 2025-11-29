package com.slzhibo.library.ui.activity.live;

import com.slzhibo.library.model.SocketMessageEvent.ResultData;
import com.slzhibo.library.utils.TranslationUtils.OnTransListener;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$SLLiveFragment$4bacdlD7NTKpBvDMU2BxreSScK0 implements OnTransListener {
    private final /* synthetic */ SLLiveFragment f$0;
    private final /* synthetic */ ResultData f$1;

    public /* synthetic */ -$$Lambda$SLLiveFragment$4bacdlD7NTKpBvDMU2BxreSScK0(SLLiveFragment sLLiveFragment, ResultData resultData) {
        this.f$0 = sLLiveFragment;
        this.f$1 = resultData;
    }

    public final void onSuc(String str) {
        this.f$0.lambda$dealChatMsgFromSocket$44$SLLiveFragment(this.f$1, str);
    }
}
