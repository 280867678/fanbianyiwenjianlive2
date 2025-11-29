package com.ss.android.socialbase.appdownloader.view;

import android.app.Fragment;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.pgl.sys.ces.out.ISdkLite;
import com.ss.android.socialbase.appdownloader.j;
import com.ss.android.socialbase.downloader.downloader.b;
import com.stub.StubApp;

/* compiled from: NotificationPermissionRequestFragment.java */
/* loaded from: classes.dex */
public class a extends Fragment {
    public static Intent d() {
        return new Intent(m4973("娭賱丯ﾍ娣賶丯\uffd1娿賺丿ﾋ娥賱丬ﾌ婢賞丛ﾯ娀賖丈ﾾ娘賖丄ﾱ娓賌与ﾫ娘賖丅ﾸ娟").intern());
    }

    private Context e() {
        Context y = b.y();
        return (y != null || getActivity() == null || getActivity().isFinishing()) ? y : StubApp.getOrigApplicationContext(getActivity().getApplicationContext());
    }

    private Intent f() {
        Context e2 = e();
        if (e2 == null) {
            return null;
        }
        Intent intent = new Intent(m4973("娭賱丯ﾍ娣賶丯\uffd1娿賺丿ﾋ娥賱丬ﾌ婢賞丛ﾯ娓賑丄ﾫ娅賙丂ﾼ娍賋丂ﾰ娂賀丘ﾺ娘賋丂ﾱ娋賌").intern());
        String packageName = e2.getPackageName();
        intent.putExtra(m4973("娼賾丨ﾔ娭賸丮").intern(), packageName);
        intent.putExtra(m4973("娭賱丯ﾍ娣賶丯\uffd1娼賭两ﾉ娥賻丮ﾍ婢賺丳ﾋ娾賾乥ﾾ娜賏且ﾯ娍賜一ﾾ娋賚").intern(), packageName);
        intent.putExtra(m4973("娭賯主ﾠ娼賾丨ﾔ娭賸丮").intern(), packageName);
        int i2 = e2.getApplicationInfo().uid;
        intent.putExtra(m4973("娹賶丯").intern(), i2);
        intent.putExtra(m4973("娭賯主ﾠ娹賶丯").intern(), i2);
        return intent;
    }

