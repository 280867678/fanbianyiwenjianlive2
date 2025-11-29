package com.yanzhenjie.permission.m.g;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import com.pgl.sys.ces.out.ISdkLite;
import com.yanzhenjie.permission.p.d;

/* compiled from: MSettingPage.java */
/* loaded from: classes.dex */
public class b {

    /* renamed from: b  reason: collision with root package name */
    private static final String f6188b = Build.MANUFACTURER.toLowerCase();

    /* renamed from: a  reason: collision with root package name */
    private d f6189a;

    public b(d dVar) {
        this.f6189a = dVar;
    }

    private static Intent b(Context context) {
        Intent intent = new Intent(m5541("笹ᦛ땮ﾍ笷ᦜ땮\uffd1笫ᦐ땾ﾋ笱ᦛ땭ﾌ筶ᦔ땩ﾋ笱ᦚ땤\uffd1笕ᦴ땄ﾾ笟ᦰ땕ﾰ笎ᦰ땘ﾳ笙\u19ac땕ﾯ笝ᦧ땇ﾶ笋ᦦ땃ﾰ笖").intern());
        intent.setData(Uri.fromParts(m5541("笨ᦔ땩ﾔ笹ᦒ땯").intern(), context.getPackageName(), null));
        return a(context, intent) ? intent : a(context);
    }

    private static Intent c(Context context) {
        Intent intent = new Intent(m5541("笻ᦚ땧\uffd1笵ᦐ땣ﾅ笭\u19db땹ﾞ笾ᦐ딤ﾌ笽ᦖ땿ﾍ笱ᦁ땳\uffd1笋ᦽ땅ﾨ笇ᦴ땚ﾯ笋ᦰ땉").intern());
        intent.putExtra(m5541("笨ᦔ땩ﾔ笹ᦒ땯ﾱ笹ᦘ땯").intern(), context.getPackageName());
        intent.setClassName(m5541("笻ᦚ땧\uffd1笵ᦐ땣ﾅ笭\u19db땹ﾞ笾ᦐ").intern(), m5541("笻ᦚ땧\uffd1笵ᦐ땣ﾅ笭\u19db땹ﾞ笾ᦐ딤ﾌ笽ᦖ땿ﾍ笱ᦁ땳\uffd1笙ᦅ땺ﾬ笽ᦖ땋ﾜ第ᦜ땼ﾖ第ᦌ").intern());
        return a(context, intent) ? intent : b(context);
    }

    /* renamed from: ًًٌٍُُِِّّٖٕٕٕٕٖٜٟٚٗٗ٘ٔٗٚٔٓٚٓٙٔٗٓٙٝٔٗٓٗٚ  reason: not valid java name and contains not printable characters */
    private static int m5540(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1901821974;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٌٌََََُِِّّّْٟٕٟٖٟٟٖٖٟٖٝٝٛ٘ٔ٘ٞٗٓٛٝٝٓٝٞ  reason: not valid java name and contains not printable characters */
    private static String m5541(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 31576));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 6645));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 46346));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public void a(int i2) {
        Intent intent;
        if (f6188b.contains(m5541("笵ᦐ땣ﾅ笭").intern())) {
            intent = c(this.f6189a.f());
        } else {
            intent = b(this.f6189a.f());
        }
        try {
            this.f6189a.a(intent, i2);
        } catch (Exception unused) {
            this.f6189a.a(a(this.f6189a.f()), i2);
        }
    }

    private static Intent a(Context context) {
        Intent intent = new Intent(m5541("笹ᦛ땮ﾍ笷ᦜ땮\uffd1笫ᦐ땾ﾋ笱ᦛ땭ﾌ筶ᦴ땚ﾯ笔ᦼ땉ﾾ笌ᦼ땅ﾱ笇ᦱ땏ﾫ笙ᦼ땆ﾬ笇ᦦ땏ﾫ笌ᦼ땄ﾸ笋").intern());
        intent.setData(Uri.fromParts(m5541("笨ᦔ땩ﾔ笹ᦒ땯").intern(), context.getPackageName(), null));
        return intent;
    }

    private static boolean a(Context context, Intent intent) {
        return context.getPackageManager().queryIntentActivities(intent, d.b.a.q.p.z.b.STANDARD_BUFFER_SIZE_BYTES).size() > 0;
    }
}
