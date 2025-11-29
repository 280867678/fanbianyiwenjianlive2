package p477jc.customer.p479a;

import android.view.View;
import android.widget.TextView;
import co.tinode.tinodesdk.p041db.StoredMessage;
import com.toad.jccustomer.C14030R;
import com.toad.jccustomer.view.MessageActivity;
import p477jc.imui.commons.models.IMessage;
import p477jc.imui.messages.BaseMessageViewHolder;
import p477jc.imui.messages.MessageListStyle;
import p477jc.imui.messages.MsgListAdapter;

/* renamed from: jc.customer.a.a */
/* loaded from: classes.dex */
public class C18817a<MESSAGE extends IMessage> extends BaseMessageViewHolder<MESSAGE> implements MsgListAdapter.DefaultMessageViewHolder {
    public TextView messageText;

    public C18817a(View view) {
        super(view);
    }

    public C18817a(View view, boolean z) {
        super(view);
        this.messageText = (TextView) view.findViewById(C14030R.C14033id.messageText);
    }

    @Override // p477jc.imui.messages.MsgListAdapter.DefaultMessageViewHolder
    public void applyStyle(MessageListStyle messageListStyle) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p477jc.imui.commons.ViewHolder
    public /* bridge */ /* synthetic */ void onBind(Object obj, int i) {
        onBind((C18817a<MESSAGE>) ((IMessage) obj), i);
    }

    public void onBind(MESSAGE message, int i) {
        MessageActivity messageActivity;
        TextView textView;
        CharSequence charSequence;
        StoredMessage storedMessage = (StoredMessage) message;
        if (storedMessage != null && (messageActivity = MessageActivity.f48816C) != null && !messageActivity.isDestroyed() && !MessageActivity.f48816C.isFinishing() && MessageActivity.f48816C.f48836s != null) {
            if (storedMessage.getSpannableString() != null) {
                textView = this.messageText;
                charSequence = storedMessage.getSpannableString();
            } else {
                textView = this.messageText;
                charSequence = storedMessage.getText();
            }
            textView.setText(charSequence);
        }
    }
}
