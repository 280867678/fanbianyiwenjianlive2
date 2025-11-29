package com.seven.movie.content.mvp.p075ui.adapter;

import android.view.View;
import android.widget.ImageView;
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
import com.seven.movie.content.C4386R;
import org.simple.eventbus.EventBus;

/* renamed from: com.seven.movie.content.mvp.ui.adapter.CollectNewAdapter */
/* loaded from: classes11.dex */
public class CollectNewAdapter extends HLWBaseAdapter<HEditBean<PVideoPage>, HLWBaseViewHolder> {
    private static final int NUM = 2;
    private HEditHelper hEditHelper;
    float divideWidth = 6.0f;
    float divideMiddle = 2.5f;

    public void sethEditHelper(HEditHelper hEditHelper) {
        this.hEditHelper = hEditHelper;
    }

    public CollectNewAdapter() {
        super(C4386R.C4393layout.item_av_edit);
    }

    public void onBindViewHolder(HLWBaseViewHolder hLWBaseViewHolder, int i) {
        super.onBindViewHolder((CollectNewAdapter) hLWBaseViewHolder, i);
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
        hLWBaseViewHolder.setImageUrl((ImageView) hLWBaseViewHolder.getView(C4386R.C4391id.iv_card_image), hEditBean.getData().getVodImgRs().getHorizontalLarge());
        hLWBaseViewHolder.setText(C4386R.C4391id.tv_card_title, StringUtils.emptyString(hEditBean.getData().getName()));
        hLWBaseViewHolder.setGone(C4386R.C4391id.rl_av_mask, this.hEditHelper.isEdit());
        hLWBaseViewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.content.mvp.ui.adapter.-$$Lambda$CollectNewAdapter$5p5xffr7GPBthYSxwF9LIAKtl58
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CollectNewAdapter.this.lambda$convert$0$CollectNewAdapter(hEditBean, view);
            }
        });
        bindEditHelper(hLWBaseViewHolder, hEditBean);
    }

    public /* synthetic */ void lambda$convert$0$CollectNewAdapter(HEditBean hEditBean, View view) {
        if (!this.hEditHelper.isEdit()) {
            EventBus.getDefault().post(Integer.valueOf(((PVideoPage) hEditBean.getData()).getId()), EventBusHub.PLAY_SCREEN.ENTRY_PLAY);
        }
    }

    public void bindEditHelper(HLWBaseViewHolder hLWBaseViewHolder, final HEditBean<PVideoPage> hEditBean) {
        if (this.hEditHelper != null) {
            final ImageView imageView = (ImageView) hLWBaseViewHolder.getView(C4386R.C4391id.img_edit);
            this.hEditHelper.bindItemView(imageView, hEditBean);
            hLWBaseViewHolder.getView(C4386R.C4391id.rl_av_mask).setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.content.mvp.ui.adapter.CollectNewAdapter.1
                @Override // com.common.use.delayclick.HOnClickListener
                public void onMultiClick(View view) {
                    CollectNewAdapter.this.hEditHelper.onEditOnClick(imageView, hEditBean);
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

    private void changeSelectState(View view, boolean z) {
        ImageView imageView = (ImageView) view;
        if (z) {
            imageView.setImageResource(C4386R.mipmap.common_tick_sel);
        } else {
            imageView.setImageResource(C4386R.mipmap.common_tick_nor_white);
        }
    }
}
