package tencent.p588s6;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import android.util.Log;
import com.shuyu.gsyvideoplayer.utils.NeuQuant;
import java.util.List;
import tencent.p060b9.C1048c;
import tencent.p340k6.Cue;
import tencent.p340k6.SimpleSubtitleDecoder;
import tencent.p340k6.Subtitle;
import tencent.p340k6.SubtitleDecoderException;
import tencent.p774y6.C6958m0;
import tencent.p774y6.ParsableByteArray;

/* renamed from: tencent.s6.a */
/* loaded from: classes.dex */
public final class Tx3gDecoder extends SimpleSubtitleDecoder {

    /* renamed from: n */
    public final ParsableByteArray f20121n = new ParsableByteArray();

    /* renamed from: o */
    public final boolean f20122o;

    /* renamed from: p */
    public final int f20123p;

    /* renamed from: q */
    public final int f20124q;

    /* renamed from: r */
    public final String f20125r;

    /* renamed from: s */
    public final float f20126s;

    /* renamed from: t */
    public final int f20127t;

    public Tx3gDecoder(List<byte[]> list) {
        super("Tx3gDecoder");
        String str = "sans-serif";
        boolean z = true;
        if (list.size() == 1 && (list.get(0).length == 48 || list.get(0).length == 53)) {
            byte[] bArr = list.get(0);
            this.f20123p = bArr[24];
            this.f20124q = ((bArr[26] & 255) << 24) | ((bArr[27] & 255) << 16) | ((bArr[28] & 255) << 8) | (bArr[29] & 255);
            this.f20125r = "Serif".equals(C6958m0.m613p(bArr, 43, bArr.length - 43)) ? "serif" : str;
            int i = bArr[25] * 20;
            this.f20127t = i;
            z = (bArr[0] & 32) == 0 ? false : z;
            this.f20122o = z;
            if (z) {
                this.f20126s = C6958m0.m621h(((bArr[11] & 255) | ((bArr[10] & 255) << 8)) / i, 0.0f, 0.95f);
            } else {
                this.f20126s = 0.85f;
            }
        } else {
            this.f20123p = 0;
            this.f20124q = -1;
            this.f20125r = str;
            this.f20122o = false;
            this.f20126s = 0.85f;
            this.f20127t = -1;
        }
    }

    /* renamed from: k */
    public static void m3581k(boolean z) {
        if (!z) {
            throw new SubtitleDecoderException("Unexpected subtitle format.");
        }
    }

    /* renamed from: l */
    public static void m3580l(SpannableStringBuilder spannableStringBuilder, int i, int i2, int i3, int i4, int i5) {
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

    /* JADX WARN: Multi-variable type inference failed */
    @Override // tencent.p340k6.SimpleSubtitleDecoder
    /* renamed from: j */
    public Subtitle mo3397j(byte[] bArr, int i, boolean z) {
        String str;
        int i2;
        int i3;
        ParsableByteArray b0Var = this.f20121n;
        b0Var.f26283a = bArr;
        b0Var.f26285c = i;
        int i4 = 0;
        b0Var.f26284b = 0;
        int i5 = 2;
        int i6 = 1;
        m3581k(b0Var.m730a() >= 2);
        int y = b0Var.m706y();
        if (y == 0) {
            str = "";
        } else {
            if (b0Var.m730a() >= 2) {
                byte[] bArr2 = b0Var.f26283a;
                int i7 = b0Var.f26284b;
                char c = (char) ((bArr2[i7 + 1] & 255) | ((bArr2[i7] & 255) << 8));
                if (c == 65279 || c == 65534) {
                    str = b0Var.m713r(y, C1048c.f5978e);
                }
            }
            str = b0Var.m713r(y, C1048c.f5976c);
        }
        if (str.isEmpty()) {
            return Tx3gSubtitle.f20128b;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        m3580l(spannableStringBuilder, this.f20123p, 0, 0, spannableStringBuilder.length(), 16711680);
        int i8 = this.f20124q;
        int length = spannableStringBuilder.length();
        if (i8 != -1) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan((i8 >>> 8) | ((i8 & NeuQuant.maxnetpos) << 24)), 0, length, 16711713);
        }
        String str2 = this.f20125r;
        int length2 = spannableStringBuilder.length();
        if (str2 != "sans-serif") {
            spannableStringBuilder.setSpan(new TypefaceSpan(str2), 0, length2, 16711713);
        }
        float f = this.f20126s;
        for (int i9 = 8; this.f20121n.m730a() >= i9; i9 = 8) {
            ParsableByteArray b0Var2 = this.f20121n;
            int i10 = b0Var2.f26284b;
            int f2 = b0Var2.m725f();
            int f3 = this.f20121n.m725f();
            if (f3 == 1937013100) {
                m3581k(this.f20121n.m730a() >= i5 ? i6 : i4);
                int y2 = this.f20121n.m706y();
                int i11 = i4;
                while (i11 < y2) {
                    ParsableByteArray b0Var3 = this.f20121n;
                    m3581k(b0Var3.m730a() >= 12 ? i6 : i4);
                    int y3 = b0Var3.m706y();
                    int y4 = b0Var3.m706y();
                    b0Var3.m731F(i5);
                    int t = b0Var3.m711t();
                    b0Var3.m731F(i6);
                    int f4 = b0Var3.m725f();
                    if (y4 > spannableStringBuilder.length()) {
                        int length3 = spannableStringBuilder.length();
                        StringBuilder sb = new StringBuilder(68);
                        sb.append("Truncating styl end (");
                        sb.append(y4);
                        sb.append(") to cueText.length() (");
                        sb.append(length3);
                        sb.append(").");
                        Log.w("Tx3gDecoder", sb.toString());
                        y4 = spannableStringBuilder.length();
                    }
                    int i12 = y4;
                    if (y3 >= i12) {
                        StringBuilder sb2 = new StringBuilder(60);
                        sb2.append("Ignoring styl with start (");
                        sb2.append(y3);
                        sb2.append(") >= end (");
                        sb2.append(i12);
                        sb2.append(").");
                        Log.w("Tx3gDecoder", sb2.toString());
                        i3 = i11;
                    } else {
                        i3 = i11;
                        m3580l(spannableStringBuilder, t, this.f20123p, y3, i12, 0);
                        if (f4 != this.f20124q) {
                            spannableStringBuilder.setSpan(new ForegroundColorSpan((f4 >>> 8) | ((f4 & NeuQuant.maxnetpos) << 24)), y3, i12, 33);
                        }
                    }
                    i11 = i3 + 1;
                    i4 = 0;
                    i5 = 2;
                    i6 = 1;
                }
                i2 = i5;
            } else if (f3 != 1952608120 || !this.f20122o) {
                i2 = 2;
            } else {
                i2 = 2;
                m3581k(this.f20121n.m730a() >= 2);
                f = C6958m0.m621h(this.f20121n.m706y() / this.f20127t, 0.0f, 0.95f);
            }
            this.f20121n.m732E(i10 + f2);
            i5 = i2;
            i4 = 0;
            i6 = 1;
        }
        return new Tx3gSubtitle(new Cue(spannableStringBuilder, null, null, null, f, 0, 0, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, false, -16777216, Integer.MIN_VALUE, 0.0f, null));
    }
}
