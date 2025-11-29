package com.bumptech.glide;

import androidx.annotation.NonNull;
import com.bumptech.glide.request.l.g;
import com.bumptech.glide.request.l.j;

/* compiled from: GenericTransitionOptions.java */
/* loaded from: classes.dex */
public final class b<TranscodeType> extends j<b<TranscodeType>, TranscodeType> {
    @NonNull
    public static <TranscodeType> b<TranscodeType> b(int i) {
        return new b().a(i);
    }

    @NonNull
    public static <TranscodeType> b<TranscodeType> e() {
        return new b().c();
    }

    @NonNull
    public static <TranscodeType> b<TranscodeType> b(@NonNull j.a aVar) {
        return new b().a(aVar);
    }

    @NonNull
    public static <TranscodeType> b<TranscodeType> b(@NonNull g<? super TranscodeType> gVar) {
        return new b().a(gVar);
    }
}
