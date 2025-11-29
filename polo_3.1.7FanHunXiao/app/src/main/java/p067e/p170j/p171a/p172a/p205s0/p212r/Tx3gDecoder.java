package p067e.p170j.p171a.p172a.p205s0.p212r;

import android.support.p004v7.widget.helper.ItemTouchHelper;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import com.flurry.android.Constants;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import java.nio.charset.Charset;
import java.util.List;
import p067e.p170j.p171a.p172a.p205s0.Cue;
import p067e.p170j.p171a.p172a.p205s0.SimpleSubtitleDecoder;
import p067e.p170j.p171a.p172a.p205s0.Subtitle;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;
import p067e.p170j.p171a.p172a.p219w0.ParsableByteArray;

/* renamed from: e.j.a.a.s0.r.a */
/* loaded from: classes.dex */
public final class Tx3gDecoder extends SimpleSubtitleDecoder {

    /* renamed from: u */
    public static final int f15985u = C4643i0.m6238b("styl");

    /* renamed from: v */
    public static final int f15986v = C4643i0.m6238b("tbox");

    /* renamed from: n */
    public final ParsableByteArray f15987n = new ParsableByteArray();

    /* renamed from: o */
    public boolean f15988o;

    /* renamed from: p */
    public int f15989p;

    /* renamed from: q */
    public int f15990q;

    /* renamed from: r */
    public String f15991r;

    /* renamed from: s */
    public float f15992s;

    /* renamed from: t */
    public int f15993t;

    public Tx3gDecoder(List<byte[]> list) {
        super("Tx3gDecoder");
        m6768a(list);
    }

