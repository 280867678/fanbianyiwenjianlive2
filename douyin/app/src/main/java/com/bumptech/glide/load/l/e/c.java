package com.bumptech.glide.load.l.e;

import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import com.bumptech.glide.j;
import com.bumptech.glide.request.l.c;
import com.bumptech.glide.request.l.g;

/* compiled from: DrawableTransitionOptions.java */
/* loaded from: classes.dex */
public final class c extends j<c, Drawable> {
    @NonNull
    public static c b(@NonNull com.bumptech.glide.request.l.c cVar) {
        return new c().a(cVar);
    }

    @NonNull
    public static c c(int i) {
        return new c().b(i);
    }

    @NonNull
    public static c f() {
        return new c().e();
    }

    @NonNull
    public c a(@NonNull com.bumptech.glide.request.l.c cVar) {
        return a((g) cVar);
    }

    @NonNull
    public c e() {
        return a(new c.a());
    }

    @NonNull
    public static c b(@NonNull c.a aVar) {
        return new c().a(aVar);
    }

    @NonNull
    public c a(@NonNull c.a aVar) {
        return a(aVar.a());
    }

    @NonNull
    public static c b(@NonNull g<Drawable> gVar) {
        return new c().a(gVar);
    }

    @NonNull
    public c b(int i) {
        return a(new c.a(i));
    }
}
