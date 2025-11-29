package p477jc.mall.p484b;

import android.graphics.Color;
import android.text.SpannableString;
import android.view.View;
import android.widget.TextView;
import co.tinode.tindroid.C1528R;
import co.tinode.tindroid.JCUIInterface;
import co.tinode.tindroid.JCUITemplateUtil;
import co.tinode.tinodesdk.JCCoreHttpInterface;
import co.tinode.tinodesdk.p041db.StoredMessage;
import com.umeng.socialize.net.dplus.C16398a;
import p477jc.imui.commons.models.IMessage;
import p477jc.imui.messages.BaseMessageViewHolder;
import p477jc.imui.messages.MessageListStyle;
import p477jc.imui.messages.MsgListAdapter;

/* renamed from: jc.mall.b.e */
/* loaded from: classes.dex */
public class C18975e<MESSAGE extends IMessage> extends BaseMessageViewHolder<MESSAGE> implements MsgListAdapter.DefaultMessageViewHolder {
    public TextView messageText;

    public C18975e(View view) {
        super(view);
    }

    public C18975e(View view, boolean z) {
        super(view);
        this.messageText = (TextView) view.findViewById(C1528R.C1531id.messageText);
    }

    @Override // p477jc.imui.messages.MsgListAdapter.DefaultMessageViewHolder
    public void applyStyle(MessageListStyle messageListStyle) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p477jc.imui.commons.ViewHolder
    public /* bridge */ /* synthetic */ void onBind(Object obj, int i) {
        onBind((C18975e<MESSAGE>) ((IMessage) obj), i);
    }

    public void onBind(MESSAGE message, int i) {
        StoredMessage storedMessage = (StoredMessage) message;
        if (storedMessage != null) {
            String jsonString = storedMessage.getJsonString(C16398a.f51310e);
            String jsonString2 = storedMessage.getJsonString("reason");
            if (!JCCoreHttpInterface.isNull(jsonString2)) {
                jsonString = jsonString + "，原因：" + jsonString2;
            }
            SpannableString spannableString = new SpannableString(jsonString);
            JCUIInterface.getInstance().richTextSub(spannableString, jsonString, "充值成功", Color.parseColor("#22BB43"));
            if (!JCCoreHttpInterface.isNull(jsonString2)) {
                JCUIInterface.getInstance().richTextSub(spannableString, jsonString, jsonString2, JCUITemplateUtil.getInstance().getThemeColor());
            }
            this.messageText.setText(spannableString);
        }
    }
}
