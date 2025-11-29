package com.seven.movie.cachemovie.mvp.presenter;

import android.content.Intent;
import com.common.use.util.TimerHandler;
import com.jess.arms.di.scope.FragmentScope;
import com.okdl.movie.download.M3U8ParallelDloader;
import com.okdl.movie.download.api.SDCardSpaceCheck.ICheckSDCardListener;
import com.seven.movie.cachemovie.mvp.contract.MyCacheContract$Model;
import com.seven.movie.cachemovie.mvp.contract.MyCacheContract$View;
import com.seven.movie.common.base.HLWBasePresenter;
import javax.inject.Inject;
import org.simple.eventbus.Subscriber;

@FragmentScope
public class MyCachePresenter extends HLWBasePresenter<MyCacheContract$Model, MyCacheContract$View> {
    public static final String REFRESH_LOCAL_CACHE_FILE = "refresh_local_cache_file";
    private ICheckSDCardListener checkSDCardListener;
    private boolean isChoiceDownload = null;
    private TimerHandler timerHandler;

    @Inject
    public MyCachePresenter(MyCacheContract$Model myCacheContract$Model, MyCacheContract$View myCacheContract$View) {
        super(myCacheContract$Model, myCacheContract$View);
    }

    public void init(Intent intent) {
        super.init(intent);
        initData(intent);
    }

    public void initData(Intent intent) {
        if (intent != null) {
            this.isChoiceDownload = intent.getBooleanExtra("type", false);
        }
        if (M3U8ParallelDloader.with().getScanLocalTaskState() == 3) {
            ((MyCacheContract$View) this.mRootView).initCacheView(this.isChoiceDownload);
            checkSDCardSpace(0);
            return;
        }
        ((MyCacheContract$View) this.mRootView).showLoadingView();
        this.timerHandler = new TimerHandler(Integer.MAX_VALUE, 2000);
        this.timerHandler.setExecTimerListener(new MyCachePresenter$1(this));
        this.timerHandler.startTime();
    }

    @Subscriber(tag = "refresh_local_cache_file")
    public void checkSDCardSpace(int i) {
        uncheck();
        i = this.mRootView;
        if (i != 0) {
            ((MyCacheContract$View) i).showSDCardSpace("-1", "");
            this.checkSDCardListener = new MyCachePresenter$2(this);
            M3U8ParallelDloader.with().sdcardSpaceCheck().addCheckSDCardListener(this.checkSDCardListener);
            M3U8ParallelDloader.with().startSpaceCheck();
        }
    }

    public void onDestroy() {
        super.onDestroy();
        TimerHandler timerHandler = this.timerHandler;
        if (timerHandler != null) {
            timerHandler.cancelTime();
            this.timerHandler = null;
        }
        uncheck();
    }

    private void uncheck() {
        M3U8ParallelDloader.with().sdcardSpaceCheck().removieCheckSDCardListener(this.checkSDCardListener);
        M3U8ParallelDloader.with().sdcardSpaceCheck().uncheck();
    }
}
