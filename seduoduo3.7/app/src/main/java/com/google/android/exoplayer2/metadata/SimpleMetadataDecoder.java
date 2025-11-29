package com.google.android.exoplayer2.metadata;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Assertions;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public abstract class SimpleMetadataDecoder implements MetadataDecoder {
    @Override // com.google.android.exoplayer2.metadata.MetadataDecoder
    @Nullable
    /* renamed from: a */
    public final Metadata mo28493a(MetadataInputBuffer metadataInputBuffer) {
        ByteBuffer byteBuffer = metadataInputBuffer.f14851c;
        Assertions.m25717a(byteBuffer);
        ByteBuffer byteBuffer2 = byteBuffer;
        Assertions.m25714a(byteBuffer2.position() == 0 && byteBuffer2.hasArray() && byteBuffer2.arrayOffset() == 0);
        if (metadataInputBuffer.m29595e()) {
            return null;
        }
        return mo28454a(metadataInputBuffer, byteBuffer2);
    }

    @Nullable
    /* renamed from: a */
    public abstract Metadata mo28454a(MetadataInputBuffer metadataInputBuffer, ByteBuffer byteBuffer);
}
