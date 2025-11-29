package androidx.core.widget;

import android.text.Editable;
import android.text.TextWatcher;
import com.google.android.exoplayer2.util.AbstractC1301cw;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C2122zs;

/* loaded from: classes3.dex */
public final class TextViewKt$addTextChangedListener$textWatcher$1 implements TextWatcher {
    public final /* synthetic */ AbstractC2015wv<Editable, C2122zs> $afterTextChanged;
    public final /* synthetic */ AbstractC1301cw<CharSequence, Integer, Integer, Integer, C2122zs> $beforeTextChanged;
    public final /* synthetic */ AbstractC1301cw<CharSequence, Integer, Integer, Integer, C2122zs> $onTextChanged;

    /* JADX WARN: Multi-variable type inference failed */
    public TextViewKt$addTextChangedListener$textWatcher$1(AbstractC2015wv<? super Editable, C2122zs> wvVar, AbstractC1301cw<? super CharSequence, ? super Integer, ? super Integer, ? super Integer, C2122zs> cwVar, AbstractC1301cw<? super CharSequence, ? super Integer, ? super Integer, ? super Integer, C2122zs> cwVar2) {
        this.$afterTextChanged = wvVar;
        this.$beforeTextChanged = cwVar;
        this.$onTextChanged = cwVar2;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        this.$afterTextChanged.invoke(editable);
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        this.$beforeTextChanged.invoke(charSequence, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3));
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        this.$onTextChanged.invoke(charSequence, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3));
    }
}
