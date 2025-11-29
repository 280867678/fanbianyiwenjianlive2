package com.seven.movie.lvideo.mvp.mgr;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonres.recyclerview.PullToRefreshRecyclerView;
import com.seven.movie.commonres.utils.NumberUtils;
import com.seven.movie.commonres.viewpager.OnViewPagerListener;
import com.seven.movie.commonres.viewpager.ViewPagerLayoutManager;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.CacheManager;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.content.bean.LVideoAddr;
import com.seven.movie.commonservice.content.bean.LVideoPage;
import com.seven.movie.commonservice.p069ad.bean.PBootADs;
import com.seven.movie.commonservice.p069ad.bean.UserWelfareByAd;
import com.seven.movie.commonservice.svideo.bean.ShortAuthorRep;
import com.seven.movie.lvideo.C4717R;
import com.seven.movie.lvideo.mvp.model.data.MultiTypeData;
import com.seven.movie.lvideo.mvp.p093ui.widget.LVideoPageView;
import com.seven.movie.lvideo.mvp.presenter.BaseLVideoPresenter;
import com.zzz.ipfssdk.CodeState;
import org.simple.eventbus.EventBus;
import timber.log.Timber;

/* loaded from: classes14.dex */
public class LVideoPageManager {
    private static final String TAG = "LLL";
    private int currentVideoPosition = -1;
    private BaseQuickAdapter mAdapter;
    private Context mContext;
    private LVideoPageView mCurLVideoPageView;
    private LVideoAddr mLVideoAddr;
    private LVideoPage mLVideoPage;
    private BaseLVideoPresenter mPresenter;
    private PullToRefreshRecyclerView ptrRecyclerView;

    public LVideoPageManager(Context context, PullToRefreshRecyclerView pullToRefreshRecyclerView, BaseQuickAdapter baseQuickAdapter, BaseLVideoPresenter baseLVideoPresenter) {
        this.mContext = context;
        this.ptrRecyclerView = pullToRefreshRecyclerView;
        this.mAdapter = baseQuickAdapter;
        this.mPresenter = baseLVideoPresenter;
    }

    public void initPageView() {
        ViewPagerLayoutManager viewPagerLayoutManager = new ViewPagerLayoutManager(this.mContext, 1);
        this.ptrRecyclerView.configRecyclerView(viewPagerLayoutManager);
        viewPagerLayoutManager.setOnViewPagerListener(new OnViewPagerListener() { // from class: com.seven.movie.lvideo.mvp.mgr.LVideoPageManager.1
            boolean isFirstLoad = false;

            @Override // com.seven.movie.commonres.viewpager.OnViewPagerListener
            public void onInitComplete() {
                Timber.tag(LVideoPageManager.TAG).mo18i("onInitComplete", new Object[0]);
                this.isFirstLoad = true;
                if (LVideoPageManager.this.currentVideoPosition >= 0) {
                    LVideoPageManager.this.pageSelected();
                }
            }

            @Override // com.seven.movie.commonres.viewpager.OnViewPagerListener
            public void onPageRelease(boolean z, int i) {
                Timber.Tree tag = Timber.tag(LVideoPageManager.TAG);
                tag.mo18i("onPageRelease isNext:" + z + " position:" + i, new Object[0]);
                if (i == LVideoPageManager.this.currentVideoPosition) {
                    if ((z || i != 0) && LVideoPageManager.this.mCurLVideoPageView != null) {
                        LVideoPageManager.this.mCurLVideoPageView.onPageDestroy();
                    }
                }
            }

            @Override // com.seven.movie.commonres.viewpager.OnViewPagerListener
            public void onPageSelected(int i, boolean z) {
                Timber.Tree tag = Timber.tag(LVideoPageManager.TAG);
                tag.mo18i("onPageSelected isBottom:" + z + " position:" + i, new Object[0]);
                CacheManager.INSTANCE.cleanPlayUserLine();
                if (LVideoPageManager.this.currentVideoPosition != i) {
                    Timber.Tree tag2 = Timber.tag(LVideoPageManager.TAG);
                    tag2.mo18i("onPageSelected currentVideoPosition:" + LVideoPageManager.this.currentVideoPosition, new Object[0]);
                    LVideoPageManager.this.currentVideoPosition = i;
                    LVideoPageManager.this.pageSelected();
                }
            }
        });
        this.ptrRecyclerView.scrollToPosition(0);
    }

