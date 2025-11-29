package com.bumptech.glide;

import androidx.annotation.NonNull;
import com.bumptech.glide.j;
import com.bumptech.glide.request.l.e;
import com.bumptech.glide.request.l.g;
import com.bumptech.glide.request.l.h;
import com.bumptech.glide.request.l.i;
import com.bumptech.glide.request.l.j;
import com.bumptech.glide.util.k;

/* compiled from: TransitionOptions.java */
/* loaded from: classes.dex */
public abstract class j<CHILD extends j<CHILD, TranscodeType>, TranscodeType> implements Cloneable {
    private g<? super TranscodeType> o0 = e.b();

    private CHILD e() {
        return this;
    }

    @NonNull
    public final CHILD a(int i) {
        return a(new h(i));
    }

    @NonNull
    public final CHILD c() {
        return a(e.b());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final g<? super TranscodeType> d() {
        return this.o0;
    }

    @NonNull
    public final CHILD a(@NonNull j.a aVar) {
        return a(new i(aVar));
    }

    public final CHILD clone() {
        try {
            return (CHILD) ((j) super.clone());
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    @NonNull
    public final CHILD a(@NonNull g<? super TranscodeType> gVar) {
        this.o0 = (g) k.a(gVar);
        return e();
    }
}
