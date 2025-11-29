package com.android.p331dx.dex.code;

import com.android.p331dx.rop.code.SourcePosition;
import com.android.p331dx.util.FixedSizeList;

/* renamed from: com.android.dx.dex.code.PositionList */
/* loaded from: classes.dex */
public final class PositionList extends FixedSizeList {

    /* renamed from: c */
    public static final PositionList f9906c = new PositionList(0);

    /* renamed from: com.android.dx.dex.code.PositionList$Entry */
    /* loaded from: classes.dex */
    public static class Entry {

        /* renamed from: a */
        public final int f9907a;

        /* renamed from: b */
        public final SourcePosition f9908b;

        public Entry(int i, SourcePosition sourcePosition) {
            if (i < 0) {
                throw new IllegalArgumentException("address < 0");
            } else if (sourcePosition != null) {
                this.f9907a = i;
                this.f9908b = sourcePosition;
            } else {
                throw new NullPointerException("position == null");
            }
        }

        /* renamed from: a */
        public int m34406a() {
            return this.f9907a;
        }

        /* renamed from: b */
        public SourcePosition m34405b() {
            return this.f9908b;
        }
    }

    public PositionList(int i) {
        super(i);
    }

    /* renamed from: a */
    public static PositionList m34407a(DalvInsnList dalvInsnList, int i) {
        if (i == 1) {
            return f9906c;
        }
        if (i == 2 || i == 3) {
            SourcePosition sourcePosition = SourcePosition.f10762a;
            int size = dalvInsnList.size();
            Entry[] entryArr = new Entry[size];
            SourcePosition sourcePosition2 = sourcePosition;
            int i2 = 0;
            boolean z = false;
            for (int i3 = 0; i3 < size; i3++) {
                DalvInsn dalvInsn = dalvInsnList.get(i3);
                if (dalvInsn instanceof CodeAddress) {
                    z = true;
                } else {
                    SourcePosition i4 = dalvInsn.m34528i();
                    if (!i4.equals(sourcePosition) && !i4.m33856a(sourcePosition2) && (i != 3 || z)) {
                        entryArr[i2] = new Entry(dalvInsn.m34532e(), i4);
                        i2++;
                        sourcePosition2 = i4;
                        z = false;
                    }
                }
            }
            PositionList positionList = new PositionList(i2);
            for (int i5 = 0; i5 < i2; i5++) {
                positionList.m34408a(i5, entryArr[i5]);
            }
            positionList.mo33273j();
            return positionList;
        }
        throw new IllegalArgumentException("bogus howMuch");
    }

    public Entry get(int i) {
        return (Entry) m33318c(i);
    }

    /* renamed from: a */
    public void m34408a(int i, Entry entry) {
        m33322a(i, (Object) entry);
    }
}
