package androidx.core.content;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.annotation.AttrRes;
import androidx.annotation.StyleRes;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C2122zs;

/* loaded from: classes3.dex */
public final class ContextKt {
    public static final /* synthetic */ <T> T getSystemService(Context context) {
        C1907tw.OooO0o0(context, "<this>");
        C1907tw.OooO(4, "T");
        throw null;
    }

    public static final void withStyledAttributes(Context context, AttributeSet attributeSet, int[] iArr, @AttrRes int i, @StyleRes int i2, AbstractC2015wv<? super TypedArray, C2122zs> wvVar) {
        C1907tw.OooO0o0(context, "<this>");
        C1907tw.OooO0o0(iArr, "attrs");
        C1907tw.OooO0o0(wvVar, "block");
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i, i2);
        C1907tw.OooO0Oo(obtainStyledAttributes, "obtainStyledAttributes(set, attrs, defStyleAttr, defStyleRes)");
        wvVar.invoke(obtainStyledAttributes);
        obtainStyledAttributes.recycle();
    }

    public static /* synthetic */ void withStyledAttributes$default(Context context, AttributeSet attributeSet, int[] iArr, int i, int i2, AbstractC2015wv wvVar, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            attributeSet = null;
        }
        if ((i3 & 4) != 0) {
            i = 0;
        }
        if ((i3 & 8) != 0) {
            i2 = 0;
        }
        C1907tw.OooO0o0(context, "<this>");
        C1907tw.OooO0o0(iArr, "attrs");
        C1907tw.OooO0o0(wvVar, "block");
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i, i2);
        C1907tw.OooO0Oo(obtainStyledAttributes, "obtainStyledAttributes(set, attrs, defStyleAttr, defStyleRes)");
        wvVar.invoke(obtainStyledAttributes);
        obtainStyledAttributes.recycle();
    }

    public static final void withStyledAttributes(Context context, @StyleRes int i, int[] iArr, AbstractC2015wv<? super TypedArray, C2122zs> wvVar) {
        C1907tw.OooO0o0(context, "<this>");
        C1907tw.OooO0o0(iArr, "attrs");
        C1907tw.OooO0o0(wvVar, "block");
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i, iArr);
        C1907tw.OooO0Oo(obtainStyledAttributes, "obtainStyledAttributes(resourceId, attrs)");
        wvVar.invoke(obtainStyledAttributes);
        obtainStyledAttributes.recycle();
    }
}
