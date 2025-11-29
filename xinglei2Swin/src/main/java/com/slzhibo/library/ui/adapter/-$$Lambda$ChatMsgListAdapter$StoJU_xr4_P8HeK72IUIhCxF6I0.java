package com.slzhibo.library.ui.adapter;

import android.view.View;
import android.view.View.OnClickListener;
import com.slzhibo.library.model.ChatEntity;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$ChatMsgListAdapter$StoJU_xr4_P8HeK72IUIhCxF6I0 implements OnClickListener {
    private final /* synthetic */ ChatMsgListAdapter f$0;
    private final /* synthetic */ ChatEntity f$1;

    public /* synthetic */ -$$Lambda$ChatMsgListAdapter$StoJU_xr4_P8HeK72IUIhCxF6I0(ChatMsgListAdapter chatMsgListAdapter, ChatEntity chatEntity) {
        this.f$0 = chatMsgListAdapter;
        this.f$1 = chatEntity;
    }

    public final void onClick(View view) {
        this.f$0.lambda$convert$0$ChatMsgListAdapter(this.f$1, view);
    }
}
