package com.android.p331dx.util;

import java.util.Arrays;

/* renamed from: com.android.dx.util.LabeledList */
/* loaded from: classes.dex */
public class LabeledList extends FixedSizeList {

    /* renamed from: c */
    public final IntList f11140c;

    public LabeledList(int i) {
        super(i);
        this.f11140c = new IntList(i);
    }

    /* renamed from: a */
    public final void m33286a(int i, int i2) {
        int size = this.f11140c.size();
        for (int i3 = 0; i3 <= i - size; i3++) {
            this.f11140c.m33300c(-1);
        }
        this.f11140c.m33299c(i, i2);
    }

    /* renamed from: f */
    public final int m33284f(int i) {
        if (i >= this.f11140c.size()) {
            return -1;
        }
        return this.f11140c.get(i);
    }

    /* renamed from: g */
    public final void m33283g(int i) {
        this.f11140c.m33299c(i, -1);
    }

    @Override // com.android.p331dx.util.FixedSizeList
    /* renamed from: q */
    public void mo33282q() {
        super.mo33282q();
        m33279t();
    }

    /* renamed from: r */
    public final int[] m33281r() {
        int size = size();
        int[] iArr = new int[size];
        for (int i = 0; i < size; i++) {
            LabeledItem labeledItem = (LabeledItem) m33318c(i);
            if (labeledItem != null) {
                iArr[i] = labeledItem.mo33287a();
            } else {
                throw new NullPointerException("null at index " + i);
            }
        }
        Arrays.sort(iArr);
        return iArr;
    }

    /* renamed from: s */
    public final int m33280s() {
        int size = this.f11140c.size() - 1;
        while (size >= 0 && this.f11140c.get(size) < 0) {
            size--;
        }
        int i = size + 1;
        this.f11140c.m33293i(i);
        return i;
    }

    /* renamed from: t */
    public final void m33279t() {
        int size = size();
        for (int i = 0; i < size; i++) {
            LabeledItem labeledItem = (LabeledItem) m33318c(i);
            if (labeledItem != null) {
                this.f11140c.m33299c(labeledItem.mo33287a(), i);
            }
        }
    }

    public LabeledList(LabeledList labeledList) {
        super(labeledList.size());
        this.f11140c = labeledList.f11140c.m33291r();
        int size = labeledList.size();
        for (int i = 0; i < size; i++) {
            Object c = labeledList.m33318c(i);
            if (c != null) {
                m33322a(i, c);
            }
        }
    }

    /* renamed from: a */
    public void m33285a(int i, LabeledItem labeledItem) {
        LabeledItem labeledItem2 = (LabeledItem) m33317d(i);
        m33322a(i, (Object) labeledItem);
        if (labeledItem2 != null) {
            m33283g(labeledItem2.mo33287a());
        }
        if (labeledItem != null) {
            m33286a(labeledItem.mo33287a(), i);
        }
    }
}
