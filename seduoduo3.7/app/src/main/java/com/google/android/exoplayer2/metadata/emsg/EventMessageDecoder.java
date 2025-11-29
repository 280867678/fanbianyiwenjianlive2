package com.google.android.exoplayer2.metadata.emsg;

import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.MetadataInputBuffer;
import com.google.android.exoplayer2.metadata.SimpleMetadataDecoder;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class EventMessageDecoder extends SimpleMetadataDecoder {
    @Override // com.google.android.exoplayer2.metadata.SimpleMetadataDecoder
    /* renamed from: a */
    public Metadata mo28454a(MetadataInputBuffer metadataInputBuffer, ByteBuffer byteBuffer) {
        return new Metadata(m28491a(new ParsableByteArray(byteBuffer.array(), byteBuffer.limit())));
    }

    /* renamed from: a */
    public EventMessage m28491a(ParsableByteArray parsableByteArray) {
        String t = parsableByteArray.m25484t();
        Assertions.m25717a(t);
        String str = t;
        String t2 = parsableByteArray.m25484t();
        Assertions.m25717a(t2);
        return new EventMessage(str, t2, parsableByteArray.m25485s(), parsableByteArray.m25485s(), Arrays.copyOfRange(parsableByteArray.m25506c(), parsableByteArray.m25504d(), parsableByteArray.m25502e()));
    }
}