    /* renamed from: b */
    public static void m6766b(SpannableStringBuilder spannableStringBuilder, int i, int i2, int i3, int i4, int i5) {
        if (i != i2) {
            int i6 = i5 | 33;
            boolean z = true;
            boolean z2 = (i & 1) != 0;
            boolean z3 = (i & 2) != 0;
            if (z2) {
                if (z3) {
                    spannableStringBuilder.setSpan(new StyleSpan(3), i3, i4, i6);
                } else {
                    spannableStringBuilder.setSpan(new StyleSpan(1), i3, i4, i6);
                }
            } else if (z3) {
                spannableStringBuilder.setSpan(new StyleSpan(2), i3, i4, i6);
            }
            if ((i & 4) == 0) {
                z = false;
            }
            if (z) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), i3, i4, i6);
            }
            if (!z && !z2 && !z3) {
                spannableStringBuilder.setSpan(new StyleSpan(0), i3, i4, i6);
            }
        }
    }

    /* renamed from: a */
    public final void m6768a(List<byte[]> list) {
        String str = "sans-serif";
        boolean z = false;
        if (list != null && list.size() == 1 && (list.get(0).length == 48 || list.get(0).length == 53)) {
            byte[] bArr = list.get(0);
            this.f15989p = bArr[24];
            this.f15990q = ((bArr[26] & Constants.UNKNOWN) << 24) | ((bArr[27] & Constants.UNKNOWN) << 16) | ((bArr[28] & Constants.UNKNOWN) << 8) | (bArr[29] & Constants.UNKNOWN);
            if ("Serif".equals(C4643i0.m6251a(bArr, 43, bArr.length - 43))) {
                str = "serif";
            }
            this.f15991r = str;
            this.f15993t = bArr[25] * 20;
            if ((bArr[0] & 32) != 0) {
                z = true;
            }
            this.f15988o = z;
            if (this.f15988o) {
                this.f15992s = ((bArr[11] & Constants.UNKNOWN) | ((bArr[10] & Constants.UNKNOWN) << 8)) / this.f15993t;
                this.f15992s = C4643i0.m6286a(this.f15992s, 0.0f, 0.95f);
                return;
            }
            this.f15992s = 0.85f;
            return;
        }
        this.f15989p = 0;
        this.f15990q = -1;
        this.f15991r = str;
        this.f15988o = false;
        this.f15992s = 0.85f;
    }

    @Override // p067e.p170j.p171a.p172a.p205s0.SimpleSubtitleDecoder
    /* renamed from: a */
    public Subtitle mo6694a(byte[] bArr, int i, boolean z) throws SubtitleDecoderException {
        this.f15987n.m6124a(bArr, i);
        String a = m6770a(this.f15987n);
        if (a.isEmpty()) {
            return Tx3gSubtitle.f15994c;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a);
        m6766b(spannableStringBuilder, this.f15989p, 0, 0, spannableStringBuilder.length(), ItemTouchHelper.ACTION_MODE_DRAG_MASK);
        m6772a(spannableStringBuilder, this.f15990q, -1, 0, spannableStringBuilder.length(), (int) ItemTouchHelper.ACTION_MODE_DRAG_MASK);
        m6771a(spannableStringBuilder, this.f15991r, "sans-serif", 0, spannableStringBuilder.length(), (int) ItemTouchHelper.ACTION_MODE_DRAG_MASK);
        float f = this.f15992s;
        while (this.f15987n.m6129a() >= 8) {
            int c = this.f15987n.m6120c();
            int i2 = this.f15987n.m6110i();
            int i3 = this.f15987n.m6110i();
            boolean z2 = true;
            if (i3 == f15985u) {
                if (this.f15987n.m6129a() < 2) {
                    z2 = false;
                }
                m6767a(z2);
                int A = this.f15987n.m6132A();
                for (int i4 = 0; i4 < A; i4++) {
                    m6769a(this.f15987n, spannableStringBuilder);
                }
            } else if (i3 == f15986v && this.f15988o) {
                if (this.f15987n.m6129a() < 2) {
                    z2 = false;
                }
                m6767a(z2);
                f = C4643i0.m6286a(this.f15987n.m6132A() / this.f15993t, 0.0f, 0.95f);
            }
            this.f15987n.m6115e(c + i2);
        }
        return new Tx3gSubtitle(new Cue(spannableStringBuilder, null, f, 0, 0, Float.MIN_VALUE, Integer.MIN_VALUE, Float.MIN_VALUE));
    }

    /* renamed from: a */
    public static String m6770a(ParsableByteArray vVar) throws SubtitleDecoderException {
        char e;
        m6767a(vVar.m6129a() >= 2);
        int A = vVar.m6132A();
        if (A == 0) {
            return "";
        }
        if (vVar.m6129a() < 2 || ((e = vVar.m6116e()) != 65279 && e != 65534)) {
            return vVar.m6127a(A, Charset.forName("UTF-8"));
        }
        return vVar.m6127a(A, Charset.forName("UTF-16"));
    }

    /* renamed from: a */
    public final void m6769a(ParsableByteArray vVar, SpannableStringBuilder spannableStringBuilder) throws SubtitleDecoderException {
        m6767a(vVar.m6129a() >= 12);
        int A = vVar.m6132A();
        int A2 = vVar.m6132A();
        vVar.m6113f(2);
        int u = vVar.m6098u();
        vVar.m6113f(1);
        int i = vVar.m6110i();
        m6766b(spannableStringBuilder, u, this.f15989p, A, A2, 0);
        m6772a(spannableStringBuilder, i, this.f15990q, A, A2, 0);
    }

    /* renamed from: a */
    public static void m6772a(SpannableStringBuilder spannableStringBuilder, int i, int i2, int i3, int i4, int i5) {
        if (i != i2) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan((i >>> 8) | ((i & 255) << 24)), i3, i4, i5 | 33);
        }
    }

    /* renamed from: a */
    public static void m6771a(SpannableStringBuilder spannableStringBuilder, String str, String str2, int i, int i2, int i3) {
        if (str != str2) {
            spannableStringBuilder.setSpan(new TypefaceSpan(str), i, i2, i3 | 33);
        }
    }

    /* renamed from: a */
    public static void m6767a(boolean z) throws SubtitleDecoderException {
        if (!z) {
            throw new SubtitleDecoderException("Unexpected subtitle format.");
        }
    }
}
