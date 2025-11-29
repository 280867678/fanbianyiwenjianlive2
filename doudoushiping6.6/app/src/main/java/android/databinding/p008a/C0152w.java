package android.databinding.p008a;

import android.databinding.AbstractC0170d;
import android.databinding.AbstractC0180m;
import android.databinding.AbstractC0181n;
import android.databinding.AbstractC0182o;
import android.support.annotation.RestrictTo;
import android.widget.RatingBar;

@AbstractC0182o(m72272a = {@AbstractC0181n(m72276a = RatingBar.class, m72275b = "android:rating")})
@RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY})
/* renamed from: android.databinding.a.w */
/* loaded from: classes3.dex */
public class C0152w {
    @AbstractC0170d(m72314a = {"android:rating"})
    /* renamed from: a */
    public static void m72328a(RatingBar ratingBar, float f) {
        if (ratingBar.getRating() != f) {
            ratingBar.setRating(f);
        }
    }

    @AbstractC0170d(m72314a = {"android:onRatingChanged", "android:ratingAttrChanged"}, m72313b = false)
    /* renamed from: a */
    public static void m72327a(RatingBar ratingBar, final RatingBar.OnRatingBarChangeListener onRatingBarChangeListener, final AbstractC0180m mVar) {
        if (mVar == null) {
            ratingBar.setOnRatingBarChangeListener(onRatingBarChangeListener);
        } else {
            ratingBar.setOnRatingBarChangeListener(new RatingBar.OnRatingBarChangeListener() { // from class: android.databinding.a.w.1
                @Override // android.widget.RatingBar.OnRatingBarChangeListener
                public void onRatingChanged(RatingBar ratingBar2, float f, boolean z) {
                    RatingBar.OnRatingBarChangeListener onRatingBarChangeListener2 = onRatingBarChangeListener;
                    if (onRatingBarChangeListener2 != null) {
                        onRatingBarChangeListener2.onRatingChanged(ratingBar2, f, z);
                    }
                    mVar.m72277a();
                }
            });
        }
    }
}
