package com.seven.movie.cachemovie.mvp.presenter;

import android.content.Intent;
import com.common.use.util.TimerHandler;
import com.jess.arms.mvp.BasePresenter;
import com.jess.arms.p047di.scope.FragmentScope;
import com.okdl.movie.download.M3U8ParallelDloader;
import com.okdl.movie.download.api.SDCardSpaceCheck;
import com.seven.movie.cachemovie.mvp.contract.MyCacheContract;
import com.seven.movie.common.base.HLWBasePresenter;
import javax.inject.Inject;
import org.simple.eventbus.Subscriber;

@FragmentScope
/* loaded from: classes.dex */
public class MyCachePresenter extends HLWBasePresenter<MyCacheContract.Model, MyCacheContract.View> {
    public static final String REFRESH_LOCAL_CACHE_FILE = "refresh_local_cache_file";
    private SDCardSpaceCheck.ICheckSDCardListener checkSDCardListener;
    private boolean isChoiceDownload = false;
    private TimerHandler timerHandler;

    @Inject
    public MyCachePresenter(MyCacheContract.Model model, MyCacheContract.View view) {
        super(model, view);
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Intent intent) {
        super.init(intent);
        initData(intent);
    }

    public void initData(Intent intent) {
        if (intent != null) {
            this.isChoiceDownload = intent.getBooleanExtra("type", false);
        }
        if (M3U8ParallelDloader.with().getScanLocalTaskState() == 3) {
            ((MyCacheContract.View) this.mRootView).initCacheView(this.isChoiceDownload);
            checkSDCardSpace(0);
            return;
        }
        ((MyCacheContract.View) this.mRootView).showLoadingView();
        this.timerHandler = new TimerHandler(Integer.MAX_VALUE, 2000L);
        this.timerHandler.setExecTimerListener(new TimerHandler.ExecTimerListener() { // from class: com.seven.movie.cachemovie.mvp.presenter.MyCachePresenter.1
            @Override // com.common.use.util.TimerHandler.ExecTimerListener
            public /* synthetic */ void autoFinish() {
                TimerHandler.ExecTimerListener.CC.$default$autoFinish(this);
            }

            @Override // com.common.use.util.TimerHandler.ExecTimerListener
            public void execInterval(int i) {
                if (M3U8ParallelDloader.with().getScanLocalTaskState() == 3) {
                    ((MyCacheContract.View) ((BasePresenter) MyCachePresenter.this).mRootView).hiddenLoading();
                    MyCachePresenter.this.timerHandler.cancelTime();
                    ((MyCacheContract.View) ((BasePresenter) MyCachePresenter.this).mRootView).initCacheView(MyCachePresenter.this.isChoiceDownload);
                    MyCachePresenter.this.checkSDCardSpace(0);
                }
            }
        });
        this.timerHandler.startTime();
    }

    @Subscriber(tag = REFRESH_LOCAL_CACHE_FILE)
    public void checkSDCardSpace(int i) {
        uncheck();
        V v = this.mRootView;
        if (v != 0) {
            ((MyCacheContract.View) v).showSDCardSpace("-1", "");
            this.checkSDCardListener = new SDCardSpaceCheck.ICheckSDCardListener() { // from class: com.seven.movie.cachemovie.mvp.presenter.MyCachePresenter.2
                @Override // com.okdl.movie.download.api.SDCardSpaceCheck.ICheckSDCardListener
                public void checkSize(long j, String str) {
                }

                @Override // com.okdl.movie.download.api.SDCardSpaceCheck.ICheckSDCardListener
                public void checkUsedSize(final String str, final String str2) {
                    if (((BasePresenter) MyCachePresenter.this).mRootView != null) {
                        ((MyCacheContract.View) ((BasePresenter) MyCachePresenter.this).mRootView).getHActivity().runOnUiThread(new Runnable() { // from class: com.seven.movie.cachemovie.mvp.presenter.MyCachePresenter.2.1
                            @Override // java.lang.Runnable
                            public void run() {
                                if (((BasePresenter) MyCachePresenter.this).mRootView != null) {
                                    ((MyCacheContract.View) ((BasePresenter) MyCachePresenter.this).mRootView).showSDCardSpace(str, str2);
                                }
                            }
                        });
                    }
                }

                @Override // com.okdl.movie.download.api.SDCardSpaceCheck.ICheckSDCardListener
                public void sdcardIsFull() {
                    if (((BasePresenter) MyCachePresenter.this).mRootView != null) {
                        ((MyCacheContract.View) ((BasePresenter) MyCachePresenter.this).mRootView).getHActivity().runOnUiThread(new Runnable() { // from class: com.seven.movie.cachemovie.mvp.presenter.MyCachePresenter.2.2
                            @Override // java.lang.Runnable
                            public void run() {
                                if (((BasePresenter) MyCachePresenter.this).mRootView != null) {
                                    ((MyCacheContract.View) ((BasePresenter) MyCachePresenter.this).mRootView).showSDCardSpace("空间已满", "");
                                }
                            }
                        });
                    }
                }
            };
            M3U8ParallelDloader.with().sdcardSpaceCheck().addCheckSDCardListener(this.checkSDCardListener);
            M3U8ParallelDloader.with().startSpaceCheck();
        }
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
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
