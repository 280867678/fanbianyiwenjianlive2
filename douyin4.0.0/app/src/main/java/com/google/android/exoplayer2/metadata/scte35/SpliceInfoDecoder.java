package com.google.android.exoplayer2.metadata.scte35;

import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.MetadataDecoder;
import com.google.android.exoplayer2.metadata.MetadataDecoderException;
import com.google.android.exoplayer2.metadata.MetadataInputBuffer;
import com.google.android.exoplayer2.util.ParsableBitArray;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.TimestampAdjuster;
import java.nio.ByteBuffer;

/* renamed from: com.google.android.exoplayer2.metadata.scte35.a */
/* loaded from: classes.dex */
public final class SpliceInfoDecoder implements MetadataDecoder {

    /* renamed from: a */
    private static final int f17540a = 0;

    /* renamed from: b */
    private static final int f17541b = 4;

    /* renamed from: c */
    private static final int f17542c = 5;

    /* renamed from: d */
    private static final int f17543d = 6;

    /* renamed from: e */
    private static final int f17544e = 255;

    /* renamed from: f */
    private final ParsableByteArray f17545f = new ParsableByteArray();

    /* renamed from: g */
    private final ParsableBitArray f17546g = new ParsableBitArray();

    /* renamed from: h */
    private TimestampAdjuster f17547h;

    @Override // com.google.android.exoplayer2.metadata.MetadataDecoder
    /* renamed from: a */
    public Metadata mo25035a(MetadataInputBuffer cVar) throws MetadataDecoderException {
        if (this.f17547h == null || cVar.f17422g != this.f17547h.m22703c()) {
            this.f17547h = new TimestampAdjuster(cVar.f15696f);
            this.f17547h.m22702c(cVar.f15696f - cVar.f17422g);
        }
        ByteBuffer byteBuffer = cVar.f15695e;
        byte[] array = byteBuffer.array();
        int limit = byteBuffer.limit();
        this.f17545f.m22780a(array, limit);
        this.f17546g.m22803a(array, limit);
        this.f17546g.m22800b(39);
        long c = (this.f17546g.m22797c(1) << 32) | this.f17546g.m22797c(32);
        this.f17546g.m22800b(20);
        int c2 = this.f17546g.m22797c(12);
        int c3 = this.f17546g.m22797c(8);
        Metadata.Entry entry = null;
        this.f17545f.m22773d(14);
        if (c3 == 0) {
            entry = new SpliceNullCommand();
        } else if (c3 != 255) {
            switch (c3) {
                case 4:
                    entry = SpliceScheduleCommand.m25052a(this.f17545f);
                    break;
                case 5:
                    entry = SpliceInsertCommand.m25059a(this.f17545f, c, this.f17547h);
                    break;
                case 6:
                    entry = TimeSignalCommand.m25038a(this.f17545f, c, this.f17547h);
                    break;
            }
        } else {
            entry = PrivateCommand.m25062a(this.f17545f, c2, c);
        }
        return entry == null ? new Metadata(new Metadata.Entry[0]) : new Metadata(entry);
    }
}
