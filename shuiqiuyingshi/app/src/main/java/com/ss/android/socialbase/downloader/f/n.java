package com.ss.android.socialbase.downloader.f;

import android.support.v4.media.session.PlaybackStateCompat;
import com.google.android.exoplayer2.upstream.cache.CacheDataSink;
import org.json.JSONObject;

/* compiled from: SegmentStrategy.java */
/* loaded from: classes6.dex */
public class n {

    /* renamed from: a  reason: collision with root package name */
    private final JSONObject f4683a;

    /* renamed from: b  reason: collision with root package name */
    private int f4684b;

    private n(JSONObject jSONObject) {
        this.f4683a = jSONObject;
    }

    public void a(int i) {
        this.f4684b = b(i);
    }

    public int a() {
        return this.f4684b;
    }

    private int p() {
        return this.f4683a.optInt("url_balance", 2);
    }

    public boolean b() {
        return p() > 0;
    }

    public boolean c() {
        return p() == 1;
    }

    public int d() {
        return this.f4683a.optInt("buffer_count", 512);
    }

    public int e() {
        return this.f4683a.optInt("buffer_size", 8192);
    }

    public boolean f() {
        return this.f4683a.optInt("segment_mode", 1) == 0;
    }

    public long g() {
        long optInt = this.f4683a.optInt("segment_min_kb", 512) * 1024;
        if (optInt < 65536) {
            return 65536L;
        }
        return optInt;
    }

    public long h() {
        long optInt = this.f4683a.optInt("segment_min_init_mb", 10) * PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
        return optInt < CacheDataSink.DEFAULT_FRAGMENT_SIZE ? CacheDataSink.DEFAULT_FRAGMENT_SIZE : optInt;
    }

    public long i() {
        long optInt = this.f4683a.optInt("segment_max_kb", 0) * PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
        if (optInt < g()) {
            return -1L;
        }
        return optInt;
    }

    public long j() {
        long optInt = this.f4683a.optInt("connect_timeout", -1);
        if (optInt >= 2000) {
            return optInt;
        }
        return -1L;
    }

    public long k() {
        long optInt = this.f4683a.optInt("read_timeout", -1);
        if (optInt >= 4000) {
            return optInt;
        }
        return -1L;
    }

    public int l() {
        return this.f4683a.optInt("ip_strategy", 0);
    }

    private int b(int i) {
        int optInt = this.f4683a.optInt("thread_count", 4);
        if (optInt > 16) {
            optInt = 16;
        }
        if (optInt > 0) {
            return p() == 1 ? Math.min(optInt, i) : optInt;
        } else if (p() <= 0) {
            return 1;
        } else {
            return i;
        }
    }

    public float m() {
        return (float) this.f4683a.optDouble("main_ratio", 0.0d);
    }

    public int n() {
        return this.f4683a.optInt("ratio_segment", 0);
    }

    public float o() {
        return Math.min(Math.max(0.0f, (float) this.f4683a.optDouble("poor_speed_ratio", 0.0d)), 1.0f);
    }

    public static n a(JSONObject jSONObject) {
        return new n(jSONObject);
    }
}
