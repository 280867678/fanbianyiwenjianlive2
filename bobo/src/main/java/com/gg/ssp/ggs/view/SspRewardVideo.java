package com.gg.ssp.ggs.view;

import android.app.Activity;
import com.gg.ssp.a.d;
import com.gg.ssp.config.c;
import com.gg.ssp.ggs.SspLandscapeActivity;
import com.gg.ssp.ggs.SspPortraitActivity;
import com.gg.ssp.ggs.entity.SspEntity;
import com.gg.ssp.ggs.entity.SspError;
import com.gg.ssp.ggs.listener.OnSspRewardVideoListener;
import com.gg.ssp.ggs.listener.SspSimpleCallback;
import com.gg.ssp.net.e;
import com.gg.ssp.net.x.a.a.a;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.List;

public class SspRewardVideo {
    private String adId;
    private boolean isLandscape;
    private Activity mActivity;
    private a<SspEntity> mRewardVideoTask;
    private OnSspRewardVideoListener mVideoListener;
    private SspSimpleCallback sspSimpleCallback = new SspSimpleCallback() {
        /* class com.gg.ssp.ggs.view.SspRewardVideo.AnonymousClass2 */

        @Override // com.gg.ssp.ggs.listener.OnSspVideoListener, com.gg.ssp.ggs.listener.SspSimpleCallback
        public void onVideoStart() {
            super.onVideoStart();
        }

        @Override // com.gg.ssp.ggs.listener.OnSspVideoListener, com.gg.ssp.ggs.listener.SspSimpleCallback
        public void onVideoClose() {
            super.onVideoClose();
            if (SspRewardVideo.this.mVideoListener != null) {
                SspRewardVideo.this.mVideoListener.onClose();
            }
            SspRewardVideo.this.preloadVideo();
        }

        @Override // com.gg.ssp.ggs.listener.OnSspVideoListener, com.gg.ssp.ggs.listener.SspSimpleCallback
        public void onVideoError(int i, String str) {
            super.onVideoError(i, str);
            if (SspRewardVideo.this.mVideoListener != null) {
                SspRewardVideo.this.mVideoListener.onError(new SspError(i, str));
            }
        }

        @Override // com.gg.ssp.ggs.listener.OnSspVideoListener, com.gg.ssp.ggs.listener.SspSimpleCallback
        public void onVideoComplete() {
            super.onVideoComplete();
            if (SspRewardVideo.this.mVideoListener != null) {
                SspRewardVideo.this.mVideoListener.onComplete();
            }
        }

        @Override // com.gg.ssp.ggs.listener.OnSspVideoListener, com.gg.ssp.ggs.listener.SspSimpleCallback
        public void onVideoReward() {
            super.onVideoReward();
            if (SspRewardVideo.this.mVideoListener != null) {
                SspRewardVideo.this.mVideoListener.onReward();
            }
        }

        @Override // com.gg.ssp.ggs.listener.OnSspVideoListener, com.gg.ssp.ggs.listener.SspSimpleCallback
        public void onClicked() {
            super.onClicked();
            if (SspRewardVideo.this.mVideoListener != null) {
                SspRewardVideo.this.mVideoListener.onClicked();
            }
        }
    };

    public void load(Activity activity, String str, OnSspRewardVideoListener onSspRewardVideoListener) {
        load(activity, str, onSspRewardVideoListener, false);
    }

    public void load(Activity activity, String str, OnSspRewardVideoListener onSspRewardVideoListener, boolean z) {
        if (activity == null || str == null) {
            if (onSspRewardVideoListener != null) {
                onSspRewardVideoListener.onError(c.a());
            }
            d.a("rewardVideo activity == null || adId == null");
            return;
        }
        this.adId = str;
        this.isLandscape = z;
        this.mActivity = activity;
        this.mVideoListener = onSspRewardVideoListener;
        getAd(str);
    }

