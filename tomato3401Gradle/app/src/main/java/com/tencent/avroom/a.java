package com.tencent.avroom;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.tencent.liteav.audio.impl.Play.TXAudioJitterBufferReportInfo;
import com.tencent.liteav.avprotocol.TXCAVProtocol;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.util.b;
import com.tencent.liteav.k;
import com.tencent.liteav.renderer.f;
import com.tencent.rtmp.TXLiveConstants;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Timer;
import java.util.TimerTask;

/* compiled from: DataCollectionPlayer.java */
/* loaded from: classes3.dex */
public class a {
    private static String c = "DataCollectionPlayer";

    /* renamed from: a  reason: collision with root package name */
    private long f682a;
    private TXCAVRoomLisenter n;
    private WeakReference<f> o;
    private WeakReference<TXCAVProtocol> p;
    private WeakReference<com.tencent.liteav.basic.b.a> q;
    private WeakReference<com.tencent.liteav.audio.a> r;
    private WeakReference<k> s;
    private Timer u;

    /* renamed from: b  reason: collision with root package name */
    private Handler f683b = new Handler(Looper.getMainLooper());
    private HashMap d = new HashMap(100);
    private HashMap e = new HashMap(100);
    private HashMap f = new HashMap(100);
    private boolean g = false;
    private long h = 0;
    private long i = 0;
    private long j = 0;
    private long k = 0;
    private int l = 0;
    private int m = 0;
    private TimerTask t = null;

    static /* synthetic */ long f(a aVar) {
        long j = aVar.k;
        aVar.k = 1 + j;
        return j;
    }

    public a(long j) {
        this.f682a = j;
    }

    public void a(int i) {
        this.m += i;
    }

    public void b(int i) {
        this.l += i;
    }

    public void a(f fVar) {
        if (fVar != null) {
            fVar.a(this.f682a);
        }
        this.o = new WeakReference<>(fVar);
    }

    public void a(TXCAVProtocol tXCAVProtocol) {
        this.p = new WeakReference<>(tXCAVProtocol);
    }

    public void a(com.tencent.liteav.basic.b.a aVar) {
        this.q = new WeakReference<>(aVar);
    }

    public void a(TXCAVRoomLisenter tXCAVRoomLisenter) {
        this.n = tXCAVRoomLisenter;
    }

    public void a(com.tencent.liteav.audio.a aVar) {
        this.r = new WeakReference<>(aVar);
    }

    public void a(k kVar) {
        this.s = new WeakReference<>(kVar);
    }

