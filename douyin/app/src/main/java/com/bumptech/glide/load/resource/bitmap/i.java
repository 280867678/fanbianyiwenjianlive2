package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import com.bumptech.glide.j;
import com.bumptech.glide.request.l.b;
import com.bumptech.glide.request.l.c;
import com.bumptech.glide.request.l.g;

/* compiled from: BitmapTransitionOptions.java */
/* loaded from: classes.dex */
public final class i extends j<i, Bitmap> {
    @NonNull
    public static i b(@NonNull c cVar) {
        return new i().a(cVar);
    }

    @NonNull
    public static i c(int i) {
        return new i().b(i);
    }

    @NonNull
    public static i d(@NonNull g<Drawable> gVar) {
        return new i().b(gVar);
    }

    @NonNull
    public static i f() {
        return new i().e();
    }

    @NonNull
    public i a(@NonNull c cVar) {
        return b((g<Drawable>) cVar);
    }

    @NonNull
    public i e() {
        return a(new c.a());
    }

    @NonNull
    public static i b(@NonNull c.a aVar) {
        return new i().a(aVar);
    }

    @NonNull
    public static i c(@NonNull g<Bitmap> gVar) {
        return new i().a(gVar);
    }

    @NonNull
    public i a(@NonNull c.a aVar) {
        return b((g<Drawable>) aVar.a());
    }

    @NonNull
    public i b(int i) {
        return a(new c.a(i));
    }

    @NonNull
    public i b(@NonNull g<Drawable> gVar) {
        return a(new b(gVar));
    }
}
