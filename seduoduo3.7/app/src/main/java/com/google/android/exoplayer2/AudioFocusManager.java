package com.google.android.exoplayer2;

import android.content.Context;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Handler;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.AudioFocusManager;
import com.google.android.exoplayer2.audio.AudioAttributes;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public final class AudioFocusManager {

    /* renamed from: a */
    public final AudioManager f13703a;

    /* renamed from: b */
    public final AudioFocusListener f13704b;
    @Nullable

    /* renamed from: c */
    public PlayerControl f13705c;
    @Nullable

    /* renamed from: d */
    public AudioAttributes f13706d;

    /* renamed from: f */
    public int f13708f;

    /* renamed from: h */
    public AudioFocusRequest f13710h;

    /* renamed from: i */
    public boolean f13711i;

    /* renamed from: g */
    public float f13709g = 1.0f;

    /* renamed from: e */
    public int f13707e = 0;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class AudioFocusListener implements AudioManager.OnAudioFocusChangeListener {

        /* renamed from: a */
        public final Handler f13712a;

        public AudioFocusListener(Handler handler) {
            this.f13712a = handler;
        }

        /* renamed from: a */
        public /* synthetic */ void m30796a(int i) {
            AudioFocusManager.this.m30807b(i);
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(final int i) {
            this.f13712a.post(new Runnable() { // from class: c.b.a.a.c
                @Override // java.lang.Runnable
                public final void run() {
                    AudioFocusManager.AudioFocusListener.this.m30796a(i);
                }
            });
        }
    }

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface PlayerCommand {
    }

    /* loaded from: classes.dex */
    public interface PlayerControl {
        /* renamed from: a */
        void mo30105a(float f);

        /* renamed from: d */
        void mo30102d(int i);
    }

    public AudioFocusManager(Context context, Handler handler, PlayerControl playerControl) {
        AudioManager audioManager = (AudioManager) context.getApplicationContext().getSystemService("audio");
        Assertions.m25717a(audioManager);
        this.f13703a = audioManager;
        this.f13705c = playerControl;
        this.f13704b = new AudioFocusListener(handler);
    }

    /* renamed from: b */
    public void m30806b(@Nullable AudioAttributes audioAttributes) {
        if (!Util.m25334a(this.f13706d, audioAttributes)) {
            this.f13706d = audioAttributes;
            this.f13708f = m30810a(audioAttributes);
            int i = this.f13708f;
            boolean z = true;
            if (!(i == 1 || i == 0)) {
                z = false;
            }
            Assertions.m25713a(z, "Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.");
        }
    }

    /* renamed from: c */
    public final void m30805c() {
        AudioFocusRequest audioFocusRequest = this.f13710h;
        if (audioFocusRequest != null) {
            this.f13703a.abandonAudioFocusRequest(audioFocusRequest);
        }
    }

    /* renamed from: d */
    public float m30803d() {
        return this.f13709g;
    }

    /* renamed from: e */
    public void m30801e() {
        this.f13705c = null;
        m30808b();
    }

    /* renamed from: f */
    public final int m30800f() {
        if (this.f13707e == 1) {
            return 1;
        }
        if ((Util.f19577a >= 26 ? m30798h() : m30799g()) == 1) {
            m30804c(1);
            return 1;
        }
        m30804c(0);
        return -1;
    }

    /* renamed from: g */
    public final int m30799g() {
        AudioManager audioManager = this.f13703a;
        AudioFocusListener audioFocusListener = this.f13704b;
        AudioAttributes audioAttributes = this.f13706d;
        Assertions.m25717a(audioAttributes);
        return audioManager.requestAudioFocus(audioFocusListener, Util.m25284c(audioAttributes.f14545e), this.f13708f);
    }

    /* renamed from: h */
    public final int m30798h() {
        AudioFocusRequest.Builder builder;
        if (this.f13710h == null || this.f13711i) {
            AudioFocusRequest audioFocusRequest = this.f13710h;
            if (audioFocusRequest == null) {
                builder = new AudioFocusRequest.Builder(this.f13708f);
            } else {
                builder = new AudioFocusRequest.Builder(audioFocusRequest);
            }
            boolean i = m30797i();
            AudioAttributes audioAttributes = this.f13706d;
            Assertions.m25717a(audioAttributes);
            this.f13710h = builder.setAudioAttributes(audioAttributes.m29889a()).setWillPauseWhenDucked(i).setOnAudioFocusChangeListener(this.f13704b).build();
            this.f13711i = false;
        }
        return this.f13703a.requestAudioFocus(this.f13710h);
    }

    /* renamed from: i */
    public final boolean m30797i() {
        AudioAttributes audioAttributes = this.f13706d;
        return audioAttributes != null && audioAttributes.f14543c == 1;
    }

    /* renamed from: a */
    public int m30809a(boolean z, int i) {
        if (m30802d(i)) {
            m30808b();
            return z ? 1 : -1;
        } else if (z) {
            return m30800f();
        } else {
            return -1;
        }
    }

    /* renamed from: d */
    public final boolean m30802d(int i) {
        return i == 1 || this.f13708f != 1;
    }

    /* renamed from: c */
    public final void m30804c(int i) {
        if (this.f13707e != i) {
            this.f13707e = i;
            float f = i == 3 ? 0.2f : 1.0f;
            if (this.f13709g != f) {
                this.f13709g = f;
                PlayerControl playerControl = this.f13705c;
                if (playerControl != null) {
                    playerControl.mo30105a(f);
                }
            }
        }
    }

    /* renamed from: a */
    public final void m30813a() {
        this.f13703a.abandonAudioFocus(this.f13704b);
    }

    /* renamed from: b */
    public final void m30808b() {
        if (this.f13707e != 0) {
            if (Util.f19577a >= 26) {
                m30805c();
            } else {
                m30813a();
            }
            m30804c(0);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: a */
    public static int m30810a(@Nullable AudioAttributes audioAttributes) {
        if (audioAttributes == null) {
            return 0;
        }
        int i = audioAttributes.f14545e;
        switch (i) {
            case 0:
                Log.m25592d("AudioFocusManager", "Specify a proper usage in the audio attributes for audio focus handling. Using AUDIOFOCUS_GAIN by default.");
                return 1;
            case 1:
            case 14:
                return 1;
            case 2:
            case 4:
                return 2;
            case 3:
                return 0;
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 12:
            case 13:
                break;
            case 11:
                if (audioAttributes.f14543c == 1) {
                    return 2;
                }
                break;
            case 15:
            default:
                StringBuilder sb = new StringBuilder(37);
                sb.append("Unidentified audio usage: ");
                sb.append(i);
                Log.m25592d("AudioFocusManager", sb.toString());
                return 0;
            case 16:
                return Util.f19577a >= 19 ? 4 : 2;
        }
        return 3;
    }

    /* renamed from: b */
    public final void m30807b(int i) {
        if (i == -3 || i == -2) {
            if (i == -2 || m30797i()) {
                m30812a(0);
                m30804c(2);
                return;
            }
            m30804c(3);
        } else if (i == -1) {
            m30812a(-1);
            m30808b();
        } else if (i != 1) {
            StringBuilder sb = new StringBuilder(38);
            sb.append("Unknown focus change type: ");
            sb.append(i);
            Log.m25592d("AudioFocusManager", sb.toString());
        } else {
            m30804c(1);
            m30812a(1);
        }
    }

    /* renamed from: a */
    public final void m30812a(int i) {
        PlayerControl playerControl = this.f13705c;
        if (playerControl != null) {
            playerControl.mo30102d(i);
        }
    }
}