    public void a() {
        TimerTask timerTask = this.t;
        if (timerTask != null) {
            timerTask.cancel();
        }
        this.u = new Timer(true);
        this.t = new TimerTask() { // from class: com.tencent.avroom.a.1
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                com.tencent.liteav.audio.a aVar;
                f fVar;
                TXCAVProtocol tXCAVProtocol;
                TXCLog.i(a.c, "dataCollectingStart run: ");
                if (!(a.this.p == null || (tXCAVProtocol = (TXCAVProtocol) a.this.p.get()) == null)) {
                    a.this.a(tXCAVProtocol.getDownloadStats(), 2000L);
                }
                if (!(a.this.o == null || (fVar = (f) a.this.o.get()) == null)) {
                    a.this.a(fVar.q(), 2000L);
                }
                if (!(a.this.q == null || ((com.tencent.liteav.basic.b.a) a.this.q.get()) == null)) {
                    long f = ((k) a.this.s.get()).f();
                    if (a.this.g) {
                        a.f(a.this);
                        a.this.j += f;
                        if (f > a.this.i) {
                            a.this.i = f;
                        }
                    }
                }
                if (!(a.this.s == null || a.this.s.get() == null)) {
                    a.this.d.put("AUDIO_CACHE", Integer.valueOf((int) ((k) a.this.s.get()).d()));
                    a.this.d.put("VIDEO_CACHE", Integer.valueOf((int) ((k) a.this.s.get()).e()));
                    a.this.d.put("VIDEO_CACHE_CNT", Integer.valueOf((int) ((k) a.this.s.get()).f()));
                    a.this.d.put("V_DEC_CACHE_CNT", Integer.valueOf(((k) a.this.s.get()).g()));
                    a.this.d.put("AV_INTERVAL", Integer.valueOf((int) ((k) a.this.s.get()).h()));
                    a.this.d.put("AUDIO_INFO", ((k) a.this.s.get()).m());
                    a.this.d.put("AUDIO_JITTER", Integer.valueOf(((k) a.this.s.get()).i()));
                    a.this.d.put("AV_NET_RECV_INTERVAL", Long.valueOf(((k) a.this.s.get()).j()));
                    a.this.d.put("AUDIO_SPEED", Float.valueOf(((k) a.this.s.get()).k()));
                    a.this.d.put(TXLiveConstants.NET_STATUS_VIDEO_GOP, Integer.valueOf(((k) a.this.s.get()).l()));
                }
                if (!(a.this.r == null || (aVar = (com.tencent.liteav.audio.a) a.this.r.get()) == null)) {
                    a.this.a(aVar.i());
                }
                int[] a2 = b.a();
                a.this.d.put("u32_app_cpu_usage", Long.valueOf(a2[0]));
                a.this.d.put("u32_cpu_usage", Long.valueOf(a2[1]));
                final Bundle d = a.this.d();
                a.this.f683b.post(new Runnable() { // from class: com.tencent.avroom.a.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (a.this.n != null) {
                            a.this.n.onAVRoomStatus(a.this.f682a, d);
                        }
                    }
                });
            }
        };
        this.u.schedule(this.t, 0L, 2000L);
    }

    public void b() {
        Timer timer = this.u;
        if (timer != null) {
            timer.cancel();
            this.u = null;
        }
        HashMap hashMap = this.d;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(f.a aVar, long j) {
        if (aVar != null && j != 0) {
            this.d.put("u32_fps", Long.valueOf((a("u32_fps", aVar.c) * 10000) / j));
            this.d.put("u32_first_i_frame", Long.valueOf(aVar.j));
            this.d.put("u32_avg_block_count", Long.valueOf(aVar.f));
            this.d.put("u32_avg_block_time", Long.valueOf(aVar.e));
            this.d.put("VIDEO_WIDTH", Long.valueOf(aVar.k));
            this.d.put("VIDEO_HEIGHT", Long.valueOf(aVar.l));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Bundle d() {
        Bundle bundle = new Bundle();
        bundle.putLong("myid", 16842960L);
        bundle.putCharSequence("CPU_USAGE", (((Long) this.d.get("u32_app_cpu_usage")).intValue() / 10) + "/" + (((Long) this.d.get("u32_cpu_usage")).intValue() / 10) + "%");
        bundle.putInt("VIDEO_WIDTH", a("VIDEO_WIDTH"));
        bundle.putInt("VIDEO_HEIGHT", a("VIDEO_HEIGHT"));
        bundle.putInt("NET_SPEED", a("u32_avg_net_speed"));
        bundle.putInt("VIDEO_FPS", a("u32_fps") / 10);
        bundle.putInt("DROP_SIZE", a("video_drop"));
        bundle.putInt("VIDEO_BITRATE", a("u32_avg_video_bitrate"));
        bundle.putInt("AUDIO_BITRATE", a("u32_avg_audio_bitrate"));
        bundle.putInt("CODEC_CACHE", a("AUDIO_CACHE"));
        bundle.putInt("CACHE_SIZE", a("VIDEO_CACHE"));
        bundle.putInt(TXLiveConstants.NET_STATUS_VIDEO_CACHE_SIZE, a("VIDEO_CACHE_CNT"));
        bundle.putInt(TXLiveConstants.NET_STATUS_V_DEC_CACHE_SIZE, a("V_DEC_CACHE_CNT"));
        bundle.putInt(TXLiveConstants.NET_STATUS_AV_PLAY_INTERVAL, a("AV_INTERVAL"));
        bundle.putString(TXLiveConstants.NET_STATUS_AUDIO_INFO, (String) this.d.get("AUDIO_INFO"));
        bundle.putCharSequence("SERVER_IP", (String) this.d.get("u32_server_ip"));
        bundle.putInt("NET_JITTER", a("AUDIO_JITTER"));
        bundle.putInt(TXLiveConstants.NET_STATUS_AV_RECV_INTERVAL, a("AV_NET_RECV_INTERVAL"));
        bundle.putFloat(TXLiveConstants.NET_STATUS_AUDIO_PLAY_SPEED, a("AUDIO_SPEED"));
        int a2 = a("u32_fps") / 10;
        if (a2 == 0) {
            a2 = 15;
        }
        bundle.putInt(TXLiveConstants.NET_STATUS_VIDEO_GOP, (int) ((((a(TXLiveConstants.NET_STATUS_VIDEO_GOP) * 10) / a2) / 10.0f) + 0.5d));
        return bundle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(TXCAVProtocol.DownloadStats downloadStats, long j) {
        if (downloadStats != null && j != 0) {
            String str = c;
            TXCLog.i(str, "updateNetStats: diff_a raw " + downloadStats.afterParseAudioBytes);
            String str2 = c;
            TXCLog.i(str2, "updateNetStats: diff_v raw " + downloadStats.afterParseVideoBytes);
            downloadStats.afterParseAudioBytes = (long) this.l;
            downloadStats.afterParseVideoBytes = (long) this.m;
            long a2 = a("u32_avg_audio_bitrate", downloadStats.afterParseAudioBytes);
            String str3 = c;
            StringBuilder sb = new StringBuilder();
            sb.append("updateNetStats: kAvgAudioBitrate ");
            long j2 = 1024 * j;
            long j3 = ((a2 * 8) * 1000) / j2;
            sb.append(Long.valueOf(j3));
            TXCLog.i(str3, sb.toString());
            this.d.put("u32_avg_audio_bitrate", Long.valueOf(j3));
            long a3 = a("u32_avg_video_bitrate", downloadStats.afterParseVideoBytes);
            String str4 = c;
            TXCLog.i(str4, "updateNetStats: diff_v " + a3);
            String str5 = c;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("updateNetStats: kAvgVideoBitrate ");
            long j4 = ((a3 * 8) * 1000) / j2;
            sb2.append(Long.valueOf(j4));
            TXCLog.i(str5, sb2.toString());
            this.d.put("u32_avg_video_bitrate", Long.valueOf(j4));
            String str6 = c;
            StringBuilder sb3 = new StringBuilder();
            sb3.append("updateNetStats: kAvgNetSpeed ");
            long j5 = (((a2 + a3) * 8) * 1000) / j2;
            sb3.append(Long.valueOf(j5));
            Log.i(str6, sb3.toString());
            this.d.put("u32_avg_net_speed", Long.valueOf(j5));
            this.d.put("u32_server_ip", downloadStats.serverIP);
            this.d.put("u32_dns_time", Long.valueOf(downloadStats.dnsTS));
            this.d.put("u32_connect_server_time", Long.valueOf(downloadStats.connTS));
            this.d.put("u64_timestamp", Long.valueOf(downloadStats.startTS));
            this.d.put("u32_first_frame_down", Long.valueOf(downloadStats.firstVideoTS));
        }
    }

    private long a(String str, long j) {
        if (!this.f.containsKey(str)) {
            this.f.put(str, 0L);
        }
        if (!this.e.containsKey(str)) {
            this.e.put(str, 0L);
        }
        if (((Long) this.e.get(str)).longValue() > j) {
            HashMap hashMap = this.f;
            hashMap.put(str, Long.valueOf(((Long) hashMap.get(str)).longValue() + j));
            this.e.put(str, Long.valueOf(j));
            return j;
        }
        long longValue = j - ((Long) this.e.get(str)).longValue();
        this.e.put(str, Long.valueOf(j));
        return longValue;
    }

    private int a(String str) {
        Number number = (Number) this.d.get(str);
        if (number != null) {
            return number.intValue();
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(TXAudioJitterBufferReportInfo tXAudioJitterBufferReportInfo) {
        if (tXAudioJitterBufferReportInfo != null) {
            int i = tXAudioJitterBufferReportInfo.mLoadCnt;
            this.d.put("u32_avg_load", Long.valueOf(i == 0 ? 0L : tXAudioJitterBufferReportInfo.mLoadTime / i));
            this.d.put("u32_load_cnt", Integer.valueOf(tXAudioJitterBufferReportInfo.mLoadCnt));
            this.d.put("u32_max_load", Integer.valueOf(tXAudioJitterBufferReportInfo.mLoadMaxTime));
            this.d.put("u32_speed_cnt", Integer.valueOf(tXAudioJitterBufferReportInfo.mSpeedCnt));
            this.d.put("u32_nodata_cnt", Integer.valueOf(tXAudioJitterBufferReportInfo.mNoDataCnt));
        }
    }
}
