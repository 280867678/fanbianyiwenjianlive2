package com.bumptech.glide.load.p243a.p244a;

import android.net.Uri;
import com.tencent.qcloud.tim.uikit.modules.chat.layout.message.ImCustomMessage;

/* renamed from: com.bumptech.glide.load.a.a.b */
/* loaded from: classes.dex */
public final class MediaStoreUtil {
    /* renamed from: a */
    public static boolean m11112a(int i, int i2) {
        return i != Integer.MIN_VALUE && i2 != Integer.MIN_VALUE && i <= 512 && i2 <= 384;
    }

    /* renamed from: a */
    public static boolean m11111a(Uri uri) {
        return uri != null && "content".equals(uri.getScheme()) && "media".equals(uri.getAuthority());
    }

    /* renamed from: d */
    private static boolean m11108d(Uri uri) {
        return uri.getPathSegments().contains(ImCustomMessage.Call_Type_Video);
    }

    /* renamed from: b */
    public static boolean m11110b(Uri uri) {
        return m11111a(uri) && m11108d(uri);
    }

    /* renamed from: c */
    public static boolean m11109c(Uri uri) {
        return m11111a(uri) && !m11108d(uri);
    }
}
