package com.google.android.exoplayer2.drm;

import android.support.annotation.Nullable;
import com.google.android.exoplayer2.drm.f;
import java.util.UUID;

/* compiled from: MediaDrmCallback.java */
/* loaded from: classes.dex */
public interface h {
    byte[] a(UUID uuid, f.a aVar, @Nullable String str) throws Exception;

    byte[] a(UUID uuid, f.d dVar) throws Exception;
}
