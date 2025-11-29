package com.limit.cache.p341h;

import android.widget.ImageView;
import android.widget.TextView;
import com.limit.cache.p337d.C5366o;
import com.p486fq.p000x2d5a7ca1.R;
import p423f.p437x.p439c.C7234l;

/* renamed from: com.limit.cache.h.j */
/* loaded from: classes.dex */
public final class C5507j {

    /* renamed from: a */
    public static final C5507j f21042a = new C5507j();

    private C5507j() {
    }

    /* renamed from: a */
    public final boolean mo21154a(String str) {
        return !C7234l.m30613a("0", str);
    }

    /* renamed from: b */
    public final void mo21155b(String str, String str2, ImageView imageView, TextView textView) {
        C7234l.m30617e(str, "movieId");
        if (C7234l.m30613a("0", str2)) {
            if (imageView != null) {
                imageView.setImageResource(R.drawable.download_nopress);
            }
            if (imageView != null) {
                imageView.setColorFilter(C5508k.m24456f(imageView.getContext(), R.color.gray1));
            }
            if (textView != null) {
                textView.setTextColor(C5508k.m24456f(textView.getContext(), R.color.gray1));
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
            textView.setTextColor(C5508k.m24456f(textView.getContext(), R.color.black));
        }
        if (C5366o.f20750a.mo20843c(str)) {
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
