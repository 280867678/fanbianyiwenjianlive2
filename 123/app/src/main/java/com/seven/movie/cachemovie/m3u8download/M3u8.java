package com.seven.movie.cachemovie.m3u8download;

import com.facebook.cache.disk.DefaultDiskStorage;

/* loaded from: classes8.dex */
class M3u8 {
    public static byte STATE_DOWN = 1;
    public static byte STATE_FINISH = 2;
    public static byte STATE_NULL;
    public String cacheName;
    public String file;
    public long fileSize;
    public float seconds;
    public byte state = STATE_NULL;

    public M3u8(String str, float f) {
        this.file = str;
        this.seconds = f;
        this.cacheName = str.replace(".ts", DefaultDiskStorage.FileType.TEMP);
    }
}
