package com;

import android.media.MediaMetadataRetriever;
import android.os.ParcelFileDescriptor;
import arm.rc;

/* compiled from: ۖۢۖۖۢۖۢۢۖۢۖۖۢۢۢۖۢۢۖۢۖۖۢۖۢۢۢۢۖۢ */
/* renamed from: com.nm */
/* loaded from: classes6.dex */
public final class C8552nm implements rc.f<ParcelFileDescriptor> {
    /* renamed from: a */
    public void m42154a(MediaMetadataRetriever mediaMetadataRetriever, Object obj) {
        mediaMetadataRetriever.setDataSource(((ParcelFileDescriptor) obj).getFileDescriptor());
    }
}
