package com.google.android.exoplayer2.source;

import java.util.Arrays;
import java.util.Random;

/* loaded from: classes.dex */
public interface ShuffleOrder {

    /* loaded from: classes.dex */
    public static class DefaultShuffleOrder implements ShuffleOrder {

        /* renamed from: a */
        public final Random f16810a;

        /* renamed from: b */
        public final int[] f16811b;

        /* renamed from: c */
        public final int[] f16812c;

        public DefaultShuffleOrder(int i) {
            this(i, new Random());
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        /* renamed from: a */
        public int mo28000a(int i) {
            int i2 = this.f16812c[i] - 1;
            if (i2 >= 0) {
                return this.f16811b[i2];
            }
            return -1;
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        /* renamed from: b */
        public int mo27997b(int i) {
            int i2 = this.f16812c[i] + 1;
            int[] iArr = this.f16811b;
            if (i2 < iArr.length) {
                return iArr[i2];
            }
            return -1;
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        /* renamed from: c */
        public int mo27995c() {
            int[] iArr = this.f16811b;
            if (iArr.length > 0) {
                return iArr[0];
            }
            return -1;
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        public int getLength() {
            return this.f16811b.length;
        }

        public DefaultShuffleOrder(int i, Random random) {
            this(m28002a(i, random), random);
        }

        public DefaultShuffleOrder(int[] iArr, Random random) {
            this.f16811b = iArr;
            this.f16810a = random;
            this.f16812c = new int[iArr.length];
            for (int i = 0; i < iArr.length; i++) {
                this.f16812c[iArr[i]] = i;
            }
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        /* renamed from: a */
        public int mo28001a() {
            int[] iArr = this.f16811b;
            if (iArr.length > 0) {
                return iArr[iArr.length - 1];
            }
            return -1;
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        /* renamed from: b */
        public ShuffleOrder mo27996b(int i, int i2) {
            int[] iArr = new int[i2];
            int[] iArr2 = new int[i2];
            int i3 = 0;
            while (i3 < i2) {
                iArr[i3] = this.f16810a.nextInt(this.f16811b.length + 1);
                int i4 = i3 + 1;
                int nextInt = this.f16810a.nextInt(i4);
                iArr2[i3] = iArr2[nextInt];
                iArr2[nextInt] = i3 + i;
                i3 = i4;
            }
            Arrays.sort(iArr);
            int[] iArr3 = new int[this.f16811b.length + i2];
            int i5 = 0;
            int i6 = 0;
            for (int i7 = 0; i7 < this.f16811b.length + i2; i7++) {
                if (i5 >= i2 || i6 != iArr[i5]) {
                    i6++;
                    iArr3[i7] = this.f16811b[i6];
                    if (iArr3[i7] >= i) {
                        iArr3[i7] = iArr3[i7] + i2;
                    }
                } else {
                    i5++;
                    iArr3[i7] = iArr2[i5];
                }
            }
            return new DefaultShuffleOrder(iArr3, new Random(this.f16810a.nextLong()));
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        /* renamed from: a */
        public ShuffleOrder mo27999a(int i, int i2) {
            int i3 = i2 - i;
            int[] iArr = new int[this.f16811b.length - i3];
            int i4 = 0;
            int i5 = 0;
            while (true) {
                int[] iArr2 = this.f16811b;
                if (i4 >= iArr2.length) {
                    return new DefaultShuffleOrder(iArr, new Random(this.f16810a.nextLong()));
                }
                if (iArr2[i4] < i || iArr2[i4] >= i2) {
                    int i6 = i4 - i5;
                    int[] iArr3 = this.f16811b;
                    iArr[i6] = iArr3[i4] >= i ? iArr3[i4] - i3 : iArr3[i4];
                } else {
                    i5++;
                }
                i4++;
            }
        }

        /* renamed from: a */
        public static int[] m28002a(int i, Random random) {
            int[] iArr = new int[i];
            int i2 = 0;
            while (i2 < i) {
                int i3 = i2 + 1;
                int nextInt = random.nextInt(i3);
                iArr[i2] = iArr[nextInt];
                iArr[nextInt] = i2;
                i2 = i3;
            }
            return iArr;
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        /* renamed from: b */
        public ShuffleOrder mo27998b() {
            return new DefaultShuffleOrder(0, new Random(this.f16810a.nextLong()));
        }
    }

    /* loaded from: classes.dex */
    public static final class UnshuffledShuffleOrder implements ShuffleOrder {

        /* renamed from: a */
        public final int f16813a;

        public UnshuffledShuffleOrder(int i) {
            this.f16813a = i;
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        /* renamed from: a */
        public int mo28001a() {
            int i = this.f16813a;
            if (i > 0) {
                return i - 1;
            }
            return -1;
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        /* renamed from: a */
        public int mo28000a(int i) {
            int i2 = i - 1;
            if (i2 >= 0) {
                return i2;
            }
            return -1;
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        /* renamed from: b */
        public int mo27997b(int i) {
            int i2 = i + 1;
            if (i2 < this.f16813a) {
                return i2;
            }
            return -1;
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        /* renamed from: c */
        public int mo27995c() {
            return this.f16813a > 0 ? 0 : -1;
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        public int getLength() {
            return this.f16813a;
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        /* renamed from: a */
        public ShuffleOrder mo27999a(int i, int i2) {
            return new UnshuffledShuffleOrder((this.f16813a - i2) + i);
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        /* renamed from: b */
        public ShuffleOrder mo27996b(int i, int i2) {
            return new UnshuffledShuffleOrder(this.f16813a + i2);
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        /* renamed from: b */
        public ShuffleOrder mo27998b() {
            return new UnshuffledShuffleOrder(0);
        }
    }

    /* renamed from: a */
    int mo28001a();

    /* renamed from: a */
    int mo28000a(int i);

    /* renamed from: a */
    ShuffleOrder mo27999a(int i, int i2);

    /* renamed from: b */
    int mo27997b(int i);

    /* renamed from: b */
    ShuffleOrder mo27998b();

    /* renamed from: b */
    ShuffleOrder mo27996b(int i, int i2);

    /* renamed from: c */
    int mo27995c();

    int getLength();
}
