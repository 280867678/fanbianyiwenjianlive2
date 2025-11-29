package com.tencent.avroom;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.alipay.sdk.app.OpenAuthTask;
import com.google.android.exoplayer2.trackselection.C6676a;
import com.tencent.liteav.C12550c;
import com.tencent.liteav.C12579d;
import com.tencent.liteav.C12751h;
import com.tencent.liteav.avprotocol.TXCAVProtocol;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.module.C12460a;
import com.tencent.liteav.basic.module.TXCStatus;
import com.tencent.liteav.basic.util.C12462b;
import com.tencent.rtmp.TXLiveConstants;
import io.fabric.sdk.android.services.p462b.AbstractC17582d;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Timer;
import java.util.TimerTask;

/* renamed from: com.tencent.avroom.b */
/* loaded from: classes5.dex */
public class C12192b extends C12460a {

    /* renamed from: d */
    private static String f41277d = "DataCollectionPusher";

    /* renamed from: a */
    private Context f41278a;

    /* renamed from: b */
    private long f41279b;

    /* renamed from: e */
    private C12579d f41281e;

    /* renamed from: f */
    private TXCAVRoomLisenter f41282f;

    /* renamed from: h */
    private Timer f41284h;

    /* renamed from: j */
    private WeakReference<TXCAVProtocol> f41286j;

    /* renamed from: c */
    private Handler f41280c = new Handler(Looper.getMainLooper());

    /* renamed from: g */
    private TimerTask f41283g = null;

    /* renamed from: i */
    private WeakReference<C12550c> f41285i = null;

    /* renamed from: k */
    private HashMap f41287k = new HashMap(100);

    /* renamed from: l */
    private HashMap f41288l = new HashMap(100);

    /* renamed from: m */
    private HashMap f41289m = new HashMap(100);

    public C12192b(int i, long j, Context context, C12751h hVar) {
        this.f41281e = null;
        this.f41278a = context.getApplicationContext();
        this.f41279b = j;
        setID("" + j);
        this.f41281e = new C12579d(this.f41278a);
        this.f41281e.m29386a(hVar.f44283c);
        this.f41281e.m29381b(hVar.f44297q);
        this.f41281e.m29385a(hVar.f44281a, hVar.f44282b);
        this.f41281e.m29375d("" + j);
        C12579d dVar = this.f41281e;
        dVar.m29384a("rtmp://0.livepush.myqcloud.com/live/" + ("" + i + AbstractC17582d.f55805a + j));
        TXCLog.m29913w(f41277d, "stream_id = " + j);
    }

    /* renamed from: a */
    public void m31093a(TXCAVRoomLisenter tXCAVRoomLisenter) {
        this.f41282f = tXCAVRoomLisenter;
    }

    /* renamed from: a */
    public void m31088a(C12550c cVar) {
        this.f41285i = new WeakReference<>(cVar);
    }