    public void showCurrentPosition() {
        this.ptrRecyclerView.scrollToPosition(this.currentVideoPosition);
    }

    public int getPlayPos() {
        return this.mCurLVideoPageView.getPlayPos();
    }

    public boolean isTouchProgress() {
        return this.mCurLVideoPageView.isTouchProgress();
    }

    public void pageSelected(int i, boolean z) {
        this.currentVideoPosition = i;
        if (!this.ptrRecyclerView.getAdapter().getData().isEmpty()) {
            if (z) {
                pageSelected();
            } else {
                this.ptrRecyclerView.scrollToPosition(i);
            }
        }
    }

    public void pageSelected(int i) {
        this.currentVideoPosition = i;
        this.ptrRecyclerView.scrollToPosition(i);
    }

    public void pageSelected() {
        new Handler().post(new Runnable() { // from class: com.seven.movie.lvideo.mvp.mgr.LVideoPageManager.2
            @Override // java.lang.Runnable
            public void run() {
                HLWBaseViewHolder hLWBaseViewHolder = (HLWBaseViewHolder) LVideoPageManager.this.ptrRecyclerView.findViewHolderForAdapterPosition(LVideoPageManager.this.currentVideoPosition);
                if (hLWBaseViewHolder != null) {
                    LVideoPageManager.this.mCurLVideoPageView = (LVideoPageView) hLWBaseViewHolder.getView(C4717R.C4722id.lv_dv_detail);
                    LVideoPageManager.this.mCurLVideoPageView.onPageResume();
                    MultiTypeData multiTypeData = (MultiTypeData) LVideoPageManager.this.mAdapter.getData().get(LVideoPageManager.this.currentVideoPosition);
                    if (multiTypeData.getData() instanceof LVideoPage) {
                        if (!TextUtils.isEmpty(LVideoPageManager.this.mCurLVideoPageView.getSearchKey())) {
                            LVideoPageManager.this.mPresenter.setSearchKey(LVideoPageManager.this.mCurLVideoPageView.getSearchKey());
                        }
                        LVideoPageManager.this.mLVideoPage = (LVideoPage) multiTypeData.getData();
                        LVideoPageManager.this.mPresenter.fetchPlayerAddr(LVideoPageManager.this.mLVideoPage);
                    } else if (multiTypeData.getData() instanceof PBootADs) {
                        PBootADs pBootADs = (PBootADs) multiTypeData.getData();
                        LVideoPage lVideoPage = new LVideoPage();
                        int id = pBootADs.getId();
                        lVideoPage.setId(id);
                        LVideoAddr lVideoAddr = new LVideoAddr();
                        lVideoAddr.setPlayAddr(SessionManager.getDefault().getVideoHost(pBootADs.getVideoAddress()));
                        LVideoPlayerManager.getInstance().putVideoAdr(Integer.valueOf(id), lVideoAddr);
                        lVideoPage.setlVideoType(2);
                        LVideoPageManager.this.mLVideoPage = lVideoPage;
                        LVideoPageManager.this.mPresenter.fetchPlayerAddr(lVideoPage);
                        LVideoPageManager.this.setVideoAdData();
                        LVideoPageManager.this.doAdRecord(pBootADs);
                    }
                }
            }
        });
    }

    public void doAdRecord(PBootADs pBootADs) {
        UserWelfareByAd userWelfareByAd = new UserWelfareByAd();
        userWelfareByAd.setAdType(1);
        userWelfareByAd.setAdvertiseId(pBootADs.getId());
        EventBus.getDefault().post(userWelfareByAd, EventBusHub.AbstractC4271AD.CLICK_BOOT_ADS_RECORD);
    }

