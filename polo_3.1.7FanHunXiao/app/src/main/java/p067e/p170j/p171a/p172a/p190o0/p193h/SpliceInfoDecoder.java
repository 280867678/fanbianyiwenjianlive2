package p067e.p170j.p171a.p172a.p190o0.p193h;

import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.scte35.PrivateCommand;
import com.google.android.exoplayer2.metadata.scte35.SpliceInsertCommand;
import com.google.android.exoplayer2.metadata.scte35.SpliceNullCommand;
import com.google.android.exoplayer2.metadata.scte35.SpliceScheduleCommand;
import com.google.android.exoplayer2.metadata.scte35.TimeSignalCommand;
import java.nio.ByteBuffer;
import p067e.p170j.p171a.p172a.p190o0.MetadataDecoder;
import p067e.p170j.p171a.p172a.p190o0.MetadataInputBuffer;
import p067e.p170j.p171a.p172a.p219w0.ParsableBitArray;
import p067e.p170j.p171a.p172a.p219w0.ParsableByteArray;
import p067e.p170j.p171a.p172a.p219w0.TimestampAdjuster;

/* renamed from: e.j.a.a.o0.h.a */
/* loaded from: classes.dex */
public final class SpliceInfoDecoder implements MetadataDecoder {

    /* renamed from: a */
    public final ParsableByteArray f14839a = new ParsableByteArray();

    /* renamed from: b */
    public final ParsableBitArray f14840b = new ParsableBitArray();

    /* renamed from: c */
    public TimestampAdjuster f14841c;

    @Override // p067e.p170j.p171a.p172a.p190o0.MetadataDecoder
    /* renamed from: a */
    public Metadata mo7722a(MetadataInputBuffer cVar) {
        TimestampAdjuster f0Var = this.f14841c;
        if (f0Var == null || cVar.f14819g != f0Var.m6321c()) {
            this.f14841c = new TimestampAdjuster(cVar.f13669e);
            this.f14841c.m6324a(cVar.f13669e - cVar.f14819g);
        }
        ByteBuffer byteBuffer = cVar.f13668d;
        byte[] array = byteBuffer.array();
        int limit = byteBuffer.limit();
        this.f14839a.m6124a(array, limit);
        this.f14840b.m6144a(array, limit);
        this.f14840b.m6138c(39);
        long a = (this.f14840b.m6148a(1) << 32) | this.f14840b.m6148a(32);
        this.f14840b.m6138c(20);
        int a2 = this.f14840b.m6148a(12);
        int a3 = this.f14840b.m6148a(8);
        Metadata.Entry entry = null;
        this.f14839a.m6113f(14);
        if (a3 == 0) {
            entry = new SpliceNullCommand();
        } else if (a3 == 255) {
            entry = PrivateCommand.m19120a(this.f14839a, a2, a);
        } else if (a3 == 4) {
            entry = SpliceScheduleCommand.m19116a(this.f14839a);
        } else if (a3 == 5) {
            entry = SpliceInsertCommand.m19119a(this.f14839a, a, this.f14841c);
        } else if (a3 == 6) {
            entry = TimeSignalCommand.m19104a(this.f14839a, a, this.f14841c);
        }
        return entry == null ? new Metadata(new Metadata.Entry[0]) : new Metadata(entry);
    }
}
