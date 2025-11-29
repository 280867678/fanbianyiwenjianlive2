package com.bumptech.glide.manager;

import androidx.annotation.NonNull;
import com.bumptech.glide.request.k.p;
import com.bumptech.glide.util.l;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;

/* compiled from: TargetTracker.java */
/* loaded from: classes.dex */
public final class o implements i {
    private final Set<p<?>> o0 = Collections.newSetFromMap(new WeakHashMap());

    public void a(@NonNull p<?> pVar) {
        this.o0.add(pVar);
    }

    public void b(@NonNull p<?> pVar) {
        this.o0.remove(pVar);
    }

    @NonNull
    public List<p<?>> d() {
        return l.a(this.o0);
    }

    @Override // com.bumptech.glide.manager.i
    public void onStart() {
        for (p pVar : l.a(this.o0)) {
            pVar.onStart();
        }
    }

    @Override // com.bumptech.glide.manager.i
    public void onStop() {
        for (p pVar : l.a(this.o0)) {
            pVar.onStop();
        }
    }

    @Override // com.bumptech.glide.manager.i
    public void a() {
        for (p pVar : l.a(this.o0)) {
            pVar.a();
        }
    }

    public void b() {
        this.o0.clear();
    }
}
