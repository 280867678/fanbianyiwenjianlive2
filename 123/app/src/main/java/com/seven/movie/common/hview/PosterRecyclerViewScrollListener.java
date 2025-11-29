package com.seven.movie.common.hview;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.common.use.util.ArrayUtils;
import com.common.use.util.NetworkUtils;
import com.common.use.util.RandomUtils;
import com.common.use.util.TimerHandler;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.slzhibo.library.utils.DateUtils;
import java.util.ArrayList;
import java.util.List;
import timber.log.Timber;

/* loaded from: classes10.dex */
public class PosterRecyclerViewScrollListener extends RecyclerView.OnScrollListener {
    public static final String WIFI_KEY_SWITCH = "wifi_key_switch";
    private static PosterRecyclerViewScrollListener instance;
    private boolean disablePrePlay;
    private PosterView mPosterView;
    private RecyclerView mRecyclerView;
    private TimerHandler timerHandler;
    private boolean isLongPressPreView = false;
    private boolean isWifiDisable = true;
    private boolean isPlayPreView = false;
    private List<Integer> posterPositions = new ArrayList();
    public IPrePlayer prePlayer = new IPrePlayer() { // from class: com.seven.movie.common.hview.PosterRecyclerViewScrollListener.2
        @Override // com.seven.movie.common.hview.IPrePlayer
        public void onPlayStart() {
            PosterRecyclerViewScrollListener.this.isLongPressPreView = false;
        }

        @Override // com.seven.movie.common.hview.IPrePlayer
        public void onPlayError() {
            Timber.tag("RVSL").i("onPlayError", new Object[0]);
            if (PosterRecyclerViewScrollListener.this.isPlayPreView && PosterRecyclerViewScrollListener.this.mRecyclerView != null) {
                PosterRecyclerViewScrollListener.this.randomPlayPreView();
            }
            PosterRecyclerViewScrollListener.this.mPosterView = null;
            PosterRecyclerViewScrollListener.this.isLongPressPreView = false;
        }

        @Override // com.seven.movie.common.hview.IPrePlayer
        public void onPlayComplete() {
            Timber.tag("RVSL").i("onPlayComplete", new Object[0]);
            if (PosterRecyclerViewScrollListener.this.mRecyclerView != null && PosterRecyclerViewScrollListener.this.isPlayPreView && !PosterRecyclerViewScrollListener.this.isLongPressPreView && PosterRecyclerViewScrollListener.this.checkNetPlay()) {
                PosterRecyclerViewScrollListener.this.randomPlayPreView();
            }
        }
    };

