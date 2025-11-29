package com.googlecode.mp4parser.authoring.tracks;

import com.googlecode.mp4parser.authoring.AbstractC7234a;
import com.googlecode.mp4parser.authoring.AbstractC7257f;
import com.googlecode.mp4parser.authoring.AbstractC7259h;
import com.googlecode.mp4parser.authoring.C7260i;
import com.p117c.p118a.p119a.C3831ar;
import com.p117c.p118a.p119a.C3833as;
import com.p117c.p118a.p119a.C3845ba;
import com.p117c.p118a.p119a.C3850bd;
import com.p117c.p118a.p119a.C3903i;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;

/* renamed from: com.googlecode.mp4parser.authoring.tracks.l */
/* loaded from: classes4.dex */
public class C7294l extends AbstractC7234a {

    /* renamed from: e */
    static final /* synthetic */ boolean f24255e = !C7294l.class.desiredAssertionStatus();

    /* renamed from: d */
    AbstractC7259h f24256d;

    /* renamed from: f */
    private int f24257f;

    /* renamed from: g */
    private int f24258g;

    public C7294l(AbstractC7259h hVar, long j, long j2) {
        super("crop(" + hVar.mo45740f() + ")");
        this.f24256d = hVar;
        if (!f24255e && j > 2147483647L) {
            throw new AssertionError();
        } else if (f24255e || j2 <= 2147483647L) {
            this.f24257f = (int) j;
            this.f24258g = (int) j2;
        } else {
            throw new AssertionError();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f24256d.close();
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: l */
    public List<AbstractC7257f> mo45732l() {
        return this.f24256d.mo45732l().subList(this.f24257f, this.f24258g);
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: n */
    public C3833as mo45730n() {
        return this.f24256d.mo45730n();
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: m */
    public synchronized long[] mo45731m() {
        long[] jArr;
        jArr = new long[this.f24258g - this.f24257f];
        System.arraycopy(this.f24256d.mo45731m(), this.f24257f, jArr, 0, jArr.length);
        return jArr;
    }

    /* renamed from: a */
    static List<C3850bd.C3851a> m45782a(List<C3850bd.C3851a> list, long j, long j2) {
        C3850bd.C3851a next;
        if (list == null || list.isEmpty()) {
            return null;
        }
        long j3 = 0;
        ListIterator<C3850bd.C3851a> listIterator = list.listIterator();
        LinkedList linkedList = new LinkedList();
        while (true) {
            next = listIterator.next();
            if (next.m57662a() + j3 > j) {
                break;
            }
            j3 += next.m57662a();
        }
        if (next.m57662a() + j3 >= j2) {
            linkedList.add(new C3850bd.C3851a(j2 - j, next.m57660b()));
            return linkedList;
        }
        linkedList.add(new C3850bd.C3851a((next.m57662a() + j3) - j, next.m57660b()));
        long a = next.m57662a();
        while (true) {
            j3 += a;
            if (!listIterator.hasNext()) {
                break;
            }
            next = listIterator.next();
            if (next.m57662a() + j3 >= j2) {
                break;
            }
            linkedList.add(next);
            a = next.m57662a();
        }
        linkedList.add(new C3850bd.C3851a(j2 - j3, next.m57660b()));
        return linkedList;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7234a, com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: a */
    public List<C3903i.C3904a> mo45737a() {
        return m45781b(this.f24256d.mo45737a(), this.f24257f, this.f24258g);
    }

    /* renamed from: b */
    static List<C3903i.C3904a> m45781b(List<C3903i.C3904a> list, long j, long j2) {
        C3903i.C3904a next;
        if (list == null || list.isEmpty()) {
            return null;
        }
        long j3 = 0;
        ListIterator<C3903i.C3904a> listIterator = list.listIterator();
        ArrayList arrayList = new ArrayList();
        while (true) {
            next = listIterator.next();
            if (next.m57344a() + j3 > j) {
                break;
            }
            j3 += next.m57344a();
        }
        if (next.m57344a() + j3 >= j2) {
            arrayList.add(new C3903i.C3904a((int) (j2 - j), next.m57342b()));
            return arrayList;
        }
        arrayList.add(new C3903i.C3904a((int) ((next.m57344a() + j3) - j), next.m57342b()));
        int a = next.m57344a();
        while (true) {
            j3 += a;
            if (!listIterator.hasNext()) {
                break;
            }
            next = listIterator.next();
            if (next.m57344a() + j3 >= j2) {
                break;
            }
            arrayList.add(next);
            a = next.m57344a();
        }
        arrayList.add(new C3903i.C3904a((int) (j2 - j3), next.m57342b()));
        return arrayList;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7234a, com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: b */
    public synchronized long[] mo45736b() {
        if (this.f24256d.mo45736b() == null) {
            return null;
        }
        long[] b = this.f24256d.mo45736b();
        int length = b.length;
        int i = 0;
        while (i < b.length && b[i] < this.f24257f) {
            i++;
        }
        while (length > 0 && this.f24258g < b[length - 1]) {
            length--;
        }
        long[] copyOfRange = Arrays.copyOfRange(this.f24256d.mo45736b(), i, length);
        for (int i2 = 0; i2 < copyOfRange.length; i2++) {
            copyOfRange[i2] = copyOfRange[i2] - this.f24257f;
        }
        return copyOfRange;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7234a, com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: c */
    public List<C3831ar.C3832a> mo45735c() {
        if (this.f24256d.mo45735c() == null || this.f24256d.mo45735c().isEmpty()) {
            return null;
        }
        return this.f24256d.mo45735c().subList(this.f24257f, this.f24258g);
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: o */
    public C7260i mo45729o() {
        return this.f24256d.mo45729o();
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: p */
    public String mo45728p() {
        return this.f24256d.mo45728p();
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7234a, com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: d */
    public C3845ba mo45734d() {
        return this.f24256d.mo45734d();
    }
}
