package com.niming.weipa.p298ui.feedback.p303a;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.niming.baseadapter.BaseAdapter;
import com.niming.baseadapter.IMulItemViewType;
import com.niming.weipa.model.ChatMessageBean;
import com.niming.weipa.p298ui.feedback.widget.BaseFeedbackChatItemView;
import com.niming.weipa.p298ui.feedback.widget.ChatReceiveImageItemView;
import com.niming.weipa.p298ui.feedback.widget.ChatReceiveItemView;
import com.niming.weipa.p298ui.feedback.widget.ChatSendImageItemView;
import com.niming.weipa.p298ui.feedback.widget.ChatSendItemView;
import com.niming.weipa.p298ui.feedback.widget.FeedbackChatItemListener;
import com.niming.weipa.utils.CommonExt;

/* renamed from: com.niming.weipa.ui.feedback.a.a */
/* loaded from: classes2.dex */
public class ChatMessageAdapter extends BaseAdapter<ChatMessageBean> {

    /* renamed from: b */
    private static final int f29686b = 916;

    /* renamed from: c */
    private static final int f29687c = 917;

    /* renamed from: d */
    private static final int f29688d = 918;

    /* renamed from: e */
    private static final int f29689e = 919;

    /* renamed from: a */
    FeedbackChatItemListener f29690a;

    public ChatMessageAdapter(Context context) {
        super(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.baseadapter.RecyclerSupportAdapter
    public View createItemView(Context context, int i, ViewGroup viewGroup) {
        if (i == f29686b) {
            return new ChatSendItemView(context);
        }
        if (i == f29687c) {
            return new ChatReceiveItemView(context);
        }
        if (i == f29688d) {
            return new ChatSendImageItemView(context);
        }
        if (i == f29689e) {
            return new ChatReceiveImageItemView(context);
        }
        return new View(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(View view, final int i, ChatMessageBean chatMessageBean) {
        ((BaseFeedbackChatItemView) view).setFeedbackChatItemListener(new FeedbackChatItemListener() { // from class: com.niming.weipa.ui.feedback.a.a.1
            @Override // com.niming.weipa.p298ui.feedback.widget.FeedbackChatItemListener
            /* renamed from: a */
            public void mo10696a(View view2, String str, int i2) {
                if (ChatMessageAdapter.this.f29690a != null) {
                    ChatMessageAdapter.this.f29690a.mo10696a(view2, str, i);
                }
            }
        });
        if (view instanceof ChatSendItemView) {
            ((ChatSendItemView) view).setData(chatMessageBean);
        } else if (view instanceof ChatReceiveItemView) {
            ((ChatReceiveItemView) view).setData(chatMessageBean);
        } else if (view instanceof ChatSendImageItemView) {
            ((ChatSendImageItemView) view).setData(chatMessageBean);
        } else if (view instanceof ChatReceiveImageItemView) {
            ((ChatReceiveImageItemView) view).setData(chatMessageBean);
        }
    }

    /* renamed from: a */
    public void m10731a(FeedbackChatItemListener aVar) {
        this.f29690a = aVar;
    }

    @Override // com.niming.baseadapter.RecyclerSupportAdapter
    protected IMulItemViewType<ChatMessageBean> offerMultiItemViewType() {
        return new IMulItemViewType<ChatMessageBean>() { // from class: com.niming.weipa.ui.feedback.a.a.2
            @Override // com.niming.baseadapter.IMulItemViewType
            public View getItemView(int i) {
                return null;
            }

            @Override // com.niming.baseadapter.IMulItemViewType
            public int getViewTypeCount() {
                return 4;
            }

            /* renamed from: a */
            public int getItemViewType(int i, ChatMessageBean chatMessageBean) {
                return chatMessageBean.getUser_code().equals(CommonExt.m6550a().getCode()) ? "text".equals(chatMessageBean.getMsg_type()) ? ChatMessageAdapter.f29686b : ChatMessageAdapter.f29688d : "text".equals(chatMessageBean.getMsg_type()) ? ChatMessageAdapter.f29687c : ChatMessageAdapter.f29689e;
            }
        };
    }
}
