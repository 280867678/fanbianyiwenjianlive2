package com.ss.android.socialbase.appdownloader;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Build;
import android.support.v4.app.NotificationCompat;
import android.text.TextUtils;
import com.pgl.sys.ces.out.ISdkLite;
import d.k.a.d.a.d.g0;
import d.k.a.d.a.d.s;
import java.io.File;
import java.util.List;

/* compiled from: AppDownloader.java */
/* loaded from: classes.dex */
public class d {
    private static final String o = "d";
    private static volatile d p;
    private static boolean q;
    private static boolean r;

    /* renamed from: a  reason: collision with root package name */
    private f f5767a;

    /* renamed from: b  reason: collision with root package name */
    private g f5768b;

    /* renamed from: c  reason: collision with root package name */
    private j f5769c;

    /* renamed from: d  reason: collision with root package name */
    private m f5770d;

    /* renamed from: e  reason: collision with root package name */
    private String f5771e;

    /* renamed from: j  reason: collision with root package name */
    private String f5776j;

    /* renamed from: k  reason: collision with root package name */
    private DownloadReceiver f5777k;
    private i n;

    /* renamed from: f  reason: collision with root package name */
    private long f5772f = 43200000;

    /* renamed from: g  reason: collision with root package name */
    private long f5773g = 43200000;

    /* renamed from: h  reason: collision with root package name */
    private int f5774h = 2;

    /* renamed from: i  reason: collision with root package name */
    private int f5775i = 2;
    private boolean l = false;
    private boolean m = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AppDownloader.java */
    /* loaded from: classes.dex */
    public class a implements s {
        a() {
        }

