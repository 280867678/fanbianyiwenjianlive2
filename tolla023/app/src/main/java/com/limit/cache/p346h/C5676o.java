package com.limit.cache.p346h;

import android.widget.ImageView;
import android.widget.TextView;
import com.limit.cache.p341d.C5492p;
import com.p490wr.p491xf0493707.R;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.h.o */
/* loaded from: classes.dex */
public final class C5676o {

    /* renamed from: a */
    public static final C5676o f23539a = new C5676o();

    private C5676o() {
    }

    /* renamed from: a */
    public final boolean m7647a(String str) {
        return !C7603l.m1984a("0", str);
    }

    /* renamed from: b */
    public final void m7646b(String str, String str2, ImageView imageView, TextView textView) {
        C7603l.m1980e(str, "movieId");
        if (C7603l.m1984a("0", str2)) {
            if (imageView != null) {
                imageView.setImageResource(R.drawable.download_nopress);
            }
            if (imageView != null) {
                imageView.setColorFilter(C5677p.m7640f(imageView.getContext(), R.color.gray1));
            }
            if (textView != null) {
                textView.setTextColor(C5677p.m7640f(textView.getContext(), R.color.gray1));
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
            textView.setTextColor(C5677p.m7640f(textView.getContext(), R.color.black));
        }
        if (C5492p.f23183a.m8203c(str)) {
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
