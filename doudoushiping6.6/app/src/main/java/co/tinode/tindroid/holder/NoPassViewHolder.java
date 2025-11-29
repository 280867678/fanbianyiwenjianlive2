package co.tinode.tindroid.holder;

import android.graphics.Color;
import android.support.annotation.AbstractC0208af;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.UnderlineSpan;
import android.view.View;
import android.widget.TextView;
import co.tinode.tindroid.C1528R;
import co.tinode.tindroid.JCUIInterface;
import co.tinode.tindroid.JCUITemplateUtil;
import co.tinode.tindroid.MessageActivity;
import co.tinode.tindroid.presenter.MessagePresenterImpl;
import co.tinode.tinodesdk.JCCoreApplication;
import co.tinode.tinodesdk.JCCoreHttpInterface;
import co.tinode.tinodesdk.basic.network.NetUtil;
import co.tinode.tinodesdk.model.JCMyOrderData;
import co.tinode.tinodesdk.p041db.StoredMessage;
import com.umeng.socialize.net.dplus.C16398a;
import p477jc.imui.commons.models.IMessage;
import p477jc.imui.messages.BaseMessageViewHolder;
import p477jc.imui.messages.MessageListStyle;
import p477jc.imui.messages.MsgListAdapter;
import p477jc.mall.p487e.AbstractC18987d;

/* loaded from: classes2.dex */
public class NoPassViewHolder<MESSAGE extends IMessage> extends BaseMessageViewHolder<MESSAGE> implements MsgListAdapter.DefaultMessageViewHolder {
    public TextView messageText;

    public NoPassViewHolder(View view) {
        super(view);
    }

    public NoPassViewHolder(View view, boolean z) {
        super(view);
        this.messageText = (TextView) view.findViewById(C1528R.C1531id.messageText);
    }

    @Override // p477jc.imui.messages.MsgListAdapter.DefaultMessageViewHolder
    public void applyStyle(MessageListStyle messageListStyle) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p477jc.imui.commons.ViewHolder
    public /* bridge */ /* synthetic */ void onBind(Object obj, int i) {
        onBind((NoPassViewHolder<MESSAGE>) ((IMessage) obj), i);
    }

    public void onBind(MESSAGE message, int i) {
        StoredMessage storedMessage = (StoredMessage) message;
        if (storedMessage != null) {
            String jsonString = storedMessage.getJsonString(C16398a.f51310e);
            String str = "审核不通过！充值失败，原因：" + jsonString + "\n请联系代理咨询详情";
            SpannableString spannableString = new SpannableString(str);
            JCUIInterface.getInstance().richTextSub(spannableString, str, "审核不通过", Color.parseColor("#FF5224"));
            JCUIInterface.getInstance().richTextSub(spannableString, str, jsonString, JCUITemplateUtil.getInstance().getThemeColor());
            if (str.contains("联系代理")) {
                int indexOf = str.indexOf("联系代理");
                int i2 = indexOf + 4;
                spannableString.setSpan(new UnderlineSpan(), indexOf, i2, 17);
                spannableString.setSpan(new ClickableSpan() { // from class: co.tinode.tindroid.holder.NoPassViewHolder.1
                    @Override // android.text.style.ClickableSpan
                    public void onClick(@AbstractC0208af View view) {
                        AbstractC18987d dVar;
                        MessagePresenterImpl messagePresenterImpl;
                        JCMyOrderData jCMyOrderData;
                        MessageActivity messageActivity = MessageActivity.f3700t;
                        if (messageActivity != null && !messageActivity.isDestroyed() && !MessageActivity.f3700t.isFinishing() && (dVar = MessageActivity.f3700t.f3704d) != null && (jCMyOrderData = (messagePresenterImpl = (MessagePresenterImpl) dVar).f3907i) != null && jCMyOrderData.getImStatus() != 1) {
                            if (messagePresenterImpl.f3907i.getStatus() != 7) {
                                JCCoreApplication.showJcToast("抱歉！当前订单状态不允许联系代理。");
                            } else if (!NetUtil.isNetConnect()) {
                                JCCoreApplication.showJcToast("操作失败，网络或服务器异常");
                            } else if (messagePresenterImpl.f3907i != null) {
                                JCCoreHttpInterface.getInstance().orderUpdateStatusInputToolbar(messagePresenterImpl.f3907i.getId(), 1, new MessagePresenterImpl.C17804());
                            }
                        }
                    }
                }, indexOf, i2, 17);
                spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FFAC48")), indexOf, i2, 17);
            }
            this.messageText.setText(spannableString);
            this.messageText.setMovementMethod(LinkMovementMethod.getInstance());
            this.messageText.setClickable(true);
        }
    }
}
