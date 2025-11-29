package com.bumptech.glide;

import androidx.annotation.NonNull;
import com.bumptech.glide.request.p156b.TransitionFactory;
import com.bumptech.glide.request.p156b.ViewPropertyTransition;

/* renamed from: com.bumptech.glide.b */
/* loaded from: classes.dex */
public final class GenericTransitionOptions<TranscodeType> extends TransitionOptions<GenericTransitionOptions<TranscodeType>, TranscodeType> {
    @NonNull
    /* renamed from: a */
    public static <TranscodeType> GenericTransitionOptions<TranscodeType> m28666a() {
        return new GenericTransitionOptions().m28463b();
    }

    @NonNull
    /* renamed from: a */
    public static <TranscodeType> GenericTransitionOptions<TranscodeType> m28665a(int i) {
        return new GenericTransitionOptions().m28462b(i);
    }

    @NonNull
    /* renamed from: a */
    public static <TranscodeType> GenericTransitionOptions<TranscodeType> m28663a(@NonNull ViewPropertyTransition.AbstractC2261a aVar) {
        return new GenericTransitionOptions().m28460b(aVar);
    }

    @NonNull
    /* renamed from: a */
    public static <TranscodeType> GenericTransitionOptions<TranscodeType> m28664a(@NonNull TransitionFactory<? super TranscodeType> gVar) {
        return new GenericTransitionOptions().m28461b(gVar);
    }
}
