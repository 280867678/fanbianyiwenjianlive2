package com.bumptech.glide.load.p283p;

import com.bumptech.glide.EnumC3521h;
import com.bumptech.glide.load.AbstractC3610g;
import com.bumptech.glide.load.C3615j;
import com.bumptech.glide.load.EnumC3568a;
import com.bumptech.glide.load.data.AbstractC3576d;
import com.bumptech.glide.load.p279o.C3724q;
import com.bumptech.glide.load.p283p.AbstractC3780n;
import com.bumptech.glide.p300t.C4029j;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p006b.p028g.p037k.AbstractC1086e;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.bumptech.glide.load.p.q */
/* loaded from: classes.dex */
public class C3786q<Model, Data> implements AbstractC3780n<Model, Data> {

    /* renamed from: a */
    private final List<AbstractC3780n<Model, Data>> f14639a;

    /* renamed from: b */
    private final AbstractC1086e<List<Throwable>> f14640b;

    /* renamed from: com.bumptech.glide.load.p.q$a */
    /* loaded from: classes.dex */
    static class C3787a<Data> implements AbstractC3576d<Data>, AbstractC3576d.AbstractC3577a<Data> {

        /* renamed from: a */
        private final List<AbstractC3576d<Data>> f14641a;

        /* renamed from: b */
        private final AbstractC1086e<List<Throwable>> f14642b;

        /* renamed from: c */
        private int f14643c = 0;

        /* renamed from: d */
        private EnumC3521h f14644d;

        /* renamed from: e */
        private AbstractC3576d.AbstractC3577a<? super Data> f14645e;

        /* renamed from: f */
        private List<Throwable> f14646f;

        /* renamed from: g */
        private boolean f14647g;

        C3787a(List<AbstractC3576d<Data>> list, AbstractC1086e<List<Throwable>> abstractC1086e) {
            this.f14642b = abstractC1086e;
            C4029j.m13873c(list);
            this.f14641a = list;
        }

        /* renamed from: f */
        private void m14501f() {
            if (this.f14647g) {
                return;
            }
            if (this.f14643c < this.f14641a.size() - 1) {
                this.f14643c++;
                mo8354e(this.f14644d, this.f14645e);
                return;
            }
            C4029j.m13872d(this.f14646f);
            this.f14645e.mo14503c(new C3724q("Fetch failed", new ArrayList(this.f14646f)));
        }

        @Override // com.bumptech.glide.load.data.AbstractC3576d
        /* renamed from: a */
        public Class<Data> mo8356a() {
            return this.f14641a.get(0).mo8356a();
        }

        @Override // com.bumptech.glide.load.data.AbstractC3576d
        /* renamed from: b */
        public void mo8355b() {
            List<Throwable> list = this.f14646f;
            if (list != null) {
                this.f14642b.mo13839a(list);
            }
            this.f14646f = null;
            for (AbstractC3576d<Data> abstractC3576d : this.f14641a) {
                abstractC3576d.mo8355b();
            }
        }

        @Override // com.bumptech.glide.load.data.AbstractC3576d.AbstractC3577a
        /* renamed from: c */
        public void mo14503c(Exception exc) {
            ((List) C4029j.m13872d(this.f14646f)).add(exc);
            m14501f();
        }

        @Override // com.bumptech.glide.load.data.AbstractC3576d
        public void cancel() {
            this.f14647g = true;
            for (AbstractC3576d<Data> abstractC3576d : this.f14641a) {
                abstractC3576d.cancel();
            }
        }

        @Override // com.bumptech.glide.load.data.AbstractC3576d.AbstractC3577a
        /* renamed from: d */
        public void mo14502d(Data data) {
            if (data != null) {
                this.f14645e.mo14502d(data);
            } else {
                m14501f();
            }
        }

        @Override // com.bumptech.glide.load.data.AbstractC3576d
        /* renamed from: e */
        public void mo8354e(EnumC3521h enumC3521h, AbstractC3576d.AbstractC3577a<? super Data> abstractC3577a) {
            this.f14644d = enumC3521h;
            this.f14645e = abstractC3577a;
            this.f14646f = this.f14642b.mo13838b();
            this.f14641a.get(this.f14643c).mo8354e(enumC3521h, this);
            if (this.f14647g) {
                cancel();
            }
        }

        @Override // com.bumptech.glide.load.data.AbstractC3576d
        public EnumC3568a getDataSource() {
            return this.f14641a.get(0).getDataSource();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3786q(List<AbstractC3780n<Model, Data>> list, AbstractC1086e<List<Throwable>> abstractC1086e) {
        this.f14639a = list;
        this.f14640b = abstractC1086e;
    }

    @Override // com.bumptech.glide.load.p283p.AbstractC3780n
    /* renamed from: a */
    public boolean mo8353a(Model model) {
        for (AbstractC3780n<Model, Data> abstractC3780n : this.f14639a) {
            if (abstractC3780n.mo8353a(model)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bumptech.glide.load.p283p.AbstractC3780n
    /* renamed from: b */
    public AbstractC3780n.C3781a<Data> mo8352b(Model model, int i, int i2, C3615j c3615j) {
        AbstractC3780n.C3781a<Data> mo8352b;
        int size = this.f14639a.size();
        ArrayList arrayList = new ArrayList(size);
        AbstractC3610g abstractC3610g = null;
        for (int i3 = 0; i3 < size; i3++) {
            AbstractC3780n<Model, Data> abstractC3780n = this.f14639a.get(i3);
            if (abstractC3780n.mo8353a(model) && (mo8352b = abstractC3780n.mo8352b(model, i, i2, c3615j)) != null) {
                abstractC3610g = mo8352b.f14632a;
                arrayList.add(mo8352b.f14634c);
            }
        }
        if (arrayList.isEmpty() || abstractC3610g == null) {
            return null;
        }
        return new AbstractC3780n.C3781a<>(abstractC3610g, new C3787a(arrayList, this.f14640b));
    }

    public String toString() {
        return "MultiModelLoader{modelLoaders=" + Arrays.toString(this.f14639a.toArray()) + '}';
    }
}
