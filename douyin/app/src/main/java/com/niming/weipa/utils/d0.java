package com.niming.weipa.utils;

import android.content.Context;
import android.os.Environment;
import java.io.File;

/* compiled from: VideoClip.java */
/* loaded from: classes2.dex */
public class d0 {

    /* renamed from: a  reason: collision with root package name */
    private static final String f9296a = "VideoClip";

    public static String a(Context context) {
        String str = b(context) + File.separator + System.currentTimeMillis() + File.separator + "clip.mp4";
        File file = new File(str);
        if (!file.getParentFile().exists()) {
            file.getParentFile().mkdirs();
        }
        return str;
    }

    public static String b(Context context) {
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
