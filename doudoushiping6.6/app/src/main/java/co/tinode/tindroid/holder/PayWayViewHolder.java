package co.tinode.tindroid.holder;

import android.os.Handler;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import co.tinode.tindroid.C1528R;
import co.tinode.tindroid.JCUIInterface;
import co.tinode.tindroid.MessageActivity;
import co.tinode.tindroid.presenter.MessagePresenterImpl;
import co.tinode.tindroid.widgets.DialogUtil;
import co.tinode.tinodesdk.Cache;
import co.tinode.tinodesdk.JCCoreApplication;
import co.tinode.tinodesdk.JCCoreInterface;
import co.tinode.tinodesdk.basic.roundedimageview.RoundedImageView;
import co.tinode.tinodesdk.model.Drafty;
import co.tinode.tinodesdk.model.JCMyOrderData;
import co.tinode.tinodesdk.model.JCPayTypeData;
import co.tinode.tinodesdk.p041db.BaseDb;
import co.tinode.tinodesdk.p041db.SqlStore;
import co.tinode.tinodesdk.p041db.StoredMessage;
import java.util.List;
import p477jc.imui.commons.models.IMessage;
import p477jc.imui.messages.BaseMessageViewHolder;
import p477jc.imui.messages.MessageListStyle;
import p477jc.imui.messages.MsgListAdapter;
import p477jc.mall.p487e.AbstractC18987d;

/* loaded from: classes2.dex */
public class PayWayViewHolder<MESSAGE extends IMessage> extends BaseMessageViewHolder<MESSAGE> implements MsgListAdapter.DefaultMessageViewHolder {
    public RoundedImageView avatar;
    public ImageView iv_logo;
    public RelativeLayout layout_item;
    public LinearLayout messageBubble;
    public TextView messageMeta;
    public TextView tv_title;

    public PayWayViewHolder(View view) {
        super(view);
    }

    public PayWayViewHolder(View view, boolean z) {
        super(view);
        this.tv_title = (TextView) view.findViewById(C1528R.C1531id.tv_title);
        this.layout_item = (RelativeLayout) view.findViewById(C1528R.C1531id.layout_item);
        this.messageBubble = (LinearLayout) view.findViewById(C1528R.C1531id.messageBubble);
        this.avatar = (RoundedImageView) view.findViewById(C1528R.C1531id.avatar);
        this.messageMeta = (TextView) view.findViewById(C1528R.C1531id.messageMeta);
        this.iv_logo = (ImageView) view.findViewById(C1528R.C1531id.iv_logo);
    }

    @Override // p477jc.imui.messages.MsgListAdapter.DefaultMessageViewHolder
    public void applyStyle(MessageListStyle messageListStyle) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p477jc.imui.commons.ViewHolder
    public /* bridge */ /* synthetic */ void onBind(Object obj, int i) {
        onBind((PayWayViewHolder<MESSAGE>) ((IMessage) obj), i);
    }

