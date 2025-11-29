package com.tencent.qcloud.tim.uikit.modules.conversation.holder;

import android.support.p036v7.widget.RecyclerView;
import android.view.View;
import com.tencent.qcloud.tim.uikit.modules.conversation.ConversationListAdapter;
import com.tencent.qcloud.tim.uikit.modules.conversation.base.ConversationInfo;

/* loaded from: classes.dex */
public abstract class ConversationBaseHolder extends RecyclerView.AbstractC0681x {
    protected ConversationListAdapter mAdapter;
    protected View rootView;

    public abstract void layoutViews(ConversationInfo conversationInfo, int i);

    public ConversationBaseHolder(View view) {
        super(view);
        this.rootView = view;
    }

    public void setAdapter(RecyclerView.AbstractC0647a aVar) {
        this.mAdapter = (ConversationListAdapter) aVar;
    }
}
