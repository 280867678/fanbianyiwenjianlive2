package com.yanzhenjie.permission.n.i;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import com.pgl.sys.ces.out.ISdkLite;
import com.yanzhenjie.permission.p.d;

/* compiled from: SettingPage.java */
/* loaded from: classes.dex */
public class b {

    /* renamed from: b  reason: collision with root package name */
    private static final String f6211b = Build.MANUFACTURER.toLowerCase();

    /* renamed from: a  reason: collision with root package name */
    private d f6212a;

    public b(d dVar) {
        this.f6212a = dVar;
    }

    private static Intent b(Context context) {
        Intent intent = new Intent();
        intent.setClassName(m5570("躩\ueb34ޚ\uffd1躢\ueb2eޖﾈ躯\ueb32ߙﾌ躳\ueb28ރﾚ躧\ueb36ޖﾑ身\ueb3cޒﾍ").intern(), m5570("躩\ueb34ޚ\uffd1躢\ueb2eޖﾈ躯\ueb32ߙﾏ躯\ueb29ޚﾖ躹\ueb28ޞﾐ躤\ueb36ޖﾑ身\ueb3cޒﾍ軤\ueb2eޞ\uffd1躇\ueb3aޞﾑ躋\ueb38ރﾖ躼\ueb32ރﾆ").intern());
        return a(context, intent) ? intent : a(context);
    }

    private static Intent c(Context context) {
        Intent intent = new Intent(m5570("躩\ueb34ޚ\uffd1躧\ueb3eޞﾅ躿\ueb75ބﾞ躬\ueb3eߙﾌ躯\ueb38ނﾍ躣\ueb2fގ\uffd1躙\ueb13\u07b8ﾨ躕\ueb1aާﾯ躙\ueb1e\u07b4").intern());
        intent.putExtra(m5570("躺\ueb3aޔﾔ身\ueb3cޒﾱ身\ueb36ޒ").intern(), context.getPackageName());
        intent.setClassName(m5570("躩\ueb34ޚ\uffd1躧\ueb3eޞﾅ躿\ueb75ބﾞ躬\ueb3e").intern(), m5570("躩\ueb34ޚ\uffd1躧\ueb3eޞﾅ躿\ueb75ބﾞ躬\ueb3eߙﾌ躯\ueb38ނﾍ躣\ueb2fގ\uffd1躋\ueb2bއﾬ躯\ueb38\u07b6ﾜ躾\ueb32ށﾖ躾\ueb22").intern());
        return a(context, intent) ? intent : a(context);
    }

    private static Intent d(Context context) {
        Intent intent = new Intent();
        intent.putExtra(m5570("躺\ueb3aޔﾔ身\ueb3cޒﾱ身\ueb36ޒ").intern(), context.getPackageName());
        intent.setClassName(m5570("躩\ueb34ޚ\uffd1躩\ueb34ޛﾐ躸\ueb75ބﾞ躬\ueb3eޔﾚ躤\ueb2fޒﾍ").intern(), m5570("躩\ueb34ޚ\uffd1躩\ueb34ޛﾐ躸\ueb75ބﾞ躬\ueb3eޔﾚ躤\ueb2fޒﾍ軤\ueb2bޒﾍ躧\ueb32ބﾌ躣\ueb34ޙ\uffd1躚\ueb3eޅﾒ躣\ueb28ބﾖ躥\ueb35\u07baﾞ躤\ueb3aސﾚ躸\ueb1aޔﾋ躣\ueb2dޞﾋ躳").intern());
        if (a(context, intent)) {
            return intent;
        }
        intent.setClassName(m5570("躩\ueb34ޚ\uffd1躥\ueb2bއﾐ軤\ueb28ޖﾙ躯").intern(), m5570("躩\ueb34ޚ\uffd1躥\ueb2bއﾐ軤\ueb28ޖﾙ躯\ueb75އﾚ躸\ueb36ޞﾌ躹\ueb32ޘﾑ軤\ueb0bޒﾍ躧\ueb32ބﾌ躣\ueb34ޙﾾ躺\ueb2b\u07bbﾖ躹\ueb2f\u07b6ﾜ躾\ueb32ށﾖ躾\ueb22").intern());
        return a(context, intent) ? intent : a(context);
    }

    private static Intent e(Context context) {
        Intent intent = new Intent();
        intent.putExtra(m5570("躺\ueb3aޔﾔ身\ueb3cޒﾑ身\ueb36ޒ").intern(), context.getPackageName());
        intent.setClassName(m5570("躩\ueb34ޚ\uffd1躼\ueb32ށﾐ軤\ueb2bޒﾍ躧\ueb32ބﾌ躣\ueb34ޙﾒ身\ueb35ޖﾘ躯\ueb29").intern(), m5570("躩\ueb34ޚ\uffd1躼\ueb32ށﾐ軤\ueb2bޒﾍ躧\ueb32ބﾌ躣\ueb34ޙﾒ身\ueb35ޖﾘ躯\ueb29ߙﾞ躩\ueb2fޞﾉ躣\ueb2fގ\uffd1躙\ueb34ޑﾋ躚\ueb3eޅﾒ躣\ueb28ބﾖ躥\ueb35\u07b3ﾚ躾\ueb3aޞﾓ躋\ueb38ރﾖ躼\ueb32ރﾆ").intern());
        if (a(context, intent)) {
            return intent;
        }
        intent.setClassName(m5570("躩\ueb34ޚ\uffd1躣\ueb2aޘﾐ軤\ueb28ޒﾜ躿\ueb29ޒ").intern(), m5570("躩\ueb34ޚ\uffd1躣\ueb2aޘﾐ軤\ueb28ޒﾜ躿\ueb29ޒ\uffd1躹\ueb3aޑﾚ躭\ueb2eޖﾍ躮\ueb75ޤﾐ躬\ueb2fާﾚ躸\ueb36ޞﾌ躹\ueb32ޘﾑ躎\ueb3eރﾞ躣\ueb37\u07b6ﾜ躾\ueb32ށﾖ躾\ueb22").intern());
        return a(context, intent) ? intent : a(context);
    }

