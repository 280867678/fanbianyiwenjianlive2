package com.seven.movie.user.mvp.adapter;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.common.use.delayclick.HOnClickListener;
import com.common.use.util.StringUtils;
import com.common.use.util.TimeUtils;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.common.helper.HEditHelper;
import com.seven.movie.common.mvp.model.entity.HEditBean;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.content.bean.PVideoPage;
import com.seven.movie.user.C5753R;
import org.simple.eventbus.EventBus;

/* loaded from: classes6.dex */
public class HistoryAdapter extends HLWBaseAdapter<HEditBean<PVideoPage>, HLWBaseViewHolder> {
    private HEditHelper hEditHelper;

    public HistoryAdapter(int i) {
        super(i);
    }

    public void sethEditHelper(HEditHelper hEditHelper) {
        this.hEditHelper = hEditHelper;
    }

    public void onBindViewHolder(HLWBaseViewHolder hLWBaseViewHolder, int i) {
        super.onBindViewHolder((HistoryAdapter) hLWBaseViewHolder, i);
        int headerLayoutCount = i - getHeaderLayoutCount();
        if (getRecyclerView().getLayoutManager() instanceof GridLayoutManager) {
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) hLWBaseViewHolder.itemView.getLayoutParams();
            if (headerLayoutCount < 0) {
                return;
            }
            if (headerLayoutCount % 2 == 0) {
                layoutParams.setMarginStart((int) DeviceUtils.dpToPixel(this.mContext, 12.0f));
                layoutParams.setMarginEnd((int) DeviceUtils.dpToPixel(this.mContext, 2.5f));
                return;
            }
            layoutParams.setMarginStart((int) DeviceUtils.dpToPixel(this.mContext, 2.5f));
            layoutParams.setMarginEnd((int) DeviceUtils.dpToPixel(this.mContext, 12.0f));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(HLWBaseViewHolder hLWBaseViewHolder, final HEditBean<PVideoPage> hEditBean) {
        if (this.hEditHelper != null) {
            final ImageView imageView = (ImageView) hLWBaseViewHolder.getView(C5753R.C5758id.img_edit);
            this.hEditHelper.bindItemView(imageView, hEditBean);
            hLWBaseViewHolder.getView(C5753R.C5758id.rl_av_mask).setOnClickListener(new HOnClickListener(100) { // from class: com.seven.movie.user.mvp.adapter.HistoryAdapter.1
                @Override // com.common.use.delayclick.HOnClickListener
                public void onMultiClick(View view) {
                    HistoryAdapter.this.hEditHelper.onEditOnClick(imageView, hEditBean);
                }
            });
        }
        final PVideoPage data = hEditBean.getData();
        hLWBaseViewHolder.getmHImageConfig().providerSmallAvatar();
        hLWBaseViewHolder.setText(C5753R.C5758id.tv_card_title, StringUtils.emptyString(data.getName()));
        hLWBaseViewHolder.setGone(C5753R.C5758id.rl_av_mask, this.hEditHelper.isEdit());
        if (hEditBean.getData().isIsFree() == 0) {
            hLWBaseViewHolder.setGone(C5753R.C5758id.iv_vip, true);
            hLWBaseViewHolder.setImageResource(C5753R.C5758id.iv_vip, C5753R.mipmap.home_cover_tag_free);
        } else if (hEditBean.getData().isIsFree() == 2) {
            hLWBaseViewHolder.setGone(C5753R.C5758id.iv_vip, true);
            hLWBaseViewHolder.setImageResource(C5753R.C5758id.iv_vip, C5753R.mipmap.home_cover_tag_pay);
        } else {
            hLWBaseViewHolder.setGone(C5753R.C5758id.iv_vip, false);
        }
        hLWBaseViewHolder.setText(C5753R.C5758id.tv_time, TimeUtils.stringForTime(data.getDuration() * 1000));
        ImageView imageView2 = (ImageView) hLWBaseViewHolder.getView(C5753R.C5758id.iv_card_image);
        if (!(data.getVodImgRs() == null || data.getVodImgRs().getHorizontalLarge() == null)) {
            hLWBaseViewHolder.setImageUrl(imageView2, data.getVodImgRs().getHorizontalLarge(), false);
        }
        ImageView imageView3 = (ImageView) hLWBaseViewHolder.getView(C5753R.C5758id.iv_label);
        if (!TextUtils.isEmpty(data.getHorizontalLabelUrl())) {
            imageView3.setVisibility(0);
            hLWBaseViewHolder.setImageUrl(imageView3, data.getHorizontalLabelUrl(), false);
        } else {
            imageView3.setVisibility(8);
        }
        if (!this.hEditHelper.isEdit()) {
            hLWBaseViewHolder.setOnClickListener(C5753R.C5758id.ll_root, new HOnClickListener() { // from class: com.seven.movie.user.mvp.adapter.HistoryAdapter.2
                @Override // com.common.use.delayclick.HOnClickListener
                public void onMultiClick(View view) {
                    EventBus.getDefault().post(Integer.valueOf(data.getId()), EventBusHub.PLAY_SCREEN.ENTRY_PLAY);
                }
            });
        }
    }
}
