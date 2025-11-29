package com.google.android.exoplayer2.metadata.scte35;

import com.google.android.exoplayer2.metadata.AbstractC6267a;
import com.google.android.exoplayer2.metadata.C6270c;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.MetadataDecoderException;
import com.google.android.exoplayer2.util.C6809aa;
import com.google.android.exoplayer2.util.C6835q;
import com.google.android.exoplayer2.util.C6836r;
import java.nio.ByteBuffer;

/* renamed from: com.google.android.exoplayer2.metadata.scte35.a */
/* loaded from: classes4.dex */
public final class C6299a implements AbstractC6267a {

    /* renamed from: a */
    private static final int f19667a = 0;

    /* renamed from: b */
    private static final int f19668b = 4;

    /* renamed from: c */
    private static final int f19669c = 5;

    /* renamed from: d */
    private static final int f19670d = 6;

    /* renamed from: e */
    private static final int f19671e = 255;

    /* renamed from: f */
    private final C6836r f19672f = new C6836r();

    /* renamed from: g */
    private final C6835q f19673g = new C6835q();

    /* renamed from: h */
    private C6809aa f19674h;

    @Override // com.google.android.exoplayer2.metadata.AbstractC6267a
    /* renamed from: a */
    public Metadata mo49851a(C6270c cVar) throws MetadataDecoderException {
        if (this.f19674h == null || cVar.f19549g != this.f19674h.m47816c()) {
            this.f19674h = new C6809aa(cVar.f17826f);
            this.f19674h.m47815c(cVar.f17826f - cVar.f19549g);
        }
        ByteBuffer byteBuffer = cVar.f17825e;
        byte[] array = byteBuffer.array();
        int limit = byteBuffer.limit();
        this.f19672f.m47601a(array, limit);
        this.f19673g.m47624a(array, limit);
        this.f19673g.m47621b(39);
        long c = (this.f19673g.m47618c(1) << 32) | this.f19673g.m47618c(32);
        this.f19673g.m47621b(20);
        int c2 = this.f19673g.m47618c(12);
        int c3 = this.f19673g.m47618c(8);
        Metadata.Entry entry = null;
        this.f19672f.m47594d(14);
        if (c3 == 0) {
            entry = new SpliceNullCommand();
        } else if (c3 == 255) {
            entry = PrivateCommand.m49878a(this.f19672f, c2, c);
        } else if (c3 == 4) {
            entry = SpliceScheduleCommand.m49868a(this.f19672f);
        } else if (c3 == 5) {
            entry = SpliceInsertCommand.m49875a(this.f19672f, c, this.f19674h);
        } else if (c3 == 6) {
            entry = TimeSignalCommand.m49854a(this.f19672f, c, this.f19674h);
        }
        return entry == null ? new Metadata(new Metadata.Entry[0]) : new Metadata(entry);
    }
}
