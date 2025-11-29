package android.support.constraint;

import android.content.Context;
import android.graphics.Canvas;
import android.support.constraint.ConstraintLayout;
import android.view.View;

/* compiled from: Guideline.java */
/* renamed from: android.support.constraint.e */
/* loaded from: classes.dex */
public class C0060e extends View {
    @Override // android.view.View
    public void draw(Canvas canvas) {
    }

    @Override // android.view.View
    public void setVisibility(int i) {
    }

    public C0060e(Context context) {
        super(context);
        super.setVisibility(8);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        setMeasuredDimension(0, 0);
    }

    public void setGuidelineBegin(int i) {
        ConstraintLayout.C0042a aVar = (ConstraintLayout.C0042a) getLayoutParams();
        aVar.f205a = i;
        setLayoutParams(aVar);
    }

    public void setGuidelineEnd(int i) {
        ConstraintLayout.C0042a aVar = (ConstraintLayout.C0042a) getLayoutParams();
        aVar.f219b = i;
        setLayoutParams(aVar);
    }

    public void setGuidelinePercent(float f) {
        ConstraintLayout.C0042a aVar = (ConstraintLayout.C0042a) getLayoutParams();
        aVar.f220c = f;
        setLayoutParams(aVar);
    }
}
