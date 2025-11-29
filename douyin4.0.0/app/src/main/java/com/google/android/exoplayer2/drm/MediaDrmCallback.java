package com.google.android.exoplayer2.drm;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.drm.ExoMediaDrm;
import java.util.UUID;

/* renamed from: com.google.android.exoplayer2.drm.l */
/* loaded from: classes.dex */
public interface MediaDrmCallback {
    /* renamed from: a */
    byte[] mo25858a(UUID uuid, ExoMediaDrm.AbstractC2495d dVar, @Nullable String str) throws Exception;

    /* renamed from: a */
    byte[] mo25857a(UUID uuid, ExoMediaDrm.AbstractC2499h hVar) throws Exception;
}
