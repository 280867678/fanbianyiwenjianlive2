package com.tencent.avroom;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.tencent.liteav.avprotocol.TXCAVProtocol;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.module.TXCStatus;
import com.tencent.liteav.basic.module.a;
import com.tencent.liteav.c;
import com.tencent.liteav.d;
import com.tencent.liteav.h;
import com.tencent.rtmp.TXLiveConstants;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Timer;
import java.util.TimerTask;

/* compiled from: DataCollectionPusher.java */
/* loaded from: classes3.dex */
public class b extends a {
    private static String d = "DataCollectionPusher";

    /* renamed from: a  reason: collision with root package name */
    private Context f687a;

    /* renamed from: b  reason: collision with root package name */
    private long f688b;
    private d e;
    private TXCAVRoomLisenter f;
    private Timer h;
    private WeakReference<TXCAVProtocol> j;
    private Handler c = new Handler(Looper.getMainLooper());
    private TimerTask g = null;
    private WeakReference<c> i = null;
    private HashMap k = new HashMap(100);
    private HashMap l = new HashMap(100);
    private HashMap m = new HashMap(100);

    public b(int i, long j, Context context, h hVar) {
        this.e = null;
        this.f687a = context.getApplicationContext();
        this.f688b = j;
        setID("" + j);
        this.e = new d(this.f687a);
        this.e.a(hVar.c);
        this.e.b(hVar.q);
        this.e.a(hVar.f1192a, hVar.f1193b);
        this.e.d("" + j);
        d dVar = this.e;
        dVar.a("rtmp://0.livepush.myqcloud.com/live/" + ("" + i + "_" + j));
        TXCLog.w(d, "stream_id = " + j);
    }

    public void a(TXCAVRoomLisenter tXCAVRoomLisenter) {
        this.f = tXCAVRoomLisenter;
    }

    public void a(c cVar) {
        this.i = new WeakReference<>(cVar);
    }

