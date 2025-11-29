package com.bumptech.glide;

import androidx.annotation.NonNull;
import com.bumptech.glide.TransitionOptions;
import com.bumptech.glide.request.p149b.NoTransition;
import com.bumptech.glide.request.p149b.TransitionFactory;
import com.bumptech.glide.request.p149b.ViewAnimationFactory;
import com.bumptech.glide.request.p149b.ViewPropertyAnimationFactory;
import com.bumptech.glide.request.p149b.ViewPropertyTransition;
import com.bumptech.glide.util.C1995k;

/* renamed from: com.bumptech.glide.j */
/* loaded from: classes.dex */
public abstract class TransitionOptions<CHILD extends TransitionOptions<CHILD, TranscodeType>, TranscodeType> implements Cloneable {

    /* renamed from: a */
    private TransitionFactory<? super TranscodeType> f11446a = NoTransition.m24339a();

    /* renamed from: a */
    private CHILD m25331a() {
        return this;
    }

    @NonNull
    /* renamed from: b */
    public final CHILD m25330b() {
        return m25328b(NoTransition.m24339a());
    }

    @NonNull
    /* renamed from: b */
    public final CHILD m25329b(int i) {
        return m25328b(new ViewAnimationFactory(i));
    }

    @NonNull
    /* renamed from: b */
    public final CHILD m25327b(@NonNull ViewPropertyTransition.AbstractC1976a aVar) {
        return m25328b(new ViewPropertyAnimationFactory(aVar));
    }

    @NonNull
    /* renamed from: b */
    public final CHILD m25328b(@NonNull TransitionFactory<? super TranscodeType> gVar) {
        this.f11446a = (TransitionFactory) C1995k.m24189a(gVar);
        return m25331a();
    }

    /* renamed from: c */
    public final CHILD clone() {
        try {
            return (CHILD) ((TransitionOptions) super.clone());
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public final TransitionFactory<? super TranscodeType> m25325d() {
        return this.f11446a;
    }
}
