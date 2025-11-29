package com.ss.android.socialbase.downloader.downloader;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import com.pgl.sys.ces.out.ISdkLite;
import com.stub.StubApp;
import java.lang.ref.WeakReference;
import java.util.concurrent.ExecutorService;

/* loaded from: classes.dex */
public class DownloadService extends Service {

    /* renamed from: b  reason: collision with root package name */
    private static final String f5852b = DownloadService.class.getSimpleName();

    /* renamed from: a  reason: collision with root package name */
    protected p f5853a;

    /* loaded from: classes.dex */
    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Intent f5854a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f5855b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ int f5856c;

        a(Intent intent, int i2, int i3) {
            this.f5854a = intent;
            this.f5855b = i2;
            this.f5856c = i3;
        }

        /* renamed from: ًًٌٌٌٌٍَََُُُِِْٟٕٕٕٖٜٓٚٝٔٞٝٚٓٔٓٔٙٔٛٚ٘ٔٛ  reason: not valid java name and contains not printable characters */
        private static int m4996(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-736439913);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًٌٌٌََِِّّْْٜٕٟٜٜٜٟٕٟٞ٘ٙ٘ٞٝٞٗٓٝٔٞٞ٘ٝٔٓ  reason: not valid java name and contains not printable characters */
        private static String m4997(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 35411));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 1816));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 25052));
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
            p pVar = DownloadService.this.f5853a;
            if (pVar != null) {
                pVar.a(this.f5854a, this.f5855b, this.f5856c);
            }
        }
    }

    static {
        StubApp.interface11(5980);
    }

    /* renamed from: ًًٌٍٍٍََِّّّْْْْْٖٕٕٟٟٕٛٗٛٝٝٚٙٙٝٗ٘ٚ٘ٓٓٔٗ  reason: not valid java name and contains not printable characters */
    private static String m4994(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 23953));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 47774));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 11091));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًٍََِِّّْٟٖٟٜٕٜٕٜٖٜٖٟٟ٘٘ٓٛٓ٘ٔ٘ٝٞٔٗٝٗٔٝ  reason: not valid java name and contains not printable characters */
    private static int m4995(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-364111469);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        String str = f5852b;
        StringBuilder sb = new StringBuilder();
        sb.append(m4994("巾뫰⬑ﾖ巿뫺\u2b73ﾛ巾뫩⬽ﾓ巾뫿⬷ﾬ巴뫬⬥ﾖ已뫻⬛ﾞ巿뫺⬿ﾚ巣몾\u2b72ￂ嶱뫰⬦ﾓ巽몤").intern());
        sb.append(this.f5853a != null);
        d.k.a.d.a.e.a.b(str, sb.toString());
        p pVar = this.f5853a;
        if (pVar != null) {
            return pVar.a(intent);
        }
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        b.a(this);
        this.f5853a = b.q();
        this.f5853a.a(new WeakReference(this));
    }

    @Override // android.app.Service
    public void onDestroy() {
        if (d.k.a.d.a.e.a.a()) {
            d.k.a.d.a.e.a.b(f5852b, m4994("巂뫻⬡ﾉ巸뫽⬶\uffdf巾뫰⬗ﾚ巢뫪⬡ﾐ巨").intern());
        }
        p pVar = this.f5853a;
        if (pVar != null) {
            pVar.a();
            this.f5853a = null;
        }
        super.onDestroy();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i2, int i3) {
        if (d.k.a.d.a.e.a.a()) {
            d.k.a.d.a.e.a.b(f5852b, m4994("巕뫱⬤ﾑ巽뫱⬲ﾛ巂뫻⬡ﾉ巸뫽⬶\uffdf巾뫰⬀ﾋ巰뫬⬧ﾼ巾뫳⬾ﾞ巿뫺").intern());
        }
        ExecutorService k2 = b.k();
        if (k2 == null) {
            return 3;
        }
        k2.execute(new a(intent, i2, i3));
        return 3;
    }
}
