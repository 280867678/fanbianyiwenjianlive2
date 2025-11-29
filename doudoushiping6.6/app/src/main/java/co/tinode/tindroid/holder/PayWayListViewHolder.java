package co.tinode.tindroid.holder;

import android.view.View;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import co.tinode.tindroid.C1528R;
import co.tinode.tindroid.JCUIInterface;
import co.tinode.tindroid.MessageActivity;
import co.tinode.tindroid.presenter.MessagePresenterImpl;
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
import p477jc.mall.p487e.AbstractC18987d;

/* loaded from: classes2.dex */
public class PayWayListViewHolder<MESSAGE extends IMessage> extends BaseMessageViewHolder<MESSAGE> implements MsgListAdapter.DefaultMessageViewHolder {
    public RoundedImageView avatar;
    public MyGridView gridview_list;
    public LinearLayout layout_title;
    public TextView messageMeta;
    public TextView tv_money;
    public TextView tv_paymentWelcome;

    public PayWayListViewHolder(View view) {
        super(view);
    }

    public PayWayListViewHolder(View view, boolean z) {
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
        onBind((PayWayListViewHolder<MESSAGE>) ((IMessage) obj), i);
    }

    public void onBind(MESSAGE message, int i) {
        MessageActivity messageActivity;
        AbstractC18987d dVar;
        StoredMessage storedMessage = (StoredMessage) message;
        if (storedMessage != null && (messageActivity = MessageActivity.f3700t) != null && !messageActivity.isDestroyed() && !MessageActivity.f3700t.isFinishing() && (dVar = MessageActivity.f3700t.f3704d) != null && ((MessagePresenterImpl) dVar).f3907i != null) {
            boolean z = false;
            if (JCCoreInterface.getMoneyView() != 2) {
                this.layout_title.setVisibility(0);
            } else {
                this.layout_title.setVisibility(8);
            }
            this.tv_money.setText(JCCoreInterface.integer2Money(storedMessage.getJsonLong("price")));
            JSONArray jsonArray = storedMessage.getJsonArray("payMaps");
            if (((MessagePresenterImpl) MessageActivity.f3700t.f3704d).f3919u == storedMessage.f3951id) {
                z = true;
            }
            this.gridview_list.setAdapter((ListAdapter) new C18970d(jsonArray, this.mContext, z, 1));
            this.gridview_list.setOnItemClickListener(!z ? null : new AdapterView.OnItemClickListener() { // from class: co.tinode.tindroid.holder.PayWayListViewHolder.1
                /* JADX WARN: Type inference failed for: r1v2, types: [android.widget.Adapter] */
                @Override // android.widget.AdapterView.OnItemClickListener
                public void onItemClick(AdapterView<?> adapterView, View view, int i2, long j) {
                    try {
                        if (MessageActivity.f3700t != null && !MessageActivity.f3700t.isDestroyed() && !MessageActivity.f3700t.isFinishing() && !JCCoreApplication.isFastClick() && ((C18970d) adapterView.getAdapter()).f59590d) {
                            Object item = adapterView.getAdapter().getItem(i2);
                            if (item instanceof JSONObject) {
                                JSONObject jSONObject = (JSONObject) item;
                                MessageActivity.f3700t.m68558a(JCUIInterface.getPayTypeByPayWayName(jSONObject.isNull("name") ? "" : jSONObject.getString("name")).getName());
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
            this.mImageLoader.loadAvatarImage(this.avatar, ((MessagePresenterImpl) MessageActivity.f3700t.f3704d).f3907i.getAgentLogo());
        }
    }
}
