package com.google.android.exoplayer2.transformer;

import android.os.ParcelFileDescriptor;
import com.google.android.exoplayer2.Format;
import java.io.IOException;
import java.nio.ByteBuffer;

/* loaded from: classes7.dex */
interface Muxer {

    /* loaded from: classes7.dex */
    public interface Factory {
        /* renamed from: create */
        Muxer mo407create(ParcelFileDescriptor parcelFileDescriptor, String str) throws IOException;

        /* renamed from: create */
        Muxer mo408create(String str, String str2) throws IOException;

        boolean supportsOutputMimeType(String str);
    }

    int addTrack(Format format);

    void release(boolean z);

    boolean supportsSampleMimeType(String str);

    void writeSampleData(int i, ByteBuffer byteBuffer, boolean z, long j);
}