    /* renamed from: a */
    public void m31089a(TXCAVProtocol tXCAVProtocol) {
        this.f41286j = new WeakReference<>(tXCAVProtocol);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public Bundle m31081d() {
        Bundle bundle = new Bundle();
        bundle.putLong("myid", this.f41279b);
        bundle.putCharSequence("CPU_USAGE", (((Long) this.f41287k.get("u32_app_cpu_usage")).intValue() / 10) + "/" + (((Long) this.f41287k.get("u32_cpu_usage")).intValue() / 10) + "%");
        bundle.putInt("VIDEO_WIDTH", m31087a("VIDEO_WIDTH"));
        bundle.putInt("VIDEO_HEIGHT", m31087a("VIDEO_HEIGHT"));
        bundle.putInt("NET_SPEED", m31087a("u32_avg_net_speed"));
        bundle.putInt("VIDEO_FPS", m31087a("u32_fps"));
        bundle.putInt("DROP_SIZE", m31087a("video_drop"));
        bundle.putInt("VIDEO_BITRATE", m31087a("u32_avg_video_bitrate"));
        bundle.putInt("AUDIO_BITRATE", m31087a("u32_avg_audio_bitrate"));
        bundle.putInt("CODEC_CACHE", m31087a("u32_avg_cache_size"));
        bundle.putString(TXLiveConstants.NET_STATUS_AUDIO_INFO, (String) this.f41287k.get("AUDIO_INFO"));
        bundle.putCharSequence("SERVER_IP", (String) this.f41287k.get("u32_server_ip"));
        bundle.putInt("qos_video_bitrate", m31087a("qos_video_bitrate"));
        int a = m31087a("u32_fps");
        if (a == 0) {
            a = 15;
        }
        double a2 = ((m31087a(TXLiveConstants.NET_STATUS_VIDEO_GOP) * 10) / a) / 10.0f;
        Double.isNaN(a2);
        bundle.putInt(TXLiveConstants.NET_STATUS_VIDEO_GOP, (int) (a2 + 0.5d));
        return bundle;
    }

    /* renamed from: a */
    private int m31087a(String str) {
        Number number = (Number) this.f41287k.get(str);
        if (number != null) {
            return number.intValue();
        }
        return 0;
    }

    /* renamed from: a */
    public void m31094a() {
        TimerTask timerTask = this.f41283g;
        if (timerTask != null) {
            timerTask.cancel();
        }
        this.f41281e.m29387a();
        this.f41284h = new Timer(true);
        this.f41283g = new TimerTask() { // from class: com.tencent.avroom.b.1
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                C12550c cVar;
                TXCAVProtocol tXCAVProtocol;
                if (!(C12192b.this.f41286j == null || (tXCAVProtocol = (TXCAVProtocol) C12192b.this.f41286j.get()) == null)) {
                    TXCAVProtocol.UploadStats uploadStats = tXCAVProtocol.getUploadStats();
                    C12192b.this.m31090a(uploadStats, (long) C6676a.f21793f);
                    C12192b.this.setStatusValue(7012, String.valueOf(uploadStats.serverIP));
                }
                if (!(C12192b.this.f41285i == null || (cVar = (C12550c) C12192b.this.f41285i.get()) == null)) {
                    C12192b.this.f41287k.put("VIDEO_WIDTH", Long.valueOf(cVar.m29564b()));
                    C12192b.this.f41287k.put("VIDEO_HEIGHT", Long.valueOf(cVar.m29554c()));
                }
                if (!(C12192b.this.f41285i == null || C12192b.this.f41285i.get() == null)) {
                    C12192b.this.f41287k.put("AUDIO_INFO", ((C12550c) C12192b.this.f41285i.get()).m29546d());
                    C12192b.this.f41287k.put(TXLiveConstants.NET_STATUS_VIDEO_GOP, Integer.valueOf(TXCStatus.m29906d(((C12550c) C12192b.this.f41285i.get()).getID(), 4003)));
                }
                int[] a = C12462b.m29896a();
                C12192b.this.f41287k.put("u32_app_cpu_usage", Long.valueOf(a[0]));
                C12192b.this.f41287k.put("u32_cpu_usage", Long.valueOf(a[1]));
                C12192b.this.f41287k.put("u32_fps", Long.valueOf((long) TXCStatus.m29905e(C12192b.this.getID(), OpenAuthTask.f5401c)));
                String str = C12192b.f41277d;
                Log.i(str, "run: kAvgVideoBitrate" + Long.valueOf(TXCStatus.m29906d(C12192b.this.getID(), 4002)));
                final Bundle d = C12192b.this.m31081d();
                C12192b.this.f41280c.post(new Runnable() { // from class: com.tencent.avroom.b.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (C12192b.this.f41282f != null) {
                            C12192b.this.f41282f.onAVRoomStatus(C12192b.this.f41279b, d);
                        }
                    }
                });
                C12192b bVar = C12192b.this;
                bVar.setStatusValue(7002, bVar.f41287k.get("u32_avg_audio_bitrate"));
                C12192b bVar2 = C12192b.this;
                bVar2.setStatusValue(7001, bVar2.f41287k.get("u32_avg_video_bitrate"));
                C12192b bVar3 = C12192b.this;
                bVar3.setStatusValue(7004, bVar3.f41287k.get("u32_avg_net_speed_audio"));
                C12192b bVar4 = C12192b.this;
                bVar4.setStatusValue(7003, bVar4.f41287k.get("u32_avg_net_speed_video"));
                C12192b bVar5 = C12192b.this;
                bVar5.setStatusValue(7005, bVar5.f41287k.get("u32_avg_cache_size"));
                C12192b bVar6 = C12192b.this;
                bVar6.setStatusValue(7007, bVar6.f41287k.get("video_drop"));
                C12192b bVar7 = C12192b.this;
                bVar7.setStatusValue(7007, bVar7.f41287k.get("video_drop"));
                if (C12192b.this.f41281e != null) {
                    C12192b.this.f41281e.m29374e();
                }
            }
        };
        this.f41284h.schedule(this.f41283g, 0L, C6676a.f21793f);
    }

    /* renamed from: b */
    public void m31085b() {
        Timer timer = this.f41284h;
        if (timer != null) {
            timer.cancel();
            this.f41284h = null;
        }
        C12579d dVar = this.f41281e;
        if (dVar != null) {
            dVar.m29382b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m31090a(TXCAVProtocol.UploadStats uploadStats, long j) {
        if (uploadStats != null && j != 0) {
            long j2 = j * 1024;
            this.f41287k.put("u32_avg_video_bitrate", Long.valueOf(((m31086a("u32_avg_video_bitrate", uploadStats.inVideoBytes) * 8) * 1000) / j2));
            this.f41287k.put("u32_avg_audio_bitrate", Long.valueOf(((m31086a("u32_avg_audio_bitrate", uploadStats.inAudioBytes) * 8) * 1000) / j2));
            long a = m31086a("VIDEO_BITRATE", uploadStats.outVideoBytes);
            long a2 = m31086a("AUDIO_BITRATE", uploadStats.outAudioBytes);
            this.f41287k.put("u32_avg_net_speed_video", Long.valueOf(((a * 8) * 1000) / j2));
            this.f41287k.put("u32_avg_net_speed_audio", Long.valueOf(((a2 * 8) * 1000) / j2));
            this.f41287k.put("u32_avg_net_speed", Long.valueOf((((a2 + a) * 8) * 1000) / j2));
            this.f41287k.put("u32_avg_cache_size", Long.valueOf(uploadStats.videoCacheLen));
            this.f41287k.put("video_drop", Long.valueOf(uploadStats.videoDropCount));
            this.f41287k.put("u32_server_ip", uploadStats.serverIP);
            if (uploadStats.dnsTS != -1) {
                this.f41287k.put("u32_dns_time", Long.valueOf(uploadStats.dnsTS - uploadStats.startTS));
            } else {
                this.f41287k.put("u32_dns_time", Long.valueOf(uploadStats.dnsTS));
            }
            if (uploadStats.connTS != -1) {
                this.f41287k.put("u32_connect_server_time", Long.valueOf(uploadStats.connTS - uploadStats.startTS));
            } else {
                this.f41287k.put("u32_connect_server_time", Long.valueOf(uploadStats.connTS));
            }
            this.f41287k.put("u32_channel_type", Long.valueOf(uploadStats.channelType));
            this.f41287k.put("u64_timestamp", Long.valueOf(uploadStats.startTS));
        }
    }

    /* renamed from: a */
    private long m31086a(String str, long j) {
        if (!this.f41289m.containsKey(str)) {
            this.f41289m.put(str, 0L);
        }
        if (!this.f41288l.containsKey(str)) {
            this.f41288l.put(str, 0L);
        }
        if (((Long) this.f41288l.get(str)).longValue() > j) {
            HashMap hashMap = this.f41289m;
            hashMap.put(str, Long.valueOf(((Long) hashMap.get(str)).longValue() + j));
            this.f41288l.put(str, Long.valueOf(j));
            return j;
        }
        long longValue = j - ((Long) this.f41288l.get(str)).longValue();
        this.f41288l.put(str, Long.valueOf(j));
        return longValue;
    }
}
