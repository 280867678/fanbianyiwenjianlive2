package com.android.p331dx.dex.file;

import com.android.dex.util.ExceptionWithContext;
import com.android.p331dx.dex.code.LocalList;
import com.android.p331dx.dex.code.PositionList;
import com.android.p331dx.rop.cst.CstMethodRef;
import com.android.p331dx.rop.cst.CstString;
import com.android.p331dx.rop.cst.CstType;
import com.android.p331dx.rop.type.Prototype;
import com.android.p331dx.rop.type.StdTypeList;
import com.android.p331dx.rop.type.Type;
import com.android.p331dx.util.AnnotatedOutput;
import com.android.p331dx.util.ByteArrayAnnotatedOutput;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;

/* renamed from: com.android.dx.dex.file.DebugInfoEncoder */
/* loaded from: classes.dex */
public final class DebugInfoEncoder {

    /* renamed from: a */
    public final PositionList f10026a;

    /* renamed from: b */
    public final LocalList f10027b;

    /* renamed from: d */
    public final DexFile f10029d;

    /* renamed from: e */
    public final int f10030e;

    /* renamed from: f */
    public final int f10031f;

    /* renamed from: g */
    public final Prototype f10032g;

    /* renamed from: h */
    public final boolean f10033h;

    /* renamed from: k */
    public AnnotatedOutput f10036k;

    /* renamed from: l */
    public PrintWriter f10037l;

    /* renamed from: m */
    public String f10038m;

    /* renamed from: n */
    public boolean f10039n;

    /* renamed from: o */
    public final LocalList.Entry[] f10040o;

    /* renamed from: i */
    public int f10034i = 0;

    /* renamed from: j */
    public int f10035j = 1;

    /* renamed from: c */
    public final ByteArrayAnnotatedOutput f10028c = new ByteArrayAnnotatedOutput();

    public DebugInfoEncoder(PositionList positionList, LocalList localList, DexFile dexFile, int i, int i2, boolean z, CstMethodRef cstMethodRef) {
        this.f10026a = positionList;
        this.f10027b = localList;
        this.f10029d = dexFile;
        this.f10032g = cstMethodRef.m33836k();
        this.f10033h = z;
        this.f10030e = i;
        this.f10031f = i2;
        this.f10040o = new LocalList.Entry[i2];
    }

    /* renamed from: a */
    public final void m34274a(int i, String str) {
        if (this.f10038m != null) {
            str = this.f10038m + str;
        }
        AnnotatedOutput annotatedOutput = this.f10036k;
        if (annotatedOutput != null) {
            if (!this.f10039n) {
                i = 0;
            }
            annotatedOutput.mo33342a(i, str);
        }
        PrintWriter printWriter = this.f10037l;
        if (printWriter != null) {
            printWriter.println(str);
        }
    }

    /* renamed from: b */
    public byte[] m34266b() {
        try {
            return m34263c();
        } catch (IOException e) {
            throw ExceptionWithContext.m35147a(e, "...while encoding debug info");
        }
    }

    /* renamed from: c */
    public final byte[] m34263c() throws IOException {
        ArrayList<PositionList.Entry> a = m34277a();
        m34267a(a, m34257e());
        this.f10028c.writeByte(7);
        int i = 0;
        if (!(this.f10036k == null && this.f10037l == null)) {
            m34274a(1, String.format("%04x: prologue end", Integer.valueOf(this.f10034i)));
        }
        int size = a.size();
        int size2 = this.f10027b.size();
        int i2 = 0;
        while (true) {
            i = m34262c(i);
            i2 = m34273a(i2, a);
            int a2 = i < size2 ? this.f10027b.get(i).m34477a() : Integer.MAX_VALUE;
            int a3 = i2 < size ? a.get(i2).m34406a() : Integer.MAX_VALUE;
            int min = Math.min(a3, a2);
            if (!(min == Integer.MAX_VALUE || (min == this.f10030e && a2 == Integer.MAX_VALUE && a3 == Integer.MAX_VALUE))) {
                if (min == a3) {
                    i2++;
                    m34271a(a.get(i2));
                } else {
                    m34265b(min - this.f10034i);
                }
            }
        }
        m34260d();
        return this.f10028c.m33328i();
    }

