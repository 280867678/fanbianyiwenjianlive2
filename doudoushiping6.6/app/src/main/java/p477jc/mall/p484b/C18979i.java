package p477jc.mall.p484b;

import android.graphics.Color;
import android.text.SpannableString;
import android.view.View;
import android.widget.TextView;
import co.tinode.tindroid.C1528R;
import co.tinode.tindroid.JCUIInterface;
import co.tinode.tinodesdk.p041db.StoredMessage;
import p477jc.imui.commons.models.IMessage;
import p477jc.imui.messages.BaseMessageViewHolder;
import p477jc.imui.messages.MessageListStyle;
import p477jc.imui.messages.MsgListAdapter;

/* renamed from: jc.mall.b.i */
/* loaded from: classes.dex */
public class C18979i<MESSAGE extends IMessage> extends BaseMessageViewHolder<MESSAGE> implements MsgListAdapter.DefaultMessageViewHolder {
    public TextView messageText;

    public C18979i(View view) {
        super(view);
    }

    public C18979i(View view, boolean z) {
        super(view);
        this.messageText = (TextView) view.findViewById(C1528R.C1531id.messageText);
    }

    @Override // p477jc.imui.messages.MsgListAdapter.DefaultMessageViewHolder
    public void applyStyle(MessageListStyle messageListStyle) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p477jc.imui.commons.ViewHolder
    public /* bridge */ /* synthetic */ void onBind(Object obj, int i) {
        onBind((C18979i<MESSAGE>) ((IMessage) obj), i);
    }

    public void onBind(MESSAGE message, int i) {
        if (((StoredMessage) message) != null) {
            SpannableString spannableString = new SpannableString("审核成功！已为您完成充值，请去您的账户查收");
            JCUIInterface.getInstance().richTextSub(spannableString, "审核成功！已为您完成充值，请去您的账户查收", "审核成功", Color.parseColor("#22BB43"));
            this.messageText.setText(spannableString);
        }
    }
}
