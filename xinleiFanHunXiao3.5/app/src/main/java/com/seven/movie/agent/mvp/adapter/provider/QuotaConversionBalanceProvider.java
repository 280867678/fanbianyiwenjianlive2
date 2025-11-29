package com.seven.movie.agent.mvp.adapter.provider;

import android.view.View;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.common.use.delayclick.HOnClickListener;
import com.seven.movie.agent.C3715R;
import com.seven.movie.agent.mvp.adapter.QuotaConversionAdapter;
import com.seven.movie.agent.mvp.model.req.MultiTypeData;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonres.widget.SwitchButton;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.wallet.bean.QuotaConversionWalletp;

/* loaded from: classes9.dex */
public class QuotaConversionBalanceProvider extends BaseItemProvider<MultiTypeData, HLWBaseViewHolder> {
    QuotaConversionAdapter.OnRecyClingClickListener mOnClickListener;

    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    public int viewType() {
        return 3;
    }

    public QuotaConversionBalanceProvider(QuotaConversionAdapter.OnRecyClingClickListener onRecyClingClickListener) {
        this.mOnClickListener = onRecyClingClickListener;
    }

    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    public int layout() {
        return C3715R.C3722layout.item_quota_balance;
    }

    public void convert(HLWBaseViewHolder hLWBaseViewHolder, MultiTypeData multiTypeData, final int i) {
        if (multiTypeData.getData() instanceof QuotaConversionWalletp) {
            final QuotaConversionWalletp quotaConversionWalletp = (QuotaConversionWalletp) multiTypeData.getData();
            hLWBaseViewHolder.setText(C3715R.C3720id.tv_balance, quotaConversionWalletp.getHandleBalance());
            final SwitchButton switchButton = (SwitchButton) hLWBaseViewHolder.getView(C3715R.C3720id.sb_user_auto_clear);
            hLWBaseViewHolder.getView(C3715R.C3720id.tv_btn).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.agent.mvp.adapter.provider.QuotaConversionBalanceProvider.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    QuotaConversionBalanceProvider.this.mOnClickListener.onSwitchData(switchButton.isChecked());
                }
            });
            if (!ChannelInfoMgr.getPaySwitch() || !SessionManager.getDefault().getSessionUser().isOpenWalletGoods()) {
                hLWBaseViewHolder.setGone(C3715R.C3720id.tv_recharge, false);
            } else {
                hLWBaseViewHolder.setGone(C3715R.C3720id.tv_recharge, true);
            }
            switchButton.setChecked(quotaConversionWalletp.isAutoTransfer());
            hLWBaseViewHolder.getView(C3715R.C3720id.tv_recycling).setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.agent.mvp.adapter.provider.QuotaConversionBalanceProvider.2
                @Override // com.common.use.delayclick.HOnClickListener
                public void onMultiClick(View view) {
                    QuotaConversionBalanceProvider.this.mOnClickListener.onRecyclingData(quotaConversionWalletp.getPlatformId(), i);
                }
            });
            hLWBaseViewHolder.getView(C3715R.C3720id.tv_recharge).setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.agent.mvp.adapter.provider.QuotaConversionBalanceProvider.3
                @Override // com.common.use.delayclick.HOnClickListener
                public void onMultiClick(View view) {
                    StartActivityUtils.promotionWalletBuy();
                }
            });
            hLWBaseViewHolder.addOnClickListener(C3715R.C3720id.iv_refresh);
        }
    }
}
