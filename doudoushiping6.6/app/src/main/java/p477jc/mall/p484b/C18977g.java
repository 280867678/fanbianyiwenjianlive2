package p477jc.mall.p484b;

import android.text.SpannableString;
import android.view.View;
import android.widget.TextView;
import co.tinode.tindroid.C1528R;
import co.tinode.tindroid.JCUIInterface;
import co.tinode.tindroid.JCUITemplateUtil;
import co.tinode.tinodesdk.p041db.StoredMessage;
import com.umeng.socialize.net.dplus.C16398a;
import p477jc.imui.commons.models.IMessage;
import p477jc.imui.messages.BaseMessageViewHolder;
import p477jc.imui.messages.MessageListStyle;
import p477jc.imui.messages.MsgListAdapter;

/* renamed from: jc.mall.b.g */
/* loaded from: classes.dex */
public class C18977g<MESSAGE extends IMessage> extends BaseMessageViewHolder<MESSAGE> implements MsgListAdapter.DefaultMessageViewHolder {
    public TextView messageText;

    public C18977g(View view) {
        super(view);
    }

    public C18977g(View view, boolean z) {
        super(view);
        this.messageText = (TextView) view.findViewById(C1528R.C1531id.messageText);
    }

    @Override // p477jc.imui.messages.MsgListAdapter.DefaultMessageViewHolder
    public void applyStyle(MessageListStyle messageListStyle) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p477jc.imui.commons.ViewHolder
    public /* bridge */ /* synthetic */ void onBind(Object obj, int i) {
        onBind((C18977g<MESSAGE>) ((IMessage) obj), i);
    }

    public void onBind(MESSAGE message, int i) {
        StoredMessage storedMessage = (StoredMessage) message;
        if (storedMessage != null) {
            String jsonString = storedMessage.getJsonString(C16398a.f51310e);
            String str = "当前支付方式：" + jsonString + "\n转账后请上传支付成功截图";
            SpannableString spannableString = new SpannableString(str);
            JCUIInterface.getInstance().richTextSub(spannableString, str, jsonString, JCUITemplateUtil.getInstance().getThemeColor());
            JCUIInterface.getInstance().richTextSub(spannableString, str, "转账后请上传支付成功截图", JCUITemplateUtil.getInstance().getThemeColor());
            this.messageText.setText(spannableString);
        }
    }
}
