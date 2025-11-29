package com.applandeo.materialcalendarview.p097c;

import android.widget.ImageView;
import com.bumptech.glide.Glide;

/* renamed from: com.applandeo.materialcalendarview.c.f */
/* loaded from: classes2.dex */
public class C3262f {
    /* renamed from: a */
    public static void m61137a(ImageView imageView, int i) {
        if (i != 0) {
            Glide.with(imageView.getContext()).load((Object) Integer.valueOf(i)).into(imageView);
        }
    }
}
