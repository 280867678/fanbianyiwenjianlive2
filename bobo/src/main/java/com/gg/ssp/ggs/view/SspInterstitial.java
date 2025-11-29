package com.gg.ssp.ggs.view;

import android.content.Context;
import com.gg.ssp.a.d;
import com.gg.ssp.config.c;
import com.gg.ssp.ggs.entity.SspEntity;
import com.gg.ssp.ggs.listener.OnSspInteractionListener;
import com.gg.ssp.net.e;
import com.gg.ssp.net.x.a.a.a;
import com.gg.ssp.ui.view.SspIInteractionDialog;
import com.gg.ssp.ui.widget.xpopup.b;
import java.util.List;

public class SspInterstitial {
    private Context mContext;
    private a<SspEntity> mInsertScreenTask;
    private OnSspInteractionListener mListener;

    public SspInterstitial(Context context) {
        this.mContext = context;
    }

    public void load(String str, OnSspInteractionListener onSspInteractionListener) {
        this.mListener = onSspInteractionListener;
        getAd(str);
    }

    private void getAd(final String str) {
        this.mInsertScreenTask = new a<SspEntity>() {
            /* class com.gg.ssp.ggs.view.SspInterstitial.AnonymousClass1 */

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
                            if (SspInterstitial.this.mListener != null) {
                                SspInterstitial.this.mListener.onError(c.b());
                            }
                            d.a("insertAD request Failed");
                        } else if (bids.size() == 0) {
                            if (SspInterstitial.this.mListener != null) {
                                SspInterstitial.this.mListener.onError(c.c());
                            }
                            d.a("insertAD request ads size is 0");
                        } else {
                            SspEntity.BidsBean bidsBean = bids.get(0);
                            if (bidsBean != null) {
                                if (bidsBean.isDefaultad() && SspInterstitial.this.mListener != null) {
                                    SspInterstitial.this.mListener.onError(c.d());
                                }
                                if ("sdk".equals(bidsBean.getSource())) {
                                    String alliance = bidsBean.getAlliance();
                                    if (alliance.startsWith("2")) {
                                        if (SspInterstitial.this.mListener != null) {
                                            SspInterstitial.this.mListener.onError(c.f());
                                        }
                                        d.a("insertAD response GDT");
                                    } else if (alliance.startsWith("3")) {
                                        if (SspInterstitial.this.mListener != null) {
                                            SspInterstitial.this.mListener.onError(c.g());
                                        }
                                        d.a("insertAD response CSJ");
                                    }
                                } else if (bidsBean.getNativeX() != null) {
                                    SspInterstitial.this.setSspInsertScreen(bidsBean);
                                }
                            } else {
                                if (SspInterstitial.this.mListener != null) {
                                    SspInterstitial.this.mListener.onError(c.e());
                                }
                                d.a("insertAD response Bids is null");
                            }
                        }
                    } else if (SspInterstitial.this.mListener != null) {
                        SspInterstitial.this.mListener.onError(c.a(sspEntity.getCode(), sspEntity.getMessage()));
                    }
                } else if (SspInterstitial.this.mListener != null) {
                    SspInterstitial.this.mListener.onError(c.b());
                }
            }

            /* access modifiers changed from: protected */
            @Override // com.gg.ssp.net.x.a.a.a
            public void onError(Throwable th, boolean z) {
                if (SspInterstitial.this.mListener != null) {
                    SspInterstitial.this.mListener.onError(c.a(th.getMessage()));
                }
            }
        };
        com.gg.ssp.net.x.a.c().a(this.mInsertScreenTask);
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void setSspInsertScreen(SspEntity.BidsBean bidsBean) {
        if (bidsBean != null) {
            new b(this.mContext).a((Boolean) false).a(com.gg.ssp.ui.widget.xpopup.b.a.DialogShowAnimator).a(new SspIInteractionDialog(this.mContext, bidsBean, this.mListener)).d();
        }
    }

    public void onDestroy() {
        a<SspEntity> aVar = this.mInsertScreenTask;
        if (aVar != null) {
            aVar.cancel();
        }
    }
}
