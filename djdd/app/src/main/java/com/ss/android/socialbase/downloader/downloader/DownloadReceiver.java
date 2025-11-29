package com.ss.android.socialbase.downloader.downloader;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.pgl.sys.ces.out.ISdkLite;
import com.ss.android.socialbase.downloader.notification.DownloadNotificationService;
import d.k.a.d.a.e.a;

/* loaded from: classes.dex */
public class DownloadReceiver extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    private static final String f5851a = DownloadReceiver.class.getSimpleName();

    private void a(Context context, String str) {
        try {
            Intent intent = new Intent(context, DownloadNotificationService.class);
            intent.setAction(str);
            context.startService(intent);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private void b(Context context, String str) {
        try {
            Intent intent = new Intent(context, DownloadNotificationService.class);
            intent.setAction(str);
            context.startService(intent);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* renamed from: ًًٌٌٌٌٌٍٍَُُّّْٖٕٜٕٖٜٓٝٝٙٗٔٙ٘ٞ٘٘ٚٔٛٝٞٔٛٙ  reason: not valid java name and contains not printable characters */
    private static int m4992(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 617133905;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٍٍَََُُِْْْْٖٜٖٟٖٟٕٟٓٝ٘ٝٙ٘ٔ٘ٚٛٝٛ٘ٚٝٗٚٓ  reason: not valid java name and contains not printable characters */
    private static String m4993(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 58556));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 21706));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 18145));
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
                if (action.equals(m4993("\ue4dd咤䚅ﾍ\ue4d3咣䚅\uffd1\ue4d2咯䚕\uffd1\ue4df咥䚏ﾑ\ue492咉䚮ﾱ\ue4f2咏䚢ﾫ\ue4f5咜䚨ﾫ\ue4e5咕䚢ﾷ\ue4fd咄䚦ﾺ").intern())) {
                    if (a.a()) {
                        a.a(f5851a, m4993("\ue4ee咯䚂ﾚ\ue4d5咼䚄ﾛ\ue49c咨䚓ﾐ\ue4dd咮䚂ﾞ\ue4cf咾䛁ﾖ\ue4d2咾䚄ﾑ\ue4c8哪䚇ﾐ\ue4ce哪䚀ﾑ\ue4d8咸䚎ﾖ\ue4d8哤䚏ﾚ\ue4c8哤䚂ﾐ\ue4d2咤䛏ﾼ\ue4f3咄䚯ﾺ\ue4ff咞䚨ﾩ\ue4f5咞䚸ﾠ\ue4ff咂䚠ﾱ\ue4fb咏").intern());
                    }
                    a(context, action);
                } else if (action.equals(m4993("\ue4dd咤䚅ﾍ\ue4d3咣䚅\uffd1\ue4d5咤䚕ﾚ\ue4d2咾䛏ﾞ\ue4df咾䚈ﾐ\ue4d2哤䚬ﾺ\ue4f8咃䚠ﾠ\ue4e9咄䚬ﾰ\ue4e9咄䚵ﾺ\ue4f8").intern()) || action.equals(m4993("\ue4dd咤䚅ﾍ\ue4d3咣䚅\uffd1\ue4d5咤䚕ﾚ\ue4d2咾䛏ﾞ\ue4df咾䚈ﾐ\ue4d2哤䚬ﾺ\ue4f8咃䚠ﾠ\ue4ee咏䚬ﾰ\ue4ea咏䚥").intern()) || action.equals(m4993("\ue4dd咤䚅ﾍ\ue4d3咣䚅\uffd1\ue4d5咤䚕ﾚ\ue4d2咾䛏ﾞ\ue4df咾䚈ﾐ\ue4d2哤䚬ﾺ\ue4f8咃䚠ﾠ\ue4fe咋䚥ﾠ\ue4ee咏䚬ﾰ\ue4ea咋䚭").intern()) || action.equals(m4993("\ue4dd咤䚅ﾍ\ue4d3咣䚅\uffd1\ue4d5咤䚕ﾚ\ue4d2咾䛏ﾞ\ue4df咾䚈ﾐ\ue4d2哤䚬ﾺ\ue4f8咃䚠ﾠ\ue4f9咀䚤ﾼ\ue4e8").intern())) {
                    b(context, action);
                }
            }
        }
    }
}
