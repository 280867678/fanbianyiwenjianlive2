package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RatingBar;
import p006b.p007a.C0845a;

/* loaded from: classes.dex */
public class AppCompatRatingBar extends RatingBar {

    /* renamed from: a */
    private final C0242k f783a;

    public AppCompatRatingBar(Context context) {
        this(context, null);
    }

    public AppCompatRatingBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C0845a.f4217I);
    }

    public AppCompatRatingBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C0211b0.m1097a(this, getContext());
        C0242k c0242k = new C0242k(this);
        this.f783a = c0242k;
        c0242k.mo1779c(attributeSet, i);
    }

    @Override // android.widget.RatingBar, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    protected synchronized void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        Bitmap mo1778b = this.f783a.mo1778b();
        if (mo1778b != null) {
            setMeasuredDimension(View.resolveSizeAndState(mo1778b.getWidth() * getNumStars(), i, 0), getMeasuredHeight());
        }
    }
}
