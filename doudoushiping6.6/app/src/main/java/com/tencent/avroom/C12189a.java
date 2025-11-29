package com.tencent.avroom;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.google.android.exoplayer2.trackselection.C6676a;
import com.tencent.liteav.C12785k;
import com.tencent.liteav.audio.C12332a;
import com.tencent.liteav.audio.impl.Play.TXAudioJitterBufferReportInfo;
import com.tencent.liteav.avprotocol.TXCAVProtocol;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.p360b.C12399a;
import com.tencent.liteav.basic.util.C12462b;
import com.tencent.liteav.renderer.TextureView$SurfaceTextureListenerC12927f;
import com.tencent.rtmp.TXLiveConstants;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Timer;
import java.util.TimerTask;

/* renamed from: com.tencent.avroom.a */
/* loaded from: classes5.dex */
public class C12189a {

    /* renamed from: c */
    private static String f41253c = "DataCollectionPlayer";

    /* renamed from: a */
    private long f41254a;

    /* renamed from: n */
    private TXCAVRoomLisenter f41266n;

    /* renamed from: o */
    private WeakReference<TextureView$SurfaceTextureListenerC12927f> f41267o;

    /* renamed from: p */
    private WeakReference<TXCAVProtocol> f41268p;

    /* renamed from: q */
    private WeakReference<C12399a> f41269q;

    /* renamed from: r */
    private WeakReference<C12332a> f41270r;

    /* renamed from: s */
    private WeakReference<C12785k> f41271s;

    /* renamed from: u */
    private Timer f41273u;

    /* renamed from: b */
    private Handler f41255b = new Handler(Looper.getMainLooper());

    /* renamed from: d */
    private HashMap f41256d = new HashMap(100);

    /* renamed from: e */
    private HashMap f41257e = new HashMap(100);

    /* renamed from: f */
    private HashMap f41258f = new HashMap(100);

    /* renamed from: g */
    private boolean f41259g = false;

    /* renamed from: h */
    private long f41260h = 0;

    /* renamed from: i */
    private long f41261i = 0;

    /* renamed from: j */
    private long f41262j = 0;

    /* renamed from: k */
    private long f41263k = 0;

    /* renamed from: l */
    private int f41264l = 0;

    /* renamed from: m */
    private int f41265m = 0;

    /* renamed from: t */
    private TimerTask f41272t = null;

    /* renamed from: f */
    static /* synthetic */ long m31103f(C12189a aVar) {
        long j = aVar.f41263k;
        aVar.f41263k = 1 + j;
        return j;
    }

    public C12189a(long j) {
        this.f41254a = j;
    }

    /* renamed from: a */
    public void m31129a(int i) {
        this.f41265m += i;
    }

    /* renamed from: b */
    public void m31111b(int i) {
        this.f41264l += i;
    }

    /* renamed from: a */
    public void m31115a(TextureView$SurfaceTextureListenerC12927f fVar) {
        if (fVar != null) {
            fVar.m27895a(this.f41254a);
        }
        this.f41267o = new WeakReference<>(fVar);
    }

    /* renamed from: a */
    public void m31119a(TXCAVProtocol tXCAVProtocol) {
        this.f41268p = new WeakReference<>(tXCAVProtocol);
    }

    /* renamed from: a */
    public void m31118a(C12399a aVar) {
        this.f41269q = new WeakReference<>(aVar);
    }

    /* renamed from: a */
    public void m31128a(TXCAVRoomLisenter tXCAVRoomLisenter) {
        this.f41266n = tXCAVRoomLisenter;
    }

    /* renamed from: a */
    public void m31122a(C12332a aVar) {
        this.f41270r = new WeakReference<>(aVar);
    }

    /* renamed from: a */
    public void m31117a(C12785k kVar) {
        this.f41271s = new WeakReference<>(kVar);
    }

