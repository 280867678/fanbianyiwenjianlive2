package com.seven.movie.svideo.mvp.p109ui.adpter;

import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.common.use.delayclick.HOnClickListener;
import com.common.use.util.StringUtils;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.common.helper.HEditHelper;
import com.seven.movie.common.mvp.model.entity.HEditBean;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.content.bean.PVideoPage;
import com.seven.movie.svideo.C5609R;
import org.simple.eventbus.EventBus;

/* renamed from: com.seven.movie.svideo.mvp.ui.adpter.SvCollectNewAdapter */
/* loaded from: classes5.dex */
public class SvCollectNewAdapter extends HLWBaseAdapter<HEditBean<PVideoPage>, HLWBaseViewHolder> {
    private static final int NUM = 2;
    private HEditHelper hEditHelper;
    float divideWidth = 6.0f;
    float divideMiddle = 2.5f;

    public void sethEditHelper(HEditHelper hEditHelper) {
        this.hEditHelper = hEditHelper;
    }

    public SvCollectNewAdapter() {
        super(C5609R.C5616layout.item_av_edit);
    }

    public void onBindViewHolder(HLWBaseViewHolder hLWBaseViewHolder, int i) {
        super.onBindViewHolder((SvCollectNewAdapter) hLWBaseViewHolder, i);
        int headerLayoutCount = i - getHeaderLayoutCount();
        if (getRecyclerView().getLayoutManager() instanceof GridLayoutManager) {
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) hLWBaseViewHolder.itemView.getLayoutParams();
            if (headerLayoutCount >= 0) {
                int i2 = headerLayoutCount % 2;
                if (i2 == 0) {
                    layoutParams.setMarginStart((int) DeviceUtils.dpToPixel(this.mContext, this.divideWidth * 2.0f));
                    layoutParams.setMarginEnd((int) DeviceUtils.dpToPixel(this.mContext, this.divideMiddle));
                } else if (i2 == 1) {
                    layoutParams.setMarginStart((int) DeviceUtils.dpToPixel(this.mContext, this.divideMiddle));
                    layoutParams.setMarginEnd((int) DeviceUtils.dpToPixel(this.mContext, this.divideWidth * 2.0f));
                } else {
                    layoutParams.setMarginStart((int) DeviceUtils.dpToPixel(this.mContext, this.divideMiddle));
                    layoutParams.setMarginEnd((int) DeviceUtils.dpToPixel(this.mContext, this.divideMiddle));
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(HLWBaseViewHolder hLWBaseViewHolder, final HEditBean<PVideoPage> hEditBean) {
        hLWBaseViewHolder.setImageUrl((ImageView) hLWBaseViewHolder.getView(C5609R.C5614id.iv_card_image), hEditBean.getData().getVodImgRs().getHorizontalLarge());
        hLWBaseViewHolder.setText(C5609R.C5614id.tv_card_title, StringUtils.emptyString(hEditBean.getData().getName()));
        hLWBaseViewHolder.setGone(C5609R.C5614id.rl_av_mask, this.hEditHelper.isEdit());
        hLWBaseViewHolder.setGone(C5609R.C5614id.iv_vip, hEditBean.getData().isFree());
        hLWBaseViewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.svideo.mvp.ui.adpter.-$$Lambda$SvCollectNewAdapter$-BMQQ7aPEafCRIWU13kF_PXIDDQ
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SvCollectNewAdapter.this.lambda$convert$0$SvCollectNewAdapter(hEditBean, view);
            }
        });
        bindEditHelper(hLWBaseViewHolder, hEditBean);
    }

    public /* synthetic */ void lambda$convert$0$SvCollectNewAdapter(HEditBean hEditBean, View view) {
        if (!this.hEditHelper.isEdit()) {
            EventBus.getDefault().post(Integer.valueOf(((PVideoPage) hEditBean.getData()).getId()), EventBusHub.PLAY_SCREEN.ENTRY_PLAY);
        }
    }

    public void bindEditHelper(HLWBaseViewHolder hLWBaseViewHolder, final HEditBean<PVideoPage> hEditBean) {
        HEditHelper hEditHelper = this.hEditHelper;
        if (hEditHelper != null && hEditHelper.isEdit()) {
            final ImageView imageView = (ImageView) hLWBaseViewHolder.getView(C5609R.C5614id.img_edit);
            changeEditState(imageView, this.hEditHelper.isEdit());
            changeSelectState(imageView, hEditBean.isSelect());
            ((RelativeLayout) hLWBaseViewHolder.getView(C5609R.C5614id.rl_poster_container)).setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.svideo.mvp.ui.adpter.SvCollectNewAdapter.1
                @Override // com.common.use.delayclick.HOnClickListener
                public void onMultiClick(View view) {
                    HEditBean hEditBean2 = hEditBean;
                    hEditBean2.setSelect(!hEditBean2.isSelect());
                    SvCollectNewAdapter.this.changeSelectState(imageView, hEditBean.isSelect());
                    SvCollectNewAdapter.this.hEditHelper.bindItemClick();
                }
            });
        }
    }

    private void changeEditState(View view, boolean z) {
        if (z) {
            view.setVisibility(0);
        } else {
            view.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void changeSelectState(View view, boolean z) {
        ImageView imageView = (ImageView) view;
        if (z) {
            imageView.setImageResource(C5609R.mipmap.common_tick_sel);
        } else {
            imageView.setImageResource(C5609R.mipmap.common_tick_nor_white);
        }
    }
}
