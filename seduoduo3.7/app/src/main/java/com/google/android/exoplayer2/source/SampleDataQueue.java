package com.google.android.exoplayer2.source;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.decoder.CryptoInfo;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.source.SampleQueue;
import com.google.android.exoplayer2.upstream.Allocation;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.DataReader;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* loaded from: classes.dex */
public class SampleDataQueue {

    /* renamed from: a */
    public final Allocator f16759a;

    /* renamed from: b */
    public final int f16760b;

    /* renamed from: c */
    public final ParsableByteArray f16761c = new ParsableByteArray(32);

    /* renamed from: d */
    public AllocationNode f16762d;

    /* renamed from: e */
    public AllocationNode f16763e;

    /* renamed from: f */
    public AllocationNode f16764f;

    /* renamed from: g */
    public long f16765g;

    public SampleDataQueue(Allocator allocator) {
        this.f16759a = allocator;
        this.f16760b = allocator.mo25992c();
        this.f16762d = new AllocationNode(0L, this.f16760b);
        AllocationNode allocationNode = this.f16762d;
        this.f16763e = allocationNode;
        this.f16764f = allocationNode;
    }

    /* renamed from: a */
    public void m28070a(DecoderInputBuffer decoderInputBuffer, SampleQueue.SampleExtrasHolder sampleExtrasHolder) {
        m28058b(this.f16763e, decoderInputBuffer, sampleExtrasHolder, this.f16761c);
    }

    /* renamed from: b */
    public void m28062b() {
        m28069a(this.f16762d);
        this.f16762d = new AllocationNode(0L, this.f16760b);
        AllocationNode allocationNode = this.f16762d;
        this.f16763e = allocationNode;
        this.f16764f = allocationNode;
        this.f16765g = 0L;
        this.f16759a.mo25993b();
    }

    /* renamed from: c */
    public void m28057c() {
        this.f16763e = this.f16762d;
    }

