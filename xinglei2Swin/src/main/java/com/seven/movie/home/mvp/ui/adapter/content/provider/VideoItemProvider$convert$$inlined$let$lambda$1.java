package com.seven.movie.home.mvp.ui.adapter.content.provider;

import android.view.View;
import android.view.View.OnClickListener;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.home.mvp.model.entity.rep.ModuleVod;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "com/seven/movie/home/mvp/ui/adapter/content/provider/VideoItemProvider$convert$1$4"}, k = 3, mv = {1, 4, 0})
final class VideoItemProvider$convert$$inlined$let$lambda$1 implements OnClickListener {
    final /* synthetic */ HLWBaseViewHolder $holder$inlined;
    final /* synthetic */ ModuleVod $model;
    final /* synthetic */ VideoItemProvider this$0;

    VideoItemProvider$convert$$inlined$let$lambda$1(ModuleVod moduleVod, VideoItemProvider videoItemProvider, HLWBaseViewHolder hLWBaseViewHolder) {
        this.$model = moduleVod;
        this.this$0 = videoItemProvider;
        this.$holder$inlined = hLWBaseViewHolder;
    }

    public final void onClick(View view) {
        VideoItemProvider.access$openVideoPlay(this.this$0, this.$model.getId());
    }
}
