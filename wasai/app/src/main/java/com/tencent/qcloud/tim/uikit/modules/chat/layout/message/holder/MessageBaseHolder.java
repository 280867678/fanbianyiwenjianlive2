package com.tencent.qcloud.tim.uikit.modules.chat.layout.message.holder;

import android.support.p036v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.qcloud.tim.uikit.C4267R;
import com.tencent.qcloud.tim.uikit.TUIKit;
import com.tencent.qcloud.tim.uikit.modules.chat.layout.message.MessageLayout;
import com.tencent.qcloud.tim.uikit.modules.chat.layout.message.MessageLayoutUI;
import com.tencent.qcloud.tim.uikit.modules.chat.layout.message.MessageListAdapter;
import com.tencent.qcloud.tim.uikit.modules.message.MessageInfo;

/* loaded from: classes.dex */
public abstract class MessageBaseHolder extends RecyclerView.AbstractC0681x {
    public MessageListAdapter mAdapter;
    protected MessageLayout.OnItemClickListener onItemClickListener;
    public MessageLayoutUI.Properties properties = MessageLayoutUI.Properties.getInstance();
    protected View rootView;

    public abstract void layoutViews(MessageInfo messageInfo, int i);

    public MessageBaseHolder(View view) {
        super(view);
        this.rootView = view;
    }

    public void setAdapter(RecyclerView.AbstractC0647a aVar) {
        this.mAdapter = (MessageListAdapter) aVar;
    }

    public void setOnItemClickListener(MessageLayout.OnItemClickListener onItemClickListener) {
        this.onItemClickListener = onItemClickListener;
    }

    /* loaded from: classes.dex */
    public static class Factory {
        public static RecyclerView.AbstractC0681x getInstance(ViewGroup viewGroup, RecyclerView.AbstractC0647a aVar, int i) {
            MessageEmptyHolder messageEmptyHolder;
            LayoutInflater from = LayoutInflater.from(TUIKit.getAppContext());
            if (i == -99) {
                return new MessageHeaderHolder(from.inflate(C4267R.C4270layout.message_adapter_content_header, viewGroup, false));
            }
            if (i >= 256) {
                new MessageTipsHolder(from.inflate(C4267R.C4270layout.message_adapter_item_empty, viewGroup, false));
            }
            View inflate = from.inflate(C4267R.C4270layout.message_adapter_item_content, viewGroup, false);
            if (i != 0) {
                if (i != 32) {
                    if (i == 48) {
                        messageEmptyHolder = new MessageAudioHolder(inflate);
                    } else if (i != 64) {
                        if (i != 80) {
                            if (i != 112) {
                                switch (i) {
                                    case 128:
                                        messageEmptyHolder = new MessageCustomHolder(inflate);
                                        break;
                                    case 129:
                                        messageEmptyHolder = new MessageCustomGiftHolder(inflate, true);
                                        break;
                                    case 130:
                                        messageEmptyHolder = new MessageCustomGiftHolder(inflate, false);
                                        break;
                                    case MessageInfo.MSG_TYPE_CUSTOM_CALL /* 131 */:
                                        messageEmptyHolder = new MessageCustomCallHolder(inflate);
                                        break;
                                    case MessageInfo.MSG_TYPE_CUSTOM_ANCHOR_CALL /* 132 */:
                                        messageEmptyHolder = new MessageCustomCallbackHolder(inflate);
                                        break;
                                    default:
                                        messageEmptyHolder = new MessageCustomHolder(inflate);
                                        break;
                                }
                            }
                        } else {
                            messageEmptyHolder = new MessageFileHolder(inflate);
                        }
                    }
                }
                messageEmptyHolder = new MessageImageHolder(inflate);
            } else {
                messageEmptyHolder = new MessageTextHolder(inflate);
            }
            messageEmptyHolder.setAdapter(aVar);
            return messageEmptyHolder;
        }
    }
}
