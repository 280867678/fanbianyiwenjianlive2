package com.duoduo.service;

import android.app.Service;
import android.bluetooth.BluetoothClass;
import android.bluetooth.BluetoothDevice;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.ServiceConnection;
import android.net.wifi.WifiManager;
import android.os.Binder;
import android.os.Build;
import android.os.IBinder;
import android.telephony.PhoneStateListener;
import android.telephony.TelephonyManager;
import com.duoduo.data.model.r;
import com.duoduo.dj.App;
import com.duoduo.dj.LockScreenActivity;
import com.duoduo.media.MediaBtnReceiver;
import com.duoduo.media.j;
import com.duoduo.util.c0;
import com.duoduo.util.f0;
import com.duoduo.util.n0;
import com.duoduo.util.o0;
import com.duoduo.util.t;
import com.pgl.sys.ces.out.ISdkLite;
import com.shoujiduoduo.dj.R;
import com.stub.StubApp;
import d.e.a.a.c;
import d.e.b.f.s;
import i.b.a.o;

/* loaded from: classes.dex */
public class DDService extends Service {

    /* renamed from: e  reason: collision with root package name */
    private static com.duoduo.media.e f4106e = null;

    /* renamed from: f  reason: collision with root package name */
    private static d.e.c.c f4107f = null;

    /* renamed from: g  reason: collision with root package name */
    private static h f4108g = null;

    /* renamed from: i  reason: collision with root package name */
    private static final String f4110i = "AudioPlayerService";

    /* renamed from: j  reason: collision with root package name */
    private static DDService f4111j;
    public static long startPlayTime;

    /* renamed from: a  reason: collision with root package name */
    private WifiManager.WifiLock f4113a;

    /* renamed from: b  reason: collision with root package name */
    private BroadcastReceiver f4114b = new e(this, null);

    /* renamed from: c  reason: collision with root package name */
    private BroadcastReceiver f4115c = new i(this, null);

    /* renamed from: d  reason: collision with root package name */
    private BroadcastReceiver f4116d = new c(this, null);

    /* renamed from: h  reason: collision with root package name */
    private static d f4109h = d.NO_CONNECT;
    public static MediaBtnReceiver mediaBtnReceiver = new MediaBtnReceiver();

    /* renamed from: k  reason: collision with root package name */
    private static f f4112k = new f(null);

    /* loaded from: classes.dex */
    class a extends c.d {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ com.duoduo.media.c f4117e;

        a(com.duoduo.media.c cVar) {
            this.f4117e = cVar;
        }

