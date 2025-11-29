package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RatingBar;
import p006b.p007a.C0863a;

/* loaded from: classes.dex */
public class AppCompatRatingBar extends RatingBar {

    /* renamed from: a */
    private final C0253k f783a;

    public AppCompatRatingBar(Context context) {
        this(context, null);
    }

    public AppCompatRatingBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C0863a.f4223I);
    }

    public AppCompatRatingBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C0222b0.m25798a(this, getContext());
        C0253k c0253k = new C0253k(this);
        this.f783a = c0253k;
        c0253k.mo25654c(attributeSet, i);
    }

    @Override // android.widget.RatingBar, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    protected synchronized void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        Bitmap m25662b = this.f783a.m25662b();
        if (m25662b != null) {
            setMeasuredDimension(View.resolveSizeAndState(m25662b.getWidth() * getNumStars(), i, 0), getMeasuredHeight());
        }
    }
}
