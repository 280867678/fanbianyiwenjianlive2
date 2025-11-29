package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import androidx.core.i.h;
import com.alipay.sdk.util.g;
import com.bumptech.glide.load.engine.i;
import com.bumptech.glide.load.f;
import com.bumptech.glide.load.j.e;
import com.bumptech.glide.util.k;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: LoadPath.java */
/* loaded from: classes.dex */
public class s<Data, ResourceType, Transcode> {

    /* renamed from: a  reason: collision with root package name */
    private final Class<Data> f3856a;

    /* renamed from: b  reason: collision with root package name */
    private final h.a<List<Throwable>> f3857b;

    /* renamed from: c  reason: collision with root package name */
    private final List<? extends i<Data, ResourceType, Transcode>> f3858c;

    /* renamed from: d  reason: collision with root package name */
    private final String f3859d;

    public s(Class<Data> cls, Class<ResourceType> cls2, Class<Transcode> cls3, List<i<Data, ResourceType, Transcode>> list, h.a<List<Throwable>> aVar) {
        this.f3856a = cls;
        this.f3857b = aVar;
        this.f3858c = (List) k.a(list);
        this.f3859d = "Failed LoadPath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + g.f3195d;
    }

    public u<Transcode> a(e<Data> eVar, @NonNull f fVar, int i, int i2, i.a<ResourceType> aVar) throws GlideException {
        List<Throwable> list = (List) k.a(this.f3857b.a());
        try {
            return a(eVar, fVar, i, i2, aVar, list);
        } finally {
            this.f3857b.a(list);
        }
    }

    public String toString() {
        return "LoadPath{decodePaths=" + Arrays.toString(this.f3858c.toArray()) + '}';
    }

    private u<Transcode> a(e<Data> eVar, @NonNull f fVar, int i, int i2, i.a<ResourceType> aVar, List<Throwable> list) throws GlideException {
        int size = this.f3858c.size();
        u<Transcode> uVar = null;
        for (int i3 = 0; i3 < size; i3++) {
            try {
                uVar = ((i) this.f3858c.get(i3)).a(eVar, i, i2, fVar, aVar);
            } catch (GlideException e) {
                list.add(e);
            }
            if (uVar != null) {
                break;
            }
        }
        if (uVar != null) {
            return uVar;
        }
        throw new GlideException(this.f3859d, new ArrayList(list));
    }

    public Class<Data> a() {
        return this.f3856a;
    }
}
