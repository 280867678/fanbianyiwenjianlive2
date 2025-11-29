package com.bytedance.sdk.openadsdk.c;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.utils.af;
import com.bytedance.sdk.openadsdk.utils.s;
import com.github.mjdev.libaums.g.c;
import com.pgl.sys.ces.out.ISdkLite;
import java.io.Serializable;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: OpenAppSuccEvent.java */
/* loaded from: classes.dex */
public class k {

    /* renamed from: a  reason: collision with root package name */
    private static volatile k f1740a;

    /* renamed from: b  reason: collision with root package name */
    private HandlerThread f1741b;

    /* renamed from: c  reason: collision with root package name */
    private final Handler f1742c;

    /* renamed from: d  reason: collision with root package name */
    private final Executor f1743d = Executors.newCachedThreadPool();

    /* renamed from: e  reason: collision with root package name */
    private b f1744e = b.a();

    /* renamed from: f  reason: collision with root package name */
    private Map<String, Object> f1745f;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: OpenAppSuccEvent.java */
    /* loaded from: classes.dex */
    public static class a implements Serializable, Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final AtomicInteger f1747a = new AtomicInteger(0);

        /* renamed from: b  reason: collision with root package name */
        public final AtomicBoolean f1748b = new AtomicBoolean(false);

        /* renamed from: c  reason: collision with root package name */
        public com.bytedance.sdk.openadsdk.core.e.k f1749c;

        /* renamed from: d  reason: collision with root package name */
        public String f1750d;

        /* renamed from: e  reason: collision with root package name */
        public Map<String, Object> f1751e;

        public a() {
        }

        public static a a(com.bytedance.sdk.openadsdk.core.e.k kVar, String str, Map<String, Object> map) {
            return new a(kVar, str, map);
        }

