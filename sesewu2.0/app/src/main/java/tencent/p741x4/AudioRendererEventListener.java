package tencent.p741x4;

import android.os.Handler;
import java.util.Objects;
import tencent.p679v4.Format;
import tencent.p741x4.AudioRendererEventListener;
import tencent.p774y6.C6958m0;
import tencent.p803z4.DecoderCounters;
import tencent.p803z4.DecoderReuseEvaluation;

/* renamed from: tencent.x4.s */
/* loaded from: classes.dex */
public interface AudioRendererEventListener {

    /* compiled from: AudioRendererEventListener.java */
    /* renamed from: tencent.x4.s$a */
    /* loaded from: classes.dex */
    public static final class C6707a {

        /* renamed from: a */
        public final Handler f25055a;

        /* renamed from: b */
        public final AudioRendererEventListener f25056b;

        public C6707a(Handler handler, AudioRendererEventListener sVar) {
            if (sVar != null) {
                Objects.requireNonNull(handler);
            } else {
                handler = null;
            }
            this.f25055a = handler;
            this.f25056b = sVar;
        }

        /* renamed from: a */
        public void m1425a(final DecoderCounters dVar) {
            synchronized (dVar) {
            }
            Handler handler = this.f25055a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: tencent.x4.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        AudioRendererEventListener.C6707a aVar = AudioRendererEventListener.C6707a.this;
                        DecoderCounters dVar2 = dVar;
                        Objects.requireNonNull(aVar);
                        synchronized (dVar2) {
                        }
                        AudioRendererEventListener sVar = aVar.f25056b;
                        int i = C6958m0.f26345a;
                        sVar.onAudioDisabled(dVar2);
                    }
                });
            }
        }
    }

    default void onAudioCodecError(Exception exc) {
    }

    default void onAudioDecoderInitialized(String str, long j, long j2) {
    }

    default void onAudioDecoderReleased(String str) {
    }

    default void onAudioDisabled(DecoderCounters dVar) {
    }

    default void onAudioEnabled(DecoderCounters dVar) {
    }

    @Deprecated
    default void onAudioInputFormatChanged(Format y0Var) {
    }

    default void onAudioInputFormatChanged(Format y0Var, DecoderReuseEvaluation gVar) {
    }

    default void onAudioPositionAdvancing(long j) {
    }

    default void onAudioSinkError(Exception exc) {
    }

    default void onAudioUnderrun(int i, long j, long j2) {
    }

    default void onSkipSilenceEnabledChanged(boolean z) {
    }
}