    /* renamed from: d */
    public final void m34258d(LocalList.Entry entry) throws IOException {
        int a = this.f10028c.mo33270a();
        this.f10028c.writeByte(4);
        m34259d(entry.m34470e());
        m34270a(entry.m34471d());
        m34269a(entry.m34467h());
        m34270a(entry.m34468g());
        if (this.f10036k != null || this.f10037l != null) {
            m34274a(this.f10028c.mo33270a() - a, String.format("%04x: +localx %s", Integer.valueOf(this.f10034i), m34256e(entry)));
        }
    }

    /* renamed from: e */
    public final ArrayList<LocalList.Entry> m34257e() {
        ArrayList<LocalList.Entry> arrayList = new ArrayList<>(this.f10032g.m33743d().size());
        int f = m34255f();
        BitSet bitSet = new BitSet(this.f10031f - f);
        int size = this.f10027b.size();
        for (int i = 0; i < size; i++) {
            LocalList.Entry entry = this.f10027b.get(i);
            int e = entry.m34470e();
            if (e >= f) {
                int i2 = e - f;
                if (!bitSet.get(i2)) {
                    bitSet.set(i2);
                    arrayList.add(entry);
                }
            }
        }
        Collections.sort(arrayList, new Comparator<LocalList.Entry>() { // from class: com.android.dx.dex.file.DebugInfoEncoder.2
            /* renamed from: a */
            public int compare(LocalList.Entry entry2, LocalList.Entry entry3) {
                return entry2.m34470e() - entry3.m34470e();
            }

            @Override // java.util.Comparator
            public boolean equals(Object obj) {
                return obj == this;
            }
        });
        return arrayList;
    }

    /* renamed from: f */
    public final int m34255f() {
        return (this.f10031f - this.f10032g.m33743d().m33731r()) - (!this.f10033h ? 1 : 0);
    }

    /* renamed from: b */
    public final void m34264b(LocalList.Entry entry) throws IOException {
        int a = this.f10028c.mo33270a();
        this.f10028c.writeByte(6);
        m34259d(entry.m34470e());
        if (this.f10036k != null || this.f10037l != null) {
            m34274a(this.f10028c.mo33270a() - a, String.format("%04x: +local restart %s", Integer.valueOf(this.f10034i), m34256e(entry)));
        }
    }

    /* renamed from: a */
    public byte[] m34268a(String str, PrintWriter printWriter, AnnotatedOutput annotatedOutput, boolean z) {
        this.f10038m = str;
        this.f10037l = printWriter;
        this.f10036k = annotatedOutput;
        this.f10039n = z;
        return m34266b();
    }

    /* renamed from: b */
    public final void m34265b(int i) throws IOException {
        int a = this.f10028c.mo33270a();
        this.f10028c.writeByte(1);
        this.f10028c.mo33267b(i);
        this.f10034i += i;
        if (this.f10036k != null || this.f10037l != null) {
            m34274a(this.f10028c.mo33270a() - a, String.format("%04x: advance pc", Integer.valueOf(this.f10034i)));
        }
    }

    /* renamed from: a */
    public final int m34273a(int i, ArrayList<PositionList.Entry> arrayList) throws IOException {
        int size = arrayList.size();
        while (i < size && arrayList.get(i).m34406a() == this.f10034i) {
            i++;
            m34271a(arrayList.get(i));
        }
        return i;
    }

    /* renamed from: e */
    public final String m34256e(LocalList.Entry entry) {
        StringBuilder sb = new StringBuilder();
        sb.append("v");
        sb.append(entry.m34470e());
        sb.append(' ');
        CstString d = entry.m34471d();
        if (d == null) {
            sb.append("null");
        } else {
            sb.append(d.mo33264c());
        }
        sb.append(' ');
        CstType h = entry.m34467h();
        if (h == null) {
            sb.append("null");
        } else {
            sb.append(h.mo33264c());
        }
        CstString g = entry.m34468g();
        if (g != null) {
            sb.append(' ');
            sb.append(g.mo33264c());
        }
        return sb.toString();
    }

