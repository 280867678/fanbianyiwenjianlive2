package tencent.p587s5;

import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Objects;
import tencent.p525q5.Metadata;
import tencent.p525q5.MetadataInputBuffer;
import tencent.p525q5.SimpleMetadataDecoder;
import tencent.p774y6.ParsableByteArray;

/* renamed from: tencent.s5.b */
/* loaded from: classes.dex */
public final class EventMessageDecoder extends SimpleMetadataDecoder {
    @Override // tencent.p525q5.SimpleMetadataDecoder
    /* renamed from: b */
    public Metadata mo1349b(MetadataInputBuffer dVar, ByteBuffer byteBuffer) {
        return new Metadata(m3583c(new ParsableByteArray(byteBuffer.array(), byteBuffer.limit())));
    }

    /* renamed from: c */
    public EventMessage m3583c(ParsableByteArray b0Var) {
        String n = b0Var.m717n();
        Objects.requireNonNull(n);
        String n2 = b0Var.m717n();
        Objects.requireNonNull(n2);
        return new EventMessage(n, n2, b0Var.m718m(), b0Var.m718m(), Arrays.copyOfRange(b0Var.f26283a, b0Var.f26284b, b0Var.f26285c));
    }
}
