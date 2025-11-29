package co.tinode.tindroid.holder.fast;

import android.os.Handler;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import co.tinode.tindroid.C1528R;
import co.tinode.tindroid.JCUIInterface;
import co.tinode.tindroid.MessageAgentActivity;
import co.tinode.tindroid.presenter.MessageAgentPresenterImpl;
import co.tinode.tindroid.widgets.DialogUtil;
import co.tinode.tinodesdk.Cache;
import co.tinode.tinodesdk.JCCoreApplication;
import co.tinode.tinodesdk.PromisedReply;
import co.tinode.tinodesdk.Topic;
import co.tinode.tinodesdk.basic.roundedimageview.RoundedImageView;
import co.tinode.tinodesdk.model.Drafty;
import co.tinode.tinodesdk.model.JCPayTypeData;
import co.tinode.tinodesdk.model.MsgServerCtrl;
import co.tinode.tinodesdk.model.ServerMessage;
import co.tinode.tinodesdk.p041db.BaseDb;
import co.tinode.tinodesdk.p041db.SqlStore;
import co.tinode.tinodesdk.p041db.StoredMessage;
import co.tinode.tinodesdk.p041db.TopicDb;
import java.util.List;
import java.util.Map;
import p477jc.imui.commons.models.IMessage;
import p477jc.imui.messages.BaseMessageViewHolder;
import p477jc.imui.messages.MessageListStyle;
import p477jc.imui.messages.MsgListAdapter;
import p477jc.mall.p487e.AbstractC18986c;

/* loaded from: classes2.dex */
public class PayWayFastViewHolder<MESSAGE extends IMessage> extends BaseMessageViewHolder<MESSAGE> implements MsgListAdapter.DefaultMessageViewHolder {
    public RoundedImageView avatar;
    public ImageView iv_logo;
    public RelativeLayout layout_item;
    public LinearLayout messageBubble;
    public TextView messageMeta;
    public TextView tv_title;

    public PayWayFastViewHolder(View view) {
        super(view);
    }

    public PayWayFastViewHolder(View view, boolean z) {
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
        onBind((PayWayFastViewHolder<MESSAGE>) ((IMessage) obj), i);
    }

