package e.j.b.s.b0.g;

import com.alibaba.fastjson.asm.Opcodes;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.tencent.smtt.sdk.TbsListener;
import e.j.b.j;
import e.j.b.k;
import e.j.b.s.b0.a;
import e.j.b.s.b0.b;
import e.j.b.s.b0.c;
import e.j.b.s.b0.f;
import e.j.b.s.q;
import io.agora.rtc.Constants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* compiled from: RSSExpandedReader.java */
/* loaded from: classes.dex */
public final class d extends a {
    public static final int[] k = {7, 5, 4, 3, 1};
    public static final int[] l = {4, 20, 52, 104, TbsListener.ErrorCode.APK_INVALID};
    public static final int[] m = {0, 348, 1388, 2948, 3988};
    public static final int[][] n = {new int[]{1, 8, 4, 1}, new int[]{3, 6, 4, 1}, new int[]{3, 4, 6, 1}, new int[]{3, 2, 8, 1}, new int[]{2, 6, 5, 1}, new int[]{2, 2, 9, 1}};
    public static final int[][] o = {new int[]{1, 3, 9, 27, 81, 32, 96, 77}, new int[]{20, 60, 180, 118, TbsListener.ErrorCode.NEEDDOWNLOAD_4, 7, 21, 63}, new int[]{189, TbsListener.ErrorCode.NEEDDOWNLOAD_6, 13, 39, 117, TbsListener.ErrorCode.NEEDDOWNLOAD_1, TbsListener.ErrorCode.DEXOPT_EXCEPTION, TbsListener.ErrorCode.UNZIP_DIR_ERROR}, new int[]{Opcodes.INSTANCEOF, 157, 49, TbsListener.ErrorCode.NEEDDOWNLOAD_8, 19, 57, TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_1, 91}, new int[]{62, 186, 136, 197, 169, 85, 44, 132}, new int[]{Opcodes.INVOKEINTERFACE, 133, 188, TbsListener.ErrorCode.NEEDDOWNLOAD_3, 4, 12, 36, 108}, new int[]{113, 128, TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_3, 97, 80, 29, 87, 50}, new int[]{150, 28, 84, 41, 123, Opcodes.IFLE, 52, Constants.ERR_PUBLISH_STREAM_FORMAT_NOT_SUPPORTED}, new int[]{46, 138, TbsListener.ErrorCode.APK_VERSION_ERROR, Opcodes.NEW, 139, TbsListener.ErrorCode.UNZIP_IO_ERROR, 196, 166}, new int[]{76, 17, 51, 153, 37, 111, 122, Constants.ERR_PUBLISH_STREAM_NOT_FOUND}, new int[]{43, Constants.ERR_WATERMARK_READ, 176, 106, 107, 110, 119, TbsListener.ErrorCode.NEEDDOWNLOAD_7}, new int[]{16, 48, 144, 10, 30, 90, 59, 177}, new int[]{109, 116, 137, 200, Opcodes.GETSTATIC, 112, 125, TbsListener.ErrorCode.STARTDOWNLOAD_5}, new int[]{70, TbsListener.ErrorCode.ROM_NOT_ENOUGH, TbsListener.ErrorCode.EXCEED_DEXOPT_RETRY_NUM, TbsListener.ErrorCode.APK_PATH_ERROR, Opcodes.INVOKESTATIC, Constants.ERR_ENCRYPTED_STREAM_NOT_ALLOWED_PUBLISHED, 179, 115}, new int[]{134, 191, 151, 31, 93, 68, TbsListener.ErrorCode.APK_INVALID, 190}, new int[]{148, 22, 66, Opcodes.IFNULL, TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_2, 94, 71, 2}, new int[]{6, 18, 54, 162, 64, Opcodes.CHECKCAST, 154, 40}, new int[]{120, 149, 25, 75, 14, 42, 126, 167}, new int[]{79, 26, 78, 23, 69, TbsListener.ErrorCode.UNZIP_OTHER_ERROR, Opcodes.IFNONNULL, 175}, new int[]{103, 98, 83, 38, 114, 131, Opcodes.INVOKEVIRTUAL, 124}, new int[]{161, 61, Opcodes.INVOKESPECIAL, 127, TbsListener.ErrorCode.NEEDDOWNLOAD_TRUE, 88, 53, Opcodes.IF_ICMPEQ}, new int[]{55, 165, 73, 8, 24, 72, 5, 15}, new int[]{45, 135, 194, 160, 58, TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_4, 100, 89}};
    public static final int[][] p = {new int[]{0, 0}, new int[]{0, 1, 1}, new int[]{0, 2, 1, 3}, new int[]{0, 4, 1, 3, 2}, new int[]{0, 4, 1, 3, 3, 5}, new int[]{0, 4, 1, 3, 4, 5, 5}, new int[]{0, 0, 1, 1, 2, 2, 3, 3}, new int[]{0, 0, 1, 1, 2, 2, 3, 4, 4}, new int[]{0, 0, 1, 1, 2, 2, 3, 4, 5, 5}, new int[]{0, 0, 1, 1, 2, 3, 3, 4, 4, 5, 5}};

