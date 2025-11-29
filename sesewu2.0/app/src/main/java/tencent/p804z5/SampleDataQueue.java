package tencent.p804z5;

import android.media.MediaCodec;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Objects;
import tencent.p120d5.TrackOutput;
import tencent.p712w6.Allocation;
import tencent.p712w6.DefaultAllocator;
import tencent.p774y6.C6958m0;
import tencent.p774y6.ParsableByteArray;
import tencent.p803z4.CryptoInfo;
import tencent.p803z4.DecoderInputBuffer;
import tencent.p804z5.SampleQueue;

/* renamed from: tencent.z5.j0 */
/* loaded from: classes.dex */
public class SampleDataQueue {

    /* renamed from: a */
    public final DefaultAllocator f27107a;

    /* renamed from: b */
    public final int f27108b;

    /* renamed from: c */
    public final ParsableByteArray f27109c = new ParsableByteArray(32);

    /* renamed from: d */
    public C7153a f27110d;

    /* renamed from: e */
    public C7153a f27111e;

    /* renamed from: f */
    public C7153a f27112f;

    /* renamed from: g */
    public long f27113g;

    /* compiled from: SampleDataQueue.java */
    /* renamed from: tencent.z5.j0$a */
    /* loaded from: classes.dex */
    public static final class C7153a {

        /* renamed from: a */
        public final long f27114a;

        /* renamed from: b */
        public final long f27115b;

        /* renamed from: c */
        public boolean f27116c;

        /* renamed from: d */
        public Allocation f27117d;

        /* renamed from: e */
        public C7153a f27118e;

        public C7153a(long j, int i) {
            this.f27114a = j;
            this.f27115b = j + i;
        }

        /* renamed from: a */
        public int m309a(long j) {
            return ((int) (j - this.f27114a)) + this.f27117d.f23436b;
        }
    }

    public SampleDataQueue(DefaultAllocator nVar) {
        this.f27107a = nVar;
        int i = nVar.f23495b;
        this.f27108b = i;
        C7153a aVar = new C7153a(0L, i);
        this.f27110d = aVar;
        this.f27111e = aVar;
        this.f27112f = aVar;
    }

    /* renamed from: e */
    public static C7153a m312e(C7153a aVar, long j, ByteBuffer byteBuffer, int i) {
        while (j >= aVar.f27115b) {
            aVar = aVar.f27118e;
        }
        while (i > 0) {
            int min = Math.min(i, (int) (aVar.f27115b - j));
            byteBuffer.put(aVar.f27117d.f23435a, aVar.m309a(j), min);
            i -= min;
            j += min;
            if (j == aVar.f27115b) {
                aVar = aVar.f27118e;
            }
        }
        return aVar;
    }

    /* renamed from: f */
    public static C7153a m311f(C7153a aVar, long j, byte[] bArr, int i) {
        while (j >= aVar.f27115b) {
            aVar = aVar.f27118e;
        }
        int i2 = i;
        while (i2 > 0) {
            int min = Math.min(i2, (int) (aVar.f27115b - j));
            System.arraycopy(aVar.f27117d.f23435a, aVar.m309a(j), bArr, i - i2, min);
            i2 -= min;
            j += min;
            if (j == aVar.f27115b) {
                aVar = aVar.f27118e;
            }
        }
        return aVar;
    }

