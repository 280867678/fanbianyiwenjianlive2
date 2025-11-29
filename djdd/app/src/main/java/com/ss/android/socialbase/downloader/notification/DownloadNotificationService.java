package com.ss.android.socialbase.downloader.notification;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.text.TextUtils;
import com.pgl.sys.ces.out.ISdkLite;
import com.ss.android.socialbase.downloader.downloader.b;
import com.ss.android.socialbase.downloader.downloader.f;
import com.ss.android.socialbase.downloader.f.c;
import com.stub.StubApp;
import d.k.a.d.a.i.d;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;

/* loaded from: classes.dex */
public class DownloadNotificationService extends Service {

    /* renamed from: a  reason: collision with root package name */
    private static final String f6038a = DownloadNotificationService.class.getSimpleName();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Intent f6039a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6040b;

        /* renamed from: com.ss.android.socialbase.downloader.notification.DownloadNotificationService$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class RunnableC0149a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ NotificationManager f6042a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ int f6043b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ Notification f6044c;

            RunnableC0149a(NotificationManager notificationManager, int i2, Notification notification) {
                this.f6042a = notificationManager;
                this.f6043b = i2;
                this.f6044c = notification;
            }

            /* renamed from: ًًًٌٌٌٌٌٍََِِِْْٟٜٖٟٖٞ٘ٗٔٙٔٛٞٔٗ٘ٞٓٓٛٔٞٝٚ  reason: not valid java name and contains not printable characters */
            private static int m5140(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-1626979064);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ٌٌٌٍََُُِِِِّْْْٟٜٕٖٞٚٙٛٝٙٗٗٝٛٗٞٚٚٔٛٓٞٙٙ  reason: not valid java name and contains not printable characters */
            private static String m5141(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 38527));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 54207));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 13126));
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
                this.f6042a.notify(this.f6043b, this.f6044c);
            }
        }

        a(Intent intent, String str) {
            this.f6039a = intent;
            this.f6040b = str;
        }

        /* renamed from: ًٌٌٍٍََََُُُُُِّْْٟٜٟٟٖٟٖٔٛٞ٘ٝٞٞٗٓٓٗٚ٘ٔٝ  reason: not valid java name and contains not printable characters */
        private static String m5138(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 16026));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 36695));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 15669));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌٍٍٍََُُِّّْْٕٕٖٕٜٖٟٟٖٓٝٓ٘ٔٓٔٙٛٙٔٞٝٓٛٔٛ  reason: not valid java name and contains not printable characters */
        private static int m5139(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1788508905;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // java.lang.Runnable
        public void run() {
            ConnectivityManager connectivityManager;
            NetworkInfo activeNetworkInfo;
            NotificationManager notificationManager = (NotificationManager) DownloadNotificationService.this.getSystemService(m5138("㻴輸㵁ﾖ㻼輾㵖ﾞ㻮輾㵚ﾑ").intern());
            int intExtra = this.f6039a.getIntExtra(m5138("㻞輘㵢ﾱ㻖輘㵴ﾻ㻅輙㵺ﾫ㻓輑㵼ﾼ㻛較㵼ﾰ㻔輈㵷ﾪ㻔輓㵹ﾺ㻅輒㵭ﾫ㻈輖㵪ﾶ㻞").intern(), 0);
            if (this.f6040b.equals(m5138("㻻輹㵑ﾍ㻵輾㵑\uffd1㻩輤㴛ﾖ㻴輣㵐ﾑ㻮轹㵔ﾜ㻮輾㵚ﾑ㺴輓㵺ﾨ㻔輛㵺ﾾ㻞輈㵻ﾰ㻎輞㵳ﾶ㻙輖㵡ﾶ㻕輙㵪ﾱ㻕較㵼ﾹ㻃").intern())) {
                Notification notification = (Notification) this.f6039a.getParcelableExtra(m5138("㻞輘㵢ﾱ㻖輘㵴ﾻ㻅輙㵺ﾫ㻓輑㵼ﾼ㻛較㵼ﾰ㻔輈㵷ﾪ㻔輓㵹ﾺ㻅輒㵭ﾫ㻈輖").intern());
                int intExtra2 = this.f6039a.getIntExtra(m5138("㻞輘㵢ﾱ㻖輘㵴ﾻ㻅輙㵺ﾫ㻓輑㵼ﾼ㻛較㵼ﾰ㻔輈㵰ﾧ㻎輅㵴ﾠ㻉較㵴ﾫ㻏輄").intern(), 0);
                if (intExtra != 0 && notification != null && notificationManager != null) {
                    if (intExtra2 == 4) {
                        if (f.a(b.y()).f(intExtra)) {
                            c g2 = f.a(b.y()).g(intExtra);
                            if (g2.A()) {
                                notificationManager.notify(intExtra, notification);
                                g2.l0();
                            }
                        }
                    } else if (intExtra2 == -2 || intExtra2 == -3) {
                        new Handler(Looper.getMainLooper()).postDelayed(new RunnableC0149a(notificationManager, intExtra, notification), intExtra2 == -2 ? 50L : 100L);
                    } else {
                        notificationManager.notify(intExtra, notification);
                    }
                }
            } else if (this.f6040b.equals(m5138("㻻輹㵑ﾍ㻵輾㵑\uffd1㻩輤㴛ﾖ㻴輣㵐ﾑ㻮轹㵔ﾜ㻮輾㵚ﾑ㺴輓㵺ﾨ㻔輛㵺ﾾ㻞輈㵻ﾰ㻎輞㵳ﾶ㻙輖㵡ﾶ㻕輙㵪ﾼ㻛輙㵶ﾺ㻖").intern())) {
                if (intExtra != 0) {
                    notificationManager.cancel(intExtra);
                }
            } else if (this.f6040b.equals(m5138("㻻輹㵑ﾍ㻵輾㵑\uffd1㻴輲㵁\uffd1㻹輸㵛ﾑ㺴輔㵺ﾱ㻔輒㵶ﾫ㻓輁㵼ﾫ㻃輈㵶ﾷ㻛輙㵲ﾺ").intern())) {
                try {
                    if (d.a(DownloadNotificationService.this, m5138("㻻輹㵑ﾍ㻵輾㵑\uffd1㻪輲㵇ﾒ㻳輤㵆ﾖ㻵輹㴛ﾾ㻙輔㵰ﾬ㻉輈㵻ﾺ㻎輀㵺ﾭ㻑輈㵦ﾫ㻛較㵰").intern()) && (connectivityManager = (ConnectivityManager) DownloadNotificationService.this.getSystemService(m5138("㻹輸㵛ﾑ㻿輴㵁ﾖ㻬輾㵁ﾆ").intern())) != null && (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) != null && activeNetworkInfo.isConnected()) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(m5138("㻻輧㵅ﾓ㻳輴㵔ﾋ㻳輸㵛\uffd0㻬輹㵑\uffd1㻻輹㵑ﾍ㻵輾㵑\uffd1㻪輶㵖ﾔ㻻輰㵐ￒ㻻輥㵖ﾗ㻳輡㵐").intern());
                        arrayList.add(m5138("㻷輾㵘ﾚ㻅輣㵌ﾏ㻿輈㵅ﾓ㻯輰㵜ﾑ").intern());
                        Context origApplicationContext = StubApp.getOrigApplicationContext(DownloadNotificationService.this.getApplicationContext());
                        if (origApplicationContext != null) {
                            f.a(origApplicationContext).a(arrayList);
                        }
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            } else if (this.f6040b.equals(m5138("㻻輹㵑ﾍ㻵輾㵑\uffd1㻳輹㵁ﾚ㻴輣㴛ﾞ㻹輣㵜ﾐ㻴轹㵸ﾺ㻞輞㵴ﾠ㻏輙㵸ﾰ㻏輙㵡ﾺ㻞").intern()) || this.f6040b.equals(m5138("㻻輹㵑ﾍ㻵輾㵑\uffd1㻳輹㵁ﾚ㻴輣㴛ﾞ㻹輣㵜ﾐ㻴轹㵸ﾺ㻞輞㵴ﾠ㻈輒㵸ﾰ㻌輒㵱").intern()) || this.f6040b.equals(m5138("㻻輹㵑ﾍ㻵輾㵑\uffd1㻳輹㵁ﾚ㻴輣㴛ﾞ㻹輣㵜ﾐ㻴轹㵸ﾺ㻞輞㵴ﾠ㻘輖㵱ﾠ㻈輒㵸ﾰ㻌輖㵹").intern()) || this.f6040b.equals(m5138("㻻輹㵑ﾍ㻵輾㵑\uffd1㻳輹㵁ﾚ㻴輣㴛ﾞ㻹輣㵜ﾐ㻴轹㵸ﾺ㻞輞㵴ﾠ㻟輝㵰ﾼ㻎").intern())) {
                try {
                    f.a(DownloadNotificationService.this).a();
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
            }
        }
    }

    static {
        StubApp.interface11(6052);
    }

    private void a(Intent intent) {
        ExecutorService l;
        if (intent != null) {
            String action = intent.getAction();
            if (!TextUtils.isEmpty(action) && (l = b.l()) != null) {
                l.execute(new a(intent, action));
            }
        }
    }

    /* renamed from: ٌٍُُِِِّّّّّْْٜٟٟٕٟٕٖٜٖٟٜٟٖٜٝٛٗ٘ٚٛٚٝٓٔٚٛ  reason: not valid java name and contains not printable characters */
    private static String m5136(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 54307));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 64824));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 48303));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًَََِّْٜٕٜٜٟٕٜٕٕٟٞٙٗٙٚٞٝٓٞٙٙ٘ٛٞٞٝٔٙٚٚٛ  reason: not valid java name and contains not printable characters */
    private static int m5137(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 2094122029;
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
        a(intent);
        return 2;
    }

    @Override // android.app.Service
    public void onTaskRemoved(Intent intent) {
        NotificationManager notificationManager = (NotificationManager) getSystemService(m5136("푍ﵗ볛ﾖ푅ﵑ볌ﾞ푗ﵑ변ﾑ").intern());
        if (notificationManager != null) {
            notificationManager.cancelAll();
        }
    }
}
