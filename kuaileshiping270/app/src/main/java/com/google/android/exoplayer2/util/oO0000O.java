package com.google.android.exoplayer2.util;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Typeface;
import androidx.annotation.Nullable;
import androidx.collection.LongSparseArray;
import com.google.android.exoplayer2.util.o0O00O0o;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public class oO0000O extends o0o0000 {
    @Nullable
    public o00OOO0O<Float, Float> Oooo;
    public final o0O000O Oooo0;
    public final o000OO00 Oooo0O0;
    public final o000O0O0 Oooo0OO;
    @Nullable
    public o00OOO0O<Integer, Integer> Oooo0o;
    @Nullable
    public o00OOO0O<Integer, Integer> Oooo0o0;
    @Nullable
    public o00OOO0O<Integer, Integer> Oooo0oO;
    @Nullable
    public o00OOO0O<Integer, Integer> Oooo0oo;
    @Nullable
    public o00OOO0O<Float, Float> OoooO;
    @Nullable
    public o00OOO0O<Float, Float> OoooO0;
    @Nullable
    public o00OOO0O<Float, Float> OoooO00;
    @Nullable
    public o00OOO0O<Float, Float> OoooO0O;
    @Nullable
    public o00OOO0O<Typeface, Typeface> OoooOO0;
    public final StringBuilder OooOoo0 = new StringBuilder(2);
    public final RectF OooOoo = new RectF();
    public final Matrix OooOooO = new Matrix();
    public final Paint OooOooo = new OooO00o(this, 1);
    public final Paint Oooo000 = new OooO0O0(this, 1);
    public final Map<o0O00OO, List<o00O0O0>> Oooo00O = new HashMap();
    public final LongSparseArray<String> Oooo00o = new LongSparseArray<>();

    /* loaded from: classes3.dex */
    public class OooO00o extends Paint {
        public OooO00o(oO0000O oo0000o, int i) {
            super(i);
            setStyle(Paint.Style.FILL);
        }
    }

    /* loaded from: classes3.dex */
    public class OooO0O0 extends Paint {
        public OooO0O0(oO0000O oo0000o, int i) {
            super(i);
            setStyle(Paint.Style.STROKE);
        }
    }

    /* loaded from: classes3.dex */
    public static /* synthetic */ class OooO0OO {
        public static final /* synthetic */ int[] OooO00o;

        static {
            int[] iArr = new int[o0O00O0o.OooO00o.values().length];
            OooO00o = iArr;
            try {
                iArr[o0O00O0o.OooO00o.LEFT_ALIGN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                OooO00o[o0O00O0o.OooO00o.RIGHT_ALIGN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                OooO00o[o0O00O0o.OooO00o.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public oO0000O(o000OO00 o000oo00, ooo0Oo0 ooo0oo0) {
        super(o000oo00, ooo0oo0);
        o0O0oo0o o0o0oo0o;
        o0O0oo0o o0o0oo0o2;
        o0oO0O0o o0oo0o0o;
        o0oO0O0o o0oo0o0o2;
        this.Oooo0O0 = o000oo00;
        this.Oooo0OO = ooo0oo0.OooO0O0();
        o0O000O OooO0Oo = ooo0oo0.OooOOoo().OooO00o();
        this.Oooo0 = OooO0Oo;
        OooO0Oo.OooO00o(this);
        OooO0o0(this.Oooo0);
        o0O0o0 OooOo00 = ooo0oo0.OooOo00();
        if (!(OooOo00 == null || (o0oo0o0o2 = OooOo00.OooO00o) == null)) {
            o00OOO0O<Integer, Integer> OooO00o2 = o0oo0o0o2.OooO00o();
            this.Oooo0o0 = OooO00o2;
            OooO00o2.OooO00o(this);
            OooO0o0(this.Oooo0o0);
        }
        if (!(OooOo00 == null || (o0oo0o0o = OooOo00.OooO0O0) == null)) {
            o00OOO0O<Integer, Integer> OooO00o3 = o0oo0o0o.OooO00o();
            this.Oooo0oO = OooO00o3;
            OooO00o3.OooO00o(this);
            OooO0o0(this.Oooo0oO);
        }
        if (!(OooOo00 == null || (o0o0oo0o2 = OooOo00.OooO0OO) == null)) {
            o00OOO0O<Float, Float> OooO00o4 = o0o0oo0o2.OooO00o();
            this.Oooo = OooO00o4;
            OooO00o4.OooO00o(this);
            OooO0o0(this.Oooo);
        }
        if (OooOo00 != null && (o0o0oo0o = OooOo00.OooO0Oo) != null) {
            o00OOO0O<Float, Float> OooO00o5 = o0o0oo0o.OooO00o();
            this.OoooO0 = OooO00o5;
            OooO00o5.OooO00o(this);
            OooO0o0(this.OoooO0);
        }
    }

    @Override // com.google.android.exoplayer2.util.o0o0000, com.google.android.exoplayer2.util.o00O0O0O
    public void OooO0Oo(RectF rectF, Matrix matrix, boolean z) {
        super.OooO0Oo(rectF, matrix, z);
        rectF.set(0.0f, 0.0f, this.Oooo0OO.OooO0O0().width(), this.Oooo0OO.OooO0O0().height());
    }

    @Override // com.google.android.exoplayer2.util.o0o0000, com.google.android.exoplayer2.util.o0oO0Ooo
    public <T> void OooO0oO(T t, @Nullable oOO0000<T> ooo0000) {
        super.OooO0oO(t, ooo0000);
        if (t == o00oOoo.OooO00o) {
            o00OOO0O<Integer, Integer> o00ooo0o = this.Oooo0o;
            if (o00ooo0o != null) {
                OooOooo(o00ooo0o);
            }
            if (ooo0000 == null) {
                this.Oooo0o = null;
                return;
            }
            o0O000Oo o0o000oo = new o0O000Oo(ooo0000);
            this.Oooo0o = o0o000oo;
            o0o000oo.OooO00o(this);
            OooO0o0(this.Oooo0o);
        } else if (t == o00oOoo.OooO0O0) {
            o00OOO0O<Integer, Integer> o00ooo0o2 = this.Oooo0oo;
            if (o00ooo0o2 != null) {
                OooOooo(o00ooo0o2);
            }
            if (ooo0000 == null) {
                this.Oooo0oo = null;
                return;
            }
            o0O000Oo o0o000oo2 = new o0O000Oo(ooo0000);
            this.Oooo0oo = o0o000oo2;
            o0o000oo2.OooO00o(this);
            OooO0o0(this.Oooo0oo);
        } else if (t == o00oOoo.OooOOoo) {
            o00OOO0O<Float, Float> o00ooo0o3 = this.OoooO00;
            if (o00ooo0o3 != null) {
                OooOooo(o00ooo0o3);
            }
            if (ooo0000 == null) {
                this.OoooO00 = null;
                return;
            }
            o0O000Oo o0o000oo3 = new o0O000Oo(ooo0000);
            this.OoooO00 = o0o000oo3;
            o0o000oo3.OooO00o(this);
            OooO0o0(this.OoooO00);
        } else if (t == o00oOoo.OooOo00) {
            o00OOO0O<Float, Float> o00ooo0o4 = this.OoooO0O;
            if (o00ooo0o4 != null) {
                OooOooo(o00ooo0o4);
            }
            if (ooo0000 == null) {
                this.OoooO0O = null;
                return;
            }
            o0O000Oo o0o000oo4 = new o0O000Oo(ooo0000);
            this.OoooO0O = o0o000oo4;
            o0o000oo4.OooO00o(this);
            OooO0o0(this.OoooO0O);
        } else if (t == o00oOoo.Oooo000) {
            o00OOO0O<Float, Float> o00ooo0o5 = this.OoooO;
            if (o00ooo0o5 != null) {
                OooOooo(o00ooo0o5);
            }
            if (ooo0000 == null) {
                this.OoooO = null;
                return;
            }
            o0O000Oo o0o000oo5 = new o0O000Oo(ooo0000);
            this.OoooO = o0o000oo5;
            o0o000oo5.OooO00o(this);
            OooO0o0(this.OoooO);
        } else if (t == o00oOoo.Oooo0o) {
            o00OOO0O<Typeface, Typeface> o00ooo0o6 = this.OoooOO0;
            if (o00ooo0o6 != null) {
                OooOooo(o00ooo0o6);
            }
            if (ooo0000 == null) {
                this.OoooOO0 = null;
                return;
            }
            o0O000Oo o0o000oo6 = new o0O000Oo(ooo0000);
            this.OoooOO0 = o0o000oo6;
            o0o000oo6.OooO00o(this);
            OooO0o0(this.OoooOO0);
        }
    }

    @Override // com.google.android.exoplayer2.util.o0o0000
    public void OooOOo(Canvas canvas, Matrix matrix, int i) {
        canvas.save();
        if (!this.Oooo0O0.o00O0O()) {
            canvas.concat(matrix);
        }
        o0O00O0o OooO0oo = this.Oooo0.OooO0oo();
        o0O00O o0o00o = this.Oooo0OO.OooO0oO().get(OooO0oo.OooO0O0);
        if (o0o00o == null) {
            canvas.restore();
            return;
        }
        o00OOO0O<Integer, Integer> o00ooo0o = this.Oooo0o;
        if (o00ooo0o != null) {
            this.OooOooo.setColor(o00ooo0o.OooO0oo().intValue());
        } else {
            o00OOO0O<Integer, Integer> o00ooo0o2 = this.Oooo0o0;
            if (o00ooo0o2 != null) {
                this.OooOooo.setColor(o00ooo0o2.OooO0oo().intValue());
            } else {
                this.OooOooo.setColor(OooO0oo.OooO0oo);
            }
        }
        o00OOO0O<Integer, Integer> o00ooo0o3 = this.Oooo0oo;
        if (o00ooo0o3 != null) {
            this.Oooo000.setColor(o00ooo0o3.OooO0oo().intValue());
        } else {
            o00OOO0O<Integer, Integer> o00ooo0o4 = this.Oooo0oO;
            if (o00ooo0o4 != null) {
                this.Oooo000.setColor(o00ooo0o4.OooO0oo().intValue());
            } else {
                this.Oooo000.setColor(OooO0oo.OooO);
            }
        }
        int intValue = ((this.OooOo0O.OooO0oo() == null ? 100 : this.OooOo0O.OooO0oo().OooO0oo().intValue()) * 255) / 100;
        this.OooOooo.setAlpha(intValue);
        this.Oooo000.setAlpha(intValue);
        o00OOO0O<Float, Float> o00ooo0o5 = this.OoooO00;
        if (o00ooo0o5 != null) {
            this.Oooo000.setStrokeWidth(o00ooo0o5.OooO0oo().floatValue());
        } else {
            o00OOO0O<Float, Float> o00ooo0o6 = this.Oooo;
            if (o00ooo0o6 != null) {
                this.Oooo000.setStrokeWidth(o00ooo0o6.OooO0oo().floatValue());
            } else {
                this.Oooo000.setStrokeWidth(OooO0oo.OooOO0 * oOo00o00.OooO0o0() * oOo00o00.OooO0oO(matrix));
            }
        }
        if (this.Oooo0O0.o00O0O()) {
            OoooOO0(OooO0oo, matrix, o0o00o, canvas);
        } else {
            o000oOoO(OooO0oo, o0o00o, canvas);
        }
        canvas.restore();
    }

    public final void Oooo(o0O00OO o0o00oo, Matrix matrix, float f, o0O00O0o o0o00o0o, Canvas canvas) {
        List<o00O0O0> OoooOOO = OoooOOO(o0o00oo);
        for (int i = 0; i < OoooOOO.size(); i++) {
            Path path = OoooOOO.get(i).getPath();
            path.computeBounds(this.OooOoo, false);
            this.OooOooO.set(matrix);
            this.OooOooO.preTranslate(0.0f, (-o0o00o0o.OooO0oO) * oOo00o00.OooO0o0());
            this.OooOooO.preScale(f, f);
            path.transform(this.OooOooO);
            if (o0o00o0o.OooOO0O) {
                OoooO0O(path, this.OooOooo, canvas);
                OoooO0O(path, this.Oooo000, canvas);
            } else {
                OoooO0O(path, this.Oooo000, canvas);
                OoooO0O(path, this.OooOooo, canvas);
            }
        }
    }

    public final void Oooo0o(o0O00O0o.OooO00o oooO00o, Canvas canvas, float f) {
        int i = OooO0OO.OooO00o[oooO00o.ordinal()];
        if (i == 2) {
            canvas.translate(-f, 0.0f);
        } else if (i == 3) {
            canvas.translate((-f) / 2.0f, 0.0f);
        }
    }

    public final String Oooo0oO(String str, int i) {
        int codePointAt = str.codePointAt(i);
        int charCount = Character.charCount(codePointAt) + i;
        while (charCount < str.length()) {
            int codePointAt2 = str.codePointAt(charCount);
            if (!OoooOoo(codePointAt2)) {
                break;
            }
            charCount += Character.charCount(codePointAt2);
            codePointAt = (codePointAt * 31) + codePointAt2;
        }
        long j = codePointAt;
        if (this.Oooo00o.containsKey(j)) {
            return this.Oooo00o.get(j);
        }
        this.OooOoo0.setLength(0);
        while (i < charCount) {
            int codePointAt3 = str.codePointAt(i);
            this.OooOoo0.appendCodePoint(codePointAt3);
            i += Character.charCount(codePointAt3);
        }
        String sb = this.OooOoo0.toString();
        this.Oooo00o.put(j, sb);
        return sb;
    }

    public final void Oooo0oo(String str, Paint paint, Canvas canvas) {
        if (paint.getColor() != 0) {
            if (paint.getStyle() != Paint.Style.STROKE || paint.getStrokeWidth() != 0.0f) {
                canvas.drawText(str, 0, str.length(), 0.0f, 0.0f, paint);
            }
        }
    }

    public final void OoooO(String str, o0O00O0o o0o00o0o, Matrix matrix, o0O00O o0o00o, Canvas canvas, float f, float f2) {
        float floatValue;
        for (int i = 0; i < str.length(); i++) {
            o0O00OO o0o00oo = this.Oooo0OO.OooO0OO().get(o0O00OO.OooO0OO(str.charAt(i), o0o00o.OooO00o(), o0o00o.OooO0OO()));
            if (o0o00oo != null) {
                Oooo(o0o00oo, matrix, f2, o0o00o0o, canvas);
                float OooO0O02 = ((float) o0o00oo.OooO0O0()) * f2 * oOo00o00.OooO0o0() * f;
                float f3 = o0o00o0o.OooO0o0 / 10.0f;
                o00OOO0O<Float, Float> o00ooo0o = this.OoooO0O;
                if (o00ooo0o != null) {
                    floatValue = o00ooo0o.OooO0oo().floatValue();
                } else {
                    o00OOO0O<Float, Float> o00ooo0o2 = this.OoooO0;
                    if (o00ooo0o2 != null) {
                        floatValue = o00ooo0o2.OooO0oo().floatValue();
                    }
                    canvas.translate(OooO0O02 + (f3 * f), 0.0f);
                }
                f3 += floatValue;
                canvas.translate(OooO0O02 + (f3 * f), 0.0f);
            }
        }
    }

    public final void OoooO0(String str, o0O00O0o o0o00o0o, Canvas canvas, float f) {
        int i = 0;
        while (i < str.length()) {
            String Oooo0oO = Oooo0oO(str, i);
            i += Oooo0oO.length();
            OoooO00(Oooo0oO, o0o00o0o, canvas);
            canvas.translate(this.OooOooo.measureText(Oooo0oO) + f, 0.0f);
        }
    }

    public final void OoooO00(String str, o0O00O0o o0o00o0o, Canvas canvas) {
        if (o0o00o0o.OooOO0O) {
            Oooo0oo(str, this.OooOooo, canvas);
            Oooo0oo(str, this.Oooo000, canvas);
            return;
        }
        Oooo0oo(str, this.Oooo000, canvas);
        Oooo0oo(str, this.OooOooo, canvas);
    }

    public final void OoooO0O(Path path, Paint paint, Canvas canvas) {
        if (paint.getColor() != 0) {
            if (paint.getStyle() != Paint.Style.STROKE || paint.getStrokeWidth() != 0.0f) {
                canvas.drawPath(path, paint);
            }
        }
    }

    public final void OoooOO0(o0O00O0o o0o00o0o, Matrix matrix, o0O00O o0o00o, Canvas canvas) {
        float f;
        o00OOO0O<Float, Float> o00ooo0o = this.OoooO;
        if (o00ooo0o != null) {
            f = o00ooo0o.OooO0oo().floatValue();
        } else {
            f = o0o00o0o.OooO0OO;
        }
        float f2 = f / 100.0f;
        float OooO0oO = oOo00o00.OooO0oO(matrix);
        String str = o0o00o0o.OooO00o;
        float OooO0o0 = o0o00o0o.OooO0o * oOo00o00.OooO0o0();
        List<String> OoooOo0 = OoooOo0(str);
        int size = OoooOo0.size();
        for (int i = 0; i < size; i++) {
            String str2 = OoooOo0.get(i);
            float OoooOOo = OoooOOo(str2, o0o00o, f2, OooO0oO);
            canvas.save();
            Oooo0o(o0o00o0o.OooO0Oo, canvas, OoooOOo);
            canvas.translate(0.0f, (i * OooO0o0) - (((size - 1) * OooO0o0) / 2.0f));
            OoooO(str2, o0o00o0o, matrix, o0o00o, canvas, OooO0oO, f2);
            canvas.restore();
        }
    }

    public final List<o00O0O0> OoooOOO(o0O00OO o0o00oo) {
        if (this.Oooo00O.containsKey(o0o00oo)) {
            return this.Oooo00O.get(o0o00oo);
        }
        List<o0OOO0> OooO00o2 = o0o00oo.OooO00o();
        int size = OooO00o2.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            arrayList.add(new o00O0O0(this.Oooo0O0, this, OooO00o2.get(i)));
        }
        this.Oooo00O.put(o0o00oo, arrayList);
        return arrayList;
    }

    public final float OoooOOo(String str, o0O00O o0o00o, float f, float f2) {
        float f3 = 0.0f;
        for (int i = 0; i < str.length(); i++) {
            o0O00OO o0o00oo = this.Oooo0OO.OooO0OO().get(o0O00OO.OooO0OO(str.charAt(i), o0o00o.OooO00o(), o0o00o.OooO0OO()));
            if (o0o00oo != null) {
                f3 = (float) (f3 + (o0o00oo.OooO0O0() * f * oOo00o00.OooO0o0() * f2));
            }
        }
        return f3;
    }

    public final List<String> OoooOo0(String str) {
        return Arrays.asList(str.replaceAll("\r\n", "\r").replaceAll("\n", "\r").split("\r"));
    }

    @Nullable
    public final Typeface OoooOoO(o0O00O o0o00o) {
        Typeface OooO0oo;
        o00OOO0O<Typeface, Typeface> o00ooo0o = this.OoooOO0;
        if (o00ooo0o != null && (OooO0oo = o00ooo0o.OooO0oo()) != null) {
            return OooO0oo;
        }
        Typeface Oooo00O = this.Oooo0O0.Oooo00O(o0o00o.OooO00o(), o0o00o.OooO0OO());
        return Oooo00O != null ? Oooo00O : o0o00o.OooO0Oo();
    }

    public final boolean OoooOoo(int i) {
        return Character.getType(i) == 16 || Character.getType(i) == 27 || Character.getType(i) == 6 || Character.getType(i) == 28 || Character.getType(i) == 19;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x008b A[LOOP:0: B:19:0x0089->B:20:0x008b, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void o000oOoO(com.google.android.exoplayer2.util.o0O00O0o r8, com.google.android.exoplayer2.util.o0O00O r9, android.graphics.Canvas r10) {
        /*
            r7 = this;
            android.graphics.Typeface r9 = r7.OoooOoO(r9)
            if (r9 != 0) goto L7
            return
        L7:
            java.lang.String r0 = r8.OooO00o
            com.google.android.exoplayer2.util.o000OO00 r1 = r7.Oooo0O0
            com.google.android.exoplayer2.util.o00O00OO r1 = r1.Oooo000()
            if (r1 != 0) goto Lc3
            android.graphics.Paint r1 = r7.OooOooo
            r1.setTypeface(r9)
            com.google.android.exoplayer2.util.o00OOO0O<java.lang.Float, java.lang.Float> r9 = r7.OoooO
            if (r9 == 0) goto L25
            java.lang.Object r9 = r9.OooO0oo()
            java.lang.Float r9 = (java.lang.Float) r9
            float r9 = r9.floatValue()
            goto L27
        L25:
            float r9 = r8.OooO0OO
        L27:
            android.graphics.Paint r1 = r7.OooOooo
            float r2 = com.google.android.exoplayer2.util.oOo00o00.OooO0o0()
            float r2 = r2 * r9
            r1.setTextSize(r2)
            android.graphics.Paint r1 = r7.Oooo000
            android.graphics.Paint r2 = r7.OooOooo
            android.graphics.Typeface r2 = r2.getTypeface()
            r1.setTypeface(r2)
            android.graphics.Paint r1 = r7.Oooo000
            android.graphics.Paint r2 = r7.OooOooo
            float r2 = r2.getTextSize()
            r1.setTextSize(r2)
            float r1 = r8.OooO0o
            float r2 = com.google.android.exoplayer2.util.oOo00o00.OooO0o0()
            float r1 = r1 * r2
            int r2 = r8.OooO0o0
            float r2 = (float) r2
            r3 = 1092616192(0x41200000, float:10.0)
            float r2 = r2 / r3
            com.google.android.exoplayer2.util.o00OOO0O<java.lang.Float, java.lang.Float> r3 = r7.OoooO0O
            if (r3 == 0) goto L66
            java.lang.Object r3 = r3.OooO0oo()
            java.lang.Float r3 = (java.lang.Float) r3
            float r3 = r3.floatValue()
        L64:
            float r2 = r2 + r3
            goto L75
        L66:
            com.google.android.exoplayer2.util.o00OOO0O<java.lang.Float, java.lang.Float> r3 = r7.OoooO0
            if (r3 == 0) goto L75
            java.lang.Object r3 = r3.OooO0oo()
            java.lang.Float r3 = (java.lang.Float) r3
            float r3 = r3.floatValue()
            goto L64
        L75:
            float r3 = com.google.android.exoplayer2.util.oOo00o00.OooO0o0()
            float r2 = r2 * r3
            float r2 = r2 * r9
            r9 = 1120403456(0x42c80000, float:100.0)
            float r2 = r2 / r9
            java.util.List r9 = r7.OoooOo0(r0)
            int r0 = r9.size()
            r3 = 0
        L89:
            if (r3 >= r0) goto Lc2
            java.lang.Object r4 = r9.get(r3)
            java.lang.String r4 = (java.lang.String) r4
            android.graphics.Paint r5 = r7.Oooo000
            float r5 = r5.measureText(r4)
            int r6 = r4.length()
            int r6 = r6 + (-1)
            float r6 = (float) r6
            float r6 = r6 * r2
            float r5 = r5 + r6
            r10.save()
            com.google.android.exoplayer2.util.o0O00O0o$OooO00o r6 = r8.OooO0Oo
            r7.Oooo0o(r6, r10, r5)
            int r5 = r0 + (-1)
            float r5 = (float) r5
            float r5 = r5 * r1
            r6 = 1073741824(0x40000000, float:2.0)
            float r5 = r5 / r6
            float r6 = (float) r3
            float r6 = r6 * r1
            float r6 = r6 - r5
            r5 = 0
            r10.translate(r5, r6)
            r7.OoooO0(r4, r8, r10, r2)
            r10.restore()
            int r3 = r3 + 1
            goto L89
        Lc2:
            return
        Lc3:
            java.lang.String r8 = r7.getName()
            r1.OooO00o(r8, r0)
            r8 = 0
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.util.oO0000O.o000oOoO(com.google.android.exoplayer2.util.o0O00O0o, com.google.android.exoplayer2.util.o0O00O, android.graphics.Canvas):void");
    }
}
