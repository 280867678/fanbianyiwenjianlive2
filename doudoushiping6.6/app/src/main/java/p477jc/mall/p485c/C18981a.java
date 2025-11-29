package p477jc.mall.p485c;

import android.graphics.Color;
import android.text.SpannableString;
import android.view.View;
import android.widget.TextView;
import co.tinode.tindroid.C1528R;
import co.tinode.tindroid.JCUIInterface;
import co.tinode.tinodesdk.basic.roundedimageview.RoundedImageView;
import co.tinode.tinodesdk.p041db.StoredMessage;
import p477jc.imui.commons.models.IMessage;
import p477jc.imui.messages.BaseMessageViewHolder;
import p477jc.imui.messages.MessageListStyle;
import p477jc.imui.messages.MsgListAdapter;

/* renamed from: jc.mall.c.a */
/* loaded from: classes.dex */
public class C18981a<MESSAGE extends IMessage> extends BaseMessageViewHolder<MESSAGE> implements MsgListAdapter.DefaultMessageViewHolder {
    public RoundedImageView avatar;
    public TextView messageText;

    public C18981a(View view) {
        super(view);
    }

    public C18981a(View view, boolean z) {
        super(view);
        this.messageText = (TextView) view.findViewById(C1528R.C1531id.messageText);
        this.avatar = (RoundedImageView) view.findViewById(C1528R.C1531id.avatar);
    }

    @Override // p477jc.imui.messages.MsgListAdapter.DefaultMessageViewHolder
    public void applyStyle(MessageListStyle messageListStyle) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p477jc.imui.commons.ViewHolder
    public /* bridge */ /* synthetic */ void onBind(Object obj, int i) {
        onBind((C18981a<MESSAGE>) ((IMessage) obj), i);
    }

    public void onBind(MESSAGE message, int i) {
        StoredMessage storedMessage;
        if (((StoredMessage) message) != null) {
            String str = JCUIInterface.formatDate(storedMessage.f3987ts, "yyyy-MM-dd HH:mm:ss") + " 充值成功";
            SpannableString spannableString = new SpannableString(str);
            JCUIInterface.getInstance().richTextSub(spannableString, str, "充值成功", Color.parseColor("#22BB43"));
            this.messageText.setText(spannableString);
        }
    }
}
