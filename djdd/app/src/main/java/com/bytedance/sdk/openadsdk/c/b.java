package com.bytedance.sdk.openadsdk.c;

import a.b.a.g0;
import android.os.Handler;
import android.os.Message;
import com.bytedance.sdk.openadsdk.c.g;
import com.bytedance.sdk.openadsdk.c.i;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.f.b.c;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: AdEventDispatcher.java */
/* loaded from: classes.dex */
public class b<T extends i> {

    /* renamed from: a  reason: collision with root package name */
    private g<T> f1699a;

    /* renamed from: b  reason: collision with root package name */
    private Handler f1700b;

    /* renamed from: c  reason: collision with root package name */
    private AtomicBoolean f1701c;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AdEventDispatcher.java */
    /* loaded from: classes.dex */
    public static class a extends b<com.bytedance.sdk.openadsdk.c.a> {

        /* renamed from: a  reason: collision with root package name */
        private static volatile a f1702a;

        a() {
        }

        public static a e() {
            if (f1702a == null) {
                synchronized (a.class) {
                    if (f1702a == null) {
                        f1702a = new a();
                    }
                }
            }
            return f1702a;
        }

        /* renamed from: ًًٌٌٌٍٍَُُِّّْْٜٟٖٕٜٖٜٜٖٚٓٚٛٓٙٞٔٞ٘٘ٔٚٗٞٞ  reason: not valid java name and contains not printable characters */
        private static String m1091(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 45439));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 35459));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 22078));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًًًٌٍٍََُُُِِِْٜٜٟٕٕٟٜٜٟٖٟٛٝٝٗ٘ٙٚٙٞٓٓٔ  reason: not valid java name and contains not printable characters */
        private static int m1092(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-718006421);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        public void a(@g0 com.bytedance.sdk.openadsdk.c.a aVar) {
        }

        @Override // com.bytedance.sdk.openadsdk.c.b
        public void b() {
        }

        @Override // com.bytedance.sdk.openadsdk.c.b
        public synchronized void a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AdEventDispatcher.java */
    /* renamed from: com.bytedance.sdk.openadsdk.c.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0058b extends b<c.a> {

        /* renamed from: a  reason: collision with root package name */
        private static volatile C0058b f1703a;

        C0058b() {
        }

        public static C0058b e() {
            if (f1703a == null) {
                synchronized (C0058b.class) {
                    if (f1703a == null) {
                        f1703a = new C0058b();
                    }
                }
            }
            return f1703a;
        }

        /* renamed from: ٌٍَََِِِِّّٕٟٖٟٟٖٜٜٛٚٚٓٙٙٔٗٔٙٝ٘ٝٛٚ٘ٚٞٛٝٙ  reason: not valid java name and contains not printable characters */
        private static int m1093(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1564218472;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًٌٍٍٍٍٍَُِِِِّْْٜٕٕٛٛٓٚ٘٘ٞٓٙٓٝٞٔٛٙٙٚٗ٘  reason: not valid java name and contains not printable characters */
        private static String m1094(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 41566));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 3791));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 870));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        public void a(@g0 c.a aVar) {
        }

        @Override // com.bytedance.sdk.openadsdk.c.b
        public void b() {
        }

        @Override // com.bytedance.sdk.openadsdk.c.b
        public synchronized void a() {
        }
    }

    public b(e<T> eVar, o<T> oVar, g.b bVar, g.a aVar) {
        this.f1699a = new g<>(eVar, oVar, bVar, aVar);
        this.f1701c = new AtomicBoolean(false);
    }

    public static a c() {
        return a.e();
    }

    public static C0058b d() {
        return C0058b.e();
    }

    /* renamed from: ًًًٌٌٌٍٍِِِّّّْْْٕٟٕٟٜٖٖٜٙٛٛٔٙٞٓٔٔٗٔٛٝٙٞ  reason: not valid java name and contains not printable characters */
    private static int m1089(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1619470334);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٌٍٍٍٍٍٍُُِِِّّٟٕٟٖٕٜٟٖٓ٘ٞ٘ٓٚٛٙٛٞٗٝٛٓ٘ٝ  reason: not valid java name and contains not printable characters */
    private static String m1090(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 53699));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 50189));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 22363));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public synchronized void a() {
        if ((this.f1701c == null || !this.f1701c.get()) && this.f1699a.getLooper() == null) {
            if (this.f1701c != null && !this.f1701c.get()) {
                this.f1699a.start();
                this.f1700b = new Handler(this.f1699a.getLooper(), this.f1699a);
                Message obtainMessage = this.f1700b.obtainMessage();
                obtainMessage.what = 5;
                this.f1700b.sendMessage(obtainMessage);
                this.f1701c.set(true);
            }
        }
    }

    public void b() {
        this.f1701c.set(false);
        this.f1699a.quit();
        this.f1700b.removeCallbacksAndMessages(null);
    }

    public b(e<T> eVar, o<T> oVar, g.b bVar, g.a aVar, g<T> gVar) {
        this.f1699a = gVar;
        this.f1701c = new AtomicBoolean(false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b() {
    }

    public void a(@g0 T t) {
        if (this.f1701c.get()) {
            Message obtainMessage = this.f1700b.obtainMessage();
            obtainMessage.what = 1;
            obtainMessage.obj = t;
            this.f1700b.sendMessage(obtainMessage);
        }
    }
}
