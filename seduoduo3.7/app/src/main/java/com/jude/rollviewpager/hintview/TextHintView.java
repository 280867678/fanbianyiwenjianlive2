package com.jude.rollviewpager.hintview;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.TextView;
import com.jude.rollviewpager.HintView;

/* loaded from: classes2.dex */
public class TextHintView extends TextView implements HintView {

    /* renamed from: a */
    public int f32512a;

    public TextHintView(Context context) {
        super(context);
    }

    @Override // com.jude.rollviewpager.HintView
    /* renamed from: a */
    public void mo8657a(int i, int i2) {
        this.f32512a = i;
        setTextColor(-1);
        if (i2 == 0) {
            setGravity(19);
        } else if (i2 == 1) {
            setGravity(17);
        } else if (i2 == 2) {
            setGravity(21);
        }
        setCurrent(0);
    }

    @Override // com.jude.rollviewpager.HintView
    public void setCurrent(int i) {
        setText((i + 1) + "/" + this.f32512a);
    }

    public TextHintView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
