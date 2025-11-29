package com.tencent.qcloud.tim.uikit.modules.chat;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import com.tencent.imsdk.TIMConversationType;
import com.tencent.qcloud.tim.uikit.C4267R;
import com.tencent.qcloud.tim.uikit.base.ITitleBarLayout;
import com.tencent.qcloud.tim.uikit.base.IUIKitCallBack;
import com.tencent.qcloud.tim.uikit.modules.chat.GroupChatManagerKit;
import com.tencent.qcloud.tim.uikit.modules.chat.base.AbsChatLayout;
import com.tencent.qcloud.tim.uikit.modules.chat.base.ChatInfo;
import com.tencent.qcloud.tim.uikit.modules.chat.base.ChatManagerKit;
import com.tencent.qcloud.tim.uikit.modules.chat.interfaces.ISend;
import com.tencent.qcloud.tim.uikit.modules.chat.interfaces.OnSend;
import com.tencent.qcloud.tim.uikit.modules.group.info.GroupInfo;
import com.tencent.qcloud.tim.uikit.modules.message.MessageInfo;
import com.tencent.qcloud.tim.uikit.utils.ToastUtil;
import java.util.List;

/* loaded from: classes.dex */
public class ChatLayout extends AbsChatLayout implements GroupChatManagerKit.GroupNotifyHandler {
    private ISend canSend;
    private boolean isGroup = false;
    private C2CChatManagerKit mC2CChatManager;
    private GroupChatManagerKit mGroupChatManager;
    private GroupInfo mGroupInfo;

    public ChatLayout(Context context) {
        super(context);
    }

    public ChatLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public ChatLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // com.tencent.qcloud.tim.uikit.modules.chat.base.ChatLayoutUI, com.tencent.qcloud.tim.uikit.modules.chat.interfaces.IChatLayout
    public void setChatInfo(ChatInfo chatInfo) {
        super.setChatInfo(chatInfo);
        if (chatInfo != null) {
            if (chatInfo.getType() == TIMConversationType.C2C) {
                this.isGroup = false;
            } else {
                this.isGroup = true;
            }
            if (this.isGroup) {
                this.mGroupChatManager = GroupChatManagerKit.getInstance();
                this.mGroupChatManager.setGroupHandler(this);
                GroupInfo groupInfo = new GroupInfo();
                groupInfo.setId(chatInfo.getId());
                groupInfo.setChatName(chatInfo.getChatName());
                this.mGroupChatManager.setCurrentChatInfo(groupInfo);
                this.mGroupInfo = groupInfo;
                loadChatMessages(null);
                loadApplyList();
                return;
            }
            this.mC2CChatManager = C2CChatManagerKit.getInstance();
            this.mC2CChatManager.setCurrentChatInfo(chatInfo);
            loadChatMessages(null);
            this.mC2CChatManager.setOnOpenKF(new ChatManagerKit.OnOpenKF() { // from class: com.tencent.qcloud.tim.uikit.modules.chat.ChatLayout.1
                @Override // com.tencent.qcloud.tim.uikit.modules.chat.base.ChatManagerKit.OnOpenKF
                public void onOpen(boolean z) {
                    ChatLayout.this.openKefu(z);
                }
            });
        }
    }

    @Override // com.tencent.qcloud.tim.uikit.modules.chat.base.AbsChatLayout
    public ChatManagerKit getChatManager() {
        if (this.isGroup) {
            return this.mGroupChatManager;
        }
        return this.mC2CChatManager;
    }

    private void loadApplyList() {
        this.mGroupChatManager.getProvider().loadGroupApplies(new IUIKitCallBack() { // from class: com.tencent.qcloud.tim.uikit.modules.chat.ChatLayout.2
            @Override // com.tencent.qcloud.tim.uikit.base.IUIKitCallBack
            public void onSuccess(Object obj) {
                List list = (List) obj;
                if (list != null && list.size() > 0) {
                    ChatLayout.this.mGroupApplyLayout.getContent().setText(ChatLayout.this.getContext().getString(C4267R.string.group_apply_tips, Integer.valueOf(list.size())));
                    ChatLayout.this.mGroupApplyLayout.setVisibility(0);
                }
            }

            @Override // com.tencent.qcloud.tim.uikit.base.IUIKitCallBack
            public void onError(String str, int i, String str2) {
                ToastUtil.toastLongMessage("loadApplyList onError: " + str2);
            }
        });
    }

    @Override // com.tencent.qcloud.tim.uikit.modules.chat.GroupChatManagerKit.GroupNotifyHandler
    public void onGroupForceExit() {
        if (getContext() instanceof Activity) {
            ((Activity) getContext()).finish();
        }
    }

    @Override // com.tencent.qcloud.tim.uikit.modules.chat.GroupChatManagerKit.GroupNotifyHandler
    public void onGroupNameChanged(String str) {
        getTitleBar().setTitle(str, ITitleBarLayout.POSITION.MIDDLE);
    }

    @Override // com.tencent.qcloud.tim.uikit.modules.chat.GroupChatManagerKit.GroupNotifyHandler
    public void onApplied(int i) {
        if (i == 0) {
            this.mGroupApplyLayout.setVisibility(8);
            return;
        }
        this.mGroupApplyLayout.getContent().setText(getContext().getString(C4267R.string.group_apply_tips, Integer.valueOf(i)));
        this.mGroupApplyLayout.setVisibility(0);
    }

    @Override // com.tencent.qcloud.tim.uikit.modules.chat.base.AbsChatLayout, com.tencent.qcloud.tim.uikit.modules.chat.base.ChatLayoutUI, com.tencent.qcloud.tim.uikit.modules.chat.interfaces.IChatLayout
    public void sendMessage(final MessageInfo messageInfo, final boolean z) {
        if (this.canSend == null) {
            return;
        }
        if (z || 128 == messageInfo.getMsgType()) {
            super.sendMessage(messageInfo, z);
        } else {
            this.canSend.send(new OnSend() { // from class: com.tencent.qcloud.tim.uikit.modules.chat.ChatLayout.3
                @Override // com.tencent.qcloud.tim.uikit.modules.chat.interfaces.OnSend
                public void canSend(boolean z2) {
                    ChatLayout.super.sendMessage(messageInfo, z);
                }
            });
        }
    }

    public boolean isGroup() {
        return this.isGroup;
    }

    public final void setCanSend(ISend iSend) {
        this.canSend = iSend;
    }
}
