package com.ss.android.socialbase.appdownloader;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.os.IBinder;
import android.text.TextUtils;
import android.widget.Toast;
import com.pgl.sys.ces.out.ISdkLite;
import com.ss.android.socialbase.appdownloader.d;
import com.ss.android.socialbase.appdownloader.view.DownloadTaskDeleteActivity;
import com.ss.android.socialbase.downloader.downloader.f;
import com.ss.android.socialbase.downloader.f.c;
import com.stub.StubApp;
import d.k.a.d.a.d.g0;
import java.io.File;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class DownloadHandlerService extends Service {

    /* renamed from: a  reason: collision with root package name */
    private static final String f5755a = DownloadHandlerService.class.getSimpleName();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements Runnable {
        a() {
        }

        /* renamed from: ًًٍٍٍٍٍُِِِِِِّّْٟٕٖٕٟٕٖٕٖٕٖٚٛٔ٘ٚٛ٘ٞ٘٘ٞٞ  reason: not valid java name and contains not printable characters */
        private static int m4874(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 2017707632;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٌٌٌٍٍٍَََََِّّّٟٟٖٖٖٖٖٜٕٔٗٗٝٙٝ٘ٝٞٚٗٛٝٔ  reason: not valid java name and contains not printable characters */
        private static String m4875(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 8183));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 62285));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 9825));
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
            try {
                ArrayList arrayList = new ArrayList();
                arrayList.add(m4875("ᾖ\uf33d☑ﾓᾞ\uf32e☀ﾋᾞ\uf322☏\uffd0ᾁ\uf323★\uffd1ᾖ\uf323★ﾍᾘ\uf324★\uffd1ᾇ\uf32c☂ﾔᾖ\uf32a☄ￒᾖ\uf33f☂ﾗᾞ\uf33b☄").intern());
                arrayList.add(m4875("ᾚ\uf324☌ﾚᾨ\uf339☘ﾏᾒ\uf312☑ﾓᾂ\uf32a☈ﾑ").intern());
                f.a(com.ss.android.socialbase.downloader.downloader.b.y()).a(arrayList);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c f5757a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ d.g f5758b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ g0 f5759c;

        b(c cVar, d.g gVar, g0 g0Var) {
            this.f5757a = cVar;
            this.f5758b = gVar;
            this.f5759c = g0Var;
        }

        /* renamed from: ًًًًًٍٍٍٍٍُُُِّْْٖٜٜٟٓٛ٘ٞٓ٘ٛٙ٘ٛٓٓٙٗٙ٘٘ٚٔ  reason: not valid java name and contains not printable characters */
        private static int m4876(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-937366845);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٌٌٌٌٍٍََُِِّْٜٜٖٟٖٟٖٜٜٚٔٗ٘ٞٙٙٚٞٞٓٗٚٓٛٙ  reason: not valid java name and contains not printable characters */
        private static String m4877(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 59455));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 54051));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 14313));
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
            PackageInfo packageArchiveInfo;
            try {
                File file = new File(this.f5757a.u0(), this.f5757a.r0());
                if (file.exists()) {
                    try {
                        Context y = com.ss.android.socialbase.downloader.downloader.b.y();
                        String str = (y == null || (packageArchiveInfo = y.getPackageManager().getPackageArchiveInfo(file.getAbsolutePath(), c.a())) == null) ? "" : packageArchiveInfo.packageName;
                        if (this.f5758b != null) {
                            this.f5758b.a(this.f5757a.q0(), 3, str, -3, this.f5757a.W());
                        }
                        if (this.f5759c != null) {
                            this.f5759c.a(3, this.f5757a, str, "");
                        }
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
    }

    static {
        StubApp.interface11(5920);
    }

    private boolean a(Intent intent) {
        c g2;
        int A0;
        if (intent == null) {
            return false;
        }
        String action = intent.getAction();
        if (TextUtils.isEmpty(action)) {
            return false;
        }
        d.g b2 = d.m().b();
        int intExtra = intent.getIntExtra(m4873("Ⅿ︵纵ﾍⅫ︒红ﾓⅣ\ufe2e纪ﾠⅮ︢纶ﾑⅦ︢纠ﾛ⅕︤纥ﾌ").intern(), 0);
        int intExtra2 = intent.getIntExtra(m4873("Ⅿ︵纵ﾍⅫ︒红ﾓⅣ\ufe2e纪ﾠⅮ︢纶ﾑⅦ︢纠ﾛ⅕︹纸ﾏⅯ").intern(), 0);
        g0 h2 = f.a(this).h(intExtra);
        boolean equals = action.equals(m4873("Ⅻ︣纥ﾍⅥ︤纥\uffd1ⅹ︾绯ﾖⅤ︹纤ﾑⅾ﹣纠ﾜⅾ︤纮ﾑℤ︉纎ﾨ⅄︁纎ﾾⅎ︒纎ﾯ⅏︃").intern());
        String intern = m4873("Ⅻ︣纥ﾍⅥ︤纥\uffd1ⅹ︾绯ﾖⅤ︹纤ﾑⅾ﹣纠ﾜⅾ︤纮ﾑℤ︉纎ﾨ⅄︁纎ﾾⅎ︒纅ﾺⅆ︈纕ﾺ").intern();
        if (equals || action.equals(intern) || action.equals(m4873("Ⅻ︣纥ﾍⅥ︤纥\uffd1ⅹ︾绯ﾖⅤ︹纤ﾑⅾ﹣纠ﾜⅾ︤纮ﾑℤ︉纎ﾨ⅄︁纎ﾾⅎ︒纉ﾶⅎ︈").intern())) {
            a(this, intent);
            if (action.equals(intern) && (g2 = f.a(this).g(intExtra)) != null) {
                g2.i();
                if (b2 != null) {
                    b2.a(intExtra, 7, "", g2.A0(), g2.W());
                }
                if (h2 != null) {
                    h2.a(7, g2, "", "");
                }
            }
        } else if (action.equals(m4873("Ⅻ︣纥ﾍⅥ︤纥\uffd1ⅹ︾绯ﾖⅤ︹纤ﾑⅾ﹣纠ﾜⅾ︤纮ﾑℤ︉纎ﾨ⅄︁纎ﾾⅎ︒纂ﾳ⅃︎纊").intern())) {
            c g3 = f.a(this).g(intExtra);
            if (g3 == null || (A0 = g3.A0()) == 0) {
                return false;
            }
            if (intExtra2 == 1 || intExtra2 == 4) {
                if (d.k.a.d.a.b.f.b(A0)) {
                    f.a(this).a(intExtra);
                    if (b2 != null) {
                        b2.a(intExtra, 5, "", g3.A0(), g3.W());
                    }
                    if (h2 != null) {
                        h2.a(5, g3, "", "");
                    }
                } else if (A0 == -3) {
                    c.a((Context) this, intExtra, true);
                    a(b2, g3);
                }
            } else if (intExtra2 == 2) {
                if (A0 == -3) {
                    c.a((Context) this, intExtra, true);
                    a(b2, g3);
                } else {
                    f.a(this).c(intExtra);
                    if (b2 != null) {
                        b2.a(intExtra, 6, "", g3.A0(), g3.W());
                    }
                    if (h2 != null) {
                        h2.a(6, g3, "", "");
                    }
                }
            } else if (intExtra2 != 3) {
                a(g3, b2, h2);
            } else if (A0 == -1 || A0 == -4) {
                f.a(this).e(intExtra);
            } else if (A0 == -3) {
                c.a((Context) this, intExtra, true);
                a(b2, g3);
            }
            if (g3.a0()) {
                com.ss.android.socialbase.downloader.notification.b.a().a(intExtra);
                com.ss.android.socialbase.downloader.notification.b.a().e(intExtra);
            }
        } else if (action.equals(m4873("Ⅻ︣纥ﾍⅥ︤纥\uffd1Ⅳ︣纵ﾚⅤ︹绯ﾞⅩ︹纨ﾐⅤ﹣纃ﾰⅅ︙纞ﾼⅅ︀纑ﾳ⅏︙纄ﾻ").intern()) || action.equals(m4873("Ⅻ︣纥ﾍⅥ︤纥\uffd1Ⅳ︣纵ﾚⅤ︹绯ﾞⅩ︹纨ﾐⅤ﹣續ﾺⅎ︄纀ﾠⅇ︂纔ﾱ⅞︈纅").intern())) {
            com.ss.android.socialbase.downloader.downloader.b.l().execute(new a());
            return true;
        }
        return false;
    }

    /* renamed from: ًٌٌٌٌٌٍٍَََُِِّّّْْْٟٜٜٕٖٚٞٗٞٓ٘٘ٛٗٞٛٝٝٓٚ  reason: not valid java name and contains not printable characters */
    private static int m4872(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-214978753);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًًٌٌٍٍٍٍََِّّْٟٟٕٕٜٜ٘ٓٛٙٞٔٝٛٙٛٗٔٝٚٝٓٛ٘  reason: not valid java name and contains not printable characters */
    private static String m4873(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 8458));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 65101));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 32449));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        com.ss.android.socialbase.downloader.downloader.b.a(this);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i2, int i3) {
        super.onStartCommand(intent, i2, i3);
        if (d.k.a.d.a.e.a.a()) {
            d.k.a.d.a.e.a.b(f5755a, m4873("Ⅵ︣纒ﾋⅫ︿纵ﾼⅥ︠纬ﾞⅤ\ufe29").intern());
        }
        a(intent);
        stopSelf();
        return 2;
    }

    private void a(d.g gVar, c cVar) {
        if (cVar != null) {
            g0 h2 = f.a(this).h(cVar.q0());
            if (gVar != null || h2 != null) {
                com.ss.android.socialbase.downloader.downloader.b.l().execute(new b(cVar, gVar, h2));
            }
        }
    }

    private void a(Context context, Intent intent) {
        c g2;
        c g3;
        String intern = m4873("Ⅿ︵纵ﾍⅫ︒红ﾓⅣ\ufe2e纪ﾠⅮ︢纶ﾑⅦ︢纠ﾛ⅕︤纥ﾌ").intern();
        String action = intent.getAction();
        boolean z = false;
        try {
            int intExtra = intent.getIntExtra(intern, 0);
            if (m4873("Ⅻ︣纥ﾍⅥ︤纥\uffd1ⅹ︾绯ﾖⅤ︹纤ﾑⅾ﹣纠ﾜⅾ︤纮ﾑℤ︉纎ﾨ⅄︁纎ﾾⅎ︒纅ﾺⅆ︈纕ﾺ").intern().equals(action)) {
                d.k.a.d.a.d.d l = com.ss.android.socialbase.downloader.downloader.c.c().l(intExtra);
                if (!(l == null || (g3 = f.a(context).g(intExtra)) == null)) {
                    z = l.a(g3);
                }
                if (!z) {
                    Intent intent2 = new Intent(context, DownloadTaskDeleteActivity.class);
                    intent2.putExtra(intern, intExtra);
                    intent2.addFlags(268435456);
                    context.startActivity(intent2);
                    com.ss.android.socialbase.downloader.notification.b.a().a(intExtra);
                }
            } else if (m4873("Ⅻ︣纥ﾍⅥ︤纥\uffd1ⅹ︾绯ﾖⅤ︹纤ﾑⅾ﹣纠ﾜⅾ︤纮ﾑℤ︉纎ﾨ⅄︁纎ﾾⅎ︒纎ﾯ⅏︃").intern().equals(action)) {
                a(context, intExtra);
                d.g b2 = d.m().b();
                g0 h2 = f.a(this).h(intExtra);
                if (!((b2 == null && h2 == null) || (g2 = f.a(this).g(intExtra)) == null)) {
                    a(b2, g2);
                }
                com.ss.android.socialbase.downloader.notification.b.a().a(intExtra);
            } else if (m4873("Ⅻ︣纥ﾍⅥ︤纥\uffd1ⅹ︾绯ﾖⅤ︹纤ﾑⅾ﹣纠ﾜⅾ︤纮ﾑℤ︉纎ﾨ⅄︁纎ﾾⅎ︒纉ﾶⅎ︈").intern().equals(action)) {
                com.ss.android.socialbase.downloader.notification.b.a().a(intExtra);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private void a(Context context, int i2) {
        c g2;
        boolean b2;
        d.k.a.d.a.d.d l = com.ss.android.socialbase.downloader.downloader.c.c().l(i2);
        if (l != null) {
            try {
                g2 = f.a(context).g(i2);
            } catch (Throwable th) {
                th.printStackTrace();
            }
            if (g2 != null) {
                b2 = l.b(g2);
                if (!b2 && c.a(context, i2, true) == 0) {
                    Toast.makeText(context, m4873("ⅅ︽纤ﾑK︋纠ﾖⅦ\ufe6c").intern(), 0).show();
                }
                return;
            }
        }
        b2 = false;
        if (!b2) {
            Toast.makeText(context, m4873("ⅅ︽纤ﾑK︋纠ﾖⅦ\ufe6c").intern(), 0).show();
        }
    }

    private void a(c cVar, d.g gVar, g0 g0Var) {
        int q0 = cVar.q0();
        switch (cVar.A0()) {
            case -4:
            case -1:
                f.a(this).e(q0);
                return;
            case -3:
                c.a((Context) this, q0, true);
                a(gVar, cVar);
                return;
            case -2:
                f.a(this).c(q0);
                if (gVar != null) {
                    gVar.a(q0, 6, "", cVar.A0(), cVar.W());
                }
                if (g0Var != null) {
                    g0Var.a(6, cVar, "", "");
                    return;
                }
                return;
            case 0:
            default:
                return;
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                f.a(this).a(q0);
                if (gVar != null) {
                    gVar.a(q0, 5, "", cVar.A0(), cVar.W());
                }
                if (g0Var != null) {
                    g0Var.a(5, cVar, "", "");
                    return;
                }
                return;
        }
    }
}