    /* renamed from: g */
    public static C7153a m310g(C7153a aVar, DecoderInputBuffer fVar, SampleQueue.C7156b bVar, ParsableByteArray b0Var) {
        if (fVar.m371r()) {
            long j = bVar.f27155b;
            int i = 1;
            b0Var.m736A(1);
            C7153a f = m311f(aVar, j, b0Var.f26283a, 1);
            long j2 = j + 1;
            byte b = b0Var.f26283a[0];
            boolean z = (b & 128) != 0;
            int i2 = b & Byte.MAX_VALUE;
            CryptoInfo bVar2 = fVar.f26954b;
            byte[] bArr = bVar2.f26931a;
            if (bArr == null) {
                bVar2.f26931a = new byte[16];
            } else {
                Arrays.fill(bArr, (byte) 0);
            }
            aVar = m311f(f, j2, bVar2.f26931a, i2);
            long j3 = j2 + i2;
            if (z) {
                b0Var.m736A(2);
                aVar = m311f(aVar, j3, b0Var.f26283a, 2);
                j3 += 2;
                i = b0Var.m706y();
            }
            int[] iArr = bVar2.f26934d;
            if (iArr == null || iArr.length < i) {
                iArr = new int[i];
            }
            int[] iArr2 = bVar2.f26935e;
            if (iArr2 == null || iArr2.length < i) {
                iArr2 = new int[i];
            }
            if (z) {
                int i3 = i * 6;
                b0Var.m736A(i3);
                aVar = m311f(aVar, j3, b0Var.f26283a, i3);
                j3 += i3;
                b0Var.m732E(0);
                for (int i4 = 0; i4 < i; i4++) {
                    iArr[i4] = b0Var.m706y();
                    iArr2[i4] = b0Var.m708w();
                }
            } else {
                iArr[0] = 0;
                iArr2[0] = bVar.f27154a - ((int) (j3 - bVar.f27155b));
            }
            TrackOutput.C1492a aVar2 = bVar.f27156c;
            int i5 = C6958m0.f26345a;
            byte[] bArr2 = aVar2.f7298b;
            byte[] bArr3 = bVar2.f26931a;
            int i6 = aVar2.f7297a;
            int i7 = aVar2.f7299c;
            int i8 = aVar2.f7300d;
            bVar2.f26936f = i;
            bVar2.f26934d = iArr;
            bVar2.f26935e = iArr2;
            bVar2.f26932b = bArr2;
            bVar2.f26931a = bArr3;
            bVar2.f26933c = i6;
            bVar2.f26937g = i7;
            bVar2.f26938h = i8;
            MediaCodec.CryptoInfo cryptoInfo = bVar2.f26939i;
            cryptoInfo.numSubSamples = i;
            cryptoInfo.numBytesOfClearData = iArr;
            cryptoInfo.numBytesOfEncryptedData = iArr2;
            cryptoInfo.key = bArr2;
            cryptoInfo.iv = bArr3;
            cryptoInfo.mode = i6;
            if (C6958m0.f26345a >= 24) {
                CryptoInfo.C7125b bVar3 = bVar2.f26940j;
                Objects.requireNonNull(bVar3);
                bVar3.f26942b.set(i7, i8);
                bVar3.f26941a.setPattern(bVar3.f26942b);
            }
            long j4 = bVar.f27155b;
            int i9 = (int) (j3 - j4);
            bVar.f27155b = j4 + i9;
            bVar.f27154a -= i9;
        }
        if (fVar.m379j()) {
            b0Var.m736A(4);
            C7153a f2 = m311f(aVar, bVar.f27155b, b0Var.f26283a, 4);
            int w = b0Var.m708w();
            bVar.f27155b += 4;
            bVar.f27154a -= 4;
            fVar.m373p(w);
            C7153a e = m312e(f2, bVar.f27155b, fVar.f26955c, w);
            bVar.f27155b += w;
            int i10 = bVar.f27154a - w;
            bVar.f27154a = i10;
            ByteBuffer byteBuffer = fVar.f26958f;
            if (byteBuffer == null || byteBuffer.capacity() < i10) {
                fVar.f26958f = ByteBuffer.allocate(i10);
            } else {
                fVar.f26958f.clear();
            }
            return m312e(e, bVar.f27155b, fVar.f26958f, bVar.f27154a);
        }
        fVar.m373p(bVar.f27154a);
        return m312e(aVar, bVar.f27155b, fVar.f26955c, bVar.f27154a);
    }

    /* renamed from: a */
    public final void m316a(C7153a aVar) {
        if (aVar.f27116c) {
            C7153a aVar2 = this.f27112f;
            int i = (((int) (aVar2.f27114a - aVar.f27114a)) / this.f27108b) + (aVar2.f27116c ? 1 : 0);
            Allocation[] cVarArr = new Allocation[i];
            int i2 = 0;
            while (i2 < i) {
                cVarArr[i2] = aVar.f27117d;
                aVar.f27117d = null;
                C7153a aVar3 = aVar.f27118e;
                aVar.f27118e = null;
                i2++;
                aVar = aVar3;
            }
            this.f27107a.m1878a(cVarArr);
        }
    }

    /* renamed from: b */
    public void m315b(long j) {
        C7153a aVar;
        if (j != -1) {
            while (true) {
                aVar = this.f27110d;
                if (j < aVar.f27115b) {
                    break;
                }
                DefaultAllocator nVar = this.f27107a;
                Allocation cVar = aVar.f27117d;
                synchronized (nVar) {
                    Allocation[] cVarArr = nVar.f23496c;
                    cVarArr[0] = cVar;
                    nVar.m1878a(cVarArr);
                }
                C7153a aVar2 = this.f27110d;
                aVar2.f27117d = null;
                C7153a aVar3 = aVar2.f27118e;
                aVar2.f27118e = null;
                this.f27110d = aVar3;
            }
            if (this.f27111e.f27114a < aVar.f27114a) {
                this.f27111e = aVar;
            }
        }
    }

    /* renamed from: c */
    public final void m314c(int i) {
        long j = this.f27113g + i;
        this.f27113g = j;
        C7153a aVar = this.f27112f;
        if (j == aVar.f27115b) {
            this.f27112f = aVar.f27118e;
        }
    }

    /* renamed from: d */
    public final int m313d(int i) {
        Allocation cVar;
        C7153a aVar = this.f27112f;
        if (!aVar.f27116c) {
            DefaultAllocator nVar = this.f27107a;
            synchronized (nVar) {
                nVar.f23498e++;
                int i2 = nVar.f23499f;
                if (i2 > 0) {
                    Allocation[] cVarArr = nVar.f23500g;
                    int i3 = i2 - 1;
                    nVar.f23499f = i3;
                    cVar = cVarArr[i3];
                    Objects.requireNonNull(cVar);
                    nVar.f23500g[nVar.f23499f] = null;
                } else {
                    cVar = new Allocation(new byte[nVar.f23495b], 0);
                }
            }
            C7153a aVar2 = new C7153a(this.f27112f.f27115b, this.f27108b);
            aVar.f27117d = cVar;
            aVar.f27118e = aVar2;
            aVar.f27116c = true;
        }
        return Math.min(i, (int) (this.f27112f.f27115b - this.f27113g));
    }
}
