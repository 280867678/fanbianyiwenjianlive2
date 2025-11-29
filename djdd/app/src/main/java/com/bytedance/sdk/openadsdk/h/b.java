package com.bytedance.sdk.openadsdk.h;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.sdk.openadsdk.h.c.c;
import com.bytedance.sdk.openadsdk.h.h;
import com.bytedance.sdk.openadsdk.h.i;
import com.bytedance.sdk.openadsdk.h.l;
import com.pgl.sys.ces.out.ISdkLite;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: DownloadTask.java */
/* loaded from: classes.dex */
public class b extends com.bytedance.sdk.openadsdk.h.a {
    final Object m = this;
    final Object n;
    private final int o;
    private final AbstractC0073b p;
    private volatile h.a q;
    private volatile com.bytedance.sdk.openadsdk.h.c.b r;

    /* compiled from: DownloadTask.java */
    /* renamed from: com.bytedance.sdk.openadsdk.h.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface AbstractC0073b {
        /* renamed from: ًًٌٍٍٍٍَُُِِّّّْْْٟٖٜٟٕٖٟٟٟٕٖٞٞٗٞٛٚٗٓٓٝٞ  reason: not valid java name and contains not printable characters */
        private static String m2157(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 7978));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 10365));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 7174));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًًًٌٌٍٍََُّّّّّْْْْٟٕٕٜٖٟٟٟٙٓ٘ٔٙٗٔ٘ٗٔٙ  reason: not valid java name and contains not printable characters */
        private static int m2158(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 933800649;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        void a(b bVar);
    }

    b(a aVar) {
        super(aVar.f3194d, aVar.f3195e);
        this.o = aVar.f3197g;
        this.p = aVar.f3199i;
        this.f3156g = aVar.f3191a;
        this.f3157h = aVar.f3192b;
        this.f3155f = aVar.f3196f;
        this.f3159j = aVar.f3193c;
        this.f3158i = aVar.f3198h;
        this.n = aVar.f3200j;
    }

    /* JADX WARN: Code restructure failed: missing block: B:106:?, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x018b, code lost:
        if (com.bytedance.sdk.openadsdk.h.e.f3241c == false) goto L_0x01ad;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x018d, code lost:
        android.util.Log.w("TAG_PROXY_DownloadTask", "download, more data received, currentCacheFileSize: " + r5 + ", max: " + r12.o);
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x01ad, code lost:
        com.bytedance.sdk.openadsdk.h.g.d.a(r6.d());
        r4.a();
        a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x01bc, code lost:
        if (com.bytedance.sdk.openadsdk.h.e.f3241c == false) goto L_?;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x01be, code lost:
        android.util.Log.w("TAG_PROXY_DownloadTask", "cancel call");
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x01c5, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x01ca, code lost:
        c();
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x01cf, code lost:
        if (com.bytedance.sdk.openadsdk.h.e.f3241c == false) goto L_0x01d8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x01d1, code lost:
        android.util.Log.i("TAG_PROXY_DownloadTask", "download succeed, no need to cancel call");
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x01d8, code lost:
        com.bytedance.sdk.openadsdk.h.g.d.a(r6.d());
        r4.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01e2, code lost:
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void a(com.bytedance.sdk.openadsdk.h.l.a r13) throws java.io.IOException, com.bytedance.sdk.openadsdk.h.h.a, com.bytedance.sdk.openadsdk.h.c.a, com.bytedance.sdk.openadsdk.h.c.b, d.c.b.a.f.a {
        /*
            Method dump skipped, instructions count: 558
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.h.b.a(com.bytedance.sdk.openadsdk.h.l$a):void");
    }

    private boolean j() throws com.bytedance.sdk.openadsdk.h.c.a, d.c.b.a.f.a {
        while (this.f3159j.a()) {
            e();
            l.a b2 = this.f3159j.b();
            try {
                a(b2);
                return true;
            } catch (com.bytedance.sdk.openadsdk.h.c.b e2) {
                this.r = e2;
                if (e.f3241c) {
                    Log.e("TAG_PROXY_DownloadTask", Log.getStackTraceString(e2));
                }
                return false;
            } catch (c e3) {
                b2.a();
                a(Boolean.valueOf(g()), this.f3156g, e3);
            } catch (h.a e4) {
                this.q = e4;
                a(Boolean.valueOf(g()), this.f3156g, e4);
                return false;
            } catch (IOException e5) {
                if (e5 instanceof SocketTimeoutException) {
                    b2.b();
                }
                if (!b()) {
                    a(Boolean.valueOf(g()), this.f3156g, e5);
                } else if (e.f3241c) {
                    if ("Canceled".equalsIgnoreCase(e5.getMessage())) {
                        Log.w("TAG_PROXY_DownloadTask", "okhttp call canceled");
                    } else {
                        Log.e("TAG_PROXY_DownloadTask", Log.getStackTraceString(e5));
                    }
                }
            } catch (Throwable th) {
                if (e.f3241c) {
                    Log.e("TAG_PROXY_DownloadTask", Log.getStackTraceString(th));
                }
                return false;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public h.a h() {
        return this.q;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public com.bytedance.sdk.openadsdk.h.c.b i() {
        return this.r;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f3150a.a(this.f3157h);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        try {
            j();
        } catch (com.bytedance.sdk.openadsdk.h.c.a e2) {
            if (e.f3241c) {
                Log.w("TAG_PROXY_DownloadTask", Log.getStackTraceString(e2));
            }
        } catch (d.c.b.a.f.b e3) {
            e3.printStackTrace();
        } catch (d.c.b.a.f.a e4) {
            e4.printStackTrace();
        } catch (Throwable th) {
            if (e.f3241c) {
                Log.e("TAG_PROXY_DownloadTask", Log.getStackTraceString(th));
            }
        }
        this.f3153d.set(SystemClock.elapsedRealtime() - elapsedRealtime);
        this.f3150a.b(this.f3157h);
        AbstractC0073b bVar = this.p;
        if (bVar != null) {
            bVar.a(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DownloadTask.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        String f3191a;

        /* renamed from: b  reason: collision with root package name */
        String f3192b;

        /* renamed from: c  reason: collision with root package name */
        l f3193c;

        /* renamed from: d  reason: collision with root package name */
        com.bytedance.sdk.openadsdk.h.a.a f3194d;

        /* renamed from: e  reason: collision with root package name */
        com.bytedance.sdk.openadsdk.h.b.c f3195e;

        /* renamed from: f  reason: collision with root package name */
        List<i.b> f3196f;

        /* renamed from: g  reason: collision with root package name */
        int f3197g;

        /* renamed from: h  reason: collision with root package name */
        i f3198h;

        /* renamed from: i  reason: collision with root package name */
        AbstractC0073b f3199i;

        /* renamed from: j  reason: collision with root package name */
        Object f3200j;

        /* renamed from: ٌٌٍٍٍََُّْٕٜٕٜٟٚ٘ٔٚٗٝٓٔ٘ٓٓٔٗ٘ٞٞٗٝٗ٘ٞٚٛ٘ٙ  reason: not valid java name and contains not printable characters */
        private static String m2153(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 49461));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 23615));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 17085));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ٌٌٍٍٍََََُُُّْْْٖٜٖٖٜٕٟٛٙٚٔٚ٘ٞٓٞ٘ٔٓٛٞٓٞٛ  reason: not valid java name and contains not printable characters */
        private static int m2154(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-2042797753);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public a a(String str) {
            if (!TextUtils.isEmpty(str)) {
                this.f3191a = str;
                return this;
            }
            throw new IllegalArgumentException(m2153("셇属䋊ﾴ셐屆䊝ￂ섈尟䋓ﾊ셙屓").intern());
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public a b(String str) {
            if (!TextUtils.isEmpty(str)) {
                this.f3192b = str;
                return this;
            }
            throw new IllegalArgumentException(m2153("셞屚䋄\uffdf섈専䊝ﾑ셀屓䋑").intern());
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public a a(l lVar) {
            if (lVar != null) {
                this.f3193c = lVar;
                return this;
            }
            throw new IllegalArgumentException(m2153("셀屍䋑ﾌ섕屖䋎\uffdf셐屒䋍ﾋ셌").intern());
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public a a(com.bytedance.sdk.openadsdk.h.a.a aVar) {
            if (aVar != null) {
                this.f3194d = aVar;
                return this;
            }
            throw new IllegalArgumentException(m2153("셖属䋞ﾗ셐尟䊀ￂ섕屑䋈ﾓ셙").intern());
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public a a(com.bytedance.sdk.openadsdk.h.b.c cVar) {
            if (cVar != null) {
                this.f3195e = cVar;
                return this;
            }
            throw new IllegalArgumentException(m2153("셑屝䊝ￂ섈尟䋓ﾊ셙屓").intern());
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public a a(List<i.b> list) {
            this.f3196f = list;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public a a(int i2) {
            this.f3197g = i2;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public a a(AbstractC0073b bVar) {
            this.f3199i = bVar;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public a a(i iVar) {
            this.f3198h = iVar;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public a a(Object obj) {
            this.f3200j = obj;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public b a() {
            if (this.f3194d != null && this.f3195e != null && !TextUtils.isEmpty(this.f3191a) && !TextUtils.isEmpty(this.f3192b) && this.f3193c != null) {
                return new b(this);
            }
            throw new IllegalArgumentException();
        }
    }
}