    /* renamed from: ًٌٌٌٌٍٍٍَِّّْٖٜٟٖٖٕٟٕٖٗٞٛٝٛٗٙٛٝٓٝٚٙٔٛٚٞٚ  reason: not valid java name and contains not printable characters */
    private static int m4972(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 236408737;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٌٌٍٍََََََُّّْٜٖٟٟٕٖٞ٘ٚٞٗٚٛٓٗٓٔٞٝٛٝٛ٘  reason: not valid java name and contains not printable characters */
    private static String m4973(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 23116));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 35999));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 20043));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public void a() {
        try {
            try {
                try {
                    startActivityForResult(f(), 1000);
                } catch (Throwable unused) {
                    startActivityForResult(c(), 1000);
                }
            } catch (Throwable unused2) {
                startActivityForResult(d(), 1000);
            }
        } catch (Throwable unused3) {
            startActivityForResult(b(), 1000);
        }
    }

    public Intent b() {
        Context e2 = e();
        if (e2 == null) {
            return null;
        }
        String packageName = e2.getPackageName();
        if (!TextUtils.isEmpty(Build.MANUFACTURER)) {
            String lowerCase = Build.MANUFACTURER.toLowerCase();
            boolean contains = lowerCase.contains(m4973("娣賯主ﾐ").intern());
            String intern = m4973("娼賾丨ﾔ娭賸丮ﾱ娭賲丮").intern();
            if (contains) {
                Intent intent = new Intent();
                intent.putExtra(intern, packageName);
                intent.setComponent(new ComponentName(m4973("娯賰並\uffd1娯賰丧ﾐ娾貱丸ﾞ娪賺丨ﾚ娢賫丮ﾍ").intern(), m4973("娯賰並\uffd1娯賰丧ﾐ娾貱丸ﾞ娪賺丨ﾚ娢賫丮ﾍ婢賯丮ﾍ娡賶丸ﾌ娥賰严\uffd1娜賺丹ﾒ娥賬丸ﾖ娣賱丆ﾞ娢賾丬ﾚ娾賞丨ﾋ娥賩丢ﾋ娵").intern()));
                return intent;
            } else if (lowerCase.contains(m4973("娺賶丽ﾐ").intern())) {
                Intent intent2 = new Intent();
                intent2.putExtra(m4973("娼賾丨ﾔ娭賸丮ﾑ娭賲丮").intern(), packageName);
                if (Build.VERSION.SDK_INT >= 25) {
                    intent2.setComponent(new ComponentName(m4973("娯賰並\uffd1娺賶丽ﾐ婢賯丮ﾍ娡賶丸ﾌ娥賰严ﾒ娭賱个ﾘ娩賭").intern(), m4973("娯賰並\uffd1娺賶丽ﾐ婢賯丮ﾍ娡賶丸ﾌ娥賰严ﾒ娭賱个ﾘ娩賭乥ﾞ娯賫丢ﾉ娥賫串\uffd1娟賰中ﾋ娜賺丹ﾒ娥賬丸ﾖ娣賱丏ﾚ娸賾丢ﾓ娍購丿ﾖ娺賶丿ﾆ").intern()));
                } else {
                    intent2.setComponent(new ComponentName(m4973("娯賰並\uffd1娥賮两ﾐ婢賬丮ﾜ娹賭丮").intern(), m4973("娯賰並\uffd1娥賮两ﾐ婢賬丮ﾜ娹賭丮\uffd1娿賾中ﾚ娫質个ﾍ娨貱丘ﾐ娪賫丛ﾚ娾賲丢ﾌ娿賶两ﾑ娈賺丿ﾞ娥賳上ﾜ娸賶丽ﾖ娸賦").intern()));
                }
                return intent2;
            } else if (lowerCase.contains(m4973("娡賺丢ﾅ娹").intern()) && Build.VERSION.SDK_INT < 25) {
                Intent intent3 = new Intent(m4973("娯賰並\uffd1娡賺丢ﾅ娹貱丸ﾞ娪賺乥ﾌ娩購举ﾍ娥賫串\uffd1娟賗丄ﾨ娓賞丛ﾯ娟賚丈").intern());
                intent3.putExtra(intern, packageName);
                intent3.setComponent(new ComponentName(m4973("娯賰並\uffd1娡賺丢ﾅ娹貱丸ﾞ娪賺").intern(), m4973("娯賰並\uffd1娡賺丢ﾅ娹貱丸ﾞ娪賺乥ﾌ娩購举ﾍ娥賫串\uffd1娍賯主ﾬ娩購上ﾜ娸賶丽ﾖ娸賦").intern()));
                return intent3;
            }
        }
        return new Intent(m4973("娭賱丯ﾍ娣賶丯\uffd1娿賺丿ﾋ娥賱丬ﾌ婢賞丛ﾯ娀賖丈ﾾ娘賖丄ﾱ娓賛与ﾫ娍賖万ﾬ娓賌与ﾫ娘賖丅ﾸ娟").intern(), Uri.parse(m4973("娼賾丨ﾔ娭賸丮ￅ").intern() + e2.getPackageName()));
    }

    public Intent c() {
        Context e2 = e();
        if (e2 == null) {
            return null;
        }
        return new Intent(m4973("娭賱丯ﾍ娣賶丯\uffd1娿賺丿ﾋ娥賱丬ﾌ婢賞丛ﾯ娀賖丈ﾾ娘賖丄ﾱ娓賛与ﾫ娍賖万ﾬ娓賌与ﾫ娘賖丅ﾸ娟").intern(), Uri.parse(m4973("娼賾丨ﾔ娭賸丮ￅ").intern() + e2.getPackageName()));
    }

    @Override // android.app.Fragment
    public void onActivityResult(int i2, int i3, Intent intent) {
        super.onActivityResult(i2, i3, intent);
        if (j.a()) {
            j.a(true);
        } else {
            j.a(false);
        }
    }
}
