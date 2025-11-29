package com.ss.android.socialbase.appdownloader;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import com.pgl.sys.ces.out.ISdkLite;
import com.ss.android.socialbase.appdownloader.d;
import com.ss.android.socialbase.appdownloader.view.DownloadSizeLimitActivity;
import com.ss.android.socialbase.downloader.downloader.b;
import com.ss.android.socialbase.downloader.downloader.f;
import com.ss.android.socialbase.downloader.f.c;
import com.stub.StubApp;
import d.k.a.d.a.d.g0;
import d.k.a.d.a.d.k;
import java.io.File;

/* compiled from: DownloadNotificationListener.java */
/* loaded from: classes.dex */
public class i extends k {

    /* renamed from: b  reason: collision with root package name */
    private Context f5811b;

    /* renamed from: c  reason: collision with root package name */
    private int f5812c;

    /* renamed from: d  reason: collision with root package name */
    private String f5813d;

    /* renamed from: e  reason: collision with root package name */
    private String f5814e;

    /* renamed from: f  reason: collision with root package name */
    private String f5815f;

    /* renamed from: g  reason: collision with root package name */
    private String f5816g;

    /* renamed from: h  reason: collision with root package name */
    private com.ss.android.socialbase.downloader.notification.a f5817h;

    /* compiled from: DownloadNotificationListener.java */
    /* loaded from: classes.dex */
    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c f5818a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f5819b;

        a(c cVar, int i2) {
            this.f5818a = cVar;
            this.f5819b = i2;
        }

