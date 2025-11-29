package p477jc.mall.p484b;

import android.view.View;
import co.tinode.tinodesdk.C1908R;
import co.tinode.tinodesdk.p041db.StoredMessage;
import p477jc.imui.commons.models.IMessage;
import p477jc.imui.messages.BaseMessageViewHolder;
import p477jc.imui.messages.MessageListStyle;
import p477jc.imui.messages.MsgListAdapter;
import p477jc.imui.view.RoundDateTextView;

/* renamed from: jc.mall.b.b */
/* loaded from: classes.dex */
public class C18972b<MESSAGE extends IMessage> extends BaseMessageViewHolder<MESSAGE> implements MsgListAdapter.DefaultMessageViewHolder {
    public View ll_view;
    public RoundDateTextView mEvent;

    public C18972b(View view, boolean z) {
        super(view);
        this.mEvent = (RoundDateTextView) view.findViewById(C1908R.C1911id.aurora_tv_msgitem_event);
        this.ll_view = view.findViewById(C1908R.C1911id.ll_view);
    }

    @Override // p477jc.imui.messages.MsgListAdapter.DefaultMessageViewHolder
    public void applyStyle(MessageListStyle messageListStyle) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p477jc.imui.commons.ViewHolder
    public /* bridge */ /* synthetic */ void onBind(Object obj, int i) {
        onBind((C18972b<MESSAGE>) ((IMessage) obj), i);
    }

    public void onBind(MESSAGE message, int i) {
        StoredMessage storedMessage = (StoredMessage) message;
        if (storedMessage.getSpannableString() != null) {
            this.mEvent.setText(storedMessage.getSpannableString());
        } else {
            this.mEvent.setText(message.getText());
        }
        this.ll_view.setVisibility(8);
    }
}
