package com.bumptech.glide.load.p279o;

import com.bumptech.glide.load.C3615j;
import com.bumptech.glide.load.data.AbstractC3578e;
import com.bumptech.glide.load.p279o.C3698i;
import com.bumptech.glide.p300t.C4029j;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p006b.p028g.p037k.AbstractC1086e;

/* renamed from: com.bumptech.glide.load.o.t */
/* loaded from: classes.dex */
public class C3728t<Data, ResourceType, Transcode> {

    /* renamed from: a */
    private final Class<Data> f14550a;

    /* renamed from: b */
    private final AbstractC1086e<List<Throwable>> f14551b;

    /* renamed from: c */
    private final List<? extends C3698i<Data, ResourceType, Transcode>> f14552c;

    /* renamed from: d */
    private final String f14553d;

    public C3728t(Class<Data> cls, Class<ResourceType> cls2, Class<Transcode> cls3, List<C3698i<Data, ResourceType, Transcode>> list, AbstractC1086e<List<Throwable>> abstractC1086e) {
        this.f14550a = cls;
        this.f14551b = abstractC1086e;
        this.f14552c = (List) C4029j.m13873c(list);
        this.f14553d = "Failed LoadPath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    /* renamed from: b */
    private AbstractC3731v<Transcode> m14572b(AbstractC3578e<Data> abstractC3578e, C3615j c3615j, int i, int i2, C3698i.AbstractC3699a<ResourceType> abstractC3699a, List<Throwable> list) {
        int size = this.f14552c.size();
        AbstractC3731v<Transcode> abstractC3731v = null;
        for (int i3 = 0; i3 < size; i3++) {
            try {
                abstractC3731v = this.f14552c.get(i3).m14645a(abstractC3578e, i, i2, c3615j, abstractC3699a);
            } catch (C3724q e) {
                list.add(e);
            }
            if (abstractC3731v != null) {
                break;
            }
        }
        if (abstractC3731v != null) {
            return abstractC3731v;
        }
        throw new C3724q(this.f14553d, new ArrayList(list));
    }

    /* renamed from: a */
    public AbstractC3731v<Transcode> m14573a(AbstractC3578e<Data> abstractC3578e, C3615j c3615j, int i, int i2, C3698i.AbstractC3699a<ResourceType> abstractC3699a) {
        List<Throwable> list = (List) C4029j.m13872d(this.f14551b.mo13838b());
        try {
            return m14572b(abstractC3578e, c3615j, i, i2, abstractC3699a, list);
        } finally {
            this.f14551b.mo13839a(list);
        }
    }

    public String toString() {
        return "LoadPath{decodePaths=" + Arrays.toString(this.f14552c.toArray()) + '}';
    }
}
