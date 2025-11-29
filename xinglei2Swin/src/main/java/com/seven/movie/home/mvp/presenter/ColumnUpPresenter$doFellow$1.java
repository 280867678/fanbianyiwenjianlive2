package com.seven.movie.home.mvp.presenter;

import android.widget.Toast;
import com.seven.movie.commondata.entity.rep.UpFilePoster;
import com.seven.movie.commondata.entity.rep.UpFilePoster.UpIdInfoBean;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.common.NetModelCallback.-CC;
import com.seven.movie.commonservice.svideo.bean.ShortAuthorRep;
import com.seven.movie.home.mvp.ui.view.VideoPlayerView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\u0012\u0010\u0007\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\t"}, d2 = {"com/seven/movie/home/mvp/presenter/ColumnUpPresenter$doFellow$1", "Lcom/seven/movie/commonservice/common/NetModelCallback;", "Lcom/seven/movie/commonservice/svideo/bean/ShortAuthorRep;", "onFail", "", "code", "", "onSuccess", "data", "module_home_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class ColumnUpPresenter$doFellow$1 implements NetModelCallback<ShortAuthorRep> {
    final /* synthetic */ boolean $isFellow;
    final /* synthetic */ UpFilePoster $poster;
    final /* synthetic */ VideoPlayerView $videoPosterView;
    final /* synthetic */ ColumnUpPresenter this$0;

    public /* synthetic */ void onError(Throwable th) {
        -CC.$default$onError(this, th);
    }

    ColumnUpPresenter$doFellow$1(ColumnUpPresenter columnUpPresenter, boolean z, UpFilePoster upFilePoster, VideoPlayerView videoPlayerView) {
        this.this$0 = columnUpPresenter;
        this.$isFellow = z;
        this.$poster = upFilePoster;
        this.$videoPosterView = videoPlayerView;
    }

    public void onSuccess(@Nullable ShortAuthorRep shortAuthorRep) {
        shortAuthorRep = this.$isFellow != null ? "已取消关注" : "关注成功";
        UpIdInfoBean upIdInfo = this.$poster.getUpIdInfo();
        Intrinsics.checkNotNullExpressionValue(upIdInfo, "poster.upIdInfo");
        upIdInfo.setRelation(this.$isFellow ^ 1);
        Toast.makeText(ColumnUpPresenter.access$getMApplication$p(this.this$0), shortAuthorRep, 0).show();
        this.$videoPosterView.changeFellow();
    }

    public void onFail(@Nullable String str) {
        Toast.makeText(ColumnUpPresenter.access$getMApplication$p(this.this$0), str, 0).show();
    }
}
