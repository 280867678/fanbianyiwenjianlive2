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
import com.bytedance.sdk.openadsdk.TTFullScreenVideoAd;
import com.bytedance.sdk.openadsdk.activity.TTFullScreenExpressVideoActivity;
import com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.core.t;
import com.bytedance.sdk.openadsdk.downloadnew.core.a;
import com.bytedance.sdk.openadsdk.multipro.aidl.b.c;
import com.bytedance.sdk.openadsdk.multipro.aidl.b.e;
import com.bytedance.sdk.openadsdk.multipro.b;
import com.bytedance.sdk.openadsdk.utils.b;
import com.bytedance.sdk.openadsdk.utils.s;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: TTFullScreenVideoAdImpl.java */
/* loaded from: classes.dex */
public class j implements TTFullScreenVideoAd {

    /* renamed from: a  reason: collision with root package name */
    private final Context f2630a;

    /* renamed from: b  reason: collision with root package name */
    private final k f2631b;

    /* renamed from: c  reason: collision with root package name */
    private final AdSlot f2632c;

    /* renamed from: d  reason: collision with root package name */
    private TTFullScreenVideoAd.FullScreenVideoAdInteractionListener f2633d;

    /* renamed from: e  reason: collision with root package name */
    private a f2634e;

    /* renamed from: g  reason: collision with root package name */
    private boolean f2636g;

    /* renamed from: h  reason: collision with root package name */
    private String f2637h;

    /* renamed from: i  reason: collision with root package name */
    private TTAppDownloadListener f2638i;

    /* renamed from: j  reason: collision with root package name */
    private String f2639j;
    private String m;

    /* renamed from: f  reason: collision with root package name */
    private boolean f2635f = true;

    /* renamed from: k  reason: collision with root package name */
    private AtomicBoolean f2640k = new AtomicBoolean(false);
    private boolean l = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    public j(Context context, k kVar, AdSlot adSlot) {
        this.f2630a = context;
        this.f2631b = kVar;
        this.f2632c = adSlot;
        if (getInteractionType() == 4) {
            this.f2634e = com.bytedance.sdk.openadsdk.downloadnew.a.a(this.f2630a, this.f2631b, m1757("覡ᵿ佫ﾓ覴ᵩ併ﾚ覢ᵤ佘ﾖ覩ᵾ佢ﾍ覴ᵾ佮ﾋ覮ᵫ佫ﾠ覦ᵮ").intern());
        }
        this.f2636g = false;
        this.m = com.bytedance.sdk.openadsdk.utils.j.a(this.f2631b.hashCode() + this.f2631b.X().toString());
    }

