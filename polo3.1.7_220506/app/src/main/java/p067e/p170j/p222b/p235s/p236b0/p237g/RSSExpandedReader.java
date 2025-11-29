package p067e.p170j.p222b.p235s.p236b0.p237g;

import com.alibaba.fastjson.asm.Opcodes;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.tencent.smtt.sdk.TbsListener;
import io.agora.rtc.Constants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p067e.p170j.p222b.Result;
import p067e.p170j.p222b.ResultPoint;
import p067e.p170j.p222b.p226o.BitArray;
import p067e.p170j.p222b.p226o.p227l.MathUtils;
import p067e.p170j.p222b.p235s.OneDReader;
import p067e.p170j.p222b.p235s.p236b0.AbstractRSSReader;
import p067e.p170j.p222b.p235s.p236b0.DataCharacter;
import p067e.p170j.p222b.p235s.p236b0.FinderPattern;
import p067e.p170j.p222b.p235s.p236b0.RSSUtils;
import p067e.p170j.p222b.p235s.p236b0.p237g.p238e.AbstractExpandedDecoder;

/* renamed from: e.j.b.s.b0.g.d */
/* loaded from: classes.dex */
public final class RSSExpandedReader extends AbstractRSSReader {

    /* renamed from: k */
    public static final int[] f16823k = {7, 5, 4, 3, 1};

    /* renamed from: l */
    public static final int[] f16824l = {4, 20, 52, 104, TbsListener.ErrorCode.APK_INVALID};

    /* renamed from: m */
    public static final int[] f16825m = {0, 348, 1388, 2948, 3988};

    /* renamed from: n */
    public static final int[][] f16826n = {new int[]{1, 8, 4, 1}, new int[]{3, 6, 4, 1}, new int[]{3, 4, 6, 1}, new int[]{3, 2, 8, 1}, new int[]{2, 6, 5, 1}, new int[]{2, 2, 9, 1}};

    /* renamed from: o */
    public static final int[][] f16827o = {new int[]{1, 3, 9, 27, 81, 32, 96, 77}, new int[]{20, 60, 180, 118, TbsListener.ErrorCode.NEEDDOWNLOAD_4, 7, 21, 63}, new int[]{189, TbsListener.ErrorCode.NEEDDOWNLOAD_6, 13, 39, 117, TbsListener.ErrorCode.NEEDDOWNLOAD_1, TbsListener.ErrorCode.DEXOPT_EXCEPTION, TbsListener.ErrorCode.UNZIP_DIR_ERROR}, new int[]{Opcodes.INSTANCEOF, 157, 49, TbsListener.ErrorCode.NEEDDOWNLOAD_8, 19, 57, TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_1, 91}, new int[]{62, 186, 136, 197, 169, 85, 44, 132}, new int[]{Opcodes.INVOKEINTERFACE, 133, 188, TbsListener.ErrorCode.NEEDDOWNLOAD_3, 4, 12, 36, 108}, new int[]{113, 128, TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_3, 97, 80, 29, 87, 50}, new int[]{150, 28, 84, 41, 123, Opcodes.IFLE, 52, Constants.ERR_PUBLISH_STREAM_FORMAT_NOT_SUPPORTED}, new int[]{46, 138, TbsListener.ErrorCode.APK_VERSION_ERROR, Opcodes.NEW, 139, TbsListener.ErrorCode.UNZIP_IO_ERROR, 196, 166}, new int[]{76, 17, 51, 153, 37, 111, 122, Constants.ERR_PUBLISH_STREAM_NOT_FOUND}, new int[]{43, Constants.ERR_WATERMARK_READ, 176, 106, 107, 110, 119, TbsListener.ErrorCode.NEEDDOWNLOAD_7}, new int[]{16, 48, 144, 10, 30, 90, 59, 177}, new int[]{109, 116, 137, 200, Opcodes.GETSTATIC, 112, 125, TbsListener.ErrorCode.STARTDOWNLOAD_5}, new int[]{70, TbsListener.ErrorCode.ROM_NOT_ENOUGH, TbsListener.ErrorCode.EXCEED_DEXOPT_RETRY_NUM, TbsListener.ErrorCode.APK_PATH_ERROR, Opcodes.INVOKESTATIC, Constants.ERR_ENCRYPTED_STREAM_NOT_ALLOWED_PUBLISHED, 179, 115}, new int[]{134, 191, 151, 31, 93, 68, TbsListener.ErrorCode.APK_INVALID, 190}, new int[]{148, 22, 66, Opcodes.IFNULL, TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_2, 94, 71, 2}, new int[]{6, 18, 54, 162, 64, Opcodes.CHECKCAST, 154, 40}, new int[]{120, 149, 25, 75, 14, 42, 126, 167}, new int[]{79, 26, 78, 23, 69, TbsListener.ErrorCode.UNZIP_OTHER_ERROR, Opcodes.IFNONNULL, 175}, new int[]{103, 98, 83, 38, 114, 131, Opcodes.INVOKEVIRTUAL, 124}, new int[]{161, 61, Opcodes.INVOKESPECIAL, 127, TbsListener.ErrorCode.NEEDDOWNLOAD_TRUE, 88, 53, Opcodes.IF_ICMPEQ}, new int[]{55, 165, 73, 8, 24, 72, 5, 15}, new int[]{45, 135, 194, 160, 58, TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_4, 100, 89}};

