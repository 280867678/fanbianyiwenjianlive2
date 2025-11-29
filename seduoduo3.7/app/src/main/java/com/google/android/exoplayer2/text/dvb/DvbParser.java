package com.google.android.exoplayer2.text.dvb;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.ParsableBitArray;
import com.google.android.exoplayer2.util.Util;
import com.tencent.smtt.sdk.TbsListener;
import com.tencent.smtt.sdk.WebView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class DvbParser {

    /* renamed from: a */
    public static final byte[] f18164a = {0, 7, 8, 15};

    /* renamed from: b */
    public static final byte[] f18165b = {0, 119, -120, -1};

    /* renamed from: c */
    public static final byte[] f18166c = {0, 17, 34, 51, 68, 85, 102, 119, -120, -103, -86, -69, -52, -35, -18, -1};

    /* renamed from: d */
    public final Paint f18167d = new Paint();

    /* renamed from: e */
    public final Paint f18168e = new Paint();

    /* renamed from: f */
    public final Canvas f18169f = new Canvas();

    /* renamed from: g */
    public final DisplayDefinition f18170g = new DisplayDefinition(719, 575, 0, 719, 0, 575);

    /* renamed from: h */
    public final ClutDefinition f18171h = new ClutDefinition(0, m26843a(), m26833b(), m26829c());

    /* renamed from: i */
    public final SubtitleService f18172i;

    /* renamed from: j */
    public Bitmap f18173j;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class ClutDefinition {

        /* renamed from: a */
        public final int f18174a;

        /* renamed from: b */
        public final int[] f18175b;

        /* renamed from: c */
        public final int[] f18176c;

        /* renamed from: d */
        public final int[] f18177d;

        public ClutDefinition(int i, int[] iArr, int[] iArr2, int[] iArr3) {
            this.f18174a = i;
            this.f18175b = iArr;
            this.f18176c = iArr2;
            this.f18177d = iArr3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class DisplayDefinition {

        /* renamed from: a */
        public final int f18178a;

        /* renamed from: b */
        public final int f18179b;

        /* renamed from: c */
        public final int f18180c;

        /* renamed from: d */
        public final int f18181d;

        /* renamed from: e */
        public final int f18182e;

        /* renamed from: f */
        public final int f18183f;

        public DisplayDefinition(int i, int i2, int i3, int i4, int i5, int i6) {
            this.f18178a = i;
            this.f18179b = i2;
            this.f18180c = i3;
            this.f18181d = i4;
            this.f18182e = i5;
            this.f18183f = i6;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class ObjectData {

        /* renamed from: a */
        public final int f18184a;

        /* renamed from: b */
        public final boolean f18185b;

        /* renamed from: c */
        public final byte[] f18186c;

        /* renamed from: d */
        public final byte[] f18187d;

        public ObjectData(int i, boolean z, byte[] bArr, byte[] bArr2) {
            this.f18184a = i;
            this.f18185b = z;
            this.f18186c = bArr;
            this.f18187d = bArr2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class PageComposition {

        /* renamed from: a */
        public final int f18188a;

        /* renamed from: b */
        public final int f18189b;

        /* renamed from: c */
        public final int f18190c;

        /* renamed from: d */
        public final SparseArray<PageRegion> f18191d;

        public PageComposition(int i, int i2, int i3, SparseArray<PageRegion> sparseArray) {
            this.f18188a = i;
            this.f18189b = i2;
            this.f18190c = i3;
            this.f18191d = sparseArray;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class PageRegion {

        /* renamed from: a */
        public final int f18192a;

        /* renamed from: b */
        public final int f18193b;

        public PageRegion(int i, int i2) {
            this.f18192a = i;
            this.f18193b = i2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class RegionComposition {

        /* renamed from: a */
        public final int f18194a;

        /* renamed from: b */
        public final boolean f18195b;

        /* renamed from: c */
        public final int f18196c;

        /* renamed from: d */
        public final int f18197d;

        /* renamed from: e */
        public final int f18198e;

        /* renamed from: f */
        public final int f18199f;

        /* renamed from: g */
        public final int f18200g;

        /* renamed from: h */
        public final int f18201h;

        /* renamed from: i */
        public final int f18202i;

        /* renamed from: j */
        public final int f18203j;

        /* renamed from: k */
        public final SparseArray<RegionObject> f18204k;

        public RegionComposition(int i, boolean z, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, SparseArray<RegionObject> sparseArray) {
            this.f18194a = i;
            this.f18195b = z;
            this.f18196c = i2;
            this.f18197d = i3;
            this.f18198e = i4;
            this.f18199f = i5;
            this.f18200g = i6;
            this.f18201h = i7;
            this.f18202i = i8;
            this.f18203j = i9;
            this.f18204k = sparseArray;
        }

        /* renamed from: a */
        public void m26825a(RegionComposition regionComposition) {
            SparseArray<RegionObject> sparseArray = regionComposition.f18204k;
            for (int i = 0; i < sparseArray.size(); i++) {
                this.f18204k.put(sparseArray.keyAt(i), sparseArray.valueAt(i));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class RegionObject {

        /* renamed from: a */
        public final int f18205a;

        /* renamed from: b */
        public final int f18206b;

        /* renamed from: c */
        public final int f18207c;

        /* renamed from: d */
        public final int f18208d;

        /* renamed from: e */
        public final int f18209e;

        /* renamed from: f */
        public final int f18210f;

        public RegionObject(int i, int i2, int i3, int i4, int i5, int i6) {
            this.f18205a = i;
            this.f18206b = i2;
            this.f18207c = i3;
            this.f18208d = i4;
            this.f18209e = i5;
            this.f18210f = i6;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class SubtitleService {

        /* renamed from: a */
        public final int f18211a;

        /* renamed from: b */
        public final int f18212b;

        /* renamed from: c */
        public final SparseArray<RegionComposition> f18213c = new SparseArray<>();

        /* renamed from: d */
        public final SparseArray<ClutDefinition> f18214d = new SparseArray<>();

        /* renamed from: e */
        public final SparseArray<ObjectData> f18215e = new SparseArray<>();

        /* renamed from: f */
        public final SparseArray<ClutDefinition> f18216f = new SparseArray<>();

        /* renamed from: g */
        public final SparseArray<ObjectData> f18217g = new SparseArray<>();
        @Nullable

        /* renamed from: h */
        public DisplayDefinition f18218h;
        @Nullable

        /* renamed from: i */
        public PageComposition f18219i;

        public SubtitleService(int i, int i2) {
            this.f18211a = i;
            this.f18212b = i2;
        }

        /* renamed from: a */
        public void m26824a() {
            this.f18213c.clear();
            this.f18214d.clear();
            this.f18215e.clear();
            this.f18216f.clear();
            this.f18217g.clear();
            this.f18218h = null;
            this.f18219i = null;
        }
    }

    public DvbParser(int i, int i2) {
        this.f18167d.setStyle(Paint.Style.FILL_AND_STROKE);
        this.f18167d.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        this.f18167d.setPathEffect(null);
        this.f18168e.setStyle(Paint.Style.FILL);
        this.f18168e.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
        this.f18168e.setPathEffect(null);
        this.f18172i = new SubtitleService(i, i2);
    }

    /* renamed from: a */
    public static int m26842a(int i, int i2, int i3, int i4) {
        return (i << 24) | (i2 << 16) | (i3 << 8) | i4;
    }

    /* renamed from: b */
    public static PageComposition m26831b(ParsableBitArray parsableBitArray, int i) {
        int a = parsableBitArray.m25538a(8);
        int a2 = parsableBitArray.m25538a(4);
        int a3 = parsableBitArray.m25538a(2);
        parsableBitArray.m25525d(2);
        int i2 = i - 2;
        SparseArray sparseArray = new SparseArray();
        while (i2 > 0) {
            int a4 = parsableBitArray.m25538a(8);
            parsableBitArray.m25525d(8);
            i2 -= 6;
            sparseArray.put(a4, new PageRegion(parsableBitArray.m25538a(16), parsableBitArray.m25538a(16)));
        }
        return new PageComposition(a, a2, a3, sparseArray);
    }

    /* renamed from: c */
    public static RegionComposition m26828c(ParsableBitArray parsableBitArray, int i) {
        int i2;
        int i3;
        int a = parsableBitArray.m25538a(8);
        parsableBitArray.m25525d(4);
        boolean f = parsableBitArray.m25522f();
        parsableBitArray.m25525d(3);
        int i4 = 16;
        int a2 = parsableBitArray.m25538a(16);
        int a3 = parsableBitArray.m25538a(16);
        int a4 = parsableBitArray.m25538a(3);
        int a5 = parsableBitArray.m25538a(3);
        int i5 = 2;
        parsableBitArray.m25525d(2);
        int a6 = parsableBitArray.m25538a(8);
        int a7 = parsableBitArray.m25538a(8);
        int a8 = parsableBitArray.m25538a(4);
        int a9 = parsableBitArray.m25538a(2);
        parsableBitArray.m25525d(2);
        int i6 = i - 10;
        SparseArray sparseArray = new SparseArray();
        while (i6 > 0) {
            int a10 = parsableBitArray.m25538a(i4);
            int a11 = parsableBitArray.m25538a(i5);
            int a12 = parsableBitArray.m25538a(i5);
            int a13 = parsableBitArray.m25538a(12);
            a9 = a9;
            parsableBitArray.m25525d(4);
            int a14 = parsableBitArray.m25538a(12);
            i6 -= 6;
            if (a11 == 1 || a11 == 2) {
                i6 -= 2;
                i3 = parsableBitArray.m25538a(8);
                i2 = parsableBitArray.m25538a(8);
            } else {
                i3 = 0;
                i2 = 0;
            }
            sparseArray.put(a10, new RegionObject(a11, a12, a13, a14, i3, i2));
            i5 = 2;
            i4 = 16;
        }
        return new RegionComposition(a, f, a2, a3, a4, a5, a6, a7, a8, a9, sparseArray);
    }

    /* renamed from: a */
    public List<Cue> m26835a(byte[] bArr, int i) {
        int i2;
        int i3;
        SparseArray<RegionObject> sparseArray;
        ParsableBitArray parsableBitArray = new ParsableBitArray(bArr, i);
        while (parsableBitArray.m25531b() >= 48 && parsableBitArray.m25538a(8) == 15) {
            m26837a(parsableBitArray, this.f18172i);
        }
        SubtitleService subtitleService = this.f18172i;
        PageComposition pageComposition = subtitleService.f18219i;
        if (pageComposition == null) {
            return Collections.emptyList();
        }
        DisplayDefinition displayDefinition = subtitleService.f18218h;
        if (displayDefinition == null) {
            displayDefinition = this.f18170g;
        }
        Bitmap bitmap = this.f18173j;
        if (!(bitmap != null && displayDefinition.f18178a + 1 == bitmap.getWidth() && displayDefinition.f18179b + 1 == this.f18173j.getHeight())) {
            this.f18173j = Bitmap.createBitmap(displayDefinition.f18178a + 1, displayDefinition.f18179b + 1, Bitmap.Config.ARGB_8888);
            this.f18169f.setBitmap(this.f18173j);
        }
        ArrayList arrayList = new ArrayList();
        SparseArray<PageRegion> sparseArray2 = pageComposition.f18191d;
        for (int i4 = 0; i4 < sparseArray2.size(); i4++) {
            this.f18169f.save();
            PageRegion valueAt = sparseArray2.valueAt(i4);
            RegionComposition regionComposition = this.f18172i.f18213c.get(sparseArray2.keyAt(i4));
            int i5 = valueAt.f18192a + displayDefinition.f18180c;
            int i6 = valueAt.f18193b + displayDefinition.f18182e;
            this.f18169f.clipRect(i5, i6, Math.min(regionComposition.f18196c + i5, displayDefinition.f18181d), Math.min(regionComposition.f18197d + i6, displayDefinition.f18183f));
            ClutDefinition clutDefinition = this.f18172i.f18214d.get(regionComposition.f18200g);
            if (clutDefinition == null && (clutDefinition = this.f18172i.f18216f.get(regionComposition.f18200g)) == null) {
                clutDefinition = this.f18171h;
            }
            SparseArray<RegionObject> sparseArray3 = regionComposition.f18204k;
            int i7 = 0;
            while (i7 < sparseArray3.size()) {
                int keyAt = sparseArray3.keyAt(i7);
                RegionObject valueAt2 = sparseArray3.valueAt(i7);
                ObjectData objectData = this.f18172i.f18215e.get(keyAt);
                ObjectData objectData2 = objectData == null ? this.f18172i.f18217g.get(keyAt) : objectData;
                if (objectData2 != null) {
                    i3 = i7;
                    sparseArray = sparseArray3;
                    m26840a(objectData2, clutDefinition, regionComposition.f18199f, valueAt2.f18207c + i5, i6 + valueAt2.f18208d, objectData2.f18185b ? null : this.f18167d, this.f18169f);
                } else {
                    i3 = i7;
                    sparseArray = sparseArray3;
                }
                i7 = i3 + 1;
                sparseArray3 = sparseArray;
            }
            if (regionComposition.f18195b) {
                int i8 = regionComposition.f18199f;
                if (i8 == 3) {
                    i2 = clutDefinition.f18177d[regionComposition.f18201h];
                } else if (i8 == 2) {
                    i2 = clutDefinition.f18176c[regionComposition.f18202i];
                } else {
                    i2 = clutDefinition.f18175b[regionComposition.f18203j];
                }
                this.f18168e.setColor(i2);
                this.f18169f.drawRect(i5, i6, regionComposition.f18196c + i5, regionComposition.f18197d + i6, this.f18168e);
            }
            arrayList.add(new Cue.Builder().m26972a(Bitmap.createBitmap(this.f18173j, i5, i6, regionComposition.f18196c, regionComposition.f18197d)).m26968b(i5 / displayDefinition.f18178a).m26966b(0).m26974a(i6 / displayDefinition.f18179b, 0).m26973a(0).m26960d(regionComposition.f18196c / displayDefinition.f18178a).m26975a(regionComposition.f18197d / displayDefinition.f18179b).m26976a());
            this.f18169f.drawColor(0, PorterDuff.Mode.CLEAR);
            this.f18169f.restore();
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* renamed from: d */
    public void m26826d() {
        this.f18172i.m26824a();
    }

    /* renamed from: b */
    public static ObjectData m26832b(ParsableBitArray parsableBitArray) {
        byte[] bArr;
        int a = parsableBitArray.m25538a(16);
        parsableBitArray.m25525d(4);
        int a2 = parsableBitArray.m25538a(2);
        boolean f = parsableBitArray.m25522f();
        parsableBitArray.m25525d(1);
        byte[] bArr2 = Util.f19582f;
        if (a2 == 1) {
            parsableBitArray.m25525d(parsableBitArray.m25538a(8) * 16);
        } else if (a2 == 0) {
            int a3 = parsableBitArray.m25538a(16);
            int a4 = parsableBitArray.m25538a(16);
            if (a3 > 0) {
                bArr2 = new byte[a3];
                parsableBitArray.m25529b(bArr2, 0, a3);
            }
            if (a4 > 0) {
                bArr = new byte[a4];
                parsableBitArray.m25529b(bArr, 0, a4);
                return new ObjectData(a, f, bArr2, bArr);
            }
        }
        bArr = bArr2;
        return new ObjectData(a, f, bArr2, bArr);
    }

    /* renamed from: c */
    public static int[] m26829c() {
        int[] iArr = new int[256];
        iArr[0] = 0;
        for (int i = 0; i < iArr.length; i++) {
            int i2 = 255;
            if (i < 8) {
                int i3 = (i & 1) != 0 ? 255 : 0;
                int i4 = (i & 2) != 0 ? 255 : 0;
                if ((i & 4) == 0) {
                    i2 = 0;
                }
                iArr[i] = m26842a(63, i3, i4, i2);
            } else {
                int i5 = i & 136;
                int i6 = TbsListener.ErrorCode.NEEDDOWNLOAD_TRUE;
                int i7 = 85;
                if (i5 == 0) {
                    int i8 = ((i & 1) != 0 ? 85 : 0) + ((i & 16) != 0 ? TbsListener.ErrorCode.NEEDDOWNLOAD_TRUE : 0);
                    int i9 = ((i & 2) != 0 ? 85 : 0) + ((i & 32) != 0 ? TbsListener.ErrorCode.NEEDDOWNLOAD_TRUE : 0);
                    if ((i & 4) == 0) {
                        i7 = 0;
                    }
                    if ((i & 64) == 0) {
                        i6 = 0;
                    }
                    iArr[i] = m26842a(255, i8, i9, i7 + i6);
                } else if (i5 != 8) {
                    int i10 = 43;
                    if (i5 == 128) {
                        int i11 = ((i & 1) != 0 ? 43 : 0) + 127 + ((i & 16) != 0 ? 85 : 0);
                        int i12 = ((i & 2) != 0 ? 43 : 0) + 127 + ((i & 32) != 0 ? 85 : 0);
                        if ((i & 4) == 0) {
                            i10 = 0;
                        }
                        int i13 = i10 + 127;
                        if ((i & 64) == 0) {
                            i7 = 0;
                        }
                        iArr[i] = m26842a(255, i11, i12, i13 + i7);
                    } else if (i5 == 136) {
                        int i14 = ((i & 1) != 0 ? 43 : 0) + ((i & 16) != 0 ? 85 : 0);
                        int i15 = ((i & 2) != 0 ? 43 : 0) + ((i & 32) != 0 ? 85 : 0);
                        if ((i & 4) == 0) {
                            i10 = 0;
                        }
                        if ((i & 64) == 0) {
                            i7 = 0;
                        }
                        iArr[i] = m26842a(255, i14, i15, i10 + i7);
                    }
                } else {
                    int i16 = ((i & 1) != 0 ? 85 : 0) + ((i & 16) != 0 ? TbsListener.ErrorCode.NEEDDOWNLOAD_TRUE : 0);
                    int i17 = ((i & 2) != 0 ? 85 : 0) + ((i & 32) != 0 ? TbsListener.ErrorCode.NEEDDOWNLOAD_TRUE : 0);
                    if ((i & 4) == 0) {
                        i7 = 0;
                    }
                    if ((i & 64) == 0) {
                        i6 = 0;
                    }
                    iArr[i] = m26842a(127, i16, i17, i7 + i6);
                }
            }
        }
        return iArr;
    }

    /* renamed from: b */
    public static int[] m26833b() {
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i = 1; i < iArr.length; i++) {
            if (i < 8) {
                iArr[i] = m26842a(255, (i & 1) != 0 ? 255 : 0, (i & 2) != 0 ? 255 : 0, (i & 4) != 0 ? 255 : 0);
            } else {
                int i2 = 127;
                int i3 = (i & 1) != 0 ? 127 : 0;
                int i4 = (i & 2) != 0 ? 127 : 0;
                if ((i & 4) == 0) {
                    i2 = 0;
                }
                iArr[i] = m26842a(255, i3, i4, i2);
            }
        }
        return iArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008f A[LOOP:0: B:3:0x0009->B:35:0x008f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008e A[SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int m26830b(com.google.android.exoplayer2.util.ParsableBitArray r13, int[] r14, @androidx.annotation.Nullable byte[] r15, int r16, int r17, @androidx.annotation.Nullable android.graphics.Paint r18, android.graphics.Canvas r19) {
        /*
            r0 = r13
            r1 = r17
            r8 = r18
            r9 = 0
            r10 = r16
            r2 = 0
        L9:
            r3 = 4
            int r4 = r13.m25538a(r3)
            r5 = 2
            r6 = 1
            if (r4 == 0) goto L17
            r12 = r2
            r3 = r4
        L14:
            r11 = 1
            goto L6f
        L17:
            boolean r4 = r13.m25522f()
            r7 = 3
            if (r4 != 0) goto L2e
            int r3 = r13.m25538a(r7)
            if (r3 == 0) goto L2a
            int r3 = r3 + 2
            r12 = r2
            r11 = r3
            r3 = 0
            goto L6f
        L2a:
            r3 = 0
            r11 = 0
            r12 = 1
            goto L6f
        L2e:
            boolean r4 = r13.m25522f()
            if (r4 != 0) goto L40
            int r4 = r13.m25538a(r5)
            int r4 = r4 + r3
            int r3 = r13.m25538a(r3)
        L3d:
            r12 = r2
            r11 = r4
            goto L6f
        L40:
            int r4 = r13.m25538a(r5)
            if (r4 == 0) goto L6c
            if (r4 == r6) goto L68
            if (r4 == r5) goto L5d
            if (r4 == r7) goto L50
            r12 = r2
            r3 = 0
            r11 = 0
            goto L6f
        L50:
            r4 = 8
            int r4 = r13.m25538a(r4)
            int r4 = r4 + 25
            int r3 = r13.m25538a(r3)
            goto L3d
        L5d:
            int r4 = r13.m25538a(r3)
            int r4 = r4 + 9
            int r3 = r13.m25538a(r3)
            goto L3d
        L68:
            r12 = r2
            r3 = 0
            r11 = 2
            goto L6f
        L6c:
            r12 = r2
            r3 = 0
            goto L14
        L6f:
            if (r11 == 0) goto L8b
            if (r8 == 0) goto L8b
            if (r15 == 0) goto L77
            r3 = r15[r3]
        L77:
            r2 = r14[r3]
            r8.setColor(r2)
            float r3 = (float) r10
            float r4 = (float) r1
            int r2 = r10 + r11
            float r5 = (float) r2
            int r2 = r1 + 1
            float r6 = (float) r2
            r2 = r19
            r7 = r18
            r2.drawRect(r3, r4, r5, r6, r7)
        L8b:
            int r10 = r10 + r11
            if (r12 == 0) goto L8f
            return r10
        L8f:
            r2 = r12
            goto L9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.text.dvb.DvbParser.m26830b(com.google.android.exoplayer2.util.ParsableBitArray, int[], byte[], int, int, android.graphics.Paint, android.graphics.Canvas):int");
    }

    /* renamed from: c */
    public static int m26827c(ParsableBitArray parsableBitArray, int[] iArr, @Nullable byte[] bArr, int i, int i2, @Nullable Paint paint, Canvas canvas) {
        boolean z;
        int i3;
        byte b;
        int i4 = i;
        boolean z2 = false;
        while (true) {
            int a = parsableBitArray.m25538a(8);
            if (a != 0) {
                z = z2;
                b = a;
                i3 = 1;
            } else if (!parsableBitArray.m25522f()) {
                int a2 = parsableBitArray.m25538a(7);
                if (a2 != 0) {
                    z = z2;
                    i3 = a2;
                    b = 0;
                } else {
                    b = 0;
                    i3 = 0;
                    z = true;
                }
            } else {
                int a3 = parsableBitArray.m25538a(7);
                b = parsableBitArray.m25538a(8);
                z = z2;
                i3 = a3;
            }
            if (!(i3 == 0 || paint == null)) {
                if (bArr != null) {
                    b = bArr[b];
                }
                paint.setColor(iArr[b]);
                canvas.drawRect(i4, i2, i4 + i3, i2 + 1, paint);
            }
            i4 += i3;
            if (z) {
                return i4;
            }
            z2 = z;
        }
    }

    /* renamed from: a */
    public static void m26837a(ParsableBitArray parsableBitArray, SubtitleService subtitleService) {
        RegionComposition regionComposition;
        int a = parsableBitArray.m25538a(8);
        int a2 = parsableBitArray.m25538a(16);
        int a3 = parsableBitArray.m25538a(16);
        int d = parsableBitArray.m25526d() + a3;
        if (a3 * 8 > parsableBitArray.m25531b()) {
            Log.m25592d("DvbParser", "Data field length exceeds limit");
            parsableBitArray.m25525d(parsableBitArray.m25531b());
            return;
        }
        switch (a) {
            case 16:
                if (a2 == subtitleService.f18211a) {
                    PageComposition pageComposition = subtitleService.f18219i;
                    PageComposition b = m26831b(parsableBitArray, a3);
                    if (b.f18190c == 0) {
                        if (!(pageComposition == null || pageComposition.f18189b == b.f18189b)) {
                            subtitleService.f18219i = b;
                            break;
                        }
                    } else {
                        subtitleService.f18219i = b;
                        subtitleService.f18213c.clear();
                        subtitleService.f18214d.clear();
                        subtitleService.f18215e.clear();
                        break;
                    }
                }
                break;
            case 17:
                PageComposition pageComposition2 = subtitleService.f18219i;
                if (a2 == subtitleService.f18211a && pageComposition2 != null) {
                    RegionComposition c = m26828c(parsableBitArray, a3);
                    if (pageComposition2.f18190c == 0 && (regionComposition = subtitleService.f18213c.get(c.f18194a)) != null) {
                        c.m26825a(regionComposition);
                    }
                    subtitleService.f18213c.put(c.f18194a, c);
                    break;
                }
                break;
            case 18:
                if (a2 != subtitleService.f18211a) {
                    if (a2 == subtitleService.f18212b) {
                        ClutDefinition a4 = m26838a(parsableBitArray, a3);
                        subtitleService.f18216f.put(a4.f18174a, a4);
                        break;
                    }
                } else {
                    ClutDefinition a5 = m26838a(parsableBitArray, a3);
                    subtitleService.f18214d.put(a5.f18174a, a5);
                    break;
                }
                break;
            case 19:
                if (a2 != subtitleService.f18211a) {
                    if (a2 == subtitleService.f18212b) {
                        ObjectData b2 = m26832b(parsableBitArray);
                        subtitleService.f18217g.put(b2.f18184a, b2);
                        break;
                    }
                } else {
                    ObjectData b3 = m26832b(parsableBitArray);
                    subtitleService.f18215e.put(b3.f18184a, b3);
                    break;
                }
                break;
            case 20:
                if (a2 == subtitleService.f18211a) {
                    subtitleService.f18218h = m26839a(parsableBitArray);
                    break;
                }
                break;
        }
        parsableBitArray.m25523e(d - parsableBitArray.m25526d());
    }

    /* renamed from: a */
    public static DisplayDefinition m26839a(ParsableBitArray parsableBitArray) {
        int i;
        int i2;
        int i3;
        int i4;
        parsableBitArray.m25525d(4);
        boolean f = parsableBitArray.m25522f();
        parsableBitArray.m25525d(3);
        int a = parsableBitArray.m25538a(16);
        int a2 = parsableBitArray.m25538a(16);
        if (f) {
            int a3 = parsableBitArray.m25538a(16);
            int a4 = parsableBitArray.m25538a(16);
            int a5 = parsableBitArray.m25538a(16);
            i = parsableBitArray.m25538a(16);
            i3 = a4;
            i2 = a5;
            i4 = a3;
        } else {
            i3 = a;
            i = a2;
            i4 = 0;
            i2 = 0;
        }
        return new DisplayDefinition(a, a2, i4, i3, i2, i);
    }

    /* renamed from: a */
    public static ClutDefinition m26838a(ParsableBitArray parsableBitArray, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7 = 8;
        int a = parsableBitArray.m25538a(8);
        parsableBitArray.m25525d(8);
        int i8 = 2;
        int i9 = i - 2;
        int[] a2 = m26843a();
        int[] b = m26833b();
        int[] c = m26829c();
        while (i9 > 0) {
            int a3 = parsableBitArray.m25538a(i7);
            int a4 = parsableBitArray.m25538a(i7);
            int i10 = i9 - 2;
            int[] iArr = (a4 & 128) != 0 ? a2 : (a4 & 64) != 0 ? b : c;
            if ((a4 & 1) != 0) {
                i5 = parsableBitArray.m25538a(i7);
                i4 = parsableBitArray.m25538a(i7);
                i3 = parsableBitArray.m25538a(i7);
                i2 = parsableBitArray.m25538a(i7);
                i6 = i10 - 4;
            } else {
                i5 = parsableBitArray.m25538a(6) << i8;
                i4 = parsableBitArray.m25538a(4) << 4;
                i3 = parsableBitArray.m25538a(4) << 4;
                i2 = parsableBitArray.m25538a(i8) << 6;
                i6 = i10 - 2;
            }
            if (i5 == 0) {
                i4 = 0;
                i3 = 0;
                i2 = 255;
            }
            i9 = i6;
            double d = i5;
            a = a;
            double d2 = i4 - 128;
            double d3 = i3 - 128;
            iArr[a3] = m26842a((byte) (255 - (i2 & 255)), Util.m25361a((int) (d + (1.402d * d2)), 0, 255), Util.m25361a((int) ((d - (0.34414d * d3)) - (d2 * 0.71414d)), 0, 255), Util.m25361a((int) (d + (d3 * 1.772d)), 0, 255));
            i7 = 8;
            i8 = 2;
        }
        return new ClutDefinition(a, a2, b, c);
    }

    /* renamed from: a */
    public static int[] m26843a() {
        return new int[]{0, -1, WebView.NIGHT_MODE_COLOR, -8421505};
    }

    /* renamed from: a */
    public static void m26840a(ObjectData objectData, ClutDefinition clutDefinition, int i, int i2, int i3, @Nullable Paint paint, Canvas canvas) {
        int[] iArr;
        if (i == 3) {
            iArr = clutDefinition.f18177d;
        } else if (i == 2) {
            iArr = clutDefinition.f18176c;
        } else {
            iArr = clutDefinition.f18175b;
        }
        int[] iArr2 = iArr;
        m26834a(objectData.f18186c, iArr2, i, i2, i3, paint, canvas);
        m26834a(objectData.f18187d, iArr2, i, i2, i3 + 1, paint, canvas);
    }

    /* renamed from: a */
    public static void m26834a(byte[] bArr, int[] iArr, int i, int i2, int i3, @Nullable Paint paint, Canvas canvas) {
        byte[] bArr2;
        int a;
        byte[] bArr3;
        byte[] bArr4;
        ParsableBitArray parsableBitArray = new ParsableBitArray(bArr);
        int i4 = i2;
        int i5 = i3;
        byte[] bArr5 = null;
        byte[] bArr6 = null;
        byte[] bArr7 = null;
        while (parsableBitArray.m25531b() != 0) {
            int a2 = parsableBitArray.m25538a(8);
            if (a2 != 240) {
                switch (a2) {
                    case 16:
                        if (i != 3) {
                            if (i != 2) {
                                bArr2 = null;
                                a = m26836a(parsableBitArray, iArr, bArr2, i4, i5, paint, canvas);
                                parsableBitArray.m25528c();
                                i4 = a;
                                break;
                            } else {
                                bArr3 = bArr7 == null ? f18164a : bArr7;
                            }
                        } else {
                            bArr3 = bArr5 == null ? f18165b : bArr5;
                        }
                        bArr2 = bArr3;
                        a = m26836a(parsableBitArray, iArr, bArr2, i4, i5, paint, canvas);
                        parsableBitArray.m25528c();
                        i4 = a;
                    case 17:
                        if (i == 3) {
                            bArr4 = bArr6 == null ? f18166c : bArr6;
                        } else {
                            bArr4 = null;
                        }
                        a = m26830b(parsableBitArray, iArr, bArr4, i4, i5, paint, canvas);
                        parsableBitArray.m25528c();
                        i4 = a;
                        break;
                    case 18:
                        a = m26827c(parsableBitArray, iArr, null, i4, i5, paint, canvas);
                        i4 = a;
                        break;
                    default:
                        switch (a2) {
                            case 32:
                                bArr7 = m26841a(4, 4, parsableBitArray);
                                continue;
                            case 33:
                                bArr5 = m26841a(4, 8, parsableBitArray);
                                continue;
                            case 34:
                                bArr6 = m26841a(16, 8, parsableBitArray);
                                continue;
                        }
                }
            } else {
                i5 += 2;
                i4 = i2;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0063 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0083 A[LOOP:0: B:3:0x0009->B:32:0x0083, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0082 A[SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int m26836a(com.google.android.exoplayer2.util.ParsableBitArray r13, int[] r14, @androidx.annotation.Nullable byte[] r15, int r16, int r17, @androidx.annotation.Nullable android.graphics.Paint r18, android.graphics.Canvas r19) {
        /*
            r0 = r13
            r1 = r17
            r8 = r18
            r9 = 0
            r10 = r16
            r2 = 0
        L9:
            r3 = 2
            int r4 = r13.m25538a(r3)
            r5 = 1
            if (r4 == 0) goto L15
            r12 = r2
            r3 = r4
        L13:
            r11 = 1
            goto L61
        L15:
            boolean r4 = r13.m25522f()
            r6 = 3
            if (r4 == 0) goto L28
            int r4 = r13.m25538a(r6)
            int r4 = r4 + r6
            int r3 = r13.m25538a(r3)
        L25:
            r12 = r2
            r11 = r4
            goto L61
        L28:
            boolean r4 = r13.m25522f()
            if (r4 == 0) goto L31
            r12 = r2
            r3 = 0
            goto L13
        L31:
            int r4 = r13.m25538a(r3)
            if (r4 == 0) goto L5e
            if (r4 == r5) goto L5a
            if (r4 == r3) goto L4e
            if (r4 == r6) goto L41
            r12 = r2
            r3 = 0
            r11 = 0
            goto L61
        L41:
            r4 = 8
            int r4 = r13.m25538a(r4)
            int r4 = r4 + 29
            int r3 = r13.m25538a(r3)
            goto L25
        L4e:
            r4 = 4
            int r4 = r13.m25538a(r4)
            int r4 = r4 + 12
            int r3 = r13.m25538a(r3)
            goto L25
        L5a:
            r12 = r2
            r3 = 0
            r11 = 2
            goto L61
        L5e:
            r3 = 0
            r11 = 0
            r12 = 1
        L61:
            if (r11 == 0) goto L7f
            if (r8 == 0) goto L7f
            if (r15 == 0) goto L69
            r3 = r15[r3]
        L69:
            r2 = r14[r3]
            r8.setColor(r2)
            float r3 = (float) r10
            float r4 = (float) r1
            int r2 = r10 + r11
            float r6 = (float) r2
            int r2 = r1 + 1
            float r7 = (float) r2
            r2 = r19
            r5 = r6
            r6 = r7
            r7 = r18
            r2.drawRect(r3, r4, r5, r6, r7)
        L7f:
            int r10 = r10 + r11
            if (r12 == 0) goto L83
            return r10
        L83:
            r2 = r12
            goto L9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.text.dvb.DvbParser.m26836a(com.google.android.exoplayer2.util.ParsableBitArray, int[], byte[], int, int, android.graphics.Paint, android.graphics.Canvas):int");
    }

    /* renamed from: a */
    public static byte[] m26841a(int i, int i2, ParsableBitArray parsableBitArray) {
        byte[] bArr = new byte[i];
        for (int i3 = 0; i3 < i; i3++) {
            bArr[i3] = (byte) parsableBitArray.m25538a(i2);
        }
        return bArr;
    }
}
