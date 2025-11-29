package com.bytedance.sdk.openadsdk.core.video.rewardvideo;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.IListenerManager;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.TTAppDownloadListener;
import com.bytedance.sdk.openadsdk.TTRewardVideoAd;
import com.bytedance.sdk.openadsdk.activity.TTRewardExpressVideoActivity;
import com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity;
import com.bytedance.sdk.openadsdk.core.t;
import com.bytedance.sdk.openadsdk.downloadnew.core.a;
import com.bytedance.sdk.openadsdk.multipro.aidl.b.d;
import com.bytedance.sdk.openadsdk.multipro.aidl.b.e;
import com.bytedance.sdk.openadsdk.multipro.b;
import com.bytedance.sdk.openadsdk.utils.b;
import com.bytedance.sdk.openadsdk.utils.j;
import com.bytedance.sdk.openadsdk.utils.s;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* compiled from: TTRewardVideoAdImpl.java */
/* loaded from: classes.dex */
class k implements TTRewardVideoAd {

    /* renamed from: a  reason: collision with root package name */
    private final Context f2644a;

    /* renamed from: b  reason: collision with root package name */
    private final com.bytedance.sdk.openadsdk.core.e.k f2645b;

    /* renamed from: c  reason: collision with root package name */
    private final AdSlot f2646c;

    /* renamed from: d  reason: collision with root package name */
    private TTRewardVideoAd.RewardAdInteractionListener f2647d;

    /* renamed from: e  reason: collision with root package name */
    private a f2648e;

    /* renamed from: g  reason: collision with root package name */
    private boolean f2650g;

    /* renamed from: h  reason: collision with root package name */
    private String f2651h;

    /* renamed from: i  reason: collision with root package name */
    private TTAppDownloadListener f2652i;

    /* renamed from: j  reason: collision with root package name */
    private String f2653j;
    private String l;

    /* renamed from: f  reason: collision with root package name */
    private boolean f2649f = true;

    /* renamed from: k  reason: collision with root package name */
    private AtomicBoolean f2654k = new AtomicBoolean(false);

    /* JADX INFO: Access modifiers changed from: package-private */
    public k(Context context, com.bytedance.sdk.openadsdk.core.e.k kVar, AdSlot adSlot) {
        this.f2644a = context;
        this.f2645b = kVar;
        this.f2646c = adSlot;
        if (getInteractionType() == 4) {
            this.f2648e = com.bytedance.sdk.openadsdk.downloadnew.a.a(this.f2644a, this.f2645b, m1763("첋靯샒ﾞ첋靮샀ﾛ첦靼샌ﾛ천靥").intern());
        }
        this.f2650g = false;
        this.l = j.a(this.f2645b.hashCode() + this.f2645b.X().toString());
    }

