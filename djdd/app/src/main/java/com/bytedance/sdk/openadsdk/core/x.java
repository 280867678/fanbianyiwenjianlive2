package com.bytedance.sdk.openadsdk.core;

import a.b.a.g0;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import com.bytedance.sdk.openadsdk.TTDrawFeedAd;
import com.bytedance.sdk.openadsdk.TTFeedAd;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeDrawVideoTsView;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView;
import com.bytedance.sdk.openadsdk.multipro.b.a;
import com.bytedance.sdk.openadsdk.utils.af;
import com.bytedance.sdk.openadsdk.utils.u;
import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: TTDrawFeedAdImpl.java */
/* loaded from: classes.dex */
public class x extends y implements TTDrawFeedAd {
    private boolean m;
    private Bitmap n;
    private int o;
    private TTDrawFeedAd.DrawVideoListener p;

    /* JADX INFO: Access modifiers changed from: package-private */
    public x(@g0 Context context, @g0 k kVar, int i2) {
        super(context, kVar, i2);
    }

    private void h() {
        int i2 = this.o;
        if (i2 >= 200) {
            this.o = 200;
        } else if (i2 <= 20) {
            this.o = 20;
        }
    }

    /* renamed from: ًًًًًًٌٍٍٍٍٍٍُِّّٖٖٖٗٙ٘ٓٚٞٚٞٛٓٛٝٙ٘ٗٚٓٝٛٙ  reason: not valid java name and contains not printable characters */
    private static String m1897(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 36177));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 36291));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 2688));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًٌٌٍَُُُُُُُِّْْْٜٖٟٟٖٜٚٚٓٓٚٚٔٙٔٛٚ٘ٚٗٚ  reason: not valid java name and contains not printable characters */
    private static int m1898(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1256769449);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.bytedance.sdk.openadsdk.core.y
    public /* bridge */ /* synthetic */ a a() {
        return super.a();
    }

    @Override // com.bytedance.sdk.openadsdk.core.y, com.bytedance.sdk.openadsdk.core.video.nativevideo.c.b
    public /* bridge */ /* synthetic */ void a_() {
        super.a_();
    }

    @Override // com.bytedance.sdk.openadsdk.core.y, com.bytedance.sdk.openadsdk.core.video.nativevideo.c.b
    public /* bridge */ /* synthetic */ void c() {
        super.c();
    }

    @Override // com.bytedance.sdk.openadsdk.core.y, com.bytedance.sdk.openadsdk.core.video.nativevideo.c.b
    public /* bridge */ /* synthetic */ void d() {
        super.d();
    }

    @Override // com.bytedance.sdk.openadsdk.core.y, com.bytedance.sdk.openadsdk.core.video.nativevideo.c.b
    public /* bridge */ /* synthetic */ void e() {
        super.e();
    }

    @Override // com.bytedance.sdk.openadsdk.core.y, com.bytedance.sdk.openadsdk.core.video.nativevideo.c.AbstractC0066c
    public /* bridge */ /* synthetic */ void f() {
        super.f();
    }

    @Override // com.bytedance.sdk.openadsdk.core.y, com.bytedance.sdk.openadsdk.core.f.a, com.bytedance.sdk.openadsdk.TTNativeAd
    public View getAdView() {
        NativeDrawVideoTsView nativeDrawVideoTsView;
        if (!(this.f2140h == null || this.f2141i == null)) {
            if (g()) {
                try {
                    nativeDrawVideoTsView = new NativeDrawVideoTsView(this.f2141i, this.f2140h);
                    nativeDrawVideoTsView.setControllerStatusCallBack(new NativeVideoTsView.a() { // from class: com.bytedance.sdk.openadsdk.core.x.1
                        /* renamed from: ٌٌٌٌٌٍََََُِِّّْٕٜٕٜٖٙٓ٘٘٘٘ٗٓٛٔٓٝٞٝٝٝٛ٘ٝ  reason: not valid java name and contains not printable characters */
                        private static String m1899(String str) {
                            StringBuilder sb = new StringBuilder();
                            char[] charArray = str.toCharArray();
                            for (int i2 = 0; i2 < charArray.length; i2++) {
                                switch (i2 % 4) {
                                    case 0:
                                        sb.append((char) (charArray[i2] ^ 18609));
                                        break;
                                    case 1:
                                        sb.append((char) (charArray[i2] ^ 6699));
                                        break;
                                    case 2:
                                        sb.append((char) (charArray[i2] ^ 18358));
                                        break;
                                    default:
                                        sb.append((char) (charArray[i2] ^ 65535));
                                        break;
                                }
                            }
                            return sb.toString();
                        }

                        /* renamed from: ًًٌَُُُُُِِِّْْْٕٕٖٜٟٕٜٕٖٕٚٞ٘ٚٙٛٞٔٝٙٔٞٙ٘  reason: not valid java name and contains not printable characters */
                        private static int m1900(int i2) {
                            int[] iArr = new int[4];
                            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                            iArr[0] = i2 & ISdkLite.REGION_UNSET;
                            for (int i3 = 0; i3 < iArr.length; i3++) {
                                iArr[i3] = iArr[i3] ^ 531727341;
                            }
                            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                        }

                        @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView.a
                        public void a(boolean z, long j2, long j3, long j4, boolean z2) {
                            a aVar = ((y) x.this).f2884a;
                            aVar.f3441a = z;
                            aVar.f3445e = j2;
                            aVar.f3446f = j3;
                            aVar.f3447g = j4;
                            aVar.f3444d = z2;
                        }
                    });
                    nativeDrawVideoTsView.setVideoAdLoadListener(this);
                    nativeDrawVideoTsView.setVideoAdInteractionListener(this);
                    int d2 = af.d(this.f2140h.J());
                    nativeDrawVideoTsView.setIsAutoPlay(a(d2));
                    nativeDrawVideoTsView.setIsQuiet(n.h().a(d2));
                    nativeDrawVideoTsView.setCanInterruptVideoPlay(this.m);
                    if (this.n != null) {
                        nativeDrawVideoTsView.a(this.n, this.o);
                    }
                    nativeDrawVideoTsView.setDrawVideoListener(this.p);
                } catch (Exception unused) {
                }
                if (!g() && nativeDrawVideoTsView != null && nativeDrawVideoTsView.a(0L, true, false)) {
                    return nativeDrawVideoTsView;
                }
            }
            nativeDrawVideoTsView = null;
            if (!g()) {
            }
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.core.y, com.bytedance.sdk.openadsdk.TTFeedAd
    public /* bridge */ /* synthetic */ double getVideoDuration() {
        return super.getVideoDuration();
    }

    @Override // com.bytedance.sdk.openadsdk.TTDrawFeedAd
    public void setCanInterruptVideoPlay(boolean z) {
        this.m = z;
    }

    @Override // com.bytedance.sdk.openadsdk.TTDrawFeedAd
    public void setDrawVideoListener(TTDrawFeedAd.DrawVideoListener drawVideoListener) {
        this.p = drawVideoListener;
    }

    @Override // com.bytedance.sdk.openadsdk.TTDrawFeedAd
    public void setPauseIcon(Bitmap bitmap, int i2) {
        this.n = bitmap;
        this.o = i2;
        h();
    }

    @Override // com.bytedance.sdk.openadsdk.core.y, com.bytedance.sdk.openadsdk.TTFeedAd
    public /* bridge */ /* synthetic */ void setVideoAdListener(TTFeedAd.VideoAdListener videoAdListener) {
        super.setVideoAdListener(videoAdListener);
    }

    @Override // com.bytedance.sdk.openadsdk.core.y, com.bytedance.sdk.openadsdk.core.video.nativevideo.c.AbstractC0066c
    public /* bridge */ /* synthetic */ void a(int i2, int i3) {
        super.a(i2, i3);
    }

    @Override // com.bytedance.sdk.openadsdk.core.y, com.bytedance.sdk.openadsdk.core.video.nativevideo.c.b
    public /* bridge */ /* synthetic */ void a(long j2, long j3) {
        super.a(j2, j3);
    }

    private boolean a(int i2) {
        int c2 = n.h().c(i2);
        if (3 == c2) {
            return false;
        }
        if (1 != c2 || !u.d(this.f2141i)) {
            if (2 != c2) {
                return false;
            }
            if (!u.e(this.f2141i) && !u.d(this.f2141i)) {
                return false;
            }
        }
        return true;
    }
}
