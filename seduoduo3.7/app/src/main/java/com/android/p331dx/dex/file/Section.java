package com.android.p331dx.dex.file;

import com.android.p331dx.util.AnnotatedOutput;
import java.util.Collection;

/* renamed from: com.android.dx.dex.file.Section */
/* loaded from: classes.dex */
public abstract class Section {

    /* renamed from: a */
    public final String f10138a;

    /* renamed from: b */
    public final DexFile f10139b;

    /* renamed from: c */
    public final int f10140c;

    /* renamed from: d */
    public int f10141d;

    /* renamed from: e */
    public boolean f10142e;

    public Section(String str, DexFile dexFile, int i) {
        if (dexFile != null) {
            m34144c(i);
            this.f10138a = str;
            this.f10139b = dexFile;
            this.f10140c = i;
            this.f10141d = -1;
            this.f10142e = false;
            return;
        }
        throw new NullPointerException("file == null");
    }

    /* renamed from: c */
    public static void m34144c(int i) {
        if (i <= 0 || (i & (i - 1)) != 0) {
            throw new IllegalArgumentException("invalid alignment");
        }
    }

    /* renamed from: a */
    public final int m34151a() {
        return this.f10140c;
    }

    /* renamed from: a */
    public abstract int mo34114a(Item item);

    /* renamed from: b */
    public final DexFile m34148b() {
        return this.f10139b;
    }

    /* renamed from: c */
    public abstract void mo34113c(AnnotatedOutput annotatedOutput);

    /* renamed from: d */
    public abstract Collection<? extends Item> mo34118d();

    /* renamed from: e */
    public final void m34143e() {
        m34141h();
        mo34112f();
        this.f10142e = true;
    }

    /* renamed from: f */
    public abstract void mo34112f();

    /* renamed from: g */
    public final void m34142g() {
        if (!this.f10142e) {
            throw new RuntimeException("not prepared");
        }
    }

    /* renamed from: h */
    public final void m34141h() {
        if (this.f10142e) {
            throw new RuntimeException("already prepared");
        }
    }

    /* renamed from: i */
    public abstract int mo34111i();

    /* renamed from: a */
    public final int m34150a(int i) {
        if (i >= 0) {
            int i2 = this.f10141d;
            if (i2 >= 0) {
                return i2 + i;
            }
            throw new RuntimeException("fileOffset not yet set");
        }
        throw new IllegalArgumentException("relative < 0");
    }

    /* renamed from: b */
    public final int m34147b(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("fileOffset < 0");
        } else if (this.f10141d < 0) {
            int i2 = this.f10140c - 1;
            int i3 = (i + i2) & (~i2);
            this.f10141d = i3;
            return i3;
        } else {
            throw new RuntimeException("fileOffset already set");
        }
    }

    /* renamed from: c */
    public final int m34145c() {
        int i = this.f10141d;
        if (i >= 0) {
            return i;
        }
        throw new RuntimeException("fileOffset not set");
    }

    /* renamed from: a */
    public final void m34149a(AnnotatedOutput annotatedOutput) {
        annotatedOutput.mo33265d(this.f10140c);
    }

    /* renamed from: b */
    public final void m34146b(AnnotatedOutput annotatedOutput) {
        m34142g();
        m34149a(annotatedOutput);
        int a = annotatedOutput.mo33270a();
        int i = this.f10141d;
        if (i < 0) {
            this.f10141d = a;
        } else if (i != a) {
            throw new RuntimeException("alignment mismatch: for " + this + ", at " + a + ", but expected " + this.f10141d);
        }
        if (annotatedOutput.mo33334e()) {
            if (this.f10138a != null) {
                annotatedOutput.mo33342a(0, "\n" + this.f10138a + ":");
            } else if (a != 0) {
                annotatedOutput.mo33342a(0, "\n");
            }
        }
        mo34113c(annotatedOutput);
    }
}
