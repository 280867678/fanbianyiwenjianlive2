package com.google.android.exoplayer2.metadata.emsg;

import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.MetadataDecoder;
import com.google.android.exoplayer2.metadata.MetadataInputBuffer;
import com.google.android.exoplayer2.util.C2855ab;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* renamed from: com.google.android.exoplayer2.metadata.emsg.a */
/* loaded from: classes.dex */
public final class EventMessageDecoder implements MetadataDecoder {
    @Override // com.google.android.exoplayer2.metadata.MetadataDecoder
    /* renamed from: a */
    public Metadata mo25035a(MetadataInputBuffer cVar) {
        ByteBuffer byteBuffer = cVar.f15695e;
        byte[] array = byteBuffer.array();
        int limit = byteBuffer.limit();
        ParsableByteArray qVar = new ParsableByteArray(array, limit);
        String D = qVar.m22788D();
        String D2 = qVar.m22788D();
        long q = qVar.m22758q();
        return new Metadata(new EventMessage(D, D2, C2855ab.m22916d(qVar.m22758q(), 1000L, q), qVar.m22758q(), Arrays.copyOfRange(array, qVar.m22774d(), limit), C2855ab.m22916d(qVar.m22758q(), 1000000L, q)));
    }
}