    /* renamed from: d */
    public final void m34259d(int i) throws IOException {
        if (i >= 0) {
            this.f10028c.mo33267b(i);
            return;
        }
        throw new RuntimeException("Signed value where unsigned required: " + i);
    }

    /* renamed from: a */
    public final void m34267a(ArrayList<PositionList.Entry> arrayList, ArrayList<LocalList.Entry> arrayList2) throws IOException {
        LocalList.Entry[] entryArr;
        LocalList.Entry entry;
        boolean z = (this.f10036k == null && this.f10037l == null) ? false : true;
        int a = this.f10028c.mo33270a();
        if (arrayList.size() > 0) {
            this.f10035j = arrayList.get(0).m34405b().m33857a();
        }
        this.f10028c.mo33267b(this.f10035j);
        if (z) {
            m34274a(this.f10028c.mo33270a() - a, "line_start: " + this.f10035j);
        }
        int f = m34255f();
        StdTypeList d = this.f10032g.m33743d();
        int size = d.size();
        if (!this.f10033h) {
            Iterator<LocalList.Entry> it = arrayList2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                LocalList.Entry next = it.next();
                if (f == next.m34470e()) {
                    this.f10040o[f] = next;
                    break;
                }
            }
            f++;
        }
        int a2 = this.f10028c.mo33270a();
        this.f10028c.mo33267b(size);
        if (z) {
            m34274a(this.f10028c.mo33270a() - a2, String.format("parameters_size: %04x", Integer.valueOf(size)));
        }
        int i = f;
        for (int i2 = 0; i2 < size; i2++) {
            Type type = d.get(i2);
            int a3 = this.f10028c.mo33270a();
            Iterator<LocalList.Entry> it2 = arrayList2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    entry = null;
                    break;
                }
                entry = it2.next();
                if (i == entry.m34470e()) {
                    if (entry.m34468g() != null) {
                        m34270a((CstString) null);
                    } else {
                        m34270a(entry.m34471d());
                    }
                    this.f10040o[i] = entry;
                }
            }
            if (entry == null) {
                m34270a((CstString) null);
            }
            if (z) {
                m34274a(this.f10028c.mo33270a() - a3, "parameter " + ((entry == null || entry.m34468g() != null) ? "<unnamed>" : entry.m34471d().mo33264c()) + " v" + i);
            }
            i += type.m33723h();
        }
        for (LocalList.Entry entry2 : this.f10040o) {
            if (!(entry2 == null || entry2.m34468g() == null)) {
                m34258d(entry2);
            }
        }
    }

    /* renamed from: d */
    public final void m34260d() {
        this.f10028c.writeByte(0);
        if (this.f10036k != null || this.f10037l != null) {
            m34274a(1, "end sequence");
        }
    }

    /* renamed from: c */
    public final int m34262c(int i) throws IOException {
        int size = this.f10027b.size();
        while (i < size && this.f10027b.get(i).m34477a() == this.f10034i) {
            i++;
            LocalList.Entry entry = this.f10027b.get(i);
            int e = entry.m34470e();
            LocalList.Entry[] entryArr = this.f10040o;
            LocalList.Entry entry2 = entryArr[e];
            if (entry != entry2) {
                entryArr[e] = entry;
                if (entry.m34466i()) {
                    if (entry2 == null || !entry.m34473b(entry2)) {
                        m34261c(entry);
                    } else if (!entry2.m34466i()) {
                        m34264b(entry);
                    } else {
                        throw new RuntimeException("shouldn't happen");
                    }
                } else if (entry.m34472c() != LocalList.Disposition.END_REPLACED) {
                    m34272a(entry);
                }
            }
        }
        return i;
    }

    /* renamed from: c */
    public final void m34261c(LocalList.Entry entry) throws IOException {
        if (entry.m34468g() != null) {
            m34258d(entry);
            return;
        }
        int a = this.f10028c.mo33270a();
        this.f10028c.writeByte(3);
        m34259d(entry.m34470e());
        m34270a(entry.m34471d());
        m34269a(entry.m34467h());
        if (this.f10036k != null || this.f10037l != null) {
            m34274a(this.f10028c.mo33270a() - a, String.format("%04x: +local %s", Integer.valueOf(this.f10034i), m34256e(entry)));
        }
    }

    /* renamed from: a */
    public final ArrayList<PositionList.Entry> m34277a() {
        PositionList positionList = this.f10026a;
        int size = positionList == null ? 0 : positionList.size();
        ArrayList<PositionList.Entry> arrayList = new ArrayList<>(size);
        for (int i = 0; i < size; i++) {
            arrayList.add(this.f10026a.get(i));
        }
        Collections.sort(arrayList, new Comparator<PositionList.Entry>() { // from class: com.android.dx.dex.file.DebugInfoEncoder.1
            /* renamed from: a */
            public int compare(PositionList.Entry entry, PositionList.Entry entry2) {
                return entry.m34406a() - entry2.m34406a();
            }

            @Override // java.util.Comparator
            public boolean equals(Object obj) {
                return obj == this;
            }
        });
        return arrayList;
    }

    /* renamed from: a */
    public final void m34270a(CstString cstString) throws IOException {
        DexFile dexFile;
        if (cstString == null || (dexFile = this.f10029d) == null) {
            this.f10028c.mo33267b(0);
        } else {
            this.f10028c.mo33267b(dexFile.m34224p().m34128a(cstString) + 1);
        }
    }

    /* renamed from: a */
    public final void m34269a(CstType cstType) throws IOException {
        DexFile dexFile;
        if (cstType == null || (dexFile = this.f10029d) == null) {
            this.f10028c.mo33267b(0);
        } else {
            this.f10028c.mo33267b(dexFile.m34223q().m34122a(cstType) + 1);
        }
    }

    /* renamed from: a */
    public final void m34272a(LocalList.Entry entry) throws IOException {
        int a = this.f10028c.mo33270a();
        this.f10028c.writeByte(5);
        this.f10028c.mo33267b(entry.m34470e());
        if (this.f10036k != null || this.f10037l != null) {
            m34274a(this.f10028c.mo33270a() - a, String.format("%04x: -local %s", Integer.valueOf(this.f10034i), m34256e(entry)));
        }
    }

    /* renamed from: a */
    public final void m34271a(PositionList.Entry entry) throws IOException {
        int a = entry.m34405b().m33857a();
        int a2 = entry.m34406a();
        int i = a - this.f10035j;
        int i2 = a2 - this.f10034i;
        if (i2 >= 0) {
            if (i < -4 || i > 10) {
                m34276a(i);
                i = 0;
            }
            int a3 = m34275a(i, i2);
            if ((a3 & (-256)) > 0) {
                m34265b(i2);
                a3 = m34275a(i, 0);
                if ((a3 & (-256)) > 0) {
                    m34276a(i);
                    a3 = m34275a(0, 0);
                    i2 = 0;
                    i = 0;
                } else {
                    i2 = 0;
                }
            }
            this.f10028c.writeByte(a3);
            this.f10035j += i;
            this.f10034i += i2;
            if (this.f10036k != null || this.f10037l != null) {
                m34274a(1, String.format("%04x: line %d", Integer.valueOf(this.f10034i), Integer.valueOf(this.f10035j)));
                return;
            }
            return;
        }
        throw new RuntimeException("Position entries must be in ascending address order");
    }

    /* renamed from: a */
    public static int m34275a(int i, int i2) {
        if (i >= -4 && i <= 10) {
            return (i - (-4)) + (i2 * 15) + 10;
        }
        throw new RuntimeException("Parameter out of range");
    }

    /* renamed from: a */
    public final void m34276a(int i) throws IOException {
        int a = this.f10028c.mo33270a();
        this.f10028c.writeByte(2);
        this.f10028c.m33331f(i);
        this.f10035j += i;
        if (this.f10036k != null || this.f10037l != null) {
            m34274a(this.f10028c.mo33270a() - a, String.format("line = %d", Integer.valueOf(this.f10035j)));
        }
    }
}
