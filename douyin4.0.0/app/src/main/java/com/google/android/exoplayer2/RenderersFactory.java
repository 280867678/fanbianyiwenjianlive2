package com.google.android.exoplayer2;

import android.os.Handler;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.audio.AudioRendererEventListener;
import com.google.android.exoplayer2.drm.DrmSessionManager;
import com.google.android.exoplayer2.drm.FrameworkMediaCrypto;
import com.google.android.exoplayer2.metadata.MetadataOutput;
import com.google.android.exoplayer2.text.TextOutput;
import com.google.android.exoplayer2.video.VideoRendererEventListener;

/* renamed from: com.google.android.exoplayer2.z */
/* loaded from: classes.dex */
public interface RenderersFactory {
    /* renamed from: a */
    Renderer[] mo22579a(Handler handler, VideoRendererEventListener fVar, AudioRendererEventListener dVar, TextOutput hVar, MetadataOutput dVar2, @Nullable DrmSessionManager<FrameworkMediaCrypto> dVar3);
}
