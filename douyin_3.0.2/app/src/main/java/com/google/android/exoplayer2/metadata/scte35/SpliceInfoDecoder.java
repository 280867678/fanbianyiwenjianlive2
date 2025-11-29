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
    private static final int f15514a = 0;

    /* renamed from: b */
    private static final int f15515b = 4;

    /* renamed from: c */
    private static final int f15516c = 5;

    /* renamed from: d */
    private static final int f15517d = 6;

    /* renamed from: e */
    private static final int f15518e = 255;

    /* renamed from: f */
    private final ParsableByteArray f15519f = new ParsableByteArray();

    /* renamed from: g */
    private final ParsableBitArray f15520g = new ParsableBitArray();

    /* renamed from: h */
    private TimestampAdjuster f15521h;

    @Override // com.google.android.exoplayer2.metadata.MetadataDecoder
    /* renamed from: a */
    public Metadata mo22450a(MetadataInputBuffer cVar) throws MetadataDecoderException {
        if (this.f15521h == null || cVar.f15396g != this.f15521h.m20118c()) {
            this.f15521h = new TimestampAdjuster(cVar.f13670f);
            this.f15521h.m20117c(cVar.f13670f - cVar.f15396g);
        }
        ByteBuffer byteBuffer = cVar.f13669e;
        byte[] array = byteBuffer.array();
        int limit = byteBuffer.limit();
        this.f15519f.m20195a(array, limit);
        this.f15520g.m20218a(array, limit);
        this.f15520g.m20215b(39);
        long c = (this.f15520g.m20212c(1) << 32) | this.f15520g.m20212c(32);
        this.f15520g.m20215b(20);
        int c2 = this.f15520g.m20212c(12);
        int c3 = this.f15520g.m20212c(8);
        Metadata.Entry entry = null;
        this.f15519f.m20188d(14);
        if (c3 == 0) {
            entry = new SpliceNullCommand();
        } else if (c3 != 255) {
            switch (c3) {
                case 4:
                    entry = SpliceScheduleCommand.m22467a(this.f15519f);
                    break;
                case 5:
                    entry = SpliceInsertCommand.m22474a(this.f15519f, c, this.f15521h);
                    break;
                case 6:
                    entry = TimeSignalCommand.m22453a(this.f15519f, c, this.f15521h);
                    break;
            }
        } else {
            entry = PrivateCommand.m22477a(this.f15519f, c2, c);
        }
        return entry == null ? new Metadata(new Metadata.Entry[0]) : new Metadata(entry);
    }
}
