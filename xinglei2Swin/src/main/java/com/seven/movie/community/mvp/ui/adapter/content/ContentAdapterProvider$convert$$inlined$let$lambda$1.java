package com.seven.movie.community.mvp.ui.adapter.content;

import android.app.Activity;
import android.view.View;
import android.widget.ImageView;
import com.common.use.delayclick.HOnClickListener;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.community.bean.rep.CommunityTypeItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006¸\u0006\u0007"}, d2 = {"com/seven/movie/community/mvp/ui/adapter/content/ContentAdapterProvider$convert$1$1$1", "Lcom/common/use/delayclick/HOnClickListener;", "onMultiClick", "", "p0", "Landroid/view/View;", "module_community_hlwRelease", "com/seven/movie/community/mvp/ui/adapter/content/ContentAdapterProvider$$special$$inlined$let$lambda$1"}, k = 1, mv = {1, 4, 0})
public final class ContentAdapterProvider$convert$$inlined$let$lambda$1 extends HOnClickListener {
    final /* synthetic */ Activity $activity;
    final /* synthetic */ HLWBaseViewHolder $holder$inlined;
    final /* synthetic */ ImageView $it;
    final /* synthetic */ CommunityTypeItem $model$inlined;
    final /* synthetic */ int $position$inlined;
    final /* synthetic */ ContentAdapterProvider this$0;

    ContentAdapterProvider$convert$$inlined$let$lambda$1(Activity activity, ImageView imageView, CommunityTypeItem communityTypeItem, ContentAdapterProvider contentAdapterProvider, HLWBaseViewHolder hLWBaseViewHolder, int i) {
        this.$activity = activity;
        this.$it = imageView;
        this.$model$inlined = communityTypeItem;
        this.this$0 = contentAdapterProvider;
        this.$holder$inlined = hLWBaseViewHolder;
        this.$position$inlined = i;
    }

    public void onMultiClick(@Nullable View view) {
        view = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(view, "MMKVSessionManager.getDefault()");
        view = view.getSessionUser();
        view = view != null ? view.getAuth("10") : null;
        if (!this.this$0.imageClick) {
            return;
        }
        if (view != null) {
            this.this$0.showPictureViewer(this.$activity, this.$it, this.$position$inlined);
        } else {
            this.this$0.showConfuseReason();
        }
    }
}