    public void setVideoAdData() {
        this.mCurLVideoPageView.setShareText(NumberUtils.formatNumberToW(CodeState.IPFSSDKCodeTimeout));
        this.mCurLVideoPageView.setCommetText(NumberUtils.formatNumberToW(11000));
        this.mCurLVideoPageView.setLikeText(NumberUtils.formatNumberToW(18000));
        this.mCurLVideoPageView.showFull(false, false);
        this.mCurLVideoPageView.showTag(false);
    }

    public void updateLikeState(boolean z, int i) {
        LVideoPageView lVideoPageView = this.mCurLVideoPageView;
        if (lVideoPageView != null) {
            lVideoPageView.setLikeImage(z ? C4717R.mipmap.iv_ic_like_red : C4717R.mipmap.iv_ic_like_gray);
            this.mCurLVideoPageView.setLikeText(NumberUtils.formatNumberToW(i));
        }
    }

    public void updateCommentCount(int i) {
        LVideoPageView lVideoPageView = this.mCurLVideoPageView;
        if (lVideoPageView != null) {
            lVideoPageView.setCommetText(NumberUtils.formatNumberToW(i));
        }
    }

    public void updateShareCount(int i) {
        LVideoPageView lVideoPageView = this.mCurLVideoPageView;
        if (lVideoPageView != null) {
            lVideoPageView.setShareText(NumberUtils.formatNumberToW(i));
        }
    }

    public void updateNoticeState(ShortAuthorRep shortAuthorRep) {
        this.mCurLVideoPageView.displayReleationNoAction(shortAuthorRep.isNotice());
    }

    public void showNoticeAction() {
        this.mCurLVideoPageView.displayRelationAction();
    }

    public void showLikeAction() {
        this.mCurLVideoPageView.showLikeAction();
    }

    public void showVideoPlay(LVideoAddr lVideoAddr, boolean z) {
        this.mLVideoAddr = lVideoAddr;
        this.mCurLVideoPageView.setRotate(lVideoAddr.getRotate());
        if (this.mCurLVideoPageView.getError() || lVideoAddr == null) {
            this.mCurLVideoPageView.showError(true);
            return;
        }
        updateLikeState(lVideoAddr.isLike(), lVideoAddr.getLikeCount());
        updateCommentCount(lVideoAddr.getCommentCount());
        if (lVideoAddr.isHasBuy() != null && !lVideoAddr.isHasBuy().booleanValue() && lVideoAddr.getFullDuration() > 10) {
            this.mCurLVideoPageView.showFull(true, true);
            this.mCurLVideoPageView.displayReleationNoAction(lVideoAddr.hasRelation());
            this.mPresenter.onVip(this.mLVideoPage);
        } else if (lVideoAddr.getShowFull() == 0) {
            this.mCurLVideoPageView.showFull(false, false);
        } else if (lVideoAddr.getFullDuration() > 10 && lVideoAddr.getShowFull() == 1) {
            this.mCurLVideoPageView.showFull(true, false);
        }
        if (lVideoAddr.isHasBuy() != null) {
            this.mCurLVideoPageView.setHasBuy(lVideoAddr.isHasBuy());
        }
        if (z) {
            LVideoPageView lVideoPageView = this.mCurLVideoPageView;
            lVideoPageView.videoIsPlay = true;
            lVideoPageView.playVideo(lVideoAddr.getPlayAddr(), lVideoAddr.isFullAddr(), lVideoAddr.getIpfsPlayAddr());
            return;
        }
        this.mCurLVideoPageView.videoIsPlay = false;
    }