    /* renamed from: a */
    public void m28071a(long j) {
        AllocationNode allocationNode;
        if (j != -1) {
            while (true) {
                allocationNode = this.f16762d;
                if (j < allocationNode.f16767b) {
                    break;
                }
                this.f16759a.mo25995a(allocationNode.f16769d);
                this.f16762d = this.f16762d.m28056a();
            }
            if (this.f16763e.f16766a < allocationNode.f16766a) {
                this.f16763e = allocationNode;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class AllocationNode {

        /* renamed from: a */
        public final long f16766a;

        /* renamed from: b */
        public final long f16767b;

        /* renamed from: c */
        public boolean f16768c;
        @Nullable

        /* renamed from: d */
        public Allocation f16769d;
        @Nullable

        /* renamed from: e */
        public AllocationNode f16770e;

        public AllocationNode(long j, int i) {
            this.f16766a = j;
            this.f16767b = j + i;
        }

        /* renamed from: a */
        public void m28054a(Allocation allocation, AllocationNode allocationNode) {
            this.f16769d = allocation;
            this.f16770e = allocationNode;
            this.f16768c = true;
        }

        /* renamed from: a */
        public int m28055a(long j) {
            return ((int) (j - this.f16766a)) + this.f16769d.f19075b;
        }

        /* renamed from: a */
        public AllocationNode m28056a() {
            this.f16769d = null;
            AllocationNode allocationNode = this.f16770e;
            this.f16770e = null;
            return allocationNode;
        }
    }

    /* renamed from: a */
    public long m28073a() {
        return this.f16765g;
    }

    /* renamed from: b */
    public void m28060b(long j) {
        this.f16765g = j;
        long j2 = this.f16765g;
        if (j2 != 0) {
            AllocationNode allocationNode = this.f16762d;
            if (j2 != allocationNode.f16766a) {
                while (this.f16765g > allocationNode.f16767b) {
                    allocationNode = allocationNode.f16770e;
                }
                AllocationNode allocationNode2 = allocationNode.f16770e;
                m28069a(allocationNode2);
                allocationNode.f16770e = new AllocationNode(allocationNode.f16767b, this.f16760b);
                this.f16764f = this.f16765g == allocationNode.f16767b ? allocationNode.f16770e : allocationNode;
                if (this.f16763e == allocationNode2) {
                    this.f16763e = allocationNode.f16770e;
                    return;
                }
                return;
            }
        }
        m28069a(this.f16762d);
        this.f16762d = new AllocationNode(this.f16765g, this.f16760b);
        AllocationNode allocationNode3 = this.f16762d;
        this.f16763e = allocationNode3;
        this.f16764f = allocationNode3;
    }

    /* renamed from: a */
    public int m28064a(DataReader dataReader, int i, boolean z) throws IOException {
        int b = m28061b(i);
        AllocationNode allocationNode = this.f16764f;
        int read = dataReader.read(allocationNode.f16769d.f19074a, allocationNode.m28055a(this.f16765g), b);
        if (read != -1) {
            m28072a(read);
            return read;
        } else if (z) {
            return -1;
        } else {
            throw new EOFException();
        }
    }

    /* renamed from: a */
    public void m28063a(ParsableByteArray parsableByteArray, int i) {
        while (i > 0) {
            int b = m28061b(i);
            AllocationNode allocationNode = this.f16764f;
            parsableByteArray.m25509a(allocationNode.f16769d.f19074a, allocationNode.m28055a(this.f16765g), b);
            i -= b;
            m28072a(b);
        }
    }

    /* renamed from: a */
    public final void m28069a(AllocationNode allocationNode) {
        if (allocationNode.f16768c) {
            AllocationNode allocationNode2 = this.f16764f;
            Allocation[] allocationArr = new Allocation[(allocationNode2.f16768c ? 1 : 0) + (((int) (allocationNode2.f16766a - allocationNode.f16766a)) / this.f16760b)];
            for (int i = 0; i < allocationArr.length; i++) {
                allocationArr[i] = allocationNode.f16769d;
                allocationNode = allocationNode.m28056a();
            }
            this.f16759a.mo25994a(allocationArr);
        }
    }

    /* renamed from: b */
    public void m28059b(DecoderInputBuffer decoderInputBuffer, SampleQueue.SampleExtrasHolder sampleExtrasHolder) {
        this.f16763e = m28058b(this.f16763e, decoderInputBuffer, sampleExtrasHolder, this.f16761c);
    }

    /* renamed from: b */
    public final int m28061b(int i) {
        AllocationNode allocationNode = this.f16764f;
        if (!allocationNode.f16768c) {
            allocationNode.m28054a(this.f16759a.mo25997a(), new AllocationNode(this.f16764f.f16767b, this.f16760b));
        }
        return Math.min(i, (int) (this.f16764f.f16767b - this.f16765g));
    }

    /* renamed from: a */
    public final void m28072a(int i) {
        this.f16765g += i;
        long j = this.f16765g;
        AllocationNode allocationNode = this.f16764f;
        if (j == allocationNode.f16767b) {
            this.f16764f = allocationNode.f16770e;
        }
    }

    /* renamed from: a */
    public static AllocationNode m28065a(AllocationNode allocationNode, DecoderInputBuffer decoderInputBuffer, SampleQueue.SampleExtrasHolder sampleExtrasHolder, ParsableByteArray parsableByteArray) {
        int i;
        long j = sampleExtrasHolder.f16806b;
        parsableByteArray.m25503d(1);
        AllocationNode a = m28066a(allocationNode, j, parsableByteArray.m25506c(), 1);
        long j2 = j + 1;
        byte b = parsableByteArray.m25506c()[0];
        boolean z = (b & 128) != 0;
        int i2 = b & Byte.MAX_VALUE;
        CryptoInfo cryptoInfo = decoderInputBuffer.f14850b;
        byte[] bArr = cryptoInfo.f14827a;
        if (bArr == null) {
            cryptoInfo.f14827a = new byte[16];
        } else {
            Arrays.fill(bArr, (byte) 0);
        }
        AllocationNode a2 = m28066a(a, j2, cryptoInfo.f14827a, i2);
        long j3 = j2 + i2;
        if (z) {
            parsableByteArray.m25503d(2);
            a2 = m28066a(a2, j3, parsableByteArray.m25506c(), 2);
            j3 += 2;
            i = parsableByteArray.m25518C();
        } else {
            i = 1;
        }
        int[] iArr = cryptoInfo.f14830d;
        if (iArr == null || iArr.length < i) {
            iArr = new int[i];
        }
        int[] iArr2 = iArr;
        int[] iArr3 = cryptoInfo.f14831e;
        if (iArr3 == null || iArr3.length < i) {
            iArr3 = new int[i];
        }
        int[] iArr4 = iArr3;
        if (z) {
            int i3 = i * 6;
            parsableByteArray.m25503d(i3);
            a2 = m28066a(a2, j3, parsableByteArray.m25506c(), i3);
            j3 += i3;
            parsableByteArray.m25499f(0);
            for (int i4 = 0; i4 < i; i4++) {
                iArr2[i4] = parsableByteArray.m25518C();
                iArr4[i4] = parsableByteArray.m25520A();
            }
        } else {
            iArr2[0] = 0;
            iArr4[0] = sampleExtrasHolder.f16805a - ((int) (j3 - sampleExtrasHolder.f16806b));
        }
        TrackOutput.CryptoData cryptoData = sampleExtrasHolder.f16807c;
        Util.m25335a(cryptoData);
        TrackOutput.CryptoData cryptoData2 = cryptoData;
        cryptoInfo.m29589a(i, iArr2, iArr4, cryptoData2.f15097b, cryptoInfo.f14827a, cryptoData2.f15096a, cryptoData2.f15098c, cryptoData2.f15099d);
        long j4 = sampleExtrasHolder.f16806b;
        int i5 = (int) (j3 - j4);
        sampleExtrasHolder.f16806b = j4 + i5;
        sampleExtrasHolder.f16805a -= i5;
        return a2;
    }

    /* renamed from: b */
    public static AllocationNode m28058b(AllocationNode allocationNode, DecoderInputBuffer decoderInputBuffer, SampleQueue.SampleExtrasHolder sampleExtrasHolder, ParsableByteArray parsableByteArray) {
        if (decoderInputBuffer.m29579i()) {
            allocationNode = m28065a(allocationNode, decoderInputBuffer, sampleExtrasHolder, parsableByteArray);
        }
        if (decoderInputBuffer.m29597d()) {
            parsableByteArray.m25503d(4);
            AllocationNode a = m28066a(allocationNode, sampleExtrasHolder.f16806b, parsableByteArray.m25506c(), 4);
            int A = parsableByteArray.m25520A();
            sampleExtrasHolder.f16806b += 4;
            sampleExtrasHolder.f16805a -= 4;
            decoderInputBuffer.m29582g(A);
            AllocationNode a2 = m28067a(a, sampleExtrasHolder.f16806b, decoderInputBuffer.f14851c, A);
            sampleExtrasHolder.f16806b += A;
            sampleExtrasHolder.f16805a -= A;
            decoderInputBuffer.m29580h(sampleExtrasHolder.f16805a);
            return m28067a(a2, sampleExtrasHolder.f16806b, decoderInputBuffer.f14854f, sampleExtrasHolder.f16805a);
        }
        decoderInputBuffer.m29582g(sampleExtrasHolder.f16805a);
        return m28067a(allocationNode, sampleExtrasHolder.f16806b, decoderInputBuffer.f14851c, sampleExtrasHolder.f16805a);
    }

    /* renamed from: a */
    public static AllocationNode m28067a(AllocationNode allocationNode, long j, ByteBuffer byteBuffer, int i) {
        AllocationNode a = m28068a(allocationNode, j);
        while (i > 0) {
            int min = Math.min(i, (int) (a.f16767b - j));
            byteBuffer.put(a.f16769d.f19074a, a.m28055a(j), min);
            i -= min;
            j += min;
            if (j == a.f16767b) {
                a = a.f16770e;
            }
        }
        return a;
    }

    /* renamed from: a */
    public static AllocationNode m28066a(AllocationNode allocationNode, long j, byte[] bArr, int i) {
        long j2 = j;
        AllocationNode a = m28068a(allocationNode, j);
        int i2 = i;
        while (i2 > 0) {
            int min = Math.min(i2, (int) (a.f16767b - j2));
            System.arraycopy(a.f16769d.f19074a, a.m28055a(j2), bArr, i - i2, min);
            i2 -= min;
            j2 += min;
            if (j2 == a.f16767b) {
                a = a.f16770e;
            }
        }
        return a;
    }

    /* renamed from: a */
    public static AllocationNode m28068a(AllocationNode allocationNode, long j) {
        while (j >= allocationNode.f16767b) {
            allocationNode = allocationNode.f16770e;
        }
        return allocationNode;
    }
}
