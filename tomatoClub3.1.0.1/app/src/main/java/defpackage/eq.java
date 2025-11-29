package defpackage;

import android.text.TextUtils;
import cn.jiguang.net.HttpUtils;

/* compiled from: TextKit.java */
/* renamed from: eq  reason: default package */
/* loaded from: classes2.dex */
public class eq {
    public static boolean a(String str) {
        return !TextUtils.isEmpty(str) && str.startsWith("file:///android_asset/");
    }

    public static boolean b(String str) {
        return !TextUtils.isEmpty(str) && str.startsWith(HttpUtils.PATHS_SEPARATOR);
    }
}
