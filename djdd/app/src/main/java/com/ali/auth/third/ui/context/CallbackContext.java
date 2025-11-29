package com.ali.auth.third.ui.context;

import android.app.Activity;
import android.content.Intent;
import com.ali.auth.third.core.callback.LoginCallback;
import com.ali.auth.third.core.context.KernelContext;
import com.ali.auth.third.core.trace.SDKLogger;
import com.ali.auth.third.ui.support.ActivityResultHandler;
import com.pgl.sys.ces.out.ISdkLite;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* loaded from: classes.dex */
public class CallbackContext {

    /* renamed from: a  reason: collision with root package name */
    private static final String f1158a = "CallbackContext";
    public static volatile WeakReference<Activity> activity;
    public static volatile Object loginCallback;
    public static LoginCallback mGlobalLoginCallback;

    public static boolean onActivityResult(int i2, int i3, Intent intent) {
        return onActivityResult(activity != null ? activity.get() : null, i2, i3, intent);
    }

    public static boolean onActivityResult(Activity activity2, int i2, int i3, Intent intent) {
        String str = f1158a;
        StringBuilder sb = new StringBuilder();
        sb.append(m422("é섋\ua9f4ﾜò섌꧃ﾖò서\ua9e7ﾚõ섐꧙ﾋ¦섗꧐ﾎó섀꧆ﾋÅ섊꧑ﾚ»").intern());
        sb.append(i2);
        sb.append(m422("¦섗꧐ﾌó섉꧁ﾼé섁꧐\uffdf»셅").intern());
        sb.append(i3);
        sb.append(m422("¦섄꧀ﾋî섦\ua9daﾛã셅ꦈ\uffdf").intern());
        sb.append(intent == null ? "" : intent.getStringExtra(m422("ô섀꧆ﾊê섑").intern()));
        SDKLogger.d(str, sb.toString());
        HashMap hashMap = new HashMap();
        hashMap.put(m422("ô섀꧄ﾊã섖꧁ﾼé섁꧐ﾴã서").intern(), String.valueOf(i2));
        ActivityResultHandler activityResultHandler = (ActivityResultHandler) KernelContext.getService(ActivityResultHandler.class, hashMap);
        if (activityResultHandler == null) {
            String str2 = f1158a;
            SDKLogger.i(str2, m422("È섊ꦕﾾå섑\ua9dcﾉï섑꧌ﾭã섖꧀ﾓò섭꧔ﾑâ섉꧐ﾍ¦섍꧔ﾑâ섉꧐ﾍ¦섑\ua9da\uffdfõ섐꧅ﾏé섗꧁\uffdfò섍꧐\uffdfô섀꧄ﾊã섖꧁\uffdfå섊꧑ﾚ¦").intern() + i2);
            return false;
        } else if (activity2 == null) {
            String str3 = f1158a;
            SDKLogger.e(str3, m422("È섊ꦕﾞå섑\ua9dcﾉã셅꧔ﾜò섌꧃ﾖò서ꦕﾖõ셅꧆ﾚò셉ꦕﾖá섋\ua9daﾍã셅\ua9dcﾑð섊꧞ﾚ¦").intern() + activityResultHandler);
            return false;
        } else {
            activityResultHandler.onActivityResult(1, i2, i3, intent, activity2, null, null);
            return true;
        }
    }

    public static void setActivity(Activity activity2) {
        activity = new WeakReference<>(activity2);
    }

    /* renamed from: ًًٌٌٌٌٍُِِِّْْٕٜٕٖٜٜٙٝٗٝٝٔٞٚٙٙٝ٘ٞٙ٘ٔٞٗٝٛ  reason: not valid java name and contains not printable characters */
    private static String m422(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 134));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 49509));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 43445));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ٌٍََُُُِِِِّْْْْٖٟٕٖٕٜٕٜٖٛٗٔٙٔٔٝٗٚٝٞٗ٘ٚٚ  reason: not valid java name and contains not printable characters */
    private static int m423(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 381622053;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }
}
