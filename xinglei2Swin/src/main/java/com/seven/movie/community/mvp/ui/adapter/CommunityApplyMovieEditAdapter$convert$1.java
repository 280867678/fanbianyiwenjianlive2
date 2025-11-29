package com.seven.movie.community.mvp.ui.adapter;

import android.view.View;
import android.widget.ImageView;
import com.common.use.delayclick.HOnClickListener;
import com.seven.movie.common.mvp.model.entity.HEditNewBean;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonservice.community.bean.rep.ApplyMoviePage;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref.ObjectRef;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/seven/movie/community/mvp/ui/adapter/CommunityApplyMovieEditAdapter$convert$1", "Lcom/common/use/delayclick/HOnClickListener;", "onMultiClick", "", "v", "Landroid/view/View;", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class CommunityApplyMovieEditAdapter$convert$1 extends HOnClickListener {
    final /* synthetic */ ObjectRef $data;
    final /* synthetic */ ImageView $imageView;
    final /* synthetic */ HEditNewBean $model;
    final /* synthetic */ CommunityApplyMovieEditAdapter this$0;

    CommunityApplyMovieEditAdapter$convert$1(CommunityApplyMovieEditAdapter communityApplyMovieEditAdapter, ImageView imageView, HEditNewBean hEditNewBean, ObjectRef objectRef, int i) {
        this.this$0 = communityApplyMovieEditAdapter;
        this.$imageView = imageView;
        this.$model = hEditNewBean;
        this.$data = objectRef;
        super(i);
    }

    public void onMultiClick(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "v");
        view = this.this$0.hEditHelper;
        Intrinsics.checkNotNull(view);
        if (view.isEdit() != null) {
            view = this.this$0.hEditHelper;
            Intrinsics.checkNotNull(view);
            view.onEditOnClick(this.$imageView, this.$model);
            return;
        }
        view = ((ApplyMoviePage) this.$data.element).getAskStatus();
        if (view != null) {
            if (view.intValue() == 3) {
                StartActivityUtils.startCommunityApplyMovieDetail(((ApplyMoviePage) this.$data.element).getId(), -1);
            }
        }
    }
}
