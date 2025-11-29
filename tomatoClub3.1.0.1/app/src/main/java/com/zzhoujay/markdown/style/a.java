package com.zzhoujay.markdown.style;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.style.LineHeightSpan;
import android.text.style.ReplacementSpan;
import android.util.Pair;
import java.util.ArrayList;
import java.util.List;

/* compiled from: CodeBlockSpan.java */
/* loaded from: classes2.dex */
public class a extends ReplacementSpan implements LineHeightSpan {
    private int a;
    private Drawable b;
    private int c;
    private int d;
    private CharSequence[] e;
    private List<Pair<Integer, Integer>> f;

    public a(int i, int i2, CharSequence... charSequenceArr) {
        this.a = i;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i2);
        gradientDrawable.setCornerRadius(10.0f);
        this.b = gradientDrawable;
        this.e = charSequenceArr;
    }

    private int a(CharSequence charSequence, int i, int i2, Paint paint) {
        int i3 = i;
        while (paint.measureText(charSequence, i, i3) < this.a - 60 && (i3 = i3 + 1) <= i2) {
        }
        return i3 - 1;
    }

    private List<Pair<Integer, Integer>> b(CharSequence charSequence, int i, int i2, Paint paint) {
        ArrayList arrayList = new ArrayList();
        int a = a(charSequence, i, i2, paint);
        arrayList.add(new Pair(Integer.valueOf(i), Integer.valueOf(a)));
        int i3 = a;
        while (a < i2) {
            int i4 = i3 + a;
            int a2 = a(charSequence, a, i2, i4 - 4, i4 + 4, paint);
            i3 = a2 - a;
            arrayList.add(new Pair(Integer.valueOf(a), Integer.valueOf(a2)));
            a = a2;
        }
        return arrayList;
    }

    @Override // android.text.style.LineHeightSpan
    public void chooseHeight(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
        int size = this.f.size();
        int i5 = fontMetricsInt.bottom;
        int i6 = fontMetricsInt.top;
        this.d = i5 - i6;
        this.c = -i6;
        fontMetricsInt.ascent = i6;
        fontMetricsInt.bottom = i5 + (size * this.d);
        fontMetricsInt.descent = fontMetricsInt.bottom;
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        int i6 = (int) f;
        this.b.setBounds(i6, i3, this.a + i6, i5);
        this.b.draw(canvas);
        float f2 = f + 30.0f;
        int i7 = this.c + (this.d / 2) + i3;
        int i8 = 0;
        for (Pair<Integer, Integer> pair : this.f) {
            CharSequence charSequence2 = this.e[i8];
            canvas.drawText(charSequence2, ((Integer) pair.first).intValue(), ((Integer) pair.second).intValue(), f2 + 30.0f, i7, paint);
            if (((Integer) pair.second).intValue() >= charSequence2.length()) {
                i8++;
            }
            i7 += this.d;
        }
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        CharSequence[] charSequenceArr;
        if (fontMetricsInt != null && this.f == null) {
            this.f = new ArrayList();
            for (CharSequence charSequence2 : this.e) {
                this.f.addAll(b(charSequence2, 0, charSequence2.length(), paint));
            }
        }
        return this.a;
    }

    private int a(CharSequence charSequence, int i, int i2, int i3, int i4, Paint paint) {
        if (i3 > i2) {
            return i2;
        }
        while (paint.measureText(charSequence, i, i3) < this.a - 60 && (i3 = i3 + 1) <= i2) {
            if (i3 > i4) {
                break;
            }
        }
        return i3 - 1;
    }
}
