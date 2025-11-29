package com.google.android.exoplayer2.metadata.scte35;

import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.MetadataInputBuffer;
import com.google.android.exoplayer2.metadata.SimpleMetadataDecoder;
import com.google.android.exoplayer2.util.ParsableBitArray;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.TimestampAdjuster;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public final class SpliceInfoDecoder extends SimpleMetadataDecoder {

    /* renamed from: a */
    public final ParsableByteArray f16306a = new ParsableByteArray();

    /* renamed from: b */
    public final ParsableBitArray f16307b = new ParsableBitArray();

    /* renamed from: c */
    public TimestampAdjuster f16308c;

    @Override // com.google.android.exoplayer2.metadata.SimpleMetadataDecoder
    /* renamed from: a */
    public Metadata mo28454a(MetadataInputBuffer metadataInputBuffer, ByteBuffer byteBuffer) {
        TimestampAdjuster timestampAdjuster = this.f16308c;
        if (timestampAdjuster == null || metadataInputBuffer.f16199i != timestampAdjuster.m25378c()) {
            this.f16308c = new TimestampAdjuster(metadataInputBuffer.f14853e);
            this.f16308c.m25382a(metadataInputBuffer.f14853e - metadataInputBuffer.f16199i);
        }
        byte[] array = byteBuffer.array();
        int limit = byteBuffer.limit();
        this.f16306a.m25510a(array, limit);
        this.f16307b.m25533a(array, limit);
        this.f16307b.m25525d(39);
        long a = (this.f16307b.m25538a(1) << 32) | this.f16307b.m25538a(32);
        this.f16307b.m25525d(20);
        int a2 = this.f16307b.m25538a(12);
        int a3 = this.f16307b.m25538a(8);
        Metadata.Entry entry = null;
        this.f16306a.m25497g(14);
        if (a3 == 0) {
            entry = new SpliceNullCommand();
        } else if (a3 == 255) {
            entry = PrivateCommand.m28455a(this.f16306a, a2, a);
        } else if (a3 == 4) {
            entry = SpliceScheduleCommand.m28450a(this.f16306a);
        } else if (a3 == 5) {
            entry = SpliceInsertCommand.m28453a(this.f16306a, a, this.f16308c);
        } else if (a3 == 6) {
            entry = TimeSignalCommand.m28438a(this.f16306a, a, this.f16308c);
        }
        return entry == null ? new Metadata(new Metadata.Entry[0]) : new Metadata(entry);
    }
}
