package tencent.p742x5;

import androidx.recyclerview.widget.RecyclerView;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import tencent.p525q5.Metadata;
import tencent.p525q5.MetadataInputBuffer;
import tencent.p525q5.SimpleMetadataDecoder;
import tencent.p742x5.SpliceInsertCommand;
import tencent.p742x5.SpliceScheduleCommand;
import tencent.p774y6.ParsableBitArray;
import tencent.p774y6.ParsableByteArray;
import tencent.p774y6.TimestampAdjuster;

/* renamed from: tencent.x5.c */
/* loaded from: classes.dex */
public final class SpliceInfoDecoder extends SimpleMetadataDecoder {

    /* renamed from: a */
    public final ParsableByteArray f25187a = new ParsableByteArray();

    /* renamed from: b */
    public final ParsableBitArray f25188b = new ParsableBitArray();

    /* renamed from: c */
    public TimestampAdjuster f25189c;

    @Override // tencent.p525q5.SimpleMetadataDecoder
    /* renamed from: b */
    public Metadata mo1349b(MetadataInputBuffer dVar, ByteBuffer byteBuffer) {
        int i;
        int i2;
        int i3;
        long j;
        boolean z;
        long j2;
        ArrayList arrayList;
        boolean z2;
        boolean z3;
        int i4;
        long j3;
        char c;
        long j4;
        boolean z4;
        int i5;
        int i6;
        int i7;
        long j5;
        boolean z5;
        List list;
        boolean z6;
        boolean z7;
        boolean z8;
        long j6;
        long j7;
        boolean z9;
        TimestampAdjuster l0Var = this.f25189c;
        if (l0Var == null || dVar.f17736i != l0Var.m655d()) {
            long j8 = dVar.f26957e;
            TimestampAdjuster l0Var2 = new TimestampAdjuster(j8);
            this.f25189c = l0Var2;
            l0Var2.m658a(j8 - dVar.f17736i);
        }
        byte[] array = byteBuffer.array();
        int limit = byteBuffer.limit();
        this.f25187a.m734C(array, limit);
        this.f25188b.m741k(array, limit);
        this.f25188b.m738n(39);
        char c2 = ' ';
        long g = (this.f25188b.m745g(1) << 32) | this.f25188b.m745g(32);
        this.f25188b.m738n(20);
        int g2 = this.f25188b.m745g(12);
        int g3 = this.f25188b.m745g(8);
        this.f25187a.m731F(14);
        Metadata.AbstractC4477b bVar = null;
        if (g3 == 0) {
            bVar = new SpliceNullCommand();
        } else if (g3 != 255) {
            long j9 = 128;
            if (g3 == 4) {
                ParsableByteArray b0Var = this.f25187a;
                int t = b0Var.m711t();
                ArrayList arrayList2 = new ArrayList(t);
                int i8 = 0;
                while (i8 < t) {
                    long u = b0Var.m710u();
                    boolean z10 = (b0Var.m711t() & RecyclerView.AbstractC0155d0.FLAG_IGNORE) != 0;
                    ArrayList arrayList3 = new ArrayList();
                    if (!z10) {
                        int t2 = b0Var.m711t();
                        boolean z11 = (t2 & RecyclerView.AbstractC0155d0.FLAG_IGNORE) != 0;
                        boolean z12 = (t2 & 64) != 0;
                        boolean z13 = (t2 & 32) != 0;
                        long u2 = z12 ? b0Var.m710u() : -9223372036854775807L;
                        if (!z12) {
                            int t3 = b0Var.m711t();
                            ArrayList arrayList4 = new ArrayList(t3);
                            for (int i9 = 0; i9 < t3; i9++) {
                                t3 = t3;
                                t = t;
                                arrayList4.add(new SpliceScheduleCommand.C6729b(b0Var.m711t(), b0Var.m710u(), null));
                            }
                            i4 = t;
                            arrayList3 = arrayList4;
                        } else {
                            i4 = t;
                        }
                        if (z13) {
                            long t4 = b0Var.m711t();
                            j3 = 128;
                            z4 = (t4 & 128) != 0;
                            c = ' ';
                            j4 = ((((t4 & 1) << 32) | b0Var.m710u()) * 1000) / 90;
                        } else {
                            c = ' ';
                            j3 = 128;
                            z4 = false;
                            j4 = -9223372036854775807L;
                        }
                        z = z4;
                        j = j4;
                        arrayList = arrayList3;
                        i3 = b0Var.m706y();
                        z3 = z11;
                        z2 = z12;
                        j2 = u2;
                        i2 = b0Var.m711t();
                        i = b0Var.m711t();
                    } else {
                        i4 = t;
                        j3 = j9;
                        c = c2;
                        arrayList = arrayList3;
                        z3 = false;
                        z2 = false;
                        j2 = -9223372036854775807L;
                        z = false;
                        j = -9223372036854775807L;
                        i3 = 0;
                        i2 = 0;
                        i = 0;
                    }
                    arrayList2.add(new SpliceScheduleCommand.C6730c(u, z10, z3, z2, arrayList, j2, z, j, i3, i2, i));
                    i8++;
                    c2 = c;
                    j9 = j3;
                    t = i4;
                }
                bVar = new SpliceScheduleCommand(arrayList2);
            } else if (g3 == 5) {
                ParsableByteArray b0Var2 = this.f25187a;
                TimestampAdjuster l0Var3 = this.f25189c;
                long u3 = b0Var2.m710u();
                boolean z14 = (b0Var2.m711t() & RecyclerView.AbstractC0155d0.FLAG_IGNORE) != 0;
                List emptyList = Collections.emptyList();
                if (!z14) {
                    int t5 = b0Var2.m711t();
                    boolean z15 = (t5 & RecyclerView.AbstractC0155d0.FLAG_IGNORE) != 0;
                    boolean z16 = (t5 & 64) != 0;
                    boolean z17 = (t5 & 32) != 0;
                    boolean z18 = (t5 & 16) != 0;
                    long a = (!z16 || z18) ? -9223372036854775807L : TimeSignalCommand.m1348a(b0Var2, g);
                    if (!z16) {
                        int t6 = b0Var2.m711t();
                        ArrayList arrayList5 = new ArrayList(t6);
                        for (int i10 = 0; i10 < t6; i10++) {
                            int t7 = b0Var2.m711t();
                            long a2 = !z18 ? TimeSignalCommand.m1348a(b0Var2, g) : -9223372036854775807L;
                            arrayList5.add(new SpliceInsertCommand.C6726b(t7, a2, l0Var3.m657b(a2), null));
                        }
                        emptyList = arrayList5;
                    }
                    if (z17) {
                        long t8 = b0Var2.m711t();
                        z9 = (t8 & 128) != 0;
                        j7 = ((((t8 & 1) << 32) | b0Var2.m710u()) * 1000) / 90;
                    } else {
                        z9 = false;
                        j7 = -9223372036854775807L;
                    }
                    int y = b0Var2.m706y();
                    int t9 = b0Var2.m711t();
                    i7 = y;
                    z5 = z9;
                    i5 = b0Var2.m711t();
                    list = emptyList;
                    j5 = j7;
                    i6 = t9;
                    z8 = z15;
                    j6 = a;
                    z6 = z18;
                    z7 = z16;
                } else {
                    list = emptyList;
                    j6 = -9223372036854775807L;
                    z8 = false;
                    z7 = false;
                    z6 = false;
                    z5 = false;
                    j5 = -9223372036854775807L;
                    i7 = 0;
                    i6 = 0;
                    i5 = 0;
                }
                bVar = new SpliceInsertCommand(u3, z14, z8, z7, z6, j6, l0Var3.m657b(j6), list, z5, j5, i7, i6, i5);
            } else if (g3 == 6) {
                ParsableByteArray b0Var3 = this.f25187a;
                TimestampAdjuster l0Var4 = this.f25189c;
                long a3 = TimeSignalCommand.m1348a(b0Var3, g);
                bVar = new TimeSignalCommand(a3, l0Var4.m657b(a3));
            }
        } else {
            ParsableByteArray b0Var4 = this.f25187a;
            long u4 = b0Var4.m710u();
            int i11 = g2 - 4;
            byte[] bArr = new byte[i11];
            System.arraycopy(b0Var4.f26283a, b0Var4.f26284b, bArr, 0, i11);
            b0Var4.f26284b += i11;
            bVar = new PrivateCommand(u4, bArr, g);
        }
        return bVar == null ? new Metadata(new Metadata.AbstractC4477b[0]) : new Metadata(bVar);
    }
}
