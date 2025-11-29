package com.seven.movie.community.mvp.ui.activity;

import com.seven.movie.commonres.widget.UploadView.UploadListener;
import com.seven.movie.community.mvp.presenter.MyApplyMovieMainPresenter;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016¨\u0006\u0005"}, d2 = {"com/seven/movie/community/mvp/ui/activity/MyApplyMovieMainActivity$initUploadView$1", "Lcom/seven/movie/commonres/widget/UploadView$UploadListener;", "cancelUpload", "", "retryUpload", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class MyApplyMovieMainActivity$initUploadView$1 implements UploadListener {
    final /* synthetic */ MyApplyMovieMainActivity this$0;

    MyApplyMovieMainActivity$initUploadView$1(MyApplyMovieMainActivity myApplyMovieMainActivity) {
        this.this$0 = myApplyMovieMainActivity;
    }

    public void cancelUpload() {
        MyApplyMovieMainPresenter access$getMPresenter$p = MyApplyMovieMainActivity.access$getMPresenter$p(this.this$0);
        if (access$getMPresenter$p != null) {
            access$getMPresenter$p.cancelUpload();
        }
    }

    public void retryUpload() {
        MyApplyMovieMainPresenter access$getMPresenter$p = MyApplyMovieMainActivity.access$getMPresenter$p(this.this$0);
        if (access$getMPresenter$p != null) {
            access$getMPresenter$p.retryUpload();
        }
    }
}
