package com.seven.movie.home.mvp.ui.adapter;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.common.use.delayclick.HOnClickListener;
import com.seven.movie.commondata.entity.model.NewerHome.VodItem;
import com.seven.movie.commonres.adapter.multihelper.MultiTypeItem;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.EventBusHub.PLAY_SCREEN;
import com.seven.movie.home.R;
import com.seven.movie.home.mvp.listener.GameListener;
import org.simple.eventbus.EventBus;

public class NewItemProvider extends BaseItemProvider<MultiTypeItem, HLWBaseViewHolder> {
    private GameListener gameListener;
    int itemType = 2;

    public NewItemProvider(int i) {
        this.itemType = i;
    }

    public int viewType() {
        return this.itemType;
    }

    public int layout() {
        return R.layout.item_home_newer;
    }

    public void convert(HLWBaseViewHolder hLWBaseViewHolder, MultiTypeItem multiTypeItem, int i) {
        hLWBaseViewHolder.itemView.setVisibility(multiTypeItem.getData() == null ? 4 : 0);
        if (multiTypeItem.getData() != 0) {
            final VodItem vodItem = (VodItem) multiTypeItem.getData();
            hLWBaseViewHolder.setText(R.id.tv_home_newer_container, vodItem.getName());
            ImageView imageView = (ImageView) hLWBaseViewHolder.getView(R.id.iv_home_newer_container);
            HImageConfig hImageConfig = new HImageConfig(this.mContext);
            hImageConfig.providerPlaceholderPosterVertical();
            hImageConfig.loadRounderImage(imageView, vodItem.getVodImgRs().getHorizontalLarge(), 2);
            if (TextUtils.isEmpty(vodItem.getVodImgRs().getHorizontalPath())) {
                hLWBaseViewHolder.setGone(R.id.iv_label, false);
            } else {
                hLWBaseViewHolder.setGone(R.id.iv_label, true);
                hImageConfig.loadImg((ImageView) hLWBaseViewHolder.getView(R.id.iv_label), vodItem.getVodImgRs().getHorizontalPath());
            }
            imageView.setOnClickListener(new HOnClickListener(1000) {
                public void onMultiClick(View view) {
                    NewItemProvider.this.openVideoPlay((int) vodItem.getId());
                }
            });
            hLWBaseViewHolder.setText(R.id.tv_home_video_duration, vodItem.getDurationData());
        }
    }

    private void openVideoPlay(int i) {
        EventBus.getDefault().post(Boolean.valueOf(true), EventBusHub.SEARCH_RESULT);
        EventBus.getDefault().post(Integer.valueOf(i), PLAY_SCREEN.ENTRY_PLAY);
    }
}
