package tencent.p805z6;

import android.os.Handler;
import java.util.Objects;
import tencent.p679v4.Format;
import tencent.p803z4.DecoderCounters;
import tencent.p803z4.DecoderReuseEvaluation;

/* renamed from: tencent.z6.y */
/* loaded from: classes.dex */
public interface VideoRendererEventListener {

    /* compiled from: VideoRendererEventListener.java */
    /* renamed from: tencent.z6.y$a */
    /* loaded from: classes.dex */
    public static final class C7192a {

        /* renamed from: a */
        public final Handler f27376a;

        /* renamed from: b */
        public final VideoRendererEventListener f27377b;

        public C7192a(Handler handler, VideoRendererEventListener yVar) {
            if (yVar != null) {
                Objects.requireNonNull(handler);
            } else {
                handler = null;
            }
            this.f27376a = handler;
            this.f27377b = yVar;
        }
    }

    default void onDroppedFrames(int i, long j) {
    }

    default void onRenderedFirstFrame(Object obj, long j) {
    }

    default void onVideoCodecError(Exception exc) {
    }

    default void onVideoDecoderInitialized(String str, long j, long j2) {
    }

    default void onVideoDecoderReleased(String str) {
    }

    default void onVideoDisabled(DecoderCounters dVar) {
    }

    default void onVideoEnabled(DecoderCounters dVar) {
    }

    default void onVideoFrameProcessingOffset(long j, int i) {
    }

    @Deprecated
    default void onVideoInputFormatChanged(Format y0Var) {
    }

    default void onVideoInputFormatChanged(Format y0Var, DecoderReuseEvaluation gVar) {
    }

    default void onVideoSizeChanged(VideoSize zVar) {
    }
}
