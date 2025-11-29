package com.seven.movie.community.mvp.ui.adapter;

import android.widget.ImageView;
import com.seven.movie.common.helper.HEditNewHelper;
import com.seven.movie.common.mvp.model.entity.HEditNewBean;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonservice.community.bean.rep.ApplyMoviePage;
import com.seven.movie.community.mvp.ui.widget.listener.CommunityItemClickListener;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref.ObjectRef;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0005\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0003H\u0016J\b\u0010\u0007\u001a\u00020\u0003H\u0016J\b\u0010\b\u001a\u00020\u0003H\u0016J\b\u0010\t\u001a\u00020\u0003H\u0016J\b\u0010\n\u001a\u00020\u0003H\u0016J\b\u0010\u000b\u001a\u00020\u0003H\u0016¨\u0006\f"}, d2 = {"com/seven/movie/community/mvp/ui/adapter/CommunityApplyMovieEditAdapter$convert$2", "Lcom/seven/movie/community/mvp/ui/widget/listener/CommunityItemClickListener;", "onAllMovie", "", "onCommentClick", "onDetailClick", "onFellowClick", "onLikeClick", "onMessageClick", "onMoneyClick", "onPlayerDetail", "onShareClick", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class CommunityApplyMovieEditAdapter$convert$2 implements CommunityItemClickListener {
    final /* synthetic */ ObjectRef $data;
    final /* synthetic */ ImageView $imageView;
    final /* synthetic */ HEditNewBean $model;
    final /* synthetic */ CommunityApplyMovieEditAdapter this$0;

    public void onCommentClick() {
    }

    public void onFellowClick() {
    }

    public void onLikeClick() {
    }

    public void onMessageClick() {
    }

    public void onMoneyClick() {
    }

    public void onPlayerDetail() {
    }

    public void onShareClick() {
    }

    CommunityApplyMovieEditAdapter$convert$2(CommunityApplyMovieEditAdapter communityApplyMovieEditAdapter, ImageView imageView, HEditNewBean hEditNewBean, ObjectRef objectRef) {
        this.this$0 = communityApplyMovieEditAdapter;
        this.$imageView = imageView;
        this.$model = hEditNewBean;
        this.$data = objectRef;
    }

    public void onDetailClick() {
        HEditNewHelper access$getHEditHelper$p = this.this$0.hEditHelper;
        Intrinsics.checkNotNull(access$getHEditHelper$p);
        if (access$getHEditHelper$p.isEdit()) {
            access$getHEditHelper$p = this.this$0.hEditHelper;
            Intrinsics.checkNotNull(access$getHEditHelper$p);
            access$getHEditHelper$p.onEditOnClick(this.$imageView, this.$model);
            return;
        }
        Integer askStatus = ((ApplyMoviePage) this.$data.element).getAskStatus();
        if (askStatus != null) {
            if (askStatus.intValue() == 3) {
                StartActivityUtils.startCommunityApplyMovieDetail(((ApplyMoviePage) this.$data.element).getId(), -1);
            }
        }
    }

    public void onAllMovie() {
        HEditNewHelper access$getHEditHelper$p = this.this$0.hEditHelper;
        Intrinsics.checkNotNull(access$getHEditHelper$p);
        if (access$getHEditHelper$p.isEdit()) {
            access$getHEditHelper$p = this.this$0.hEditHelper;
            Intrinsics.checkNotNull(access$getHEditHelper$p);
            access$getHEditHelper$p.onEditOnClick(this.$imageView, this.$model);
            return;
        }
        int id = ((ApplyMoviePage) this.$data.element).getId();
        int upId = ((ApplyMoviePage) this.$data.element).getUpId();
        Integer replyId = ((ApplyMoviePage) this.$data.element).getReplyId();
        StartActivityUtils.startAllMovie(id, upId, replyId != null ? replyId.intValue() : 0, this.this$0.showSelectBMovie);
    }
}
