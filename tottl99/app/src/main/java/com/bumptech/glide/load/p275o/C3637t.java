package com.bumptech.glide.load.p275o;

import com.bumptech.glide.load.C3524j;
import com.bumptech.glide.load.data.AbstractC3487e;
import com.bumptech.glide.load.p275o.C3607i;
import com.bumptech.glide.p296t.C3938j;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p006b.p028g.p037k.AbstractC1060e;

/* renamed from: com.bumptech.glide.load.o.t */
/* loaded from: classes.dex */
public class C3637t<Data, ResourceType, Transcode> {

    /* renamed from: a */
    private final Class<Data> f14371a;

    /* renamed from: b */
    private final AbstractC1060e<List<Throwable>> f14372b;

    /* renamed from: c */
    private final List<? extends C3607i<Data, ResourceType, Transcode>> f14373c;

    /* renamed from: d */
    private final String f14374d;

    public C3637t(Class<Data> cls, Class<ResourceType> cls2, Class<Transcode> cls3, List<C3607i<Data, ResourceType, Transcode>> list, AbstractC1060e<List<Throwable>> abstractC1060e) {
        this.f14371a = cls;
        this.f14372b = abstractC1060e;
        this.f14373c = (List) C3938j.m17438c(list);
        this.f14374d = "Failed LoadPath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    /* renamed from: b */
    private AbstractC3640v<Transcode> m16400b(AbstractC3487e<Data> abstractC3487e, C3524j c3524j, int i, int i2, C3607i.AbstractC3608a<ResourceType> abstractC3608a, List<Throwable> list) {
        int size = this.f14373c.size();
        AbstractC3640v<Transcode> abstractC3640v = null;
        for (int i3 = 0; i3 < size; i3++) {
            try {
                abstractC3640v = this.f14373c.get(i3).mo13179a(abstractC3487e, i, i2, c3524j, abstractC3608a);
            } catch (C3633q e) {
                list.add(e);
            }
            if (abstractC3640v != null) {
                break;
            }
        }
        if (abstractC3640v != null) {
            return abstractC3640v;
        }
        throw new C3633q(this.f14374d, new ArrayList(list));
    }

    /* renamed from: a */
    public AbstractC3640v<Transcode> mo13245a(AbstractC3487e<Data> abstractC3487e, C3524j c3524j, int i, int i2, C3607i.AbstractC3608a<ResourceType> abstractC3608a) {
        List<Throwable> list = (List) C3938j.m17439d(this.f14372b.mo5915b());
        try {
            return m16400b(abstractC3487e, c3524j, i, i2, abstractC3608a, list);
        } finally {
            this.f14372b.mo5914a(list);
        }
    }

    public String toString() {
        return "LoadPath{decodePaths=" + Arrays.toString(this.f14373c.toArray()) + '}';
    }
}
