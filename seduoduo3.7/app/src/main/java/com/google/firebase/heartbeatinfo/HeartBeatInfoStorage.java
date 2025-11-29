package com.google.firebase.heartbeatinfo;

import android.content.Context;
import android.content.SharedPreferences;

/* loaded from: classes2.dex */
public class HeartBeatInfoStorage {

    /* renamed from: a */
    public static HeartBeatInfoStorage f27510a;

    /* renamed from: b */
    public final SharedPreferences f27511b;

    public HeartBeatInfoStorage(Context context) {
        this.f27511b = context.getSharedPreferences("FirebaseAppHeartBeat", 0);
    }

    /* renamed from: a */
    public static synchronized HeartBeatInfoStorage m15605a(Context context) {
        HeartBeatInfoStorage heartBeatInfoStorage;
        synchronized (HeartBeatInfoStorage.class) {
            if (f27510a == null) {
                f27510a = new HeartBeatInfoStorage(context);
            }
            heartBeatInfoStorage = f27510a;
        }
        return heartBeatInfoStorage;
    }

    /* renamed from: a */
    public synchronized boolean m15604a(String str, long j) {
        if (!this.f27511b.contains(str)) {
            this.f27511b.edit().putLong(str, j).apply();
            return true;
        } else if (j - this.f27511b.getLong(str, -1L) < 86400000) {
            return false;
        } else {
            this.f27511b.edit().putLong(str, j).apply();
            return true;
        }
    }

    /* renamed from: a */
    public synchronized boolean m15606a(long j) {
        return m15604a("fire-global", j);
    }
}
