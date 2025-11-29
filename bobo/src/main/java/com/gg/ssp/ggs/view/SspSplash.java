package com.gg.ssp.ggs.view;

import android.app.Activity;
import android.os.CountDownTimer;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.gg.ssp.R;
import com.gg.ssp.a.d;
import com.gg.ssp.config.c;
import com.gg.ssp.config.h;
import com.gg.ssp.ggs.SspPortraitActivity;
import com.gg.ssp.ggs.entity.SspEntity;
import com.gg.ssp.ggs.entity.SspError;
import com.gg.ssp.ggs.listener.OnSspSplashListener;
import com.gg.ssp.ggs.listener.SspLoadImageListener;
import com.gg.ssp.ggs.listener.SspSimpleCallback;
import com.gg.ssp.net.e;
import com.gg.ssp.net.x.a.a.a;
import com.gg.ssp.ui.widget.skip.SspSkipView;
import com.gg.ssp.ui.widget.skip.b;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import java.util.List;

public class SspSplash implements b {
    private static final boolean isLandscape = false;
    private Activity activity;
    private String adId;
    private boolean isShowSkip;
    private SspEntity.BidsBean mBidsBean;
    private Handler mHandler;
    private a<SspEntity> mSplashTask;
    private SspSkipView mSspSkipView;
    private OnSspSplashListener splashADListener;
    private SspSimpleCallback sspSimpleCallback;
    private ViewGroup viewGroup;

    public SspSplash(Activity activity2, ViewGroup viewGroup2, String str, OnSspSplashListener onSspSplashListener) {
        this(activity2, viewGroup2, str, onSspSplashListener, true);
    }

    public SspSplash(Activity activity2, ViewGroup viewGroup2, String str, OnSspSplashListener onSspSplashListener, boolean z) {
        this.isShowSkip = true;
        this.sspSimpleCallback = new SspSimpleCallback() {
            /* class com.gg.ssp.ggs.view.SspSplash.AnonymousClass2 */

            @Override // com.gg.ssp.ggs.listener.OnSspVideoListener, com.gg.ssp.ggs.listener.SspSimpleCallback
            public void onVideoStart() {
                super.onVideoStart();
            }

            @Override // com.gg.ssp.ggs.listener.OnSspVideoListener, com.gg.ssp.ggs.listener.SspSimpleCallback
            public void onVideoClose() {
                super.onVideoClose();
                if (SspSplash.this.splashADListener != null) {
                    SspSplash.this.splashADListener.onDismissed();
                }
                SspSplash.this.preloadVideo();
            }

            @Override // com.gg.ssp.ggs.listener.OnSspVideoListener, com.gg.ssp.ggs.listener.SspSimpleCallback
            public void onVideoError(int i, String str) {
                super.onVideoError(i, str);
                if (SspSplash.this.splashADListener != null) {
                    SspSplash.this.splashADListener.onError(new SspError(i, str));
                }
            }

            @Override // com.gg.ssp.ggs.listener.OnSspVideoListener, com.gg.ssp.ggs.listener.SspSimpleCallback
            public void onVideoComplete() {
                super.onVideoComplete();
            }

            @Override // com.gg.ssp.ggs.listener.OnSspVideoListener, com.gg.ssp.ggs.listener.SspSimpleCallback
            public void onVideoSkip() {
                super.onVideoSkip();
            }

            @Override // com.gg.ssp.ggs.listener.OnSspVideoListener, com.gg.ssp.ggs.listener.SspSimpleCallback
            public void onClicked() {
                super.onClicked();
                if (SspSplash.this.splashADListener != null) {
                    SspSplash.this.splashADListener.onClicked();
                }
            }
        };
        if (activity2 == null || viewGroup2 == null || str == null) {
            if (onSspSplashListener != null) {
                onSspSplashListener.onError(c.a());
            }
            d.a("SplashAD activity == null || viewGroup == null || adId == null");
            return;
        }
        this.adId = str;
        this.activity = activity2;
        this.viewGroup = viewGroup2;
        this.splashADListener = onSspSplashListener;
        this.isShowSkip = z;
        getAd(str);
    }

