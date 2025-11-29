package com.duoduo.util;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import android.provider.Settings;
import com.duoduo.data.model.r;
import com.duoduo.util.w0.b;
import com.pgl.sys.ces.out.ISdkLite;
import d.e.c.c;
import java.io.File;
import java.io.IOException;

/* compiled from: RingtoneUtils.java */
/* loaded from: classes.dex */
public class e0 {
    public static boolean is_restorable;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RingtoneUtils.java */
    /* loaded from: classes.dex */
    public static class a implements b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Context f4809a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f4810b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ r f4811c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ int f4812d;

        a(Context context, String str, r rVar, int i2) {
            this.f4809a = context;
            this.f4810b = str;
            this.f4811c = rVar;
            this.f4812d = i2;
        }

        /* renamed from: ًًٌٌٍٍَُُُِِِِّْْْْٕٖٜٟٜٖٜٜٔٛٙٓٛٞٓٓٚٔٞٗٙ  reason: not valid java name and contains not printable characters */
        private static int m3927(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1600419842;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٌٌٌٌٍَََُِِّّْٟٟٕٜٜٖٖٖٖٕٙٚٗٙٝٙٝٚٛٚٗٚٗٙ  reason: not valid java name and contains not printable characters */
        private static String m3928(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 60213));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 9632));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 29160));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // com.duoduo.util.w0.b
        public void a(IOException iOException) {
            n0.a(k0.b(m3927(2098004783)));
        }

        @Override // com.duoduo.util.w0.b
        public void a(File file) {
            e0.b(this.f4809a, this.f4810b, this.f4811c, file.length(), this.f4812d);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int b(Context context, String str, r rVar, long j2, int i2) {
        String str2 = i.a(6) + p.j(str);
        if (!p.b(str, str2)) {
            n0.b(k0.b(m3925(-409495147)));
        }
        String h2 = p.h(str);
        if (m3926("倍╻Ⴜ").intern().equals(h2)) {
            h2 = m3926("倈╻Ⴋ").intern();
        }
        boolean a2 = a(context, h2, str2, rVar.f3688b, j2, rVar.f3689c, i2);
        is_restorable = true;
        a(i2, a2);
        return a2 ? 0 : -1;
    }

    /* renamed from: ًٌٍٍٍَُِِّّْْٕٖٟٖٕٟٜٜٛٚٞٞٝٞٙٚ٘ٙٔٝٓٓٞٙٞٚٞ  reason: not valid java name and contains not printable characters */
    private static int m3925(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1781458280);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٌٍََُِِِّٜٖٖٕٜٖٟٖٟٝٙٙٞٞٚٚٛٛٛٞٛٝٔٛٛٔٓٙ  reason: not valid java name and contains not printable characters */
    private static String m3926(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 20585));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 9498));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 4296));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public static int a(Context context, r rVar, int i2) {
        String a2 = a(rVar);
        if (k0.e(a2)) {
            n0.a(k0.b(m3925(-409494830)));
            return -1;
        } else if (p.p(a2)) {
            return b(context, a2, rVar, rVar.f3696j, i2);
        } else {
            a(context, a2, rVar, i2);
            return 0;
        }
    }

    public static void a(Activity activity, r rVar, int i2) {
        if (Build.VERSION.SDK_INT < 23 || Settings.System.canWrite(activity)) {
            a((Context) activity, rVar, i2);
            return;
        }
        try {
            Intent intent = new Intent(m3926("倈╴Ⴌﾍ倆╳Ⴌ\uffd1倚╿Ⴜﾋ倀╴Ⴏﾌ假╻Ⴋﾋ倀╵Ⴆ\uffd1値╛ႆﾾ倮╟႗ﾨ倻╓ႜﾺ倶╉ႍﾫ倽╓ႆﾸ债").intern());
            intent.setData(Uri.parse(m3926("候╻Ⴋﾔ倈╽Ⴍￅ").intern() + activity.getPackageName()));
            intent.addFlags(268435456);
            activity.startActivity(intent);
        } catch (ActivityNotFoundException e2) {
            n0.a(m3926("㝅瞅逵棿\ud9e8䝉俈ꅫ╁Ԇ氳脠\udbd7婴フ颼옹").intern());
            e2.printStackTrace();
        }
    }

    private static String a() {
        String b2 = f0.b(m3926("倚╻Ⴞﾚ倶╾Ⴁﾍ").intern());
        if (k0.e(b2)) {
            b2 = i.a(2);
        }
        File file = new File(b2 + m3926("偆").intern());
        if (!file.exists()) {
            file.mkdirs();
        }
        return file.getAbsolutePath();
    }

    private static String a(r rVar) {
        return new File(new File(a()), String.format(m3926("偌╩ღﾛ倈╮").intern(), rVar.f3688b)).getAbsolutePath();
    }

    private static void a(Context context, String str, r rVar, int i2) {
        if (NetworkStateUtil.l()) {
            c.e().a(rVar);
            if (rVar.i() != null) {
                n0.a(rVar.f3688b + k0.b(m3925(-409494933)));
                q.a(rVar.i(), str, new a(context, str, rVar, i2));
                return;
            }
            return;
        }
        n0.a(k0.b(m3925(-409495114)));
    }

    private static boolean a(Context context, String str, String str2, String str3, long j2, String str4, int i2) {
        Uri uri;
        ContentValues contentValues = new ContentValues();
        contentValues.put(m3926("倄╳Ⴅﾚ倶╮Ⴑﾏ倌").intern(), m3926("倈╯Ⴌﾖ倆┵").intern() + str);
        contentValues.put(m3926("倶╾Ⴉﾋ倈").intern(), str2);
        contentValues.put(m3926("倝╳Ⴜﾓ倌").intern(), str3);
        contentValues.put(m3926("倶╩Ⴁﾅ倌").intern(), Long.valueOf(j2));
        contentValues.put(m3926("倈╨Ⴜﾖ倚╮").intern(), str4);
        contentValues.put(m3926("倀╩႗ﾒ倜╩Ⴁﾜ").intern(), (Boolean) true);
        String intern = m3926("倀╩႗ﾍ倀╴Ⴏﾋ倆╴Ⴍ").intern();
        if (i2 != 1) {
            String intern2 = m3926("倀╩႗ﾑ倆╮Ⴁﾙ倀╹Ⴉﾋ倀╵Ⴆ").intern();
            if (i2 != 2) {
                String intern3 = m3926("倀╩႗ﾞ倅╻Ⴚﾒ").intern();
                if (i2 == 4) {
                    contentValues.put(intern3, (Boolean) true);
                } else if (i2 == 7) {
                    contentValues.put(intern, (Boolean) true);
                    contentValues.put(intern2, (Boolean) true);
                    contentValues.put(intern3, (Boolean) true);
                }
            } else {
                contentValues.put(intern2, (Boolean) true);
            }
        } else {
            contentValues.put(intern, (Boolean) true);
        }
        Uri contentUriForPath = MediaStore.Audio.Media.getContentUriForPath(str2);
        if (contentUriForPath == null) {
            return false;
        }
        try {
            ContentResolver contentResolver = context.getContentResolver();
            Cursor query = contentResolver.query(contentUriForPath, null, m3926("倶╾Ⴉﾋ倈┧ჷ").intern(), new String[]{str2}, null);
            if (query == null || !query.moveToFirst() || query.getCount() <= 0) {
                uri = contentResolver.insert(contentUriForPath, contentValues);
            } else {
                String string = query.getString(0);
                contentResolver.update(contentUriForPath, contentValues, m3926("倶╾Ⴉﾋ倈┧ჷ").intern(), new String[]{str2});
                uri = ContentUris.withAppendedId(contentUriForPath, Long.valueOf(string).longValue());
            }
            if (query != null) {
                query.close();
            }
            if (uri == null) {
                return false;
            }
            RingtoneManager.setActualDefaultRingtoneUri(context, i2, uri);
            String intern4 = m3926("倛╳Ⴆﾘ倝╵Ⴆﾚ").intern();
            if (i2 != 1) {
                String intern5 = m3926("倇╵Ⴜﾖ倏╳Ⴋﾞ倝╳Ⴇﾑ倶╩Ⴇﾊ倇╾").intern();
                if (i2 != 2) {
                    String intern6 = m3926("倈╶Ⴉﾍ倄╅Ⴉﾓ倌╨Ⴜ").intern();
                    if (i2 == 4) {
                        Settings.System.putString(context.getContentResolver(), intern6, uri.toString());
                    } else if (i2 == 7) {
                        Settings.System.putString(context.getContentResolver(), intern4, uri.toString());
                        Settings.System.putString(context.getContentResolver(), intern6, uri.toString());
                        Settings.System.putString(context.getContentResolver(), intern5, uri.toString());
                    }
                } else {
                    Settings.System.putString(context.getContentResolver(), intern5, uri.toString());
                }
            } else {
                Settings.System.putString(context.getContentResolver(), intern4, uri.toString());
            }
            try {
                a(context, uri, str2);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean a(Context context, Uri uri, String str) {
        boolean equalsIgnoreCase = Build.BRAND.equalsIgnoreCase(m3926("倦╊႘ﾰ").intern());
        String intern = m3926("倛╳Ⴆﾘ倝╵Ⴆﾚ倶╩Ⴁﾒ偛").intern();
        String str2 = null;
        if (equalsIgnoreCase) {
            Settings.System.putString(context.getContentResolver(), intern, uri != null ? uri.toString() : null);
        }
        if (Build.BRAND.equalsIgnoreCase(m3926("借╳Ⴞﾐ").intern())) {
            Settings.System.putString(context.getContentResolver(), intern, uri != null ? uri.toString() : null);
        }
        boolean equalsIgnoreCase2 = Build.MANUFACTURER.equalsIgnoreCase(m3926("倡╏ႉﾨ倬╓").intern());
        String intern2 = m3926("倛╳Ⴆﾘ倝╵Ⴆﾚ偛").intern();
        if (equalsIgnoreCase2) {
            Settings.System.putString(context.getContentResolver(), intern2, uri != null ? uri.toString() : null);
            Settings.System.putString(context.getContentResolver(), m3926("倛╳Ⴆﾘ倝╵Ⴆﾚ偛╅Ⴘﾞ倝╲").intern(), str);
        }
        if (Build.BRAND.equalsIgnoreCase(m3926("倚╻Ⴅﾌ倜╴Ⴏ").intern())) {
            Settings.System.putString(context.getContentResolver(), m3926("倛╳Ⴆﾘ倝╵Ⴆﾚ倶┨").intern(), uri != null ? uri.toString() : null);
        }
        if (!Build.BRAND.equalsIgnoreCase(m3926("倽╙ႜ").intern())) {
            return false;
        }
        ContentResolver contentResolver = context.getContentResolver();
        if (uri != null) {
            str2 = uri.toString();
        }
        Settings.System.putString(contentResolver, intern2, str2);
        return false;
    }

    private static void a(int i2, boolean z) {
        if (!z) {
            return;
        }
        if (i2 == 1) {
            n0.a(k0.b(m3925(-409494827)));
        } else if (i2 == 2) {
            n0.a(k0.b(m3925(-409494829)));
        } else if (i2 == 4) {
            n0.a(k0.b(m3925(-409494831)));
        }
    }
}
