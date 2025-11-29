package com.seven.movie.community.mvp.presenter;

import android.view.View;
import android.view.View.OnClickListener;
import com.seven.movie.commonservice.content.bean.CommentQueryPagep;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 4, 0})
final class FushMoviePresenter$showDialog$1 implements OnClickListener {
    final /* synthetic */ CommentQueryPagep $commentQueryPagep;
    final /* synthetic */ FushMoviePresenter this$0;

    FushMoviePresenter$showDialog$1(FushMoviePresenter fushMoviePresenter, CommentQueryPagep commentQueryPagep) {
        this.this$0 = fushMoviePresenter;
        this.$commentQueryPagep = commentQueryPagep;
    }

    public final void onClick(View view) {
        this.this$0.askVideoOver(this.$commentQueryPagep);
    }
}
