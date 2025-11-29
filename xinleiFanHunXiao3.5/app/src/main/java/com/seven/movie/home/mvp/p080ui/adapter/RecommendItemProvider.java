package com.seven.movie.home.mvp.p080ui.adapter;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.GridLayoutManager;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.common.use.delayclick.HOnClickListener;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.commondata.entity.PagerData;
import com.seven.movie.commondata.entity.model.NewerHome;
import com.seven.movie.commonres.adapter.multihelper.MultiTypeItem;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.home.C4541R;
import com.seven.movie.home.mvp.presenter.HomePresenter;
import org.simple.eventbus.EventBus;

/* renamed from: com.seven.movie.home.mvp.ui.adapter.RecommendItemProvider */
/* loaded from: classes12.dex */
public class RecommendItemProvider extends BaseItemProvider<MultiTypeItem, HLWBaseViewHolder> {
    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    public int viewType() {
        return 1;
    }

    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    public int layout() {
        return C4541R.C4548layout.item_home_recommend;
    }

    public void convert(HLWBaseViewHolder hLWBaseViewHolder, MultiTypeItem multiTypeItem, int i) {
        hLWBaseViewHolder.itemView.setVisibility(multiTypeItem.getData() == null ? 4 : 0);
        if (multiTypeItem.getData() != null) {
            final NewerHome.PlateItem plateItem = (NewerHome.PlateItem) multiTypeItem.getData();
            editHeight(hLWBaseViewHolder, multiTypeItem.isGroupFirstItem() ? 104 : 94);
            final ImageView imageView = (ImageView) hLWBaseViewHolder.getView(C4541R.C4546id.iv_home_recommend_container);
            final HImageConfig hImageConfig = new HImageConfig(this.mContext);
            imageView.post(new Runnable() { // from class: com.seven.movie.home.mvp.ui.adapter.-$$Lambda$RecommendItemProvider$Sc1y7pENHzR4w0E9wjkZbR1qP-U
                @Override // java.lang.Runnable
                public final void run() {
                    HImageConfig.this.loadRounderImage(imageView, plateItem.getRecommendCover(), 2);
                }
            });
            imageView.setOnClickListener(new HOnClickListener(1000) { // from class: com.seven.movie.home.mvp.ui.adapter.RecommendItemProvider.1
                @Override // com.common.use.delayclick.HOnClickListener
                public void onMultiClick(View view) {
                    int id = (int) plateItem.getId();
                    Bundle bundle = new Bundle();
                    bundle.putInt(HomePresenter.ARGS_COLUMN_PLATE_ID, id);
                    EventBus.getDefault().post(new PagerData(RouterHub.HomeComponent.HOME_FRAGMENT, bundle), EventBusHub.PLAYER_CONTAINER.INTO_ACTIVITY);
                }
            });
        }
    }

    void editHeight(HLWBaseViewHolder hLWBaseViewHolder, int i) {
        View view = hLWBaseViewHolder.itemView;
        GridLayoutManager.LayoutParams layoutParams = (GridLayoutManager.LayoutParams) view.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) layoutParams).height = (int) DeviceUtils.dpToPixel(view.getContext(), i);
        view.setLayoutParams(layoutParams);
    }
}