    /* renamed from: a */
    public void m31130a() {
        TimerTask timerTask = this.f41272t;
        if (timerTask != null) {
            timerTask.cancel();
        }
        this.f41273u = new Timer(true);
        this.f41272t = new TimerTask() { // from class: com.tencent.avroom.a.1
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                C12332a aVar;
                TextureView$SurfaceTextureListenerC12927f fVar;
                TXCAVProtocol tXCAVProtocol;
                TXCLog.m29915i(C12189a.f41253c, "dataCollectingStart run: ");
                if (!(C12189a.this.f41268p == null || (tXCAVProtocol = (TXCAVProtocol) C12189a.this.f41268p.get()) == null)) {
                    C12189a.this.m31120a(tXCAVProtocol.getDownloadStats(), (long) C6676a.f21793f);
                }
                if (!(C12189a.this.f41267o == null || (fVar = (TextureView$SurfaceTextureListenerC12927f) C12189a.this.f41267o.get()) == null)) {
                    C12189a.this.m31116a(fVar.m27865q(), (long) C6676a.f21793f);
                }
                if (!(C12189a.this.f41269q == null || ((C12399a) C12189a.this.f41269q.get()) == null)) {
                    long f = ((C12785k) C12189a.this.f41271s.get()).m28395f();
                    if (C12189a.this.f41259g) {
                        C12189a.m31103f(C12189a.this);
                        C12189a.this.f41262j += f;
                        if (f > C12189a.this.f41261i) {
                            C12189a.this.f41261i = f;
                        }
                    }
                }
                if (!(C12189a.this.f41271s == null || C12189a.this.f41271s.get() == null)) {
                    C12189a.this.f41256d.put("AUDIO_CACHE", Integer.valueOf((int) ((C12785k) C12189a.this.f41271s.get()).m28398d()));
                    C12189a.this.f41256d.put("VIDEO_CACHE", Integer.valueOf((int) ((C12785k) C12189a.this.f41271s.get()).m28396e()));
                    C12189a.this.f41256d.put("VIDEO_CACHE_CNT", Integer.valueOf((int) ((C12785k) C12189a.this.f41271s.get()).m28395f()));
                    C12189a.this.f41256d.put("V_DEC_CACHE_CNT", Integer.valueOf(((C12785k) C12189a.this.f41271s.get()).m28394g()));
                    C12189a.this.f41256d.put("AV_INTERVAL", Integer.valueOf((int) ((C12785k) C12189a.this.f41271s.get()).m28393h()));
                    C12189a.this.f41256d.put("AUDIO_INFO", ((C12785k) C12189a.this.f41271s.get()).m28388m());
                    C12189a.this.f41256d.put("AUDIO_JITTER", Integer.valueOf(((C12785k) C12189a.this.f41271s.get()).m28392i()));
                    C12189a.this.f41256d.put("AV_NET_RECV_INTERVAL", Long.valueOf(((C12785k) C12189a.this.f41271s.get()).m28391j()));
                    C12189a.this.f41256d.put("AUDIO_SPEED", Float.valueOf(((C12785k) C12189a.this.f41271s.get()).m28390k()));
                    C12189a.this.f41256d.put(TXLiveConstants.NET_STATUS_VIDEO_GOP, Integer.valueOf(((C12785k) C12189a.this.f41271s.get()).m28389l()));
                }
                if (!(C12189a.this.f41270r == null || (aVar = (C12332a) C12189a.this.f41270r.get()) == null)) {
                    C12189a.this.m31121a(aVar.m30459i());
                }
                int[] a = C12462b.m29896a();
                C12189a.this.f41256d.put("u32_app_cpu_usage", Long.valueOf(a[0]));
                C12189a.this.f41256d.put("u32_cpu_usage", Long.valueOf(a[1]));
                final Bundle d = C12189a.this.m31106d();
                C12189a.this.f41255b.post(new Runnable() { // from class: com.tencent.avroom.a.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (C12189a.this.f41266n != null) {
                            C12189a.this.f41266n.onAVRoomStatus(C12189a.this.f41254a, d);
                        }
                    }
                });
            }
        };
        this.f41273u.schedule(this.f41272t, 0L, C6676a.f21793f);
    }

    /* renamed from: b */
    public void m31112b() {
        Timer timer = this.f41273u;
        if (timer != null) {
            timer.cancel();
            this.f41273u = null;
        }
        HashMap hashMap = this.f41256d;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m31116a(TextureView$SurfaceTextureListenerC12927f.C12929a aVar, long j) {
        if (aVar != null && j != 0) {
            this.f41256d.put("u32_fps", Long.valueOf((m31113a("u32_fps", aVar.f45154c) * 10000) / j));
            this.f41256d.put("u32_first_i_frame", Long.valueOf(aVar.f45161j));
            this.f41256d.put("u32_avg_block_count", Long.valueOf(aVar.f45157f));
            this.f41256d.put("u32_avg_block_time", Long.valueOf(aVar.f45156e));
            this.f41256d.put("VIDEO_WIDTH", Long.valueOf(aVar.f45162k));
            this.f41256d.put("VIDEO_HEIGHT", Long.valueOf(aVar.f45163l));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public Bundle m31106d() {
        Bundle bundle = new Bundle();
        bundle.putLong("myid", 16842960L);
        bundle.putCharSequence("CPU_USAGE", (((Long) this.f41256d.get("u32_app_cpu_usage")).intValue() / 10) + "/" + (((Long) this.f41256d.get("u32_cpu_usage")).intValue() / 10) + "%");
        bundle.putInt("VIDEO_WIDTH", m31114a("VIDEO_WIDTH"));
        bundle.putInt("VIDEO_HEIGHT", m31114a("VIDEO_HEIGHT"));
        bundle.putInt("NET_SPEED", m31114a("u32_avg_net_speed"));
        bundle.putInt("VIDEO_FPS", m31114a("u32_fps") / 10);
        bundle.putInt("DROP_SIZE", m31114a("video_drop"));
        bundle.putInt("VIDEO_BITRATE", m31114a("u32_avg_video_bitrate"));
        bundle.putInt("AUDIO_BITRATE", m31114a("u32_avg_audio_bitrate"));
        bundle.putInt("CODEC_CACHE", m31114a("AUDIO_CACHE"));
        bundle.putInt("CACHE_SIZE", m31114a("VIDEO_CACHE"));
        bundle.putInt(TXLiveConstants.NET_STATUS_VIDEO_CACHE_SIZE, m31114a("VIDEO_CACHE_CNT"));
        bundle.putInt(TXLiveConstants.NET_STATUS_V_DEC_CACHE_SIZE, m31114a("V_DEC_CACHE_CNT"));
        bundle.putInt(TXLiveConstants.NET_STATUS_AV_PLAY_INTERVAL, m31114a("AV_INTERVAL"));
        bundle.putString(TXLiveConstants.NET_STATUS_AUDIO_INFO, (String) this.f41256d.get("AUDIO_INFO"));
        bundle.putCharSequence("SERVER_IP", (String) this.f41256d.get("u32_server_ip"));
        bundle.putInt("NET_JITTER", m31114a("AUDIO_JITTER"));
        bundle.putInt(TXLiveConstants.NET_STATUS_AV_RECV_INTERVAL, m31114a("AV_NET_RECV_INTERVAL"));
        bundle.putFloat(TXLiveConstants.NET_STATUS_AUDIO_PLAY_SPEED, m31114a("AUDIO_SPEED"));
        int a = m31114a("u32_fps") / 10;
        if (a == 0) {
            a = 15;
        }
        double a2 = ((m31114a(TXLiveConstants.NET_STATUS_VIDEO_GOP) * 10) / a) / 10.0f;
        Double.isNaN(a2);
        bundle.putInt(TXLiveConstants.NET_STATUS_VIDEO_GOP, (int) (a2 + 0.5d));
        return bundle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m31120a(TXCAVProtocol.DownloadStats downloadStats, long j) {
        if (downloadStats != null && j != 0) {
            String str = f41253c;
            TXCLog.m29915i(str, "updateNetStats: diff_a raw " + downloadStats.afterParseAudioBytes);
            String str2 = f41253c;
            TXCLog.m29915i(str2, "updateNetStats: diff_v raw " + downloadStats.afterParseVideoBytes);
            downloadStats.afterParseAudioBytes = (long) this.f41264l;
            downloadStats.afterParseVideoBytes = (long) this.f41265m;
            long a = m31113a("u32_avg_audio_bitrate", downloadStats.afterParseAudioBytes);
            String str3 = f41253c;
            StringBuilder sb = new StringBuilder();
            sb.append("updateNetStats: kAvgAudioBitrate ");
            long j2 = 1024 * j;
            long j3 = ((a * 8) * 1000) / j2;
            sb.append(Long.valueOf(j3));
            TXCLog.m29915i(str3, sb.toString());
            this.f41256d.put("u32_avg_audio_bitrate", Long.valueOf(j3));
            long a2 = m31113a("u32_avg_video_bitrate", downloadStats.afterParseVideoBytes);
            String str4 = f41253c;
            TXCLog.m29915i(str4, "updateNetStats: diff_v " + a2);
            String str5 = f41253c;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("updateNetStats: kAvgVideoBitrate ");
            long j4 = ((a2 * 8) * 1000) / j2;
            sb2.append(Long.valueOf(j4));
            TXCLog.m29915i(str5, sb2.toString());
            this.f41256d.put("u32_avg_video_bitrate", Long.valueOf(j4));
            String str6 = f41253c;
            StringBuilder sb3 = new StringBuilder();
            sb3.append("updateNetStats: kAvgNetSpeed ");
            long j5 = (((a + a2) * 8) * 1000) / j2;
            sb3.append(Long.valueOf(j5));
            Log.i(str6, sb3.toString());
            this.f41256d.put("u32_avg_net_speed", Long.valueOf(j5));
            this.f41256d.put("u32_server_ip", downloadStats.serverIP);
            this.f41256d.put("u32_dns_time", Long.valueOf(downloadStats.dnsTS));
            this.f41256d.put("u32_connect_server_time", Long.valueOf(downloadStats.connTS));
            this.f41256d.put("u64_timestamp", Long.valueOf(downloadStats.startTS));
            this.f41256d.put("u32_first_frame_down", Long.valueOf(downloadStats.firstVideoTS));
        }
    }

    /* renamed from: a */
    private long m31113a(String str, long j) {
        if (!this.f41258f.containsKey(str)) {
            this.f41258f.put(str, 0L);
        }
        if (!this.f41257e.containsKey(str)) {
            this.f41257e.put(str, 0L);
        }
        if (((Long) this.f41257e.get(str)).longValue() > j) {
            HashMap hashMap = this.f41258f;
            hashMap.put(str, Long.valueOf(((Long) hashMap.get(str)).longValue() + j));
            this.f41257e.put(str, Long.valueOf(j));
            return j;
        }
        long longValue = j - ((Long) this.f41257e.get(str)).longValue();
        this.f41257e.put(str, Long.valueOf(j));
        return longValue;
    }

    /* renamed from: a */
    private int m31114a(String str) {
        Number number = (Number) this.f41256d.get(str);
        if (number != null) {
            return number.intValue();
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m31121a(TXAudioJitterBufferReportInfo tXAudioJitterBufferReportInfo) {
        if (tXAudioJitterBufferReportInfo != null) {
            this.f41256d.put("u32_avg_load", Long.valueOf(tXAudioJitterBufferReportInfo.mLoadCnt == 0 ? 0L : tXAudioJitterBufferReportInfo.mLoadTime / tXAudioJitterBufferReportInfo.mLoadCnt));
            this.f41256d.put("u32_load_cnt", Integer.valueOf(tXAudioJitterBufferReportInfo.mLoadCnt));
            this.f41256d.put("u32_max_load", Integer.valueOf(tXAudioJitterBufferReportInfo.mLoadMaxTime));
            this.f41256d.put("u32_speed_cnt", Integer.valueOf(tXAudioJitterBufferReportInfo.mSpeedCnt));
            this.f41256d.put("u32_nodata_cnt", Integer.valueOf(tXAudioJitterBufferReportInfo.mNoDataCnt));
        }
    }
}