    /* renamed from: ٌٌٍٍََِِّّّْْْْٖٟٜٟٕٚٝ٘ٗٚٔٓٛٞٞٙٙٙٞٛٗٙٗٚٙ  reason: not valid java name and contains not printable characters */
    private static String m1763(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 52473));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 38666));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 49317));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًٌٌٍٍٍٍُِِّّّْْْْْٟٕٖٕٟٖٛٓٗٗٚٚٙٝٞ٘ٔٝٚٙ  reason: not valid java name and contains not printable characters */
    private static int m1764(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1211551784;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.bytedance.sdk.openadsdk.TTRewardVideoAd
    public int getInteractionType() {
        com.bytedance.sdk.openadsdk.core.e.k kVar = this.f2645b;
        if (kVar == null) {
            return -1;
        }
        return kVar.v();
    }

    @Override // com.bytedance.sdk.openadsdk.TTRewardVideoAd
    public Map<String, Object> getMediaExtraInfo() {
        com.bytedance.sdk.openadsdk.core.e.k kVar = this.f2645b;
        if (kVar != null) {
            return kVar.R();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.TTRewardVideoAd
    public void setDownloadListener(TTAppDownloadListener tTAppDownloadListener) {
        a aVar = this.f2648e;
        if (aVar != null) {
            aVar.a(tTAppDownloadListener);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.TTRewardVideoAd
    public void setRewardAdInteractionListener(TTRewardVideoAd.RewardAdInteractionListener rewardAdInteractionListener) {
        this.f2647d = rewardAdInteractionListener;
        a(0);
    }

    @Override // com.bytedance.sdk.openadsdk.TTRewardVideoAd
    public void setShowDownLoadBar(boolean z) {
        this.f2649f = z;
    }

    @Override // com.bytedance.sdk.openadsdk.TTRewardVideoAd
    public void showRewardVideoAd(Activity activity) {
        Intent intent;
        if (Looper.getMainLooper() != Looper.myLooper()) {
            s.e(m1763("청非샷ﾚ첎靫샗ﾛ첯靣상ﾚ첖靋상ﾶ첔靺색").intern(), m1763("첊面샊ﾈ첫靯샒ﾞ첋靮샳ﾖ첝靯샊ﾾ첝霪샀ﾍ첋靥샗ￍ쳃霪샋ﾐ첍霪새ﾞ첐靤삅ﾓ첖靥샕ﾚ첋").intern());
            throw new IllegalStateException(m1763("苴៷鞍꒯뉆\ued01䲦諗쳙非샱ﾭ천靽샄ﾍ첝靜샌ﾛ천靥샤ﾛ쳗靹샍ﾐ첎靘샀ﾈ처靸상ﾩ첐靮샀ﾐ첸靮").intern());
        } else if (!this.f2654k.get()) {
            this.f2654k.set(true);
            com.bytedance.sdk.openadsdk.core.e.k kVar = this.f2645b;
            if (kVar != null && kVar.t() != null) {
                if (this.f2645b.r() != null) {
                    intent = new Intent(this.f2644a, TTRewardExpressVideoActivity.class);
                } else {
                    intent = new Intent(this.f2644a, TTRewardVideoActivity.class);
                }
                intent.addFlags(268435456);
                intent.putExtra(m1763("첋靯샒ﾞ첋靮샺ﾑ처靧샀").intern(), this.f2646c.getRewardName());
                intent.putExtra(m1763("첋靯샒ﾞ첋靮샺ﾞ첔靥샐ﾑ첍").intern(), this.f2646c.getRewardAmount());
                intent.putExtra(m1763("첔靯상ﾖ처靕샀ﾇ첍靸샄").intern(), this.f2646c.getMediaExtra());
                intent.putExtra(m1763("첌靹샀ﾍ첦靣상").intern(), this.f2646c.getUserID());
                intent.putExtra(m1763("첊面샊ﾈ첦靮샊ﾈ첗靦샊ﾞ첝靕샇ﾞ첋").intern(), this.f2649f);
                intent.putExtra(m1763("첖靸샌ﾚ첗靾샄ﾋ첐靥샋").intern(), this.f2646c.getOrientation());
                if (!TextUtils.isEmpty(this.f2653j)) {
                    intent.putExtra(m1763("첋靣샑ﾠ첊革샀ﾑ천").intern(), this.f2653j);
                }
                if (this.f2650g) {
                    intent.putExtra(m1763("첏靣상ﾚ첖靕샆ﾞ첚面샀ﾠ첌靸색").intern(), this.f2651h);
                }
                if (b.b()) {
                    intent.putExtra(m1763("첔靿색ﾋ첐靕샕ﾍ첖革샀ﾌ첊靕새ﾞ첍靯샗ﾖ처靦새ﾚ첍靫").intern(), this.f2645b.X().toString());
                    intent.putExtra(m1763("첔靿색ﾋ첐靕샕ﾍ첖革샀ﾌ첊靕새ﾚ첍靫샺ﾒ첝霿").intern(), this.l);
                } else {
                    t.a().g();
                    t.a().a(this.f2645b);
                    t.a().a(this.f2647d);
                    t.a().a(this.f2648e);
                    this.f2647d = null;
                }
                com.bytedance.sdk.openadsdk.utils.b.a(this.f2644a, intent, new b.a() { // from class: com.bytedance.sdk.openadsdk.core.video.rewardvideo.k.1
                    /* renamed from: ًًًًًٌٌٍَُُِِِّّّّْٕٟٖٜٕٟٚٝٗٓٙ٘ٗٓٔٚٓٝٓ٘ٓ  reason: not valid java name and contains not printable characters */
                    private static String m1765(String str) {
                        StringBuilder sb = new StringBuilder();
                        char[] charArray = str.toCharArray();
                        for (int i2 = 0; i2 < charArray.length; i2++) {
                            switch (i2 % 4) {
                                case 0:
                                    sb.append((char) (charArray[i2] ^ 40250));
                                    break;
                                case 1:
                                    sb.append((char) (charArray[i2] ^ 25254));
                                    break;
                                case 2:
                                    sb.append((char) (charArray[i2] ^ 4760));
                                    break;
                                default:
                                    sb.append((char) (charArray[i2] ^ 65535));
                                    break;
                            }
                        }
                        return sb.toString();
                    }

                    /* renamed from: ًًًٌٌٌٌََُُُُِّٕٕٖٕٜٖٕٖٜٞ٘ٓٙ٘ٛٓٛٗٙٛٛٓ٘ٞٝ  reason: not valid java name and contains not printable characters */
                    private static int m1766(int i2) {
                        int[] iArr = new int[4];
                        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                        iArr[0] = i2 & ISdkLite.REGION_UNSET;
                        for (int i3 = 0; i3 < iArr.length; i3++) {
                            iArr[i3] = iArr[i3] ^ 611805690;
                        }
                        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                    }

                    @Override // com.bytedance.sdk.openadsdk.utils.b.a
                    public void a() {
                    }

                    @Override // com.bytedance.sdk.openadsdk.utils.b.a
                    public void a(Throwable th) {
                        s.c(m1765("鵮拲ዊﾚ鵍拇ዪﾛ鵬拏ዼﾚ鵕拧ዼﾶ鵗拖ዴ").intern(), m1765("鵉拎ዷﾈ鴚拔ዽﾈ鵛拔ዼ\uffdf鵌拏ዼﾚ鵕抆ዽﾍ鵈拉ዪￅ鴚").intern(), th);
                    }
                });
                if (!TextUtils.isEmpty(this.f2645b.J())) {
                    try {
                        String optString = new JSONObject(this.f2645b.J()).optString(m1763("첋靣샑").intern(), null);
                        AdSlot b2 = h.a(this.f2644a).b(optString);
                        h.a(this.f2644a).a(optString);
                        if (b2 != null) {
                            if (!this.f2650g || TextUtils.isEmpty(this.f2651h)) {
                                h.a(this.f2644a).a(b2);
                            } else {
                                h.a(this.f2644a).b(b2);
                            }
                        }
                    } catch (Throwable unused) {
                    }
                }
            }
        }
    }

    public void a(String str) {
        if (!this.f2654k.get()) {
            this.f2650g = true;
            this.f2651h = str;
        }
    }

    private void a(final int i2) {
        if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
            new Thread(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.rewardvideo.k.2
                /* renamed from: ٌٌٌٍٍََُُُُِّّْْٟٕٕٕٛٚٓٗٓٚٝٚ٘ٔ٘ٞٚٔٓٝٔٛٛٗ  reason: not valid java name and contains not printable characters */
                private static int m1767(int i3) {
                    int[] iArr = new int[4];
                    iArr[3] = (i3 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i3 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i3 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i3 & ISdkLite.REGION_UNSET;
                    for (int i4 = 0; i4 < iArr.length; i4++) {
                        iArr[i4] = iArr[i4] ^ 521207530;
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                /* renamed from: ًًٌٌٌٍَُُِِْْْْٜٕٖٜٖٜٟٜٟٟٟٕٟٜٗٗٛ٘ٙٞٛٓٝٗٝ  reason: not valid java name and contains not printable characters */
                private static String m1768(String str) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str.toCharArray();
                    for (int i3 = 0; i3 < charArray.length; i3++) {
                        switch (i3 % 4) {
                            case 0:
                                sb.append((char) (charArray[i3] ^ 46452));
                                break;
                            case 1:
                                sb.append((char) (charArray[i3] ^ 6472));
                                break;
                            case 2:
                                sb.append((char) (charArray[i3] ^ 22856));
                                break;
                            default:
                                sb.append((char) (charArray[i3] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                @Override // java.lang.Runnable
                public void run() {
                    com.bytedance.sdk.openadsdk.multipro.aidl.a a2 = com.bytedance.sdk.openadsdk.multipro.aidl.a.a(k.this.f2644a);
                    int i3 = i2;
                    if (i3 != 0) {
                        if (i3 == 3 && k.this.f2652i != null) {
                            e eVar = new e(k.this.f2652i);
                            IListenerManager asInterface = IListenerManager.Stub.asInterface(a2.a(3));
                            if (asInterface != null) {
                                try {
                                    asInterface.registerTTAppDownloadListener(k.this.l, eVar);
                                } catch (RemoteException e2) {
                                    e2.printStackTrace();
                                }
                            }
                        }
                    } else if (k.this.f2647d != null) {
                        String intern = m1768("딹\u193d夤ﾋ딝ᤘ夺ﾐ딗\u192d夻ﾌ").intern();
                        s.b(intern, m1768("딇\u193c天ﾍ딀ᥨ夺ﾚ딓ᤡ夻ﾋ딑᤺多ﾚ딃ᤩ夺ﾛ딢ᤡ夬ﾚ딛ᤄ夡ﾌ딀\u192d夦ﾚ딆ᥨ奩\uffdf").intern());
                        d dVar = new d(k.this.f2647d);
                        IListenerManager asInterface2 = IListenerManager.Stub.asInterface(a2.a(0));
                        if (asInterface2 != null) {
                            try {
                                asInterface2.registerRewardVideoListener(k.this.l, dVar);
                                s.b(intern, m1768("딑ᤦ夬\uffdf딆\u192d夯ﾖ딇\u193c夭ﾍ딦\u192d夿ﾞ딆\u192c夞ﾖ딐\u192d大ﾳ딝᤻夼ﾚ딚\u192d夺\uffdf땕ᥨ").intern());
                            } catch (RemoteException e3) {
                                e3.printStackTrace();
                            }
                        }
                    }
                }
            }).start();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.TTRewardVideoAd
    public void showRewardVideoAd(Activity activity, TTAdConstant.RitScenes ritScenes, String str) {
        if (ritScenes == null) {
            s.e(m1763("청非샷ﾚ첎靫샗ﾛ첯靣상ﾚ첖靋상ﾶ첔靺색").intern(), m1763("청面샀\uffdf첉靫샗ﾞ첔霪샗ﾖ첍静샆ﾚ첗靯샖\uffdf첚靫샋\uffdf첗靥샑\uffdf첛靯삅ﾑ첌靦색\uffde").intern());
            return;
        }
        if (ritScenes == TTAdConstant.RitScenes.CUSTOMIZE_SCENES) {
            this.f2653j = str;
        } else {
            this.f2653j = ritScenes.getScenesName();
        }
        showRewardVideoAd(activity);
    }
}
