package com.one.tomato.utils;

import android.content.Context;
import android.net.TrafficStats;
import android.os.Handler;
import android.os.Message;
import android.support.v4.media.session.PlaybackStateCompat;
import com.amazonaws.services.s3.model.InstructionFileId;
import java.util.Timer;
import java.util.TimerTask;

/* compiled from: NetWorkSpeedUtils.java */
/* loaded from: classes2.dex */
public class r {
    private Handler a;
    private long c = 0;
    private long d = 0;
    TimerTask e = new a();
    private Timer b = new Timer();

    /* compiled from: NetWorkSpeedUtils.java */
    /* loaded from: classes2.dex */
    class a extends TimerTask {
        a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            r.this.c();
        }
    }

    public r(Context context, Handler handler) {
        this.a = handler;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        String str;
        long totalRxBytes = TrafficStats.getTotalRxBytes();
        long currentTimeMillis = System.currentTimeMillis();
        long j = currentTimeMillis - this.d;
        if (j <= 0) {
            str = "0B/s";
        } else {
            long j2 = ((totalRxBytes - this.c) * 1000) / j;
            if (j2 < 1000) {
                str = j2 + "B/s";
            } else if (j2 < 1024000) {
                String valueOf = String.valueOf(j2 % 1024);
                long j3 = j2 / 1024;
                if (valueOf.length() > 1) {
                    valueOf = valueOf.substring(0, 1);
                }
                str = j3 + InstructionFileId.DOT + valueOf + "K/s";
            } else {
                String valueOf2 = String.valueOf(j2 % PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED);
                long j4 = (j2 / 1024) / 1024;
                if (valueOf2.length() > 1) {
                    valueOf2 = valueOf2.substring(0, 1);
                }
                str = j4 + InstructionFileId.DOT + valueOf2 + "M/s";
            }
        }
        this.d = currentTimeMillis;
        this.c = totalRxBytes;
        Message message = new Message();
        message.what = 10241;
        message.obj = str;
        Handler handler = this.a;
        if (handler != null) {
            handler.sendMessage(message);
        }
    }

    public void b() {
        this.c = TrafficStats.getTotalRxBytes();
        this.d = System.currentTimeMillis();
        this.b.schedule(this.e, 1000L, 1000L);
    }

    public void a() {
        TimerTask timerTask = this.e;
        if (timerTask != null) {
            timerTask.cancel();
            this.e = null;
        }
        this.b = null;
        this.a = null;
    }
}
