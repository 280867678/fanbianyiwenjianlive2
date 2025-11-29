package tencent.p525q5;

import java.nio.ByteBuffer;
import java.util.Objects;
import tencent.p681v6.C5817h0;

/* renamed from: tencent.q5.g */
/* loaded from: classes.dex */
public abstract class SimpleMetadataDecoder implements MetadataDecoder {
    @Override // tencent.p525q5.MetadataDecoder
    /* renamed from: a */
    public final Metadata mo4715a(MetadataInputBuffer dVar) {
        ByteBuffer byteBuffer = dVar.f26955c;
        Objects.requireNonNull(byteBuffer);
        C5817h0.m2460f(byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0);
        if (dVar.m378k()) {
            return null;
        }
        return mo1349b(dVar, byteBuffer);
    }

    /* renamed from: b */
    public abstract Metadata mo1349b(MetadataInputBuffer dVar, ByteBuffer byteBuffer);
}
