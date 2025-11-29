package com.p137d.p138a.p141c;

import com.googlecode.mp4parser.AbstractC7461e;
import com.googlecode.mp4parser.authoring.AbstractC7234a;
import com.googlecode.mp4parser.authoring.AbstractC7257f;
import com.googlecode.mp4parser.authoring.C7260i;
import com.googlecode.mp4parser.p254f.C7466c;
import com.p117c.p118a.C3933l;
import com.p117c.p118a.p119a.C3833as;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.d.a.c.d */
/* loaded from: classes2.dex */
public class C4340d extends AbstractC7234a {

    /* renamed from: d */
    String[] f12737d;

    /* renamed from: e */
    List<AbstractC7257f> f12738e = new ArrayList();

    /* renamed from: f */
    C4338b f12739f = new C4338b();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: l */
    public List<AbstractC7257f> mo45732l() {
        return null;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: n */
    public C3833as mo45730n() {
        return null;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: o */
    public C7260i mo45729o() {
        return null;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: p */
    public String mo45728p() {
        return null;
    }

    public C4340d(AbstractC7461e eVar) throws IOException {
        super(eVar.toString());
        this.f12739f.mo45225a(new C4337a());
        this.f12739f.mo45225a(new C4339c());
        ByteBuffer a = eVar.mo45080a(0L, C7466c.m45137a(eVar.mo45082a()));
        byte[] bArr = new byte[C7466c.m45137a(eVar.mo45082a())];
        a.get(bArr);
        this.f12737d = C3933l.m57247a(bArr).split("\\r?\\n");
        String str = "";
        int i = 0;
        while (i < this.f12737d.length) {
            str = str + this.f12737d[i] + "\n";
            int i2 = i + 1;
            if (this.f12737d[i2].isEmpty() && this.f12737d[i + 2].isEmpty()) {
                break;
            }
            i = i2;
        }
        while (true) {
            String[] strArr = this.f12737d;
            if (i < strArr.length && strArr[i].isEmpty()) {
                i++;
            } else {
                return;
            }
        }
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: m */
    public long[] mo45731m() {
        return new long[0];
    }
}
