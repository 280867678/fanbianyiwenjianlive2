package com.google.android.exoplayer2;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.os.Handler;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.StreamVolumeManager;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;

/* loaded from: classes.dex */
public final class StreamVolumeManager {

    /* renamed from: a */
    public final Context f14313a;

    /* renamed from: b */
    public final Handler f14314b;

    /* renamed from: c */
    public final Listener f14315c;

    /* renamed from: d */
    public final AudioManager f14316d;
    @Nullable

    /* renamed from: e */
    public VolumeChangeReceiver f14317e;

    /* renamed from: f */
    public int f14318f = 3;

    /* renamed from: g */
    public int f14319g;

    /* renamed from: h */
    public boolean f14320h;

    /* loaded from: classes.dex */
    public interface Listener {
        /* renamed from: a */
        void mo30091a(int i, boolean z);

        /* renamed from: c */
        void mo30090c(int i);
    }

    /* loaded from: classes.dex */
    private final class VolumeChangeReceiver extends BroadcastReceiver {
        public VolumeChangeReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Handler handler = StreamVolumeManager.this.f14314b;
            final StreamVolumeManager streamVolumeManager = StreamVolumeManager.this;
            handler.post(new Runnable() { // from class: c.b.a.a.M
                @Override // java.lang.Runnable
                public final void run() {
                    StreamVolumeManager.this.m30092d();
                }
            });
        }
    }

    public StreamVolumeManager(Context context, Handler handler, Listener listener) {
        this.f14313a = context.getApplicationContext();
        this.f14314b = handler;
        this.f14315c = listener;
        AudioManager audioManager = (AudioManager) this.f14313a.getSystemService("audio");
        Assertions.m25712b(audioManager);
        this.f14316d = audioManager;
        this.f14319g = m30095b(this.f14316d, this.f14318f);
        this.f14320h = m30098a(this.f14316d, this.f14318f);
        VolumeChangeReceiver volumeChangeReceiver = new VolumeChangeReceiver();
        try {
            this.f14313a.registerReceiver(volumeChangeReceiver, new IntentFilter("android.media.VOLUME_CHANGED_ACTION"));
            this.f14317e = volumeChangeReceiver;
        } catch (RuntimeException e) {
            Log.m25595b("StreamVolumeManager", "Error registering stream volume receiver", e);
        }
    }

    /* renamed from: c */
    public void m30093c() {
        VolumeChangeReceiver volumeChangeReceiver = this.f14317e;
        if (volumeChangeReceiver != null) {
            try {
                this.f14313a.unregisterReceiver(volumeChangeReceiver);
            } catch (RuntimeException e) {
                Log.m25595b("StreamVolumeManager", "Error unregistering stream volume receiver", e);
            }
            this.f14317e = null;
        }
    }

    /* renamed from: d */
    public final void m30092d() {
        int b = m30095b(this.f14316d, this.f14318f);
        boolean a = m30098a(this.f14316d, this.f14318f);
        if (this.f14319g != b || this.f14320h != a) {
            this.f14319g = b;
            this.f14320h = a;
            this.f14315c.mo30091a(b, a);
        }
    }

    /* renamed from: a */
    public void m30099a(int i) {
        if (this.f14318f != i) {
            this.f14318f = i;
            m30092d();
            this.f14315c.mo30090c(i);
        }
    }

    /* renamed from: b */
    public int m30096b() {
        if (Util.f19577a >= 28) {
            return this.f14316d.getStreamMinVolume(this.f14318f);
        }
        return 0;
    }

    /* renamed from: b */
    public static int m30095b(AudioManager audioManager, int i) {
        try {
            return audioManager.getStreamVolume(i);
        } catch (RuntimeException e) {
            StringBuilder sb = new StringBuilder(60);
            sb.append("Could not retrieve stream volume for stream type ");
            sb.append(i);
            Log.m25595b("StreamVolumeManager", sb.toString(), e);
            return audioManager.getStreamMaxVolume(i);
        }
    }

    /* renamed from: a */
    public int m30100a() {
        return this.f14316d.getStreamMaxVolume(this.f14318f);
    }

    /* renamed from: a */
    public static boolean m30098a(AudioManager audioManager, int i) {
        if (Util.f19577a >= 23) {
            return audioManager.isStreamMute(i);
        }
        return m30095b(audioManager, i) == 0;
    }
}
