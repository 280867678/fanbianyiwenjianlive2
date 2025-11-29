package com.gg.ssp.ggs.view;

import android.app.Activity;
import com.gg.ssp.a.d;
import com.gg.ssp.config.c;
import com.gg.ssp.ggs.SspLandscapeActivity;
import com.gg.ssp.ggs.SspPortraitActivity;
import com.gg.ssp.ggs.entity.SspEntity;
import com.gg.ssp.ggs.entity.SspError;
import com.gg.ssp.ggs.listener.OnSspFullVideoListener;
import com.gg.ssp.ggs.listener.SspSimpleCallback;
import com.gg.ssp.net.e;
import com.gg.ssp.net.x.a.a.a;
import java.util.List;

public class SspFullVideo {
    private String adId;
    private boolean isLandscape;
    private Activity mActivity;
    private a<SspEntity> mFullVideoTask;
    private OnSspFullVideoListener mListener;
    private SspSimpleCallback sspSimpleCallback = new SspSimpleCallback() {
        /* class com.gg.ssp.ggs.view.SspFullVideo.AnonymousClass2 */

        @Override // com.gg.ssp.ggs.listener.OnSspVideoListener, com.gg.ssp.ggs.listener.SspSimpleCallback
        public void onVideoStart() {
            super.onVideoStart();
            if (SspFullVideo.this.mListener != null) {
                SspFullVideo.this.mListener.onStart();
            }
        }

        @Override // com.gg.ssp.ggs.listener.OnSspVideoListener, com.gg.ssp.ggs.listener.SspSimpleCallback
        public void onVideoClose() {
            super.onVideoClose();
            if (SspFullVideo.this.mListener != null) {
                SspFullVideo.this.mListener.onClose();
            }
            SspFullVideo.this.preloadVideo();
        }

        @Override // com.gg.ssp.ggs.listener.OnSspVideoListener, com.gg.ssp.ggs.listener.SspSimpleCallback
        public void onVideoError(int i, String str) {
            super.onVideoError(i, str);
            if (SspFullVideo.this.mListener != null) {
                SspFullVideo.this.mListener.onError(new SspError(i, str));
            }
        }

        @Override // com.gg.ssp.ggs.listener.OnSspVideoListener, com.gg.ssp.ggs.listener.SspSimpleCallback
        public void onVideoSkip() {
            super.onVideoSkip();
            if (SspFullVideo.this.mListener != null) {
                SspFullVideo.this.mListener.onSkip();
            }
        }

        @Override // com.gg.ssp.ggs.listener.OnSspVideoListener, com.gg.ssp.ggs.listener.SspSimpleCallback
        public void onVideoComplete() {
            super.onVideoComplete();
            if (SspFullVideo.this.mListener != null) {
                SspFullVideo.this.mListener.onComplete();
            }
        }

        @Override // com.gg.ssp.ggs.listener.OnSspVideoListener, com.gg.ssp.ggs.listener.SspSimpleCallback
        public void onClicked() {
            super.onClicked();
            if (SspFullVideo.this.mListener != null) {
                SspFullVideo.this.mListener.onClicked();
            }
        }
    };

    public void load(Activity activity, String str, OnSspFullVideoListener onSspFullVideoListener) {
        load(activity, str, onSspFullVideoListener, false);
    }

    public void load(Activity activity, String str, OnSspFullVideoListener onSspFullVideoListener, boolean z) {
        if (activity == null || str == null) {
            if (onSspFullVideoListener != null) {
                onSspFullVideoListener.onError(c.a());
            }
            d.a("fullVideo activity == null || adId == null");
            return;
        }
        this.adId = str;
        this.isLandscape = z;
        this.mActivity = activity;
        this.mListener = onSspFullVideoListener;
        getAd(str);
    }

