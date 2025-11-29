package com.duoduo.util;

import android.app.Activity;
import android.app.DownloadManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.Handler;
import android.support.v4.content.FileProvider;
import android.text.TextUtils;
import com.duoduo.dj.App;
import com.pgl.sys.ces.out.ISdkLite;
import d.e.b.g.f;
import java.io.File;
import java.lang.ref.WeakReference;

/* compiled from: ApkUpgradeMgr.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: g  reason: collision with root package name */
    private static final String f4765g = "ApkUpgradeMgr";

    /* renamed from: h  reason: collision with root package name */
    private static final File f4766h = App.d().getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS);

    /* renamed from: b  reason: collision with root package name */
    private WeakReference<Activity> f4768b;

    /* renamed from: c  reason: collision with root package name */
    private DownloadManager f4769c;

    /* renamed from: e  reason: collision with root package name */
    private long f4771e;

    /* renamed from: f  reason: collision with root package name */
    private c f4772f;

    /* renamed from: a  reason: collision with root package name */
    private String f4767a = null;

    /* renamed from: d  reason: collision with root package name */
    private b f4770d = new b();

    /* compiled from: ApkUpgradeMgr.java */
    /* renamed from: com.duoduo.util.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class C0109a extends ContentObserver {
        public C0109a(Handler handler) {
            super(handler);
        }

        /* renamed from: ًٌٌٍٍٍٍٍُِِّّْْٕٜٕٖٖٛٓٞٓٝٗٞٚٓٙ٘ٛٓٞٗٓٝٓٙٞ  reason: not valid java name and contains not printable characters */
        private static int m3873(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1541498195);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٌٌٌٌٌٍٍٍٍَُُِِِْْٟٖٖٜٕٟٕٜٟٕٜٙٞٛ٘ٝٔٔ٘ٞٙ  reason: not valid java name and contains not printable characters */
        private static String m3874(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 12858));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 11682));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 5976));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z) {
            super.onChange(z);
            a.this.c();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ApkUpgradeMgr.java */
    /* loaded from: classes.dex */
    public class b extends BroadcastReceiver {
        b() {
        }

        /* renamed from: ٍٍَُِِِّّّّّّْْٜٜٜٜ٘ٚٓٔ٘٘ٔٛٔٚٙٙٓٞٓ٘ٓٞٔ٘ٛ  reason: not valid java name and contains not printable characters */
        private static int m3875(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 243943625;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًٌٌٌٍَُُُّّّْٟٜٕٜٖٕٜٚٚٞٙ٘ٗٔٝ٘ٝٞٞٛٓٓٞٛٔ  reason: not valid java name and contains not printable characters */
        private static String m3876(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 17208));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 54793));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 48151));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (!k0.e(a.this.f4767a)) {
                f0.b(m3876("䍜홦뱠ﾑ䍔홦뱶ﾛ䍝홭뱈").intern() + a.this.f4767a, true);
            }
            if (f.b().a(m3876("䍭홹뱰ﾍ䍙홭뱲").intern(), m3876("䍼홦뱠ﾑ䍔홦뱶ﾛ䍨홻뱾ﾐ䍊홠뱣ﾆ").intern(), 0) != 1) {
                a.this.a(context, intent);
            }
        }
    }

    /* compiled from: ApkUpgradeMgr.java */
    /* loaded from: classes.dex */
    public interface c {
        /* renamed from: ًًٌٌٍَُِِِِِِّّّْْْْٜٟٜٖٖٗٙٔٗٚٓٝٔٚٓٓٞٞٓ٘  reason: not valid java name and contains not printable characters */
        private static String m3877(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 42930));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 57508));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 56863));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ٌٌٌٌٍٍٍُُِِِِِّّّّّّْٜٕٟٖٖٟٖٜٟٔٞٙ٘ٗٙٗٓٞ٘  reason: not valid java name and contains not printable characters */
        private static int m3878(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 903106963;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        void a(int i2, int i3);
    }

    public a(Activity activity) {
        this.f4768b = new WeakReference<>(activity);
        this.f4769c = (DownloadManager) activity.getSystemService(m3871("\ue192馍ᳩﾑ\ue19a馍\u1cffﾛ").intern());
        activity.registerReceiver(this.f4770d, new IntentFilter(m3871("\ue197馌\u1cfaﾍ\ue199馋\u1cfa\uffd1\ue19f馌ᳪﾚ\ue198首\u1cb0ﾞ\ue195首\u1cf7ﾐ\ue198駌᳚ﾰ\ue1a1馬᳒ﾰ\ue1b7馦᳁ﾼ\ue1b9馯\u1cceﾳ\ue1b3馶᳛").intern()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        int[] iArr = {0, 0, 0};
        Cursor cursor = null;
        try {
            cursor = this.f4769c.query(new DownloadManager.Query().setFilterById(this.f4771e));
            if (cursor != null && cursor.moveToFirst()) {
                iArr[0] = cursor.getInt(cursor.getColumnIndexOrThrow(m3871("\ue194馛ᳪﾚ\ue185馽᳭ﾐ\ue1a9馄\u1cffﾍ").intern()));
                iArr[1] = cursor.getInt(cursor.getColumnIndexOrThrow(m3871("\ue182馍ᳪﾞ\ue19a馽᳭ﾖ\ue18c馇").intern()));
                iArr[2] = cursor.getInt(cursor.getColumnIndex(m3871("\ue185首\u1cffﾋ\ue183馑").intern()));
            }
            c cVar = this.f4772f;
            if (cVar != null) {
                cVar.a(iArr[0], iArr[1]);
            }
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }
    }

    /* renamed from: ًًًٌٌَِٜٖٜٕٟٟٟٜٖٜٞٛٞٗٔٗٝ٘ٛٛٗٚٝٓٙ٘ٝٗٞٚٞٞٛ  reason: not valid java name and contains not printable characters */
    private static String m3871(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 57846));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 39394));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 7326));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٍَََُُِِِّْْْٖٜٜٜٟٜٚٓٔ٘ٗٛٗٛٛٝٙٛٓ٘ٓٛٚٛٗ  reason: not valid java name and contains not printable characters */
    private static int m3872(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 2099020870;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public void b() {
        Activity activity = this.f4768b.get();
        if (activity != null) {
            activity.unregisterReceiver(this.f4770d);
        }
    }

    public void a(c cVar) {
        this.f4772f = cVar;
    }

    public void a(String str, String str2, String str3, String str4) {
        this.f4767a = str2;
        File file = new File(f4766h, this.f4767a);
        if (file.exists()) {
            file.delete();
        }
        DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str));
        request.setTitle(str3);
        request.setDescription(str4);
        request.setNotificationVisibility(1);
        request.setDestinationInExternalFilesDir(this.f4768b.get(), Environment.DIRECTORY_DOWNLOADS, this.f4767a);
        request.setMimeType(m3871("\ue197馒ᳮﾓ\ue19f馁\u1cffﾋ\ue19f馍ᳰ\uffd0\ue180馌\u1cfa\uffd1\ue197馌\u1cfaﾍ\ue199馋\u1cfa\uffd1\ue186馃\u1cfdﾔ\ue197馅\u1cfbￒ\ue197馐\u1cfdﾗ\ue19f馔\u1cfb").intern());
        this.f4771e = this.f4769c.enqueue(request);
    }

    public void a() {
        this.f4769c.remove(this.f4771e);
    }

    public static void a(Context context, File file) {
        Uri uri;
        Intent intent = new Intent();
        intent.addFlags(268435456);
        intent.setAction(m3871("\ue197馌\u1cfaﾍ\ue199馋\u1cfa\uffd1\ue19f馌ᳪﾚ\ue198首\u1cb0ﾞ\ue195首\u1cf7ﾐ\ue198駌\u1cc8ﾶ\ue1b3馵").intern());
        if (Build.VERSION.SDK_INT >= 24) {
            uri = FileProvider.getUriForFile(context, m3871("\ue195馍ᳳ\uffd1\ue185馊ᳱﾊ\ue19c馋\u1cfaﾊ\ue199馆ᳫﾐ\ue1d8馆᳴\uffd1\ue190馋ᳲﾚ\ue186馐ᳱﾉ\ue19f馆\u1cfbﾍ").intern(), file);
            intent.addFlags(3);
        } else {
            uri = Uri.fromFile(file);
        }
        intent.setDataAndType(uri, m3871("\ue197馒ᳮﾓ\ue19f馁\u1cffﾋ\ue19f馍ᳰ\uffd0\ue180馌\u1cfa\uffd1\ue197馌\u1cfaﾍ\ue199馋\u1cfa\uffd1\ue186馃\u1cfdﾔ\ue197馅\u1cfbￒ\ue197馐\u1cfdﾗ\ue19f馔\u1cfb").intern());
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Context context, Intent intent) {
        Uri uri;
        long longExtra = intent.getLongExtra(m3871("\ue193馚ᳪﾍ\ue197馽\u1cfaﾐ\ue181馌ᳲﾐ\ue197馆᳁ﾖ\ue192").intern(), -1L);
        Intent intent2 = new Intent();
        intent2.addFlags(268435456);
        intent2.setAction(m3871("\ue197馌\u1cfaﾍ\ue199馋\u1cfa\uffd1\ue19f馌ᳪﾚ\ue198首\u1cb0ﾞ\ue195首\u1cf7ﾐ\ue198駌\u1cc8ﾶ\ue1b3馵").intern());
        if (longExtra == this.f4771e) {
            int i2 = Build.VERSION.SDK_INT;
            if (i2 < 23) {
                uri = this.f4769c.getUriForDownloadedFile(longExtra);
            } else if (i2 < 24) {
                uri = Uri.fromFile(a(context, longExtra));
            } else {
                uri = FileProvider.getUriForFile(context, m3871("\ue195馍ᳳ\uffd1\ue185馊ᳱﾊ\ue19c馋\u1cfaﾊ\ue199馆ᳫﾐ\ue1d8馆᳴\uffd1\ue190馋ᳲﾚ\ue186馐ᳱﾉ\ue19f馆\u1cfbﾍ").intern(), new File(f4766h, this.f4767a));
                intent2.addFlags(3);
            }
            com.duoduo.util.v0.a.b(m3871("\ue1b7馒ᳵﾪ\ue186馅ᳬﾞ\ue192馇᳓ﾘ\ue184").intern(), m3871("꿽\u169f䜒鷯꽰").intern());
            intent2.setDataAndType(uri, m3871("\ue197馒ᳮﾓ\ue19f馁\u1cffﾋ\ue19f馍ᳰ\uffd0\ue180馌\u1cfa\uffd1\ue197馌\u1cfaﾍ\ue199馋\u1cfa\uffd1\ue186馃\u1cfdﾔ\ue197馅\u1cfbￒ\ue197馐\u1cfdﾗ\ue19f馔\u1cfb").intern());
            context.startActivity(intent2);
        }
    }

    private static File a(Context context, long j2) {
        DownloadManager downloadManager = (DownloadManager) context.getSystemService(m3871("\ue192馍ᳩﾑ\ue19a馍\u1cffﾛ").intern());
        File file = null;
        if (j2 != -1) {
            DownloadManager.Query query = new DownloadManager.Query();
            query.setFilterById(j2);
            query.setFilterByStatus(8);
            Cursor query2 = downloadManager.query(query);
            if (query2 != null) {
                if (query2.moveToFirst()) {
                    String string = query2.getString(query2.getColumnIndex(m3871("\ue19a馍\u1cfdﾞ\ue19a馽ᳫﾍ\ue19f").intern()));
                    if (!TextUtils.isEmpty(string)) {
                        file = new File(Uri.parse(string).getPath());
                    }
                }
                query2.close();
            }
        }
        return file;
    }
}
