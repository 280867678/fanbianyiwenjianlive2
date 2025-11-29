package p067e.p170j.p171a.p172a.p205s0.p213s;

import com.google.android.exoplayer2.text.SubtitleDecoderException;
import java.util.ArrayList;
import java.util.Collections;
import p067e.p170j.p171a.p172a.p205s0.Cue;
import p067e.p170j.p171a.p172a.p205s0.SimpleSubtitleDecoder;
import p067e.p170j.p171a.p172a.p205s0.p213s.WebvttCue;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;
import p067e.p170j.p171a.p172a.p219w0.ParsableByteArray;

/* renamed from: e.j.a.a.s0.s.b */
/* loaded from: classes.dex */
public final class Mp4WebvttDecoder extends SimpleSubtitleDecoder {

    /* renamed from: p */
    public static final int f15999p = C4643i0.m6238b("payl");

    /* renamed from: q */
    public static final int f16000q = C4643i0.m6238b("sttg");

    /* renamed from: r */
    public static final int f16001r = C4643i0.m6238b("vttc");

    /* renamed from: n */
    public final ParsableByteArray f16002n = new ParsableByteArray();

    /* renamed from: o */
    public final WebvttCue.C4597b f16003o = new WebvttCue.C4597b();

    public Mp4WebvttDecoder() {
        super("Mp4WebvttDecoder");
    }

    @Override // p067e.p170j.p171a.p172a.p205s0.SimpleSubtitleDecoder
    /* renamed from: a */
    public Mp4WebvttSubtitle mo6694a(byte[] bArr, int i, boolean z) throws SubtitleDecoderException {
        this.f16002n.m6124a(bArr, i);
        ArrayList arrayList = new ArrayList();
        while (this.f16002n.m6129a() > 0) {
            if (this.f16002n.m6129a() >= 8) {
                int i2 = this.f16002n.m6110i();
                if (this.f16002n.m6110i() == f16001r) {
                    arrayList.add(m6752a(this.f16002n, this.f16003o, i2 - 8));
                } else {
                    this.f16002n.m6113f(i2 - 8);
                }
            } else {
                throw new SubtitleDecoderException("Incomplete Mp4Webvtt Top Level box header found.");
            }
        }
        return new Mp4WebvttSubtitle(arrayList);
    }

    /* renamed from: a */
    public static Cue m6752a(ParsableByteArray vVar, WebvttCue.C4597b bVar, int i) throws SubtitleDecoderException {
        bVar.m6716c();
        while (i > 0) {
            if (i >= 8) {
                int i2 = vVar.m6110i();
                int i3 = vVar.m6110i();
                int i4 = i2 - 8;
                String a = C4643i0.m6251a(vVar.f16474a, vVar.m6120c(), i4);
                vVar.m6113f(i4);
                i = (i - 8) - i4;
                if (i3 == f16000q) {
                    WebvttCueParser.m6708a(a, bVar);
                } else if (i3 == f15999p) {
                    WebvttCueParser.m6706a((String) null, a.trim(), bVar, Collections.emptyList());
                }
            } else {
                throw new SubtitleDecoderException("Incomplete vtt cue box header found.");
            }
        }
        return bVar.m6726a();
    }
}
