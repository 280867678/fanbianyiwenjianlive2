package com.gg.ssp.ggs.view;

import android.content.Context;
import android.os.CountDownTimer;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.gg.ssp.R;
import com.gg.ssp.a.d;
import com.gg.ssp.a.g;
import com.gg.ssp.config.c;
import com.gg.ssp.config.h;
import com.gg.ssp.ggs.entity.SspEntity;
import com.gg.ssp.ggs.listener.OnSspExpressVideoListener;
import com.gg.ssp.ggs.listener.SspSimpleCallback;
import com.gg.ssp.net.e;
import com.gg.ssp.net.x.a.a.a;
import com.gg.ssp.ui.view.SspVideoView;
import com.gg.ssp.ui.widget.skip.b;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import java.util.List;

public class SspVideoExpressView extends FrameLayout implements b {
    private static final int DEFAULT_HEIGHT_SIZE = g.a(200.0f);
    private static final int DEFAULT_TIMER_PROGREE = 5000;
    private boolean isCanSkip;
    private boolean isShowCountDown;
    private boolean isShowSkip;
    private SspEntity.BidsBean mBidsBean;
    private ImageView mBodyImageView;
    private long mCountDown;
    private CountDownTimer mCountDownTimer;
    private TextView mDescTView;
    private OnSspExpressVideoListener mListener;
    private TextView mProgressTView;
    private a<SspEntity> mRectTask;
    private String mSkipButtonText;
    private SspVideoView mSspVideoView;
    private int mVideoDuration;

    public SspVideoExpressView(@NonNull Context context) {
        this(context, null);
    }

