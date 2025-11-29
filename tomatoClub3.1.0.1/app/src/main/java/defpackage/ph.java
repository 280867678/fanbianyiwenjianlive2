package defpackage;

import android.content.Context;
import android.media.SoundPool;
import android.os.Handler;
import com.luck.picture.lib.R$raw;

/* compiled from: VoiceUtils.java */
/* renamed from: ph  reason: default package */
/* loaded from: classes.dex */
public class ph {
    private static SoundPool a;
    private static int b;

    /* compiled from: VoiceUtils.java */
    /* renamed from: ph$a */
    /* loaded from: classes.dex */
    static class a implements Runnable {
        final /* synthetic */ boolean a;

        a(boolean z) {
            this.a = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            ph.a(this.a, ph.a);
        }
    }

    public static void a(Context context, boolean z) {
        if (a == null) {
            a = new SoundPool(1, 4, 0);
            b = a.load(context, R$raw.music, 1);
        }
        new Handler().postDelayed(new a(z), 20L);
    }

    public static void a(boolean z, SoundPool soundPool) {
        if (z) {
            soundPool.play(b, 0.1f, 0.5f, 0, 1, 1.0f);
        }
    }
}
