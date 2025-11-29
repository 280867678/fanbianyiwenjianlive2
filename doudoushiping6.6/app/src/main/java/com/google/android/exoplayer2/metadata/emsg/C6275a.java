package com.google.android.exoplayer2.metadata.emsg;

import com.google.android.exoplayer2.metadata.AbstractC6267a;
import com.google.android.exoplayer2.metadata.C6270c;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.util.C6812ad;
import com.google.android.exoplayer2.util.C6836r;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* renamed from: com.google.android.exoplayer2.metadata.emsg.a */
/* loaded from: classes4.dex */
public final class C6275a implements AbstractC6267a {
    @Override // com.google.android.exoplayer2.metadata.AbstractC6267a
    /* renamed from: a */
    public Metadata mo49851a(C6270c cVar) {
        ByteBuffer byteBuffer = cVar.f17825e;
        byte[] array = byteBuffer.array();
        int limit = byteBuffer.limit();
        C6836r rVar = new C6836r(array, limit);
        String D = rVar.m47609D();
        String D2 = rVar.m47609D();
        long q = rVar.m47579q();
        return new Metadata(new EventMessage(D, D2, C6812ad.m47739d(rVar.m47579q(), 1000L, q), rVar.m47579q(), Arrays.copyOfRange(array, rVar.m47595d(), limit), C6812ad.m47739d(rVar.m47579q(), 1000000L, q)));
    }
}
