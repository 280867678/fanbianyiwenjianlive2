package com.seven.movie.community.mvp.ui.adapter.content;

import android.widget.ImageView;
import com.seven.movie.commonservice.im.service.ImageSelectCallBack;
import com.seven.movie.community.R;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/seven/movie/community/mvp/ui/adapter/content/ContentAdapterProvider$showPictureViewer$2", "Lcom/seven/movie/commonservice/im/service/ImageSelectCallBack;", "getCurrentImageView", "Landroid/widget/ImageView;", "position", "", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class ContentAdapterProvider$showPictureViewer$2 implements ImageSelectCallBack {
    final /* synthetic */ ContentAdapterProvider this$0;

    ContentAdapterProvider$showPictureViewer$2(ContentAdapterProvider contentAdapterProvider) {
        this.this$0 = contentAdapterProvider;
    }

    @NotNull
    public ImageView getCurrentImageView(int i) {
        i = this.this$0.getManager().findViewByPosition(i);
        i = i != 0 ? (ImageView) i.findViewById(R.id.iv_community_image) : 0;
        if (i != 0) {
            return i;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.widget.ImageView");
    }
}
