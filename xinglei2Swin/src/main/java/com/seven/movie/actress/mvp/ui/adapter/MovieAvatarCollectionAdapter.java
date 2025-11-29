package com.seven.movie.actress.mvp.ui.adapter;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView.LayoutParams;
import com.common.use.delayclick.HOnClickListener;
import com.common.use.util.StringUtils;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.actress.R;
import com.seven.movie.common.helper.HEditHelper;
import com.seven.movie.common.mvp.model.entity.HEditBean;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.actress.bean.PActress;
import de.hdodenhof.circleimageview.CircleImageView;

public class MovieAvatarCollectionAdapter extends HLWBaseAdapter<HEditBean<PActress>, HLWBaseViewHolder> {
    private static final int NUM = 4;
    float divideWidth = 6.0f;
    private HEditHelper hEditHelper;

    public void sethEditHelper(HEditHelper hEditHelper) {
        this.hEditHelper = hEditHelper;
    }

    public MovieAvatarCollectionAdapter() {
        super(R.layout.item_movie_avater);
    }

    public void onBindViewHolder(HLWBaseViewHolder hLWBaseViewHolder, int i) {
        super.onBindViewHolder(hLWBaseViewHolder, i);
        i -= getHeaderLayoutCount();
        if (getRecyclerView().getLayoutManager() instanceof GridLayoutManager) {
            LayoutParams layoutParams = (LayoutParams) hLWBaseViewHolder.itemView.getLayoutParams();
            if (i != -1) {
                i %= 4;
                if (i == 0) {
                    layoutParams.setMarginStart((int) DeviceUtils.dpToPixel(this.mContext, this.divideWidth * 2.0f));
                    layoutParams.setMarginEnd((int) DeviceUtils.dpToPixel(this.mContext, this.divideWidth));
                } else if (i == 3) {
                    layoutParams.setMarginStart((int) DeviceUtils.dpToPixel(this.mContext, this.divideWidth));
                    layoutParams.setMarginEnd((int) DeviceUtils.dpToPixel(this.mContext, this.divideWidth * 2.0f));
                } else {
                    layoutParams.setMarginStart((int) DeviceUtils.dpToPixel(this.mContext, this.divideWidth));
                    layoutParams.setMarginEnd((int) DeviceUtils.dpToPixel(this.mContext, this.divideWidth));
                }
            }
        }
    }

    protected void convert(HLWBaseViewHolder hLWBaseViewHolder, HEditBean<PActress> hEditBean) {
        hLWBaseViewHolder.setImageUrl((CircleImageView) hLWBaseViewHolder.getView(R.id.iv_head), ((PActress) hEditBean.getData()).getHeadImg());
        hLWBaseViewHolder.setText(R.id.tv_name, StringUtils.emptyString(((PActress) hEditBean.getData()).getName()));
        hLWBaseViewHolder.setGone(R.id.rl_movie_avatar_bg, this.hEditHelper.isEdit());
        hLWBaseViewHolder.itemView.setOnClickListener(new -$$Lambda$MovieAvatarCollectionAdapter$1OYaqHkHQYu5NFqxrl3B7q13jB0(this, hEditBean));
        bindEditHelper(hLWBaseViewHolder, hEditBean);
    }

    public /* synthetic */ void lambda$convert$0$MovieAvatarCollectionAdapter(HEditBean hEditBean, View view) {
        if (this.hEditHelper.isEdit() == null) {
            view = new Bundle();
            PActress pActress = (PActress) hEditBean.getData();
            pActress.setModuleType(2);
            view.putParcelable(EventBusHub.ARGS_ACTRESS_INFO, pActress);
            StartActivityUtils.startActressDetail(view);
        }
    }

    public void bindEditHelper(HLWBaseViewHolder hLWBaseViewHolder, final HEditBean<PActress> hEditBean) {
        if (this.hEditHelper != null) {
            final ImageView imageView = (ImageView) hLWBaseViewHolder.getView(R.id.iv_select);
            this.hEditHelper.bindItemView(imageView, hEditBean);
            hLWBaseViewHolder.getView(R.id.rl_movie_avatar_bg).setOnClickListener(new HOnClickListener() {
                public void onMultiClick(View view) {
                    MovieAvatarCollectionAdapter.this.hEditHelper.onEditOnClick(imageView, hEditBean);
                }
            });
        }
    }

    private void changeEditState(View view, boolean z) {
        if (z) {
            view.setVisibility(false);
        } else {
            view.setVisibility(true);
        }
    }

    private void changeSelectState(View view, boolean z) {
        ImageView imageView = (ImageView) view;
        if (z) {
            imageView.setImageResource(R.mipmap.common_tick_sel);
        } else {
            imageView.setImageResource(com.seven.movie.common.R.mipmap.common_tick_nor_white);
        }
    }
}
