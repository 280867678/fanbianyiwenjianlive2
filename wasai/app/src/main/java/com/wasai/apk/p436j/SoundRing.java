package com.wasai.apk.p436j;

import android.media.MediaPlayer;
import com.wasai.apk.R;
import com.wasai.apk.base.AppManager;

/* renamed from: com.wasai.apk.j.q */
/* loaded from: classes2.dex */
public class SoundRing {

    /* renamed from: a */
    private MediaPlayer f23073a;

    /* renamed from: b */
    private int f23074b;

    public SoundRing(int i) {
        this.f23074b = R.raw.call_come;
        this.f23074b = i;
    }

    public SoundRing() {
        this.f23074b = R.raw.call_come;
    }

    /* renamed from: a */
    public final void m3832a() {
        MediaPlayer mediaPlayer = this.f23073a;
        if (mediaPlayer == null || !mediaPlayer.isPlaying()) {
            try {
                if (this.f23073a == null) {
                    this.f23073a = MediaPlayer.create(AppManager.m4489h(), this.f23074b);
                    this.f23073a.setLooping(true);
                    this.f23073a.start();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: b */
    public final void m3831b() {
        MediaPlayer mediaPlayer = this.f23073a;
        if (mediaPlayer != null) {
            mediaPlayer.release();
            this.f23073a = null;
        }
    }
}
