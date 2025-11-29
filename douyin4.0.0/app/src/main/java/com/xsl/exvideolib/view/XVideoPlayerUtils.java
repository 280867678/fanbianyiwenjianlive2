package com.xsl.exvideolib.view;

import android.content.Context;

/* renamed from: com.xsl.exvideolib.view.c */
/* loaded from: classes2.dex */
public class XVideoPlayerUtils {
    /* renamed from: a */
    public static void m4292a(Context context, String str, long j) {
        context.getSharedPreferences("VIDEO_PLAYER_PLAY_POSITION", 0).edit().putLong(str, j).apply();
    }

    /* renamed from: a */
    public static long m4293a(Context context, String str) {
        return context.getSharedPreferences("VIDEO_PLAYER_PLAY_POSITION", 0).getLong(str, 0L);
    }

    /* renamed from: a */
    public static void m4294a(Context context) {
        context.getSharedPreferences("VIDEO_PLAYER_PLAY_POSITION", 0).getAll().clear();
    }
}
