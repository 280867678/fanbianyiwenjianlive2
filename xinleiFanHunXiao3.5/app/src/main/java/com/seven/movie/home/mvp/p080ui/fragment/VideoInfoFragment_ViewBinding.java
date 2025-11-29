package com.seven.movie.home.mvp.p080ui.fragment;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.seven.movie.home.C4541R;
import com.seven.movie.home.mvp.p080ui.view.IssueView;
import com.seven.movie.home.mvp.p080ui.view.UpItemView;

/* renamed from: com.seven.movie.home.mvp.ui.fragment.VideoInfoFragment_ViewBinding */
/* loaded from: classes12.dex */
public class VideoInfoFragment_ViewBinding implements Unbinder {
    private VideoInfoFragment target;

    @UiThread
    public VideoInfoFragment_ViewBinding(VideoInfoFragment videoInfoFragment, View view) {
        this.target = videoInfoFragment;
        videoInfoFragment.rvMovieActress = (RecyclerView) Utils.findRequiredViewAsType(view, C4541R.C4546id.rv_movie_actress, "field 'rvMovieActress'", RecyclerView.class);
        videoInfoFragment.rvMovieLike = (RecyclerView) Utils.findRequiredViewAsType(view, C4541R.C4546id.rv_movie_like, "field 'rvMovieLike'", RecyclerView.class);
        videoInfoFragment.llMovieNumber = (LinearLayout) Utils.findRequiredViewAsType(view, C4541R.C4546id.ll_movie_number, "field 'llMovieNumber'", LinearLayout.class);
        videoInfoFragment.imgMovieNumber = (ImageView) Utils.findRequiredViewAsType(view, C4541R.C4546id.img_movie_number, "field 'imgMovieNumber'", ImageView.class);
        videoInfoFragment.upItemView = (UpItemView) Utils.findRequiredViewAsType(view, C4541R.C4546id.uiv_movie_up_info, "field 'upItemView'", UpItemView.class);
        videoInfoFragment.issMovieInfo = (IssueView) Utils.findRequiredViewAsType(view, C4541R.C4546id.iss_moive_info, "field 'issMovieInfo'", IssueView.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        VideoInfoFragment videoInfoFragment = this.target;
        if (videoInfoFragment != null) {
            this.target = null;
            videoInfoFragment.rvMovieActress = null;
            videoInfoFragment.rvMovieLike = null;
            videoInfoFragment.llMovieNumber = null;
            videoInfoFragment.imgMovieNumber = null;
            videoInfoFragment.upItemView = null;
            videoInfoFragment.issMovieInfo = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
