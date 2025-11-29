package com;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.NinePatchDrawable;
import arm.d5;
import arm.e5;
import arm.f5;
import java.io.Externalizable;
import java.io.InputStream;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* compiled from: ۖۢۢۢۢۢۢۖۢۖۖۖۢۢۖۖۖۢۢۖۢۢۢۢۖۢۢۢۢۢ */
/* renamed from: com.fv */
/* loaded from: classes6.dex */
public class C5164fv implements Externalizable {
    public static final int DEFAULT_DENSITY = 160;
    public static final int NO_COLOR = 1;
    public static final int TRANSPARENT_COLOR = 0;
    public int[] colors;
    public ArrayList<e5> xDivs;
    public ArrayList<e5> yDivs;
    public boolean wasSerialized = true;
    public Rect padding = new Rect();

    /* renamed from: a */
    public static e5 m52412a(int i, e5 e5Var, int i2, ArrayList<e5> arrayList) {
        if ((i == -16777216) && e5Var == null) {
            e5Var = new C4532dm();
            e5Var.start = i2;
        }
        if (!m52408b(i) || e5Var == null) {
            return e5Var;
        }
        e5Var.stop = i2;
        arrayList.add(e5Var);
        return null;
    }

    /* renamed from: a */
    public static ArrayList<e5> m52410a(Bitmap bitmap, int i) {
        ArrayList<e5> arrayList = new ArrayList<>();
        C4532dm dmVar = null;
        for (int i2 = 1; i2 < bitmap.getWidth(); i2++) {
            dmVar = m52412a(bitmap.getPixel(i2, i), dmVar, i2 - 1, arrayList);
        }
        return arrayList;
    }

