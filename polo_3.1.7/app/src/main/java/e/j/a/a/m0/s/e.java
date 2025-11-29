package e.j.a.a.m0.s;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.flv.TagPayloadReader;
import e.j.a.a.m0.q;
import e.j.a.a.w0.s;
import e.j.a.a.w0.v;
import e.j.a.a.x0.h;

/* compiled from: VideoTagPayloadReader.java */
/* loaded from: classes.dex */
public final class e extends TagPayloadReader {

    /* renamed from: b  reason: collision with root package name */
    public final v f9276b = new v(s.f10886a);

    /* renamed from: c  reason: collision with root package name */
    public final v f9277c = new v(4);

    /* renamed from: d  reason: collision with root package name */
    public int f9278d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f9279e;

    /* renamed from: f  reason: collision with root package name */
    public int f9280f;

    public e(q qVar) {
        super(qVar);
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    public boolean a(v vVar) throws TagPayloadReader.UnsupportedFormatException {
        int u = vVar.u();
        int i2 = (u >> 4) & 15;
        int i3 = u & 15;
        if (i3 == 7) {
            this.f9280f = i2;
            return i2 != 5;
        }
        throw new TagPayloadReader.UnsupportedFormatException("Video format not supported: " + i3);
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    public void b(v vVar, long j) throws ParserException {
        int u = vVar.u();
        long j2 = j + (vVar.j() * 1000);
        if (u == 0 && !this.f9279e) {
            v vVar2 = new v(new byte[vVar.a()]);
            vVar.a(vVar2.f10906a, 0, vVar.a());
            h b2 = h.b(vVar2);
            this.f9278d = b2.f10935b;
            this.f2421a.a(Format.a((String) null, "video/avc", (String) null, -1, -1, b2.f10936c, b2.f10937d, -1.0f, b2.f10934a, -1, b2.f10938e, (DrmInitData) null));
            this.f9279e = true;
        } else if (u == 1 && this.f9279e) {
            byte[] bArr = this.f9277c.f10906a;
            bArr[0] = 0;
            bArr[1] = 0;
            bArr[2] = 0;
            int i2 = 4 - this.f9278d;
            int i3 = 0;
            while (vVar.a() > 0) {
                vVar.a(this.f9277c.f10906a, i2, this.f9278d);
                this.f9277c.e(0);
                int y = this.f9277c.y();
                this.f9276b.e(0);
                this.f2421a.a(this.f9276b, 4);
                this.f2421a.a(vVar, y);
                i3 = i3 + 4 + y;
            }
            this.f2421a.a(j2, this.f9280f == 1 ? 1 : 0, i3, 0, null);
        }
    }
}
