package cn.jpush.android.p166y;

import android.content.Context;
import android.text.TextUtils;
import cn.jpush.android.helper.C1374c;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.local.JPushConstants;
import cn.jpush.android.p141ad.C1320a;
import cn.jpush.android.p141ad.C1324c;
import cn.jpush.android.p165x.C1522a;
import io.agora.rtc.Constants;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: cn.jpush.android.y.i */
/* loaded from: classes.dex */
public class C1536i {
    /* renamed from: a */
    public static boolean m17498a(ArrayList<String> arrayList, Context context, String str, String str2, boolean z) {
        String str3;
        Logger.m18390v("RichHelper", "action:loadHtmlImageResources - urlPrefix:" + str);
        if (!C1320a.m18649c(str) || context == null || arrayList.size() <= 0 || TextUtils.isEmpty(str2)) {
            return true;
        }
        Iterator<String> it2 = arrayList.iterator();
        boolean z2 = true;
        while (it2.hasNext()) {
            String next = it2.next();
            if (next == null || next.startsWith(JPushConstants.HTTP_PRE) || next.startsWith(JPushConstants.HTTPS_PRE)) {
                str3 = next;
            } else {
                str3 = str + next;
            }
            byte[] b = C1522a.m17625b(str3, 5, 5000L);
            if (b != null) {
                try {
                    String str4 = "";
                    if (next.startsWith(JPushConstants.HTTP_PRE) || next.startsWith(JPushConstants.HTTPS_PRE)) {
                        str4 = next.substring(0, next.lastIndexOf("/") + 1);
                        next = C1324c.m18608b(next);
                    }
                    String b2 = !z ? C1324c.m18610b(context, str2) : C1324c.m18605c(context, str2);
                    if (!TextUtils.isEmpty(str4)) {
                        b2 = str4.replaceAll(str, b2);
                    }
                    String str5 = b2 + next;
                    C1324c.m18611a(str5, b);
                    Logger.m18390v("RichHelper", "Succeed to load image - " + str5);
                } catch (Exception e) {
                    Logger.m18386ww("RichHelper", "Write storage error,  create img file fail.", e);
                }
            } else {
                C1374c.m18376a(str2, (int) Constants.WARN_ADM_PLAYOUT_ABNORMAL_FREQUENCY, (String) null, context);
            }
            z2 = false;
        }
        return z2;
    }
}