    public void onBind(MESSAGE message, int i) {
        MessageAgentActivity messageAgentActivity;
        AbstractC18986c cVar;
        AbstractC18986c cVar2;
        final StoredMessage storedMessage = (StoredMessage) message;
        if (storedMessage != null && (messageAgentActivity = MessageAgentActivity.f3720o) != null && !messageAgentActivity.isDestroyed() && !MessageAgentActivity.f3720o.isFinishing() && (cVar = MessageAgentActivity.f3720o.f3724d) != null) {
            boolean z = ((MessageAgentPresenterImpl) cVar).f3895l == storedMessage.f3951id;
            JCPayTypeData payTypeByPayWayName = JCUIInterface.getPayTypeByPayWayName(storedMessage.getJsonString("payWay"));
            this.iv_logo.setImageResource(payTypeByPayWayName.getRes_id());
            TextView textView = this.tv_title;
            textView.setText("" + payTypeByPayWayName.getName());
            if (z) {
                this.messageBubble.setOnClickListener(new View.OnClickListener() { // from class: co.tinode.tindroid.holder.fast.PayWayFastViewHolder.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        if (!JCCoreApplication.isFastClick()) {
                            MessageAgentActivity messageAgentActivity2 = MessageAgentActivity.f3720o;
                            if (!(messageAgentActivity2 == null || messageAgentActivity2.isDestroyed() || MessageAgentActivity.f3720o.isFinishing())) {
                                final MessageAgentActivity messageAgentActivity3 = MessageAgentActivity.f3720o;
                                StoredMessage storedMessage2 = storedMessage;
                                if (messageAgentActivity3 != null) {
                                    JCPayTypeData payTypeByPayWayName2 = JCUIInterface.getPayTypeByPayWayName(storedMessage2.getJsonString("jumpName"));
                                    JCPayTypeData payTypeByPayWayName3 = JCUIInterface.getPayTypeByPayWayName(storedMessage2.getJsonString("payWay"));
                                    if (payTypeByPayWayName2.getPayWayId() == 1) {
                                        DialogUtil.displayWechatewmDialog(messageAgentActivity3.getSupportFragmentManager(), storedMessage2);
                                    } else if (payTypeByPayWayName2.getPayWayId() == 2) {
                                        DialogUtil.displayAlipayewmDialog(messageAgentActivity3.getSupportFragmentManager(), storedMessage2);
                                    } else if (payTypeByPayWayName2.getPayWayId() == 3) {
                                        DialogUtil.displayBankcardDialog(messageAgentActivity3.getSupportFragmentManager(), storedMessage2);
                                    } else if (payTypeByPayWayName2.getPayWayId() == 4) {
                                        DialogUtil.displayAlipayAccountDialog(messageAgentActivity3.getSupportFragmentManager(), storedMessage2);
                                    } else if (payTypeByPayWayName2.getPayWayId() == 5) {
                                        DialogUtil.displayHuabeiDialog(messageAgentActivity3.getSupportFragmentManager(), storedMessage2);
                                    } else if (payTypeByPayWayName2.getPayWayId() == 6) {
                                        DialogUtil.displayCreditcardDialog(messageAgentActivity3.getSupportFragmentManager(), storedMessage2);
                                    } else if (payTypeByPayWayName2.getPayWayId() == 7) {
                                        DialogUtil.displayQuickCloundDialog(messageAgentActivity3.getSupportFragmentManager(), storedMessage2);
                                    }
                                    List<MESSAGE> messageList = messageAgentActivity3.f3725e.f3507a.getMessageList();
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
                                        String name = payTypeByPayWayName3.getName();
                                        Drafty drafty = storedMessage2.content;
                                        final Drafty parseDrafty4JCPayWaySelectedFast = jCUIInterface.parseDrafty4JCPayWaySelectedFast(13, name, drafty != null ? drafty.txt : "");
                                        final MessageAgentPresenterImpl messageAgentPresenterImpl = (MessageAgentPresenterImpl) messageAgentActivity3.f3724d;
                                        Topic topic = messageAgentPresenterImpl.f3887d;
                                        if (topic == null || !topic.isAttached()) {
                                            JCCoreApplication.showJcToast("操作失败，网络或服务器异常");
                                        } else {
                                            if (messageAgentPresenterImpl.f3887d.getFastId() != null) {
                                                parseDrafty4JCPayWaySelectedFast.setFastId(messageAgentPresenterImpl.f3887d.getFastId());
                                            }
                                            try {
                                                messageAgentPresenterImpl.f3887d.publish(parseDrafty4JCPayWaySelectedFast, true).thenApply(new PromisedReply.SuccessListener<ServerMessage>() { // from class: co.tinode.tindroid.presenter.MessageAgentPresenterImpl.10
                                                    public PromisedReply<ServerMessage> onSuccess(ServerMessage serverMessage) {
                                                        Map<String, Object> map;
                                                        MsgServerCtrl msgServerCtrl = serverMessage.ctrl;
                                                        if (!(msgServerCtrl == null || (map = msgServerCtrl.params) == null || !map.containsKey(TopicDb.COLUMN_NAME_SEQ))) {
                                                            Object obj = serverMessage.ctrl.params.get(TopicDb.COLUMN_NAME_SEQ);
                                                            if (obj instanceof Integer) {
                                                                MessageAgentPresenterImpl.this.f3887d.setContent(((Integer) obj).intValue(), parseDrafty4JCPayWaySelectedFast);
                                                                MessageAgentPresenterImpl.this.f3887d.setMsgTime(serverMessage.ctrl.f3985ts);
                                                            }
                                                        }
                                                        MessageAgentActivity messageAgentActivity4 = (MessageAgentActivity) MessageAgentPresenterImpl.this.f3886c;
                                                        if (messageAgentActivity4 != null) {
                                                            messageAgentActivity4.runOnUiThread(new MessageAgentActivity.RunnableC142918());
                                                            return null;
                                                        }
                                                        throw null;
                                                    }
                                                });
                                            } catch (Exception e) {
                                                e.printStackTrace();
                                            }
                                        }
                                        SqlStore store = BaseDb.getInstance().getStore();
                                        if (store != null && store.isReady()) {
                                            new Handler().postDelayed(new Runnable() { // from class: co.tinode.tindroid.MessageAgentActivity.9
                                                @Override // java.lang.Runnable
                                                public void run() {
                                                    MessageAgentPresenterImpl messageAgentPresenterImpl2 = (MessageAgentPresenterImpl) MessageAgentActivity.this.f3724d;
                                                    if (messageAgentPresenterImpl2 != null) {
                                                        SqlStore store2 = BaseDb.getInstance().getStore();
                                                        if (store2 != null && store2.isReady()) {
                                                            ((MessageAgentActivity) messageAgentPresenterImpl2.f3886c).m68546a(store2.msgDraft(messageAgentPresenterImpl2.f3887d, JCUIInterface.getInstance().parseDrafty4JCMessageForUploadPluginFast(15, "", null)));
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
            MessageAgentActivity messageAgentActivity2 = MessageAgentActivity.f3720o;
            if (messageAgentActivity2 != null && !messageAgentActivity2.isDestroyed() && !MessageAgentActivity.f3720o.isFinishing() && (cVar2 = MessageAgentActivity.f3720o.f3724d) != null) {
                MessageAgentPresenterImpl messageAgentPresenterImpl = (MessageAgentPresenterImpl) cVar2;
                if (messageAgentPresenterImpl.f3887d != null) {
                    this.mImageLoader.loadAvatarImage(this.avatar, Cache.getTinode().getUserPhoto(messageAgentPresenterImpl.f3887d.getName()));
                }
            }
        }
    }
}
