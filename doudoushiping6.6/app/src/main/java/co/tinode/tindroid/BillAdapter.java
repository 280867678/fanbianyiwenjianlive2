package co.tinode.tindroid;

import android.content.Context;
import android.graphics.Color;
import android.support.p022v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import co.tinode.tindroid.bean.BillBean;
import co.tinode.tinodesdk.JCCoreHttpInterface;
import co.tinode.tinodesdk.JCCoreInterface;
import co.tinode.tinodesdk.basic.recycler.FooterData;
import co.tinode.tinodesdk.basic.recycler.FooterHolder;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class BillAdapter extends RecyclerView.Adapter {

    /* renamed from: a */
    public LayoutInflater f3546a;

    /* renamed from: b */
    public List<BillBean> f3547b = new ArrayList();

    /* renamed from: c */
    public FooterData f3548c;

    /* loaded from: classes2.dex */
    public class RecordViewHolder extends RecyclerView.ViewHolder {
        public LinearLayout layout_alipayoWechat;
        public LinearLayout layout_bank;
        public LinearLayout layout_collectMoneyType;
        public LinearLayout layout_reason;
        public TextView tv_alipayoWechatAccount;
        public TextView tv_alipayoWechatFullname;
        public TextView tv_bankAccount;
        public TextView tv_bankFullname;
        public TextView tv_bankName;
        public TextView tv_businessId;
        public TextView tv_businessMoney;
        public TextView tv_createTime;
        public TextView tv_handleTime;
        public TextView tv_payWay;
        public TextView tv_reason;
        public TextView tv_sourceUserBalance;
        public TextView tv_status;
        public TextView tv_targetCurrencyName;
        public TextView tv_targetMoney;

        public RecordViewHolder(View view) {
            super(view);
            this.tv_createTime = (TextView) view.findViewById(C1528R.C1531id.tv_createTime);
            this.tv_businessId = (TextView) view.findViewById(C1528R.C1531id.tv_businessId);
            this.tv_status = (TextView) view.findViewById(C1528R.C1531id.tv_status);
            this.tv_handleTime = (TextView) view.findViewById(C1528R.C1531id.tv_handleTime);
            this.tv_sourceUserBalance = (TextView) view.findViewById(C1528R.C1531id.tv_sourceUserBalance);
            this.tv_targetCurrencyName = (TextView) view.findViewById(C1528R.C1531id.tv_targetCurrencyName);
            this.tv_businessMoney = (TextView) view.findViewById(C1528R.C1531id.tv_businessMoney);
            this.tv_targetMoney = (TextView) view.findViewById(C1528R.C1531id.tv_targetMoney);
            LinearLayout linearLayout = (LinearLayout) view.findViewById(C1528R.C1531id.layout_reason);
            this.layout_reason = linearLayout;
            linearLayout.setVisibility(8);
            this.tv_reason = (TextView) view.findViewById(C1528R.C1531id.tv_reason);
            this.layout_collectMoneyType = (LinearLayout) view.findViewById(C1528R.C1531id.layout_collectMoneyType);
            this.tv_payWay = (TextView) view.findViewById(C1528R.C1531id.tv_payWay);
            this.layout_bank = (LinearLayout) view.findViewById(C1528R.C1531id.layout_bank);
            this.layout_alipayoWechat = (LinearLayout) view.findViewById(C1528R.C1531id.layout_alipayoWechat);
            this.tv_bankName = (TextView) view.findViewById(C1528R.C1531id.tv_bankName);
            this.tv_bankAccount = (TextView) view.findViewById(C1528R.C1531id.tv_bankAccount);
            this.tv_bankFullname = (TextView) view.findViewById(C1528R.C1531id.tv_bankFullname);
            this.tv_alipayoWechatAccount = (TextView) view.findViewById(C1528R.C1531id.tv_alipayoWechatAccount);
            this.tv_alipayoWechatFullname = (TextView) view.findViewById(C1528R.C1531id.tv_alipayoWechatFullname);
        }
    }

    public BillAdapter(Context context) {
        this.f3546a = LayoutInflater.from(context);
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<BillBean> list = this.f3547b;
        int i = 0;
        if (list == null || list.size() < 1) {
            return 0;
        }
        int size = this.f3547b.size();
        if (this.f3548c != null) {
            i = 1;
        }
        return size + i;
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return i < this.f3547b.size() ? 0 : 1;
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        TextView textView;
        StringBuilder sb;
        String accountName;
        if (viewHolder instanceof RecordViewHolder) {
            RecordViewHolder recordViewHolder = (RecordViewHolder) viewHolder;
            List<BillBean> list = this.f3547b;
            BillBean billBean = null;
            if (list != null && i <= list.size()) {
                try {
                    billBean = this.f3547b.get(i);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            String str = "/";
            recordViewHolder.tv_createTime.setText(JCCoreHttpInterface.isNull(billBean.getCreateTime()) ? str : JCUIInterface.Time2TimeFTimeZone(billBean.getCreateTime()));
            TextView textView2 = recordViewHolder.tv_status;
            int status = billBean.getStatus();
            textView2.setText(status == 1 ? "待处理" : status == 2 ? "已拒绝" : status == 3 ? "交易成功" : "");
            TextView textView3 = recordViewHolder.tv_status;
            int status2 = billBean.getStatus();
            textView3.setTextColor(Color.parseColor(status2 == 1 ? "#22BB43" : status2 == 2 ? "#FF5224" : "#999999"));
            TextView textView4 = recordViewHolder.tv_businessMoney;
            textView4.setText("" + JCCoreInterface.integer2Currency(billBean.getBusinessMoney()));
            TextView textView5 = recordViewHolder.tv_businessId;
            textView5.setText("" + billBean.getBusinessId());
            TextView textView6 = recordViewHolder.tv_sourceUserBalance;
            textView6.setText("" + JCCoreInterface.integer2Currency(billBean.getSourceUserBalance()));
            TextView textView7 = recordViewHolder.tv_targetCurrencyName;
            textView7.setText("" + billBean.getTargetCurrencyName());
            TextView textView8 = recordViewHolder.tv_targetMoney;
            textView8.setText("" + JCCoreInterface.integer2Currency(billBean.getTargetMoney()));
            recordViewHolder.tv_handleTime.setText(JCCoreHttpInterface.isNull(billBean.getHandleTime()) ? str : JCUIInterface.Time2TimeFTimeZone(billBean.getHandleTime()));
            if (billBean.getType() == 1) {
                recordViewHolder.layout_collectMoneyType.setVisibility(0);
                if (billBean.getPayWay() == 1) {
                    recordViewHolder.layout_bank.setVisibility(8);
                    recordViewHolder.layout_alipayoWechat.setVisibility(0);
                    recordViewHolder.tv_payWay.setText("微信");
                    TextView textView9 = recordViewHolder.tv_alipayoWechatAccount;
                    textView9.setText("" + billBean.getMobile());
                    textView = recordViewHolder.tv_alipayoWechatFullname;
                    sb = new StringBuilder();
                } else if (billBean.getPayWay() == 2) {
                    recordViewHolder.layout_bank.setVisibility(8);
                    recordViewHolder.layout_alipayoWechat.setVisibility(0);
                    recordViewHolder.tv_payWay.setText("支付宝");
                    TextView textView10 = recordViewHolder.tv_alipayoWechatAccount;
                    textView10.setText("" + billBean.getMobile());
                    textView = recordViewHolder.tv_alipayoWechatFullname;
                    sb = new StringBuilder();
                } else if (billBean.getPayWay() == 3) {
                    recordViewHolder.layout_bank.setVisibility(0);
                    recordViewHolder.layout_alipayoWechat.setVisibility(8);
                    recordViewHolder.tv_payWay.setText("银行卡");
                    TextView textView11 = recordViewHolder.tv_bankName;
                    textView11.setText("" + billBean.getBank());
                    TextView textView12 = recordViewHolder.tv_bankAccount;
                    textView12.setText("" + billBean.getAccount());
                    textView = recordViewHolder.tv_bankFullname;
                    sb = new StringBuilder();
                    sb.append("");
                    accountName = billBean.getAccountName();
                    sb.append(accountName);
                    textView.setText(sb.toString());
                }
                sb.append("");
                accountName = billBean.getPayNickname();
                sb.append(accountName);
                textView.setText(sb.toString());
            } else {
                recordViewHolder.layout_collectMoneyType.setVisibility(8);
                recordViewHolder.layout_bank.setVisibility(8);
                recordViewHolder.layout_alipayoWechat.setVisibility(8);
            }
            TextView textView13 = recordViewHolder.tv_reason;
            if (!JCCoreHttpInterface.isNull(billBean.getReason())) {
                str = billBean.getReason();
            }
            textView13.setText(str);
            if (billBean.getStatus() == 2) {
                recordViewHolder.layout_reason.setVisibility(0);
            } else {
                recordViewHolder.layout_reason.setVisibility(8);
            }
        } else if (viewHolder instanceof FooterHolder) {
            ((FooterHolder) viewHolder).bindHolder(this.f3548c);
        }
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i == 0) {
            return new RecordViewHolder(this.f3546a.inflate(C1528R.C1532layout.ui_item_record, viewGroup, false));
        }
        if (i != 1) {
            return null;
        }
        return new FooterHolder(this.f3546a.inflate(C1528R.C1532layout.ui_layout_footer, viewGroup, false));
    }
}
