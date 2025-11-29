package com.googlecode.mp4parser.authoring.tracks;

import com.googlecode.mp4parser.authoring.AbstractC7257f;
import com.googlecode.mp4parser.authoring.AbstractC7259h;
import com.googlecode.mp4parser.authoring.C7250c;
import com.googlecode.mp4parser.authoring.C7258g;
import com.googlecode.mp4parser.authoring.C7260i;
import com.googlecode.mp4parser.p235b.p242g.p244b.AbstractC7412b;
import com.googlecode.mp4parser.p254f.C7466c;
import com.p117c.p118a.p119a.C3831ar;
import com.p117c.p118a.p119a.C3833as;
import com.p117c.p118a.p119a.C3845ba;
import com.p117c.p118a.p119a.C3903i;
import com.p117c.p118a.p119a.p124e.C3885c;
import com.umeng.commonsdk.proguard.C16075n;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* renamed from: com.googlecode.mp4parser.authoring.tracks.t */
/* loaded from: classes4.dex */
public class C7312t implements AbstractC7259h {

    /* renamed from: a */
    AbstractC7259h f24373a;

    /* renamed from: b */
    List<AbstractC7257f> f24374b = new LinkedList();

    /* renamed from: c */
    long[] f24375c;

    /* renamed from: d */
    String f24376d;

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: a */
    public List<C3903i.C3904a> mo45737a() {
        return null;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: b */
    public long[] mo45736b() {
        return null;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: c */
    public List<C3831ar.C3832a> mo45735c() {
        return null;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: d */
    public C3845ba mo45734d() {
        return null;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: g */
    public List<C7250c> mo45739g() {
        return null;
    }

    public C7312t(AbstractC7259h hVar, long j) {
        this.f24373a = hVar;
        this.f24376d = "" + j + "ms silence";
        if (C3885c.f11427d.equals(hVar.mo45730n().m57725d().mo44135h())) {
            int a = C7466c.m45137a(((mo45729o().m45863b() * j) / 1000) / 1024);
            this.f24375c = new long[a];
            Arrays.fill(this.f24375c, ((mo45729o().m45863b() * j) / a) / 1000);
            while (true) {
                a--;
                if (a > 0) {
                    this.f24374b.add(new C7258g((ByteBuffer) ByteBuffer.wrap(new byte[]{33, C16075n.f50007n, 4, 96, -116, 28}).rewind()));
                } else {
                    return;
                }
            }
        } else {
            throw new RuntimeException("Tracks of type " + hVar.getClass().getSimpleName() + " are not supported");
        }
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: n */
    public C3833as mo45730n() {
        return this.f24373a.mo45730n();
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: m */
    public long[] mo45731m() {
        return this.f24375c;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: e */
    public long mo45741e() {
        long j = 0;
        for (long j2 : this.f24375c) {
            j += j2;
        }
        return j;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: o */
    public C7260i mo45729o() {
        return this.f24373a.mo45729o();
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: p */
    public String mo45728p() {
        return this.f24373a.mo45728p();
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: l */
    public List<AbstractC7257f> mo45732l() {
        return this.f24374b;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: f */
    public String mo45740f() {
        return this.f24376d;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: h */
    public Map<AbstractC7412b, long[]> mo45738h() {
        return this.f24373a.mo45738h();
    }
}
