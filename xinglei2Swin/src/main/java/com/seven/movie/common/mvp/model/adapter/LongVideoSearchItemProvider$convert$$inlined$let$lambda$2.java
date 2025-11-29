package com.seven.movie.common.mvp.model.adapter;

import android.widget.TextView;
import com.seven.movie.commonres.widget.LongVideoListView;
import com.seven.movie.commonres.widget.tag.TagView.OnLabelClickListener;
import com.seven.movie.commonservice.content.bean.VideoDataBean;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00010\u00060\u00062\u0006\u0010\u0007\u001a\u00020\bH\n¢\u0006\u0002\b\t¨\u0006\u000b"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "<anonymous parameter 1>", "", "tagPosition", "", "onLabelClick", "com/seven/movie/common/mvp/model/adapter/LongVideoSearchItemProvider$convert$1$1$2", "com/seven/movie/common/mvp/model/adapter/LongVideoSearchItemProvider$$special$$inlined$apply$lambda$2"}, k = 3, mv = {1, 4, 0})
final class LongVideoSearchItemProvider$convert$$inlined$let$lambda$2<T> implements OnLabelClickListener<Object> {
    final /* synthetic */ LongVideoListView $longVideoListView$inlined;
    final /* synthetic */ VideoDataBean $model$inlined;
    final /* synthetic */ LongVideoSearchItemProvider this$0;

    LongVideoSearchItemProvider$convert$$inlined$let$lambda$2(VideoDataBean videoDataBean, LongVideoSearchItemProvider longVideoSearchItemProvider, LongVideoListView longVideoListView) {
        this.$model$inlined = videoDataBean;
        this.this$0 = longVideoSearchItemProvider;
        this.$longVideoListView$inlined = longVideoListView;
    }

    public final void onLabelClick(TextView textView, Object obj, int i) {
        this.this$0.onClick(this.$model$inlined, i);
    }
}
