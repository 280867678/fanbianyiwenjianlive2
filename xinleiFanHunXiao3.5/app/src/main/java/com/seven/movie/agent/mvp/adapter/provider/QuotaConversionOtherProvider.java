package com.seven.movie.agent.mvp.adapter.provider;

import android.text.TextUtils;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.common.use.util.StringUtils;
import com.seven.movie.agent.C3715R;
import com.seven.movie.agent.mvp.model.req.MultiTypeData;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonres.utils.TimesUtils;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.wallet.bean.QuotaConversionWalletp;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes9.dex */
public class QuotaConversionOtherProvider extends BaseItemProvider<MultiTypeData, HLWBaseViewHolder> {
    private List<Integer> bgs = Arrays.asList(Integer.valueOf(C3715R.mipmap.game_convert_bg_1), Integer.valueOf(C3715R.mipmap.game_convert_bg_2), Integer.valueOf(C3715R.mipmap.game_convert_bg_3), Integer.valueOf(C3715R.mipmap.game_convert_bg_4));
    private int platformId;

    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    public int viewType() {
        return 4;
    }

    public QuotaConversionOtherProvider(int i) {
        this.platformId = i;
    }

    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    public int layout() {
        return C3715R.C3722layout.item_quota_other;
    }

    public void convert(HLWBaseViewHolder hLWBaseViewHolder, MultiTypeData multiTypeData, int i) {
        if (multiTypeData.getData() instanceof QuotaConversionWalletp) {
            QuotaConversionWalletp quotaConversionWalletp = (QuotaConversionWalletp) multiTypeData.getData();
            if (this.platformId == quotaConversionWalletp.getPlatformId()) {
                if (quotaConversionWalletp.isAutoTransfer()) {
                    hLWBaseViewHolder.setTextColor(C3715R.C3720id.tv_transfer_into, ContextCompat.getColor(this.mContext, C3715R.C3718color.white_transparent_50));
                    hLWBaseViewHolder.setBackgroundRes(C3715R.C3720id.tv_transfer_into, C3715R.C3719drawable.tv_quota_bg_selector);
                } else {
                    hLWBaseViewHolder.setBackgroundRes(C3715R.C3720id.tv_transfer_into, C3715R.C3719drawable.tv_quota_select_bg);
                    hLWBaseViewHolder.setTextColor(C3715R.C3720id.tv_transfer_into, ContextCompat.getColor(this.mContext, C3715R.C3718color.text_title));
                }
                ((ImageView) hLWBaseViewHolder.getView(C3715R.C3720id.iv_game)).setVisibility(0);
            } else {
                hLWBaseViewHolder.setGone(C3715R.C3720id.iv_game, false);
                hLWBaseViewHolder.setTextColor(C3715R.C3720id.tv_transfer_into, ContextCompat.getColor(this.mContext, !quotaConversionWalletp.isAutoTransfer() ? C3715R.C3718color.public_white : C3715R.C3718color.white_transparent_50));
                hLWBaseViewHolder.setBackgroundRes(C3715R.C3720id.tv_transfer_into, C3715R.C3719drawable.tv_quota_bg_selector);
            }
            long longValue = quotaConversionWalletp.getUpgradeStartTime().longValue() * 1000;
            long longValue2 = quotaConversionWalletp.getUpgradeEndTime().longValue() * 1000;
            long diffServerTime = SessionManager.getDefault().getDiffServerTime() * 1000;
            boolean z = true;
            if (diffServerTime - longValue < 0 || longValue2 - diffServerTime < 0) {
                hLWBaseViewHolder.setGone(C3715R.C3720id.tv_maintain_time, false);
            } else {
                String hMSTime = TimesUtils.getHMSTime(longValue);
                String hMSTime2 = TimesUtils.getHMSTime(longValue2);
                hLWBaseViewHolder.setGone(C3715R.C3720id.tv_maintain_time, true);
                int i2 = C3715R.C3720id.tv_maintain_time;
                hLWBaseViewHolder.setText(i2, "预计维护时间(" + hMSTime + "至" + hMSTime2 + ")");
            }
            hLWBaseViewHolder.setEnabled(C3715R.C3720id.tv_transfer_into, !quotaConversionWalletp.isAutoTransfer());
            if (!TextUtils.isEmpty(quotaConversionWalletp.getIconUrl())) {
                hLWBaseViewHolder.setGone(C3715R.C3720id.cv_head, true);
                hLWBaseViewHolder.setImageUrl(C3715R.C3720id.cv_head, quotaConversionWalletp.getIconUrl());
            } else {
                hLWBaseViewHolder.setGone(C3715R.C3720id.cv_head, false);
            }
            hLWBaseViewHolder.setText(C3715R.C3720id.tv_balance, quotaConversionWalletp.getHandleBalance());
            hLWBaseViewHolder.setText(C3715R.C3720id.tv_name, StringUtils.emptyString(quotaConversionWalletp.getPlatformName()));
            hLWBaseViewHolder.addOnClickListener(C3715R.C3720id.iv_refresh).addOnClickListener(C3715R.C3720id.tv_transfer_into).addOnClickListener(C3715R.C3720id.tv_transfer_out);
            hLWBaseViewHolder.setGone(C3715R.C3720id.tv_tips, quotaConversionWalletp.isRefreshError());
            int i3 = C3715R.C3720id.ll_bg;
            List<Integer> list = this.bgs;
            hLWBaseViewHolder.setBackgroundRes(i3, list.get((i - 1) % list.size()).intValue());
            int i4 = C3715R.C3720id.tv_transfer_out;
            if (quotaConversionWalletp.getBalance() == 0 || quotaConversionWalletp.isAutoTransfer()) {
                z = false;
            }
            hLWBaseViewHolder.setEnabled(i4, z);
        }
    }
}
