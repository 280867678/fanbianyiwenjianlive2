package p477jc.mall.p484b;

import android.view.View;
import android.widget.TextView;
import co.tinode.tindroid.C1528R;
import co.tinode.tinodesdk.p041db.StoredMessage;
import p477jc.imui.commons.models.IMessage;
import p477jc.imui.messages.BaseMessageViewHolder;
import p477jc.imui.messages.MessageListStyle;
import p477jc.imui.messages.MsgListAdapter;

/* renamed from: jc.mall.b.f */
/* loaded from: classes.dex */
public class C18976f<MESSAGE extends IMessage> extends BaseMessageViewHolder<MESSAGE> implements MsgListAdapter.DefaultMessageViewHolder {
    public TextView messageText;

    public C18976f(View view) {
        super(view);
    }

    public C18976f(View view, boolean z) {
        super(view);
        this.messageText = (TextView) view.findViewById(C1528R.C1531id.messageText);
    }

    @Override // p477jc.imui.messages.MsgListAdapter.DefaultMessageViewHolder
    public void applyStyle(MessageListStyle messageListStyle) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p477jc.imui.commons.ViewHolder
    public /* bridge */ /* synthetic */ void onBind(Object obj, int i) {
        onBind((C18976f<MESSAGE>) ((IMessage) obj), i);
    }

    public void onBind(MESSAGE message, int i) {
        if (((StoredMessage) message) != null) {
            this.messageText.setText("当前订单状态已变更");
        }
    }
}
