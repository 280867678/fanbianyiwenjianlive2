package com.google.android.exoplayer2.text.tx3g;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.SimpleSubtitleDecoder;
import com.google.android.exoplayer2.text.Subtitle;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import com.google.common.base.Charsets;
import java.util.List;

/* loaded from: classes.dex */
public final class Tx3gDecoder extends SimpleSubtitleDecoder {

    /* renamed from: o */
    public final ParsableByteArray f18354o = new ParsableByteArray();

    /* renamed from: p */
    public final boolean f18355p;

    /* renamed from: q */
    public final int f18356q;

    /* renamed from: r */
    public final int f18357r;

    /* renamed from: s */
    public final String f18358s;

    /* renamed from: t */
    public final float f18359t;

    /* renamed from: u */
    public final int f18360u;

    public Tx3gDecoder(List<byte[]> list) {
        super("Tx3gDecoder");
        String str = "sans-serif";
        boolean z = true;
        if (list.size() == 1 && (list.get(0).length == 48 || list.get(0).length == 53)) {
            byte[] bArr = list.get(0);
            this.f18356q = bArr[24];
            this.f18357r = ((bArr[26] & 255) << 24) | ((bArr[27] & 255) << 16) | ((bArr[28] & 255) << 8) | (bArr[29] & 255);
            this.f18358s = "Serif".equals(Util.m25319a(bArr, 43, bArr.length - 43)) ? "serif" : str;
            this.f18360u = bArr[25] * 20;
            this.f18355p = (bArr[0] & 32) == 0 ? false : z;
            if (this.f18355p) {
                this.f18359t = Util.m25364a(((bArr[11] & 255) | ((bArr[10] & 255) << 8)) / this.f18360u, 0.0f, 0.95f);
            } else {
                this.f18359t = 0.85f;
            }
        } else {
            this.f18356q = 0;
            this.f18357r = -1;
            this.f18358s = str;
            this.f18355p = false;
            this.f18359t = 0.85f;
            this.f18360u = -1;
        }
    }

    /* renamed from: b */
    public static void m26702b(SpannableStringBuilder spannableStringBuilder, int i, int i2, int i3, int i4, int i5) {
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

    @Override // com.google.android.exoplayer2.text.SimpleSubtitleDecoder
    /* renamed from: a */
    public Subtitle mo26623a(byte[] bArr, int i, boolean z) throws SubtitleDecoderException {
        this.f18354o.m25510a(bArr, i);
        String a = m26705a(this.f18354o);
        if (a.isEmpty()) {
            return Tx3gSubtitle.f18361a;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a);
        m26702b(spannableStringBuilder, this.f18356q, 0, 0, spannableStringBuilder.length(), 16711680);
        m26707a(spannableStringBuilder, this.f18357r, -1, 0, spannableStringBuilder.length(), 16711680);
        m26706a(spannableStringBuilder, this.f18358s, 0, spannableStringBuilder.length());
        float f = this.f18359t;
        while (this.f18354o.m25516a() >= 8) {
            int d = this.f18354o.m25504d();
            int j = this.f18354o.m25494j();
            int j2 = this.f18354o.m25494j();
            boolean z2 = true;
            if (j2 == 1937013100) {
                if (this.f18354o.m25516a() < 2) {
                    z2 = false;
                }
                m26703a(z2);
                int C = this.f18354o.m25518C();
                for (int i2 = 0; i2 < C; i2++) {
                    m26704a(this.f18354o, spannableStringBuilder);
                }
            } else if (j2 == 1952608120 && this.f18355p) {
                if (this.f18354o.m25516a() < 2) {
                    z2 = false;
                }
                m26703a(z2);
                f = Util.m25364a(this.f18354o.m25518C() / this.f18360u, 0.0f, 0.95f);
            }
            this.f18354o.m25499f(d + j);
        }
        return new Tx3gSubtitle(new Cue.Builder().m26970a(spannableStringBuilder).m26974a(f, 0).m26973a(0).m26976a());
    }

    /* renamed from: a */
    public static String m26705a(ParsableByteArray parsableByteArray) throws SubtitleDecoderException {
        char f;
        m26703a(parsableByteArray.m25516a() >= 2);
        int C = parsableByteArray.m25518C();
        if (C == 0) {
            return "";
        }
        if (parsableByteArray.m25516a() < 2 || ((f = parsableByteArray.m25500f()) != 65279 && f != 65534)) {
            return parsableByteArray.m25513a(C, Charsets.f24390c);
        }
        return parsableByteArray.m25513a(C, Charsets.f24393f);
    }

    /* renamed from: a */
    public final void m26704a(ParsableByteArray parsableByteArray, SpannableStringBuilder spannableStringBuilder) throws SubtitleDecoderException {
        int i;
        m26703a(parsableByteArray.m25516a() >= 12);
        int C = parsableByteArray.m25518C();
        int C2 = parsableByteArray.m25518C();
        parsableByteArray.m25497g(2);
        int w = parsableByteArray.m25481w();
        parsableByteArray.m25497g(1);
        int j = parsableByteArray.m25494j();
        if (C2 > spannableStringBuilder.length()) {
            int length = spannableStringBuilder.length();
            StringBuilder sb = new StringBuilder(68);
            sb.append("Truncating styl end (");
            sb.append(C2);
            sb.append(") to cueText.length() (");
            sb.append(length);
            sb.append(").");
            Log.m25592d("Tx3gDecoder", sb.toString());
            i = spannableStringBuilder.length();
        } else {
            i = C2;
        }
        if (C >= i) {
            StringBuilder sb2 = new StringBuilder(60);
            sb2.append("Ignoring styl with start (");
            sb2.append(C);
            sb2.append(") >= end (");
            sb2.append(i);
            sb2.append(").");
            Log.m25592d("Tx3gDecoder", sb2.toString());
            return;
        }
        int i2 = i;
        m26702b(spannableStringBuilder, w, this.f18356q, C, i2, 0);
        m26707a(spannableStringBuilder, j, this.f18357r, C, i2, 0);
    }

    /* renamed from: a */
    public static void m26707a(SpannableStringBuilder spannableStringBuilder, int i, int i2, int i3, int i4, int i5) {
        if (i != i2) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan((i >>> 8) | ((i & 255) << 24)), i3, i4, i5 | 33);
        }
    }

    /* renamed from: a */
    public static void m26706a(SpannableStringBuilder spannableStringBuilder, String str, int i, int i2) {
        if (str != "sans-serif") {
            spannableStringBuilder.setSpan(new TypefaceSpan(str), i, i2, 16711713);
        }
    }

    /* renamed from: a */
    public static void m26703a(boolean z) throws SubtitleDecoderException {
        if (!z) {
            throw new SubtitleDecoderException("Unexpected subtitle format.");
        }
    }
}
