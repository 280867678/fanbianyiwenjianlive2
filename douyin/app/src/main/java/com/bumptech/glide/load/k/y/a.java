package com.bumptech.glide.load.k.y;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.c;
import com.bumptech.glide.load.f;
import com.bumptech.glide.load.k.g;
import com.bumptech.glide.load.k.h;
import com.bumptech.glide.load.k.m;
import com.bumptech.glide.load.k.n;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* compiled from: BaseGlideUrlLoader.java */
/* loaded from: classes.dex */
public abstract class a<Model> implements n<Model, InputStream> {

    /* renamed from: a  reason: collision with root package name */
    private final n<g, InputStream> f4000a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final m<Model, g> f4001b;

    protected a(n<g, InputStream> nVar) {
        this(nVar, null);
    }

    @Override // com.bumptech.glide.load.k.n
    @Nullable
    public n.a<InputStream> a(@NonNull Model model, int i, int i2, @NonNull f fVar) {
        m<Model, g> mVar = this.f4001b;
        g a2 = mVar != null ? mVar.a(model, i, i2) : null;
        if (a2 == null) {
            String d2 = d(model, i, i2, fVar);
            if (TextUtils.isEmpty(d2)) {
                return null;
            }
            g gVar = new g(d2, c(model, i, i2, fVar));
            m<Model, g> mVar2 = this.f4001b;
            if (mVar2 != null) {
                mVar2.a(model, i, i2, gVar);
            }
            a2 = gVar;
        }
        List<String> b2 = b(model, i, i2, fVar);
        n.a<InputStream> a3 = this.f4000a.a(a2, i, i2, fVar);
        return (a3 == null || b2.isEmpty()) ? a3 : new n.a<>(a3.f3965a, a((Collection<String>) b2), a3.f3967c);
    }

    protected List<String> b(Model model, int i, int i2, f fVar) {
        return Collections.emptyList();
    }

    @Nullable
    protected h c(Model model, int i, int i2, f fVar) {
        return h.f3949b;
    }

    protected abstract String d(Model model, int i, int i2, f fVar);

    protected a(n<g, InputStream> nVar, @Nullable m<Model, g> mVar) {
        this.f4000a = nVar;
        this.f4001b = mVar;
    }

    private static List<c> a(Collection<String> collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        for (String str : collection) {
            arrayList.add(new g(str));
        }
        return arrayList;
    }
}