    public void showVideoPlay(LVideoAddr lVideoAddr) {
        this.mLVideoAddr = lVideoAddr;
        this.mCurLVideoPageView.setRotate(lVideoAddr.getRotate());
        if (this.mCurLVideoPageView.getError() || lVideoAddr == null) {
            this.mCurLVideoPageView.showError(true);
            return;
        }
        updateLikeState(lVideoAddr.isLike(), lVideoAddr.getLikeCount());
        updateCommentCount(lVideoAddr.getCommentCount());
        if (lVideoAddr.isHasBuy() != null && !lVideoAddr.isHasBuy().booleanValue() && lVideoAddr.getFullDuration() > 10) {
            this.mCurLVideoPageView.showFull(true, true);
            this.mCurLVideoPageView.displayReleationNoAction(lVideoAddr.hasRelation());
            this.mPresenter.onVip(this.mLVideoPage);
        } else if (lVideoAddr.getShowFull() == 0) {
            this.mCurLVideoPageView.showFull(false, false);
        } else if (lVideoAddr.getFullDuration() > 10 && lVideoAddr.getShowFull() == 1) {
            this.mCurLVideoPageView.showFull(true, false);
        }
        if (lVideoAddr.isHasBuy() != null) {
            this.mCurLVideoPageView.setHasBuy(lVideoAddr.isHasBuy());
        }
        this.mCurLVideoPageView.playVideo(lVideoAddr.getPlayAddr(), lVideoAddr.isFullAddr(), lVideoAddr.getIpfsPlayAddr());
    }

    public void playVideo(String str, int i) {
        LVideoAddr lVideoAddr = this.mLVideoAddr;
        if (lVideoAddr != null) {
            lVideoAddr.setHasBuy(true);
            this.mLVideoAddr.setPlayAddr(SessionManager.getDefault().getVideoHost(str));
            this.mLVideoAddr.setShowFull(0);
            LVideoPlayerManager.getInstance().putVideoAdr(Integer.valueOf(i), this.mLVideoAddr);
            showVideoPlay(this.mLVideoAddr, true);
            return;
        }
        onResume();
    }

    public void onPause() {
        Timber.tag(TAG).mo18i("LVideoPageManager onPause", new Object[0]);
        LVideoPageView lVideoPageView = this.mCurLVideoPageView;
        if (lVideoPageView != null) {
            lVideoPageView.onPause();
        }
    }

    public void onResume() {
        LVideoPage lVideoPage;
        Timber.tag(TAG).mo18i("LVideoPageManager onResume", new Object[0]);
        if (this.currentVideoPosition == -1) {
            pageSelected(0, true);
        } else if (this.mCurLVideoPageView != null && (lVideoPage = this.mLVideoPage) != null) {
            lVideoPage.getId();
            this.mPresenter.clearComment();
            Timber.tag(TAG).mo18i("LVideoPageManager onResume1", new Object[0]);
            this.mCurLVideoPageView.addPlayerView();
            Timber.Tree tag = Timber.tag(TAG);
            tag.mo18i("LVideoPageManager onResume2 : " + this.mCurLVideoPageView.videoIsPlay, new Object[0]);
            LVideoPageView lVideoPageView = this.mCurLVideoPageView;
            if (lVideoPageView.videoIsPlay) {
                lVideoPageView.onResume();
                return;
            }
            LVideoAddr lVideoAddr = this.mLVideoAddr;
            if (lVideoAddr == null) {
                this.mPresenter.fetchPlayerAddr(this.mLVideoPage);
            } else {
                lVideoPageView.playVideo(lVideoAddr.getPlayAddr(), this.mLVideoAddr.isFullAddr(), this.mLVideoAddr.getIpfsPlayAddr());
            }
        }
    }

    public void onPlayVideo() {
        LVideoPageView lVideoPageView = this.mCurLVideoPageView;
        if (lVideoPageView != null) {
            lVideoPageView.onPlayVideo();
        }
    }

    public void changeUserLine(int i) {
        this.mCurLVideoPageView.changeUserLine(i);
    }

    public void onDestroy() {
        Timber.tag(TAG).mo18i("LVideoPageManager onDestroy", new Object[0]);
        LVideoPageView lVideoPageView = this.mCurLVideoPageView;
        if (lVideoPageView != null) {
            lVideoPageView.onDestroy();
        }
    }
}
