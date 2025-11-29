package com.seven.movie.home.mvp.p080ui.adapter.content.provider;

import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.seven.movie.commonres.adapter.multihelper.MultiTypeItem;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.home.C4541R;
import com.seven.movie.home.mvp.model.entity.rep.ModuleVod;
import com.seven.movie.home.mvp.model.entity.rep.VodImgRs;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.EventBus;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\"\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\nH\u0016J\u0017\u0010\f\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0002\u0010\u000eJ\b\u0010\u000f\u001a\u00020\nH\u0016¨\u0006\u0010"}, m104d2 = {"Lcom/seven/movie/home/mvp/ui/adapter/content/provider/VideoItemProvider;", "Lcom/chad/library/adapter/base/provider/BaseItemProvider;", "Lcom/seven/movie/commonres/adapter/multihelper/MultiTypeItem;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "()V", "convert", "", "holder", "data", "p2", "", TtmlNode.TAG_LAYOUT, "openVideoPlay", "videoId", "(Ljava/lang/Integer;)V", "viewType", "module_home_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.home.mvp.ui.adapter.content.provider.VideoItemProvider */
/* loaded from: classes12.dex */
public final class VideoItemProvider extends BaseItemProvider<MultiTypeItem, HLWBaseViewHolder> {
    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    public int viewType() {
        return 6;
    }

    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    public int layout() {
        return C4541R.C4548layout.item_home_newer;
    }

    public void convert(@NotNull final HLWBaseViewHolder holder, @Nullable MultiTypeItem multiTypeItem, int i) {
        final ModuleVod moduleVod;
        String horizontalLarge;
        Intrinsics.checkNotNullParameter(holder, "holder");
        View view = holder.itemView;
        Intrinsics.checkNotNullExpressionValue(view, "holder.itemView");
        String str = null;
        view.setVisibility((multiTypeItem != null ? multiTypeItem.getData() : null) == null ? 4 : 0);
        if (multiTypeItem != null && (moduleVod = (ModuleVod) multiTypeItem.getData()) != null) {
            String name = moduleVod.getName();
            if (name != null) {
                holder.setText(C4541R.C4546id.tv_home_newer_container, name);
            }
            String duration = moduleVod.m2541getDuration();
            if (duration != null) {
                holder.setText(C4541R.C4546id.tv_home_video_duration, duration);
            }
            HImageConfig hImageConfig = new HImageConfig(this.mContext);
            hImageConfig.providerPlaceholderPosterVertical();
            VodImgRs vodImgRs = moduleVod.getVodImgRs();
            if (!(vodImgRs == null || (horizontalLarge = vodImgRs.getHorizontalLarge()) == null)) {
                hImageConfig.loadRounderImage((ImageView) holder.getView(C4541R.C4546id.iv_home_newer_container), horizontalLarge, 4);
            }
            VodImgRs vodImgRs2 = moduleVod.getVodImgRs();
            if (vodImgRs2 != null) {
                str = vodImgRs2.getHorizontalPath();
            }
            if (str == null || str.length() == 0) {
                holder.setGone(C4541R.C4546id.iv_label, false);
            } else {
                holder.setGone(C4541R.C4546id.iv_label, true);
                hImageConfig.loadImg((ImageView) holder.getView(C4541R.C4546id.iv_label), str);
            }
            holder.getView(C4541R.C4546id.iv_home_newer_container).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.home.mvp.ui.adapter.content.provider.VideoItemProvider$convert$$inlined$let$lambda$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    this.openVideoPlay(ModuleVod.this.getId());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void openVideoPlay(Integer num) {
        Log.e("openVideoPlay", "videoId," + num);
        EventBus.getDefault().post(true, EventBusHub.SEARCH_RESULT);
        EventBus.getDefault().post(num, EventBusHub.PLAY_SCREEN.ENTRY_PLAY);
    }
}