    /* renamed from: ًًٌٌٌٌٍٍُُّّٖٜٟٖٟٜٖٟٜٖٕٞ٘ٔٔٚٛٚٓٔٓٚ٘ٔ٘٘ٔٙ  reason: not valid java name and contains not printable characters */
    private static String m1757(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 35271));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 7434));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 20231));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ٌٌٍٍَُُُِِِِّّْٟٜٟٟٕٖٟٕٟٟٖٝٓ٘ٗٗٗٚٙٚ٘ٚٔٓٞ  reason: not valid java name and contains not printable characters */
    private static int m1758(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 938039905;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.bytedance.sdk.openadsdk.TTFullScreenVideoAd
    public int getInteractionType() {
        k kVar = this.f2631b;
        if (kVar == null) {
            return -1;
        }
        return kVar.v();
    }

    @Override // com.bytedance.sdk.openadsdk.TTFullScreenVideoAd
    public Map<String, Object> getMediaExtraInfo() {
        k kVar = this.f2631b;
        if (kVar != null) {
            return kVar.R();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.TTFullScreenVideoAd
    public void setDownloadListener(TTAppDownloadListener tTAppDownloadListener) {
        a aVar = this.f2634e;
        if (aVar != null) {
            aVar.a(tTAppDownloadListener);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.TTFullScreenVideoAd
    public void setFullScreenVideoAdInteractionListener(TTFullScreenVideoAd.FullScreenVideoAdInteractionListener fullScreenVideoAdInteractionListener) {
        this.f2633d = fullScreenVideoAdInteractionListener;
        a(1);
    }

    @Override // com.bytedance.sdk.openadsdk.TTFullScreenVideoAd
    public void setShowDownLoadBar(boolean z) {
        this.f2635f = z;
    }

    @Override // com.bytedance.sdk.openadsdk.TTFullScreenVideoAd
    public void showFullScreenVideoAd(Activity activity) {
        Intent intent;
        if (Looper.getMainLooper() != Looper.myLooper()) {
            s.e(m1757("覓ᵞ佁ﾊ覫ᵦ佔ﾜ覵ᵯ佢ﾑ覑ᵣ佣ﾚ覨ᵋ佣ﾶ親ᵺ佫").intern(), m1757("覴ᵢ佨ﾈ要ᵿ佫ﾓ覔ᵩ併ﾚ覢ᵤ佑ﾖ覣ᵯ佨ﾾ覣ᴪ佢ﾍ覵ᵥ併ￍ觽ᴪ佩ﾐ観ᴪ佪ﾞ覮ᵤ伧ﾓ覨ᵥ佷ﾚ覵").intern());
            throw new IllegalStateException(m1757("쟊鷷ᠯ꒯\uf778朁쌄諗觧ᵞ体ﾹ覲ᵦ佫ﾬ覤ᵸ佢ﾚ覩ᵜ佮ﾛ覢ᵥ但ﾛ觩ᵹ佯ﾐ覰ᵌ佲ﾓ覫ᵙ佤ﾍ覢ᵯ佩ﾩ覮ᵮ佢ﾐ覆ᵮ").intern());
        } else if (!this.f2640k.get()) {
            this.f2640k.set(true);
            k kVar = this.f2631b;
            if (kVar != null && kVar.t() != null) {
                if (this.f2631b.r() != null) {
                    intent = new Intent(n.a(), TTFullScreenExpressVideoActivity.class);
                } else {
                    intent = new Intent(n.a(), TTFullScreenVideoActivity.class);
                }
                intent.addFlags(268435456);
                intent.putExtra(m1757("覴ᵢ佨ﾈ覘ᵮ佨ﾈ覩ᵦ佨ﾞ覣ᵕ佥ﾞ覵").intern(), this.f2635f);
                intent.putExtra(m1757("覨ᵸ佮ﾚ覩ᵾ佦ﾋ覮ᵥ佩").intern(), this.f2632c.getOrientation());
                intent.putExtra(m1757("覮ᵹ佘ﾉ覢ᵸ佮ﾋ覾ᵕ佷ﾓ覦ᵳ佦ﾝ覫ᵯ").intern(), this.l);
                if (!TextUtils.isEmpty(this.f2639j)) {
                    intent.putExtra(m1757("覵ᵣ佳ﾠ覴ᵩ佢ﾑ覢").intern(), this.f2639j);
                }
                if (this.f2636g) {
                    intent.putExtra(m1757("覱ᵣ佣ﾚ覨ᵕ佤ﾞ覤ᵢ佢ﾠ覲ᵸ佫").intern(), this.f2637h);
                }
                if (b.b()) {
                    intent.putExtra(m1757("親ᵿ佫ﾋ覮ᵕ佷ﾍ覨ᵩ佢ﾌ覴ᵕ佪ﾞ観ᵯ併ﾖ覦ᵦ佪ﾚ観ᵫ").intern(), this.f2631b.X().toString());
                    intent.putExtra(m1757("親ᵿ佫ﾋ覮ᵕ佷ﾍ覨ᵩ佢ﾌ覴ᵕ佪ﾚ観ᵫ佘ﾒ覣ᴿ").intern(), this.m);
                } else {
                    t.a().g();
                    t.a().a(this.f2631b);
                    t.a().a(this.f2633d);
                    t.a().a(this.f2634e);
                    this.f2633d = null;
                }
                com.bytedance.sdk.openadsdk.utils.b.a(this.f2630a, intent, new b.a() { // from class: com.bytedance.sdk.openadsdk.core.video.rewardvideo.j.1
                    /* renamed from: ًًًًٌٍٍٍٍٍَِِٜٟٖٜٖٕٜٟٖٖٛٓٙٞٝٝٚٔٞٔٝٗٙٙٝٔٞ  reason: not valid java name and contains not printable characters */
                    private static int m1759(int i2) {
                        int[] iArr = new int[4];
                        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                        iArr[0] = i2 & ISdkLite.REGION_UNSET;
                        for (int i3 = 0; i3 < iArr.length; i3++) {
                            iArr[i3] = iArr[i3] ^ (-1990438370);
                        }
                        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                    }

                    /* renamed from: ًًٌُِِِِّّّْْْْْٜٖٜٟٕٕٜٖٕٞٞٙٙٔٙٗ٘ٔٛٝٗٗٔٓ  reason: not valid java name and contains not printable characters */
                    private static String m1760(String str) {
                        StringBuilder sb = new StringBuilder();
                        char[] charArray = str.toCharArray();
                        for (int i2 = 0; i2 < charArray.length; i2++) {
                            switch (i2 % 4) {
                                case 0:
                                    sb.append((char) (charArray[i2] ^ 5633));
                                    break;
                                case 1:
                                    sb.append((char) (charArray[i2] ^ 34216));
                                    break;
                                case 2:
                                    sb.append((char) (charArray[i2] ^ 60090));
                                    break;
                                default:
                                    sb.append((char) (charArray[i2] ^ 65535));
                                    break;
                            }
                        }
                        return sb.toString();
                    }

                    @Override // com.bytedance.sdk.openadsdk.utils.b.a
                    public void a() {
                    }

                    @Override // com.bytedance.sdk.openadsdk.utils.b.a
                    public void a(Throwable th) {
                        s.c(m1760("ᙕ藼\ueafcﾊ᙭藄\ueae9ﾜᙳ藍\ueadfﾑᙗ藁\ueadeﾚ᙮藩\ueadeﾶᙬ藘\uead6").intern(), m1760("ᙲ藀\uead5ﾈᘡ藎\ueacfﾓ᙭薈\ueac9ﾜᙳ藍\ueadfﾑᘡ藞\uead3ﾛᙤ藇\uea9aﾚᙳ藚\uead5ﾍᘻ薈").intern(), th);
                    }
                });
                if (!TextUtils.isEmpty(this.f2631b.J())) {
                    try {
                        String optString = new JSONObject(this.f2631b.J()).optString(m1757("覵ᵣ佳").intern(), null);
                        AdSlot b2 = d.a(this.f2630a).b(optString);
                        d.a(this.f2630a).a(optString);
                        if (b2 != null) {
                            if (!this.f2636g || TextUtils.isEmpty(this.f2637h)) {
                                d.a(this.f2630a).a(b2);
                            } else {
                                d.a(this.f2630a).b(b2);
                            }
                        }
                    } catch (Throwable unused) {
                    }
                }
            }
        }
    }

    public void a(boolean z) {
        this.l = z;
    }

    public void a(String str) {
        if (!this.f2640k.get()) {
            this.f2636g = true;
            this.f2637h = str;
        }
    }

    private void a(final int i2) {
        if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
            new Thread(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.rewardvideo.j.2
                /* renamed from: ًًًٌٌٍٍََُُُُُِِّْْٕٕٕٕٜٕٖٕٔ٘٘ٓٚٔٛٚٚٙٚ٘ٚ  reason: not valid java name and contains not printable characters */
                private static String m1761(String str) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str.toCharArray();
                    for (int i3 = 0; i3 < charArray.length; i3++) {
                        switch (i3 % 4) {
                            case 0:
                                sb.append((char) (charArray[i3] ^ 1857));
                                break;
                            case 1:
                                sb.append((char) (charArray[i3] ^ 61667));
                                break;
                            case 2:
                                sb.append((char) (charArray[i3] ^ 30555));
                                break;
                            default:
                                sb.append((char) (charArray[i3] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                /* renamed from: ًًٌٌٍٍٍٍََُُِّّّْْْْْْٟٟٞٞٚٛ٘ٔٔٔٙٝٛٓ٘ٓٙٔ  reason: not valid java name and contains not printable characters */
                private static int m1762(int i3) {
                    int[] iArr = new int[4];
                    iArr[3] = (i3 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i3 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i3 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i3 & ISdkLite.REGION_UNSET;
                    for (int i4 = 0; i4 < iArr.length; i4++) {
                        iArr[i4] = iArr[i4] ^ 516349587;
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                @Override // java.lang.Runnable
                public void run() {
                    com.bytedance.sdk.openadsdk.multipro.aidl.a a2 = com.bytedance.sdk.openadsdk.multipro.aidl.a.a(j.this.f2630a);
                    int i3 = i2;
                    if (i3 != 1) {
                        if (i3 == 3 && j.this.f2638i != null) {
                            e eVar = new e(j.this.f2638i);
                            IListenerManager asInterface = IListenerManager.Stub.asInterface(a2.a(3));
                            if (asInterface != null) {
                                try {
                                    asInterface.registerTTAppDownloadListener(j.this.m, eVar);
                                } catch (RemoteException e2) {
                                    e2.printStackTrace();
                                }
                            }
                        }
                    } else if (j.this.f2633d != null) {
                        String intern = m1761("܌\uf096眷ﾋܨ\uf0b3眩ﾐܢ\uf086眨ﾌ").intern();
                        s.b(intern, m1761("ܲ\uf097眺ﾍܵ\uf0c3眩ﾚܦ\uf08a眨ﾋܤ\uf091眝ﾊܭ\uf08f眈ﾜܳ\uf086眾ﾑܗ\uf08a眿ﾚܮ\uf0af眲ﾌܵ\uf086眵ﾚܳ\uf0c3睺\uffdf").intern());
                        c cVar = new c(j.this.f2633d);
                        IListenerManager asInterface2 = IListenerManager.Stub.asInterface(a2.a(1));
                        if (asInterface2 != null) {
                            try {
                                asInterface2.registerFullVideoListener(j.this.m, cVar);
                                s.b(intern, m1761("ܤ\uf08d眿\uffdfܳ\uf086眼ﾖܲ\uf097眾ﾍ܇\uf096眷ﾓܒ\uf080眩ﾚܤ\uf08d眍ﾖܥ\uf086眴ﾳܨ\uf090眯ﾚܯ\uf086眩\uffdfݠ\uf0c3").intern());
                            } catch (RemoteException e3) {
                                e3.printStackTrace();
                            }
                        }
                    }
                }
            }).start();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.TTFullScreenVideoAd
    public void showFullScreenVideoAd(Activity activity, TTAdConstant.RitScenes ritScenes, String str) {
        if (ritScenes == null) {
            s.e(m1757("覓ᵞ佁ﾊ覫ᵦ佔ﾜ覵ᵯ佢ﾑ覑ᵣ佣ﾚ覨ᵋ佣ﾶ親ᵺ佫").intern(), m1757("覓ᵢ佢\uffdf覷ᵫ併ﾞ親ᴪ併ﾖ観ᵙ佤ﾚ覩ᵯ佴\uffdf覤ᵫ佩\uffdf覩ᵥ佳\uffdf覥ᵯ伧ﾑ覲ᵦ佫\uffde").intern());
            return;
        }
        if (ritScenes == TTAdConstant.RitScenes.CUSTOMIZE_SCENES) {
            this.f2639j = str;
        } else {
            this.f2639j = ritScenes.getScenesName();
        }
        showFullScreenVideoAd(activity);
    }
}
