package androidx.media;

import android.media.AudioManager;
import android.os.Handler;
import android.os.Message;
import androidx.core.util.ObjectsCompat;
import androidx.media.AudioAttributesCompat;

/* loaded from: classes.dex */
public class AudioFocusRequestCompat {

    /* renamed from: a */
    public static final AudioAttributesCompat f4770a = new AudioAttributesCompat.Builder().m38092b(1).m38094a();

    /* renamed from: b */
    public final int f4771b;

    /* renamed from: c */
    public final AudioManager.OnAudioFocusChangeListener f4772c;

    /* renamed from: d */
    public final Handler f4773d;

    /* renamed from: e */
    public final AudioAttributesCompat f4774e;

    /* renamed from: f */
    public final boolean f4775f;

    /* loaded from: classes.dex */
    public static final class Builder {
    }

    /* loaded from: classes.dex */
    private static class OnAudioFocusChangeListenerHandlerCompat implements Handler.Callback, AudioManager.OnAudioFocusChangeListener {

        /* renamed from: a */
        public final Handler f4776a;

        /* renamed from: b */
        public final AudioManager.OnAudioFocusChangeListener f4777b;

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 2782386) {
                return false;
            }
            this.f4777b.onAudioFocusChange(message.arg1);
            return true;
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(int i) {
            Handler handler = this.f4776a;
            handler.sendMessage(Message.obtain(handler, 2782386, i, 0));
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AudioFocusRequestCompat)) {
            return false;
        }
        AudioFocusRequestCompat audioFocusRequestCompat = (AudioFocusRequestCompat) obj;
        return this.f4771b == audioFocusRequestCompat.f4771b && this.f4775f == audioFocusRequestCompat.f4775f && ObjectsCompat.m39792a(this.f4772c, audioFocusRequestCompat.f4772c) && ObjectsCompat.m39792a(this.f4773d, audioFocusRequestCompat.f4773d) && ObjectsCompat.m39792a(this.f4774e, audioFocusRequestCompat.f4774e);
    }

    public int hashCode() {
        return ObjectsCompat.m39790a(Integer.valueOf(this.f4771b), this.f4772c, this.f4773d, this.f4774e, Boolean.valueOf(this.f4775f));
    }
}
