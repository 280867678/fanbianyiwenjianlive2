package com.googlecode.mp4parser.authoring.tracks;

import com.googlecode.mp4parser.authoring.AbstractC7234a;
import com.googlecode.mp4parser.authoring.AbstractC7257f;
import com.googlecode.mp4parser.authoring.C7258g;
import com.googlecode.mp4parser.authoring.C7260i;
import com.googlecode.mp4parser.p235b.p247j.C7432a;
import com.p117c.p118a.p119a.AbstractC3879d;
import com.p117c.p118a.p119a.C3831ar;
import com.p117c.p118a.p119a.C3833as;
import com.p117c.p118a.p119a.C3845ba;
import com.p117c.p118a.p119a.C3903i;
import com.p117c.p118a.p119a.p124e.C3890g;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;

/* renamed from: com.googlecode.mp4parser.authoring.tracks.u */
/* loaded from: classes4.dex */
public class C7313u extends AbstractC7234a {

    /* renamed from: d */
    C7260i f24377d = new C7260i();

    /* renamed from: f */
    List<C7314a> f24379f = new LinkedList();

    /* renamed from: e */
    C3833as f24378e = new C3833as();

    @Override // com.googlecode.mp4parser.authoring.AbstractC7234a, com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: a */
    public List<C3903i.C3904a> mo45737a() {
        return null;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7234a, com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: b */
    public long[] mo45736b() {
        return null;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7234a, com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: c */
    public List<C3831ar.C3832a> mo45735c() {
        return null;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7234a, com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: d */
    public C3845ba mo45734d() {
        return null;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: p */
    public String mo45728p() {
        return "sbtl";
    }

    /* renamed from: i */
    public List<C7314a> m45733i() {
        return this.f24379f;
    }

    public C7313u() {
        super("subtiles");
        C3890g gVar = new C3890g(C3890g.f11457b);
        gVar.mo45626a(1);
        gVar.m57436a(new C3890g.C3892b());
        gVar.m57437a(new C3890g.C3891a());
        this.f24378e.mo45225a((AbstractC3879d) gVar);
        C7432a aVar = new C7432a();
        aVar.m45242a(Collections.singletonList(new C7432a.C7433a(1, "Serif")));
        gVar.mo45225a(aVar);
        this.f24377d.m45859b(new Date());
        this.f24377d.m45864a(new Date());
        this.f24377d.m45867a(1000L);
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: l */
    public List<AbstractC7257f> mo45732l() {
        LinkedList linkedList = new LinkedList();
        long j = 0;
        for (C7314a aVar : this.f24379f) {
            long j2 = aVar.f24380a - j;
            if (j2 > 0) {
                linkedList.add(new C7258g(ByteBuffer.wrap(new byte[]{0, 0})));
            } else if (j2 < 0) {
                throw new Error("Subtitle display times may not intersect");
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            try {
                dataOutputStream.writeShort(aVar.f24382c.getBytes("UTF-8").length);
                dataOutputStream.write(aVar.f24382c.getBytes("UTF-8"));
                dataOutputStream.close();
                linkedList.add(new C7258g(ByteBuffer.wrap(byteArrayOutputStream.toByteArray())));
                j = aVar.f24381b;
            } catch (IOException unused) {
                throw new Error("VM is broken. Does not support UTF-8");
            }
        }
        return linkedList;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: n */
    public C3833as mo45730n() {
        return this.f24378e;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: m */
    public long[] mo45731m() {
        ArrayList<Long> arrayList = new ArrayList();
        long j = 0;
        for (C7314a aVar : this.f24379f) {
            long j2 = aVar.f24380a - j;
            if (j2 > 0) {
                arrayList.add(Long.valueOf(j2));
            } else if (j2 < 0) {
                throw new Error("Subtitle display times may not intersect");
            }
            arrayList.add(Long.valueOf(aVar.f24381b - aVar.f24380a));
            j = aVar.f24381b;
        }
        long[] jArr = new long[arrayList.size()];
        int i = 0;
        for (Long l : arrayList) {
            i++;
            jArr[i] = l.longValue();
        }
        return jArr;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: o */
    public C7260i mo45729o() {
        return this.f24377d;
    }

    /* renamed from: com.googlecode.mp4parser.authoring.tracks.u$a */
    /* loaded from: classes4.dex */
    public static class C7314a {

        /* renamed from: a */
        long f24380a;

        /* renamed from: b */
        long f24381b;

        /* renamed from: c */
        String f24382c;

        public C7314a(long j, long j2, String str) {
            this.f24380a = j;
            this.f24381b = j2;
            this.f24382c = str;
        }

        /* renamed from: a */
        public long m45727a() {
            return this.f24380a;
        }

        /* renamed from: b */
        public String m45726b() {
            return this.f24382c;
        }

        /* renamed from: c */
        public long m45725c() {
            return this.f24381b;
        }
    }
}