    public void onBind(MESSAGE message, int i) {
        MessageActivity messageActivity;
        AbstractC18987d dVar;
        MessagePresenterImpl messagePresenterImpl;
        JCMyOrderData jCMyOrderData;
        String str;
        StringBuilder sb;
        TextView textView;
        final StoredMessage storedMessage = (StoredMessage) message;
        if (storedMessage != null && (messageActivity = MessageActivity.f3700t) != null && !messageActivity.isDestroyed() && !MessageActivity.f3700t.isFinishing() && (dVar = MessageActivity.f3700t.f3704d) != null && (jCMyOrderData = (messagePresenterImpl = (MessagePresenterImpl) dVar).f3907i) != null && jCMyOrderData != null) {
            boolean z = messagePresenterImpl.f3920v == storedMessage.f3951id;
            JCPayTypeData payTypeByPayWayName = JCUIInterface.getPayTypeByPayWayName(storedMessage.getJsonString("payWay"));
            this.iv_logo.setImageResource(payTypeByPayWayName.getRes_id());
            if (JCCoreInterface.getMoneyView() == 2) {
                textView = this.tv_title;
                sb = new StringBuilder();
                sb.append("");
                str = payTypeByPayWayName.getName();
            } else {
                textView = this.tv_title;
                sb = new StringBuilder();
                sb.append(payTypeByPayWayName.getName());
                sb.append("：");
                str = JCCoreInterface.integer2Money(storedMessage.getJsonLong("money"));
            }
            sb.append(str);
            textView.setText(sb.toString());
            if (z) {
                this.messageBubble.setOnClickListener(new View.OnClickListener() { // from class: co.tinode.tindroid.holder.PayWayViewHolder.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        if (!JCCoreApplication.isFastClick()) {
                            MessageActivity messageActivity2 = MessageActivity.f3700t;
                            if (!(messageActivity2 == null || messageActivity2.isDestroyed() || MessageActivity.f3700t.isFinishing())) {
                                final MessageActivity messageActivity3 = MessageActivity.f3700t;
                                StoredMessage storedMessage2 = storedMessage;
                                if (messageActivity3 != null) {
                                    JCPayTypeData payTypeByPayWayName2 = JCUIInterface.getPayTypeByPayWayName(storedMessage2.getJsonString("jumpName"));
                                    JCPayTypeData payTypeByPayWayName3 = JCUIInterface.getPayTypeByPayWayName(storedMessage2.getJsonString("payWay"));
                                    if (((MessagePresenterImpl) messageActivity3.f3704d).f3907i != null) {
                                        if (payTypeByPayWayName2.getPayWayId() == 1) {
                                            DialogUtil.displayWechatewmDialog(messageActivity3.getSupportFragmentManager(), storedMessage2);
                                        } else if (payTypeByPayWayName2.getPayWayId() == 2) {
                                            DialogUtil.displayAlipayewmDialog(messageActivity3.getSupportFragmentManager(), storedMessage2);
                                        } else if (payTypeByPayWayName2.getPayWayId() == 3) {
                                            DialogUtil.displayBankcardDialog(messageActivity3.getSupportFragmentManager(), storedMessage2);
                                        } else if (payTypeByPayWayName2.getPayWayId() == 4) {
                                            DialogUtil.displayAlipayAccountDialog(messageActivity3.getSupportFragmentManager(), storedMessage2);
                                        } else if (payTypeByPayWayName2.getPayWayId() == 5) {
                                            DialogUtil.displayHuabeiDialog(messageActivity3.getSupportFragmentManager(), storedMessage2);
                                        } else if (payTypeByPayWayName2.getPayWayId() == 6) {
                                            DialogUtil.displayCreditcardDialog(messageActivity3.getSupportFragmentManager(), storedMessage2);
                                        } else if (payTypeByPayWayName2.getPayWayId() == 7) {
                                            DialogUtil.displayQuickCloundDialog(messageActivity3.getSupportFragmentManager(), storedMessage2);
                                        }
                                        List<MESSAGE> messageList = messageActivity3.f3705e.f3522a.getMessageList();
                                        long j = -1;
                                        for (int i2 = 0; i2 < messageList.size(); i2++) {
                                            StoredMessage storedMessage3 = (StoredMessage) messageList.get(i2);
                                            if (storedMessage3.msgType == 8) {
                                                j = i2;
                                            }
                                            if (storedMessage2.f3951id == storedMessage3.f3951id) {
                                                break;
                                            }
                                        }
                                        if (!(j != -1)) {
                                            JCUIInterface jCUIInterface = JCUIInterface.getInstance();
                                            String id = ((MessagePresenterImpl) messageActivity3.f3704d).f3907i.getId();
                                            String name = payTypeByPayWayName3.getName();
                                            Drafty drafty = storedMessage2.content;
                                            ((MessagePresenterImpl) messageActivity3.f3704d).m68493a(jCUIInterface.parseDrafty4JCPayWaySelected(id, 3, name, drafty != null ? drafty.txt : ""));
                                            SqlStore store = BaseDb.getInstance().getStore();
                                            if (store != null && store.isReady()) {
                                                new Handler().postDelayed(new Runnable() { // from class: co.tinode.tindroid.MessageActivity.19
                                                    @Override // java.lang.Runnable
                                                    public void run() {
                                                        MessagePresenterImpl messagePresenterImpl2 = (MessagePresenterImpl) MessageActivity.this.f3704d;
                                                        if (messagePresenterImpl2 != null) {
                                                            SqlStore store2 = BaseDb.getInstance().getStore();
                                                            if (store2 != null && store2.isReady()) {
                                                                ((MessageActivity) messagePresenterImpl2.f3901c).m68561a(store2.msgDraft(Cache.getTinode().getTopicOrder(messagePresenterImpl2.f3902d, messagePresenterImpl2.f3903e), JCUIInterface.getInstance().parseDrafty4JCMessageForUploadPlugin(messagePresenterImpl2.f3903e, 5, "", null)));
                                                                return;
                                                            }
                                                            return;
                                                        }
                                                        throw null;
                                                    }
                                                }, 800L);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                throw null;
                            }
                        }
                    }
                });
                this.layout_item.setEnabled(true);
                this.iv_logo.setEnabled(true);
                this.layout_item.setBackgroundColor(payTypeByPayWayName.getRes_scroll_textcolor());
            } else {
                this.messageBubble.setOnClickListener(null);
                this.layout_item.setEnabled(false);
                this.layout_item.setBackgroundColor(JCUIInterface.getGrayColor());
                this.iv_logo.setEnabled(false);
            }
            this.messageMeta.setText(JCUIInterface.shortDate(storedMessage.f3987ts));
            this.mImageLoader.loadAvatarImage(this.avatar, ((MessagePresenterImpl) MessageActivity.f3700t.f3704d).f3907i.getAgentLogo());
        }
    }
}
