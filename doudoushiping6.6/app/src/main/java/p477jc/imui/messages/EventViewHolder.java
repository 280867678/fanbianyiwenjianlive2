package p477jc.imui.messages;

import android.view.View;
import co.tinode.tinodesdk.C1908R;
import co.tinode.tinodesdk.p041db.StoredMessage;
import p477jc.imui.commons.models.IMessage;
import p477jc.imui.messages.MsgListAdapter;
import p477jc.imui.view.RoundDateTextView;

/* renamed from: jc.imui.messages.EventViewHolder */
/* loaded from: classes.dex */
public class EventViewHolder<MESSAGE extends IMessage> extends BaseMessageViewHolder<MESSAGE> implements MsgListAdapter.DefaultMessageViewHolder {
    private View ll_view;
    private RoundDateTextView mEvent;

    @Override // p477jc.imui.messages.MsgListAdapter.DefaultMessageViewHolder
    public void applyStyle(MessageListStyle messageListStyle) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p477jc.imui.commons.ViewHolder
    public /* bridge */ /* synthetic */ void onBind(Object obj, int i) {
        onBind((EventViewHolder<MESSAGE>) ((IMessage) obj), i);
    }

    public EventViewHolder(View view, boolean z) {
        super(view);
        this.mEvent = (RoundDateTextView) view.findViewById(C1908R.C1911id.aurora_tv_msgitem_event);
        this.ll_view = view.findViewById(C1908R.C1911id.ll_view);
    }

    public void onBind(MESSAGE message, int i) {
        StoredMessage storedMessage = (StoredMessage) message;
        if (storedMessage.getSpannableString() != null) {
            this.mEvent.setText(storedMessage.getSpannableString());
        } else {
            this.mEvent.setText(message.getText());
        }
        if (i == 0) {
            this.ll_view.setVisibility(0);
        } else {
            this.ll_view.setVisibility(8);
        }
    }
}
