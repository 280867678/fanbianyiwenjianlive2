package com.tencent.qcloud.tim.uikit.modules.conversation.interfaces;

import android.support.p036v7.widget.RecyclerView;
import com.tencent.qcloud.tim.uikit.modules.conversation.base.ConversationInfo;

/* loaded from: classes.dex */
public abstract class IConversationAdapter extends RecyclerView.AbstractC0647a {
    public abstract ConversationInfo getItem(int i);

    public abstract void setDataProvider(IConversationProvider iConversationProvider);
}