        /* renamed from: ًًًٌٌٌٍٍٍَََُِِّّْْٕٕٖٕٜٕٞ٘ٝٞٛ٘ٗٚ٘ٝٙٙٚٙٛ  reason: not valid java name and contains not printable characters */
        private static int m1123(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1343515263);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٍُُُُُُِّّّْٕٕٖٖٖٕٕٕٕٞٙٚٙٔٝ٘ٛٚ٘ٓٚٙٞٚٛٓ  reason: not valid java name and contains not printable characters */
        private static String m1124(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 58576));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 21768));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 18984));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        public void b() {
            this.f1747a.incrementAndGet();
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f1749c == null || TextUtils.isEmpty(this.f1750d)) {
                s.a(m1124("\ue4bd啩䩜ﾚ\ue4a2啡䩉ﾓ\ue49d啭䩜ﾞ\ue4f0啧䩚\uffdf\ue4b5啾䩍ﾑ\ue4a4啜䩉ﾘ\ue4f0啡䩛\uffdf\ue4be啽䩄ﾓ\ue4fc唨䩘ﾓ\ue4a3唨䩋ﾗ\ue4b5啫䩃").intern());
            } else {
                d.p(n.a(), this.f1749c, this.f1750d, this.f1748b.get() ? m1124("\ue4b4啸䩄ﾠ\ue4a3啽䩋ﾜ\ue4b5啻䩛").intern() : m1124("\ue4b4啸䩄ﾠ\ue4b6啩䩁ﾓ\ue4b5啬").intern(), this.f1751e);
            }
        }

        public a a(boolean z) {
            this.f1748b.set(z);
            return this;
        }

        public int a() {
            return this.f1747a.get();
        }

        public a(com.bytedance.sdk.openadsdk.core.e.k kVar, String str, Map<String, Object> map) {
            this.f1749c = kVar;
            this.f1750d = str;
            this.f1751e = map;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: OpenAppSuccEvent.java */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public int f1752a = 500;

        /* renamed from: b  reason: collision with root package name */
        public int f1753b = c.TRANSFER_TIMEOUT;

        public static b a() {
            return new b();
        }

        /* renamed from: ٌٌٌٌٍَُُِّّّْْٕٟٟٟٜٖٓٗٙٚٔٔٚٞٛٙٗٔٓٚٝٓٔٔٞٚ  reason: not valid java name and contains not printable characters */
        private static String m1125(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 44738));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 62745));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 55797));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌٌٌٌٌٍٍََََُُُّْٟٜٖٕٜٕٟٞٝٝٔٝٙٓٞٞٙٞٝٛٝٗٓ  reason: not valid java name and contains not printable characters */
        private static int m1126(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1535827432);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }
    }

    private k() {
        if (this.f1741b == null) {
            this.f1741b = new HandlerThread(m1119("躵㷑贊ﾑ躻㷑负ﾬ躏㷂贌ﾺ躌㷄贁ﾋ躥㷩贎ﾑ躞㷍贊ﾍ躮㷉贝ﾚ躛㷅").intern(), 10);
            this.f1741b.start();
        }
        this.f1742c = new Handler(this.f1741b.getLooper(), new Handler.Callback() { // from class: com.bytedance.sdk.openadsdk.c.k.1
            /* renamed from: ًٍٍَََُِِِِْْْْٖٟٜٜٟٖٖٜٟٜٗٙٗٝٚٚٓٝٓٓٓٔٔٝٓ  reason: not valid java name and contains not printable characters */
            private static int m1121(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-1316648739);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًًًًًٌٌٌٍٍَََُِِِْْْْٟٕٛٔٝٔٝٚٔٔٝٙٓٞٚ٘ٞ٘ٗ  reason: not valid java name and contains not printable characters */
            private static String m1122(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 44039));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 47179));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 45775));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                if (message.what != 100) {
                    return true;
                }
                a aVar = null;
                Object obj = message.obj;
                if (obj != null && (obj instanceof a)) {
                    aVar = (a) obj;
                }
                if (aVar == null) {
                    return true;
                }
                k.this.b(aVar);
                return true;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(a aVar) {
        if (aVar != null) {
            Context a2 = n.a();
            if (af.d(a2, a2.getPackageName())) {
                a(aVar);
            } else {
                c(aVar.a(true));
            }
        }
    }

    private void c(a aVar) {
        if (aVar != null) {
            this.f1743d.execute(aVar);
        }
    }

    /* renamed from: ًٌٌٌٍٍٍَََُُُِّْْْٖٖٟٖٕٟٝٚٞٔٞٞ٘ٙٗٗٔٞٛٞٚٙ  reason: not valid java name and contains not printable characters */
    private static String m1119(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 36602));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 15777));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 36207));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ٍَََُِِِّْْْْْْٜٜٜٖٜٜٝٗٓٙ٘ٙٞٓٝٚ٘ٗٗٔٓٚٝ٘ٞ  reason: not valid java name and contains not printable characters */
    private static int m1120(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 479754183;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public static k a() {
        if (f1740a == null) {
            synchronized (k.class) {
                if (f1740a == null) {
                    f1740a = new k();
                }
            }
        }
        return f1740a;
    }

    public void a(com.bytedance.sdk.openadsdk.core.e.k kVar, String str) {
        Message obtainMessage = this.f1742c.obtainMessage();
        obtainMessage.what = 100;
        obtainMessage.obj = a.a(kVar, str, this.f1745f);
        obtainMessage.sendToTarget();
    }

    private void a(a aVar) {
        if (aVar != null) {
            aVar.b();
            int a2 = aVar.a();
            b bVar = this.f1744e;
            if (a2 * bVar.f1752a > bVar.f1753b) {
                c(aVar.a(false));
                return;
            }
            Message obtainMessage = this.f1742c.obtainMessage();
            obtainMessage.what = 100;
            obtainMessage.obj = aVar;
            this.f1742c.sendMessageDelayed(obtainMessage, this.f1744e.f1752a);
        }
    }
}
