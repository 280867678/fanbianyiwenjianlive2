package com.bumptech.glide.load.p144b.p145a;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.AbstractC2119c;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.p144b.GlideUrl;
import com.bumptech.glide.load.p144b.Headers;
import com.bumptech.glide.load.p144b.ModelCache;
import com.bumptech.glide.load.p144b.ModelLoader;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* renamed from: com.bumptech.glide.load.b.a.a */
/* loaded from: classes.dex */
public abstract class BaseGlideUrlLoader<Model> implements ModelLoader<Model, InputStream> {

    /* renamed from: a */
    private final ModelLoader<GlideUrl, InputStream> f13273a;
    @Nullable

    /* renamed from: b */
    private final ModelCache<Model, GlideUrl> f13274b;

    /* renamed from: b */
    protected abstract String m28396b(Model model, int i, int i2, Options fVar);

    protected BaseGlideUrlLoader(ModelLoader<GlideUrl, InputStream> nVar) {
        this(nVar, null);
    }

    protected BaseGlideUrlLoader(ModelLoader<GlideUrl, InputStream> nVar, @Nullable ModelCache<Model, GlideUrl> mVar) {
        this.f13273a = nVar;
        this.f13274b = mVar;
    }

    @Override // com.bumptech.glide.load.p144b.ModelLoader
    @Nullable
    /* renamed from: a */
    public ModelLoader.C2098a<InputStream> mo11769a(@NonNull Model model, int i, int i2, @NonNull Options fVar) {
        ModelCache<Model, GlideUrl> mVar = this.f13274b;
        GlideUrl a = mVar != null ? mVar.m28327a(model, i, i2) : null;
        if (a == null) {
            String b = m28396b(model, i, i2, fVar);
            if (TextUtils.isEmpty(b)) {
                return null;
            }
            GlideUrl gVar = new GlideUrl(b, m28394d(model, i, i2, fVar));
            ModelCache<Model, GlideUrl> mVar2 = this.f13274b;
            if (mVar2 != null) {
                mVar2.m28326a(model, i, i2, gVar);
            }
            a = gVar;
        }
        List<String> c = m28395c(model, i, i2, fVar);
        ModelLoader.C2098a<InputStream> a2 = this.f13273a.mo11769a(a, i, i2, fVar);
        return (a2 == null || c.isEmpty()) ? a2 : new ModelLoader.C2098a<>(a2.f13355a, m28397a((Collection<String>) c), a2.f13357c);
    }

    /* renamed from: a */
    private static List<AbstractC2119c> m28397a(Collection<String> collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        for (String str : collection) {
            arrayList.add(new GlideUrl(str));
        }
        return arrayList;
    }

    /* renamed from: c */
    protected List<String> m28395c(Model model, int i, int i2, Options fVar) {
        return Collections.emptyList();
    }

    @Nullable
    /* renamed from: d */
    protected Headers m28394d(Model model, int i, int i2, Options fVar) {
        return Headers.f13333b;
    }
}
