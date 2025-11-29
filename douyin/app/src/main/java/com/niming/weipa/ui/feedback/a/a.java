package com.niming.weipa.ui.feedback.a;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.niming.baseadapter.j;
import com.niming.weipa.model.ChatMessageBean;
import com.niming.weipa.ui.feedback.widget.BaseFeedbackChatItemView;
import com.niming.weipa.ui.feedback.widget.ChatReceiveImageItemView;
import com.niming.weipa.ui.feedback.widget.ChatReceiveItemView;
import com.niming.weipa.ui.feedback.widget.ChatSendImageItemView;
import com.niming.weipa.ui.feedback.widget.ChatSendItemView;

/* compiled from: ChatMessageAdapter.java */
/* loaded from: classes2.dex */
public class a extends com.niming.baseadapter.a<ChatMessageBean> {
    private static final int p0 = 916;
    private static final int q0 = 917;
    private static final int r0 = 918;
    private static final int s0 = 919;
    com.niming.weipa.ui.feedback.widget.a o0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ChatMessageAdapter.java */
    /* renamed from: com.niming.weipa.ui.feedback.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public class C0301a implements com.niming.weipa.ui.feedback.widget.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f8533a;

        C0301a(int i) {
            this.f8533a = i;
        }

        @Override // com.niming.weipa.ui.feedback.widget.a
        public void a(View view, String str, int i) {
            com.niming.weipa.ui.feedback.widget.a aVar = a.this.o0;
            if (aVar != null) {
                aVar.a(view, str, this.f8533a);
            }
        }
    }

    /* compiled from: ChatMessageAdapter.java */
    /* loaded from: classes2.dex */
    class b implements j<ChatMessageBean> {
        b() {
        }

        /* renamed from: a */
        public int getItemViewType(int i, ChatMessageBean chatMessageBean) {
            return chatMessageBean.getUser_code().equals(com.niming.weipa.utils.j.b().getCode()) ? "text".equals(chatMessageBean.getMsg_type()) ? a.p0 : a.r0 : "text".equals(chatMessageBean.getMsg_type()) ? a.q0 : a.s0;
        }

        @Override // com.niming.baseadapter.j
        public View getItemView(int i) {
            return null;
        }

        @Override // com.niming.baseadapter.j
        public int getViewTypeCount() {
            return 4;
        }
    }

    public a(Context context) {
        super(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(View view, int i, ChatMessageBean chatMessageBean) {
        ((BaseFeedbackChatItemView) view).setFeedbackChatItemListener(new C0301a(i));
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

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.baseadapter.p
    public View createItemView(Context context, int i, ViewGroup viewGroup) {
        if (i == p0) {
            return new ChatSendItemView(context);
        }
        if (i == q0) {
            return new ChatReceiveItemView(context);
        }
        if (i == r0) {
            return new ChatSendImageItemView(context);
        }
        if (i == s0) {
            return new ChatReceiveImageItemView(context);
        }
        return new View(context);
    }

    @Override // com.niming.baseadapter.p
    protected j<ChatMessageBean> offerMultiItemViewType() {
        return new b();
    }

    public void a(com.niming.weipa.ui.feedback.widget.a aVar) {
        this.o0 = aVar;
    }
}
