package com.seven.movie.actress.mvp.p059ui.adapter;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.common.use.delayclick.HOnClickListener;
import com.common.use.util.StringUtils;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.actress.C3635R;
import com.seven.movie.common.C3955R;
import com.seven.movie.common.helper.HEditHelper;
import com.seven.movie.common.mvp.model.entity.HEditBean;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.actress.bean.PActress;
import de.hdodenhof.circleimageview.CircleImageView;

/* renamed from: com.seven.movie.actress.mvp.ui.adapter.MovieAvatarCollectionAdapter */
/* loaded from: classes8.dex */
public class MovieAvatarCollectionAdapter extends HLWBaseAdapter<HEditBean<PActress>, HLWBaseViewHolder> {
    private static final int NUM = 4;
    float divideWidth = 6.0f;
    private HEditHelper hEditHelper;

    public void sethEditHelper(HEditHelper hEditHelper) {
        this.hEditHelper = hEditHelper;
    }

    public MovieAvatarCollectionAdapter() {
        super(C3635R.C3642layout.item_movie_avater);
    }

    public void onBindViewHolder(HLWBaseViewHolder hLWBaseViewHolder, int i) {
        super.onBindViewHolder((MovieAvatarCollectionAdapter) hLWBaseViewHolder, i);
        int headerLayoutCount = i - getHeaderLayoutCount();
        if (getRecyclerView().getLayoutManager() instanceof GridLayoutManager) {
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) hLWBaseViewHolder.itemView.getLayoutParams();
            if (headerLayoutCount != -1) {
                int i2 = headerLayoutCount % 4;
                if (i2 == 0) {
                    layoutParams.setMarginStart((int) DeviceUtils.dpToPixel(this.mContext, this.divideWidth * 2.0f));
                    layoutParams.setMarginEnd((int) DeviceUtils.dpToPixel(this.mContext, this.divideWidth));
                } else if (i2 == 3) {
                    layoutParams.setMarginStart((int) DeviceUtils.dpToPixel(this.mContext, this.divideWidth));
                    layoutParams.setMarginEnd((int) DeviceUtils.dpToPixel(this.mContext, this.divideWidth * 2.0f));
                } else {
                    layoutParams.setMarginStart((int) DeviceUtils.dpToPixel(this.mContext, this.divideWidth));
                    layoutParams.setMarginEnd((int) DeviceUtils.dpToPixel(this.mContext, this.divideWidth));
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(HLWBaseViewHolder hLWBaseViewHolder, final HEditBean<PActress> hEditBean) {
        hLWBaseViewHolder.setImageUrl((ImageView) ((CircleImageView) hLWBaseViewHolder.getView(C3635R.C3640id.iv_head)), hEditBean.getData().getHeadImg());
        hLWBaseViewHolder.setText(C3635R.C3640id.tv_name, StringUtils.emptyString(hEditBean.getData().getName()));
        hLWBaseViewHolder.setGone(C3635R.C3640id.rl_movie_avatar_bg, this.hEditHelper.isEdit());
        hLWBaseViewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.actress.mvp.ui.adapter.-$$Lambda$MovieAvatarCollectionAdapter$1OYaqHkHQYu5NFqxrl3B7q13jB0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MovieAvatarCollectionAdapter.this.lambda$convert$0$MovieAvatarCollectionAdapter(hEditBean, view);
            }
        });
        bindEditHelper(hLWBaseViewHolder, hEditBean);
    }

    public /* synthetic */ void lambda$convert$0$MovieAvatarCollectionAdapter(HEditBean hEditBean, View view) {
        if (!this.hEditHelper.isEdit()) {
            Bundle bundle = new Bundle();
            PActress pActress = (PActress) hEditBean.getData();
            pActress.setModuleType(2);
            bundle.putParcelable(EventBusHub.ARGS_ACTRESS_INFO, pActress);
            StartActivityUtils.startActressDetail(bundle);
        }
    }

    public void bindEditHelper(HLWBaseViewHolder hLWBaseViewHolder, final HEditBean<PActress> hEditBean) {
        if (this.hEditHelper != null) {
            final ImageView imageView = (ImageView) hLWBaseViewHolder.getView(C3635R.C3640id.iv_select);
            this.hEditHelper.bindItemView(imageView, hEditBean);
            hLWBaseViewHolder.getView(C3635R.C3640id.rl_movie_avatar_bg).setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.actress.mvp.ui.adapter.MovieAvatarCollectionAdapter.1
                @Override // com.common.use.delayclick.HOnClickListener
                public void onMultiClick(View view) {
                    MovieAvatarCollectionAdapter.this.hEditHelper.onEditOnClick(imageView, hEditBean);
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
            imageView.setImageResource(C3635R.mipmap.common_tick_sel);
        } else {
            imageView.setImageResource(C3955R.mipmap.common_tick_nor_white);
        }
    }
}
