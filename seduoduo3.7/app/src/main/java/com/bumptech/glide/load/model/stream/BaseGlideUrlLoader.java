package com.bumptech.glide.load.model.stream;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.model.GlideUrl;
import com.bumptech.glide.load.model.Headers;
import com.bumptech.glide.load.model.ModelCache;
import com.bumptech.glide.load.model.ModelLoader;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public abstract class BaseGlideUrlLoader<Model> implements ModelLoader<Model, InputStream> {

    /* renamed from: a */
    public final ModelLoader<GlideUrl, InputStream> f11901a;
    @Nullable

    /* renamed from: b */
    public final ModelCache<Model, GlideUrl> f11902b;

    @Override // com.bumptech.glide.load.model.ModelLoader
    @Nullable
    /* renamed from: a */
    public ModelLoader.LoadData<InputStream> mo14525a(@NonNull Model model, int i, int i2, @NonNull Options options) {
        ModelCache<Model, GlideUrl> modelCache = this.f11902b;
        GlideUrl a = modelCache != null ? modelCache.m32653a(model, i, i2) : null;
        if (a == null) {
            String d = m32601d(model, i, i2, options);
            if (TextUtils.isEmpty(d)) {
                return null;
            }
            GlideUrl glideUrl = new GlideUrl(d, m32602c(model, i, i2, options));
            ModelCache<Model, GlideUrl> modelCache2 = this.f11902b;
            if (modelCache2 != null) {
                modelCache2.m32652a(model, i, i2, glideUrl);
            }
            a = glideUrl;
        }
        List<String> b = m32603b(model, i, i2, options);
        ModelLoader.LoadData<InputStream> a2 = this.f11901a.mo14525a(a, i, i2, options);
        return (a2 == null || b.isEmpty()) ? a2 : new ModelLoader.LoadData<>(a2.f11858a, m32604a((Collection<String>) b), a2.f11860c);
    }

    /* renamed from: b */
    public List<String> m32603b(Model model, int i, int i2, Options options) {
        return Collections.emptyList();
    }

    @Nullable
    /* renamed from: c */
    public Headers m32602c(Model model, int i, int i2, Options options) {
        return Headers.f11839b;
    }

    /* renamed from: d */
    public abstract String m32601d(Model model, int i, int i2, Options options);

    /* renamed from: a */
    public static List<Key> m32604a(Collection<String> collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        for (String str : collection) {
            arrayList.add(new GlideUrl(str));
        }
        return arrayList;
    }
}
