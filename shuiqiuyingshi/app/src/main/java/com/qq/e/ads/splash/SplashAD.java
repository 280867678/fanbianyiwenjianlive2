package com.qq.e.ads.splash;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import com.qq.e.ads.LiteAbstractAD;
import com.qq.e.comm.adevent.ADEvent;
import com.qq.e.comm.adevent.ADListener;
import com.qq.e.comm.constants.LoadAdParams;
import com.qq.e.comm.pi.NSPVI;
import com.qq.e.comm.pi.POFactory;
import com.qq.e.comm.util.AdErrorConvertor;
import com.qq.e.comm.util.GDTLogger;

/* loaded from: classes6.dex */
public final class SplashAD extends LiteAbstractAD<NSPVI> {
    private volatile ViewGroup g;
    private volatile SplashADListener h;
    private volatile LoadAdParams i;
    private volatile boolean j;
    private volatile boolean k;
    private volatile boolean l;
    private volatile int m;
    private volatile byte[] n;
    private int o;

    /* loaded from: classes6.dex */
    private class ADListenerAdapter implements ADListener {
        private ADListenerAdapter() {
            SplashAD.this = r1;
        }

        @Override // com.qq.e.comm.adevent.ADListener
        public void onADEvent(ADEvent aDEvent) {
            if (SplashAD.this.h == null) {
                GDTLogger.d("SplashADListener == null");
                return;
            }
            switch (aDEvent.getType()) {
                case 100:
                    Long l = (Long) aDEvent.getParam(Long.class);
                    if (l == null) {
                        return;
                    }
                    SplashAD.this.h.onADLoaded(l.longValue());
                    return;
                case 101:
                    Integer num = (Integer) aDEvent.getParam(Integer.class);
                    if (num == null) {
                        return;
                    }
                    SplashAD.this.h.onNoAD(AdErrorConvertor.formatErrorCode(num.intValue()));
                    return;
                case 102:
                    SplashAD.this.h.onADPresent();
                    return;
                case 103:
                    SplashAD.this.h.onADExposure();
                    return;
                case 104:
                case 107:
                case 108:
                case 109:
                case 110:
                case 111:
                default:
                    return;
                case 105:
                    SplashAD.this.h.onADClicked();
                    return;
                case 106:
                    SplashAD.this.h.onADDismissed();
                    return;
                case 112:
                    Long l2 = (Long) aDEvent.getParam(Long.class);
                    if (l2 == null) {
                        return;
                    }
                    SplashAD.this.h.onADTick(l2.longValue());
                    return;
                case 113:
                    if (!(SplashAD.this.h instanceof SplashADZoomOutListener)) {
                        return;
                    }
                    ((SplashADZoomOutListener) SplashAD.this.h).onZoomOut();
                    return;
                case 114:
                    if (!(SplashAD.this.h instanceof SplashADZoomOutListener)) {
                        return;
                    }
                    ((SplashADZoomOutListener) SplashAD.this.h).onZoomOutPlayFinish();
                    return;
            }
        }
    }

    public SplashAD(Context context, String str, SplashADListener splashADListener) {
        this(context, str, splashADListener, 0);
    }

    public SplashAD(Context context, String str, SplashADListener splashADListener, int i) {
        this.j = false;
        this.h = splashADListener;
        this.o = i;
        a(context, str);
    }

    public SplashAD(Context context, String str, SplashADListener splashADListener, int i, String str2) {
        this.j = false;
        this.h = splashADListener;
        this.o = i;
        a(context, str, str2);
    }

    private void a(ViewGroup viewGroup, boolean z) {
        if (viewGroup == null) {
            GDTLogger.e("传入参数有误：传入container参数为空");
            a(4001);
            return;
        }
        T t = this.f4023a;
        if (t == 0) {
            this.l = z;
            this.g = viewGroup;
            return;
        }
        NSPVI nspvi = (NSPVI) t;
        if (z) {
            nspvi.fetchFullScreenAndShowIn(viewGroup);
        } else {
            nspvi.fetchAndShowIn(viewGroup);
        }
    }

    private void a(boolean z) {
        if (!a()) {
            return;
        }
        if (!b()) {
            this.l = z;
            this.k = true;
            return;
        }
        T t = this.f4023a;
        if (t == 0) {
            a("fetchAdInner");
            return;
        }
        NSPVI nspvi = (NSPVI) t;
        if (z) {
            nspvi.fetchFullScreenAdOnly();
        } else {
            nspvi.fetchAdOnly();
        }
    }

