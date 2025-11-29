package com.limit.cache.p340h;

import android.widget.ImageView;
import android.widget.TextView;
import com.limit.cache.p336d.C5391o;
import com.p481cw.p482x173d658.R;
import p421f.p435x.p437c.C7261l;

/* renamed from: com.limit.cache.h.j */
/* loaded from: classes.dex */
public final class C5533j {

    /* renamed from: a */
    public static final C5533j f23194a = new C5533j();

    private C5533j() {
    }

    /* renamed from: a */
    public final boolean m6992a(String str) {
        return !C7261l.m1867a("0", str);
    }

    /* renamed from: b */
    public final void m6991b(String str, String str2, ImageView imageView, TextView textView) {
        C7261l.m1863e(str, "movieId");
        if (C7261l.m1867a("0", str2)) {
            if (imageView != null) {
                imageView.setImageResource(R.drawable.download_nopress);
            }
            if (imageView != null) {
                imageView.setColorFilter(C5534k.m6985f(imageView.getContext(), R.color.gray1));
            }
            if (textView != null) {
                textView.setTextColor(C5534k.m6985f(textView.getContext(), R.color.gray1));
            }
            if (imageView != null) {
                imageView.setEnabled(false);
            }
            if (textView != null) {
                textView.setEnabled(false);
            }
            if (imageView != null) {
                imageView.setVisibility(4);
            }
            if (textView == null) {
                return;
            }
            textView.setVisibility(4);
            return;
        }
        if (textView != null) {
            textView.setTextColor(C5534k.m6985f(textView.getContext(), R.color.black));
        }
        if (C5391o.f22903a.m7411c(str)) {
            if (imageView != null) {
                imageView.setImageResource(R.drawable.download_press);
            }
        } else if (imageView != null) {
            imageView.setImageResource(R.drawable.download_nopress);
        }
        if (imageView != null) {
            imageView.setEnabled(true);
        }
        if (textView != null) {
            textView.setEnabled(true);
        }
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        if (textView == null) {
            return;
        }
        textView.setVisibility(0);
    }
}
