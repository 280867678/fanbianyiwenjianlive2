package e.j.a.a.s0.r;

import android.support.v7.widget.helper.ItemTouchHelper;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import com.flurry.android.Constants;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import e.j.a.a.s0.b;
import e.j.a.a.s0.c;
import e.j.a.a.s0.e;
import e.j.a.a.w0.i0;
import e.j.a.a.w0.v;
import java.nio.charset.Charset;
import java.util.List;

/* compiled from: Tx3gDecoder.java */
/* loaded from: classes.dex */
public final class a extends c {
    public static final int u = i0.b("styl");
    public static final int v = i0.b("tbox");
    public final v n = new v();
    public boolean o;
    public int p;
    public int q;
    public String r;
    public float s;
    public int t;

    public a(List<byte[]> list) {
        super("Tx3gDecoder");
        a(list);
    }

    public static void b(SpannableStringBuilder spannableStringBuilder, int i2, int i3, int i4, int i5, int i6) {
        if (i2 != i3) {
            int i7 = i6 | 33;
            boolean z = true;
            boolean z2 = (i2 & 1) != 0;
            boolean z3 = (i2 & 2) != 0;
            if (z2) {
                if (z3) {
                    spannableStringBuilder.setSpan(new StyleSpan(3), i4, i5, i7);
                } else {
                    spannableStringBuilder.setSpan(new StyleSpan(1), i4, i5, i7);
                }
            } else if (z3) {
                spannableStringBuilder.setSpan(new StyleSpan(2), i4, i5, i7);
            }
            if ((i2 & 4) == 0) {
                z = false;
            }
            if (z) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), i4, i5, i7);
            }
            if (!z && !z2 && !z3) {
                spannableStringBuilder.setSpan(new StyleSpan(0), i4, i5, i7);
            }
        }
    }

    public final void a(List<byte[]> list) {
        String str = "sans-serif";
        boolean z = false;
        if (list != null && list.size() == 1 && (list.get(0).length == 48 || list.get(0).length == 53)) {
            byte[] bArr = list.get(0);
            this.p = bArr[24];
            this.q = ((bArr[26] & Constants.UNKNOWN) << 24) | ((bArr[27] & Constants.UNKNOWN) << 16) | ((bArr[28] & Constants.UNKNOWN) << 8) | (bArr[29] & Constants.UNKNOWN);
            if ("Serif".equals(i0.a(bArr, 43, bArr.length - 43))) {
                str = "serif";
            }
            this.r = str;
            this.t = bArr[25] * 20;
            if ((bArr[0] & 32) != 0) {
                z = true;
            }
            this.o = z;
            if (this.o) {
                this.s = ((bArr[11] & Constants.UNKNOWN) | ((bArr[10] & Constants.UNKNOWN) << 8)) / this.t;
                this.s = i0.a(this.s, 0.0f, 0.95f);
                return;
            }
            this.s = 0.85f;
            return;
        }
        this.p = 0;
        this.q = -1;
        this.r = str;
        this.o = false;
        this.s = 0.85f;
    }

    @Override // e.j.a.a.s0.c
    public e a(byte[] bArr, int i2, boolean z) throws SubtitleDecoderException {
        this.n.a(bArr, i2);
        String a2 = a(this.n);
        if (a2.isEmpty()) {
            return b.f10536c;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a2);
        b(spannableStringBuilder, this.p, 0, 0, spannableStringBuilder.length(), ItemTouchHelper.ACTION_MODE_DRAG_MASK);
        a(spannableStringBuilder, this.q, -1, 0, spannableStringBuilder.length(), (int) ItemTouchHelper.ACTION_MODE_DRAG_MASK);
        a(spannableStringBuilder, this.r, "sans-serif", 0, spannableStringBuilder.length(), (int) ItemTouchHelper.ACTION_MODE_DRAG_MASK);
        float f2 = this.s;
        while (this.n.a() >= 8) {
            int c2 = this.n.c();
            int i3 = this.n.i();
            int i4 = this.n.i();
            boolean z2 = true;
            if (i4 == u) {
                if (this.n.a() < 2) {
                    z2 = false;
                }
                a(z2);
                int A = this.n.A();
                for (int i5 = 0; i5 < A; i5++) {
                    a(this.n, spannableStringBuilder);
                }
            } else if (i4 == v && this.o) {
                if (this.n.a() < 2) {
                    z2 = false;
                }
                a(z2);
                f2 = i0.a(this.n.A() / this.t, 0.0f, 0.95f);
            }
            this.n.e(c2 + i3);
        }
        return new b(new b(spannableStringBuilder, null, f2, 0, 0, Float.MIN_VALUE, Integer.MIN_VALUE, Float.MIN_VALUE));
    }

    public static String a(v vVar) throws SubtitleDecoderException {
        char e2;
        a(vVar.a() >= 2);
        int A = vVar.A();
        if (A == 0) {
            return "";
        }
        if (vVar.a() < 2 || ((e2 = vVar.e()) != 65279 && e2 != 65534)) {
            return vVar.a(A, Charset.forName("UTF-8"));
        }
        return vVar.a(A, Charset.forName("UTF-16"));
    }

    public final void a(v vVar, SpannableStringBuilder spannableStringBuilder) throws SubtitleDecoderException {
        a(vVar.a() >= 12);
        int A = vVar.A();
        int A2 = vVar.A();
        vVar.f(2);
        int u2 = vVar.u();
        vVar.f(1);
        int i2 = vVar.i();
        b(spannableStringBuilder, u2, this.p, A, A2, 0);
        a(spannableStringBuilder, i2, this.q, A, A2, 0);
    }

    public static void a(SpannableStringBuilder spannableStringBuilder, int i2, int i3, int i4, int i5, int i6) {
        if (i2 != i3) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan((i2 >>> 8) | ((i2 & 255) << 24)), i4, i5, i6 | 33);
        }
    }

    public static void a(SpannableStringBuilder spannableStringBuilder, String str, String str2, int i2, int i3, int i4) {
        if (str != str2) {
            spannableStringBuilder.setSpan(new TypefaceSpan(str), i2, i3, i4 | 33);
        }
    }

    public static void a(boolean z) throws SubtitleDecoderException {
        if (!z) {
            throw new SubtitleDecoderException("Unexpected subtitle format.");
        }
    }
}
