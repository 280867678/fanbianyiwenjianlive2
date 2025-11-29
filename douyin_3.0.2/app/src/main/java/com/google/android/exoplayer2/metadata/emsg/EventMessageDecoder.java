package com.google.android.exoplayer2.metadata.emsg;

import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.MetadataDecoder;
import com.google.android.exoplayer2.metadata.MetadataInputBuffer;
import com.google.android.exoplayer2.util.C2493ab;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* renamed from: com.google.android.exoplayer2.metadata.emsg.a */
/* loaded from: classes.dex */
public final class EventMessageDecoder implements MetadataDecoder {
    @Override // com.google.android.exoplayer2.metadata.MetadataDecoder
    /* renamed from: a */
    public Metadata mo22450a(MetadataInputBuffer cVar) {
        ByteBuffer byteBuffer = cVar.f13669e;
        byte[] array = byteBuffer.array();
        int limit = byteBuffer.limit();
        ParsableByteArray qVar = new ParsableByteArray(array, limit);
        String D = qVar.m20203D();
        String D2 = qVar.m20203D();
        long q = qVar.m20173q();
        return new Metadata(new EventMessage(D, D2, C2493ab.m20331d(qVar.m20173q(), 1000L, q), qVar.m20173q(), Arrays.copyOfRange(array, qVar.m20189d(), limit), C2493ab.m20331d(qVar.m20173q(), 1000000L, q)));
    }
}
