package com.toad.jcchat.holder;

import android.view.View;
import co.tinode.tinodesdk.C1908R;
import co.tinode.tinodesdk.p041db.StoredMessage;
import p477jc.imui.commons.models.IMessage;
import p477jc.imui.messages.BaseMessageViewHolder;
import p477jc.imui.messages.MessageListStyle;
import p477jc.imui.messages.MsgListAdapter;
import p477jc.imui.view.RoundDateTextView;

/* renamed from: com.toad.jcchat.holder.a */
/* loaded from: classes5.dex */
public class C13650a<MESSAGE extends IMessage> extends BaseMessageViewHolder<MESSAGE> implements MsgListAdapter.DefaultMessageViewHolder {

    /* renamed from: a */
    private RoundDateTextView f47507a;

    /* renamed from: b */
    private View f47508b;

    public C13650a(View view, boolean z) {
        super(view);
        this.f47507a = (RoundDateTextView) view.findViewById(C1908R.C1911id.aurora_tv_msgitem_event);
        this.f47508b = view.findViewById(C1908R.C1911id.ll_view);
    }

    /* renamed from: a */
    public void onBind(MESSAGE message, int i) {
        StoredMessage storedMessage = (StoredMessage) message;
        if (storedMessage.getSpannableString() != null) {
            this.f47507a.setText(storedMessage.getSpannableString());
        } else {
            this.f47507a.setText(message.getText());
        }
        this.f47508b.setVisibility(8);
    }

    @Override // p477jc.imui.messages.MsgListAdapter.DefaultMessageViewHolder
    public void applyStyle(MessageListStyle messageListStyle) {
    }
}
