package com.bumptech.glide.load.p279o;

import android.util.Log;
import com.bumptech.glide.load.AbstractC3617l;
import com.bumptech.glide.load.C3615j;
import com.bumptech.glide.load.data.AbstractC3578e;
import com.bumptech.glide.load.p285q.p291i.AbstractC3921e;
import com.bumptech.glide.p300t.C4029j;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import p006b.p028g.p037k.AbstractC1086e;

/* renamed from: com.bumptech.glide.load.o.i */
/* loaded from: classes.dex */
public class C3698i<DataType, ResourceType, Transcode> {

    /* renamed from: a */
    private final Class<DataType> f14454a;

    /* renamed from: b */
    private final List<? extends AbstractC3617l<DataType, ResourceType>> f14455b;

    /* renamed from: c */
    private final AbstractC3921e<ResourceType, Transcode> f14456c;

    /* renamed from: d */
    private final AbstractC1086e<List<Throwable>> f14457d;

    /* renamed from: e */
    private final String f14458e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.load.o.i$a */
    /* loaded from: classes.dex */
    public interface AbstractC3699a<ResourceType> {
        /* renamed from: a */
        AbstractC3731v<ResourceType> mo14642a(AbstractC3731v<ResourceType> abstractC3731v);
    }

    public C3698i(Class<DataType> cls, Class<ResourceType> cls2, Class<Transcode> cls3, List<? extends AbstractC3617l<DataType, ResourceType>> list, AbstractC3921e<ResourceType, Transcode> abstractC3921e, AbstractC1086e<List<Throwable>> abstractC1086e) {
        this.f14454a = cls;
        this.f14455b = list;
        this.f14456c = abstractC3921e;
        this.f14457d = abstractC1086e;
        this.f14458e = "Failed DecodePath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    /* renamed from: b */
    private AbstractC3731v<ResourceType> m14644b(AbstractC3578e<DataType> abstractC3578e, int i, int i2, C3615j c3615j) {
        List<Throwable> list = (List) C4029j.m13872d(this.f14457d.mo13838b());
        try {
            return m14643c(abstractC3578e, i, i2, c3615j, list);
        } finally {
            this.f14457d.mo13839a(list);
        }
    }

    /* renamed from: c */
    private AbstractC3731v<ResourceType> m14643c(AbstractC3578e<DataType> abstractC3578e, int i, int i2, C3615j c3615j, List<Throwable> list) {
        int size = this.f14455b.size();
        AbstractC3731v<ResourceType> abstractC3731v = null;
        for (int i3 = 0; i3 < size; i3++) {
            AbstractC3617l<DataType, ResourceType> abstractC3617l = this.f14455b.get(i3);
            try {
                if (abstractC3617l.mo14254a(abstractC3578e.mo14333a(), c3615j)) {
                    abstractC3731v = abstractC3617l.mo14253b(abstractC3578e.mo14333a(), i, i2, c3615j);
                }
            } catch (IOException | OutOfMemoryError | RuntimeException e) {
                if (Log.isLoggable("DecodePath", 2)) {
                    Log.v("DecodePath", "Failed to decode data for " + abstractC3617l, e);
                }
                list.add(e);
            }
            if (abstractC3731v != null) {
                break;
            }
        }
        if (abstractC3731v != null) {
            return abstractC3731v;
        }
        throw new C3724q(this.f14458e, new ArrayList(list));
    }

    /* renamed from: a */
    public AbstractC3731v<Transcode> m14645a(AbstractC3578e<DataType> abstractC3578e, int i, int i2, C3615j c3615j, AbstractC3699a<ResourceType> abstractC3699a) {
        return this.f14456c.mo14244a(abstractC3699a.mo14642a(m14644b(abstractC3578e, i, i2, c3615j)), c3615j);
    }

    public String toString() {
        return "DecodePath{ dataClass=" + this.f14454a + ", decoders=" + this.f14455b + ", transcoder=" + this.f14456c + '}';
    }
}
