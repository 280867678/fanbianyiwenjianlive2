package p067e.p170j.p171a.p172a.p190o0.p191f;

import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.emsg.EventMessage;
import java.nio.ByteBuffer;
import java.util.Arrays;
import p067e.p170j.p171a.p172a.p190o0.MetadataDecoder;
import p067e.p170j.p171a.p172a.p190o0.MetadataInputBuffer;
import p067e.p170j.p171a.p172a.p219w0.Assertions;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;
import p067e.p170j.p171a.p172a.p219w0.ParsableByteArray;

/* renamed from: e.j.a.a.o0.f.a */
/* loaded from: classes.dex */
public final class EventMessageDecoder implements MetadataDecoder {
    @Override // p067e.p170j.p171a.p172a.p190o0.MetadataDecoder
    /* renamed from: a */
    public Metadata mo7722a(MetadataInputBuffer cVar) {
        ByteBuffer byteBuffer = cVar.f13668d;
        byte[] array = byteBuffer.array();
        int limit = byteBuffer.limit();
        ParsableByteArray vVar = new ParsableByteArray(array, limit);
        String r = vVar.m6101r();
        Assertions.m6345a(r);
        String str = r;
        String r2 = vVar.m6101r();
        Assertions.m6345a(r2);
        String str2 = r2;
        long w = vVar.m6096w();
        return new Metadata(new EventMessage(str, str2, C4643i0.m6232c(vVar.m6096w(), 1000L, w), vVar.m6096w(), Arrays.copyOfRange(array, vVar.m6120c(), limit), C4643i0.m6232c(vVar.m6096w(), 1000000L, w)));
    }
}
