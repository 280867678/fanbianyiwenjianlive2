package com.bytedance.sdk.openadsdk.core;

import a.b.a.g0;
import android.content.Context;
import android.view.View;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTFeedAd;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.core.f.a;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.c;
import com.bytedance.sdk.openadsdk.utils.af;
import com.bytedance.sdk.openadsdk.utils.u;
import com.pgl.sys.ces.out.ISdkLite;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: TTFeedAdImpl.java */
/* loaded from: classes.dex */
public class y extends a implements TTFeedAd, c.b, c.AbstractC0066c {

    /* renamed from: e  reason: collision with root package name */
    AdSlot f2888e;

    /* renamed from: f  reason: collision with root package name */
    int f2889f;
    private TTFeedAd.VideoAdListener m;

    /* renamed from: b  reason: collision with root package name */
    boolean f2885b = false;

    /* renamed from: c  reason: collision with root package name */
    boolean f2886c = true;

    /* renamed from: a  reason: collision with root package name */
    com.bytedance.sdk.openadsdk.multipro.b.a f2884a = new com.bytedance.sdk.openadsdk.multipro.b.a();

    /* renamed from: d  reason: collision with root package name */
    int f2887d = af.d(this.f2140h.J());

    /* JADX INFO: Access modifiers changed from: package-private */
    public y(@g0 Context context, @g0 k kVar, int i2) {
        super(context, kVar, i2);
        this.f2889f = i2;
        a(this.f2887d);
    }

    private void a(int i2) {
        int c2 = n.h().c(i2);
        if (3 == c2) {
            this.f2885b = false;
            this.f2886c = false;
        } else if (1 == c2 && u.d(this.f2141i)) {
            this.f2885b = false;
            this.f2886c = true;
        } else if (2 == c2) {
            if (u.e(this.f2141i) || u.d(this.f2141i)) {
                this.f2885b = false;
                this.f2886c = true;
            }
        } else if (4 == c2) {
            this.f2885b = true;
        }
    }

