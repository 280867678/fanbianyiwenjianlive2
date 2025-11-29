package com.yanzhenjie.permission.m.g;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import com.pgl.sys.ces.out.ISdkLite;
import com.yanzhenjie.permission.p.d;
import d.b.a.q.p.z.b;

/* compiled from: LSettingPage.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: b  reason: collision with root package name */
    private static final String f6186b = Build.MANUFACTURER.toLowerCase();

    /* renamed from: a  reason: collision with root package name */
    private d f6187a;

    public a(d dVar) {
        this.f6187a = dVar;
    }

    private Intent b(Context context) {
        Intent intent = new Intent();
        String intern = m5539("㈧ⶮᨬ\uffd1㈬ⶴᨠﾈ㈡ⶨᩯﾌ㈽ⶲᨵﾚ㈩ⶬᨠﾑ㈥ⶦᨤﾍ").intern();
        intent.setClassName(intern, m5539("㈧ⶮᨬ\uffd1㈬ⶴᨠﾈ㈡ⶨᩯﾏ㈡ⶳᨬﾖ㈷ⶲᨨﾐ㈪ⶬᨠﾑ㈥ⶦᨤﾍ㉪ⶴᨨ\uffd1㈉ⶠᨨﾑ㈅ⶢᨵﾖ㈲ⶨᨵﾆ").intern());
        if (a(context, intent)) {
            return intent;
        }
        intent.setClassName(intern, m5539("㈧ⶮᨬ\uffd1㈬ⶴᨠﾈ㈡ⶨᩯﾌ㈽ⶲᨵﾚ㈩ⶬᨠﾑ㈥ⶦᨤﾍ㉪ⶠᨥﾛ㈲ⶨᨤﾈ㈩ⶮᨯﾖ㈰ⶮᨳ\uffd1㈅ⶥᨥﾩ㈭ⶤᨶﾲ㈫\u2dafᨨﾋ㈫ⶳᨀﾜ㈰ⶨᨷﾖ㈰ⶸ").intern());
        if (a(context, intent)) {
            return intent;
        }
        intent.setClassName(intern, m5539("㈧ⶮᨬ\uffd1㈬ⶴᨠﾈ㈡ⶨᩯﾑ㈫ⶵᨨﾙ㈭ⶢᨠﾋ㈭ⶮᨯﾒ㈥\u2dafᨠﾘ㈡ⶳᩯﾊ㈭ⷯᨏﾐ㈰ⶨᨧﾖ㈧ⶠᨵﾖ㈫\u2dafᨌﾞ㈪ⶠᨦﾒ㈡\u2dafᨵﾾ㈧ⶵᨨﾉ㈭ⶵᨸ").intern());
        return a(context, intent) ? intent : a(context);
    }

    private Intent c(Context context) {
        Intent intent = new Intent(m5539("㈧ⶮᨬ\uffd1㈩ⶤᨨﾅ㈱ⷯᨲﾞ㈢ⶤᩯﾌ㈡ⶢᨴﾍ㈭ⶵᨸ\uffd1㈗ⶉᨎﾨ㈛ⶀᨑﾯ㈗ⶄᨂ").intern());
        intent.putExtra(m5539("㈴ⶠᨢﾔ㈥ⶦᨤﾱ㈥ⶬᨤ").intern(), context.getPackageName());
        intent.setComponent(new ComponentName(m5539("㈧ⶮᨬ\uffd1㈩ⶤᨨﾅ㈱ⷯᨲﾞ㈢ⶤ").intern(), m5539("㈧ⶮᨬ\uffd1㈩ⶤᨨﾅ㈱ⷯᨲﾞ㈢ⶤᩯﾌ㈡ⶢᨴﾍ㈭ⶵᨸ\uffd1㈅ⶱᨱﾬ㈡ⶢᨀﾜ㈰ⶨᨷﾖ㈰ⶸ").intern()));
        return a(context, intent) ? intent : a(context);
    }

    private Intent d(Context context) {
        Intent intent = new Intent();
        intent.putExtra(m5539("㈴ⶠᨢﾔ㈥ⶦᨤﾱ㈥ⶬᨤ").intern(), context.getPackageName());
        intent.setClassName(m5539("㈧ⶮᨬ\uffd1㈧ⶮᨭﾐ㈶ⷯᨲﾞ㈢ⶤᨢﾚ㈪ⶵᨤﾍ").intern(), m5539("㈧ⶮᨬ\uffd1㈧ⶮᨭﾐ㈶ⷯᨲﾞ㈢ⶤᨢﾚ㈪ⶵᨤﾍ㉪ⶱᨤﾍ㈩ⶨᨲﾌ㈭ⶮᨯ\uffd1㈢ⶭᨮﾞ㈰ⶶᨨﾑ㈠ⶮᨶ\uffd1㈂ⶭᨮﾞ㈰ⶖᨨﾑ㈠ⶮᨶﾳ㈭ⶲᨵﾾ㈧ⶵᨨﾉ㈭ⶵᨸ").intern());
        if (a(context, intent)) {
            return intent;
        }
        intent.setClassName(m5539("㈧ⶮᨬ\uffd1㈧ⶮᨭﾐ㈶ⶮᨲ\uffd1㈷ⶠᨧﾚ㈧ⶤᨯﾋ㈡ⶳ").intern(), m5539("㈧ⶮᨬ\uffd1㈧ⶮᨭﾐ㈶ⶮᨲ\uffd1㈷ⶠᨧﾚ㈧ⶤᨯﾋ㈡ⶳᩯﾌ㈽ⶲᨧﾓ㈫ⶠᨵﾈ㈭\u2dafᨥﾐ㈳ⷯᨇﾓ㈫ⶠᨵﾨ㈭\u2dafᨥﾐ㈳ⶍᨨﾌ㈰ⶀᨢﾋ㈭\u2db7ᨨﾋ㈽").intern());
        if (a(context, intent)) {
            return intent;
        }
        intent.setClassName(m5539("㈧ⶮᨬ\uffd1㈫ⶱᨱﾐ㉪ⶲᨠﾙ㈡").intern(), m5539("㈧ⶮᨬ\uffd1㈫ⶱᨱﾐ㉪ⶲᨠﾙ㈡ⷯᨱﾚ㈶ⶬᨨﾌ㈷ⶨᨮﾑ㉪ⶑᨤﾍ㈩ⶨᨲﾌ㈭ⶮᨯﾾ㈴ⶱᨍﾖ㈷ⶵᨀﾜ㈰ⶨᨷﾖ㈰ⶸ").intern());
        return a(context, intent) ? intent : a(context);
    }

    private Intent e(Context context) {
        Intent intent = new Intent();
        String intern = m5539("㈧ⶮᨬ\uffd1㈭ⶰᨮﾐ㉪ⶲᨤﾜ㈱ⶳᨤ").intern();
        intent.setClassName(intern, m5539("㈧ⶮᨬ\uffd1㈭ⶰᨮﾐ㉪ⶲᨤﾜ㈱ⶳᨤ\uffd1㈱ⶨᩯﾏ㈬ⶮᨯﾚ㈫ⶱᨵﾖ㈩ⶨᨻﾚ㉪ⶇᨭﾐ㈥ⶵᨖﾖ㈪ⶥᨮﾈ㈉ⶠᨯﾞ㈣ⶤᨳ").intern());
        intent.putExtra(m5539("㈴ⶠᨢﾔ㈥ⶦᨤﾑ㈥ⶬᨤ").intern(), context.getPackageName());
        if (a(context, intent)) {
            return intent;
        }
        intent.setClassName(intern, m5539("㈧ⶮᨬ\uffd1㈭ⶰᨮﾐ㉪ⶲᨤﾜ㈱ⶳᨤ\uffd1㈷ⶠᨧﾚ㈣ⶴᨠﾍ㈠ⷯᨒﾐ㈢ⶵᨑﾚ㈶ⶬᨨﾌ㈷ⶨᨮﾑ㈀ⶤᨵﾞ㈭ⶭᨀﾜ㈰ⶨᨷﾖ㈰ⶸ").intern());
        return a(context, intent) ? intent : a(context);
    }

    private Intent f(Context context) {
        Intent intent = new Intent(m5539("㈩ⶨᨴﾖ㉪ⶨᨯﾋ㈡\u2dafᨵ\uffd1㈥ⶢᨵﾖ㈫\u2dafᩯﾾ㈔ⶑ᨞ﾯ㈁ⶓᨌﾠ㈁ⶅᨈﾫ㈋ⶓ").intern());
        intent.putExtra(m5539("㈡ⶹᨵﾍ㈥\u2d9eᨱﾔ㈣\u2dafᨠﾒ㈡").intern(), context.getPackageName());
        if (a(context, intent)) {
            return intent;
        }
        intent.setClassName(m5539("㈧ⶮᨬ\uffd1㈩ⶨᨴﾖ㉪ⶲᨤﾜ㈱ⶳᨨﾋ㈽ⶢᨤﾑ㈰ⶤᨳ").intern(), m5539("㈧ⶮᨬ\uffd1㈩ⶨᨴﾖ㉪ⶱᨤﾍ㈩ⶢᨤﾑ㈰ⶤᨳ\uffd1㈴ⶤᨳﾒ㈭ⶲᨲﾖ㈫\u2dafᨲ\uffd1㈅ⶱᨱﾯ㈡ⶳᨬﾖ㈷ⶲᨨﾐ㈪ⶲᨄﾛ㈭ⶵᨮﾍ㈅ⶢᨵﾖ㈲ⶨᨵﾆ").intern());
        return a(context, intent) ? intent : a(context);
    }

    /* renamed from: ًٍٍَََُُُِِّّْْْٟٖٕٜٖٜٜٖٜٚٞٞٛ٘ٝٓٝ٘٘ٚٞٔٓ٘  reason: not valid java name and contains not printable characters */
    private static int m5538(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-701197220);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٌٍٍََََُُِِّْْْٟٜٖٜٟٕٖٟٖٜٟٜٖٜٖٙٝٓٛٞٛٝ  reason: not valid java name and contains not printable characters */
    private static String m5539(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 12868));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 11713));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 6721));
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
        if (f6186b.contains(m5539("㈬ⶴᨠﾈ㈡ⶨ").intern())) {
            intent = b(this.f6187a.f());
        } else if (f6186b.contains(m5539("㈼ⶨᨠﾐ㈩ⶨ").intern())) {
            intent = f(this.f6187a.f());
        } else if (f6186b.contains(m5539("㈫ⶱᨱﾐ").intern())) {
            intent = d(this.f6187a.f());
        } else if (f6186b.contains(m5539("㈲ⶨᨷﾐ").intern())) {
            intent = e(this.f6187a.f());
        } else if (f6186b.contains(m5539("㈩ⶤᨨﾅ㈱").intern())) {
            intent = c(this.f6187a.f());
        } else {
            intent = a(this.f6187a.f());
        }
        try {
            this.f6187a.a(intent, i2);
        } catch (Exception unused) {
            this.f6187a.a(a(this.f6187a.f()), i2);
        }
    }

    private static Intent a(Context context) {
        Intent intent = new Intent(m5539("㈥\u2dafᨥﾍ㈫ⶨᨥ\uffd1㈷ⶤᨵﾋ㈭\u2dafᨦﾌ㉪ⶀᨑﾯ㈈ⶈᨂﾾ㈐ⶈᨎﾱ㈛ⶅᨄﾫ㈅ⶈᨍﾬ㈛ⶒᨄﾫ㈐ⶈᨏﾸ㈗").intern());
        intent.setData(Uri.fromParts(m5539("㈴ⶠᨢﾔ㈥ⶦᨤ").intern(), context.getPackageName(), null));
        return intent;
    }

    private static boolean a(Context context, Intent intent) {
        return context.getPackageManager().queryIntentActivities(intent, b.STANDARD_BUFFER_SIZE_BYTES).size() > 0;
    }
}
