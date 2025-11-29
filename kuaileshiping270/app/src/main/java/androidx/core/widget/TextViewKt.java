package androidx.core.widget;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;
import com.google.android.exoplayer2.util.AbstractC1301cw;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C2122zs;

/* loaded from: classes3.dex */
public final class TextViewKt {
    public static final TextWatcher addTextChangedListener(TextView textView, AbstractC1301cw<? super CharSequence, ? super Integer, ? super Integer, ? super Integer, C2122zs> cwVar, AbstractC1301cw<? super CharSequence, ? super Integer, ? super Integer, ? super Integer, C2122zs> cwVar2, AbstractC2015wv<? super Editable, C2122zs> wvVar) {
        C1907tw.OooO0o0(textView, "<this>");
        C1907tw.OooO0o0(cwVar, "beforeTextChanged");
        C1907tw.OooO0o0(cwVar2, "onTextChanged");
        C1907tw.OooO0o0(wvVar, "afterTextChanged");
        TextViewKt$addTextChangedListener$textWatcher$1 textViewKt$addTextChangedListener$textWatcher$1 = new TextViewKt$addTextChangedListener$textWatcher$1(wvVar, cwVar, cwVar2);
        textView.addTextChangedListener(textViewKt$addTextChangedListener$textWatcher$1);
        return textViewKt$addTextChangedListener$textWatcher$1;
    }

    public static /* synthetic */ TextWatcher addTextChangedListener$default(TextView textView, AbstractC1301cw cwVar, AbstractC1301cw cwVar2, AbstractC2015wv wvVar, int i, Object obj) {
        if ((i & 1) != 0) {
            cwVar = TextViewKt$addTextChangedListener$1.INSTANCE;
        }
        if ((i & 2) != 0) {
            cwVar2 = TextViewKt$addTextChangedListener$2.INSTANCE;
        }
        if ((i & 4) != 0) {
            wvVar = TextViewKt$addTextChangedListener$3.INSTANCE;
        }
        C1907tw.OooO0o0(textView, "<this>");
        C1907tw.OooO0o0(cwVar, "beforeTextChanged");
        C1907tw.OooO0o0(cwVar2, "onTextChanged");
        C1907tw.OooO0o0(wvVar, "afterTextChanged");
        TextViewKt$addTextChangedListener$textWatcher$1 textViewKt$addTextChangedListener$textWatcher$1 = new TextViewKt$addTextChangedListener$textWatcher$1(wvVar, cwVar, cwVar2);
        textView.addTextChangedListener(textViewKt$addTextChangedListener$textWatcher$1);
        return textViewKt$addTextChangedListener$textWatcher$1;
    }

    public static final TextWatcher doAfterTextChanged(TextView textView, final AbstractC2015wv<? super Editable, C2122zs> wvVar) {
        C1907tw.OooO0o0(textView, "<this>");
        C1907tw.OooO0o0(wvVar, "action");
        TextWatcher textViewKt$doAfterTextChanged$$inlined$addTextChangedListener$default$1 = new TextWatcher() { // from class: androidx.core.widget.TextViewKt$doAfterTextChanged$$inlined$addTextChangedListener$default$1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                AbstractC2015wv.this.invoke(editable);
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }
        };
        textView.addTextChangedListener(textViewKt$doAfterTextChanged$$inlined$addTextChangedListener$default$1);
        return textViewKt$doAfterTextChanged$$inlined$addTextChangedListener$default$1;
    }

    public static final TextWatcher doBeforeTextChanged(TextView textView, final AbstractC1301cw<? super CharSequence, ? super Integer, ? super Integer, ? super Integer, C2122zs> cwVar) {
        C1907tw.OooO0o0(textView, "<this>");
        C1907tw.OooO0o0(cwVar, "action");
        TextWatcher textViewKt$doBeforeTextChanged$$inlined$addTextChangedListener$default$1 = new TextWatcher() { // from class: androidx.core.widget.TextViewKt$doBeforeTextChanged$$inlined$addTextChangedListener$default$1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                AbstractC1301cw.this.invoke(charSequence, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3));
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }
        };
        textView.addTextChangedListener(textViewKt$doBeforeTextChanged$$inlined$addTextChangedListener$default$1);
        return textViewKt$doBeforeTextChanged$$inlined$addTextChangedListener$default$1;
    }

    public static final TextWatcher doOnTextChanged(TextView textView, final AbstractC1301cw<? super CharSequence, ? super Integer, ? super Integer, ? super Integer, C2122zs> cwVar) {
        C1907tw.OooO0o0(textView, "<this>");
        C1907tw.OooO0o0(cwVar, "action");
        TextWatcher textViewKt$doOnTextChanged$$inlined$addTextChangedListener$default$1 = new TextWatcher() { // from class: androidx.core.widget.TextViewKt$doOnTextChanged$$inlined$addTextChangedListener$default$1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                AbstractC1301cw.this.invoke(charSequence, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3));
            }
        };
        textView.addTextChangedListener(textViewKt$doOnTextChanged$$inlined$addTextChangedListener$default$1);
        return textViewKt$doOnTextChanged$$inlined$addTextChangedListener$default$1;
    }
}
