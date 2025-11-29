package com;

import android.content.res.AssetFileDescriptor;
import android.media.MediaMetadataRetriever;
import arm.rc;

/* compiled from: ۖۖۖۢۖۢۖۢۖۖۖۢۖۢۢۢۖۢۢۢۢۢۖۖۖۢۢۖۖۢ */
/* renamed from: com.nj */
/* loaded from: classes6.dex */
public final class C8549nj implements rc.f<AssetFileDescriptor> {
    public /* synthetic */ C8549nj(C8546ng ngVar) {
    }

    /* renamed from: a */
    public void m42156a(MediaMetadataRetriever mediaMetadataRetriever, Object obj) {
        AssetFileDescriptor assetFileDescriptor = (AssetFileDescriptor) obj;
        mediaMetadataRetriever.setDataSource(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), assetFileDescriptor.getLength());
    }
}
