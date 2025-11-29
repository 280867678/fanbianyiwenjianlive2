package e.j.a.a.o0.h;

import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.scte35.PrivateCommand;
import com.google.android.exoplayer2.metadata.scte35.SpliceInsertCommand;
import com.google.android.exoplayer2.metadata.scte35.SpliceNullCommand;
import com.google.android.exoplayer2.metadata.scte35.SpliceScheduleCommand;
import com.google.android.exoplayer2.metadata.scte35.TimeSignalCommand;
import e.j.a.a.o0.c;
import e.j.a.a.w0.f0;
import e.j.a.a.w0.u;
import e.j.a.a.w0.v;
import java.nio.ByteBuffer;

/* compiled from: SpliceInfoDecoder.java */
/* loaded from: classes.dex */
public final class a implements e.j.a.a.o0.a {

    /* renamed from: a  reason: collision with root package name */
    public final v f9808a = new v();

    /* renamed from: b  reason: collision with root package name */
    public final u f9809b = new u();

    /* renamed from: c  reason: collision with root package name */
    public f0 f9810c;

    @Override // e.j.a.a.o0.a
    public Metadata a(c cVar) {
        f0 f0Var = this.f9810c;
        if (f0Var == null || cVar.f9799g != f0Var.c()) {
            this.f9810c = new f0(cVar.f9097e);
            this.f9810c.a(cVar.f9097e - cVar.f9799g);
        }
        ByteBuffer byteBuffer = cVar.f9096d;
        byte[] array = byteBuffer.array();
        int limit = byteBuffer.limit();
        this.f9808a.a(array, limit);
        this.f9809b.a(array, limit);
        this.f9809b.c(39);
        long a2 = (this.f9809b.a(1) << 32) | this.f9809b.a(32);
        this.f9809b.c(20);
        int a3 = this.f9809b.a(12);
        int a4 = this.f9809b.a(8);
        Metadata.Entry entry = null;
        this.f9808a.f(14);
        if (a4 == 0) {
            entry = new SpliceNullCommand();
        } else if (a4 == 255) {
            entry = PrivateCommand.a(this.f9808a, a3, a2);
        } else if (a4 == 4) {
            entry = SpliceScheduleCommand.a(this.f9808a);
        } else if (a4 == 5) {
            entry = SpliceInsertCommand.a(this.f9808a, a2, this.f9810c);
        } else if (a4 == 6) {
            entry = TimeSignalCommand.a(this.f9808a, a2, this.f9810c);
        }
        return entry == null ? new Metadata(new Metadata.Entry[0]) : new Metadata(entry);
    }
}
