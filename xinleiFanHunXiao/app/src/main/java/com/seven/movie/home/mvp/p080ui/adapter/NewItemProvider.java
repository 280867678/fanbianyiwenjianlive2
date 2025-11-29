package com.seven.movie.home.mvp.p080ui.adapter;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.common.use.delayclick.HOnClickListener;
import com.seven.movie.commondata.entity.model.NewerHome;
import com.seven.movie.commonres.adapter.multihelper.MultiTypeItem;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.home.C4540R;
import com.seven.movie.home.mvp.listener.GameListener;
import org.simple.eventbus.EventBus;

/* renamed from: com.seven.movie.home.mvp.ui.adapter.NewItemProvider */
/* loaded from: classes12.dex */
public class NewItemProvider extends BaseItemProvider<MultiTypeItem, HLWBaseViewHolder> {
    private GameListener gameListener;
    int itemType;

    public NewItemProvider(int i) {
        this.itemType = 2;
        this.itemType = i;
    }

    public NewItemProvider() {
        this.itemType = 2;
    }

    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    public int viewType() {
        return this.itemType;
    }

    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    public int layout() {
        return C4540R.C4547layout.item_home_newer;
    }

    public void convert(HLWBaseViewHolder hLWBaseViewHolder, MultiTypeItem multiTypeItem, int i) {
        hLWBaseViewHolder.itemView.setVisibility(multiTypeItem.getData() == null ? 4 : 0);
        if (multiTypeItem.getData() != null) {
            final NewerHome.VodItem vodItem = (NewerHome.VodItem) multiTypeItem.getData();
            hLWBaseViewHolder.setText(C4540R.C4545id.tv_home_newer_container, vodItem.getName());
            ImageView imageView = (ImageView) hLWBaseViewHolder.getView(C4540R.C4545id.iv_home_newer_container);
            HImageConfig hImageConfig = new HImageConfig(this.mContext);
            hImageConfig.providerPlaceholderPosterVertical();
            hImageConfig.loadRounderImage(imageView, vodItem.getVodImgRs().getHorizontalLarge(), 2);
            if (!TextUtils.isEmpty(vodItem.getVodImgRs().getHorizontalPath())) {
                hLWBaseViewHolder.setGone(C4540R.C4545id.iv_label, true);
                hImageConfig.loadImg((ImageView) hLWBaseViewHolder.getView(C4540R.C4545id.iv_label), vodItem.getVodImgRs().getHorizontalPath());
            } else {
                hLWBaseViewHolder.setGone(C4540R.C4545id.iv_label, false);
            }
            imageView.setOnClickListener(new HOnClickListener(1000) { // from class: com.seven.movie.home.mvp.ui.adapter.NewItemProvider.1
                @Override // com.common.use.delayclick.HOnClickListener
                public void onMultiClick(View view) {
                    NewItemProvider.this.openVideoPlay((int) vodItem.getId());
                }
            });
            hLWBaseViewHolder.setText(C4540R.C4545id.tv_home_video_duration, vodItem.getDurationData());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void openVideoPlay(int i) {
        EventBus.getDefault().post(true, EventBusHub.SEARCH_RESULT);
        EventBus.getDefault().post(Integer.valueOf(i), EventBusHub.PLAY_SCREEN.ENTRY_PLAY);
    }
}