    /* renamed from: p */
    public static final int[][] f16828p = {new int[]{0, 0}, new int[]{0, 1, 1}, new int[]{0, 2, 1, 3}, new int[]{0, 4, 1, 3, 2}, new int[]{0, 4, 1, 3, 3, 5}, new int[]{0, 4, 1, 3, 4, 5, 5}, new int[]{0, 0, 1, 1, 2, 2, 3, 3}, new int[]{0, 0, 1, 1, 2, 2, 3, 4, 4}, new int[]{0, 0, 1, 1, 2, 2, 3, 4, 5, 5}, new int[]{0, 0, 1, 1, 2, 3, 3, 4, 4, 5, 5}};

    /* renamed from: g */
    public final List<ExpandedPair> f16829g = new ArrayList(11);

    /* renamed from: h */
    public final List<ExpandedRow> f16830h = new ArrayList();

    /* renamed from: i */
    public final int[] f16831i = new int[2];

    /* renamed from: j */
    public boolean f16832j;

    /* renamed from: b */
    public static boolean m5559b(List<ExpandedPair> list) {
        int[][] iArr;
        boolean z;
        for (int[] iArr2 : f16828p) {
            if (list.size() <= iArr2.length) {
                int i = 0;
                while (true) {
                    if (i >= list.size()) {
                        z = true;
                        break;
                    } else if (list.get(i).m5582a().m5597c() != iArr2[i]) {
                        z = false;
                        break;
                    } else {
                        i++;
                    }
                }
                if (z) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // p067e.p170j.p222b.p235s.OneDReader
    /* renamed from: a */
    public Result mo5467a(int i, BitArray aVar, Map<DecodeHintType, ?> map) throws NotFoundException, FormatException {
        this.f16829g.clear();
        this.f16832j = false;
        try {
            return m5564a(m5572a(i, aVar));
        } catch (NotFoundException unused) {
            this.f16829g.clear();
            this.f16832j = true;
            return m5564a(m5572a(i, aVar));
        }
    }

    /* renamed from: g */
    public final boolean m5557g() {
        ExpandedPair bVar = this.f16829g.get(0);
        DataCharacter b = bVar.m5579b();
        DataCharacter c = bVar.m5578c();
        if (c == null) {
            return false;
        }
        int a = c.m5601a();
        int i = 2;
        for (int i2 = 1; i2 < this.f16829g.size(); i2++) {
            ExpandedPair bVar2 = this.f16829g.get(i2);
            a += bVar2.m5579b().m5601a();
            i++;
            DataCharacter c2 = bVar2.m5578c();
            if (c2 != null) {
                a += c2.m5601a();
                i++;
            }
        }
        return ((i + (-4)) * TbsListener.ErrorCode.EXCEED_COPY_RETRY_NUM) + (a % TbsListener.ErrorCode.EXCEED_COPY_RETRY_NUM) == b.m5600b();
    }

    @Override // p067e.p170j.p222b.p235s.OneDReader, p067e.p170j.p222b.Reader
    public void reset() {
        this.f16829g.clear();
        this.f16830h.clear();
    }

    /* renamed from: b */
    public ExpandedPair m5560b(BitArray aVar, List<ExpandedPair> list, int i) throws NotFoundException {
        FinderPattern a;
        DataCharacter bVar;
        boolean z = list.size() % 2 == 0;
        if (this.f16832j) {
            z = !z;
        }
        int i2 = -1;
        boolean z2 = true;
        do {
            m5567a(aVar, list, i2);
            a = m5569a(aVar, i, z);
            if (a == null) {
                i2 = m5570a(aVar, this.f16831i[0]);
                continue;
            } else {
                z2 = false;
                continue;
            }
        } while (z2);
        DataCharacter a2 = m5568a(aVar, a, z, true);
        if (list.isEmpty() || !list.get(list.size() - 1).m5577d()) {
            try {
                bVar = m5568a(aVar, a, z, false);
            } catch (NotFoundException unused) {
                bVar = null;
            }
            return new ExpandedPair(a2, bVar, a, true);
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* renamed from: a */
    public List<ExpandedPair> m5572a(int i, BitArray aVar) throws NotFoundException {
        boolean z = false;
        while (!z) {
            try {
                this.f16829g.add(m5560b(aVar, this.f16829g, i));
            } catch (NotFoundException e) {
                if (!this.f16829g.isEmpty()) {
                    z = true;
                } else {
                    throw e;
                }
            }
        }
        if (m5557g()) {
            return this.f16829g;
        }
        boolean z2 = !this.f16830h.isEmpty();
        m5571a(i, false);
        if (z2) {
            List<ExpandedPair> a = m5561a(false);
            if (a != null) {
                return a;
            }
            List<ExpandedPair> a2 = m5561a(true);
            if (a2 != null) {
                return a2;
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* renamed from: b */
    public static void m5558b(int[] iArr) {
        int length = iArr.length;
        for (int i = 0; i < length / 2; i++) {
            int i2 = iArr[i];
            int i3 = (length - i) - 1;
            iArr[i] = iArr[i3];
            iArr[i3] = i2;
        }
    }

    /* renamed from: a */
    public final List<ExpandedPair> m5561a(boolean z) {
        List<ExpandedPair> list = null;
        if (this.f16830h.size() > 25) {
            this.f16830h.clear();
            return null;
        }
        this.f16829g.clear();
        if (z) {
            Collections.reverse(this.f16830h);
        }
        try {
            list = m5563a(new ArrayList(), 0);
        } catch (NotFoundException unused) {
        }
        if (z) {
            Collections.reverse(this.f16830h);
        }
        return list;
    }

    /* renamed from: a */
    public final List<ExpandedPair> m5563a(List<ExpandedRow> list, int i) throws NotFoundException {
        while (i < this.f16830h.size()) {
            ExpandedRow cVar = this.f16830h.get(i);
            this.f16829g.clear();
            for (ExpandedRow cVar2 : list) {
                this.f16829g.addAll(cVar2.m5576a());
            }
            this.f16829g.addAll(cVar.m5576a());
            if (m5559b(this.f16829g)) {
                if (m5557g()) {
                    return this.f16829g;
                }
                ArrayList arrayList = new ArrayList(list);
                arrayList.add(cVar);
                try {
                    return m5563a(arrayList, i + 1);
                } catch (NotFoundException unused) {
                    continue;
                }
            }
            i++;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* renamed from: a */
    public final void m5571a(int i, boolean z) {
        boolean z2 = false;
        int i2 = 0;
        boolean z3 = false;
        while (true) {
            if (i2 >= this.f16830h.size()) {
                break;
            }
            ExpandedRow cVar = this.f16830h.get(i2);
            if (cVar.m5574b() > i) {
                z2 = cVar.m5575a(this.f16829g);
                break;
            } else {
                z3 = cVar.m5575a(this.f16829g);
                i2++;
            }
        }
        if (!z2 && !z3 && !m5565a((Iterable<ExpandedPair>) this.f16829g, (Iterable<ExpandedRow>) this.f16830h)) {
            this.f16830h.add(i2, new ExpandedRow(this.f16829g, i, z));
            m5562a(this.f16829g, this.f16830h);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x004c, code lost:
        continue;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m5562a(List<ExpandedPair> list, List<ExpandedRow> list2) {
        boolean z;
        Iterator<ExpandedRow> it = list2.iterator();
        while (it.hasNext()) {
            ExpandedRow next = it.next();
            if (next.m5576a().size() != list.size()) {
                Iterator<ExpandedPair> it2 = next.m5576a().iterator();
                while (true) {
                    z = false;
                    boolean z2 = true;
                    if (!it2.hasNext()) {
                        z = true;
                        break;
                    }
                    ExpandedPair next2 = it2.next();
                    Iterator<ExpandedPair> it3 = list.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            if (next2.equals(it3.next())) {
                                break;
                            }
                        } else {
                            z2 = false;
                            continue;
                            break;
                        }
                    }
                    if (!z2) {
                        break;
                    }
                }
                if (z) {
                    it.remove();
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0043, code lost:
        continue;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m5565a(Iterable<ExpandedPair> iterable, Iterable<ExpandedRow> iterable2) {
        boolean z;
        boolean z2;
        Iterator<ExpandedRow> it = iterable2.iterator();
        do {
            z = false;
            if (it.hasNext()) {
                ExpandedRow next = it.next();
                Iterator<ExpandedPair> it2 = iterable.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z = true;
                        continue;
                        break;
                    }
                    ExpandedPair next2 = it2.next();
                    Iterator<ExpandedPair> it3 = next.m5576a().iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            if (next2.equals(it3.next())) {
                                z2 = true;
                                continue;
                                break;
                            }
                        } else {
                            z2 = false;
                            continue;
                            break;
                        }
                    }
                    if (!z2) {
                        break;
                    }
                }
            } else {
                return false;
            }
        } while (!z);
        return true;
    }

    /* renamed from: a */
    public static Result m5564a(List<ExpandedPair> list) throws NotFoundException, FormatException {
        String c = AbstractExpandedDecoder.m5548a(BitArrayBuilder.m5583a(list)).mo5546c();
        ResultPoint[] a = list.get(0).m5582a().m5599a();
        ResultPoint[] a2 = list.get(list.size() - 1).m5582a().m5599a();
        return new Result(c, null, new ResultPoint[]{a[0], a[1], a2[0], a2[1]}, BarcodeFormat.RSS_EXPANDED);
    }

    /* renamed from: a */
    public static int m5570a(BitArray aVar, int i) {
        if (aVar.m5833b(i)) {
            return aVar.m5829c(aVar.m5827d(i));
        }
        return aVar.m5827d(aVar.m5829c(i));
    }

    /* renamed from: a */
    public final void m5567a(BitArray aVar, List<ExpandedPair> list, int i) throws NotFoundException {
        int[] b = m5607b();
        b[0] = 0;
        b[1] = 0;
        b[2] = 0;
        b[3] = 0;
        int c = aVar.m5830c();
        if (i < 0) {
            i = list.isEmpty() ? 0 : list.get(list.size() - 1).m5582a().m5598b()[1];
        }
        boolean z = list.size() % 2 != 0;
        if (this.f16832j) {
            z = !z;
        }
        boolean z2 = false;
        while (i < c) {
            z2 = !aVar.m5833b(i);
            if (!z2) {
                break;
            }
            i++;
        }
        int i2 = i;
        int i3 = 0;
        while (i < c) {
            if (aVar.m5833b(i) != z2) {
                b[i3] = b[i3] + 1;
            } else {
                if (i3 == 3) {
                    if (z) {
                        m5558b(b);
                    }
                    if (AbstractRSSReader.m5610a(b)) {
                        int[] iArr = this.f16831i;
                        iArr[0] = i2;
                        iArr[1] = i;
                        return;
                    }
                    if (z) {
                        m5558b(b);
                    }
                    i2 += b[0] + b[1];
                    b[0] = b[2];
                    b[1] = b[3];
                    b[2] = 0;
                    b[3] = 0;
                    i3--;
                } else {
                    i3++;
                }
                b[i3] = 1;
                z2 = !z2;
            }
            i++;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* renamed from: a */
    public final FinderPattern m5569a(BitArray aVar, int i, boolean z) {
        int i2;
        int i3;
        int i4;
        if (z) {
            int i5 = this.f16831i[0] - 1;
            while (i5 >= 0 && !aVar.m5833b(i5)) {
                i5--;
            }
            int i6 = i5 + 1;
            int[] iArr = this.f16831i;
            i2 = iArr[0] - i6;
            i3 = iArr[1];
            i4 = i6;
        } else {
            int[] iArr2 = this.f16831i;
            i4 = iArr2[0];
            int d = aVar.m5827d(iArr2[1] + 1);
            i2 = d - this.f16831i[1];
            i3 = d;
        }
        int[] b = m5607b();
        System.arraycopy(b, 0, b, 1, b.length - 1);
        b[0] = i2;
        try {
            return new FinderPattern(AbstractRSSReader.m5608a(b, f16826n), new int[]{i4, i3}, i4, i3, i);
        } catch (NotFoundException unused) {
            return null;
        }
    }

    /* renamed from: a */
    public DataCharacter m5568a(BitArray aVar, FinderPattern cVar, boolean z, boolean z2) throws NotFoundException {
        int[] a = m5611a();
        for (int i = 0; i < a.length; i++) {
            a[i] = 0;
        }
        if (z2) {
            OneDReader.m5482b(aVar, cVar.m5598b()[0], a);
        } else {
            OneDReader.m5485a(aVar, cVar.m5598b()[1], a);
            int i2 = 0;
            for (int length = a.length - 1; i2 < length; length--) {
                int i3 = a[i2];
                a[i2] = a[length];
                a[length] = i3;
                i2++;
            }
        }
        float a2 = MathUtils.m5767a(a) / 17.0f;
        float f = (cVar.m5598b()[1] - cVar.m5598b()[0]) / 15.0f;
        if (Math.abs(a2 - f) / f <= 0.3f) {
            int[] e = m5603e();
            int[] c = m5605c();
            float[] f2 = m5602f();
            float[] d = m5604d();
            for (int i4 = 0; i4 < a.length; i4++) {
                float f3 = (a[i4] * 1.0f) / a2;
                int i5 = (int) (0.5f + f3);
                int i6 = 8;
                if (i5 <= 0) {
                    if (f3 >= 0.3f) {
                        i6 = 1;
                    } else {
                        throw NotFoundException.getNotFoundInstance();
                    }
                } else if (i5 <= 8) {
                    i6 = i5;
                } else if (f3 > 8.7f) {
                    throw NotFoundException.getNotFoundInstance();
                }
                int i7 = i4 / 2;
                if ((i4 & 1) == 0) {
                    e[i7] = i6;
                    f2[i7] = f3 - i6;
                } else {
                    c[i7] = i6;
                    d[i7] = f3 - i6;
                }
            }
            m5573a(17);
            int c2 = (((cVar.m5597c() * 4) + (z ? 0 : 2)) + (!z2 ? 1 : 0)) - 1;
            int i8 = 0;
            int i9 = 0;
            for (int length2 = e.length - 1; length2 >= 0; length2--) {
                if (m5566a(cVar, z, z2)) {
                    i8 += e[length2] * f16827o[c2][length2 * 2];
                }
                i9 += e[length2];
            }
            int i10 = 0;
            for (int length3 = c.length - 1; length3 >= 0; length3--) {
                if (m5566a(cVar, z, z2)) {
                    i10 += c[length3] * f16827o[c2][(length3 * 2) + 1];
                }
            }
            int i11 = i8 + i10;
            if ((i9 & 1) != 0 || i9 > 13 || i9 < 4) {
                throw NotFoundException.getNotFoundInstance();
            }
            int i12 = (13 - i9) / 2;
            int i13 = f16823k[i12];
            return new DataCharacter((RSSUtils.m5584a(e, i13, true) * f16824l[i12]) + RSSUtils.m5584a(c, 9 - i13, false) + f16825m[i12], i11);
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* renamed from: a */
    public static boolean m5566a(FinderPattern cVar, boolean z, boolean z2) {
        return cVar.m5597c() != 0 || !z || !z2;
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
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m5573a(int i) throws NotFoundException {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int i2;
        int a = MathUtils.m5767a(m5603e());
        int a2 = MathUtils.m5767a(m5605c());
        boolean z5 = false;
        if (a > 13) {
            z2 = true;
        } else {
            z2 = false;
            if (a < 4) {
                z = true;
                if (a2 <= 13) {
                    z4 = false;
                    z3 = true;
                } else {
                    z4 = a2 < 4;
                    z3 = false;
                }
                i2 = (a + a2) - i;
                boolean z6 = (a & 1) != 1;
                if ((a2 & 1) == 0) {
                    z5 = true;
                }
                if (i2 != 1) {
                    if (z6) {
                        if (z5) {
                            throw NotFoundException.getNotFoundInstance();
                        }
                        z2 = true;
                        if (z) {
                            if (!z2) {
                                AbstractRSSReader.m5606b(m5603e(), m5602f());
                            } else {
                                throw NotFoundException.getNotFoundInstance();
                            }
                        }
                        if (z2) {
                            AbstractRSSReader.m5609a(m5603e(), m5602f());
                        }
                        if (z4) {
                            if (!z3) {
                                AbstractRSSReader.m5606b(m5605c(), m5602f());
                            } else {
                                throw NotFoundException.getNotFoundInstance();
                            }
                        }
                        if (z3) {
                            AbstractRSSReader.m5609a(m5605c(), m5604d());
                            return;
                        }
                        return;
                    } else if (z5) {
                        z3 = true;
                        if (z) {
                        }
                        if (z2) {
                        }
                        if (z4) {
                        }
                        if (z3) {
                        }
                    } else {
                        throw NotFoundException.getNotFoundInstance();
                    }
                } else if (i2 == -1) {
                    if (z6) {
                        if (z5) {
                            throw NotFoundException.getNotFoundInstance();
                        }
                        z = true;
                        if (z) {
                        }
                        if (z2) {
                        }
                        if (z4) {
                        }
                        if (z3) {
                        }
                    } else if (z5) {
                        z4 = true;
                        if (z) {
                        }
                        if (z2) {
                        }
                        if (z4) {
                        }
                        if (z3) {
                        }
                    } else {
                        throw NotFoundException.getNotFoundInstance();
                    }
                } else if (i2 != 0) {
                    throw NotFoundException.getNotFoundInstance();
                } else if (!z6) {
                    if (z5) {
                        throw NotFoundException.getNotFoundInstance();
                    }
                    if (z) {
                    }
                    if (z2) {
                    }
                    if (z4) {
                    }
                    if (z3) {
                    }
                } else if (!z5) {
                    throw NotFoundException.getNotFoundInstance();
                } else if (a < a2) {
                    z3 = true;
                    z = true;
                    if (z) {
                    }
                    if (z2) {
                    }
                    if (z4) {
                    }
                    if (z3) {
                    }
                } else {
                    z4 = true;
                    z2 = true;
                    if (z) {
                    }
                    if (z2) {
                    }
                    if (z4) {
                    }
                    if (z3) {
                    }
                }
            }
        }
        z = false;
        if (a2 <= 13) {
        }
        i2 = (a + a2) - i;
        if ((a & 1) != 1) {
        }
        if ((a2 & 1) == 0) {
        }
        if (i2 != 1) {
        }
    }
}
