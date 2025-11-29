package com.bytedance.sdk.openadsdk.core;

import a.b.a.d0;
import a.b.a.g0;
import com.bytedance.sdk.openadsdk.TTFullScreenVideoAd;
import com.bytedance.sdk.openadsdk.TTRewardVideoAd;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.c;
import com.bytedance.sdk.openadsdk.downloadnew.core.a;
import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: SingleAppData.java */
/* loaded from: classes.dex */
public class t {

    /* renamed from: a  reason: collision with root package name */
    private static t f2411a;

    /* renamed from: b  reason: collision with root package name */
    private c f2412b;

    /* renamed from: d  reason: collision with root package name */
    private k f2414d;

    /* renamed from: e  reason: collision with root package name */
    private TTRewardVideoAd.RewardAdInteractionListener f2415e;

    /* renamed from: f  reason: collision with root package name */
    private a f2416f;

    /* renamed from: g  reason: collision with root package name */
    private TTFullScreenVideoAd.FullScreenVideoAdInteractionListener f2417g;

    /* renamed from: c  reason: collision with root package name */
    private boolean f2413c = true;

    /* renamed from: h  reason: collision with root package name */
    private boolean f2418h = false;

    private t() {
    }

    @d0
    public static t a() {
        if (f2411a == null) {
            f2411a = new t();
        }
        return f2411a;
    }

    /* renamed from: ًًٌٌٍٍِِِّْْٟٟٟٜٜٕٕٖٙٚ٘ٔٛٙٙٔٛٛٔٗٗٚٔ٘ٚ٘ٙٛ  reason: not valid java name and contains not printable characters */
    private static String m1537(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 14177));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 30211));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 62598));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌََُْٟٖٖٜٕٕٖٜٖٖٓٝٝٔٓٓٙٚ٘ٝٝٔٛٝٗٔ٘ٔٛٛٛٝٓ٘  reason: not valid java name and contains not printable characters */
    private static int m1538(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1351285472;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public boolean b() {
        return this.f2413c;
    }

    @g0
    public k c() {
        return this.f2414d;
    }

    public TTRewardVideoAd.RewardAdInteractionListener d() {
        return this.f2415e;
    }

    public TTFullScreenVideoAd.FullScreenVideoAdInteractionListener e() {
        return this.f2417g;
    }

    public a f() {
        return this.f2416f;
    }

    public void g() {
        this.f2412b = null;
        this.f2414d = null;
        this.f2415e = null;
        this.f2417g = null;
        this.f2416f = null;
        this.f2418h = false;
        this.f2413c = true;
    }

    public void b(boolean z) {
        this.f2418h = z;
    }

    public void a(boolean z) {
        this.f2413c = z;
    }

    public void a(k kVar) {
        this.f2414d = kVar;
    }

    public void a(TTFullScreenVideoAd.FullScreenVideoAdInteractionListener fullScreenVideoAdInteractionListener) {
        this.f2417g = fullScreenVideoAdInteractionListener;
    }

    public void a(TTRewardVideoAd.RewardAdInteractionListener rewardAdInteractionListener) {
        this.f2415e = rewardAdInteractionListener;
    }

    public void a(a aVar) {
        this.f2416f = aVar;
    }
}
