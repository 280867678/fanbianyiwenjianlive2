package com.one.tomato.utils;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.util.Log;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import com.one.tomato.thirdpart.emotion.EmotionEditFilter;
import sj.keyboard.utils.EmoticonsKeyboardUtils;

/* compiled from: ViewUtil.java */
/* loaded from: classes2.dex */
public class f0 {

    /* compiled from: ViewUtil.java */
    /* loaded from: classes2.dex */
    static class a implements ViewTreeObserver.OnGlobalLayoutListener {
        private Rect a = new Rect();
        private int b = -1;
        private int c = -1;
        final /* synthetic */ View d;
        final /* synthetic */ b e;
        final /* synthetic */ View f;

        a(View view, b bVar, View view2) {
            this.d = view;
            this.e = bVar;
            this.f = view2;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            int i;
            Context context = this.d.getContext();
            int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
            int dimensionPixelSize = identifier > 0 ? context.getResources().getDimensionPixelSize(identifier) : -1;
            Log.e("onGlobalLayout", "状态栏高度:" + dimensionPixelSize);
            Activity activity = (Activity) context;
            activity.getWindow().getDecorView().findViewById(16908290).getWindowVisibleDisplayFrame(this.a);
            int height = activity.getWindow().getDecorView().findViewById(16908290).getHeight();
            activity.getWindow().getDecorView().getRootView().getHeight();
            Rect rect = this.a;
            int i2 = (height - rect.bottom) + rect.top;
            Log.e("onGlobalLayout", "键盘高度 :" + i2);
            this.c = i2;
            int i3 = this.b;
            if (!(i3 == -1 || (i = this.c) == i3)) {
                if (i <= 0) {
                    b bVar = this.e;
                    if (bVar != null) {
                        bVar.OnSoftClose();
                    }
                } else if (this.e != null) {
                    int bottom = height - this.f.getBottom();
                    int i4 = 0;
                    int i5 = this.c;
                    if (bottom < i5) {
                        i4 = i5 - bottom;
                    }
                    this.e.OnSoftPop(i4);
                }
            }
            this.b = this.c;
        }
    }

    /* compiled from: ViewUtil.java */
    /* loaded from: classes2.dex */
    public interface b {
        void OnSoftClose();

        void OnSoftPop(int i);
    }

    public static void a(TextView textView, String[] strArr, String[] strArr2, String[] strArr3) {
        textView.setText("");
        SpannableString[] a2 = a(strArr, strArr2, strArr3);
        if (a2 != null) {
            for (SpannableString spannableString : a2) {
                textView.append(spannableString);
            }
        }
    }

    public static void a(TextView textView, String str, String[] strArr, String[] strArr2, String[] strArr3) {
        textView.setText("");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        SpannableString[] a2 = a(strArr, strArr2, strArr3);
        if (a2 != null) {
            for (SpannableString spannableString : a2) {
                spannableStringBuilder.append((CharSequence) spannableString);
            }
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(str);
            com.sj.emoji.b.a(textView.getContext(), spannableStringBuilder2, str, EmoticonsKeyboardUtils.getFontHeight(textView));
            spannableStringBuilder.append((CharSequence) EmotionEditFilter.spannableFilter(textView.getContext(), spannableStringBuilder2, str, EmoticonsKeyboardUtils.getFontHeight(textView), null));
            textView.setText(spannableStringBuilder);
        }
    }

    public static SpannableString[] a(String[] strArr, String[] strArr2, String[] strArr3) {
        if (!(strArr.length != 0 && strArr3.length == strArr.length && strArr2.length == strArr.length)) {
            return null;
        }
        SpannableString[] spannableStringArr = new SpannableString[strArr.length];
        for (int i = 0; i < strArr.length; i++) {
            spannableStringArr[i] = new SpannableString(strArr[i]);
            ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(Integer.valueOf(strArr2[i]).intValue());
            AbsoluteSizeSpan absoluteSizeSpan = new AbsoluteSizeSpan((int) (k.b() * Integer.valueOf(strArr3[i]).intValue()));
            spannableStringArr[i].setSpan(foregroundColorSpan, 0, spannableStringArr[i].length(), 33);
            spannableStringArr[i].setSpan(absoluteSizeSpan, 0, spannableStringArr[i].length(), 33);
        }
        return spannableStringArr;
    }

    public static Typeface a(Context context) {
        try {
            return Typeface.createFromAsset(context.getAssets(), "number.ttf");
        } catch (Exception unused) {
            return Typeface.defaultFromStyle(0);
        }
    }

    public static void a(View view, View view2, b bVar) {
        view.getViewTreeObserver().addOnGlobalLayoutListener(new a(view, bVar, view2));
    }
}