    private static Intent f(Context context) {
        Intent intent = new Intent(m5570("躧\ueb32ނﾖ軤\ueb32ޙﾋ躯\ueb35ރ\uffd1身\ueb38ރﾖ躥\ueb35ߙﾾ躚\ueb0bިﾯ躏\ueb09\u07baﾠ躏\ueb1f\u07beﾫ躅\ueb09").intern());
        intent.putExtra(m5570("躯\ueb23ރﾍ身\ueb04އﾔ躭\ueb35ޖﾒ躯").intern(), context.getPackageName());
        if (a(context, intent)) {
            return intent;
        }
        String intern = m5570("躩\ueb34ޚ\uffd1躧\ueb32ނﾖ軤\ueb28ޒﾜ躿\ueb29ޞﾋ躳\ueb38ޒﾑ躾\ueb3eޅ").intern();
        intent.setClassName(intern, m5570("躩\ueb34ޚ\uffd1躧\ueb32ނﾖ軤\ueb2bޒﾍ躧\ueb38ޒﾑ躾\ueb3eޅ\uffd1躺\ueb3eޅﾒ躣\ueb28ބﾖ躥\ueb35ބ\uffd1躋\ueb2bއﾯ躯\ueb29ޚﾖ躹\ueb28ޞﾐ躤\ueb28\u07b2ﾛ躣\ueb2fޘﾍ躋\ueb38ރﾖ躼\ueb32ރﾆ").intern());
        if (a(context, intent)) {
            return intent;
        }
        intent.setClassName(intern, m5570("躩\ueb34ޚ\uffd1躧\ueb32ނﾖ軤\ueb2bޒﾍ躧\ueb38ޒﾑ躾\ueb3eޅ\uffd1躺\ueb3eޅﾒ躣\ueb28ބﾖ躥\ueb35ބ\uffd1躚\ueb3eޅﾒ躣\ueb28ބﾖ躥\ueb35ބﾺ躮\ueb32ރﾐ躸\ueb1aޔﾋ躣\ueb2dޞﾋ躳").intern());
        return a(context, intent) ? intent : a(context);
    }

    /* renamed from: ًٍٍٍَُُِِّّّّّْْٟٟٜٜٟٜٜٖٓٞٝٝٗٚٛٛٙٗٝ٘ٓٙٝٞ  reason: not valid java name and contains not printable characters */
    private static String m5570(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 36554));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 60251));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 2039));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًٌٌٍٍٍََُُُِِِّْٖٟٕٕٟٜٜٜٜٖٖ٘ٔٛٚٙٛٚٞ٘ٗٚ  reason: not valid java name and contains not printable characters */
    private static int m5571(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-694220091);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public void a(int i2) {
        Intent intent;
        if (f6211b.contains(m5570("躢\ueb2eޖﾈ躯\ueb32").intern())) {
            intent = b(this.f6212a.f());
        } else if (f6211b.contains(m5570("躲\ueb32ޖﾐ躧\ueb32").intern())) {
            intent = f(this.f6212a.f());
        } else if (f6211b.contains(m5570("躥\ueb2bއﾐ").intern())) {
            intent = d(this.f6212a.f());
        } else if (f6211b.contains(m5570("躼\ueb32ށﾐ").intern())) {
            intent = e(this.f6212a.f());
        } else if (f6211b.contains(m5570("躧\ueb3eޞﾅ躿").intern())) {
            intent = c(this.f6212a.f());
        } else {
            intent = a(this.f6212a.f());
        }
        try {
            this.f6212a.a(intent, i2);
        } catch (Exception unused) {
            this.f6212a.a(a(this.f6212a.f()), i2);
        }
    }

    private static Intent a(Context context) {
        Intent intent = new Intent(m5570("身\ueb35ޓﾍ躥\ueb32ޓ\uffd1躹\ueb3eރﾋ躣\ueb35ސﾌ軤\ueb1aާﾯ躆\ueb12\u07b4ﾾ躞\ueb12\u07b8ﾱ躕\ueb1f\u07b2ﾫ躋\ueb12\u07bbﾬ躕\ueb08\u07b2ﾫ躞\ueb12\u07b9ﾸ躙").intern());
        intent.setData(Uri.fromParts(m5570("躺\ueb3aޔﾔ身\ueb3cޒ").intern(), context.getPackageName(), null));
        return intent;
    }

    private static boolean a(Context context, Intent intent) {
        return context.getPackageManager().queryIntentActivities(intent, d.b.a.q.p.z.b.STANDARD_BUFFER_SIZE_BYTES).size() > 0;
    }
}
