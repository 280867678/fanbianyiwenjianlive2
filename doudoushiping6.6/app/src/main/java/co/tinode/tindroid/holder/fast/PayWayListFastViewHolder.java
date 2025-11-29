package co.tinode.tindroid.holder.fast;

import android.view.View;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import co.tinode.tindroid.C1528R;
import co.tinode.tindroid.JCUIInterface;
import co.tinode.tindroid.MessageAgentActivity;
import co.tinode.tindroid.presenter.MessageAgentPresenterImpl;
import co.tinode.tinodesdk.Cache;
import co.tinode.tinodesdk.JCCoreApplication;
import co.tinode.tinodesdk.JCCoreHttpInterface;
import co.tinode.tinodesdk.JCCoreInterface;
import co.tinode.tinodesdk.basic.MyGridView;
import co.tinode.tinodesdk.basic.roundedimageview.RoundedImageView;
import co.tinode.tinodesdk.p041db.StoredMessage;
import org.json.JSONArray;
import org.json.JSONObject;
import p477jc.imui.commons.models.IMessage;
import p477jc.imui.messages.BaseMessageViewHolder;
import p477jc.imui.messages.MessageListStyle;
import p477jc.imui.messages.MsgListAdapter;
import p477jc.mall.p483a.C18970d;
import p477jc.mall.p487e.AbstractC18986c;

/* loaded from: classes2.dex */
public class PayWayListFastViewHolder<MESSAGE extends IMessage> extends BaseMessageViewHolder<MESSAGE> implements MsgListAdapter.DefaultMessageViewHolder {
    public RoundedImageView avatar;
    public MyGridView gridview_list;
    public LinearLayout layout_title;
    public TextView messageMeta;
    public TextView tv_money;
    public TextView tv_paymentWelcome;

    public PayWayListFastViewHolder(View view) {
        super(view);
    }

    public PayWayListFastViewHolder(View view, boolean z) {
        super(view);
        this.tv_money = (TextView) view.findViewById(C1528R.C1531id.tv_money);
        this.messageMeta = (TextView) view.findViewById(C1528R.C1531id.messageMeta);
        this.avatar = (RoundedImageView) view.findViewById(C1528R.C1531id.avatar);
        this.gridview_list = (MyGridView) view.findViewById(C1528R.C1531id.gridview_list);
        this.layout_title = (LinearLayout) view.findViewById(C1528R.C1531id.layout_title);
        this.tv_paymentWelcome = (TextView) view.findViewById(C1528R.C1531id.tv_paymentWelcome);
    }

    @Override // p477jc.imui.messages.MsgListAdapter.DefaultMessageViewHolder
    public void applyStyle(MessageListStyle messageListStyle) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p477jc.imui.commons.ViewHolder
    public /* bridge */ /* synthetic */ void onBind(Object obj, int i) {
        onBind((PayWayListFastViewHolder<MESSAGE>) ((IMessage) obj), i);
    }

    public void onBind(MESSAGE message, int i) {
        MessageAgentActivity messageAgentActivity;
        AbstractC18986c cVar;
        StoredMessage storedMessage = (StoredMessage) message;
        if (storedMessage != null && (messageAgentActivity = MessageAgentActivity.f3720o) != null && !messageAgentActivity.isDestroyed() && !MessageAgentActivity.f3720o.isFinishing() && MessageAgentActivity.f3720o.f3724d != null) {
            JCCoreInterface.getMoneyView();
            this.layout_title.setVisibility(8);
            this.tv_money.setText(JCCoreInterface.integer2Money(storedMessage.getJsonLong("price")));
            JSONArray jsonArray = storedMessage.getJsonArray("payMaps");
            boolean z = ((MessageAgentPresenterImpl) MessageAgentActivity.f3720o.f3724d).f3894k == storedMessage.f3951id;
            this.gridview_list.setAdapter((ListAdapter) new C18970d(jsonArray, this.mContext, z, 1));
            this.gridview_list.setOnItemClickListener(!z ? null : new AdapterView.OnItemClickListener() { // from class: co.tinode.tindroid.holder.fast.PayWayListFastViewHolder.1
                /* JADX WARN: Type inference failed for: r1v2, types: [android.widget.Adapter] */
                @Override // android.widget.AdapterView.OnItemClickListener
                public void onItemClick(AdapterView<?> adapterView, View view, int i2, long j) {
                    try {
                        if (MessageAgentActivity.f3720o != null && !MessageAgentActivity.f3720o.isDestroyed() && !MessageAgentActivity.f3720o.isFinishing() && !JCCoreApplication.isFastClick() && ((C18970d) adapterView.getAdapter()).f59590d) {
                            Object item = adapterView.getAdapter().getItem(i2);
                            if (item instanceof JSONObject) {
                                JSONObject jSONObject = (JSONObject) item;
                                MessageAgentActivity.f3720o.m68543a(JCUIInterface.getPayTypeByPayWayName(jSONObject.isNull("name") ? "" : jSONObject.getString("name")).getName());
                            }
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            });
            String paymentWelcome = JCCoreInterface.getInstance().getJcCoreUserData().getPaymentWelcome();
            TextView textView = this.tv_paymentWelcome;
            if (JCCoreHttpInterface.isNull(paymentWelcome)) {
                paymentWelcome = "欢迎使用官方代理充值";
            }
            textView.setText(paymentWelcome);
            this.messageMeta.setText(JCUIInterface.shortDate(storedMessage.f3987ts));
            MessageAgentActivity messageAgentActivity2 = MessageAgentActivity.f3720o;
            if (messageAgentActivity2 != null && !messageAgentActivity2.isDestroyed() && !MessageAgentActivity.f3720o.isFinishing() && (cVar = MessageAgentActivity.f3720o.f3724d) != null) {
                MessageAgentPresenterImpl messageAgentPresenterImpl = (MessageAgentPresenterImpl) cVar;
                if (messageAgentPresenterImpl.f3887d != null) {
                    this.mImageLoader.loadAvatarImage(this.avatar, Cache.getTinode().getUserPhoto(messageAgentPresenterImpl.f3887d.getName()));
                }
            }
        }
    }
}
