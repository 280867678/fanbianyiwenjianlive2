package p477jc.mall.p484b;

import android.view.View;
import android.widget.FrameLayout;
import co.tinode.tindroid.C1528R;
import co.tinode.tinodesdk.p041db.StoredMessage;
import p477jc.imui.commons.models.IMessage;
import p477jc.imui.messages.BaseMessageViewHolder;
import p477jc.imui.messages.MessageListStyle;
import p477jc.imui.messages.MsgListAdapter;

/* renamed from: jc.mall.b.c */
/* loaded from: classes.dex */
public class C18973c<MESSAGE extends IMessage> extends BaseMessageViewHolder<MESSAGE> implements MsgListAdapter.DefaultMessageViewHolder {
    public FrameLayout ui_message_hide;

    public C18973c(View view) {
        super(view);
    }

    public C18973c(View view, boolean z) {
        super(view);
        this.ui_message_hide = (FrameLayout) view.findViewById(C1528R.C1531id.container);
    }

    @Override // p477jc.imui.messages.MsgListAdapter.DefaultMessageViewHolder
    public void applyStyle(MessageListStyle messageListStyle) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p477jc.imui.commons.ViewHolder
    public /* bridge */ /* synthetic */ void onBind(Object obj, int i) {
        onBind((C18973c<MESSAGE>) ((IMessage) obj), i);
    }

    public void onBind(MESSAGE message, int i) {
        if (((StoredMessage) message) == null) {
        }
    }
}
