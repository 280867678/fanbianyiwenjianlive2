package okio;

import java.util.AbstractList;
import java.util.List;
import java.util.RandomAccess;

/* loaded from: classes3.dex */
public final class Options extends AbstractList<ByteString> implements RandomAccess {

    /* renamed from: a */
    public final ByteString[] f42218a;

    /* renamed from: b */
    public final int[] f42219b;

    public Options(ByteString[] byteStringArr, int[] iArr) {
        this.f42218a = byteStringArr;
        this.f42219b = iArr;
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x00bc, code lost:
        continue;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static okio.Options m2489a(okio.ByteString... r10) {
        /*
            Method dump skipped, instructions count: 266
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.Options.m2489a(okio.ByteString[]):okio.Options");
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f42218a.length;
    }

    @Override // java.util.AbstractList, java.util.List
    public ByteString get(int i) {
        return this.f42218a[i];
    }

    /* renamed from: a */
    public static void m2491a(long j, Buffer buffer, int i, List<ByteString> list, int i2, int i3, List<Integer> list2) {
        int i4;
        int i5;
        Buffer buffer2;
        int i6;
        int i7 = i2;
        if (i7 < i3) {
            for (int i8 = i7; i8 < i3; i8++) {
                if (list.get(i8).mo2435h() < i) {
                    throw new AssertionError();
                }
            }
            ByteString byteString = list.get(i2);
            ByteString byteString2 = list.get(i3 - 1);
            int i9 = -1;
            if (i == byteString.mo2435h()) {
                i9 = list2.get(i7).intValue();
                i7++;
                byteString = list.get(i7);
            }
            int i10 = i7;
            if (byteString.mo2446a(i) != byteString2.mo2446a(i)) {
                int i11 = 1;
                for (int i12 = i10 + 1; i12 < i3; i12++) {
                    if (list.get(i12 - 1).mo2446a(i) != list.get(i12).mo2446a(i)) {
                        i11++;
                    }
                }
                long a = j + m2490a(buffer) + 2 + (i11 * 2);
                buffer.writeInt(i11);
                buffer.writeInt(i9);
                for (int i13 = i10; i13 < i3; i13++) {
                    byte a2 = list.get(i13).mo2446a(i);
                    if (i13 == i10 || a2 != list.get(i13 - 1).mo2446a(i)) {
                        buffer.writeInt(a2 & 255);
                    }
                }
                Buffer buffer3 = new Buffer();
                int i14 = i10;
                while (i14 < i3) {
                    byte a3 = list.get(i14).mo2446a(i);
                    int i15 = i14 + 1;
                    int i16 = i15;
                    while (true) {
                        if (i16 >= i3) {
                            i5 = i3;
                            break;
                        } else if (a3 != list.get(i16).mo2446a(i)) {
                            i5 = i16;
                            break;
                        } else {
                            i16++;
                        }
                    }
                    if (i15 == i5 && i + 1 == list.get(i14).mo2435h()) {
                        buffer.writeInt(list2.get(i14).intValue());
                        i6 = i5;
                        buffer2 = buffer3;
                    } else {
                        buffer.writeInt((int) ((m2490a(buffer3) + a) * (-1)));
                        i6 = i5;
                        buffer2 = buffer3;
                        m2491a(a, buffer3, i + 1, list, i14, i5, list2);
                    }
                    buffer3 = buffer2;
                    i14 = i6;
                }
                Buffer buffer4 = buffer3;
                buffer.mo2430b(buffer4, buffer4.size());
                return;
            }
            int min = Math.min(byteString.mo2435h(), byteString2.mo2435h());
            int i17 = 0;
            for (int i18 = i; i18 < min && byteString.mo2446a(i18) == byteString2.mo2446a(i18); i18++) {
                i17++;
            }
            long a4 = 1 + j + m2490a(buffer) + 2 + i17;
            buffer.writeInt(-i17);
            buffer.writeInt(i9);
            int i19 = i;
            while (true) {
                i4 = i + i17;
                if (i19 >= i4) {
                    break;
                }
                buffer.writeInt(byteString.mo2446a(i19) & 255);
                i19++;
            }
            if (i10 + 1 != i3) {
                Buffer buffer5 = new Buffer();
                buffer.writeInt((int) ((m2490a(buffer5) + a4) * (-1)));
                m2491a(a4, buffer5, i4, list, i10, i3, list2);
                buffer.mo2430b(buffer5, buffer5.size());
            } else if (i4 == list.get(i10).mo2435h()) {
                buffer.writeInt(list2.get(i10).intValue());
            } else {
                throw new AssertionError();
            }
        } else {
            throw new AssertionError();
        }
    }

    /* renamed from: a */
    public static int m2490a(Buffer buffer) {
        return (int) (buffer.size() / 4);
    }
}
