package com.one.cucumber.utils;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.text.SpannableString;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.widget.TextView;

/* renamed from: com.one.cucumber.utils.bb */
/* loaded from: classes4.dex */
public class C10677bb {
    /* renamed from: a */
    public static void m36370a(TextView textView, String[] strArr, String[] strArr2, String[] strArr3) {
        textView.setText("");
        SpannableString[] a = m36368a(strArr, strArr2, strArr3);
        if (a != null) {
            for (SpannableString spannableString : a) {
                textView.append(spannableString);
            }
        }
    }

    /* renamed from: a */
    public static void m36369a(TextView textView, String[] strArr, String[] strArr2, String[] strArr3, int[] iArr) {
        textView.setText("");
        SpannableString[] a = m36367a(strArr, strArr2, strArr3, iArr);
        if (a != null) {
            for (SpannableString spannableString : a) {
                textView.append(spannableString);
            }
        }
    }

    /* renamed from: a */
    public static SpannableString[] m36368a(String[] strArr, String[] strArr2, String[] strArr3) {
        if (!(strArr.length != 0 && strArr3.length == strArr.length && strArr2.length == strArr.length)) {
            return null;
        }
        SpannableString[] spannableStringArr = new SpannableString[strArr.length];
        for (int i = 0; i < strArr.length; i++) {
            spannableStringArr[i] = new SpannableString(strArr[i]);
            ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(Integer.valueOf(strArr2[i]).intValue());
            AbsoluteSizeSpan absoluteSizeSpan = new AbsoluteSizeSpan((int) (C10714r.m36104c() * Integer.valueOf(strArr3[i]).intValue()));
            spannableStringArr[i].setSpan(foregroundColorSpan, 0, spannableStringArr[i].length(), 33);
            spannableStringArr[i].setSpan(absoluteSizeSpan, 0, spannableStringArr[i].length(), 33);
        }
        return spannableStringArr;
    }

    /* renamed from: a */
    public static SpannableString[] m36367a(String[] strArr, String[] strArr2, String[] strArr3, int[] iArr) {
        if (!(strArr.length != 0 && strArr3.length == strArr.length && strArr2.length == strArr.length && iArr.length == strArr.length)) {
            return null;
        }
        SpannableString[] spannableStringArr = new SpannableString[strArr.length];
        for (int i = 0; i < strArr.length; i++) {
            spannableStringArr[i] = new SpannableString(strArr[i]);
            ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(Integer.valueOf(strArr2[i]).intValue());
            AbsoluteSizeSpan absoluteSizeSpan = new AbsoluteSizeSpan((int) (C10714r.m36104c() * Integer.valueOf(strArr3[i]).intValue()));
            StyleSpan styleSpan = new StyleSpan(iArr[i]);
            spannableStringArr[i].setSpan(foregroundColorSpan, 0, spannableStringArr[i].length(), 33);
            spannableStringArr[i].setSpan(absoluteSizeSpan, 0, spannableStringArr[i].length(), 33);
            spannableStringArr[i].setSpan(styleSpan, 0, spannableStringArr[i].length(), 33);
        }
        return spannableStringArr;
    }

    /* renamed from: a */
    public static Bitmap m36371a(Bitmap bitmap, int i) {
        if (i == 0 || bitmap == null) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        matrix.setRotate(i, bitmap.getWidth() / 2, bitmap.getHeight() / 2);
        Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
        bitmap.recycle();
        return createBitmap;
    }
}
