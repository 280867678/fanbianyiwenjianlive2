package com.gg.ssp.ggs.view;

import android.content.Context;
import com.gg.ssp.a.d;
import com.gg.ssp.config.c;
import com.gg.ssp.config.h;
import com.gg.ssp.ggs.entity.SspEntity;
import com.gg.ssp.ggs.entity.SspError;
import com.gg.ssp.ggs.listener.OnSspRectListener;
import com.gg.ssp.ggs.listener.SspSimpleCallback;
import com.gg.ssp.net.e;
import com.gg.ssp.net.x.a.a.a;
import com.gg.ssp.ui.view.SspRectBodyView;
import com.gg.ssp.ui.view.SspRectVideoView;
import com.gg.ssp.ui.widget.skip.b;
import java.util.List;

public class SspRectGG implements b {
    private SspEntity.BidsBean mBidsBean;
    private Context mContext;
    private OnSspRectListener mListener;
    private a<SspEntity> mRectTask;
    private SspRectVideoView mSspRectVideoView;
    private SspSimpleCallback mSspSimpleCallback = new SspSimpleCallback() {
        /* class com.gg.ssp.ggs.view.SspRectGG.AnonymousClass2 */

        @Override // com.gg.ssp.ggs.listener.OnSspVideoListener, com.gg.ssp.ggs.listener.SspSimpleCallback
        public void onVideoStart() {
            super.onVideoStart();
        }

        @Override // com.gg.ssp.ggs.listener.OnSspVideoListener, com.gg.ssp.ggs.listener.SspSimpleCallback
        public void onVideoError(int i, String str) {
            super.onVideoError(i, str);
            if (SspRectGG.this.mListener != null) {
                SspRectGG.this.mListener.onError(new SspError(i, str));
            }
        }
    };

    public SspRectGG(Context context) {
        this.mContext = context;
    }

    public void load(String str, OnSspRectListener onSspRectListener) {
        this.mListener = onSspRectListener;
        getAd(str);
    }

    private void getAd(final String str) {
        this.mRectTask = new a<SspEntity>() {
            /* class com.gg.ssp.ggs.view.SspRectGG.AnonymousClass1 */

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
                            if (SspRectGG.this.mListener != null) {
                                SspRectGG.this.mListener.onError(c.b());
                            }
                            d.a("Rect request Failed");
                        } else if (bids.size() == 0) {
                            if (SspRectGG.this.mListener != null) {
                                SspRectGG.this.mListener.onError(c.c());
                            }
                            d.a("Rect request ads size is 0");
                        } else {
                            SspEntity.BidsBean bidsBean = bids.get(0);
                            if (bidsBean != null) {
                                if (bidsBean.isDefaultad() && SspRectGG.this.mListener != null) {
                                    SspRectGG.this.mListener.onError(c.d());
                                }
                                if ("sdk".equals(bidsBean.getSource())) {
                                    String alliance = bidsBean.getAlliance();
                                    if (alliance.startsWith("2")) {
                                        if (SspRectGG.this.mListener != null) {
                                            SspRectGG.this.mListener.onError(c.f());
                                        }
                                        d.a("Rect response GDT");
                                    } else if (alliance.startsWith("3")) {
                                        if (SspRectGG.this.mListener != null) {
                                            SspRectGG.this.mListener.onError(c.g());
                                        }
                                        d.a("Rect response CSJ");
                                    }
                                } else if (bidsBean.getNativeX() != null) {
                                    String styleid = bidsBean.getStyleid();
                                    if ("7".equals(styleid)) {
                                        SspRectGG.this.setSspRectImageView(bidsBean);
                                        d.a("Rect response image success");
                                    } else if ("17".equals(styleid)) {
                                        SspRectGG.this.setSspRectVideoView(bidsBean);
                                        d.a("Rect response video success");
                                    } else {
                                        if (SspRectGG.this.mListener != null) {
                                            SspRectGG.this.mListener.onError(c.h());
                                        }
                                        d.a("Rect response other styleId");
                                    }
                                } else {
                                    if (SspRectGG.this.mListener != null) {
                                        SspRectGG.this.mListener.onError(c.e());
                                    }
                                    d.a("Rect response bids is null");
                                }
                            } else {
                                if (SspRectGG.this.mListener != null) {
                                    SspRectGG.this.mListener.onError(c.e());
                                }
                                d.a("Rect response bids is null");
                            }
                        }
                    } else if (SspRectGG.this.mListener != null) {
                        SspRectGG.this.mListener.onError(c.a(sspEntity.getCode(), sspEntity.getMessage()));
                    }
                } else if (SspRectGG.this.mListener != null) {
                    SspRectGG.this.mListener.onError(c.b());
                }
            }

            /* access modifiers changed from: protected */
            @Override // com.gg.ssp.net.x.a.a.a
            public void onError(Throwable th, boolean z) {
                if (SspRectGG.this.mListener != null) {
                    SspRectGG.this.mListener.onError(c.a(th.getMessage()));
                }
            }
        };
        com.gg.ssp.net.x.a.c().a(this.mRectTask);
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void setSspRectImageView(SspEntity.BidsBean bidsBean) {
        SspEntity.BidsBean.NativeBean nativeX;
        if (bidsBean != null && (nativeX = bidsBean.getNativeX()) != null) {
            SspRectBodyView sspRectBodyView = new SspRectBodyView(this.mContext);
            sspRectBodyView.setValue(bidsBean);
            OnSspRectListener onSspRectListener = this.mListener;
            if (onSspRectListener != null) {
                onSspRectListener.onLoaded(sspRectBodyView);
            }
            h.a().a(nativeX.getImptrackers());
            this.mBidsBean = bidsBean;
            sspRectBodyView.setOnTouchListener(new com.gg.ssp.ui.widget.skip.a(this));
        }
    }

    @Override // com.gg.ssp.ui.widget.skip.b
    public void click(String str, String str2, String str3, String str4, String str5, String str6) {
        if (this.mBidsBean != null) {
            com.gg.ssp.config.d.a().a(this.mContext, this.mBidsBean, str, str2, str3, str4, str5, str6);
            OnSspRectListener onSspRectListener = this.mListener;
            if (onSspRectListener != null) {
                onSspRectListener.onClicked();
            }
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void setSspRectVideoView(SspEntity.BidsBean bidsBean) {
        this.mSspRectVideoView = new SspRectVideoView(this.mContext);
        this.mSspRectVideoView.a(bidsBean, this.mSspSimpleCallback);
        OnSspRectListener onSspRectListener = this.mListener;
        if (onSspRectListener != null) {
            onSspRectListener.onLoaded(this.mSspRectVideoView);
        }
    }

    public void onDestroy() {
        a<SspEntity> aVar = this.mRectTask;
        if (aVar != null) {
            aVar.cancel();
        }
        SspRectVideoView sspRectVideoView = this.mSspRectVideoView;
        if (sspRectVideoView != null) {
            sspRectVideoView.b();
        }
    }
}
