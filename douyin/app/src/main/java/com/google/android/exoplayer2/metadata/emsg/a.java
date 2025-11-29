package com.google.android.exoplayer2.metadata.emsg;

import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.c;
import com.google.android.exoplayer2.util.b0;
import com.google.android.exoplayer2.util.q;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* compiled from: EventMessageDecoder.java */
/* loaded from: classes.dex */
public final class a implements com.google.android.exoplayer2.metadata.a {
    @Override // com.google.android.exoplayer2.metadata.a
    public Metadata a(c cVar) {
        ByteBuffer byteBuffer = cVar.q0;
        byte[] array = byteBuffer.array();
        int limit = byteBuffer.limit();
        q qVar = new q(array, limit);
        String u = qVar.u();
        String u2 = qVar.u();
        long z = qVar.z();
        return new Metadata(new EventMessage(u, u2, b0.c(qVar.z(), 1000L, z), qVar.z(), Arrays.copyOfRange(array, qVar.c(), limit), b0.c(qVar.z(), 1000000L, z)));
    }
}
