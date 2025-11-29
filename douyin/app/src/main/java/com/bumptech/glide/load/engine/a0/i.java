package com.bumptech.glide.load.engine.a0;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.c;
import com.bumptech.glide.load.engine.a0.j;
import com.bumptech.glide.load.engine.u;
import com.bumptech.glide.util.h;

/* compiled from: LruResourceCache.java */
/* loaded from: classes.dex */
public class i extends h<c, u<?>> implements j {
    private j.a e;

    public i(long j) {
        super(j);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public void a(@NonNull c cVar, @Nullable u<?> uVar) {
        j.a aVar = this.e;
        if (aVar != null && uVar != null) {
            aVar.a(uVar);
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bumptech.glide.load.engine.a0.j
    @Nullable
    public /* bridge */ /* synthetic */ u a(@NonNull c cVar, @Nullable u uVar) {
        return (u) super.b((i) cVar, (c) uVar);
    }

    @Override // com.bumptech.glide.load.engine.a0.j
    @Nullable
    public /* bridge */ /* synthetic */ u a(@NonNull c cVar) {
        return (u) super.d(cVar);
    }

    @Override // com.bumptech.glide.load.engine.a0.j
    public void a(@NonNull j.a aVar) {
        this.e = aVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public int c(@Nullable u<?> uVar) {
        if (uVar == null) {
            return super.c(null);
        }
        return uVar.a();
    }

    @Override // com.bumptech.glide.load.engine.a0.j
    @SuppressLint({"InlinedApi"})
    public void a(int i) {
        if (i >= 40) {
            a();
        } else if (i >= 20 || i == 15) {
            a(c() / 2);
        }
    }
}