    public void a(TXCAVProtocol tXCAVProtocol) {
        this.j = new WeakReference<>(tXCAVProtocol);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Bundle d() {
        Bundle bundle = new Bundle();
        bundle.putLong("myid", this.f688b);
        bundle.putCharSequence("CPU_USAGE", (((Long) this.k.get("u32_app_cpu_usage")).intValue() / 10) + "/" + (((Long) this.k.get("u32_cpu_usage")).intValue() / 10) + "%");
        bundle.putInt("VIDEO_WIDTH", a("VIDEO_WIDTH"));
        bundle.putInt("VIDEO_HEIGHT", a("VIDEO_HEIGHT"));
        bundle.putInt("NET_SPEED", a("u32_avg_net_speed"));
        bundle.putInt("VIDEO_FPS", a("u32_fps"));
        bundle.putInt("DROP_SIZE", a("video_drop"));
        bundle.putInt("VIDEO_BITRATE", a("u32_avg_video_bitrate"));
        bundle.putInt("AUDIO_BITRATE", a("u32_avg_audio_bitrate"));
        bundle.putInt("CODEC_CACHE", a("u32_avg_cache_size"));
        bundle.putString(TXLiveConstants.NET_STATUS_AUDIO_INFO, (String) this.k.get("AUDIO_INFO"));
        bundle.putCharSequence("SERVER_IP", (String) this.k.get("u32_server_ip"));
        bundle.putInt("qos_video_bitrate", a("qos_video_bitrate"));
        int a2 = a("u32_fps");
        if (a2 == 0) {
            a2 = 15;
        }
        bundle.putInt(TXLiveConstants.NET_STATUS_VIDEO_GOP, (int) ((((a(TXLiveConstants.NET_STATUS_VIDEO_GOP) * 10) / a2) / 10.0f) + 0.5d));
        return bundle;
    }

    private int a(String str) {
        Number number = (Number) this.k.get(str);
        if (number != null) {
            return number.intValue();
        }
        return 0;
    }

    public void a() {
        TimerTask timerTask = this.g;
        if (timerTask != null) {
            timerTask.cancel();
        }
        this.e.a();
        this.h = new Timer(true);
        this.g = new TimerTask() { // from class: com.tencent.avroom.b.1
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                c cVar;
                TXCAVProtocol tXCAVProtocol;
                if (!(b.this.j == null || (tXCAVProtocol = (TXCAVProtocol) b.this.j.get()) == null)) {
                    TXCAVProtocol.UploadStats uploadStats = tXCAVProtocol.getUploadStats();
                    b.this.a(uploadStats, 2000L);
                    b.this.setStatusValue(7012, String.valueOf(uploadStats.serverIP));
                }
                if (!(b.this.i == null || (cVar = (c) b.this.i.get()) == null)) {
                    b.this.k.put("VIDEO_WIDTH", Long.valueOf(cVar.b()));
                    b.this.k.put("VIDEO_HEIGHT", Long.valueOf(cVar.c()));
                }
                if (!(b.this.i == null || b.this.i.get() == null)) {
                    b.this.k.put("AUDIO_INFO", ((c) b.this.i.get()).d());
                    b.this.k.put(TXLiveConstants.NET_STATUS_VIDEO_GOP, Integer.valueOf(TXCStatus.d(((c) b.this.i.get()).getID(), 4003)));
                }
                int[] a2 = com.tencent.liteav.basic.util.b.a();
                b.this.k.put("u32_app_cpu_usage", Long.valueOf(a2[0]));
                b.this.k.put("u32_cpu_usage", Long.valueOf(a2[1]));
                b.this.k.put("u32_fps", Long.valueOf((long) TXCStatus.e(b.this.getID(), 4001)));
                String str = b.d;
                Log.i(str, "run: kAvgVideoBitrate" + Long.valueOf(TXCStatus.d(b.this.getID(), 4002)));
                final Bundle d2 = b.this.d();
                b.this.c.post(new Runnable() { // from class: com.tencent.avroom.b.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (b.this.f != null) {
                            b.this.f.onAVRoomStatus(b.this.f688b, d2);
                        }
                    }
                });
                b bVar = b.this;
                bVar.setStatusValue(7002, bVar.k.get("u32_avg_audio_bitrate"));
                b bVar2 = b.this;
                bVar2.setStatusValue(7001, bVar2.k.get("u32_avg_video_bitrate"));
                b bVar3 = b.this;
                bVar3.setStatusValue(7004, bVar3.k.get("u32_avg_net_speed_audio"));
                b bVar4 = b.this;
                bVar4.setStatusValue(7003, bVar4.k.get("u32_avg_net_speed_video"));
                b bVar5 = b.this;
                bVar5.setStatusValue(7005, bVar5.k.get("u32_avg_cache_size"));
                b bVar6 = b.this;
                bVar6.setStatusValue(7007, bVar6.k.get("video_drop"));
                b bVar7 = b.this;
                bVar7.setStatusValue(7007, bVar7.k.get("video_drop"));
                if (b.this.e != null) {
                    b.this.e.e();
                }
            }
        };
        this.h.schedule(this.g, 0L, 2000L);
    }

    public void b() {
        Timer timer = this.h;
        if (timer != null) {
            timer.cancel();
            this.h = null;
        }
        d dVar = this.e;
        if (dVar != null) {
            dVar.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(TXCAVProtocol.UploadStats uploadStats, long j) {
        if (uploadStats != null && j != 0) {
            long j2 = j * 1024;
            this.k.put("u32_avg_video_bitrate", Long.valueOf(((a("u32_avg_video_bitrate", uploadStats.inVideoBytes) * 8) * 1000) / j2));
            this.k.put("u32_avg_audio_bitrate", Long.valueOf(((a("u32_avg_audio_bitrate", uploadStats.inAudioBytes) * 8) * 1000) / j2));
            long a2 = a("VIDEO_BITRATE", uploadStats.outVideoBytes);
            long a3 = a("AUDIO_BITRATE", uploadStats.outAudioBytes);
            this.k.put("u32_avg_net_speed_video", Long.valueOf(((a2 * 8) * 1000) / j2));
            this.k.put("u32_avg_net_speed_audio", Long.valueOf(((a3 * 8) * 1000) / j2));
            this.k.put("u32_avg_net_speed", Long.valueOf((((a3 + a2) * 8) * 1000) / j2));
            this.k.put("u32_avg_cache_size", Long.valueOf(uploadStats.videoCacheLen));
            this.k.put("video_drop", Long.valueOf(uploadStats.videoDropCount));
            this.k.put("u32_server_ip", uploadStats.serverIP);
            long j3 = uploadStats.dnsTS;
            if (j3 != -1) {
                this.k.put("u32_dns_time", Long.valueOf(j3 - uploadStats.startTS));
            } else {
                this.k.put("u32_dns_time", Long.valueOf(j3));
            }
            long j4 = uploadStats.connTS;
            if (j4 != -1) {
                this.k.put("u32_connect_server_time", Long.valueOf(j4 - uploadStats.startTS));
            } else {
                this.k.put("u32_connect_server_time", Long.valueOf(j4));
            }
            this.k.put("u32_channel_type", Long.valueOf(uploadStats.channelType));
            this.k.put("u64_timestamp", Long.valueOf(uploadStats.startTS));
        }
    }

    private long a(String str, long j) {
        if (!this.m.containsKey(str)) {
            this.m.put(str, 0L);
        }
        if (!this.l.containsKey(str)) {
            this.l.put(str, 0L);
        }
        if (((Long) this.l.get(str)).longValue() > j) {
            HashMap hashMap = this.m;
            hashMap.put(str, Long.valueOf(((Long) hashMap.get(str)).longValue() + j));
            this.l.put(str, Long.valueOf(j));
            return j;
        }
        long longValue = j - ((Long) this.l.get(str)).longValue();
        this.l.put(str, Long.valueOf(j));
        return longValue;
    }
}
