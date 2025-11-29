package com.duoduo.util;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import com.duoduo.dj.RootActivity;
import com.pgl.sys.ces.out.ISdkLite;
import com.stub.StubApp;

/* compiled from: ShortCutUtily.java */
/* loaded from: classes.dex */
public class g0 {
    private static void a(Activity activity) {
        Intent intent = new Intent(m3940("\ue962筎땇\uffd1\ue960筏땎ﾍ\ue96e筈땎\uffd1\ue96d筀땟ﾑ\ue962等땏ﾍ\ue92f筀땉ﾋ\ue968筎땄\uffd1\ue948筯땹ﾫ\ue940筭땦ﾠ\ue952筩땥ﾭ\ue955筢땿ﾫ").intern());
        intent.putExtra(m3940("\ue960筏땎ﾍ\ue96e筈땎\uffd1\ue968筏땞ﾚ\ue96f筕딄ﾚ\ue979筕땘ﾞ\ue92f筒땂ﾐ\ue973筕땉ﾊ\ue975笏땤ﾾ\ue94c筤").intern(), activity.getString(m3939(226324999)));
        intent.putExtra(m3940("\ue965答땚ﾓ\ue968筂땋ﾋ\ue964").intern(), false);
        Intent intent2 = new Intent(m3940("\ue960筏땎ﾍ\ue96e筈땎\uffd1\ue968筏땞ﾚ\ue96f筕딄ﾞ\ue962筕땃ﾐ\ue96f笏땧ﾾ\ue948筯").intern());
        intent2.setClassName(activity, activity.getClass().getName());
        intent.putExtra(m3940("\ue960筏땎ﾍ\ue96e筈땎\uffd1\ue968筏땞ﾚ\ue96f筕딄ﾚ\ue979筕땘ﾞ\ue92f筒땂ﾐ\ue973筕땉ﾊ\ue975笏땣ﾱ\ue955筤땤ﾫ").intern(), intent2);
        intent.putExtra(m3940("\ue960筏땎ﾍ\ue96e筈땎\uffd1\ue968筏땞ﾚ\ue96f筕딄ﾚ\ue979筕땘ﾞ\ue92f筒땂ﾐ\ue973筕땉ﾊ\ue975笏땣ﾼ\ue94e筯땵ﾭ\ue944筲땥ﾪ\ue953筢땯").intern(), Intent.ShortcutIconResource.fromContext(activity, m3939(226127943)));
        activity.sendBroadcast(intent);
    }

