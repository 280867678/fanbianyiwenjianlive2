package com.android.p331dx.dex.file;

import com.android.dex.util.ExceptionWithContext;
import com.android.p331dx.util.AnnotatedOutput;

/* renamed from: com.android.dx.dex.file.OffsettedItem */
/* loaded from: classes.dex */
public abstract class OffsettedItem extends Item implements Comparable<OffsettedItem> {

    /* renamed from: a */
    public final int f10127a;

    /* renamed from: b */
    public int f10128b;

    /* renamed from: c */
    public Section f10129c;

    /* renamed from: d */
    public int f10130d;

    public OffsettedItem(int i, int i2) {
        Section.m34144c(i);
        if (i2 >= -1) {
            this.f10127a = i;
            this.f10128b = i2;
            this.f10129c = null;
            this.f10130d = -1;
            return;
        }
        throw new IllegalArgumentException("writeSize < -1");
    }

    /* renamed from: c */
    public static int m34166c(OffsettedItem offsettedItem) {
        if (offsettedItem == null) {
            return 0;
        }
        return offsettedItem.m34165e();
    }

    /* renamed from: a */
    public final int compareTo(OffsettedItem offsettedItem) {
        if (this == offsettedItem) {
            return 0;
        }
        ItemType a = mo34109a();
        ItemType a2 = offsettedItem.mo34109a();
        if (a != a2) {
            return a.compareTo(a2);
        }
        return mo34116b(offsettedItem);
    }

    /* renamed from: b */
    public int mo34116b(OffsettedItem offsettedItem) {
        throw new UnsupportedOperationException("unsupported");
    }

    /* renamed from: b */
    public abstract void mo34106b(DexFile dexFile, AnnotatedOutput annotatedOutput);

    /* renamed from: b */
    public void mo34105b(Section section, int i) {
    }

    @Override // com.android.p331dx.dex.file.Item
    /* renamed from: d */
    public final int mo34124d() {
        int i = this.f10128b;
        if (i >= 0) {
            return i;
        }
        throw new UnsupportedOperationException("writeSize is unknown");
    }

    /* renamed from: e */
    public final int m34165e() {
        int i = this.f10130d;
        if (i >= 0) {
            return this.f10129c.m34150a(i);
        }
        throw new RuntimeException("offset not yet known");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        OffsettedItem offsettedItem = (OffsettedItem) obj;
        return mo34109a() == offsettedItem.mo34109a() && mo34116b(offsettedItem) == 0;
    }

    /* renamed from: f */
    public final int m34164f() {
        return this.f10127a;
    }

    /* renamed from: g */
    public final String m34163g() {
        return '[' + Integer.toHexString(m34165e()) + ']';
    }

    /* renamed from: h */
    public abstract String mo34103h();

    /* renamed from: a */
    public final void m34169a(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("writeSize < 0");
        } else if (this.f10128b < 0) {
            this.f10128b = i;
        } else {
            throw new UnsupportedOperationException("writeSize already set");
        }
    }

    @Override // com.android.p331dx.dex.file.Item
    /* renamed from: a */
    public final void mo34125a(DexFile dexFile, AnnotatedOutput annotatedOutput) {
        annotatedOutput.mo33265d(this.f10127a);
        try {
            if (this.f10128b >= 0) {
                annotatedOutput.mo33266c(m34165e());
                mo34106b(dexFile, annotatedOutput);
                return;
            }
            throw new UnsupportedOperationException("writeSize is unknown");
        } catch (RuntimeException e) {
            throw ExceptionWithContext.m35147a(e, "...while writing " + this);
        }
    }

    /* renamed from: a */
    public final int m34167a(Section section, int i) {
        if (section == null) {
            throw new NullPointerException("addedTo == null");
        } else if (i < 0) {
            throw new IllegalArgumentException("offset < 0");
        } else if (this.f10129c == null) {
            int i2 = this.f10127a - 1;
            int i3 = (i + i2) & (~i2);
            this.f10129c = section;
            this.f10130d = i3;
            mo34105b(section, i3);
            return i3;
        } else {
            throw new RuntimeException("already written");
        }
    }
}
