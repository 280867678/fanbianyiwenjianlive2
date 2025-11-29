package com.bumptech.glide.load.engine;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.core.i.h;
import com.bumptech.glide.load.f;
import com.bumptech.glide.load.g;
import com.bumptech.glide.load.l.h.e;
import com.bumptech.glide.util.k;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* compiled from: DecodePath.java */
/* loaded from: classes.dex */
public class i<DataType, ResourceType, Transcode> {
    private static final String f = "DecodePath";

    /* renamed from: a  reason: collision with root package name */
    private final Class<DataType> f3824a;

    /* renamed from: b  reason: collision with root package name */
    private final List<? extends g<DataType, ResourceType>> f3825b;

    /* renamed from: c  reason: collision with root package name */
    private final e<ResourceType, Transcode> f3826c;

    /* renamed from: d  reason: collision with root package name */
    private final h.a<List<Throwable>> f3827d;
    private final String e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DecodePath.java */
    /* loaded from: classes.dex */
    public interface a<ResourceType> {
        @NonNull
        u<ResourceType> a(@NonNull u<ResourceType> uVar);
    }

    public i(Class<DataType> cls, Class<ResourceType> cls2, Class<Transcode> cls3, List<? extends g<DataType, ResourceType>> list, e<ResourceType, Transcode> eVar, h.a<List<Throwable>> aVar) {
        this.f3824a = cls;
        this.f3825b = list;
        this.f3826c = eVar;
        this.f3827d = aVar;
        this.e = "Failed DecodePath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + com.alipay.sdk.util.g.f3195d;
    }

    public u<Transcode> a(com.bumptech.glide.load.j.e<DataType> eVar, int i, int i2, @NonNull f fVar, a<ResourceType> aVar) throws GlideException {
        return this.f3826c.a(aVar.a(a(eVar, i, i2, fVar)), fVar);
    }

    public String toString() {
        return "DecodePath{ dataClass=" + this.f3824a + ", decoders=" + this.f3825b + ", transcoder=" + this.f3826c + '}';
    }

    @NonNull
    private u<ResourceType> a(com.bumptech.glide.load.j.e<DataType> eVar, int i, int i2, @NonNull f fVar) throws GlideException {
        List<Throwable> list = (List) k.a(this.f3827d.a());
        try {
            return a(eVar, i, i2, fVar, list);
        } finally {
            this.f3827d.a(list);
        }
    }

    @NonNull
    private u<ResourceType> a(com.bumptech.glide.load.j.e<DataType> eVar, int i, int i2, @NonNull f fVar, List<Throwable> list) throws GlideException {
        int size = this.f3825b.size();
        u<ResourceType> uVar = null;
        for (int i3 = 0; i3 < size; i3++) {
            g gVar = (g) this.f3825b.get(i3);
            try {
                if (gVar.a(eVar.a(), fVar)) {
                    uVar = gVar.a(eVar.a(), i, i2, fVar);
                }
            } catch (IOException | OutOfMemoryError | RuntimeException e) {
                if (Log.isLoggable(f, 2)) {
                    Log.v(f, "Failed to decode data for " + gVar, e);
                }
                list.add(e);
            }
            if (uVar != null) {
                break;
            }
        }
        if (uVar != null) {
            return uVar;
        }
        throw new GlideException(this.e, new ArrayList(list));
    }
}
