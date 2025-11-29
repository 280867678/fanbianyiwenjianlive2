package com.bytedance.sdk.openadsdk.core.i;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.g.e;
import com.bytedance.sdk.openadsdk.multipro.b;
import com.bytedance.sdk.openadsdk.utils.s;
import com.bytedance.sdk.openadsdk.utils.u;
import com.pgl.sys.ces.out.ISdkLite;
import d.c.b.a.b.f;
import d.c.b.a.e.p;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* compiled from: SdkDnsHelper.java */
/* loaded from: classes.dex */
public class h implements Runnable {

    /* renamed from: d  reason: collision with root package name */
    private static final AtomicBoolean f2253d = new AtomicBoolean(false);
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: e  reason: collision with root package name */
    private static volatile h f2254e;

    /* renamed from: a  reason: collision with root package name */
    private final e f2255a;

    /* renamed from: b  reason: collision with root package name */
    private final Context f2256b;

    /* renamed from: c  reason: collision with root package name */
    private final Executor f2257c;

    /* compiled from: SdkDnsHelper.java */
    /* loaded from: classes.dex */
    private class a extends BroadcastReceiver {
        private a() {
        }

        /* renamed from: ًًٍٍٍَِِّْْْٖٖٖٟٕٕٖٟٟٜٖٔٔٛٝٞٗٔٙٝٞٙٓٝٛٝٙٝ  reason: not valid java name and contains not printable characters */
        private static int m1419(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-412045619);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٌٍٍِِِِّّْٟٜٖٟٕٜٜٖٗٛٚٚٞٛٛٓٞٙٗٝٞٚٔ٘ٛٝٛ٘  reason: not valid java name and contains not printable characters */
        private static String m1420(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 55556));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 42496));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 58560));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent != null && intent.getIntExtra(m1420("\ud966ꙟ\ue4adﾌ\ud963ꙟ\ue4a9ﾛ").intern(), -1) == 1) {
                String stringExtra = intent.getStringExtra(m1420("\ud966ꙟ\ue4adﾌ\ud963ꙟ\ue4a4ﾞ\ud970ꙡ").intern());
                if (!TextUtils.isEmpty(stringExtra)) {
                    try {
                        JSONObject jSONObject = new JSONObject(stringExtra);
                        if (h.this.f2255a != null) {
                            h.this.f2255a.a(jSONObject);
                        }
                    } catch (Throwable unused) {
                    }
                }
            }
        }
    }

    private h(e eVar) {
        this.f2255a = eVar == null ? n.h() : eVar;
        this.f2256b = n.a();
        this.f2257c = Executors.newSingleThreadExecutor();
        if (b.b()) {
            try {
                this.f2256b.registerReceiver(new a(), new IntentFilter(m1416("\ue22b鴈赐\uffd1\ue22a鴞赉ﾚ\ue22c鴆赓ﾜ\ue22d鵉赒ﾏ\ue22d鴉赜ﾛ\ue23b鴃赖\uffd1\ue22c鴉赎ﾬ\ue22d鴓赉ﾖ\ue226鴀赯ﾚ\ue22b鴂赔ﾉ\ue22d鴕").intern()));
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: ًًًٍٍٍٍََُِِّّْْٟٟٟٜٜٟٜٖٟٜٕٚٔ٘ٗٙٚٞٓٓ٘ٛٞٝ  reason: not valid java name and contains not printable characters */
    private static int m1415(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-751048592);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًًٌٌٌٍَُُُِْْْٜٜٜٜٟٜٜٞٝ٘ٙٞٗٓٝٗٗٔٙٚٓٙٓٞ  reason: not valid java name and contains not printable characters */
    private static String m1416(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 57928));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 40295));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 36157));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // java.lang.Runnable
    public void run() {
        if (!u.a(this.f2256b)) {
            try {
                this.f2255a.a();
                f2253d.set(false);
            } catch (Throwable unused) {
            }
        } else {
            new f(0, a(null, null), (String) null, new p.a<JSONObject>() { // from class: com.bytedance.sdk.openadsdk.core.i.h.1
                /* renamed from: ًٌٌٍٍََِِّّّْْٕٕٕٕٕٟٖٙ٘ٛٓٝٛٔٛٔٙٝٗ٘ٝٓٓ٘ٚٔ  reason: not valid java name and contains not printable characters */
                private static String m1417(String str) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 63556));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 9840));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 64952));
                                break;
                            default:
                                sb.append((char) (charArray[i2] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                /* renamed from: ًًََُُِِِِّْٕٟٕٜٜٕٖٜٕٙٛ٘ٞٝٞٗٙٛٞٗٗٔٓٞٞٚٗٔ  reason: not valid java name and contains not printable characters */
                private static int m1418(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ (-1694374210);
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                @Override // d.c.b.a.e.p.a
                public void a(p<JSONObject> pVar) {
                    JSONObject jSONObject;
                    h.f2253d.set(false);
                    if (pVar == null || (jSONObject = pVar.f7462a) == null) {
                        try {
                            h.this.f2255a.a();
                        } catch (Throwable unused2) {
                        }
                    } else {
                        JSONObject jSONObject2 = jSONObject;
                        try {
                            h.this.f2255a.a(jSONObject2);
                        } catch (Throwable unused3) {
                        }
                        if (b.b()) {
                            h.a(jSONObject2.toString());
                        }
                    }
                }

                @Override // d.c.b.a.e.p.a
                public void b(p<JSONObject> pVar) {
                    h.f2253d.set(false);
                    try {
                        h.this.f2255a.a();
                    } catch (Throwable unused2) {
                    }
                }
            }).setShouldCache(false).build(e.a(this.f2256b).d());
        }
    }

    public static h a(e eVar) {
        if (f2254e == null) {
            synchronized (h.class) {
                if (f2254e == null) {
                    f2254e = new h(eVar);
                }
            }
        }
        return f2254e;
    }

    private String a(String str, String str2) {
        StringBuffer stringBuffer = new StringBuffer(m1416("\ue220鴓赉ﾏ\ue23b鵝贒\uffd0").intern());
        if (!TextUtils.isEmpty(str)) {
            stringBuffer.append(str);
        } else {
            stringBuffer.append(m1416("\ue22c鴎赚\uffd1\ue22a鴃赈ﾍ\ue224鵉赓ﾚ\ue23c").intern());
        }
        stringBuffer.append(m1416("\ue267鴖贂ﾗ\ue227鴔赉ￂ").intern());
        if (!TextUtils.isEmpty(str2)) {
            stringBuffer.append(str2);
        } else {
            stringBuffer.append(m1416("\ue221鴔贓ﾌ\ue226鴔赎ﾛ\ue223鵉赞ﾐ\ue225").intern());
        }
        stringBuffer.append(m1416("\ue26e鴆赔ﾛ\ue275").intern());
        stringBuffer.append(m1416("\ue279鵔贊ￎ").intern());
        return stringBuffer.toString();
    }

    public static void a(String str) {
        if (!TextUtils.isEmpty(str) && n.a() != null) {
            try {
                Intent intent = new Intent();
                intent.setAction(m1416("\ue22b鴈赐\uffd1\ue22a鴞赉ﾚ\ue22c鴆赓ﾜ\ue22d鵉赒ﾏ\ue22d鴉赜ﾛ\ue23b鴃赖\uffd1\ue22c鴉赎ﾬ\ue22d鴓赉ﾖ\ue226鴀赯ﾚ\ue22b鴂赔ﾉ\ue22d鴕").intern());
                intent.putExtra(m1416("\ue22a鴸赐ﾌ\ue22f鴸赔ﾛ").intern(), 1);
                intent.putExtra(m1416("\ue22a鴸赐ﾌ\ue22f鴸赙ﾞ\ue23c鴆").intern(), str);
                n.a().sendBroadcast(intent);
            } catch (Throwable unused) {
            }
        }
    }

    public void a() {
        try {
            if (!f2253d.getAndSet(true)) {
                this.f2257c.execute(this);
            }
        } catch (Throwable th) {
            s.a(m1416("\ue21b鴃赖ﾻ\ue226鴔赵ﾚ\ue224鴗赘ﾍ").intern(), m1416("\ue224鴈赜ﾛ\ue268鴔赙ﾔ\ue268鴃赓ﾌ\ue268鴔赘ﾋ\ue23c鴎赓ﾘ\ue23b鵇赘ﾍ\ue23a鴈赏ￅ\ue268").intern(), th);
        }
    }
}
