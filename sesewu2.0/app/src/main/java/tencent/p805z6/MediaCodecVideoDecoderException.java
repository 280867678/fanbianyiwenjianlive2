package tencent.p805z6;

import android.view.Surface;
import tencent.p494p5.MediaCodecDecoderException;
import tencent.p494p5.MediaCodecInfo;

/* renamed from: tencent.z6.r */
/* loaded from: classes.dex */
public class MediaCodecVideoDecoderException extends MediaCodecDecoderException {
    public final boolean isSurfaceValid;
    public final int surfaceIdentityHashCode;

    public MediaCodecVideoDecoderException(Throwable th, MediaCodecInfo tVar, Surface surface) {
        super(th, tVar);
        this.surfaceIdentityHashCode = System.identityHashCode(surface);
        this.isSurfaceValid = surface == null || surface.isValid();
    }
}