    /* renamed from: g  reason: collision with root package name */
    public final List<b> f11189g = new ArrayList(11);

    /* renamed from: h  reason: collision with root package name */
    public final List<c> f11190h = new ArrayList();

    /* renamed from: i  reason: collision with root package name */
    public final int[] f11191i = new int[2];
    public boolean j;

    public static boolean b(List<b> list) {
        int[][] iArr;
        boolean z;
        for (int[] iArr2 : p) {
            if (list.size() <= iArr2.length) {
                int i2 = 0;
                while (true) {
                    if (i2 >= list.size()) {
                        z = true;
                        break;
                    } else if (list.get(i2).a().c() != iArr2[i2]) {
                        z = false;
                        break;
                    } else {
                        i2++;
                    }
                }
                if (z) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // e.j.b.s.q
    public j a(int i2, e.j.b.o.a aVar, Map<DecodeHintType, ?> map) throws NotFoundException, FormatException {
        this.f11189g.clear();
        this.j = false;
        try {
            return a(a(i2, aVar));
        } catch (NotFoundException unused) {
            this.f11189g.clear();
            this.j = true;
            return a(a(i2, aVar));
        }
    }

    public final boolean g() {
        b bVar = this.f11189g.get(0);
        b b2 = bVar.b();
        b c2 = bVar.c();
        if (c2 == null) {
            return false;
        }
        int a2 = c2.a();
        int i2 = 2;
        for (int i3 = 1; i3 < this.f11189g.size(); i3++) {
            b bVar2 = this.f11189g.get(i3);
            a2 += bVar2.b().a();
            i2++;
            b c3 = bVar2.c();
            if (c3 != null) {
                a2 += c3.a();
                i2++;
            }
        }
        return ((i2 + (-4)) * TbsListener.ErrorCode.EXCEED_COPY_RETRY_NUM) + (a2 % TbsListener.ErrorCode.EXCEED_COPY_RETRY_NUM) == b2.b();
    }

    @Override // e.j.b.s.q, e.j.b.i
    public void reset() {
        this.f11189g.clear();
        this.f11190h.clear();
    }

    public b b(e.j.b.o.a aVar, List<b> list, int i2) throws NotFoundException {
        c a2;
        b bVar;
        boolean z = list.size() % 2 == 0;
        if (this.j) {
            z = !z;
        }
        int i3 = -1;
        boolean z2 = true;
        do {
            a(aVar, list, i3);
            a2 = a(aVar, i2, z);
            if (a2 == null) {
                i3 = a(aVar, this.f11191i[0]);
                continue;
            } else {
                z2 = false;
                continue;
            }
        } while (z2);
        b a3 = a(aVar, a2, z, true);
        if (list.isEmpty() || !list.get(list.size() - 1).d()) {
            try {
                bVar = a(aVar, a2, z, false);
            } catch (NotFoundException unused) {
                bVar = null;
            }
            return new b(a3, bVar, a2, true);
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public List<b> a(int i2, e.j.b.o.a aVar) throws NotFoundException {
        boolean z = false;
        while (!z) {
            try {
                this.f11189g.add(b(aVar, this.f11189g, i2));
            } catch (NotFoundException e2) {
                if (!this.f11189g.isEmpty()) {
                    z = true;
                } else {
                    throw e2;
                }
            }
        }
        if (g()) {
            return this.f11189g;
        }
        boolean z2 = !this.f11190h.isEmpty();
        a(i2, false);
        if (z2) {
            List<b> a2 = a(false);
            if (a2 != null) {
                return a2;
            }
            List<b> a3 = a(true);
            if (a3 != null) {
                return a3;
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public static void b(int[] iArr) {
        int length = iArr.length;
        for (int i2 = 0; i2 < length / 2; i2++) {
            int i3 = iArr[i2];
            int i4 = (length - i2) - 1;
            iArr[i2] = iArr[i4];
            iArr[i4] = i3;
        }
    }

    public final List<b> a(boolean z) {
        List<b> list = null;
        if (this.f11190h.size() > 25) {
            this.f11190h.clear();
            return null;
        }
        this.f11189g.clear();
        if (z) {
            Collections.reverse(this.f11190h);
        }
        try {
            list = a(new ArrayList(), 0);
        } catch (NotFoundException unused) {
        }
        if (z) {
            Collections.reverse(this.f11190h);
        }
        return list;
    }

    public final List<b> a(List<c> list, int i2) throws NotFoundException {
        while (i2 < this.f11190h.size()) {
            c cVar = this.f11190h.get(i2);
            this.f11189g.clear();
            for (c cVar2 : list) {
                this.f11189g.addAll(cVar2.a());
            }
            this.f11189g.addAll(cVar.a());
            if (b(this.f11189g)) {
                if (g()) {
                    return this.f11189g;
                }
                ArrayList arrayList = new ArrayList(list);
                arrayList.add(cVar);
                try {
                    return a(arrayList, i2 + 1);
                } catch (NotFoundException unused) {
                    continue;
                }
            }
            i2++;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public final void a(int i2, boolean z) {
        boolean z2 = false;
        int i3 = 0;
        boolean z3 = false;
        while (true) {
            if (i3 >= this.f11190h.size()) {
                break;
            }
            c cVar = this.f11190h.get(i3);
            if (cVar.b() > i2) {
                z2 = cVar.a(this.f11189g);
                break;
            } else {
                z3 = cVar.a(this.f11189g);
                i3++;
            }
        }
        if (!z2 && !z3 && !a((Iterable<b>) this.f11189g, (Iterable<c>) this.f11190h)) {
            this.f11190h.add(i3, new c(this.f11189g, i2, z));
            a(this.f11189g, this.f11190h);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x004c, code lost:
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void a(java.util.List<e.j.b.s.b0.g.b> r6, java.util.List<e.j.b.s.b0.g.c> r7) {
        /*
            java.util.Iterator r7 = r7.iterator()
        L_0x0004:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L_0x0056
            java.lang.Object r0 = r7.next()
            e.j.b.s.b0.g.c r0 = (e.j.b.s.b0.g.c) r0
            java.util.List r1 = r0.a()
            int r1 = r1.size()
            int r2 = r6.size()
            if (r1 == r2) goto L_0x0004
            java.util.List r0 = r0.a()
            java.util.Iterator r0 = r0.iterator()
        L_0x0026:
            boolean r1 = r0.hasNext()
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L_0x004f
            java.lang.Object r1 = r0.next()
            e.j.b.s.b0.g.b r1 = (e.j.b.s.b0.g.b) r1
            java.util.Iterator r4 = r6.iterator()
        L_0x0038:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x004b
            java.lang.Object r5 = r4.next()
            e.j.b.s.b0.g.b r5 = (e.j.b.s.b0.g.b) r5
            boolean r5 = r1.equals(r5)
            if (r5 == 0) goto L_0x0038
            goto L_0x004c
        L_0x004b:
            r3 = 0
        L_0x004c:
            if (r3 != 0) goto L_0x0026
            goto L_0x0050
        L_0x004f:
            r2 = 1
        L_0x0050:
            if (r2 == 0) goto L_0x0004
            r7.remove()
            goto L_0x0004
        L_0x0056:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: e.j.b.s.b0.g.d.a(java.util.List, java.util.List):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0043, code lost:
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean a(java.lang.Iterable<e.j.b.s.b0.g.b> r7, java.lang.Iterable<e.j.b.s.b0.g.c> r8) {
        /*
            java.util.Iterator r8 = r8.iterator()
        L_0x0004:
            boolean r0 = r8.hasNext()
            r1 = 0
            if (r0 == 0) goto L_0x0046
            java.lang.Object r0 = r8.next()
            e.j.b.s.b0.g.c r0 = (e.j.b.s.b0.g.c) r0
            java.util.Iterator r2 = r7.iterator()
        L_0x0015:
            boolean r3 = r2.hasNext()
            r4 = 1
            if (r3 == 0) goto L_0x0042
            java.lang.Object r3 = r2.next()
            e.j.b.s.b0.g.b r3 = (e.j.b.s.b0.g.b) r3
            java.util.List r5 = r0.a()
            java.util.Iterator r5 = r5.iterator()
        L_0x002a:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L_0x003e
            java.lang.Object r6 = r5.next()
            e.j.b.s.b0.g.b r6 = (e.j.b.s.b0.g.b) r6
            boolean r6 = r3.equals(r6)
            if (r6 == 0) goto L_0x002a
            r3 = 1
            goto L_0x003f
        L_0x003e:
            r3 = 0
        L_0x003f:
            if (r3 != 0) goto L_0x0015
            goto L_0x0043
        L_0x0042:
            r1 = 1
        L_0x0043:
            if (r1 == 0) goto L_0x0004
            return r4
        L_0x0046:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: e.j.b.s.b0.g.d.a(java.lang.Iterable, java.lang.Iterable):boolean");
    }

    public static j a(List<b> list) throws NotFoundException, FormatException {
        String c2 = e.j.b.s.b0.g.e.j.a(a.a(list)).c();
        k[] a2 = list.get(0).a().a();
        k[] a3 = list.get(list.size() - 1).a().a();
        return new j(c2, null, new k[]{a2[0], a2[1], a3[0], a3[1]}, BarcodeFormat.RSS_EXPANDED);
    }

    public static int a(e.j.b.o.a aVar, int i2) {
        if (aVar.b(i2)) {
            return aVar.c(aVar.d(i2));
        }
        return aVar.d(aVar.c(i2));
    }

    public final void a(e.j.b.o.a aVar, List<b> list, int i2) throws NotFoundException {
        int[] b2 = b();
        b2[0] = 0;
        b2[1] = 0;
        b2[2] = 0;
        b2[3] = 0;
        int c2 = aVar.c();
        if (i2 < 0) {
            i2 = list.isEmpty() ? 0 : list.get(list.size() - 1).a().b()[1];
        }
        boolean z = list.size() % 2 != 0;
        if (this.j) {
            z = !z;
        }
        boolean z2 = false;
        while (i2 < c2) {
            z2 = !aVar.b(i2);
            if (!z2) {
                break;
            }
            i2++;
        }
        int i3 = i2;
        int i4 = 0;
        while (i2 < c2) {
            if (aVar.b(i2) != z2) {
                b2[i4] = b2[i4] + 1;
            } else {
                if (i4 == 3) {
                    if (z) {
                        b(b2);
                    }
                    if (a.a(b2)) {
                        int[] iArr = this.f11191i;
                        iArr[0] = i3;
                        iArr[1] = i2;
                        return;
                    }
                    if (z) {
                        b(b2);
                    }
                    i3 += b2[0] + b2[1];
                    b2[0] = b2[2];
                    b2[1] = b2[3];
                    b2[2] = 0;
                    b2[3] = 0;
                    i4--;
                } else {
                    i4++;
                }
                b2[i4] = 1;
                z2 = !z2;
            }
            i2++;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public final c a(e.j.b.o.a aVar, int i2, boolean z) {
        int i3;
        int i4;
        int i5;
        if (z) {
            int i6 = this.f11191i[0] - 1;
            while (i6 >= 0 && !aVar.b(i6)) {
                i6--;
            }
            int i7 = i6 + 1;
            int[] iArr = this.f11191i;
            i3 = iArr[0] - i7;
            i4 = iArr[1];
            i5 = i7;
        } else {
            int[] iArr2 = this.f11191i;
            i5 = iArr2[0];
            int d2 = aVar.d(iArr2[1] + 1);
            i3 = d2 - this.f11191i[1];
            i4 = d2;
        }
        int[] b2 = b();
        System.arraycopy(b2, 0, b2, 1, b2.length - 1);
        b2[0] = i3;
        try {
            return new c(a.a(b2, n), new int[]{i5, i4}, i5, i4, i2);
        } catch (NotFoundException unused) {
            return null;
        }
    }

    public b a(e.j.b.o.a aVar, c cVar, boolean z, boolean z2) throws NotFoundException {
        int[] a2 = a();
        for (int i2 = 0; i2 < a2.length; i2++) {
            a2[i2] = 0;
        }
        if (z2) {
            q.b(aVar, cVar.b()[0], a2);
        } else {
            q.a(aVar, cVar.b()[1], a2);
            int i3 = 0;
            for (int length = a2.length - 1; i3 < length; length--) {
                int i4 = a2[i3];
                a2[i3] = a2[length];
                a2[length] = i4;
                i3++;
            }
        }
        float a3 = e.j.b.o.l.a.a(a2) / 17.0f;
        float f2 = (cVar.b()[1] - cVar.b()[0]) / 15.0f;
        if (Math.abs(a3 - f2) / f2 <= 0.3f) {
            int[] e2 = e();
            int[] c2 = c();
            float[] f3 = f();
            float[] d2 = d();
            for (int i5 = 0; i5 < a2.length; i5++) {
                float f4 = (a2[i5] * 1.0f) / a3;
                int i6 = (int) (0.5f + f4);
                int i7 = 8;
                if (i6 <= 0) {
                    if (f4 >= 0.3f) {
                        i7 = 1;
                    } else {
                        throw NotFoundException.getNotFoundInstance();
                    }
                } else if (i6 <= 8) {
                    i7 = i6;
                } else if (f4 > 8.7f) {
                    throw NotFoundException.getNotFoundInstance();
                }
                int i8 = i5 / 2;
                if ((i5 & 1) == 0) {
                    e2[i8] = i7;
                    f3[i8] = f4 - i7;
                } else {
                    c2[i8] = i7;
                    d2[i8] = f4 - i7;
                }
            }
            a(17);
            int c3 = (((cVar.c() * 4) + (z ? 0 : 2)) + (!z2 ? 1 : 0)) - 1;
            int i9 = 0;
            int i10 = 0;
            for (int length2 = e2.length - 1; length2 >= 0; length2--) {
                if (a(cVar, z, z2)) {
                    i9 += e2[length2] * o[c3][length2 * 2];
                }
                i10 += e2[length2];
            }
            int i11 = 0;
            for (int length3 = c2.length - 1; length3 >= 0; length3--) {
                if (a(cVar, z, z2)) {
                    i11 += c2[length3] * o[c3][(length3 * 2) + 1];
                }
            }
            int i12 = i9 + i11;
            if ((i10 & 1) != 0 || i10 > 13 || i10 < 4) {
                throw NotFoundException.getNotFoundInstance();
            }
            int i13 = (13 - i10) / 2;
            int i14 = k[i13];
            return new b((f.a(e2, i14, true) * l[i13]) + f.a(c2, 9 - i14, false) + m[i13], i12);
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public static boolean a(c cVar, boolean z, boolean z2) {
        return cVar.c() != 0 || !z || !z2;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:71:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(int r11) throws com.google.zxing.NotFoundException {
        /*
            Method dump skipped, instructions count: 202
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: e.j.b.s.b0.g.d.a(int):void");
    }
}