    public static PosterRecyclerViewScrollListener getInstance() {
        if (instance == null) {
            instance = new PosterRecyclerViewScrollListener();
            instance.initWifiDisable();
        }
        return instance;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int i) {
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0) {
            this.isPlayPreView = true;
            delayPlayPreView(recyclerView);
        } else if (i == 1 || i == 2) {
            this.isPlayPreView = false;
            this.mPosterView = null;
            TimerHandler timerHandler = this.timerHandler;
            if (timerHandler != null) {
                timerHandler.cancelTime();
                this.timerHandler = null;
            }
        }
    }

    public void startPlayPreView(RecyclerView recyclerView) {
        if (recyclerView != null) {
            this.isPlayPreView = true;
            delayPlayPreView(recyclerView);
        }
    }

    private void delayPlayPreView(RecyclerView recyclerView) {
        this.mRecyclerView = recyclerView;
        this.mPosterView = null;
        TimerHandler timerHandler = this.timerHandler;
        if (timerHandler != null) {
            timerHandler.cancelTime();
            this.timerHandler = null;
        }
        this.timerHandler = new TimerHandler(2, DateUtils.ONE_HOUR_MILLIONS);
        this.timerHandler.setExecTimerListener(new TimerHandler.ExecTimerListener() { // from class: com.seven.movie.common.hview.PosterRecyclerViewScrollListener.1
            @Override // com.common.use.util.TimerHandler.ExecTimerListener
            public /* synthetic */ void autoFinish() {
                TimerHandler.ExecTimerListener.CC.$default$autoFinish(this);
            }

            @Override // com.common.use.util.TimerHandler.ExecTimerListener
            public void execInterval(int i) {
                Timber.Tree tag = Timber.tag("RVSL");
                tag.i("execInterval:" + i, new Object[0]);
                if (PosterRecyclerViewScrollListener.this.isPlayPreView) {
                    PosterRecyclerViewScrollListener.this.findPosterViewForRV();
                    PosterRecyclerViewScrollListener.this.randomPlayPreView();
                }
            }
        });
        this.timerHandler.startTime(3000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void randomPlayPreView() {
        if (!this.disablePrePlay && this.mRecyclerView != null && checkNetPlay()) {
            if (this.mPosterView == null) {
                this.mPosterView = randomPosterView();
                if (this.mPosterView == null) {
                    return;
                }
            }
            this.mPosterView.posterViewHelper().playThumbVideo(this.prePlayer);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void findPosterViewForRV() {
        GridLayoutManager gridLayoutManager = (GridLayoutManager) this.mRecyclerView.getLayoutManager();
        int findLastVisibleItemPosition = gridLayoutManager.findLastVisibleItemPosition();
        this.posterPositions.clear();
        for (int findFirstVisibleItemPosition = gridLayoutManager.findFirstVisibleItemPosition(); findFirstVisibleItemPosition <= findLastVisibleItemPosition; findFirstVisibleItemPosition++) {
            if (checkPosterView(gridLayoutManager.findViewByPosition(findFirstVisibleItemPosition)) != null) {
                this.posterPositions.add(Integer.valueOf(findFirstVisibleItemPosition));
            }
        }
    }

    private PosterView randomPosterView() {
        if (ArrayUtils.isEmpty(this.posterPositions)) {
            return null;
        }
        int intValue = this.posterPositions.get(RandomUtils.nextInt(0, this.posterPositions.size())).intValue();
        Timber.Tree tag = Timber.tag("RVSL");
        tag.i("itemViewPosition:" + intValue, new Object[0]);
        PosterView checkPosterView = checkPosterView(((GridLayoutManager) this.mRecyclerView.getLayoutManager()).findViewByPosition(intValue));
        if (checkPosterView != null) {
            return checkPosterView;
        }
        return null;
    }

    private PosterView checkPosterView(View view) {
        if (view != null && (view instanceof PosterView)) {
            PosterView posterView = (PosterView) view;
            if (posterView.posterViewHelper().isPlayPreVideo()) {
                return posterView;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean checkNetPlay() {
        return NetworkUtils.isWifiConnected() || !this.isWifiDisable;
    }

    public void pressLongPreView() {
        this.isLongPressPreView = true;
    }

    public void enableWifiPlay() {
        this.isWifiDisable = true;
        SessionManager.getDefault().putCommonCache(WIFI_KEY_SWITCH, true ^ this.isWifiDisable);
    }

    public void disableWifiPlay() {
        this.isWifiDisable = false;
        SessionManager.getDefault().putCommonCache(WIFI_KEY_SWITCH, !this.isWifiDisable);
    }

    public void disablePrePlay() {
        this.disablePrePlay = true;
    }

    public void enablePrePlay() {
        this.disablePrePlay = false;
    }

    public boolean isDisablePrePlay() {
        return this.disablePrePlay;
    }

    public boolean isWifiDisable() {
        return this.isWifiDisable;
    }

    private void initWifiDisable() {
        this.isWifiDisable = !SessionManager.getDefault().getCommonBoolCache(WIFI_KEY_SWITCH);
    }

    public boolean isLongPressPreView() {
        return this.isLongPressPreView;
    }

    public void release() {
        this.isPlayPreView = false;
        this.mPosterView = null;
        TimerHandler timerHandler = this.timerHandler;
        if (timerHandler != null) {
            timerHandler.cancelTime();
            this.timerHandler = null;
        }
    }
}
