package com.niming.weipa.utils;

import android.content.Context;
import android.os.Environment;
import java.io.File;

/* renamed from: com.niming.weipa.utils.ae */
/* loaded from: classes2.dex */
public class VideoClip {

    /* renamed from: a */
    private static final String f32626a = "VideoClip";

    /* renamed from: a */
    public static String m6619a(Context context) {
        String str = m6618b(context) + File.separator + System.currentTimeMillis() + File.separator + "clip.mp4";
        File file = new File(str);
        if (!file.getParentFile().exists()) {
            file.getParentFile().mkdirs();
        }
        return str;
    }

    /* renamed from: b */
    public static String m6618b(Context context) {
        String str;
        if ("mounted".equals(Environment.getExternalStorageState())) {
            str = context.getExternalFilesDir("test").getAbsolutePath();
        } else {
            str = context.getFilesDir().getAbsolutePath();
        }
        String str2 = str + File.separator + "d_video";
        File file = new File(str2);
        if (!file.getParentFile().exists()) {
            file.getParentFile().mkdirs();
        }
        return str2;
    }
}
