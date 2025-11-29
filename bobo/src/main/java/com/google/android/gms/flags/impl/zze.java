package com.google.android.gms.flags.impl;

import android.content.SharedPreferences;
import java.util.concurrent.Callable;

final class zze implements Callable<Integer> {
    private /* synthetic */ SharedPreferences zzhiy;
    private /* synthetic */ String zzhiz;
    private /* synthetic */ Integer zzhjb;

    zze(SharedPreferences sharedPreferences, String str, Integer num) {
        this.zzhiy = sharedPreferences;
        this.zzhiz = str;
        this.zzhjb = num;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // java.util.concurrent.Callable
    public final /* synthetic */ Integer call() throws Exception {
        return Integer.valueOf(this.zzhiy.getInt(this.zzhiz, this.zzhjb.intValue()));
    }
}