    /* renamed from: a */
    public static ArrayList<e5> m52409a(ArrayList<e5> arrayList, int i) {
        int i2;
        int i3;
        ArrayList<e5> arrayList2 = new ArrayList<>();
        if (!(arrayList == null || arrayList.size() == 0)) {
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                C4532dm dmVar = arrayList.get(i4);
                if (i4 == 0 && (i3 = dmVar.start) != 0) {
                    arrayList2.add(new C4532dm(0, i3 - 1));
                }
                if (i4 > 0) {
                    arrayList2.add(new C4532dm(arrayList.get(i4 - 1).stop, dmVar.start - 1));
                }
                arrayList2.add(new C4532dm(dmVar.start, dmVar.stop - 1));
                if (i4 == arrayList.size() - 1 && (i2 = dmVar.stop) < i) {
                    arrayList2.add(new C4532dm(i2, i - 1));
                }
            }
        }
        return arrayList2;
    }

    /* renamed from: a */
    public static void m52414a(byte b) {
        if (b == 0 || (b & 1) != 0) {
            throw new C4590eh("Div count should be aliquot 2 and more then 0, but was: " + ((int) b));
        }
    }

    /* renamed from: a */
    public static void m52411a(int i, ByteBuffer byteBuffer, ArrayList<e5> arrayList) {
        for (int i2 = 0; i2 < i; i2++) {
            C4532dm dmVar = new C4532dm();
            dmVar.start = byteBuffer.getInt();
            dmVar.stop = byteBuffer.getInt();
            arrayList.add(dmVar);
        }
    }

    /* renamed from: a */
    public static boolean m52413a(int i) {
        if (m52408b(i)) {
            return true;
        }
        return i == -16777216;
    }

    /* renamed from: b */
    public static ArrayList<e5> m52407b(Bitmap bitmap, int i) {
        ArrayList<e5> arrayList = new ArrayList<>();
        C4532dm dmVar = null;
        for (int i2 = 1; i2 < bitmap.getHeight(); i2++) {
            dmVar = m52412a(bitmap.getPixel(i, i2), dmVar, i2 - 1, arrayList);
        }
        return arrayList;
    }

    /* renamed from: b */
    public static boolean m52408b(int i) {
        return Color.alpha(i) == 0;
    }

    public static NinePatchDrawable create9PatchDrawable(Context context, Bitmap bitmap, String str) {
        return EnumC3721bo.getNinePatchDrawable(context.getResources(), bitmap, str);
    }

    public static NinePatchDrawable create9PatchDrawable(Context context, InputStream inputStream, int i, String str) {
        C4559eM createChunkFromRawBitmap = createChunkFromRawBitmap(context, inputStream, i);
        Resources resources = context.getResources();
        if (createChunkFromRawBitmap.f13262a == null) {
            return null;
        }
        return createChunkFromRawBitmap.f13263b == null ? new NinePatchDrawable(resources, createChunkFromRawBitmap.f13262a, null, new Rect(), str) : new NinePatchDrawable(resources, createChunkFromRawBitmap.f13262a, createChunkFromRawBitmap.f13263b.toBytes(), createChunkFromRawBitmap.f13263b.padding, str);
    }

    public static NinePatchDrawable create9PatchDrawable(Context context, InputStream inputStream, String str) {
        return create9PatchDrawable(context, inputStream, 160, str);
    }

    public static C4559eM createChunkFromRawBitmap(Context context, Bitmap bitmap) {
        EnumC3721bo determineBitmapType = EnumC3721bo.determineBitmapType(bitmap);
        C5164fv createChunk = determineBitmapType.createChunk(bitmap);
        return new C4559eM(determineBitmapType.modifyBitmap(context.getResources(), bitmap, createChunk), createChunk);
    }

    public static C4559eM createChunkFromRawBitmap(Context context, InputStream inputStream) {
        return createChunkFromRawBitmap(context, inputStream, 160);
    }

    public static C4559eM createChunkFromRawBitmap(Context context, InputStream inputStream, int i) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inDensity = i;
        options.inTargetDensity = i;
        return createChunkFromRawBitmap(context, BitmapFactory.decodeStream(inputStream, new Rect(), options));
    }

    public static C5164fv createChunkFromRawBitmap(Bitmap bitmap) {
        try {
            return createChunkFromRawBitmap(bitmap, true);
        } catch (RuntimeException unused) {
            return createEmptyChunk();
        }
    }

    public static C5164fv createChunkFromRawBitmap(Bitmap bitmap, boolean z) {
        boolean z2;
        if (z && !isRawNinePatchBitmap(bitmap)) {
            return createEmptyChunk();
        }
        C5164fv fvVar = new C5164fv();
        ArrayList<e5> a = m52410a(bitmap, 0);
        fvVar.xDivs = a;
        if (a.size() != 0) {
            ArrayList<e5> b = m52407b(bitmap, 0);
            fvVar.yDivs = b;
            if (b.size() != 0) {
                int width = bitmap.getWidth() - 2;
                int height = bitmap.getHeight() - 2;
                ArrayList<e5> a2 = m52410a(bitmap, bitmap.getHeight() - 1);
                if (a2.size() <= 1) {
                    ArrayList<e5> b2 = m52407b(bitmap, bitmap.getWidth() - 1);
                    if (b2.size() <= 1) {
                        if (a2.size() == 0) {
                            a2.add(fvVar.xDivs.get(0));
                        }
                        if (b2.size() == 0) {
                            b2.add(fvVar.yDivs.get(0));
                        }
                        Rect rect = new Rect();
                        fvVar.padding = rect;
                        rect.left = ((C4532dm) a2.get(0)).start;
                        fvVar.padding.right = width - ((C4532dm) a2.get(0)).stop;
                        fvVar.padding.top = ((C4532dm) b2.get(0)).start;
                        fvVar.padding.bottom = height - ((C4532dm) b2.get(0)).stop;
                        ArrayList<e5> a3 = m52409a(fvVar.xDivs, bitmap.getWidth() - 2);
                        ArrayList<e5> a4 = m52409a(fvVar.yDivs, bitmap.getHeight() - 2);
                        fvVar.colors = new int[a4.size() * a3.size()];
                        Iterator<e5> it2 = a4.iterator();
                        int i = 0;
                        while (it2.hasNext()) {
                            C4532dm next = it2.next();
                            Iterator<e5> it3 = a3.iterator();
                            while (it3.hasNext()) {
                                C4532dm next2 = it3.next();
                                int i2 = next2.start + 1;
                                int i3 = next.start + 1;
                                int i4 = next2.stop + 1;
                                int i5 = next.stop + 1;
                                int pixel = bitmap.getPixel(i2, i3);
                                int i6 = i2;
                                while (true) {
                                    if (i6 > i4) {
                                        z2 = true;
                                        break;
                                    }
                                    for (int i7 = i3; i7 <= i5; i7++) {
                                        if (pixel != bitmap.getPixel(i6, i7)) {
                                            z2 = false;
                                            break;
                                        }
                                    }
                                    i6++;
                                }
                                if (z2) {
                                    int pixel2 = bitmap.getPixel(i2, i3);
                                    if (m52408b(pixel2)) {
                                        pixel2 = 0;
                                    }
                                    fvVar.colors[i] = pixel2;
                                } else {
                                    fvVar.colors[i] = 1;
                                }
                                i++;
                            }
                        }
                        return fvVar;
                    }
                    throw new C5903gk("Column padding is wrong. Should be only one vertical padding region");
                }
                throw new C5903gk("Raw padding is wrong. Should be only one horizontal padding region");
            }
            throw new C4590eh("must be at least one vertical stretchable region");
        }
        throw new C4590eh("must be at least one horizontal stretchable region");
    }

    public static int[] createColorsArray(C5164fv fvVar, int i, int i2) {
        if (fvVar == null) {
            return new int[0];
        }
        ArrayList<e5> a = m52409a(fvVar.xDivs, i);
        ArrayList<e5> a2 = m52409a(fvVar.yDivs, i2);
        int[] iArr = new int[a2.size() * a.size()];
        Arrays.fill(iArr, 1);
        return iArr;
    }

    public static void createColorsArrayAndSet(C5164fv fvVar, int i, int i2) {
        int[] createColorsArray = createColorsArray(fvVar, i, i2);
        if (fvVar != null) {
            fvVar.colors = createColorsArray;
        }
    }

    public static C5164fv createEmptyChunk() {
        C5164fv fvVar = new C5164fv();
        fvVar.colors = new int[0];
        fvVar.padding = new Rect();
        fvVar.yDivs = new ArrayList<>();
        fvVar.xDivs = new ArrayList<>();
        return fvVar;
    }

    public static boolean isRawNinePatchBitmap(Bitmap bitmap) {
        boolean z;
        if (bitmap == null || bitmap.getWidth() < 3 || bitmap.getHeight() < 3) {
            return false;
        }
        int height = bitmap.getHeight() - 1;
        int width = bitmap.getWidth() - 1;
        if (!(m52408b(bitmap.getPixel(0, 0)) && m52408b(bitmap.getPixel(0, height)) && m52408b(bitmap.getPixel(width, 0)) && m52408b(bitmap.getPixel(width, height)))) {
            return false;
        }
        int width2 = bitmap.getWidth() - 1;
        int height2 = bitmap.getHeight() - 1;
        int i = 1;
        while (true) {
            if (i < width2) {
                if (!m52413a(bitmap.getPixel(i, 0)) || !m52413a(bitmap.getPixel(i, height2))) {
                    break;
                }
                i++;
            } else {
                int i2 = 1;
                while (true) {
                    if (i2 < height2) {
                        if (!m52413a(bitmap.getPixel(0, i2)) || !m52413a(bitmap.getPixel(width2, i2))) {
                            break;
                        }
                        i2++;
                    } else if (m52410a(bitmap, 0).size() != 0 && m52410a(bitmap, height2).size() <= 1 && m52407b(bitmap, 0).size() != 0 && m52407b(bitmap, width2).size() <= 1) {
                        z = true;
                    }
                }
            }
        }
        z = false;
        return z;
    }

    public static C5164fv parse(byte[] bArr) {
        ByteBuffer order = ByteBuffer.wrap(bArr).order(ByteOrder.nativeOrder());
        C5164fv fvVar = new C5164fv();
        int i = 0;
        boolean z = order.get() != 0;
        fvVar.wasSerialized = z;
        if (z) {
            byte b = order.get();
            m52414a(b);
            byte b2 = order.get();
            m52414a(b2);
            fvVar.colors = new int[order.get()];
            order.getInt();
            order.getInt();
            fvVar.padding.left = order.getInt();
            fvVar.padding.right = order.getInt();
            fvVar.padding.top = order.getInt();
            fvVar.padding.bottom = order.getInt();
            order.getInt();
            int i2 = b >> 1;
            ArrayList<e5> arrayList = new ArrayList<>(i2);
            fvVar.xDivs = arrayList;
            m52411a(i2, order, arrayList);
            int i3 = b2 >> 1;
            ArrayList<e5> arrayList2 = new ArrayList<>(i3);
            fvVar.yDivs = arrayList2;
            m52411a(i3, order, arrayList2);
            while (true) {
                int[] iArr = fvVar.colors;
                if (i >= iArr.length) {
                    return fvVar;
                }
                iArr[i] = order.getInt();
                i++;
            }
        } else {
            throw new C4319cy();
        }
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) {
        byte[] bArr = new byte[objectInput.readInt()];
        objectInput.read(bArr);
        try {
            C5164fv parse = parse(bArr);
            this.wasSerialized = parse.wasSerialized;
            this.xDivs = parse.xDivs;
            this.yDivs = parse.yDivs;
            this.padding = parse.padding;
            this.colors = parse.colors;
        } catch (f5 | d5 unused) {
        }
    }

    public byte[] toBytes() {
        ByteBuffer order = ByteBuffer.allocate((this.colors.length * 4) + (this.yDivs.size() * 2 * 4) + (this.xDivs.size() * 2 * 4) + 32).order(ByteOrder.nativeOrder());
        Integer num = 1;
        order.put(num.byteValue());
        order.put(Integer.valueOf(this.xDivs.size() * 2).byteValue());
        order.put(Integer.valueOf(this.yDivs.size() * 2).byteValue());
        order.put(Integer.valueOf(this.colors.length).byteValue());
        order.putInt(0);
        order.putInt(0);
        if (this.padding == null) {
            this.padding = new Rect();
        }
        order.putInt(this.padding.left);
        order.putInt(this.padding.right);
        order.putInt(this.padding.top);
        order.putInt(this.padding.bottom);
        order.putInt(0);
        Iterator<e5> it2 = this.xDivs.iterator();
        while (it2.hasNext()) {
            C4532dm next = it2.next();
            order.putInt(next.start);
            order.putInt(next.stop);
        }
        Iterator<e5> it3 = this.yDivs.iterator();
        while (it3.hasNext()) {
            C4532dm next2 = it3.next();
            order.putInt(next2.start);
            order.putInt(next2.stop);
        }
        for (int i : this.colors) {
            order.putInt(i);
        }
        return order.array();
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) {
        byte[] bytes = toBytes();
        objectOutput.writeInt(bytes.length);
        objectOutput.write(bytes);
    }
}