    private void getAd(final String str) {
        this.mFullVideoTask = new a<SspEntity>() {
            /* class com.gg.ssp.ggs.view.SspFullVideo.AnonymousClass1 */
            private boolean isCacheVideo;

            /* access modifiers changed from: protected */
            @Override // com.gg.ssp.net.x.a.a.a
            public SspEntity doBackground() {
                try {
                    SspEntity b = com.gg.ssp.config.d.a().b("VIDEL_CACHE_FULL_KEY", SspFullVideo.this.isLandscape);
                    if (b != null) {
                        Thread.sleep(300);
                    }
                    if (b == null) {
                        return e.a(str);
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
                            if (SspFullVideo.this.mListener != null) {
                                SspFullVideo.this.mListener.onError(c.b());
                            }
                            d.a("fullVideo request Failed");
                        } else if (bids.size() == 0) {
                            if (SspFullVideo.this.mListener != null) {
                                SspFullVideo.this.mListener.onError(c.c());
                            }
                            d.a("fullVideo request ads size is 0");
                        } else {
                            SspEntity.BidsBean bidsBean = bids.get(0);
                            if (bidsBean != null) {
                                if (bidsBean.isDefaultad() && SspFullVideo.this.mListener != null) {
                                    SspFullVideo.this.mListener.onError(c.d());
                                }
                                if ("sdk".equals(bidsBean.getSource())) {
                                    String alliance = bidsBean.getAlliance();
                                    if (alliance.startsWith("2")) {
                                        if (SspFullVideo.this.mListener != null) {
                                            SspFullVideo.this.mListener.onError(c.f());
                                        }
                                        d.a("fullVideo response GDT");
                                    } else if (alliance.startsWith("3")) {
                                        if (SspFullVideo.this.mListener != null) {
                                            SspFullVideo.this.mListener.onError(c.g());
                                        }
                                        d.a("fullVideo response CSJ");
                                    }
                                } else if (bidsBean.getNativeX() != null) {
                                    String styleid = bidsBean.getStyleid();
                                    if ("12".equals(styleid) || "13".equals(styleid)) {
                                        SspFullVideo sspFullVideo = SspFullVideo.this;
                                        sspFullVideo.setSspSplashVideo(bidsBean, sspFullVideo.isLandscape);
                                        if (this.isCacheVideo) {
                                            com.gg.ssp.config.d.a().a("VIDEL_CACHE_FULL_KEY", SspFullVideo.this.isLandscape);
                                            return;
                                        }
                                        return;
                                    }
                                    if (SspFullVideo.this.mListener != null) {
                                        SspFullVideo.this.mListener.onError(c.h());
                                    }
                                    d.a("fullVideo response other styleId");
                                } else {
                                    if (SspFullVideo.this.mListener != null) {
                                        SspFullVideo.this.mListener.onError(c.e());
                                    }
                                    d.a("fullVideo bids is null");
                                }
                            } else {
                                if (SspFullVideo.this.mListener != null) {
                                    SspFullVideo.this.mListener.onError(c.e());
                                }
                                d.a("fullVideo bids is null");
                            }
                        }
                    } else if (SspFullVideo.this.mListener != null) {
                        SspFullVideo.this.mListener.onError(c.a(sspEntity.getCode(), sspEntity.getMessage()));
                    }
                } else if (SspFullVideo.this.mListener != null) {
                    SspFullVideo.this.mListener.onError(c.b());
                }
            }

            /* access modifiers changed from: protected */
            @Override // com.gg.ssp.net.x.a.a.a
            public void onError(Throwable th, boolean z) {
                if (SspFullVideo.this.mListener != null) {
                    SspFullVideo.this.mListener.onError(c.a(th.getMessage()));
                }
            }
        };
        com.gg.ssp.net.x.a.c().a(this.mFullVideoTask);
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void setSspSplashVideo(SspEntity.BidsBean bidsBean, boolean z) {
        if (z) {
            SspLandscapeActivity.openFullAd(this.mActivity, this.sspSimpleCallback, bidsBean);
        } else {
            SspPortraitActivity.openFullAd(this.mActivity, this.sspSimpleCallback, bidsBean);
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void preloadVideo() {
        com.gg.ssp.config.d.a().a(this.adId, "VIDEL_CACHE_FULL_KEY", this.isLandscape);
    }

    public void onDestroy() {
        a<SspEntity> aVar = this.mFullVideoTask;
        if (aVar != null) {
            aVar.cancel();
            this.mFullVideoTask = null;
        }
        if (this.mActivity != null) {
            this.mActivity = null;
        }
    }
}