    private void getAd(final String str) {
        this.mRewardVideoTask = new a<SspEntity>() {
            /* class com.gg.ssp.ggs.view.SspRewardVideo.AnonymousClass1 */
            private boolean isCacheVideo;

            /* access modifiers changed from: protected */
            @Override // com.gg.ssp.net.x.a.a.a
            public SspEntity doBackground() {
                try {
                    SspEntity b = com.gg.ssp.config.d.a().b("VIDEL_CACHE_REWARD_KEY", SspRewardVideo.this.isLandscape);
                    if (b != null) {
                        Thread.sleep(300);
                    }
                    if (b == null) {
                        return e.a(str, SspRewardVideo.this.isLandscape);
                    }
                    this.isCacheVideo = true;
                    return b;
                } catch (Exception e) {
                    e.printStackTrace();
                    return null;
                }
            }

            /* access modifiers changed from: protected */
            public void onSuccess(SspEntity sspEntity) {
                if (sspEntity != null) {
                    if (sspEntity.isSuccess()) {
                        List<SspEntity.BidsBean> bids = sspEntity.getBids();
                        if (bids == null) {
                            if (SspRewardVideo.this.mVideoListener != null) {
                                SspRewardVideo.this.mVideoListener.onError(c.b());
                            }
                            d.a("rewardVideo request Failed");
                        } else if (bids.size() == 0) {
                            if (SspRewardVideo.this.mVideoListener != null) {
                                SspRewardVideo.this.mVideoListener.onError(c.c());
                            }
                            d.a("rewardVideo request ads size is 0");
                        } else {
                            SspEntity.BidsBean bidsBean = bids.get(0);
                            if (bidsBean != null) {
                                if (bidsBean.isDefaultad() && SspRewardVideo.this.mVideoListener != null) {
                                    SspRewardVideo.this.mVideoListener.onError(c.d());
                                }
                                if ("sdk".equals(bidsBean.getSource())) {
                                    String alliance = bidsBean.getAlliance();
                                    if (alliance.startsWith("2")) {
                                        if (SspRewardVideo.this.mVideoListener != null) {
                                            SspRewardVideo.this.mVideoListener.onError(c.f());
                                        }
                                        d.a("rewardVideo response GDT");
                                    } else if (alliance.startsWith("3")) {
                                        if (SspRewardVideo.this.mVideoListener != null) {
                                            SspRewardVideo.this.mVideoListener.onError(c.g());
                                        }
                                        d.a("rewardVideo response CSJ");
                                    }
                                } else if (bidsBean.getNativeX() != null) {
                                    String styleid = bidsBean.getStyleid();
                                    if ("14".equals(styleid) || ConstantUtils.DEFAULT_CHARACTER_LIMIT.equals(styleid)) {
                                        SspRewardVideo sspRewardVideo = SspRewardVideo.this;
                                        sspRewardVideo.setSspSplashVideo(bidsBean, sspRewardVideo.isLandscape);
                                        if (this.isCacheVideo) {
                                            com.gg.ssp.config.d.a().a("VIDEL_CACHE_REWARD_KEY", SspRewardVideo.this.isLandscape);
                                            return;
                                        }
                                        return;
                                    }
                                    if (SspRewardVideo.this.mVideoListener != null) {
                                        SspRewardVideo.this.mVideoListener.onError(c.h());
                                    }
                                    d.a("rewardVideo response other styleId");
                                } else {
                                    if (SspRewardVideo.this.mVideoListener != null) {
                                        SspRewardVideo.this.mVideoListener.onError(c.e());
                                    }
                                    d.a("rewardVideo response bids is null");
                                }
                            } else {
                                if (SspRewardVideo.this.mVideoListener != null) {
                                    SspRewardVideo.this.mVideoListener.onError(c.e());
                                }
                                d.a("rewardVideo response bids is null");
                            }
                        }
                    } else if (SspRewardVideo.this.mVideoListener != null) {
                        SspRewardVideo.this.mVideoListener.onError(c.a(sspEntity.getCode(), sspEntity.getMessage()));
                    }
                } else if (SspRewardVideo.this.mVideoListener != null) {
                    SspRewardVideo.this.mVideoListener.onError(c.b());
                }
            }

            /* access modifiers changed from: protected */
            @Override // com.gg.ssp.net.x.a.a.a
            public void onError(Throwable th, boolean z) {
                if (SspRewardVideo.this.mVideoListener != null) {
                    SspRewardVideo.this.mVideoListener.onError(c.a(th.getMessage()));
                }
            }
        };
        com.gg.ssp.net.x.a.c().a(this.mRewardVideoTask);
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void setSspSplashVideo(SspEntity.BidsBean bidsBean, boolean z) {
        if (z) {
            SspLandscapeActivity.openRewardAd(this.mActivity, this.sspSimpleCallback, bidsBean);
        } else {
            SspPortraitActivity.openRewardAd(this.mActivity, this.sspSimpleCallback, bidsBean);
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void preloadVideo() {
        com.gg.ssp.config.d.a().a(this.adId, "VIDEL_CACHE_REWARD_KEY", this.isLandscape);
    }

    public void onDestroy() {
        a<SspEntity> aVar = this.mRewardVideoTask;
        if (aVar != null) {
            aVar.cancel();
            this.mRewardVideoTask = null;
        }
        if (this.mActivity != null) {
            this.mActivity = null;
        }
    }
}