        /* renamed from: ًًًٌََََُِِّّّّّْٟٕٟٕٟٕٜٖٚٓٞٝٚٛٞٛٚٞٙٞٔٔٔ  reason: not valid java name and contains not printable characters */
        private static String m4948(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 56797));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 9449));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 30075));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٍٍٍٍٍَُِّْْٟٜٖٕٕٕٜٜٝٞٙ٘ٗٓٝٛٞٔٗ٘ٛٞٗٗٛٓ  reason: not valid java name and contains not printable characters */
        private static int m4949(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1562391179;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // java.lang.Runnable
        public void run() {
            d.g b2 = d.m().b();
            g0 h2 = f.a(i.this.f5811b).h(this.f5818a.q0());
            if (b2 != null || h2 != null) {
                File file = new File(this.f5818a.u0(), this.f5818a.r0());
                if (file.exists()) {
                    try {
                        PackageInfo packageArchiveInfo = i.this.f5811b.getPackageManager().getPackageArchiveInfo(file.getAbsolutePath(), c.a());
                        if (packageArchiveInfo != null) {
                            String str = packageArchiveInfo.packageName;
                            if (this.f5819b != 1 && !TextUtils.isEmpty(this.f5818a.J0())) {
                                str = this.f5818a.J0();
                            }
                            if (b2 != null) {
                                b2.a(this.f5818a.q0(), 1, str, -3, this.f5818a.W());
                            }
                            if (h2 != null) {
                                h2.a(1, this.f5818a, str, "");
                            }
                        }
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }
            }
        }
    }

    public i(Context context, int i2, String str, String str2, String str3, String str4) {
        if (context != null) {
            this.f5811b = StubApp.getOrigApplicationContext(context.getApplicationContext());
        } else {
            this.f5811b = b.y();
        }
        this.f5812c = i2;
        this.f5813d = str;
        this.f5814e = str2;
        this.f5815f = str3;
        this.f5816g = str4;
    }

    /* renamed from: ٌٌٌٍَُُِّّْْْٟٕٕٟٟٜٜٜٙٞٔٓٛٝٚٞٝٞٔٙٙ٘ٞ٘ٛٝٓ  reason: not valid java name and contains not printable characters */
    private static int m4946(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1657625222);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًًٍٍٍٍٍََِّْٜٕٕٕٖٜٕٖٛٓ٘ٚٙٔٞٓٞٞٝٓٙ٘ٗ٘ٛ٘  reason: not valid java name and contains not printable characters */
    private static String m4947(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 19636));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 7419));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 11243));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // d.k.a.d.a.d.k, d.k.a.d.a.d.i, d.k.a.d.a.d.d0
    public void b(c cVar) {
        if (cVar != null && !c.c(cVar.I0())) {
            super.b(cVar);
        }
    }

    @Override // d.k.a.d.a.d.k, d.k.a.d.a.d.i, d.k.a.d.a.d.d0
    public void c(c cVar) {
        if (cVar != null && !c.c(cVar.I0())) {
            super.c(cVar);
        }
    }

    @Override // d.k.a.d.a.d.k, d.k.a.d.a.d.i, d.k.a.d.a.d.d0
    public void g(c cVar) {
        if (cVar != null && !c.c(cVar.I0())) {
            super.g(cVar);
        }
    }

    @Override // d.k.a.d.a.d.k, d.k.a.d.a.d.i, d.k.a.d.a.d.d0
    public void h(c cVar) {
        if (cVar != null && this.f5811b != null) {
            if (cVar.x() && !c.c(cVar.I0())) {
                super.h(cVar);
            }
            if ((!cVar.E0() || cVar.F0()) && !c.b(cVar.I0()) && !TextUtils.isEmpty(cVar.z()) && cVar.z().equals(m4947("䳕\u1c8b\u2b9bﾓ䳝\u1c98\u2b8aﾋ䳝\u1c94\u2b85\uffd0䳂\u1c95\u2b8f\uffd1䳕\u1c95\u2b8fﾍ䳛\u1c92\u2b8f\uffd1䳄\u1c9a\u2b88ﾔ䳕\u1c9c\u2b8eￒ䳕\u1c89\u2b88ﾗ䳝\u1c8d\u2b8e").intern())) {
                b.l().execute(new a(cVar, c.a(this.f5811b, cVar.q0(), false)));
            }
        }
    }

    @Override // d.k.a.d.a.d.k
    public com.ss.android.socialbase.downloader.notification.a a() {
        Context context;
        if (this.f5817h != null || (context = this.f5811b) == null) {
            return this.f5817h;
        }
        return new f(context, this.f5812c, this.f5813d, this.f5814e, this.f5815f, this.f5816g);
    }

    @Override // d.k.a.d.a.d.k, d.k.a.d.a.d.i, d.k.a.d.a.d.d0
    public void a(c cVar) {
        if (cVar != null && !c.c(cVar.I0())) {
            super.a(cVar);
        }
    }

    @Override // d.k.a.d.a.d.k, d.k.a.d.a.d.i, d.k.a.d.a.d.d0
    public void a(c cVar, com.ss.android.socialbase.downloader.d.a aVar) {
        if (cVar != null && this.f5811b != null && cVar.x() && !c.c(cVar.I0())) {
            super.a(cVar, aVar);
            if (aVar == null) {
                return;
            }
            if (aVar.a() == 1013 || aVar.a() == 1024) {
                Intent intent = new Intent(m4947("䳕\u1c95\u2b8fﾍ䳛\u1c92\u2b8f\uffd1䳝\u1c95\u2b9fﾚ䳚\u1c8f\u2bc5ﾞ䳗\u1c8f\u2b82ﾐ䳚᳕\u2bbdﾶ䳱\u1cac").intern());
                intent.putExtra(m4947("䳑\u1c83\u2b9fﾍ䳕\u1ca4\u2b88ﾓ䳝\u1c98\u2b80ﾠ䳐\u1c94\u2b9cﾑ䳘\u1c94\u2b8aﾛ䳫\u1c92\u2b8fﾌ").intern(), cVar.q0());
                intent.setClassName(this.f5811b.getPackageName(), DownloadSizeLimitActivity.class.getName());
                intent.setFlags(268435456);
                this.f5811b.startActivity(intent);
            }
        }
    }

    public i(com.ss.android.socialbase.downloader.notification.a aVar) {
        this.f5811b = b.y();
        this.f5817h = aVar;
    }
}
