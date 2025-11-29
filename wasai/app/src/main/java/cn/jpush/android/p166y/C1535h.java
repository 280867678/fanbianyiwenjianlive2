package cn.jpush.android.p166y;

import android.content.Context;
import cn.jpush.android.helper.Logger;

/* renamed from: cn.jpush.android.y.h */
/* loaded from: classes.dex */
public class C1535h {
    /* renamed from: a */
    public static int m17499a(Context context) {
        int identifier = context.getResources().getIdentifier("jpush_notification_icon", "drawable", context.getPackageName());
        if (identifier != 0) {
            return identifier;
        }
        try {
            identifier = context.getPackageManager().getApplicationInfo(context.getPackageName(), 0).icon;
            Logger.m18392i("ResourceHelper", "JPush.mPackageInconId == 0 ?, get icon from application info.");
            return identifier;
        } catch (Throwable th) {
            Logger.m18393ee("ResourceHelper", "failed to get application info and icon.", th);
            return identifier;
        }
    }
}
