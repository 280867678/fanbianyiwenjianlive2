package com.bumptech.glide.load.p274o;

import com.bumptech.glide.load.C3542j;
import com.bumptech.glide.load.data.AbstractC3505e;
import com.bumptech.glide.load.p274o.C3625i;
import com.bumptech.glide.p295t.C3956j;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p006b.p028g.p037k.AbstractC1078e;

/* renamed from: com.bumptech.glide.load.o.t */
/* loaded from: classes.dex */
public class C3655t<Data, ResourceType, Transcode> {

    /* renamed from: a */
    private final Class<Data> f14377a;

    /* renamed from: b */
    private final AbstractC1078e<List<Throwable>> f14378b;

    /* renamed from: c */
    private final List<? extends C3625i<Data, ResourceType, Transcode>> f14379c;

    /* renamed from: d */
    private final String f14380d;

    public C3655t(Class<Data> cls, Class<ResourceType> cls2, Class<Transcode> cls3, List<C3625i<Data, ResourceType, Transcode>> list, AbstractC1078e<List<Throwable>> abstractC1078e) {
        this.f14377a = cls;
        this.f14378b = abstractC1078e;
        this.f14379c = (List) C3956j.m12962c(list);
        this.f14380d = "Failed LoadPath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    /* renamed from: b */
    private AbstractC3658v<Transcode> m13661b(AbstractC3505e<Data> abstractC3505e, C3542j c3542j, int i, int i2, C3625i.AbstractC3626a<ResourceType> abstractC3626a, List<Throwable> list) {
        int size = this.f14379c.size();
        AbstractC3658v<Transcode> abstractC3658v = null;
        for (int i3 = 0; i3 < size; i3++) {
            try {
                abstractC3658v = this.f14379c.get(i3).m13734a(abstractC3505e, i, i2, c3542j, abstractC3626a);
            } catch (C3651q e) {
                list.add(e);
            }
            if (abstractC3658v != null) {
                break;
            }
        }
        if (abstractC3658v != null) {
            return abstractC3658v;
        }
        throw new C3651q(this.f14380d, new ArrayList(list));
    }

    /* renamed from: a */
    public AbstractC3658v<Transcode> m13662a(AbstractC3505e<Data> abstractC3505e, C3542j c3542j, int i, int i2, C3625i.AbstractC3626a<ResourceType> abstractC3626a) {
        List<Throwable> list = (List) C3956j.m12961d(this.f14378b.mo12927b());
        try {
            return m13661b(abstractC3505e, c3542j, i, i2, abstractC3626a, list);
        } finally {
            this.f14378b.mo12928a(list);
        }
    }

    public String toString() {
        return "LoadPath{decodePaths=" + Arrays.toString(this.f14379c.toArray()) + '}';
    }
}
