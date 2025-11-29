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

/* renamed from: jc.mall.b.a */
/* loaded from: classes.dex */
public class C18971a<MESSAGE extends IMessage> extends BaseMessageViewHolder<MESSAGE> implements MsgListAdapter.DefaultMessageViewHolder {
    public TextView messageText;

    public C18971a(View view) {
        super(view);
    }

    public C18971a(View view, boolean z) {
        super(view);
        this.messageText = (TextView) view.findViewById(C1528R.C1531id.messageText);
    }

    @Override // p477jc.imui.messages.MsgListAdapter.DefaultMessageViewHolder
    public void applyStyle(MessageListStyle messageListStyle) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p477jc.imui.commons.ViewHolder
    public /* bridge */ /* synthetic */ void onBind(Object obj, int i) {
        onBind((C18971a<MESSAGE>) ((IMessage) obj), i);
    }

    public void onBind(MESSAGE message, int i) {
        StoredMessage storedMessage = (StoredMessage) message;
        if (storedMessage != null) {
            String jsonString = storedMessage.getJsonString(C16398a.f51310e);
            String jsonString2 = storedMessage.getJsonString("reason");
            String str = " 代理已对此订单进行  " + jsonString + "；\n原因：" + jsonString2 + " 请知悉";
            SpannableString spannableString = new SpannableString(str);
            JCUIInterface.getInstance().richTextSub(spannableString, str, jsonString, JCUITemplateUtil.getInstance().getThemeColor());
            JCUIInterface.getInstance().richTextSub(spannableString, str, jsonString2, JCUITemplateUtil.getInstance().getThemeColor());
            this.messageText.setText(spannableString);
        }
    }
}