    private void b(ViewGroup viewGroup, boolean z) {
        if (viewGroup == null) {
            GDTLogger.e("传入参数错误，container参数为空");
            a(4001);
            return;
        }
        T t = this.f4023a;
        if (t == 0) {
            this.g = viewGroup;
            return;
        }
        NSPVI nspvi = (NSPVI) t;
        if (z) {
            nspvi.showFullScreenAd(viewGroup);
        } else {
            nspvi.showAd(viewGroup);
        }
    }

    @Override // com.qq.e.ads.AbstractAD
    protected Object a(Context context, POFactory pOFactory, String str, String str2, String str3) {
        return pOFactory.getNativeSplashAdView(context, str, str2, str3);
    }

    @Override // com.qq.e.ads.AbstractAD
    protected void b(int i) {
        if (this.h != null) {
            this.h.onNoAD(AdErrorConvertor.formatErrorCode(i));
        }
    }

    public void fetchAdOnly() {
        a(false);
    }

    public void fetchAndShowIn(ViewGroup viewGroup) {
        a(viewGroup, false);
    }

    public void fetchFullScreenAdOnly() {
        a(true);
    }

    public void fetchFullScreenAndShowIn(ViewGroup viewGroup) {
        a(viewGroup, true);
    }

    public String getAdNetWorkName() {
        T t = this.f4023a;
        if (t != 0) {
            return ((NSPVI) t).getAdNetWorkName();
        }
        a("getAdNetWorkName");
        return null;
    }

    public Bitmap getZoomOutBitmap() {
        T t = this.f4023a;
        if (t != 0) {
            return ((NSPVI) t).getZoomOutBitmap();
        }
        a("getZoomOutBitmap");
        return null;
    }

    public void preLoad() {
        if (!a()) {
            return;
        }
        if (!b()) {
            this.j = true;
            return;
        }
        T t = this.f4023a;
        if (t != 0) {
            ((NSPVI) t).preload();
        } else {
            a("preLoad");
        }
    }

    @Deprecated
    public void setAdLogoMargin(int i, int i2) {
    }

    public void setDeveloperLogo(int i) {
        T t = this.f4023a;
        if (t == 0) {
            this.m = i;
        } else {
            ((NSPVI) t).setDeveloperLogo(i);
        }
    }

    public void setDeveloperLogo(byte[] bArr) {
        T t = this.f4023a;
        if (t == 0) {
            this.n = bArr;
        } else {
            ((NSPVI) t).setDeveloperLogo(bArr);
        }
    }

    public void setLoadAdParams(LoadAdParams loadAdParams) {
        T t = this.f4023a;
        if (t != 0) {
            ((NSPVI) t).setLoadAdParams(loadAdParams);
        } else {
            this.i = loadAdParams;
        }
    }

    @Deprecated
    public void setPreloadView(View view) {
    }

    public void showAd(ViewGroup viewGroup) {
        b(viewGroup, false);
    }

    public void showFullScreenAd(ViewGroup viewGroup) {
        b(viewGroup, true);
    }

    public void zoomOutAnimationFinish() {
        T t = this.f4023a;
        if (t != 0) {
            ((NSPVI) t).zoomOutAnimationFinish();
        } else {
            a("zoomOutAnimationFinish");
        }
    }

    @Override // com.qq.e.ads.AbstractAD
    protected void a(Object obj) {
        NSPVI nspvi = (NSPVI) obj;
        if (this.i != null) {
            nspvi.setLoadAdParams(this.i);
        }
        if (this.m != 0) {
            nspvi.setDeveloperLogo(this.m);
        }
        if (this.n != null) {
            nspvi.setDeveloperLogo(this.n);
        }
        nspvi.setFetchDelay(this.o);
        nspvi.setAdListener(new ADListenerAdapter());
        if ((this.h instanceof SplashADZoomOutListener) && ((SplashADZoomOutListener) this.h).isSupportZoomOut()) {
            nspvi.setSupportZoomOut(true);
        }
        if (this.g != null) {
            if (this.l) {
                fetchFullScreenAndShowIn(this.g);
            } else {
                fetchAndShowIn(this.g);
            }
        }
        if (this.j) {
            nspvi.preload();
            this.j = false;
        }
        if (this.k) {
            if (this.l) {
                nspvi.fetchFullScreenAdOnly();
            } else {
                nspvi.fetchAdOnly();
            }
            this.k = false;
        }
    }
}
