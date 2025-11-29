package com.bumptech.glide;

import androidx.annotation.NonNull;
import com.bumptech.glide.TransitionOptions;
import com.bumptech.glide.request.p156b.NoTransition;
import com.bumptech.glide.request.p156b.TransitionFactory;
import com.bumptech.glide.request.p156b.ViewAnimationFactory;
import com.bumptech.glide.request.p156b.ViewPropertyAnimationFactory;
import com.bumptech.glide.request.p156b.ViewPropertyTransition;
import com.bumptech.glide.util.C2280k;

/* renamed from: com.bumptech.glide.j */
/* loaded from: classes.dex */
public abstract class TransitionOptions<CHILD extends TransitionOptions<CHILD, TranscodeType>, TranscodeType> implements Cloneable {

    /* renamed from: a */
    private TransitionFactory<? super TranscodeType> f13190a = NoTransition.m27472a();

    /* renamed from: a */
    private CHILD m28464a() {
        return this;
    }

    @NonNull
    /* renamed from: b */
    public final CHILD m28463b() {
        return m28461b(NoTransition.m27472a());
    }

    @NonNull
    /* renamed from: b */
    public final CHILD m28462b(int i) {
        return m28461b(new ViewAnimationFactory(i));
    }

    @NonNull
    /* renamed from: b */
    public final CHILD m28460b(@NonNull ViewPropertyTransition.AbstractC2261a aVar) {
        return m28461b(new ViewPropertyAnimationFactory(aVar));
    }

    @NonNull
    /* renamed from: b */
    public final CHILD m28461b(@NonNull TransitionFactory<? super TranscodeType> gVar) {
        this.f13190a = (TransitionFactory) C2280k.m27322a(gVar);
        return m28464a();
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
    public final TransitionFactory<? super TranscodeType> m28458d() {
        return this.f13190a;
    }
}
