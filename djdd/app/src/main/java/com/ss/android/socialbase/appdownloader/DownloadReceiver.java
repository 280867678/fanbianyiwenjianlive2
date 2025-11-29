package com.ss.android.socialbase.appdownloader;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.pgl.sys.ces.out.ISdkLite;
import com.ss.android.socialbase.appdownloader.d;
import com.ss.android.socialbase.downloader.downloader.b;
import com.ss.android.socialbase.downloader.downloader.f;
import com.ss.android.socialbase.downloader.f.c;
import d.k.a.d.a.d.g0;
import java.util.List;

/* loaded from: classes.dex */
public class DownloadReceiver extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    private static final String f5761a = DownloadReceiver.class.getSimpleName();

    /* loaded from: classes.dex */
    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Intent f5762a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Context f5763b;

        a(Intent intent, Context context) {
            this.f5762a = intent;
            this.f5763b = context;
        }

        /* renamed from: ٌٌٌٍٍَََُُُِِِّْْْْٟٜٕٖٖٜٟٕٖٟٞٙٗٙٛٚٗٗٗٓٔ  reason: not valid java name and contains not printable characters */
        private static int m4880(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1334903145;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٌٌَُُِِْْْٟٖٕٟٟٟٖٕٖٟٓ٘ٚٞٛٗ٘ٛٛ٘ٞٞٝٝ٘٘ٞٛ  reason: not valid java name and contains not printable characters */
        private static String m4881(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 44457));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 60574));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 3953));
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
            Uri data = this.f5762a.getData();
            if (data != null) {
                String schemeSpecificPart = data.getSchemeSpecificPart();
                d.g b2 = d.m().b();
                if (b2 != null) {
                    b2.a(this.f5763b, schemeSpecificPart);
                }
                List<c> a2 = f.a(this.f5763b).a(m4881("귈\uecee༁ﾓ귀\uecfd༐ﾋ귀\uecf1༟\uffd0귟\uecf0༕\uffd1귈\uecf0༕ﾍ귆\uecf7༕\uffd1귙\uecff༒ﾔ귈\uecf9༔ￒ귈\uecec༒ﾗ귀\uece8༔").intern());
                if (a2 != null) {
                    for (c cVar : a2) {
                        if (cVar != null && c.a(cVar, schemeSpecificPart)) {
                            g0 h2 = f.a(this.f5763b).h(cVar.q0());
                            if (h2 != null && d.k.a.d.a.i.d.d(h2.a())) {
                                h2.a(9, cVar, schemeSpecificPart, "");
                                return;
                            }
                            return;
                        }
                    }
                }
            }
        }
    }

    private void a(Context context, String str) {
        try {
            Intent intent = new Intent(context, DownloadHandlerService.class);
            intent.setAction(str);
            context.startService(intent);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* renamed from: ًًًٌٍٍَُُُُِِِّّْْٟٕٟٕٞٚٓٔٚٛٚٙٙٔٝٝٗٙٞٞٝٓ  reason: not valid java name and contains not printable characters */
    private static int m4878(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 305425257;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌَََُُُِّّّّْٕٕٖٜٕٕٟٟٕٟٓٙٓٞٔٞ٘ٔٚ٘ٗٙٚٙٓٗ  reason: not valid java name and contains not printable characters */
    private static String m4879(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 14567));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 27300));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 22844));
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
        if (context != null && intent != null) {
            String action = intent.getAction();
            if (!TextUtils.isEmpty(action)) {
                d.f a2 = d.m().a();
                if (action.equals(m4879("㢆櫊奘ﾍ㢈櫍奘\uffd1㢎櫊奈ﾚ㢉櫐夒ﾞ㢄櫐奕ﾐ㢉檊奾ﾰ㢨櫰奣ﾼ㢨櫩奬ﾳ㢢櫰她ﾻ").intern()) && (a2 == null || a2.a())) {
                    if (d.k.a.d.a.e.a.a()) {
                        d.k.a.d.a.e.a.a(f5761a, m4879("㢵櫁奟ﾚ㢎櫒奙ﾛ㣇櫆奎ﾐ㢆櫀奟ﾞ㢔櫐夜ﾖ㢉櫐奙ﾑ㢓檄奚ﾐ㢕檄奝ﾑ㢃櫖奓ﾖ㢃檊奕ﾑ㢓櫁奒ﾋ㣉櫅奟ﾋ㢎櫋奒\uffd1㢥櫫女ﾫ㢸櫧女ﾲ㢷櫨她ﾫ㢢櫠").intern());
                    }
                    a(context, action);
                } else if (action.equals(m4879("㢆櫊奘ﾍ㢈櫍奘\uffd1㢎櫊奈ﾚ㢉櫐夒ﾞ㢄櫐奕ﾐ㢉檊奱ﾺ㢣櫭好ﾠ㢪櫫奩ﾱ㢳櫡奸").intern())) {
                    if (d.k.a.d.a.e.a.a()) {
                        d.k.a.d.a.e.a.a(f5761a, m4879("㢵櫁奟ﾚ㢎櫒奙ﾛ㣇櫆奎ﾐ㢆櫀奟ﾞ㢔櫐夜ﾖ㢉櫐奙ﾑ㢓檄奚ﾐ㢕檄奝ﾑ㢃櫖奓ﾖ㢃檊奕ﾑ㢓櫁奒ﾋ㣉櫅奟ﾋ㢎櫋奒\uffd1㢪櫡奸ﾶ㢦櫻奱ﾰ㢲櫪奨ﾺ㢣").intern());
                    }
                    a(context, action);
                } else if (action.equals(m4879("㢆櫊奘ﾍ㢈櫍奘\uffd1㢎櫊奈ﾚ㢉櫐夒ﾞ㢄櫐奕ﾐ㢉檊奬ﾾ㢤櫯好ﾸ㢢櫻好ﾻ㢣櫡奸").intern()) || action.equals(m4879("㢆櫊奘ﾍ㢈櫍奘\uffd1㢎櫊奈ﾚ㢉櫐夒ﾞ㢄櫐奕ﾐ㢉檊奬ﾾ㢤櫯好ﾸ㢢櫻奮ﾺ㢷櫨好ﾼ㢢櫠").intern())) {
                    b.l().execute(new a(intent, context));
                }
            }
        }
    }
}
