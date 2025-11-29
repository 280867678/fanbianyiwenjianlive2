package com.seven.movie.lvideo.mvp.presenter;

import android.os.Bundle;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.lvideo.mvp.contract.LongVideoContract$Model;
import com.seven.movie.lvideo.mvp.contract.LongVideoContract$View;
import com.seven.movie.lvideo.mvp.ui.adapter.LongVideoAdapter;
import com.seven.movie.lvideo.mvp.ui.adapter.ShortVideoAdapter;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;

@FragmentScope
public class LongVideoPresenter extends HLWBasePagePresenter<LongVideoContract$Model, LongVideoContract$View, List> {
    public static final int LONG_SHOW_NUM = 2;
    public static final int SHORT_SHOW_NUM = 3;
    private boolean isLongVideo;

    @Inject
    public LongVideoPresenter(LongVideoContract$Model longVideoContract$Model, LongVideoContract$View longVideoContract$View) {
        super(longVideoContract$Model, longVideoContract$View);
        this.mPageEngine.newBuilder().setPageSize(18).builder();
    }

    protected void initParameter(Bundle bundle) {
        super.initParameter(bundle);
        this.isLongVideo = bundle.getBoolean("video_type");
    }

    protected BaseQuickAdapter providerAdapter() {
        if (this.isLongVideo) {
            return new LongVideoAdapter();
        }
        return new ShortVideoAdapter();
    }

    protected Observable exePageRequest() {
        if (this.isLongVideo) {
            return ((LongVideoContract$Model) this.mModel).buyLongVideo(this.mPageEngine.getmPage());
        }
        return ((LongVideoContract$Model) this.mModel).buyVideo(this.mPageEngine.getmPage());
    }

    public int getShowNum() {
        return this.isLongVideo ? 2 : 3;
    }

    public boolean isLongVideo() {
        return this.isLongVideo;
    }
}