    /* renamed from: ًًًٌٍََََُّّْْٖٜٖٕٕٜٕٔٝ٘ٞٔٙٔٔٝٙٚٝٗٙٝٗٙٝٓ  reason: not valid java name and contains not printable characters */
    private static int m1901(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-2115368861);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٌٌٍٍَُُِِِّّْْْٜٖٖٖٙٚٛٗٔٗ٘٘ٛ٘ٙٙٓٚ٘ٛٗٗٞ  reason: not valid java name and contains not printable characters */
    private static String m1902(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 20484));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 35441));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 35312));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public void a_() {
        TTFeedAd.VideoAdListener videoAdListener = this.m;
        if (videoAdListener != null) {
            videoAdListener.onVideoAdComplete(this);
        }
    }

    public void c() {
        TTFeedAd.VideoAdListener videoAdListener = this.m;
        if (videoAdListener != null) {
            videoAdListener.onVideoAdContinuePlay(this);
        }
    }

    public void d() {
        TTFeedAd.VideoAdListener videoAdListener = this.m;
        if (videoAdListener != null) {
            videoAdListener.onVideoAdPaused(this);
        }
    }

    public void e() {
        TTFeedAd.VideoAdListener videoAdListener = this.m;
        if (videoAdListener != null) {
            videoAdListener.onVideoAdStartPlay(this);
        }
    }

    public void f() {
        TTFeedAd.VideoAdListener videoAdListener = this.m;
        if (videoAdListener != null) {
            videoAdListener.onVideoLoad(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean g() {
        return getImageMode() == 5 || getImageMode() == 15;
    }

    @Override // com.bytedance.sdk.openadsdk.core.f.a, com.bytedance.sdk.openadsdk.TTNativeAd
    public View getAdView() {
        NativeVideoTsView nativeVideoTsView;
        if (!(this.f2140h == null || this.f2141i == null)) {
            if (g()) {
                try {
                    nativeVideoTsView = new NativeVideoTsView(this.f2141i, this.f2140h);
                    nativeVideoTsView.setControllerStatusCallBack(new NativeVideoTsView.a() { // from class: com.bytedance.sdk.openadsdk.core.y.1
                        /* renamed from: ًًٌٌٍٍٍََُُِِِِْْٖٖٟٖٕٜٟٖ٘٘ٗٔٔٛ٘ٔٝٞٚٗٞٛٓ  reason: not valid java name and contains not printable characters */
                        private static int m1903(int i2) {
                            int[] iArr = new int[4];
                            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                            iArr[0] = i2 & ISdkLite.REGION_UNSET;
                            for (int i3 = 0; i3 < iArr.length; i3++) {
                                iArr[i3] = iArr[i3] ^ 1699591748;
                            }
                            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                        }

                        /* renamed from: ًٌٌٍٍٍٍََُِِِّّّّّّٟٜٜٖٜٕٟٙٗٗٓٛ٘ٞٙٙٔٓٞٝٗ  reason: not valid java name and contains not printable characters */
                        private static String m1904(String str) {
                            StringBuilder sb = new StringBuilder();
                            char[] charArray = str.toCharArray();
                            for (int i2 = 0; i2 < charArray.length; i2++) {
                                switch (i2 % 4) {
                                    case 0:
                                        sb.append((char) (charArray[i2] ^ 16716));
                                        break;
                                    case 1:
                                        sb.append((char) (charArray[i2] ^ 22461));
                                        break;
                                    case 2:
                                        sb.append((char) (charArray[i2] ^ 60934));
                                        break;
                                    default:
                                        sb.append((char) (charArray[i2] ^ 65535));
                                        break;
                                }
                            }
                            return sb.toString();
                        }

                        @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView.a
                        public void a(boolean z, long j2, long j3, long j4, boolean z2) {
                            com.bytedance.sdk.openadsdk.multipro.b.a aVar = y.this.f2884a;
                            aVar.f3441a = z;
                            aVar.f3445e = j2;
                            aVar.f3446f = j3;
                            aVar.f3447g = j4;
                            aVar.f3444d = z2;
                        }
                    });
                    nativeVideoTsView.setVideoAdLoadListener(this);
                    nativeVideoTsView.setVideoAdInteractionListener(this);
                    if (5 == this.f2889f) {
                        nativeVideoTsView.setIsAutoPlay(this.f2885b ? this.f2888e.isAutoPlay() : this.f2886c);
                    } else {
                        nativeVideoTsView.setIsAutoPlay(this.f2886c);
                    }
                    nativeVideoTsView.setIsQuiet(n.h().a(this.f2887d));
                } catch (Exception unused) {
                }
                if (!g() && nativeVideoTsView != null && nativeVideoTsView.a(0L, true, false)) {
                    return nativeVideoTsView;
                }
            }
            nativeVideoTsView = null;
            if (!g()) {
            }
        }
        return null;
    }

    public double getVideoDuration() {
        k kVar = this.f2140h;
        if (kVar == null || kVar.t() == null) {
            return 0.0d;
        }
        return this.f2140h.t().d();
    }

    public void setVideoAdListener(TTFeedAd.VideoAdListener videoAdListener) {
        this.m = videoAdListener;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public y(@g0 Context context, @g0 k kVar, int i2, AdSlot adSlot) {
        super(context, kVar, i2);
        this.f2889f = i2;
        this.f2888e = adSlot;
        a(this.f2887d);
    }

    public void a(int i2, int i3) {
        TTFeedAd.VideoAdListener videoAdListener = this.m;
        if (videoAdListener != null) {
            videoAdListener.onVideoError(i2, i3);
        }
    }

    public void a(long j2, long j3) {
        TTFeedAd.VideoAdListener videoAdListener = this.m;
        if (videoAdListener != null) {
            videoAdListener.onProgressUpdate(j2, j3);
        }
    }

    public com.bytedance.sdk.openadsdk.multipro.b.a a() {
        return this.f2884a;
    }
}