    private void getAd(final String str) {
        this.mSplashTask = new a<SspEntity>() {
            /* class com.gg.ssp.ggs.view.SspSplash.AnonymousClass1 */
            private boolean isCacheVideo;

            /* access modifiers changed from: protected */
            @Override // com.gg.ssp.net.x.a.a.a
            public SspEntity doBackground() {
                try {
                    SspEntity b = com.gg.ssp.config.d.a().b("VIDEL_CACHE_OPEN_KEY", false);
                    if (b != null) {
                        Thread.sleep(300);
                    }
                    if (b == null) {
                        return e.a(str, false);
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
                            if (SspSplash.this.splashADListener != null) {
                                SspSplash.this.splashADListener.onError(c.b());
                            }
                            d.a("SplashAD request Failed");
                        } else if (bids.size() == 0) {
                            if (SspSplash.this.splashADListener != null) {
                                SspSplash.this.splashADListener.onError(c.c());
                            }
                            d.a("SplashAD request ads size is 0");
                        } else {
                            SspEntity.BidsBean bidsBean = bids.get(0);
                            if (bidsBean != null) {
                                if (bidsBean.isDefaultad() && SspSplash.this.splashADListener != null) {
                                    SspSplash.this.splashADListener.onError(c.d());
                                }
                                if ("sdk".equals(bidsBean.getSource())) {
                                    String alliance = bidsBean.getAlliance();
                                    if (alliance.startsWith("2")) {
                                        if (SspSplash.this.splashADListener != null) {
                                            SspSplash.this.splashADListener.onError(c.f());
                                        }
                                        d.a("SplashAD response GDT");
                                    } else if (alliance.startsWith("3")) {
                                        if (SspSplash.this.splashADListener != null) {
                                            SspSplash.this.splashADListener.onError(c.g());
                                        }
                                        d.a("SplashAD response CSJ");
                                    }
                                } else {
                                    SspEntity.BidsBean.NativeBean nativeX = bidsBean.getNativeX();
                                    if (nativeX != null) {
                                        String styleid = bidsBean.getStyleid();
                                        if ("1".equals(styleid)) {
                                            String g = com.gg.ssp.config.d.g(nativeX.getAssets());
                                            if (!TextUtils.isEmpty(g)) {
                                                if (SspSplash.this.splashADListener != null) {
                                                    SspSplash.this.splashADListener.onLoad();
                                                }
                                                SspSplash.this.setSspSplash(bidsBean, g);
                                            }
                                            d.a("SplashAD response image success");
                                        } else if ("2".equals(styleid)) {
                                            if (SspSplash.this.splashADListener != null) {
                                                SspSplash.this.splashADListener.onLoad();
                                            }
                                            SspSplash.this.setSspSplashVideo(bidsBean);
                                            if (this.isCacheVideo) {
                                                com.gg.ssp.config.d.a().a("VIDEL_CACHE_OPEN_KEY", false);
                                            }
                                        } else {
                                            if (SspSplash.this.splashADListener != null) {
                                                SspSplash.this.splashADListener.onError(c.h());
                                            }
                                            d.a("SplashAD response other styleId");
                                        }
                                    } else {
                                        if (SspSplash.this.splashADListener != null) {
                                            SspSplash.this.splashADListener.onError(c.e());
                                        }
                                        d.a("SplashAD response bids is null");
                                    }
                                }
                            } else {
                                if (SspSplash.this.splashADListener != null) {
                                    SspSplash.this.splashADListener.onError(c.e());
                                }
                                d.a("SplashAD response bids is null");
                            }
                        }
                    } else if (SspSplash.this.splashADListener != null) {
                        SspSplash.this.splashADListener.onError(c.a(sspEntity.getCode(), sspEntity.getMessage()));
                    }
                } else if (SspSplash.this.splashADListener != null) {
                    SspSplash.this.splashADListener.onError(c.b());
                }
            }

            /* access modifiers changed from: protected */
            @Override // com.gg.ssp.net.x.a.a.a
            public void onError(Throwable th, boolean z) {
                if (SspSplash.this.splashADListener != null) {
                    SspSplash.this.splashADListener.onError(c.a(th.getMessage()));
                }
            }
        };
        com.gg.ssp.net.x.a.c().a(this.mSplashTask);
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void setSspSplashVideo(SspEntity.BidsBean bidsBean) {
        SspPortraitActivity.openFullAd(this.activity, this.sspSimpleCallback, bidsBean);
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void preloadVideo() {
        com.gg.ssp.config.d.a().a(this.adId, "VIDEL_CACHE_OPEN_KEY", false);
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0003, code lost:
        r0 = r6.getNativeX();
     */
    private void setSspSplash(SspEntity.BidsBean bidsBean, String str) {
        final SspEntity.BidsBean.NativeBean nativeX;
        if (bidsBean != null && nativeX != null) {
            this.mBidsBean = bidsBean;
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
            View inflate = View.inflate(this.activity, R.layout.ssp_view_splash_layout, null);
            ViewGroup viewGroup2 = this.viewGroup;
            if (viewGroup2 != null) {
                viewGroup2.addView(inflate, layoutParams);
            }
            this.mSspSkipView = (SspSkipView) inflate.findViewById(R.id.ssp_ad_skip_view);
            this.mSspSkipView.a(bidsBean.getExtinfo(), this.splashADListener);
            ImageView imageView = (ImageView) inflate.findViewById(R.id.view_ssp_splash_imgview);
            com.gg.ssp.net.c.a(str, imageView, new SspLoadImageListener() {
                /* class com.gg.ssp.ggs.view.SspSplash.AnonymousClass3 */

                @Override // com.gg.ssp.ggs.listener.SspLoadImageListener
                public void onSuccess() {
                    d.a("SplashAD load image success");
                    h.a().a(nativeX.getImptrackers());
                }

                @Override // com.gg.ssp.ggs.listener.SspLoadImageListener
                public void onFailed() {
                    d.a("SplashAD load image failed");
                    if (SspSplash.this.splashADListener != null) {
                        SspSplash.this.splashADListener.onError(c.i());
                    }
                }
            });
            if (this.isShowSkip) {
                if (this.mHandler == null) {
                    this.mHandler = new Handler();
                }
                this.mHandler.postDelayed(new Runnable() {
                    /* class com.gg.ssp.ggs.view.SspSplash.AnonymousClass4 */

                    public void run() {
                        SspSplash.this.setTimer();
                    }
                }, 100);
            }
            imageView.setOnTouchListener(new com.gg.ssp.ui.widget.skip.a(this));
        }
    }

    @Override // com.gg.ssp.ui.widget.skip.b
    public void click(String str, String str2, String str3, String str4, String str5, String str6) {
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        String str14;
        if (this.mBidsBean != null) {
            OnSspSplashListener onSspSplashListener = this.splashADListener;
            if (onSspSplashListener != null) {
                onSspSplashListener.onClicked();
            }
            SspSkipView sspSkipView = this.mSspSkipView;
            if (sspSkipView == null || !sspSkipView.a() || !this.mSspSkipView.b()) {
                str14 = str3;
                str13 = str4;
                str12 = str5;
                str11 = str6;
                str10 = null;
                str9 = null;
                str8 = null;
                str7 = null;
            } else {
                String downX = this.mSspSkipView.getDownX();
                str10 = str3;
                str9 = str4;
                str8 = str5;
                str7 = str6;
                str14 = downX;
                str13 = this.mSspSkipView.getDownY();
                str12 = this.mSspSkipView.getUpX();
                str11 = this.mSspSkipView.getUpY();
            }
            SspSkipView sspSkipView2 = this.mSspSkipView;
            if (sspSkipView2 != null) {
                sspSkipView2.c();
            }
            com.gg.ssp.config.d.a().a(this.activity, this.mBidsBean, str, str2, str14, str13, str12, str11, str10, str9, str8, str7);
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void setTimer() {
        if (this.mSspSkipView.getVisibility() != 0) {
            this.mSspSkipView.setVisibility(0);
        }
        new CountDownTimer(DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS, 1000) {
            /* class com.gg.ssp.ggs.view.SspSplash.AnonymousClass5 */

            public void onTick(long j) {
                SspSplash.this.initSspSkip(j);
                if (SspSplash.this.splashADListener != null) {
                    SspSplash.this.splashADListener.onTick(j);
                }
            }

            public void onFinish() {
                SspSplash.this.initSspSkip(0);
                if (SspSplash.this.splashADListener != null) {
                    SspSplash.this.splashADListener.onTick(0);
                }
                if (SspSplash.this.mHandler == null) {
                    SspSplash.this.mHandler = new Handler();
                }
                SspSplash.this.mHandler.postDelayed(new Runnable() {
                    /* class com.gg.ssp.ggs.view.SspSplash.AnonymousClass5.AnonymousClass1 */

                    public void run() {
                        if (SspSplash.this.splashADListener != null) {
                            SspSplash.this.splashADListener.onDismissed();
                        }
                    }
                }, 1000);
            }
        }.start();
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void initSspSkip(long j) {
        int round = Math.round(((float) j) / 1000.0f);
        if (round == 0) {
            this.mSspSkipView.setTimerTick("");
        } else {
            this.mSspSkipView.setTimerTick(String.valueOf(round));
        }
    }

    public void onDestroy() {
        Handler handler = this.mHandler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.mHandler = null;
        }
        a<SspEntity> aVar = this.mSplashTask;
        if (aVar != null) {
            aVar.cancel();
            this.mSplashTask = null;
        }
        ViewGroup viewGroup2 = this.viewGroup;
        if (viewGroup2 != null) {
            viewGroup2.removeAllViews();
            this.viewGroup = null;
        }
    }
}
