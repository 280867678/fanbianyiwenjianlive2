package p477jc.mall.p484b;

import android.graphics.Color;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.TextView;
import co.tinode.tindroid.C1528R;
import co.tinode.tindroid.JCUIInterface;
import co.tinode.tinodesdk.p041db.StoredMessage;
import com.umeng.socialize.net.dplus.C16398a;
import p477jc.imui.commons.models.IMessage;
import p477jc.imui.messages.BaseMessageViewHolder;
import p477jc.imui.messages.MessageListStyle;
import p477jc.imui.messages.MsgListAdapter;

/* renamed from: jc.mall.b.j */
/* loaded from: classes.dex */
public class C18980j<MESSAGE extends IMessage> extends BaseMessageViewHolder<MESSAGE> implements MsgListAdapter.DefaultMessageViewHolder {
    public TextView messageText;

    public C18980j(View view) {
        super(view);
    }

    public C18980j(View view, boolean z) {
        super(view);
        this.messageText = (TextView) view.findViewById(C1528R.C1531id.messageText);
    }

    @Override // p477jc.imui.messages.MsgListAdapter.DefaultMessageViewHolder
    public void applyStyle(MessageListStyle messageListStyle) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p477jc.imui.commons.ViewHolder
    public /* bridge */ /* synthetic */ void onBind(Object obj, int i) {
        onBind((C18980j<MESSAGE>) ((IMessage) obj), i);
    }

    public void onBind(MESSAGE message, int i) {
        StoredMessage storedMessage = (StoredMessage) message;
        if (storedMessage != null) {
            String str = "" + storedMessage.getJsonString(C16398a.f51310e);
            if (str.contains("：")) {
                SpannableString spannableString = new SpannableString(str);
                if (str.contains("：")) {
                    spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FFAC48")), str.indexOf("：") + 1, str.length(), 17);
                }
                this.messageText.setText(spannableString);
                return;
            }
            String jsonString = storedMessage.getJsonString(C16398a.f51310e);
            SpannableString spannableString2 = new SpannableString(jsonString);
            JCUIInterface.getInstance().richTextSub(spannableString2, jsonString, "已提交成功", Color.parseColor("#22BB43"));
            this.messageText.setText(spannableString2);
        }
    }
}
