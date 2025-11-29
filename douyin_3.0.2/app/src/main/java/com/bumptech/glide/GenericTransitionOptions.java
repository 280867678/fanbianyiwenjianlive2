package com.bumptech.glide;

import androidx.annotation.NonNull;
import com.bumptech.glide.request.p149b.TransitionFactory;
import com.bumptech.glide.request.p149b.ViewPropertyTransition;

/* renamed from: com.bumptech.glide.b */
/* loaded from: classes.dex */
public final class GenericTransitionOptions<TranscodeType> extends TransitionOptions<GenericTransitionOptions<TranscodeType>, TranscodeType> {
    @NonNull
    /* renamed from: a */
    public static <TranscodeType> GenericTransitionOptions<TranscodeType> m25533a() {
        return new GenericTransitionOptions().m25330b();
    }

    @NonNull
    /* renamed from: a */
    public static <TranscodeType> GenericTransitionOptions<TranscodeType> m25532a(int i) {
        return new GenericTransitionOptions().m25329b(i);
    }

    @NonNull
    /* renamed from: a */
    public static <TranscodeType> GenericTransitionOptions<TranscodeType> m25530a(@NonNull ViewPropertyTransition.AbstractC1976a aVar) {
        return new GenericTransitionOptions().m25327b(aVar);
    }

    @NonNull
    /* renamed from: a */
    public static <TranscodeType> GenericTransitionOptions<TranscodeType> m25531a(@NonNull TransitionFactory<? super TranscodeType> gVar) {
        return new GenericTransitionOptions().m25328b(gVar);
    }
}