    public SspVideoExpressView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SspVideoExpressView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.isShowCountDown = true;
        this.mCountDown = DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS;
        this.isShowSkip = true;
        init();
    }

    private void init() {
        LayoutInflater.from(getContext()).inflate(R.layout.ssp_source_expressvideo, this);
        this.mSspVideoView = (SspVideoView) findViewById(R.id.ssp_ad_express_videoview);
        this.mBodyImageView = (ImageView) findViewById(R.id.ssp_ad_express_bodyview);
        this.mProgressTView = (TextView) findViewById(R.id.ssp_ad_express_progress);
        this.mDescTView = (TextView) findViewById(R.id.ssp_ad_express_desc);
    }

    public void setCountDown(int i) {
        if (i < 0) {
            i = 0;
        }
        if (i != 0) {
            this.mCountDown = (long) (i * 1000);
        }
    }

    public void setCountDownVisible(boolean z) {
        this.isShowCountDown = z;
    }

    public void setSkipText(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.mSkipButtonText = str;
        }
    }

    public void setSkipVisible(boolean z) {
        this.isShowSkip = z;
    }

    public void load(String str, OnSspExpressVideoListener onSspExpressVideoListener) {
        this.mListener = onSspExpressVideoListener;
        getAd(str);
    }

    private void getAd(final String str) {
        this.mRectTask = new a<SspEntity>() {
            /* class com.gg.ssp.ggs.view.SspVideoExpressView.AnonymousClass1 */

            /* access modifiers changed from: protected */
            @Override // com.gg.ssp.net.x.a.a.a
            public SspEntity doBackground() {
                try {
                    return e.a(str);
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
                            if (SspVideoExpressView.this.mListener != null) {
                                SspVideoExpressView.this.mListener.onError(c.b());
                            }
                            d.a("Rect request Failed");
                        } else if (bids.size() == 0) {
                            if (SspVideoExpressView.this.mListener != null) {
                                SspVideoExpressView.this.mListener.onError(c.c());
                            }
                            d.a("Rect request ads size is 0");
                        } else {
                            SspEntity.BidsBean bidsBean = bids.get(0);
                            if (bidsBean != null) {
                                if (bidsBean.isDefaultad() && SspVideoExpressView.this.mListener != null) {
                                    SspVideoExpressView.this.mListener.onError(c.d());
                                }
                                if ("sdk".equals(bidsBean.getSource())) {
                                    String alliance = bidsBean.getAlliance();
                                    if (alliance.startsWith("2")) {
                                        if (SspVideoExpressView.this.mListener != null) {
                                            SspVideoExpressView.this.mListener.onError(c.f());
                                        }
                                        d.a("Rect response GDT");
                                    } else if (alliance.startsWith("3")) {
                                        if (SspVideoExpressView.this.mListener != null) {
                                            SspVideoExpressView.this.mListener.onError(c.g());
                                        }
                                        d.a("Rect response CSJ");
                                    }
                                } else if (bidsBean.getNativeX() != null) {
                                    String styleid = bidsBean.getStyleid();
                                    if ("7".equals(styleid)) {
                                        SspVideoExpressView.this.setSspRectImageView(bidsBean);
                                        d.a("Rect response image success");
                                    } else if ("17".equals(styleid)) {
                                        SspVideoExpressView.this.setSspRectVideoView(bidsBean);
                                        d.a("Rect response video success");
                                    } else {
                                        if (SspVideoExpressView.this.mListener != null) {
                                            SspVideoExpressView.this.mListener.onError(c.h());
                                        }
                                        d.a("Rect response other styleId");
                                    }
                                } else {
                                    if (SspVideoExpressView.this.mListener != null) {
                                        SspVideoExpressView.this.mListener.onError(c.e());
                                    }
                                    d.a("Rect response bids is null");
                                }
                            } else {
                                if (SspVideoExpressView.this.mListener != null) {
                                    SspVideoExpressView.this.mListener.onError(c.e());
                                }
                                d.a("Rect response bids is null");
                            }
                        }
                    } else if (SspVideoExpressView.this.mListener != null) {
                        SspVideoExpressView.this.mListener.onError(c.a(sspEntity.getCode(), sspEntity.getMessage()));
                    }
                } else if (SspVideoExpressView.this.mListener != null) {
                    SspVideoExpressView.this.mListener.onError(c.b());
                }
            }

            /* access modifiers changed from: protected */
            @Override // com.gg.ssp.net.x.a.a.a
            public void onError(Throwable th, boolean z) {
                if (SspVideoExpressView.this.mListener != null) {
                    SspVideoExpressView.this.mListener.onError(c.a(th.getMessage()));
                }
            }
        };
        com.gg.ssp.net.x.a.c().a(this.mRectTask);
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void setSspRectVideoView(SspEntity.BidsBean bidsBean) {
        SspEntity.BidsBean.NativeBean nativeX;
        SspVideoView sspVideoView = this.mSspVideoView;
        if (!(sspVideoView == null || sspVideoView.getVisibility() == 0)) {
            this.mSspVideoView.setVisibility(0);
        }
        ImageView imageView = this.mBodyImageView;
        if (!(imageView == null || imageView.getVisibility() == 8)) {
            this.mBodyImageView.setVisibility(8);
        }
        if (!(bidsBean == null || (nativeX = bidsBean.getNativeX()) == null)) {
            List<SspEntity.BidsBean.NativeBean.AssetsBean> assets = nativeX.getAssets();
            if (assets != null) {
                TextView textView = this.mDescTView;
                if (textView != null) {
                    textView.setText(com.gg.ssp.config.d.e(assets));
                }
                SspEntity.BidsBean.NativeBean.AssetsBean.VideoBean a = com.gg.ssp.config.d.a(nativeX.getAssets());
                if (a != null) {
                    String url = a.getUrl();
                    long size = a.getSize();
                    if (!TextUtils.isEmpty(url)) {
                        this.mSspVideoView.setImageUrl(com.gg.ssp.config.d.g(assets));
                        this.mSspVideoView.a(url, size);
                        this.mSspVideoView.setSspSimpleCallback(new SspSimpleCallback() {
                            /* class com.gg.ssp.ggs.view.SspVideoExpressView.AnonymousClass2 */

                            @Override // com.gg.ssp.ggs.listener.OnSspVideoListener, com.gg.ssp.ggs.listener.SspSimpleCallback
                            public void onVideoCountdown(int i, String str) {
                                super.onVideoCountdown(i, str);
                                if (SspVideoExpressView.this.mVideoDuration == 0) {
                                    if (SspVideoExpressView.this.mCountDown > ((long) SspVideoExpressView.this.mSspVideoView.getDuration())) {
                                        SspVideoExpressView sspVideoExpressView = SspVideoExpressView.this;
                                        sspVideoExpressView.mCountDown = (long) sspVideoExpressView.mSspVideoView.getDuration();
                                    }
                                    SspVideoExpressView sspVideoExpressView2 = SspVideoExpressView.this;
                                    sspVideoExpressView2.mVideoDuration = (i / 1000) + ((int) (sspVideoExpressView2.mCountDown / 1000));
                                }
                                int i2 = SspVideoExpressView.this.mVideoDuration - (i / 1000);
                                if (i2 > 0) {
                                    if (SspVideoExpressView.this.isShowCountDown && SspVideoExpressView.this.mProgressTView != null) {
                                        SspVideoExpressView.this.mProgressTView.setText(String.valueOf(i2));
                                        if (SspVideoExpressView.this.mProgressTView.getVisibility() != 0) {
                                            SspVideoExpressView.this.mProgressTView.setVisibility(0);
                                        }
                                    }
                                } else if (!SspVideoExpressView.this.isCanSkip) {
                                    SspVideoExpressView.this.isCanSkip = true;
                                    SspVideoExpressView.this.setSkipListenner();
                                }
                            }

                            @Override // com.gg.ssp.ggs.listener.OnSspVideoListener, com.gg.ssp.ggs.listener.SspSimpleCallback
                            public void onVideoComplete() {
                                super.onVideoComplete();
                                if (SspVideoExpressView.this.mListener != null) {
                                    SspVideoExpressView.this.mListener.onFinish();
                                }
                            }
                        });
                    }
                }
            }
            h.a().a(nativeX.getImptrackers());
        }
        this.mBidsBean = bidsBean;
        setOnTouchListener(new com.gg.ssp.ui.widget.skip.a(this));
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void setSkipListenner() {
        TextView textView;
        String str;
        OnSspExpressVideoListener onSspExpressVideoListener = this.mListener;
        if (onSspExpressVideoListener != null) {
            onSspExpressVideoListener.onTimerFinish();
        }
        if (this.isShowSkip && (textView = this.mProgressTView) != null) {
            if (!TextUtils.isEmpty(this.mSkipButtonText)) {
                str = this.mSkipButtonText;
            } else {
                str = getContext().getString(R.string.ssp_skip_bt_txt);
            }
            textView.setText(str);
            if (this.mProgressTView.getVisibility() != 0) {
                this.mProgressTView.setVisibility(0);
            }
            this.mProgressTView.setOnClickListener(new com.gg.ssp.ui.view.a() {
                /* class com.gg.ssp.ggs.view.SspVideoExpressView.AnonymousClass3 */

                /* access modifiers changed from: protected */
                @Override // com.gg.ssp.ui.view.a
                public void onNoDoubleClick(View view) {
                    if (SspVideoExpressView.this.mListener != null) {
                        SspVideoExpressView.this.mListener.onSkip();
                    }
                }
            });
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void setSspRectImageView(SspEntity.BidsBean bidsBean) {
        SspEntity.BidsBean.NativeBean nativeX;
        ImageView imageView = this.mBodyImageView;
        if (!(imageView == null || imageView.getVisibility() == 0)) {
            this.mBodyImageView.setVisibility(0);
        }
        SspVideoView sspVideoView = this.mSspVideoView;
        if (!(sspVideoView == null || sspVideoView.getVisibility() == 8)) {
            this.mSspVideoView.setVisibility(8);
        }
        if (!(bidsBean == null || (nativeX = bidsBean.getNativeX()) == null)) {
            List<SspEntity.BidsBean.NativeBean.AssetsBean> assets = nativeX.getAssets();
            if (assets != null) {
                if (this.mBodyImageView != null) {
                    com.gg.ssp.net.c.a(com.gg.ssp.config.d.g(assets), this.mBodyImageView);
                }
                TextView textView = this.mDescTView;
                if (textView != null) {
                    textView.setText(com.gg.ssp.config.d.e(assets));
                }
                startTimer();
            }
            h.a().a(nativeX.getImptrackers());
        }
        this.mBidsBean = bidsBean;
        setOnTouchListener(new com.gg.ssp.ui.widget.skip.a(this));
    }

    private void startTimer() {
        this.mCountDownTimer = new CountDownTimer(1000 + this.mCountDown, 1000) {
            /* class com.gg.ssp.ggs.view.SspVideoExpressView.AnonymousClass4 */

            public void onTick(long j) {
                int i = (int) (j / 1000);
                if (SspVideoExpressView.this.isShowCountDown && SspVideoExpressView.this.mProgressTView != null) {
                    SspVideoExpressView.this.mProgressTView.setText(String.valueOf(i));
                    if (SspVideoExpressView.this.mProgressTView.getVisibility() != 0) {
                        SspVideoExpressView.this.mProgressTView.setVisibility(0);
                    }
                }
                if (SspVideoExpressView.this.mListener != null) {
                    SspVideoExpressView.this.mListener.onTick((long) i);
                }
            }

            public void onFinish() {
                SspVideoExpressView.this.mCountDownTimer = null;
                SspVideoExpressView.this.setSkipListenner();
                if (SspVideoExpressView.this.mListener != null) {
                    SspVideoExpressView.this.mListener.onFinish();
                }
            }
        };
        this.mCountDownTimer.start();
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i, int i2) {
        int i3;
        if (View.MeasureSpec.getMode(i2) == 1073741824) {
            i3 = View.MeasureSpec.getSize(i2);
        } else {
            i3 = DEFAULT_HEIGHT_SIZE;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i3, 1073741824));
    }

    public void requestLayout() {
        super.requestLayout();
        reLayout();
    }

    public void reLayout() {
        if (getWidth() > 0 && getHeight() > 0) {
            measure(View.MeasureSpec.makeMeasureSpec(getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getHeight(), 1073741824));
            layout(getPaddingLeft() + getLeft(), getPaddingTop() + getTop(), getWidth() + getPaddingLeft() + getLeft(), getHeight() + getPaddingTop() + getTop());
        }
    }

    public void onDestroy() {
        a<SspEntity> aVar = this.mRectTask;
        if (aVar != null) {
            aVar.cancel();
        }
        SspVideoView sspVideoView = this.mSspVideoView;
        if (sspVideoView != null) {
            sspVideoView.i();
        }
        CountDownTimer countDownTimer = this.mCountDownTimer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
    }

    @Override // com.gg.ssp.ui.widget.skip.b
    public void click(String str, String str2, String str3, String str4, String str5, String str6) {
        if (this.mBidsBean != null) {
            com.gg.ssp.config.d.a().a(getContext(), this.mBidsBean, str, str2, str3, str4, str5, str6);
            OnSspExpressVideoListener onSspExpressVideoListener = this.mListener;
            if (onSspExpressVideoListener != null) {
                onSspExpressVideoListener.onClicked();
            }
        }
    }
}
