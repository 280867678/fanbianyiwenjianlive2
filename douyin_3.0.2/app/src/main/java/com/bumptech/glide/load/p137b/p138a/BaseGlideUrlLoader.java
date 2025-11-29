package com.bumptech.glide.load.p137b.p138a;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.p137b.GlideUrl;
import com.bumptech.glide.load.p137b.Headers;
import com.bumptech.glide.load.p137b.ModelCache;
import com.bumptech.glide.load.p137b.ModelLoader;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* renamed from: com.bumptech.glide.load.b.a.a */
/* loaded from: classes.dex */
public abstract class BaseGlideUrlLoader<Model> implements ModelLoader<Model, InputStream> {

    /* renamed from: a */
    private final ModelLoader<GlideUrl, InputStream> f11529a;
    @Nullable

    /* renamed from: b */
    private final ModelCache<Model, GlideUrl> f11530b;

    /* renamed from: b */
    protected abstract String m25263b(Model model, int i, int i2, Options fVar);

    protected BaseGlideUrlLoader(ModelLoader<GlideUrl, InputStream> nVar) {
        this(nVar, null);
    }

    protected BaseGlideUrlLoader(ModelLoader<GlideUrl, InputStream> nVar, @Nullable ModelCache<Model, GlideUrl> mVar) {
        this.f11529a = nVar;
        this.f11530b = mVar;
    }

    @Override // com.bumptech.glide.load.p137b.ModelLoader
    @Nullable
    /* renamed from: a */
    public ModelLoader.C1814a<InputStream> mo9389a(@NonNull Model model, int i, int i2, @NonNull Options fVar) {
        ModelCache<Model, GlideUrl> mVar = this.f11530b;
        GlideUrl a = mVar != null ? mVar.m25194a(model, i, i2) : null;
        if (a == null) {
            String b = m25263b(model, i, i2, fVar);
            if (TextUtils.isEmpty(b)) {
                return null;
            }
            GlideUrl gVar = new GlideUrl(b, m25261d(model, i, i2, fVar));
            ModelCache<Model, GlideUrl> mVar2 = this.f11530b;
            if (mVar2 != null) {
                mVar2.m25193a(model, i, i2, gVar);
            }
            a = gVar;
        }
        List<String> c = m25262c(model, i, i2, fVar);
        ModelLoader.C1814a<InputStream> a2 = this.f11529a.mo9389a(a, i, i2, fVar);
        return (a2 == null || c.isEmpty()) ? a2 : new ModelLoader.C1814a<>(a2.f11611a, m25264a((Collection<String>) c), a2.f11613c);
    }

    /* renamed from: a */
    private static List<Key> m25264a(Collection<String> collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        for (String str : collection) {
            arrayList.add(new GlideUrl(str));
        }
        return arrayList;
    }

    /* renamed from: c */
    protected List<String> m25262c(Model model, int i, int i2, Options fVar) {
        return Collections.emptyList();
    }

    @Nullable
    /* renamed from: d */
    protected Headers m25261d(Model model, int i, int i2, Options fVar) {
        return Headers.f11589b;
    }
}
