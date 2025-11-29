package com.bumptech.glide.load.p274o;

import android.util.Log;
import com.bumptech.glide.load.AbstractC3544l;
import com.bumptech.glide.load.C3542j;
import com.bumptech.glide.load.data.AbstractC3505e;
import com.bumptech.glide.load.p280q.p286i.AbstractC3848e;
import com.bumptech.glide.p295t.C3956j;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import p006b.p028g.p037k.AbstractC1078e;

/* renamed from: com.bumptech.glide.load.o.i */
/* loaded from: classes.dex */
public class C3625i<DataType, ResourceType, Transcode> {

    /* renamed from: a */
    private final Class<DataType> f14281a;

    /* renamed from: b */
    private final List<? extends AbstractC3544l<DataType, ResourceType>> f14282b;

    /* renamed from: c */
    private final AbstractC3848e<ResourceType, Transcode> f14283c;

    /* renamed from: d */
    private final AbstractC1078e<List<Throwable>> f14284d;

    /* renamed from: e */
    private final String f14285e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.load.o.i$a */
    /* loaded from: classes.dex */
    public interface AbstractC3626a<ResourceType> {
        /* renamed from: a */
        AbstractC3658v<ResourceType> mo13731a(AbstractC3658v<ResourceType> abstractC3658v);
    }

    public C3625i(Class<DataType> cls, Class<ResourceType> cls2, Class<Transcode> cls3, List<? extends AbstractC3544l<DataType, ResourceType>> list, AbstractC3848e<ResourceType, Transcode> abstractC3848e, AbstractC1078e<List<Throwable>> abstractC1078e) {
        this.f14281a = cls;
        this.f14282b = list;
        this.f14283c = abstractC3848e;
        this.f14284d = abstractC1078e;
        this.f14285e = "Failed DecodePath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    /* renamed from: b */
    private AbstractC3658v<ResourceType> m13733b(AbstractC3505e<DataType> abstractC3505e, int i, int i2, C3542j c3542j) {
        List<Throwable> list = (List) C3956j.m12961d(this.f14284d.mo12927b());
        try {
            return m13732c(abstractC3505e, i, i2, c3542j, list);
        } finally {
            this.f14284d.mo12928a(list);
        }
    }

    /* renamed from: c */
    private AbstractC3658v<ResourceType> m13732c(AbstractC3505e<DataType> abstractC3505e, int i, int i2, C3542j c3542j, List<Throwable> list) {
        int size = this.f14282b.size();
        AbstractC3658v<ResourceType> abstractC3658v = null;
        for (int i3 = 0; i3 < size; i3++) {
            AbstractC3544l<DataType, ResourceType> abstractC3544l = this.f14282b.get(i3);
            try {
                if (abstractC3544l.mo13343a(abstractC3505e.mo13422a(), c3542j)) {
                    abstractC3658v = abstractC3544l.mo13342b(abstractC3505e.mo13422a(), i, i2, c3542j);
                }
            } catch (IOException | OutOfMemoryError | RuntimeException e) {
                if (Log.isLoggable("DecodePath", 2)) {
                    Log.v("DecodePath", "Failed to decode data for " + abstractC3544l, e);
                }
                list.add(e);
            }
            if (abstractC3658v != null) {
                break;
            }
        }
        if (abstractC3658v != null) {
            return abstractC3658v;
        }
        throw new C3651q(this.f14285e, new ArrayList(list));
    }

    /* renamed from: a */
    public AbstractC3658v<Transcode> m13734a(AbstractC3505e<DataType> abstractC3505e, int i, int i2, C3542j c3542j, AbstractC3626a<ResourceType> abstractC3626a) {
        return this.f14283c.mo13333a(abstractC3626a.mo13731a(m13733b(abstractC3505e, i, i2, c3542j)), c3542j);
    }

    public String toString() {
        return "DecodePath{ dataClass=" + this.f14281a + ", decoders=" + this.f14282b + ", transcoder=" + this.f14283c + '}';
    }
}
