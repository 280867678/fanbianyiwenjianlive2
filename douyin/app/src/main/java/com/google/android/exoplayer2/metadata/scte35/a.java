package com.google.android.exoplayer2.metadata.scte35;

import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.MetadataDecoderException;
import com.google.android.exoplayer2.metadata.c;
import com.google.android.exoplayer2.util.p;
import com.google.android.exoplayer2.util.q;
import com.google.android.exoplayer2.util.y;
import java.nio.ByteBuffer;

/* compiled from: SpliceInfoDecoder.java */
/* loaded from: classes.dex */
public final class a implements com.google.android.exoplayer2.metadata.a {

    /* renamed from: d  reason: collision with root package name */
    private static final int f4980d = 0;
    private static final int e = 4;
    private static final int f = 5;
    private static final int g = 6;
    private static final int h = 255;

    /* renamed from: a  reason: collision with root package name */
    private final q f4981a = new q();

    /* renamed from: b  reason: collision with root package name */
    private final p f4982b = new p();

    /* renamed from: c  reason: collision with root package name */
    private y f4983c;

    @Override // com.google.android.exoplayer2.metadata.a
    public Metadata a(c cVar) throws MetadataDecoderException {
        y yVar = this.f4983c;
        if (yVar == null || cVar.w0 != yVar.c()) {
            this.f4983c = new y(cVar.r0);
            this.f4983c.a(cVar.r0 - cVar.w0);
        }
        ByteBuffer byteBuffer = cVar.q0;
        byte[] array = byteBuffer.array();
        int limit = byteBuffer.limit();
        this.f4981a.a(array, limit);
        this.f4982b.a(array, limit);
        this.f4982b.c(39);
        long a2 = (this.f4982b.a(1) << 32) | this.f4982b.a(32);
        this.f4982b.c(20);
        int a3 = this.f4982b.a(12);
        int a4 = this.f4982b.a(8);
        Metadata.Entry entry = null;
        this.f4981a.f(14);
        if (a4 == 0) {
            entry = new SpliceNullCommand();
        } else if (a4 == 255) {
            entry = PrivateCommand.a(this.f4981a, a3, a2);
        } else if (a4 == 4) {
            entry = SpliceScheduleCommand.a(this.f4981a);
        } else if (a4 == 5) {
            entry = SpliceInsertCommand.a(this.f4981a, a2, this.f4983c);
        } else if (a4 == 6) {
            entry = TimeSignalCommand.a(this.f4981a, a2, this.f4983c);
        }
        return entry == null ? new Metadata(new Metadata.Entry[0]) : new Metadata(entry);
    }
}
