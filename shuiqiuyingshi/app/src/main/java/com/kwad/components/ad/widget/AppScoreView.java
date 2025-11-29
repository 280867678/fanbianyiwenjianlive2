package com.kwad.components.ad.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.kwad.sdk.R;

/* loaded from: classes6.dex */
public class AppScoreView extends LinearLayout {

    /* renamed from: a  reason: collision with root package name */
    private ImageView f2474a;

    /* renamed from: b  reason: collision with root package name */
    private ImageView f2475b;

    public AppScoreView(Context context) {
        this(context, null);
    }

    public AppScoreView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AppScoreView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a();
    }

    private void a() {
        inflate(getContext(), R.layout.ksad_app_score, this);
        this.f2474a = (ImageView) findViewById(R.id.ksad_score_fourth);
        this.f2475b = (ImageView) findViewById(R.id.ksad_score_fifth);
    }

    public void setScore(float f) {
        ImageView imageView;
        int i;
        ImageView imageView2;
        int i2;
        double d = f;
        if (d > 4.5d) {
            this.f2474a.setImageResource(R.drawable.ksad_star_checked);
            imageView2 = this.f2475b;
            i2 = R.drawable.ksad_star_checked;
        } else if (d > 4.0d) {
            this.f2474a.setImageResource(R.drawable.ksad_star_checked);
            imageView2 = this.f2475b;
            i2 = R.drawable.ksad_star_half;
        } else {
            if (d > 3.5d) {
                imageView = this.f2474a;
                i = R.drawable.ksad_star_checked;
            } else {
                int i3 = (d > 3.0d ? 1 : (d == 3.0d ? 0 : -1));
                if (i3 <= 0) {
                    if (i3 != 0) {
                        return;
                    }
                    this.f2474a.setImageResource(R.drawable.ksad_star_unchecked);
                    this.f2475b.setImageResource(R.drawable.ksad_star_unchecked);
                    return;
                }
                imageView = this.f2474a;
                i = R.drawable.ksad_star_half;
            }
            imageView.setImageResource(i);
            imageView2 = this.f2475b;
            i2 = R.drawable.ksad_star_unchecked;
        }
        imageView2.setImageResource(i2);
    }
}
