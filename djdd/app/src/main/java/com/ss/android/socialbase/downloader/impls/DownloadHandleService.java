package com.ss.android.socialbase.downloader.impls;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.text.TextUtils;
import com.pgl.sys.ces.out.ISdkLite;
import com.ss.android.socialbase.downloader.downloader.b;
import com.ss.android.socialbase.downloader.downloader.c;
import com.stub.StubApp;

/* loaded from: classes.dex */
public class DownloadHandleService extends Service {

    /* renamed from: a  reason: collision with root package name */
    private static final String f5978a = DownloadHandleService.class.getSimpleName();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f5979a;

        a(int i2) {
            this.f5979a = i2;
        }

        /* renamed from: ٌٌٌٌٍٍٍُُِِِِّْٖٜٟٖٟٖٟٟٜٟٜٟ٘ٞ٘ٙٙٛٛٔٛٞٞٞٔ  reason: not valid java name and contains not printable characters */
        private static int m5080(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 2115611285;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًٌٌٍٍٍٍَُُُِِِّْْْٜٕٖٟٜٟٖٜٓٙ٘ٔٛٞٚٗٔٙٔٞ  reason: not valid java name and contains not printable characters */
        private static String m5081(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 13274));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 31127));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 50471));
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
                c.c().o(this.f5979a);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    static {
        StubApp.interface11(6022);
    }

    private void a(Intent intent) {
        int intExtra;
        if (intent != null) {
            String action = intent.getAction();
            if (TextUtils.isEmpty(action) || (intExtra = intent.getIntExtra(m5078("\ude2a⢵\ue9a2ﾍ\ude2e⢒\ue9b2ﾐ\ude38⢣\ue9baﾐ\ude2e⢩\ue989ﾖ\ude2b").intern(), 0)) == 0) {
                return;
            }
            if (action.equals(m5078("\ude2c⢢\ue9bb\uffd1\ude3c⢾\ue9f8ﾞ\ude21⢩\ue9a4ﾐ\ude26⢩\ue9f8ﾛ\ude20⢺\ue9b8ﾓ\ude20⢬\ue9b2ﾚ\ude3d⣣\ue9b7ﾜ\ude3b⢤\ue9b9ﾑ\ude61⢉\ue999ﾨ\ude01⢁\ue999ﾾ\ude0b⢒\ue981ﾾ\ude04⢈\ue983ﾯ").intern())) {
                b.l().execute(new a(intExtra));
            } else if (action.equals(m5078("\ude2c⢢\ue9bb\uffd1\ude3c⢾\ue9f8ﾞ\ude21⢩\ue9a4ﾐ\ude26⢩\ue9f8ﾛ\ude20⢺\ue9b8ﾓ\ude20⢬\ue9b2ﾚ\ude3d⣣\ue9b7ﾜ\ude3b⢤\ue9b9ﾑ\ude61⢝\ue984ﾰ\ude0c⢈\ue985ﾬ\ude10⢃\ue999ﾫ\ude06⢋\ue98f").intern())) {
                c.c().p(intExtra);
            } else if (action.equals(m5078("\ude2c⢢\ue9bb\uffd1\ude3c⢾\ue9f8ﾞ\ude21⢩\ue9a4ﾐ\ude26⢩\ue9f8ﾛ\ude20⢺\ue9b8ﾓ\ude20⢬\ue9b2ﾚ\ude3d⣣\ue9b7ﾜ\ude3b⢤\ue9b9ﾑ\ude61⢀\ue983ﾳ\ude1b⢄\ue989ﾯ\ude1d⢂\ue995ﾺ\ude1c⢞\ue989ﾱ\ude00⢙\ue99fﾹ\ude16").intern())) {
                b.b();
            }
        }
    }

    /* renamed from: ًًًًٌٌٍٍُِْٜٕٖٜٕٕٗٚٛٓٞٔٓ٘ٔٙٗٚٗٚٝٛ٘ٞٝٓٞٛٞ  reason: not valid java name and contains not printable characters */
    private static String m5078(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 56911));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 10445));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 59862));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًًَِِّْٜٕٜٟٕٕٜٙ٘ٙٚٓٞٞٗٙ٘ٛٝٗٞٓٚ٘ٓٚٔٓ٘ٔٙ  reason: not valid java name and contains not printable characters */
    private static int m5079(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-280959034);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        b.a(this);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i2, int i3) {
        super.onStartCommand(intent, i2, i3);
        a(intent);
        return 2;
    }
}
