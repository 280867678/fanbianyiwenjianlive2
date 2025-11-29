package com.toad.jcchat.holder;

import android.view.View;
import android.widget.TextView;
import co.tinode.tinodesdk.media.SpanFormatter;
import co.tinode.tinodesdk.model.Drafty;
import co.tinode.tinodesdk.p041db.StoredMessage;
import com.toad.jcchat.C13465R;
import p477jc.imui.commons.models.IMessage;
import p477jc.imui.messages.BaseMessageViewHolder;
import p477jc.imui.messages.MessageListStyle;
import p477jc.imui.messages.MsgListAdapter;

/* renamed from: com.toad.jcchat.holder.b */
/* loaded from: classes5.dex */
public class C13651b<MESSAGE extends IMessage> extends BaseMessageViewHolder<MESSAGE> implements MsgListAdapter.DefaultMessageViewHolder {

    /* renamed from: a */
    TextView f47509a;

    /* renamed from: b */
    TextView f47510b;

    public C13651b(View view) {
        super(view);
    }

    public C13651b(View view, boolean z) {
        super(view);
        this.f47509a = (TextView) view.findViewById(C13465R.C13468id.tv_nickname);
        this.f47510b = (TextView) view.findViewById(C13465R.C13468id.tv_message);
    }

    /* renamed from: a */
    public void onBind(MESSAGE message, int i) {
        TextView textView;
        String str;
        StoredMessage storedMessage = (StoredMessage) message;
        if (storedMessage != null) {
            Drafty drafty = storedMessage.content;
            if (drafty == null || drafty.getSender() == null) {
                textView = this.f47509a;
                str = "游客";
            } else {
                textView = this.f47509a;
                str = "" + storedMessage.content.getSender().getFn();
            }
            textView.setText(str);
            if (SpanFormatter.isText(storedMessage.content)) {
                this.f47510b.setText(SpanFormatter.toSpanned(this.f47509a, storedMessage.content, null));
            } else {
                this.f47510b.setText("[图片]");
            }
        }
    }

    @Override // p477jc.imui.messages.MsgListAdapter.DefaultMessageViewHolder
    public void applyStyle(MessageListStyle messageListStyle) {
    }
}
