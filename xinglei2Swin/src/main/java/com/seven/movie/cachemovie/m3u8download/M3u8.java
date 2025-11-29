package com.seven.movie.cachemovie.m3u8download;

import com.facebook.cache.disk.DefaultDiskStorage$FileType;

class M3u8 {
    public static byte STATE_DOWN = (byte) 1;
    public static byte STATE_FINISH = (byte) 2;
    public static byte STATE_NULL;
    public String cacheName;
    public String file;
    public long fileSize;
    public float seconds;
    public byte state = STATE_NULL;

    public M3u8(String str, float f) {
        this.file = str;
        this.seconds = f;
        this.cacheName = str.replace(".ts", DefaultDiskStorage$FileType.TEMP);
    }
}