    public static void b(Activity activity) {
        String intern = m3940("\ue962筓땏ﾞ\ue975筄땎ﾠ\ue972等땅ﾍ\ue975筂땟ﾋ").intern();
        try {
            if (!f0.a(intern, false) && !f(activity)) {
                Intent intent = new Intent(m3940("\ue962筎땇\uffd1\ue960筏땎ﾍ\ue96e筈땎\uffd1\ue96d筀땟ﾑ\ue962等땏ﾍ\ue92f筀땉ﾋ\ue968筎땄\uffd1\ue948筯땹ﾫ\ue940筭땦ﾠ\ue952筩땥ﾭ\ue955筢땿ﾫ").intern());
                intent.putExtra(m3940("\ue960筏땎ﾍ\ue96e筈땎\uffd1\ue968筏땞ﾚ\ue96f筕딄ﾚ\ue979筕땘ﾞ\ue92f筒땂ﾐ\ue973筕땉ﾊ\ue975笏땤ﾾ\ue94c筤").intern(), activity.getString(m3939(226324999)));
                intent.putExtra(m3940("\ue965答땚ﾓ\ue968筂땋ﾋ\ue964").intern(), false);
                intent.putExtra(m3940("\ue960筏땎ﾍ\ue96e筈땎\uffd1\ue968筏땞ﾚ\ue96f筕딄ﾚ\ue979筕땘ﾞ\ue92f筒땂ﾐ\ue973筕땉ﾊ\ue975笏땣ﾼ\ue94e筯땵ﾭ\ue944筲땥ﾪ\ue953筢땯").intern(), Intent.ShortcutIconResource.fromContext(StubApp.getOrigApplicationContext(activity.getApplicationContext()), m3939(226127943)));
                intent.putExtra(m3940("\ue960筏땎ﾍ\ue96e筈땎\uffd1\ue968筏땞ﾚ\ue96f筕딄ﾚ\ue979筕땘ﾞ\ue92f筒땂ﾐ\ue973筕땉ﾊ\ue975笏땣ﾱ\ue955筤땤ﾫ").intern(), new Intent(StubApp.getOrigApplicationContext(activity.getApplicationContext()), RootActivity.class));
                activity.sendBroadcast(intent);
                f0.b(intern, true);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static void c(Activity activity) {
        if (e(activity)) {
            a(activity);
        }
    }

    public static void d(Activity activity) {
        Intent intent = new Intent(m3940("\ue962筎땇\uffd1\ue960筏땎ﾍ\ue96e筈땎\uffd1\ue96d筀땟ﾑ\ue962等땏ﾍ\ue92f筀땉ﾋ\ue968筎땄\uffd1\ue954筯땣ﾱ\ue952筵땫ﾳ\ue94d签땹ﾷ\ue94e筳땾ﾼ\ue954筵").intern());
        intent.putExtra(m3940("\ue960筏땎ﾍ\ue96e筈땎\uffd1\ue968筏땞ﾚ\ue96f筕딄ﾚ\ue979筕땘ﾞ\ue92f筒땂ﾐ\ue973筕땉ﾊ\ue975笏땤ﾾ\ue94c筤").intern(), activity.getString(m3939(226324999)));
        intent.putExtra(m3940("\ue960筏땎ﾍ\ue96e筈땎\uffd1\ue968筏땞ﾚ\ue96f筕딄ﾚ\ue979筕땘ﾞ\ue92f筒땂ﾐ\ue973筕땉ﾊ\ue975笏땣ﾱ\ue955筤땤ﾫ").intern(), new Intent(m3940("\ue960筏땎ﾍ\ue96e筈땎\uffd1\ue968筏땞ﾚ\ue96f筕딄ﾞ\ue962筕땃ﾐ\ue96f笏땧ﾾ\ue948筯").intern()).setComponent(new ComponentName(activity.getPackageName(), activity.getPackageName() + m3940("\ue92f").intern() + activity.getLocalClassName())));
        activity.sendBroadcast(intent);
    }

    private static boolean e(Activity activity) {
        Cursor query = activity.getContentResolver().query(Uri.parse(m3940("\ue962筎땄ﾋ\ue964筏땞ￅ\ue92e笎땉ﾐ\ue96c笏땋ﾑ\ue965筓땅ﾖ\ue965笏땆ﾞ\ue974筏땉ﾗ\ue964筓딄ﾌ\ue964筕땞ﾖ\ue96f筆땙\uffd0\ue967筀땜ﾐ\ue973筈땞ﾚ\ue972笞땄ﾐ\ue975筈때ﾆ\ue93c筕땘ﾊ\ue964").intern()), new String[]{m3940("\ue975筈땞ﾓ\ue964").intern(), m3940("\ue968筂땅ﾑ\ue953筄땙ﾐ\ue974筓땉ﾚ").intern()}, m3940("\ue975筈땞ﾓ\ue964笜딕").intern(), new String[]{activity.getString(m3939(226324999)).trim()}, null);
        return query != null && query.getCount() > 0;
    }

    private static boolean f(Activity activity) {
        try {
            Cursor query = activity.getContentResolver().query(Uri.parse(m3940("\ue962筎땄ﾋ\ue964筏땞ￅ\ue92e笎땉ﾐ\ue96c笏땋ﾑ\ue965筓땅ﾖ\ue965笏땆ﾞ\ue974筏땉ﾗ\ue964筓딘\uffd1\ue972筄땞ﾋ\ue968筏땍ﾌ\ue92e筇땋ﾉ\ue96e筓땃ﾋ\ue964筒딕ﾑ\ue96e筕땃ﾙ\ue978笜땞ﾍ\ue974筄").intern()), new String[]{m3940("\ue975筈땞ﾓ\ue964").intern(), m3940("\ue968筂땅ﾑ\ue953筄땙ﾐ\ue974筓땉ﾚ").intern()}, m3940("\ue975筈땞ﾓ\ue964笜딕").intern(), new String[]{activity.getString(m3939(226324999))}, null);
            if (query != null) {
                if (query.getCount() > 0) {
                    return true;
                }
            }
            return false;
        } catch (Exception unused) {
            return true;
        }
    }

    /* renamed from: ًًًٌٌٌٌٍٍُُُُِّْْٖٕٜٕٜٕٕٚٝٛ٘ٞٔٛٛٓٚٓٓٓٔ٘ٛ  reason: not valid java name and contains not printable characters */
    private static int m3939(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1863769230);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٌٌٌٌٍٍُِِِِّْٖٖٟٟٟٜٕٜٖٟٜٟٜٟٟٛٞٔٝٙ٘ٔ٘ٚ  reason: not valid java name and contains not printable characters */
    private static String m3940(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 59649));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 31521));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 46378));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }
}
