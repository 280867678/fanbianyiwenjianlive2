package com.googlecode.mp4parser.authoring.tracks;

import com.googlecode.mp4parser.authoring.AbstractC7234a;
import com.googlecode.mp4parser.authoring.AbstractC7257f;
import com.googlecode.mp4parser.authoring.AbstractC7259h;
import com.googlecode.mp4parser.authoring.C7258g;
import com.googlecode.mp4parser.authoring.C7260i;
import com.p117c.p118a.p119a.C3831ar;
import com.p117c.p118a.p119a.C3833as;
import com.p117c.p118a.p119a.C3845ba;
import com.p117c.p118a.p119a.C3903i;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.AbstractList;
import java.util.List;

/* renamed from: com.googlecode.mp4parser.authoring.tracks.r */
/* loaded from: classes4.dex */
public class C7305r extends AbstractC7234a {

    /* renamed from: d */
    AbstractC7259h f24355d;

    /* renamed from: e */
    private long f24356e;

    /* renamed from: f */
    private AbstractC7257f f24357f;

    /* renamed from: g */
    private List<AbstractC7257f> f24358g = new C7307a();

    public C7305r(AbstractC7259h hVar, long j, ByteBuffer byteBuffer) {
        super("replace(" + hVar.mo45740f() + ")");
        this.f24355d = hVar;
        this.f24356e = j;
        this.f24357f = new C7258g(byteBuffer);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f24355d.close();
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: l */
    public List<AbstractC7257f> mo45732l() {
        return this.f24358g;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: n */
    public C3833as mo45730n() {
        return this.f24355d.mo45730n();
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: m */
    public synchronized long[] mo45731m() {
        return this.f24355d.mo45731m();
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7234a, com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: a */
    public List<C3903i.C3904a> mo45737a() {
        return this.f24355d.mo45737a();
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7234a, com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: b */
    public synchronized long[] mo45736b() {
        return this.f24355d.mo45736b();
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7234a, com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: c */
    public List<C3831ar.C3832a> mo45735c() {
        return this.f24355d.mo45735c();
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: o */
    public C7260i mo45729o() {
        return this.f24355d.mo45729o();
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: p */
    public String mo45728p() {
        return this.f24355d.mo45728p();
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7234a, com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: d */
    public C3845ba mo45734d() {
        return this.f24355d.mo45734d();
    }

    /* renamed from: com.googlecode.mp4parser.authoring.tracks.r$a */
    /* loaded from: classes4.dex */
    private class C7307a extends AbstractList<AbstractC7257f> {
        private C7307a() {
        }

        /* renamed from: a */
        public AbstractC7257f get(int i) {
            if (C7305r.this.f24356e == i) {
                return C7305r.this.f24357f;
            }
            return C7305r.this.f24355d.mo45732l().get(i);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return C7305r.this.f24355d.mo45732l().size();
        }
    }
}
