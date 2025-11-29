package com.bumptech.glide.load.p275o;

import android.util.Log;
import com.bumptech.glide.load.AbstractC3526l;
import com.bumptech.glide.load.C3524j;
import com.bumptech.glide.load.data.AbstractC3487e;
import com.bumptech.glide.load.p281q.p287i.AbstractC3830e;
import com.bumptech.glide.p296t.C3938j;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import p006b.p028g.p037k.AbstractC1060e;

/* renamed from: com.bumptech.glide.load.o.i */
/* loaded from: classes.dex */
public class C3607i<DataType, ResourceType, Transcode> {

    /* renamed from: a */
    private final Class<DataType> f14275a;

    /* renamed from: b */
    private final List<? extends AbstractC3526l<DataType, ResourceType>> f14276b;

    /* renamed from: c */
    private final AbstractC3830e<ResourceType, Transcode> f14277c;

    /* renamed from: d */
    private final AbstractC1060e<List<Throwable>> f14278d;

    /* renamed from: e */
    private final String f14279e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.load.o.i$a */
    /* loaded from: classes.dex */
    public interface AbstractC3608a<ResourceType> {
        /* renamed from: a */
        AbstractC3640v<ResourceType> mo13169a(AbstractC3640v<ResourceType> abstractC3640v);
    }

    public C3607i(Class<DataType> cls, Class<ResourceType> cls2, Class<Transcode> cls3, List<? extends AbstractC3526l<DataType, ResourceType>> list, AbstractC3830e<ResourceType, Transcode> abstractC3830e, AbstractC1060e<List<Throwable>> abstractC1060e) {
        this.f14275a = cls;
        this.f14276b = list;
        this.f14277c = abstractC3830e;
        this.f14278d = abstractC1060e;
        this.f14279e = "Failed DecodePath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    /* renamed from: b */
    private AbstractC3640v<ResourceType> m16302b(AbstractC3487e<DataType> abstractC3487e, int i, int i2, C3524j c3524j) {
        List<Throwable> list = (List) C3938j.m17439d(this.f14278d.mo5915b());
        try {
            return m16303c(abstractC3487e, i, i2, c3524j, list);
        } finally {
            this.f14278d.mo5914a(list);
        }
    }

    /* renamed from: c */
    private AbstractC3640v<ResourceType> m16303c(AbstractC3487e<DataType> abstractC3487e, int i, int i2, C3524j c3524j, List<Throwable> list) {
        int size = this.f14276b.size();
        AbstractC3640v<ResourceType> abstractC3640v = null;
        for (int i3 = 0; i3 < size; i3++) {
            AbstractC3526l<DataType, ResourceType> abstractC3526l = this.f14276b.get(i3);
            try {
                if (abstractC3526l.mo6924a(abstractC3487e.mo12942a(), c3524j)) {
                    abstractC3640v = abstractC3526l.mo6925b(abstractC3487e.mo12942a(), i, i2, c3524j);
                }
            } catch (IOException | OutOfMemoryError | RuntimeException e) {
                if (Log.isLoggable("DecodePath", 2)) {
                    Log.v("DecodePath", "Failed to decode data for " + abstractC3526l, e);
                }
                list.add(e);
            }
            if (abstractC3640v != null) {
                break;
            }
        }
        if (abstractC3640v != null) {
            return abstractC3640v;
        }
        throw new C3633q(this.f14279e, new ArrayList(list));
    }

    /* renamed from: a */
    public AbstractC3640v<Transcode> mo13179a(AbstractC3487e<DataType> abstractC3487e, int i, int i2, C3524j c3524j, AbstractC3608a<ResourceType> abstractC3608a) {
        return this.f14277c.mo6934a(abstractC3608a.mo13169a(m16302b(abstractC3487e, i, i2, c3524j)), c3524j);
    }

    public String toString() {
        return "DecodePath{ dataClass=" + this.f14275a + ", decoders=" + this.f14276b + ", transcoder=" + this.f14277c + '}';
    }
}
