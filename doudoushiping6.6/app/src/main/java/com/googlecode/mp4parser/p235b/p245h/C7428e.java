package com.googlecode.mp4parser.p235b.p245h;

import com.googlecode.mp4parser.AbstractC7434c;
import com.one.cucumber.entity.event.WatchPreEvent;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3930i;
import com.p117c.p118a.p119a.C3858bk;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.C19592n;

/* renamed from: com.googlecode.mp4parser.b.h.e */
/* loaded from: classes4.dex */
public class C7428e extends AbstractC7434c {

    /* renamed from: a */
    public long f24748a;

    /* renamed from: b */
    public long f24749b;

    public C7428e() {
        super(C3858bk.f11338b);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: w */
    public byte[] mo45268w() {
        return new byte[]{109, 29, -101, 5, 66, -43, 68, -26, C19592n.f60139a, -30, WatchPreEvent.NO_CHIOCE, 29, -81, -9, 87, -78};
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        return mo45085n_() == 1 ? 20L : 12L;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    public void mo45217a(ByteBuffer byteBuffer) {
        m45238f(byteBuffer);
        if (mo45085n_() == 1) {
            this.f24748a = C3928g.m57274h(byteBuffer);
            this.f24749b = C3928g.m57274h(byteBuffer);
            return;
        }
        this.f24748a = C3928g.m57280b(byteBuffer);
        this.f24749b = C3928g.m57280b(byteBuffer);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        m45237g(byteBuffer);
        if (mo45085n_() == 1) {
            C3930i.m57264a(byteBuffer, this.f24748a);
            C3930i.m57264a(byteBuffer, this.f24749b);
            return;
        }
        C3930i.m57260b(byteBuffer, this.f24748a);
        C3930i.m57260b(byteBuffer, this.f24749b);
    }

    /* renamed from: c */
    public long m45276c() {
        return this.f24748a;
    }

    /* renamed from: i */
    public long m45275i() {
        return this.f24749b;
    }
}
