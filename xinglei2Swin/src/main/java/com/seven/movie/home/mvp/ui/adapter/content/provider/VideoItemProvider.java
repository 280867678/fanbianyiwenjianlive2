package com.seven.movie.home.mvp.ui.adapter.content.provider;

import android.util.Log;
import android.widget.ImageView;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.seven.movie.commonres.adapter.multihelper.MultiTypeItem;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.EventBusHub.PLAY_SCREEN;
import com.seven.movie.home.R;
import com.seven.movie.home.mvp.model.entity.rep.ModuleVod;
import com.seven.movie.home.mvp.model.entity.rep.VodImgRs;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.EventBus;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\"\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\nH\u0016J\u0017\u0010\f\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0002\u0010\u000eJ\b\u0010\u000f\u001a\u00020\nH\u0016¨\u0006\u0010"}, d2 = {"Lcom/seven/movie/home/mvp/ui/adapter/content/provider/VideoItemProvider;", "Lcom/chad/library/adapter/base/provider/BaseItemProvider;", "Lcom/seven/movie/commonres/adapter/multihelper/MultiTypeItem;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "()V", "convert", "", "holder", "data", "p2", "", "layout", "openVideoPlay", "videoId", "(Ljava/lang/Integer;)V", "viewType", "module_home_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class VideoItemProvider extends BaseItemProvider<MultiTypeItem, HLWBaseViewHolder> {
    public int viewType() {
        return 6;
    }

    public int layout() {
        return R.layout.item_home_newer;
    }

    public void convert(@NotNull HLWBaseViewHolder hLWBaseViewHolder, @Nullable MultiTypeItem multiTypeItem, int i) {
        Intrinsics.checkNotNullParameter(hLWBaseViewHolder, "holder");
        i = hLWBaseViewHolder.itemView;
        Intrinsics.checkNotNullExpressionValue(i, "holder.itemView");
        Object obj = null;
        i.setVisibility((multiTypeItem != null ? multiTypeItem.getData() : null) == null ? 4 : 0);
        if (multiTypeItem != null) {
            ModuleVod moduleVod = (ModuleVod) multiTypeItem.getData();
            if (moduleVod != null) {
                Object obj2;
                i = moduleVod.getName();
                if (i != 0) {
                    hLWBaseViewHolder.setText(R.id.tv_home_newer_container, i);
                }
                i = moduleVod.getDuration();
                if (i != 0) {
                    hLWBaseViewHolder.setText(R.id.tv_home_video_duration, i);
                }
                i = new HImageConfig(this.mContext);
                i.providerPlaceholderPosterVertical();
                VodImgRs vodImgRs = moduleVod.getVodImgRs();
                if (vodImgRs != null) {
                    String horizontalLarge = vodImgRs.getHorizontalLarge();
                    if (horizontalLarge != null) {
                        i.loadRounderImage((ImageView) hLWBaseViewHolder.getView(R.id.iv_home_newer_container), horizontalLarge, 4);
                    }
                }
                vodImgRs = moduleVod.getVodImgRs();
                if (vodImgRs != null) {
                    obj = vodImgRs.getHorizontalPath();
                }
                if (obj != null) {
                    if (obj.length() != 0) {
                        obj2 = null;
                        if (obj2 == null) {
                            hLWBaseViewHolder.setGone(R.id.iv_label, false);
                        } else {
                            hLWBaseViewHolder.setGone(R.id.iv_label, true);
                            i.loadImg((ImageView) hLWBaseViewHolder.getView(R.id.iv_label), obj);
                        }
                        hLWBaseViewHolder.getView(R.id.iv_home_newer_container).setOnClickListener(new VideoItemProvider$convert$$inlined$let$lambda$1(moduleVod, this, hLWBaseViewHolder));
                    }
                }
                obj2 = 1;
                if (obj2 == null) {
                    hLWBaseViewHolder.setGone(R.id.iv_label, true);
                    i.loadImg((ImageView) hLWBaseViewHolder.getView(R.id.iv_label), obj);
                } else {
                    hLWBaseViewHolder.setGone(R.id.iv_label, false);
                }
                hLWBaseViewHolder.getView(R.id.iv_home_newer_container).setOnClickListener(new VideoItemProvider$convert$$inlined$let$lambda$1(moduleVod, this, hLWBaseViewHolder));
            }
        }
    }

    private final void openVideoPlay(Integer num) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("videoId,");
        stringBuilder.append(num);
        Log.e("openVideoPlay", stringBuilder.toString());
        EventBus.getDefault().post(Boolean.valueOf(true), EventBusHub.SEARCH_RESULT);
        EventBus.getDefault().post(num, PLAY_SCREEN.ENTRY_PLAY);
    }
}
