package com.one.tomato.dialog;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.tomato.entity.RechargeAccount;
import com.one.tomato.entity.RechargeTypeAndMoney;
import com.one.tomato.entity.VipPackage;
import com.one.tomato.thirdpart.recyclerview.BaseLinearLayoutManager;
import com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewAdapter;
import com.one.tomato.utils.AppUtil;
import com.one.tomato.utils.FormatUtil;
import com.one.tomato.utils.ToastUtil;
import com.totfq.liverr.R;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class VipRechargeDialog extends CustomAlertDialog {
    private RechargeTypeAdapter adapter;
    public VipRechargeDialogListener listener;
    private ArrayList<VipPackage.PayType> payTypeList;
    private RechargeAccount rechargeAccount;
    private VipPackage vipPackage;

    /* loaded from: classes3.dex */
    public interface VipRechargeDialogListener {
        void onItemClick(VipPackage.PayType payType);
    }

    public VipRechargeDialog(Context context, RechargeAccount rechargeAccount) {
        super(context);
        this.rechargeAccount = rechargeAccount;
        setMiddleNeedPadding(false);
        bottomLayoutGone();
        View inflate = LayoutInflater.from(context).inflate(R.layout.dialog_vip_recharge, (ViewGroup) null);
        setContentView(inflate);
        ((ImageView) inflate.findViewById(R.id.iv_cancel)).setOnClickListener(new View.OnClickListener() { // from class: com.one.tomato.dialog.-$$Lambda$VipRechargeDialog$FzW1CNPhjzUiZ451YiXMp47wwIQ
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VipRechargeDialog.this.lambda$new$0$VipRechargeDialog(view);
            }
        });
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new BaseLinearLayoutManager(context));
        this.adapter = new RechargeTypeAdapter(context, R.layout.item_dialog_vip_recharge, recyclerView);
        recyclerView.setAdapter(this.adapter);
    }

    public /* synthetic */ void lambda$new$0$VipRechargeDialog(View view) {
        dismiss();
    }

    public void setVipPackage(VipPackage vipPackage) {
        this.vipPackage = vipPackage;
        ArrayList<VipPackage.PayType> arrayList = this.payTypeList;
        if (arrayList == null) {
            this.payTypeList = new ArrayList<>();
        } else {
            arrayList.clear();
        }
        this.payTypeList.add(new VipPackage.PayType(RechargeTypeAndMoney.RECHARGE_PURSE));
        this.payTypeList.add(new VipPackage.PayType(RechargeTypeAndMoney.RECHARGE_AGENT));
        ArrayList<VipPackage.PayType> arrayList2 = vipPackage.payTypeList;
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            this.payTypeList.addAll(vipPackage.payTypeList);
        }
        this.adapter.setNewData(this.payTypeList);
        this.adapter.setEnableLoadMore(false);
    }

    /* loaded from: classes3.dex */
    public class RechargeTypeAdapter extends BaseRecyclerViewAdapter<VipPackage.PayType> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RechargeTypeAdapter(Context context, int i, RecyclerView recyclerView) {
            super(context, i, recyclerView);
            VipRechargeDialog.this = r1;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        public void convert(BaseViewHolder baseViewHolder, VipPackage.PayType payType) {
            char c;
            int i;
            int i2;
            super.convert(baseViewHolder, (BaseViewHolder) payType);
            baseViewHolder.setVisible(R.id.tv_vip_day, false);
            baseViewHolder.setTextColor(R.id.tv_name, VipRechargeDialog.this.context.getResources().getColor(R.color.text_dark));
            baseViewHolder.setTextColor(R.id.tv_recharge_tip, VipRechargeDialog.this.context.getResources().getColor(R.color.text_light));
            String str = payType.payType;
            switch (str.hashCode()) {
                case -1414960566:
                    if (str.equals(RechargeTypeAndMoney.RECHARGE_ALIPAY)) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case -296504455:
                    if (str.equals(RechargeTypeAndMoney.RECHARGE_UNION)) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                case -67677203:
                    if (str.equals(RechargeTypeAndMoney.RECHARGE_CLOUD_FLASG_PAY)) {
                        c = 5;
                        break;
                    }
                    c = 65535;
                    break;
                case 3809:
                    if (str.equals(RechargeTypeAndMoney.RECHARGE_WX)) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                case 77448196:
                    if (str.equals(RechargeTypeAndMoney.RECHARGE_PTPAY)) {
                        c = 6;
                        break;
                    }
                    c = 65535;
                    break;
                case 107033119:
                    if (str.equals(RechargeTypeAndMoney.RECHARGE_PURSE)) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case 316018012:
                    if (str.equals(RechargeTypeAndMoney.RECHARGE_AGENT)) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            String str2 = "";
            switch (c) {
                case 0:
                    if (VipRechargeDialog.this.rechargeAccount == null || VipRechargeDialog.this.rechargeAccount.balance * 10.0d < VipRechargeDialog.this.vipPackage.actualPrice) {
                        str2 = AppUtil.getString(R.string.vip_recharge_type_purse_no_money);
                        baseViewHolder.setTextColor(R.id.tv_name, VipRechargeDialog.this.context.getResources().getColor(R.color.disable));
                        baseViewHolder.setTextColor(R.id.tv_recharge_tip, VipRechargeDialog.this.context.getResources().getColor(R.color.disable));
                        i2 = R.drawable.vip_select_purse_n;
                    } else {
                        str2 = AppUtil.getString(R.string.vip_recharge_type_purse_money, FormatUtil.formatTomato2RMB(VipRechargeDialog.this.rechargeAccount.balance));
                        i2 = R.drawable.vip_select_purse_y;
                    }
                    i = R.string.vip_recharge_type_purse;
                    break;
                case 1:
                    if (VipRechargeDialog.this.vipPackage.vipDay > 0) {
                        baseViewHolder.setVisible(R.id.tv_vip_day, true);
                        baseViewHolder.setText(R.id.tv_vip_day, AppUtil.getString(R.string.recharge_vip_day, Integer.valueOf(VipRechargeDialog.this.vipPackage.vipDay)));
                    }
                    i2 = R.drawable.vip_select_agent;
                    i = R.string.vip_recharge_type_agent;
                    break;
                case 2:
                    i2 = R.drawable.vip_select_alipay;
                    i = R.string.recharge_type_alipay;
                    break;
                case 3:
                    i2 = R.drawable.vip_select_wechat;
                    i = R.string.recharge_type_wechat;
                    break;
                case 4:
                    i2 = R.drawable.vip_select_union;
                    i = R.string.recharge_type_union;
                    break;
                case 5:
                    i2 = R.drawable.vip_select_cloud_pay;
                    i = R.string.recharge_type_cloud_pay;
                    break;
                case 6:
                    i2 = R.drawable.vip_select_pt;
                    i = R.string.recharge_type_pt;
                    break;
                default:
                    i2 = 0;
                    i = 0;
                    break;
            }
            if (!(i2 == 0 || i == 0)) {
                baseViewHolder.setImageResource(R.id.iv_icon, i2);
                baseViewHolder.setText(R.id.tv_name, i);
            }
            if (payType.walletAmount > 0) {
                str2 = payType.desc;
            }
            if (TextUtils.isEmpty(str2)) {
                baseViewHolder.setVisible(R.id.tv_recharge_tip, false);
                return;
            }
            baseViewHolder.setVisible(R.id.tv_recharge_tip, true);
            baseViewHolder.setText(R.id.tv_recharge_tip, str2);
        }

        @Override // com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewAdapter
        public void onRecyclerItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
            super.onRecyclerItemClick(baseQuickAdapter, view, i);
            if (!RechargeTypeAndMoney.RECHARGE_PURSE.equals(getItem(i).payType) || (VipRechargeDialog.this.rechargeAccount != null && VipRechargeDialog.this.rechargeAccount.balance * 10.0d >= VipRechargeDialog.this.vipPackage.actualPrice)) {
                VipRechargeDialog.this.dismiss();
                VipRechargeDialogListener vipRechargeDialogListener = VipRechargeDialog.this.listener;
                if (vipRechargeDialogListener != null) {
                    vipRechargeDialogListener.onItemClick(getItem(i));
                    return;
                }
                return;
            }
            ToastUtil.showCenterToast((int) R.string.vip_recharge_type_purse_no_money);
        }
    }

    public void setVipRechargeDialogListener(VipRechargeDialogListener vipRechargeDialogListener) {
        this.listener = vipRechargeDialogListener;
    }
}
