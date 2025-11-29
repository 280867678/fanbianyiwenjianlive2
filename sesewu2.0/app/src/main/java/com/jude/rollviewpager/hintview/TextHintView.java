package com.jude.rollviewpager.hintview;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.TextView;
import tencent.p126db.HintView;

/* loaded from: classes.dex */
public class TextHintView extends TextView implements HintView {

    /* renamed from: a */
    public int f2648a;

    public TextHintView(Context context) {
        super(context);
    }

    @Override // tencent.p126db.HintView
    /* renamed from: a */
    public void mo9089a(int i, int i2) {
        this.f2648a = i;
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

    @Override // tencent.p126db.HintView
    public void setCurrent(int i) {
        setText((i + 1) + "/" + this.f2648a);
    }

    public TextHintView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
