package com.google.android.exoplayer2.source.p204a;

import android.util.SparseArray;
import com.google.android.exoplayer2.C6011c;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.AbstractC6138e;
import com.google.android.exoplayer2.extractor.AbstractC6140f;
import com.google.android.exoplayer2.extractor.AbstractC6187g;
import com.google.android.exoplayer2.extractor.AbstractC6199m;
import com.google.android.exoplayer2.extractor.AbstractC6234o;
import com.google.android.exoplayer2.extractor.C6114d;
import com.google.android.exoplayer2.util.C6808a;
import com.google.android.exoplayer2.util.C6836r;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.source.a.d */
/* loaded from: classes4.dex */
public final class C6359d implements AbstractC6187g {

    /* renamed from: a */
    public final AbstractC6138e f19924a;

    /* renamed from: b */
    private final int f19925b;

    /* renamed from: c */
    private final Format f19926c;

    /* renamed from: d */
    private final SparseArray<C6360a> f19927d = new SparseArray<>();

    /* renamed from: e */
    private boolean f19928e;

    /* renamed from: f */
    private AbstractC6361b f19929f;

    /* renamed from: g */
    private AbstractC6199m f19930g;

    /* renamed from: h */
    private Format[] f19931h;

    /* renamed from: com.google.android.exoplayer2.source.a.d$b */
    /* loaded from: classes4.dex */
    public interface AbstractC6361b {
        /* renamed from: a */
        AbstractC6234o mo49618a(int i, int i2);
    }

    public C6359d(AbstractC6138e eVar, int i, Format format) {
        this.f19924a = eVar;
        this.f19925b = i;
        this.f19926c = format;
    }

    /* renamed from: b */
    public AbstractC6199m m49621b() {
        return this.f19930g;
    }

    /* renamed from: c */
    public Format[] m49620c() {
        return this.f19931h;
    }

    /* renamed from: a */
    public void m49622a(AbstractC6361b bVar, long j) {
        this.f19929f = bVar;
        if (!this.f19928e) {
            this.f19924a.mo49129a(this);
            if (j != C6011c.f17743b) {
                this.f19924a.mo49132a(0L, j);
            }
            this.f19928e = true;
            return;
        }
        AbstractC6138e eVar = this.f19924a;
        if (j == C6011c.f17743b) {
            j = 0;
        }
        eVar.mo49132a(0L, j);
        for (int i = 0; i < this.f19927d.size(); i++) {
            this.f19927d.valueAt(i).m49619a(bVar);
        }
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6187g
    /* renamed from: a */
    public AbstractC6234o mo49039a(int i, int i2) {
        C6360a aVar = this.f19927d.get(i);
        if (aVar == null) {
            C6808a.m47822b(this.f19931h == null);
            aVar = new C6360a(i, i2, i2 == this.f19925b ? this.f19926c : null);
            aVar.m49619a(this.f19929f);
            this.f19927d.put(i, aVar);
        }
        return aVar;
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6187g
    /* renamed from: a */
    public void mo49041a() {
        Format[] formatArr = new Format[this.f19927d.size()];
        for (int i = 0; i < this.f19927d.size(); i++) {
            formatArr[i] = this.f19927d.valueAt(i).f19932a;
        }
        this.f19931h = formatArr;
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6187g
    /* renamed from: a */
    public void mo49036a(AbstractC6199m mVar) {
        this.f19930g = mVar;
    }

    /* renamed from: com.google.android.exoplayer2.source.a.d$a */
    /* loaded from: classes4.dex */
    private static final class C6360a implements AbstractC6234o {

        /* renamed from: a */
        public Format f19932a;

        /* renamed from: b */
        private final int f19933b;

        /* renamed from: c */
        private final int f19934c;

        /* renamed from: d */
        private final Format f19935d;

        /* renamed from: e */
        private AbstractC6234o f19936e;

        public C6360a(int i, int i2, Format format) {
            this.f19933b = i;
            this.f19934c = i2;
            this.f19935d = format;
        }

        /* renamed from: a */
        public void m49619a(AbstractC6361b bVar) {
            if (bVar == null) {
                this.f19936e = new C6114d();
                return;
            }
            this.f19936e = bVar.mo49618a(this.f19933b, this.f19934c);
            Format format = this.f19932a;
            if (format != null) {
                this.f19936e.mo48808a(format);
            }
        }

        @Override // com.google.android.exoplayer2.extractor.AbstractC6234o
        /* renamed from: a */
        public void mo48808a(Format format) {
            Format format2 = this.f19935d;
            if (format2 != null) {
                format = format.m51142a(format2);
            }
            this.f19932a = format;
            this.f19936e.mo48808a(this.f19932a);
        }

        @Override // com.google.android.exoplayer2.extractor.AbstractC6234o
        /* renamed from: a */
        public int mo48805a(AbstractC6140f fVar, int i, boolean z) throws IOException, InterruptedException {
            return this.f19936e.mo48805a(fVar, i, z);
        }

        @Override // com.google.android.exoplayer2.extractor.AbstractC6234o
        /* renamed from: a */
        public void mo48801a(C6836r rVar, int i) {
            this.f19936e.mo48801a(rVar, i);
        }

        @Override // com.google.android.exoplayer2.extractor.AbstractC6234o
        /* renamed from: a */
        public void mo48812a(long j, int i, int i2, int i3, AbstractC6234o.C6235a aVar) {
            this.f19936e.mo48812a(j, i, i2, i3, aVar);
        }
    }
}