        /* renamed from: ًًٌٌٍٍٍََََُُِّّّّّْْٟٟٟٖٖٕٟٝٝٓٗٔٗٝٚٓٛٞٔ  reason: not valid java name and contains not printable characters */
        private static String m4902(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 10458));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 20516));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 13353));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٌٌٌٍٍٍٍََِّّّْْْْْْْٕٕٖٖٜ٘ٝٝٙٔٞٚٔٚ٘ٞٞ  reason: not valid java name and contains not printable characters */
        private static int m4903(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-585994189);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // d.k.a.d.a.d.s
        public void a(com.ss.android.socialbase.downloader.f.c cVar, com.ss.android.socialbase.downloader.d.a aVar, int i2) {
            if (d.this.f5769c != null) {
                d.this.f5769c.a(cVar, aVar, i2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AppDownloader.java */
    /* loaded from: classes.dex */
    public class b implements n {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f5779a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ com.ss.android.socialbase.downloader.f.d f5780b;

        b(String str, com.ss.android.socialbase.downloader.f.d dVar) {
            this.f5779a = str;
            this.f5780b = dVar;
        }

        /* renamed from: ًًًٌٌٍٍٍٍٍَُُُُِِّّْْْْٕٟٕٜٟ٘ٗٔٚٛٞٞٗٓ٘ٓٞ  reason: not valid java name and contains not printable characters */
        private static int m4904(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1628403726;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٌٌٍٍٍٍٍََُّْْٟٟٜٟٖٟٜٖٜٕٛٙٛٞٙٙ٘ٙٙٝٞٗٛ٘ٞ  reason: not valid java name and contains not printable characters */
        private static String m4905(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 27173));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 8710));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 54583));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // com.ss.android.socialbase.appdownloader.d.n
        public void a() {
            String str = d.o;
            d.k.a.d.a.e.a.b(str, m4905("橋≩핃ﾖ橃≯핔ﾞ橑≯하ﾑ樅≶핒ﾍ橈≯필ﾌ橌≩학\uffdf橂≴핖ﾑ橑≣핓ￓ樅≵핃ﾞ橗≲픗ﾛ橊≱학ﾓ橊≧핓\uffdf樟").intern() + this.f5779a);
            this.f5780b.n();
        }

        @Override // com.ss.android.socialbase.appdownloader.d.n
        public void b() {
            String str = d.o;
            d.k.a.d.a.e.a.b(str, m4905("橋≩핃ﾖ橃≯핔ﾞ橑≯하ﾑ樅≶핒ﾍ橈≯필ﾌ橌≩학\uffdf橁≣학ﾖ橀≢픛\uffdf橖≲핖ﾍ橑∦핓ﾐ橒≨핛ﾐ橄≢픗ￅ").intern() + this.f5779a);
            this.f5780b.n();
        }
    }

    /* compiled from: AbsAppDownloadDepend.java */
    /* renamed from: com.ss.android.socialbase.appdownloader.d$d  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0139d implements f {
        /* renamed from: ًًٌٌٌٍٍٍٍٍٍٍَّْْٖٖٜٖ٘ٚٛ٘ٗٛٙٗٞٚ٘ٛٝٓٗٔٔٙٗٓ  reason: not valid java name and contains not printable characters */
        private static String m4908(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 50969));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 37982));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 61881));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًٌٌٌٌَََُُِِِِْْْْٟٕٙٓ٘ٔ٘ٔٙ٘ٙٞٚٝ٘ٝٝٞٚ٘  reason: not valid java name and contains not printable characters */
        private static int m4909(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-487642655);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // com.ss.android.socialbase.appdownloader.d.f
        public l a(Context context) {
            return null;
        }

        @Override // com.ss.android.socialbase.appdownloader.d.f
        public boolean a() {
            return true;
        }

        public boolean b() {
            return true;
        }

        public boolean c() {
            return false;
        }
    }

    /* compiled from: AbsDownloadAlertDialogBuilder.java */
    /* loaded from: classes.dex */
    public abstract class e implements l {
        /* renamed from: ًٌٍََُُِِِِٟٟٖٟٟٕٜٖٜٜٙ٘ٝٚٞٝٗٓٞٚٔٛٔٓ٘ٞٚٔٛ  reason: not valid java name and contains not printable characters */
        private static String m4910(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 34638));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 1572));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 3389));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًٌٌٍََُِّّّْٖٖٟٟٕٟ٘٘ٞٚٝٓٔٛٓٚٛٔٝٙٚٝ٘ٚٗٙ  reason: not valid java name and contains not printable characters */
        private static int m4911(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-657356053);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }
    }

    /* compiled from: IAppDownloadDepend.java */
    /* loaded from: classes.dex */
    public interface f {
        /* renamed from: ًًٍٍَََََُُِِّّٜٕٖٖٕٜٟٟٖٚٞٗٛٝٝٚٙٝٛ٘ٔٚٝٛٙ  reason: not valid java name and contains not printable characters */
        private static String m4912(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 54840));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 36460));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 16947));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٌٌٍٍََُِِِِّْٜٟٜٜٕٜٖٛٙٝٞٛٝٙٔٙٓٚٗٚٞٙٝٗ  reason: not valid java name and contains not printable characters */
        private static int m4913(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-660241009);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        l a(Context context);

        boolean a();
    }

    /* compiled from: IAppDownloadEventHandler.java */
    /* loaded from: classes.dex */
    public interface g {
        /* renamed from: ًٌٌٍٍٍََُِِّْْٖٜٖٜٟٟٚٗٓٚٙٚٝٔٔٛٔٓٞٙ٘ٗٝ٘ٙٙ  reason: not valid java name and contains not printable characters */
        private static String m4914(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 24225));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 11935));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 47849));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًٌٍََُِِّّْْٖٜٟٖٕٕٖٟٜٜٜٜٟٖٟٖٗٛٓٓٓٝٔ٘ٛ٘  reason: not valid java name and contains not printable characters */
        private static int m4915(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1368763400);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        void a(int i2, int i3, String str, int i4, long j2);

        void a(int i2, int i3, String str, String str2, String str3);

        void a(Context context, String str);

        void a(com.ss.android.socialbase.downloader.f.c cVar);

        boolean a();

        boolean a(int i2, boolean z);
    }

    /* compiled from: IAppDownloadEventListener.java */
    /* loaded from: classes.dex */
    public interface h {
        /* renamed from: ًًٌٍٍٍَََُِْْْٟٜٖٖٖٟٟٜٞٛٙٙٛ٘ٞٝٔٓٞٞٓٚٙ٘ٗٔ  reason: not valid java name and contains not printable characters */
        private static String m4916(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 987));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 12672));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 8640));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ٍٍَََُُُُْٟٜٟٕٕٕٟٟٝٓٙٓٞٛٝٓٛٚٓٝٗٝٝٚٞٚٚٞٔٔ  reason: not valid java name and contains not printable characters */
        private static int m4917(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 406359090;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        String a();

        void a(int i2, String str, int i3, long j2);

        void a(int i2, String str, String str2, String str3);

        void a(Context context, String str);

        void a(com.ss.android.socialbase.downloader.f.c cVar);

        boolean a(boolean z);
    }

    /* compiled from: IAppDownloadFileUriProvider.java */
    /* loaded from: classes.dex */
    public interface i {
        /* renamed from: ًًٌٍٍٍَُِِِِّْٕٕٕٖٖٜٕٕٖٕٟٜٕٖٞٝ٘ٞٝٝٔٔٙٝٔٗ  reason: not valid java name and contains not printable characters */
        private static String m4918(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 1892));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 30166));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 7123));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٌٌٍََََُِِّْْٖٕٕٜٜٜٟٝٔٛ٘ٔٞٔٞٗٝٓٗٗٙٝ٘ٚ  reason: not valid java name and contains not printable characters */
        private static int m4919(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-2141369746);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        Uri a(int i2, String str, String str2);
    }

    /* compiled from: IAppDownloadMonitorListener.java */
    /* loaded from: classes.dex */
    public interface j {
        /* renamed from: ًًٌٌٌٌٌٌٍٍََََُُِّْٕٜٖٜٕٟٟ٘ٚٙٓٙٔٛٙٗٗ٘ٙٙ٘  reason: not valid java name and contains not printable characters */
        private static String m4920(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 51037));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 4911));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 49940));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًٌُُُُّّّْْٕٖٜٟٟٖٕٟٕٕٙ٘ٝٗٛٔٙٝٓٓٞ٘ٔٝٚٚٔ  reason: not valid java name and contains not printable characters */
        private static int m4921(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1001785040);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        void a(com.ss.android.socialbase.downloader.f.c cVar, com.ss.android.socialbase.downloader.d.a aVar, int i2);
    }

    /* compiled from: IDownloadAlertDialog.java */
    /* loaded from: classes.dex */
    public interface k {
        /* renamed from: ٍٍٍٍََُِّْْْْْٖٕٖٖٜٖٕٟٖٗٞٓٞٓٚ٘ٞٓٔٞٞٞ٘ٙٚٛ  reason: not valid java name and contains not printable characters */
        private static String m4922(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 46248));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 43177));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 31877));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ٌٍٍََُِّْْْٜٟٟٖٜٖٜٖٖٕٜٚٓٚٓٚٔ٘ٗٞٗٙٚٛٗٓٛٓٗ  reason: not valid java name and contains not printable characters */
        private static int m4923(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-629588014);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        void a();

        boolean b();
    }

    /* compiled from: IDownloadAlertDialogBuilder.java */
    /* loaded from: classes.dex */
    public interface l {
        /* renamed from: ًًًًٌٌٌٍٍٍَُُُُِِِِِّٖٖٕٜٜٙٓٛٞٛٛٛٔٚٚٗٞٔ٘  reason: not valid java name and contains not printable characters */
        private static int m4924(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1255621747);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٍٍٍََََُِِّّّّْٜٕٖٕٖٕٜٖٟٟٚٗٔٔٝٚٓٗٛٔٓٞ٘  reason: not valid java name and contains not printable characters */
        private static String m4925(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 52697));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 40654));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 43330));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        k a();

        l a(int i2);

        l a(int i2, DialogInterface.OnClickListener onClickListener);

        l a(DialogInterface.OnCancelListener onCancelListener);

        l a(String str);

        l b(int i2, DialogInterface.OnClickListener onClickListener);
    }

    /* compiled from: IDownloadNotificationBuilder.java */
    /* loaded from: classes.dex */
    public interface m {
        /* renamed from: ًًًٌََُِِٟٜٟٟٖ٘٘ٛٛ٘ٛٚٓٓ٘ٞٙٛٗٓٔٔٓٚٛٙٛٔٗٓٛ  reason: not valid java name and contains not printable characters */
        private static int m4926(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-2004624680);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٌٌٍٍٍٍُُٕٜٕٖٜٕٕٟٜ٘ٞٞٓٛٓٙٛٚٔٗٞٞ٘ٗٝٝ٘ٗٞٛ  reason: not valid java name and contains not printable characters */
        private static String m4927(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 23748));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 32292));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 25730));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        NotificationCompat.Builder a(Context context, String str);
    }

    /* compiled from: INotificationPermissionRequestCallback.java */
    /* loaded from: classes.dex */
    public interface n {
        /* renamed from: ًًًًٌٌٌَِِِِّّْْٜٕٟٕٕٖ٘ٝٚٝٝٙٞٙٓٔٓٔ٘ٙ٘ٝٓٓ  reason: not valid java name and contains not printable characters */
        private static int m4928(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1849548196);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًٍَََّّّْْْْٜٖٜٟٕٟٟٜ٘٘ٗٓٚٛٙٙٝٔٛٞٚٝٝٓٝٚ  reason: not valid java name and contains not printable characters */
        private static String m4929(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 31848));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 38598));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 26840));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        void a();

        void b();
    }

    private d() {
    }

    public static d m() {
        if (p == null) {
            synchronized (d.class) {
                if (p == null) {
                    p = new d();
                }
            }
        }
        return p;
    }

    private void o() {
        if (!r) {
            if (this.f5777k == null) {
                this.f5777k = new DownloadReceiver();
            }
            try {
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction(m4900("\ue1c5\ue864\uf046ﾍ\ue1cb\ue863\uf046\uffd1\ue1ca\ue86f\uf056\uffd1\ue1c7\ue865\uf04cﾑ\ue18a\ue849\uf06dﾱ\ue1ea\ue84f\uf061ﾫ\ue1ed\ue85c\uf06bﾫ\ue1fd\ue855\uf061ﾷ\ue1e5\ue844\uf065ﾺ").intern());
                intentFilter.addAction(m4900("\ue1c5\ue864\uf046ﾍ\ue1cb\ue863\uf046\uffd1\ue1cd\ue864\uf056ﾚ\ue1ca\ue87e\uf00cﾞ\ue1c7\ue87e\uf04bﾐ\ue1ca\ue824\uf060ﾰ\ue1eb\ue85e\uf07dﾼ\ue1eb\ue847\uf072ﾳ\ue1e1\ue85e\uf067ﾻ").intern());
                intentFilter.addAction(m4900("\ue1c5\ue864\uf046ﾍ\ue1cb\ue863\uf046\uffd1\ue1d7\ue879\uf00cﾖ\ue1ca\ue87e\uf047ﾑ\ue1d0\ue824\uf043ﾜ\ue1d0\ue863\uf04dﾑ\ue18a\ue84e\uf06dﾨ\ue1ea\ue846\uf06dﾾ\ue1e0\ue855\uf061ﾰ\ue1e9\ue85a\uf06eﾺ\ue1f0\ue84f").intern());
                IntentFilter intentFilter2 = new IntentFilter();
                intentFilter2.addAction(m4900("\ue1c5\ue864\uf046ﾍ\ue1cb\ue863\uf046\uffd1\ue1cd\ue864\uf056ﾚ\ue1ca\ue87e\uf00cﾞ\ue1c7\ue87e\uf04bﾐ\ue1ca\ue824\uf072ﾾ\ue1e7\ue841\uf063ﾸ\ue1e1\ue855\uf063ﾻ\ue1e0\ue84f\uf066").intern());
                intentFilter2.addAction(m4900("\ue1c5\ue864\uf046ﾍ\ue1cb\ue863\uf046\uffd1\ue1cd\ue864\uf056ﾚ\ue1ca\ue87e\uf00cﾞ\ue1c7\ue87e\uf04bﾐ\ue1ca\ue824\uf072ﾾ\ue1e7\ue841\uf063ﾸ\ue1e1\ue855\uf070ﾺ\ue1f4\ue846\uf063ﾼ\ue1e1\ue84e").intern());
                intentFilter2.addDataScheme(m4900("\ue1d4\ue86b\uf041ﾔ\ue1c5\ue86d\uf047").intern());
                IntentFilter intentFilter3 = new IntentFilter();
                intentFilter3.addAction(m4900("\ue1c5\ue864\uf046ﾍ\ue1cb\ue863\uf046\uffd1\ue1cd\ue864\uf056ﾚ\ue1ca\ue87e\uf00cﾞ\ue1c7\ue87e\uf04bﾐ\ue1ca\ue824\uf06fﾺ\ue1e0\ue843\uf063ﾠ\ue1e9\ue845\uf077ﾱ\ue1f0\ue84f\uf066").intern());
                intentFilter3.addDataScheme(m4900("\ue1c2\ue863\uf04eﾚ").intern());
                com.ss.android.socialbase.downloader.downloader.b.y().registerReceiver(this.f5777k, intentFilter);
                com.ss.android.socialbase.downloader.downloader.b.y().registerReceiver(this.f5777k, intentFilter2);
                com.ss.android.socialbase.downloader.downloader.b.y().registerReceiver(this.f5777k, intentFilter3);
                r = true;
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* renamed from: ٌٌٌٍٍََََُُُِّّْٟٟٕٕٖ٘ٔٞٞ٘ٞٛٗٙ٘ٔٙٛٓٝٝٞ٘ٞ  reason: not valid java name and contains not printable characters */
    private static String m4900(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 57764));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 59402));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 61474));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٍُُُّّْٜٟٜٜٖٚٓ٘ٛٔٞٓ٘ٛٚٝٛٙٗٓٛٛٚٛٔٛٙٔٓٞٞ  reason: not valid java name and contains not printable characters */
    private static int m4901(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1776563954;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public g b() {
        return this.f5768b;
    }

    public String c() {
        return this.f5776j;
    }

    public i d() {
        return this.n;
    }

    public boolean e() {
        return this.m;
    }

    public boolean f() {
        return this.l;
    }

    public long g() {
        return this.f5772f;
    }

    public long h() {
        return this.f5773g;
    }

    public int i() {
        return this.f5774h;
    }

    public int j() {
        return this.f5775i;
    }

    public String k() {
        return this.f5771e;
    }

    public m l() {
        return this.f5770d;
    }

    public f a() {
        return this.f5767a;
    }

    public void b(long j2) {
        if (j2 > 0) {
            this.f5773g = j2;
        }
    }

    public void a(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f5776j = str;
        }
    }

    public void b(int i2) {
        if (i2 >= 0) {
            this.f5775i = i2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AppDownloader.java */
    /* loaded from: classes.dex */
    public class c implements g0 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ h f5782a;

        c(h hVar) {
            this.f5782a = hVar;
        }

        /* renamed from: ًًٌٌٍَََُِِِِّْْْٜٜٜٖٕٕٕٜٙ٘ٓٙٝٛ٘ٛٚٔٗ٘ٛٝٓ  reason: not valid java name and contains not printable characters */
        private static int m4906(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-657355030);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًٌٌٌٍٍٍٍٍََِِْْٟٖٜٜٞٗٓٗٔٞٔٙٛٙٞٛٔٔ٘ٚ٘ٙٞ  reason: not valid java name and contains not printable characters */
        private static String m4907(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 10321));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 8072));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 34698));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // d.k.a.d.a.d.g0
        public void a(int i2, com.ss.android.socialbase.downloader.f.c cVar, String str, String str2) {
            if (!(i2 == 1 || i2 == 3)) {
                switch (i2) {
                    case 5:
                    case 6:
                    case 7:
                        break;
                    case 8:
                        this.f5782a.a(i2, cVar.J0(), str, str2);
                        return;
                    case 9:
                        this.f5782a.a(com.ss.android.socialbase.downloader.downloader.b.y(), str);
                        return;
                    case 10:
                        this.f5782a.a(cVar);
                        return;
                    default:
                        return;
                }
            }
            this.f5782a.a(i2, str, cVar.A0(), cVar.W());
        }

        @Override // d.k.a.d.a.d.g0
        public boolean a(boolean z) {
            return this.f5782a.a(z);
        }

        @Override // d.k.a.d.a.d.g0
        public String a() {
            return this.f5782a.a();
        }
    }

    public List<com.ss.android.socialbase.downloader.f.c> b(Context context) {
        return com.ss.android.socialbase.downloader.downloader.f.a(context).c(m4900("\ue1c5\ue87a\uf052ﾓ\ue1cd\ue869\uf043ﾋ\ue1cd\ue865\uf04c\uffd0\ue1d2\ue864\uf046\uffd1\ue1c5\ue864\uf046ﾍ\ue1cb\ue863\uf046\uffd1\ue1d4\ue86b\uf041ﾔ\ue1c5\ue86d\uf047ￒ\ue1c5\ue878\uf041ﾗ\ue1cd\ue87c\uf047").intern());
    }

    public void a(boolean z) {
        this.m = z;
    }

    public void a(long j2) {
        if (j2 > 0) {
            this.f5772f = j2;
        }
    }

    public void a(int i2) {
        if (i2 >= 0) {
            this.f5774h = i2;
        }
    }

    @Deprecated
    public void a(Context context, String str, f fVar, g gVar, j jVar) {
        if (fVar != null) {
            this.f5767a = fVar;
        }
        if (gVar != null) {
            this.f5768b = gVar;
        }
        if (jVar != null) {
            this.f5769c = jVar;
        }
        if (context != null && !q) {
            com.ss.android.socialbase.downloader.downloader.b.a(context);
            com.ss.android.socialbase.downloader.downloader.b.a(new com.ss.android.socialbase.appdownloader.e.b());
            o();
            q = true;
        }
    }

    public static boolean a(Context context, int i2) {
        com.ss.android.socialbase.downloader.f.c g2 = com.ss.android.socialbase.downloader.downloader.f.a(context).g(i2);
        if (g2 != null && !TextUtils.isEmpty(g2.u0()) && !TextUtils.isEmpty(g2.r0()) && !com.ss.android.socialbase.appdownloader.c.a(context, g2.u0(), g2.r0())) {
            File file = new File(g2.u0(), g2.r0());
            Uri a2 = com.ss.android.socialbase.appdownloader.c.a(i2, com.ss.android.socialbase.downloader.downloader.f.a(context).l(i2), context, m().c(), file);
            if (a2 != null && file.exists()) {
                Intent intent = new Intent(m4900("\ue1c5\ue864\uf046ﾍ\ue1cb\ue863\uf046\uffd1\ue1cd\ue864\uf056ﾚ\ue1ca\ue87e\uf00cﾞ\ue1c7\ue87e\uf04bﾐ\ue1ca\ue824\uf074ﾶ\ue1e1\ue85d").intern());
                intent.setDataAndType(a2, m4900("\ue1c5\ue87a\uf052ﾓ\ue1cd\ue869\uf043ﾋ\ue1cd\ue865\uf04c\uffd0\ue1d2\ue864\uf046\uffd1\ue1c5\ue864\uf046ﾍ\ue1cb\ue863\uf046\uffd1\ue1d4\ue86b\uf041ﾔ\ue1c5\ue86d\uf047ￒ\ue1c5\ue878\uf041ﾗ\ue1cd\ue87c\uf047").intern());
                int i3 = 268435456;
                f a3 = m().a();
                if ((a3 == null || !(a3 instanceof C0139d)) ? true : ((C0139d) a3).b()) {
                    i3 = 268959744;
                }
                if (Build.VERSION.SDK_INT >= 24) {
                    i3 |= 1;
                }
                intent.addFlags(i3);
                context.startActivity(intent);
                return true;
            }
        }
        return false;
    }

    public void a(Context context, int i2, int i3) {
        try {
            switch (i3) {
                case -4:
                case -1:
                    com.ss.android.socialbase.downloader.downloader.f.a(context).e(i2);
                    break;
                case -3:
                    com.ss.android.socialbase.appdownloader.c.a(context, i2, true);
                    break;
                case -2:
                    com.ss.android.socialbase.downloader.downloader.f.a(context).c(i2);
                    break;
                case 0:
                case 6:
                default:
                    return;
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 7:
                case 8:
                    com.ss.android.socialbase.downloader.downloader.f.a(context).a(i2);
                    break;
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(18:52|(1:59)(1:58)|60|(2:66|(1:68)(14:70|71|(1:73)|74|112|75|(1:77)(1:78)|79|80|(4:85|87|(4:89|(3:110|91|(2:99|109))|100|109)|102)|86|87|(0)|102))|69|71|(0)|74|112|75|(0)(0)|79|80|(5:82|85|87|(0)|102)|86|87|(0)|102) */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0163 A[Catch: all -> 0x02f7, TryCatch #2 {all -> 0x02f7, blocks: (B:6:0x000d, B:9:0x0022, B:11:0x0028, B:12:0x002d, B:14:0x0033, B:16:0x003b, B:18:0x0045, B:20:0x004f, B:23:0x005a, B:26:0x006e, B:27:0x0078, B:30:0x0083, B:32:0x0091, B:33:0x0099, B:35:0x00a1, B:36:0x00aa, B:39:0x00b1, B:41:0x00c5, B:43:0x00cf, B:44:0x00d9, B:46:0x00e4, B:47:0x00ec, B:49:0x00f3, B:52:0x00fb, B:54:0x0105, B:56:0x010b, B:60:0x011c, B:62:0x0122, B:64:0x0128, B:66:0x012e, B:68:0x0134, B:70:0x0142, B:71:0x015d, B:73:0x0163, B:74:0x0168, B:80:0x01a3, B:82:0x01a9, B:87:0x01b3, B:89:0x02a2), top: B:114:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0172 A[Catch: all -> 0x01a3, TryCatch #1 {all -> 0x01a3, blocks: (B:75:0x016c, B:77:0x0172, B:78:0x0178, B:79:0x017d), top: B:112:0x016c }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0178 A[Catch: all -> 0x01a3, TryCatch #1 {all -> 0x01a3, blocks: (B:75:0x016c, B:77:0x0172, B:78:0x0178, B:79:0x017d), top: B:112:0x016c }] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02a2 A[Catch: all -> 0x02f7, TRY_LEAVE, TryCatch #2 {all -> 0x02f7, blocks: (B:6:0x000d, B:9:0x0022, B:11:0x0028, B:12:0x002d, B:14:0x0033, B:16:0x003b, B:18:0x0045, B:20:0x004f, B:23:0x005a, B:26:0x006e, B:27:0x0078, B:30:0x0083, B:32:0x0091, B:33:0x0099, B:35:0x00a1, B:36:0x00aa, B:39:0x00b1, B:41:0x00c5, B:43:0x00cf, B:44:0x00d9, B:46:0x00e4, B:47:0x00ec, B:49:0x00f3, B:52:0x00fb, B:54:0x0105, B:56:0x010b, B:60:0x011c, B:62:0x0122, B:64:0x0128, B:66:0x012e, B:68:0x0134, B:70:0x0142, B:71:0x015d, B:73:0x0163, B:74:0x0168, B:80:0x01a3, B:82:0x01a9, B:87:0x01b3, B:89:0x02a2), top: B:114:0x000d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int a(com.ss.android.socialbase.appdownloader.g r20) {
        /*
            Method dump skipped, instructions count: 818
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.socialbase.appdownloader.d.a(com.ss.android.socialbase.appdownloader.g):int");
    }

    private g0 a(h hVar) {
        if (hVar == null) {
            return null;
        }
        return new c(hVar);
    }

    public com.ss.android.socialbase.downloader.f.c a(Context context, String str) {
        if (!TextUtils.isEmpty(str) && context != null) {
            try {
                String a2 = com.ss.android.socialbase.appdownloader.c.a(context);
                if (TextUtils.isEmpty(a2)) {
                    return null;
                }
                return com.ss.android.socialbase.downloader.downloader.f.a(context).a(str, a2);
            } catch (Throwable th) {
                d.k.a.d.a.e.a.b(o, String.format(m4900("\ue1c3\ue86f\uf056ﾾ\ue1d4\ue87a\uf066ﾐ\ue1d3\ue864\uf04eﾐ\ue1c5\ue86e\uf06bﾑ\ue1c2\ue865\uf002ﾚ\ue1d6\ue878\uf04dﾍ\ue19e\ue82f\uf051").intern(), th.getMessage()));
            }
        }
        return null;
    }

    public List<com.ss.android.socialbase.downloader.f.c> a(Context context) {
        return com.ss.android.socialbase.downloader.downloader.f.a(context).b(m4900("\ue1c5\ue87a\uf052ﾓ\ue1cd\ue869\uf043ﾋ\ue1cd\ue865\uf04c\uffd0\ue1d2\ue864\uf046\uffd1\ue1c5\ue864\uf046ﾍ\ue1cb\ue863\uf046\uffd1\ue1d4\ue86b\uf041ﾔ\ue1c5\ue86d\uf047ￒ\ue1c5\ue878\uf041ﾗ\ue1cd\ue87c\uf047").intern());
    }
}
