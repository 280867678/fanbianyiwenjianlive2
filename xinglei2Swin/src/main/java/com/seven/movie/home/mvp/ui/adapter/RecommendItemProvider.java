package com.seven.movie.home.mvp.ui.adapter;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.GridLayoutManager.LayoutParams;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.common.use.delayclick.HOnClickListener;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.commondata.entity.PagerData;
import com.seven.movie.commondata.entity.model.NewerHome.PlateItem;
import com.seven.movie.commonres.adapter.multihelper.MultiTypeItem;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonsdk.core.EventBusHub.PLAYER_CONTAINER;
import com.seven.movie.commonsdk.core.RouterHub.HomeComponent;
import com.seven.movie.home.R;
import com.seven.movie.home.mvp.presenter.HomePresenter;
import org.simple.eventbus.EventBus;

public class RecommendItemProvider extends BaseItemProvider<MultiTypeItem, HLWBaseViewHolder> {
    public int viewType() {
        return 1;
    }

    public int layout() {
        return R.layout.item_home_recommend;
    }

    public void convert(HLWBaseViewHolder hLWBaseViewHolder, MultiTypeItem multiTypeItem, int i) {
        hLWBaseViewHolder.itemView.setVisibility(multiTypeItem.getData() == null ? 4 : 0);
        if (multiTypeItem.getData() != 0) {
            final PlateItem plateItem = (PlateItem) multiTypeItem.getData();
            editHeight(hLWBaseViewHolder, multiTypeItem.isGroupFirstItem() != null ? 104 : 94);
            ImageView imageView = (ImageView) hLWBaseViewHolder.getView(R.id.iv_home_recommend_container);
            imageView.post(new -$$Lambda$RecommendItemProvider$Sc1y7pENHzR4w0E9wjkZbR1qP-U(new HImageConfig(this.mContext), imageView, plateItem));
            imageView.setOnClickListener(new HOnClickListener(1000) {
                public void onMultiClick(View view) {
                    view = (int) plateItem.getId();
                    Bundle bundle = new Bundle();
                    bundle.putInt(HomePresenter.ARGS_COLUMN_PLATE_ID, view);
                    EventBus.getDefault().post(new PagerData(HomeComponent.HOME_FRAGMENT, bundle), PLAYER_CONTAINER.INTO_ACTIVITY);
                }
            });
        }
    }

    void editHeight(HLWBaseViewHolder hLWBaseViewHolder, int i) {
        hLWBaseViewHolder = hLWBaseViewHolder.itemView;
        LayoutParams layoutParams = (LayoutParams) hLWBaseViewHolder.getLayoutParams();
        layoutParams.height = (int) DeviceUtils.dpToPixel(hLWBaseViewHolder.getContext(), (float) i);
        hLWBaseViewHolder.setLayoutParams(layoutParams);
    }
}