        /* renamed from: ًًًٌَََُِّّّْْٟٜٖٕٟٟٖٖٕٖٜٖٚٙٗٝٔٓٓٙٗٙ٘ٝٓٔ  reason: not valid java name and contains not printable characters */
        private static String m3103(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 39530));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 42911));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 51778));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٌٌٍٍُُّّّّّْْْْٕٕٕٕٖٕٜٖٕٞٓٝٞٞٗٓٓٙٛٙٚ٘  reason: not valid java name and contains not printable characters */
        private static int m3104(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 681336987;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // d.e.a.a.c.d, d.e.a.a.c.AbstractRunnableC0197c
        public void a() {
            if (this.f4117e != null) {
                DDService.j().a(this.f4117e.e(), this.f4117e.a());
            } else {
                DDService.j().a("", "");
            }
            c0.b(this.f4117e.e(), this.f4117e.a());
        }
    }

    /* loaded from: classes.dex */
    static /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f4119a = new int[j.values().length];

        static {
            try {
                f4119a[j.PLAYING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4119a[j.PAUSED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f4119a[j.STOPPED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f4119a[j.ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f4119a[j.COMPLETED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }

        /* renamed from: ًٌٌٌٌٍٍُُِّّّّّّْْٖٜٕٕٟٙٗٔٙٗٚٓ٘ٓٓٚٗٛٚٔٞٗ  reason: not valid java name and contains not printable characters */
        private static int m3105(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 872376368;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًًٌٌٌٍٍَِِِّْْٟٖٜٕٖٜٖٝٙٙٓٔ٘ٞٔٙٛ٘ٗٙٗٝٗٛ  reason: not valid java name and contains not printable characters */
        private static String m3106(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 12018));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 64768));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 3574));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }
    }

    /* loaded from: classes.dex */
    private class c extends BroadcastReceiver {
        private c() {
        }

        /* renamed from: ًًٌٌٌٍَُِِِّّّْْٕٕٜٜٜٟٟٕٖٖٓٝٙٙٚٗٚٙ٘ٞٙٙٞٚ  reason: not valid java name and contains not printable characters */
        private static String m3107(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 38226));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 31142));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 42600));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٌٌٌٌَََََِّْْْٕٜٕٖٖٝٗٛٝ٘ٞٗ٘٘ٔٙٞٔٝٝٛٝٚ  reason: not valid java name and contains not printable characters */
        private static int m3108(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 866927430;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            com.duoduo.util.v0.a.b(m3107("锐秊ꘝﾚ锦秉ꘇﾋ锺禛ꙕ").intern(), action);
            DDService.this.a(action, intent);
        }

        /* synthetic */ c(DDService dDService, a aVar) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public enum d {
        NO_CONNECT,
        BINDING,
        CONNECTED,
        DISCONNECTED,
        REBINDING;

        /* renamed from: ًٌٌٍٍََََُُُِِّٟٟٕٖٕٜٖٖٕٕٟٖٖٜٖٜٖٝٝٞٚٞٔٓٗ  reason: not valid java name and contains not printable characters */
        private static int m3109(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1594724115;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٍَُُِّْْْٖٖٖٕٟٜٜٜٙٙٓٓٛٝٓٓٙ٘ٞٗٓٔٗٗٗٝٞٛٗٚ  reason: not valid java name and contains not printable characters */
        private static String m3110(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 39490));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 42787));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 29919));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }
    }

    /* loaded from: classes.dex */
    private class e extends BroadcastReceiver {
        private e() {
        }

        /* renamed from: ًًًٌٌٌََُُُُِّْْْٖٕٕٕٜٓٝٛٚٝٞٔٞٛٚٚ٘ٞٗٗٛٓ٘  reason: not valid java name and contains not printable characters */
        private static String m3111(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 11969));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 63963));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 41215));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًًٌٌِِِّّٜٟٕٖٕٖٖٕٜٔ٘ٗٚٙ٘ٛٞٗٚٝٓٓٙٞٝٔٚٙٝ  reason: not valid java name and contains not printable characters */
        private static int m3112(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-409397883);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (f0.a(m3111("⺲嶺ꂠﾗ⺤了ꂛﾏ⺩領ꂑﾚ⺞嶺ꂞﾊ⺲料").intern(), true)) {
                if (m3111("⺠例ꂛﾍ⺮零ꂛ\uffd1⺨例ꂋﾚ⺯羚ꃑﾞ⺢羚ꂖﾐ⺯淋ꂷﾺ⺀烈ꂬﾺ⺕濾ꂯﾳ⺔列").intern().equals(intent.getAction())) {
                    int intExtra = intent.getIntExtra(m3111("⺲羚ꂞﾋ⺤").intern(), 4);
                    String intern = m3111("⺌料ꂛﾖ⺠蓮ꂊﾋ⺵領ꂑﾭ⺤隸ꂚﾖ⺷料ꂍ").intern();
                    com.duoduo.util.v0.a.b(intern, m3111("껲黡퉉\u9ffe퇛").intern() + intExtra);
                    if (intExtra == 0) {
                        com.duoduo.util.v0.a.b(intern, m3111("껲黡숫긅").intern());
                        com.duoduo.media.e.x().u();
                    } else if (intExtra == 1) {
                        com.duoduo.util.v0.a.b(intern, m3111("껲黡쌭꺚").intern());
                        DDService.this.l();
                    }
                }
            }
        }

        /* synthetic */ e(DDService dDService, a aVar) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class f implements ServiceConnection {
        private f() {
        }

        /* renamed from: ًًٌٌُُُُِِِِّّّّْْٟٟٕٟٜٓ٘ٞٚٝٚٓٗٓٗٛٛٞ٘ٞٚٞ  reason: not valid java name and contains not printable characters */
        private static int m3113(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-989156660);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٍََُُُْْٖٜٟٟٜٕٖٟٜٓٓٝٙٗٓٔٙٚٞٛٞ٘ٗٞ٘ٗٝٗٛٓ  reason: not valid java name and contains not printable characters */
        private static String m3114(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 53148));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 54145));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 19125));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (DDService.f4109h == d.BINDING) {
                com.duoduo.util.v0.a.b(m3114("쿘폅䫦ﾚ쿮폷䫜ﾜ쿹").intern(), m3114("쿯폤䫇ﾉ쿵폢䫐ﾼ쿳폯䫛ﾚ쿿폵䫐ﾛ").intern());
                d.e.c.c unused = DDService.f4107f = new d.e.c.c(d.e.c.b.d());
                com.duoduo.media.e unused2 = DDService.f4106e = new com.duoduo.media.e(true);
                i.b.a.c.e().e(DDService.f4111j);
                i.b.a.c.e().c(new s());
            }
            d unused3 = DDService.f4109h = d.CONNECTED;
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            d unused = DDService.f4109h = d.DISCONNECTED;
        }

        /* synthetic */ f(a aVar) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class h {
        h() {
        }

        /* renamed from: ٌٌٌٍٍَِِْْْٖٕٖٜٜٖٕٞٗٓٞٙٓٗٙٔٝٞٝ٘ٓٚٓ٘ٞٝٓٗ٘  reason: not valid java name and contains not printable characters */
        private static int m3117(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1592103593;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٍٍََُُُُِِِِّْْٖٖٟٜٖٕٟٕٞٙٓٓٙ٘ٔٔٛٞٔٙٞٔ٘  reason: not valid java name and contains not printable characters */
        private static String m3118(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 21528));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 39106));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 18532));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        public void a(String str, String str2) {
            DDService.this.a(str, str2);
        }
    }

    /* loaded from: classes.dex */
    private class i extends BroadcastReceiver {
        private i() {
        }

        /* renamed from: ًٌٌٍَُِِّْْٜٖٟٕٗ٘ٞٞٞٛٚٝٓٚ٘ٗٚٞ٘ٓٞٛ٘ٛ٘ٚٓٚٔ  reason: not valid java name and contains not printable characters */
        private static String m3119(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 32733));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 38231));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 54543));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٌٌٍٍٍٍَُُِّّّْٖٟٕٕٟٖٜٝٚٛ٘٘ٙ٘ٙٛٗٞٙٝٛ٘ٚ  reason: not valid java name and contains not printable characters */
        private static int m3120(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-822376188);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (com.duoduo.media.e.x().q() && com.duoduo.media.e.x().i() != null) {
                boolean z = true;
                if (Build.VERSION.SDK_INT >= 29) {
                    z = false;
                }
                if (f0.a(m3119("羮锧핐ﾓ羲锴핤ﾠ羮锴핽ﾚ羸锹").intern(), z)) {
                    if (m3119("羼锹핫ﾍ羲锾핫\uffd1羴锹핻ﾚ羳锣픡ﾞ羾锣핦ﾐ羳镹한ﾼ羏锒핊ﾱ羂锘핉ﾹ").intern().equals(intent.getAction())) {
                        Intent intent2 = new Intent(context, LockScreenActivity.class);
                        intent2.addFlags(268435456);
                        try {
                            DDService.this.startActivity(intent2);
                        } catch (Exception e2) {
                            e2.printStackTrace();
                        }
                    }
                }
            }
        }

        /* synthetic */ i(DDService dDService, a aVar) {
            this();
        }
    }

    static {
        StubApp.interface11(5094);
    }

    private void d() {
        WifiManager wifiManager = (WifiManager) StubApp.getOrigApplicationContext(getApplicationContext()).getSystemService(m3102("䙯/➣ﾖ").intern());
        if (wifiManager != null) {
            this.f4113a = wifiManager.createWifiLock(1, m3102("䙜\f➁ﾻ").intern());
            this.f4113a.acquire();
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [android.app.Application, com.duoduo.dj.App] */
    public static void e() {
        if (f4109h == d.NO_CONNECT || f4109h == d.DISCONNECTED) {
            Context origApplicationContext = StubApp.getOrigApplicationContext(App.d().getApplicationContext());
            Intent intent = new Intent(origApplicationContext, DDService.class);
            try {
                origApplicationContext.startService(intent);
                if (!origApplicationContext.bindService(intent, f4112k, 1)) {
                    n0.b(n0.e.Error, m3102("\u244b彆䍨髁ℕ勧维狚뤔讱䗯꤁왌粽籝驆").intern());
                } else if (f4109h == d.NO_CONNECT) {
                    f4109h = d.BINDING;
                } else {
                    f4109h = d.REBINDING;
                }
            } catch (SecurityException e2) {
                e2.printStackTrace();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [android.app.Application, com.duoduo.dj.App] */
    /* JADX WARN: Type inference failed for: r0v7, types: [android.app.Application, com.duoduo.dj.App] */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.app.Application, com.duoduo.dj.App] */
    public static void f() {
        if (f4109h == d.CONNECTED) {
            f4109h = d.DISCONNECTED;
            f4107f.b();
            f4106e.t();
            Context origApplicationContext = StubApp.getOrigApplicationContext(App.d().getApplicationContext());
            StubApp.getOrigApplicationContext(App.d().getApplicationContext()).unbindService(f4112k);
            StubApp.getOrigApplicationContext(App.d().getApplicationContext()).stopService(new Intent(origApplicationContext, DDService.class));
        }
    }

    public static d.e.c.c g() {
        return f4107f;
    }

    public static com.duoduo.media.e h() {
        return f4106e;
    }

    public static long i() {
        if (startPlayTime != 0) {
            return System.currentTimeMillis() - startPlayTime;
        }
        return 0L;
    }

    public static h j() {
        return f4108g;
    }

    public static boolean k() {
        return f4109h == d.CONNECTED;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l() {
        String intern = m3102("䙹(➡ﾍ䙷/➡\uffd1䙱(➱ﾚ䙶2⟫ﾞ䙻2➬ﾐ䙶h➈ﾺ䙜\u000f➄ﾠ䙚\u0013➑ﾫ䙗\b").intern();
        IntentFilter intentFilter = new IntentFilter(intern);
        intentFilter.setPriority(m3101(-951630009));
        intentFilter.addAction(intern);
        registerReceiver(mediaBtnReceiver, intentFilter);
        MediaBtnReceiver.a((Context) this, true);
    }

    private void m() {
        WifiManager.WifiLock wifiLock = this.f4113a;
        if (wifiLock != null) {
            wifiLock.release();
            this.f4113a = null;
        }
    }

    /* renamed from: ًًًًٌٌٌٌٍٍٍَُُِّْٖٟٟٕٖٖٜٔٝٛ٘ٙٝٙٛٓٚٚٓٝ٘ٓٛ  reason: not valid java name and contains not printable characters */
    private static int m3101(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 357689528;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٌٍَُُِِِِّّّْْْْٟٟٟٜٖٕٞٗٗٔٙٚٔٙٚٗٓٗٗٝ٘ٙ  reason: not valid java name and contains not printable characters */
    private static String m3102(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 17944));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 'F'));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 10181));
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
        return new Binder();
    }

    @Override // android.app.Service
    public final void onCreate() {
        try {
            ((TelephonyManager) getSystemService(m3102("䙨.➪ﾑ䙽").intern())).listen(new g(this, null), 32);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        registerReceiver(this.f4114b, new IntentFilter(m3102("䙹(➡ﾍ䙷/➡\uffd1䙱(➱ﾚ䙶2⟫ﾞ䙻2➬ﾐ䙶h➍ﾺ䙙\u0002➖ﾺ䙌\u0019➕ﾳ䙍\u0001").intern()));
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(m3102("䙹(➡ﾍ䙷/➡\uffd1䙺*➰ﾚ䙬)➪ﾋ䙰h➡ﾚ䙮/➦ﾚ䘶'➦ﾋ䙱)➫\uffd1䙙\u0005➉ﾠ䙜\u000f➖ﾼ䙗\b➋ﾺ䙛\u0012➀ﾻ").intern());
        intentFilter.addAction(m3102("䙹(➡ﾍ䙷/➡\uffd1䙺*➰ﾚ䙬)➪ﾋ䙰h➡ﾚ䙮/➦ﾚ䘶'➦ﾋ䙱)➫\uffd1䙙\u0005➉ﾠ䙛\t➋ﾱ䙝\u0005➑ﾺ䙜").intern());
        intentFilter.addAction(m3102("䙹(➡ﾍ䙷/➡\uffd1䙺*➰ﾚ䙬)➪ﾋ䙰h➭ﾚ䙹\"➶ﾚ䙬h➵ﾍ䙷 ➬ﾓ䙽h➤ﾜ䙬/➪ﾑ䘶\u0005➊ﾱ䙖\u0003➆ﾫ䙑\t➋ﾠ䙋\u0012➄ﾫ䙝\u0019➆ﾷ䙙\b➂ﾺ䙜").intern());
        registerReceiver(this.f4116d, intentFilter);
        registerReceiver(this.f4115c, new IntentFilter(m3102("䙹(➡ﾍ䙷/➡\uffd1䙱(➱ﾚ䙶2⟫ﾞ䙻2➬ﾐ䙶h➖ﾼ䙊\u0003➀ﾱ䙇\t➃ﾹ").intern()));
        l();
        f4108g = new h();
        f4111j = this;
        d();
    }

    @Override // android.app.Service
    public final void onDestroy() {
        com.duoduo.media.e.x().t();
        d.e.c.b.d().a();
        stopForeground(true);
        m();
        App.e().a();
    }

    @i.b.a.j(threadMode = o.MAIN)
    public void onEventCacheProgressChanged(d.e.b.f.b0.a aVar) {
    }

    @i.b.a.j(threadMode = o.MAIN)
    public void onEventPlayProgressChanged(d.e.b.f.b0.e eVar) {
        if (System.currentTimeMillis() - d.e.b.a.LastNotifyTime > t.T_MS_MINUTE) {
            d.e.a.a.c.b().a(new a(com.duoduo.media.e.x().g()));
            d.e.b.a.LastNotifyTime = System.currentTimeMillis();
        }
    }

    @i.b.a.j(threadMode = o.MAIN)
    public void onEventPlayStateChanged(d.e.b.f.b0.f fVar) {
        int i2 = b.f4119a[fVar.f7831b.ordinal()];
        if (i2 != 1) {
            int i3 = m3101(-944719095);
            if (i2 == 2) {
                c0.a((int) R.id.paly_pause_music, i3);
                if (startPlayTime != 0) {
                    a(System.currentTimeMillis() - startPlayTime);
                    startPlayTime = 0L;
                }
            } else if (i2 == 3 || i2 == 4 || i2 == 5) {
                if (startPlayTime != 0) {
                    a(System.currentTimeMillis() - startPlayTime);
                    startPlayTime = 0L;
                }
                c0.a((int) R.id.paly_pause_music, i3);
            }
        } else {
            f0.b(m3102("䙋)➫ﾘ䙑(➡ﾚ䙠").intern(), com.duoduo.media.e.x().f());
            if (startPlayTime != 0) {
                a(System.currentTimeMillis() - startPlayTime);
            }
            startPlayTime = System.currentTimeMillis();
            if (d.e.d.f1.c.k()) {
                d.e.d.f1.c.j().b(com.duoduo.media.e.x().b());
            }
            c0.a((int) R.id.paly_pause_music, m3101(-944719075));
            a(fVar);
        }
    }

    @Override // android.app.Service, android.content.ComponentCallbacks
    public void onLowMemory() {
        com.duoduo.util.v0.a.b(m3102("䙙3➡ﾖ䙷\u0016➩ﾞ䙡#➷ﾬ䙽4➳ﾖ䙻#").intern(), m3102("䙷(➉ﾐ䙯\u000b➠ﾒ䙷4➼").intern());
        super.onLowMemory();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i2, int i3) {
        a("", "");
        return super.onStartCommand(intent, i2, i3);
    }

    @Override // android.app.Service, android.content.ComponentCallbacks2
    public void onTrimMemory(int i2) {
        com.duoduo.util.v0.a.b(m3102("䙙3➡ﾖ䙷\u0016➩ﾞ䙡#➷ﾬ䙽4➳ﾖ䙻#").intern(), m3102("䙷(➑ﾍ䙱+➈ﾚ䙵)➷ﾆ䘴f➩ﾚ䙮#➩\uffdf䙱5⟥").intern() + i2);
        System.gc();
        super.onTrimMemory(i2);
    }

    /* loaded from: classes.dex */
    private class g extends PhoneStateListener {

        /* renamed from: a  reason: collision with root package name */
        private boolean f4123a;

        private g() {
            this.f4123a = false;
        }

        /* renamed from: ًٌٌٍََُُُُِّْْْٕٖٜٜٕٜٖٜٙٓٝٙٝٙٓٛٔٗٛٙٛٛٚٝٝ  reason: not valid java name and contains not printable characters */
        private static String m3115(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 21017));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 24799));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 61732));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٍَُِِّّْْْٖٖٜٖٕٖٟٖٕٕٛ٘٘ٞٗٔٞٔٓٛٞٞٛٚٙٝٞٚ  reason: not valid java name and contains not printable characters */
        private static int m3116(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1589099460;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // android.telephony.PhoneStateListener
        public void onCallStateChanged(int i2, String str) {
            com.duoduo.util.v0.a.d(m3115("剘悪\uf140ﾖ剶悏\uf148ﾞ剠悺\uf156ﾬ剼悭\uf152ﾖ剺悺").intern(), m3115("剶悱\uf167ﾞ創悳\uf177ﾋ剸悫\uf141ﾼ剱悾\uf14aﾘ剼悻\uf11e\uffdf").intern() + i2);
            super.onCallStateChanged(i2, str);
            if (i2 != 0) {
                if ((i2 == 1 || i2 == 2) && DDService.f4106e != null && DDService.f4106e.q()) {
                    this.f4123a = true;
                    DDService.f4106e.v();
                }
            } else if (this.f4123a && DDService.f4106e != null) {
                DDService.f4106e.v();
                this.f4123a = false;
            }
        }

        /* synthetic */ g(DDService dDService, a aVar) {
            this();
        }
    }

    public void a(String str, String str2) {
        startForeground(c0.NOTIFICATION_ID, c0.a(str, str2));
        com.duoduo.util.v0.a.a(m3102("䙙3➡ﾖ䙷\u0016➩ﾞ䙡#➷ﾬ䙽4➳ﾖ䙻#").intern(), m3102("䙶)➱ﾖ䙾?➃ﾐ䙪#➢ﾍ䙷3➫ﾛ䘴f➱ﾖ䙬*➠\uffdf䘥f").intern() + str);
    }

    private synchronized void a(long j2) {
        f0.b(m3102("䙌)➱ﾞ䙴\u0013➶ﾚ䙌/➨ﾚ").intern(), f0.a(m3102("䙌)➱ﾞ䙴\u0013➶ﾚ䙌/➨ﾚ").intern(), 0L) + j2);
        long a2 = j2 + f0.a(m3102("䙌)➱ﾞ䙴\u0013➶ﾚ䙌/➨ﾚ").intern() + com.duoduo.util.b.VERSION_CODE, 0L);
        f0.b(m3102("䙌)➱ﾞ䙴\u0013➶ﾚ䙌/➨ﾚ").intern() + com.duoduo.util.b.VERSION_CODE, a2);
    }

    private void a(d.e.b.f.b0.f fVar) {
        r m;
        if (fVar.f7830a != j.PAUSED && (m = com.duoduo.media.e.x().m()) != null) {
            o0.a(d.e.b.a.CUR_SONG_LIST_ID, m.f3687a, d.e.b.a.CUR_SRC, d.e.b.a.CUR_SONG_TYPE, d.e.b.a.CUR_SONG_SUBTYPE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x011e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(java.lang.String r9, android.content.Intent r10) {
        /*
            Method dump skipped, instructions count: 343
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.duoduo.service.DDService.a(java.lang.String, android.content.Intent):void");
    }

    private boolean a(Intent intent) {
        BluetoothClass bluetoothClass;
        BluetoothDevice bluetoothDevice = (BluetoothDevice) intent.getParcelableExtra(m3102("䙹(➡ﾍ䙷/➡\uffd1䙺*➰ﾚ䙬)➪ﾋ䙰h➡ﾚ䙮/➦ﾚ䘶#➽ﾋ䙪'⟫ﾻ䙝\u0010➌ﾼ䙝").intern());
        return (bluetoothDevice == null || (bluetoothClass = bluetoothDevice.getBluetoothClass()) == null || bluetoothClass.getMajorDeviceClass() != 1024) ? false : true;
    }
}
