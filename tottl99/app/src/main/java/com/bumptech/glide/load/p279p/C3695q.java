package com.bumptech.glide.load.p279p;

import com.bumptech.glide.EnumC3430h;
import com.bumptech.glide.load.AbstractC3519g;
import com.bumptech.glide.load.C3524j;
import com.bumptech.glide.load.EnumC3477a;
import com.bumptech.glide.load.data.AbstractC3485d;
import com.bumptech.glide.load.p275o.C3633q;
import com.bumptech.glide.load.p279p.AbstractC3689n;
import com.bumptech.glide.p296t.C3938j;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p006b.p028g.p037k.AbstractC1060e;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.bumptech.glide.load.p.q */
/* loaded from: classes.dex */
public class C3695q<Model, Data> implements AbstractC3689n<Model, Data> {

    /* renamed from: a */
    private final List<AbstractC3689n<Model, Data>> f14460a;

    /* renamed from: b */
    private final AbstractC1060e<List<Throwable>> f14461b;

    /* renamed from: com.bumptech.glide.load.p.q$a */
    /* loaded from: classes.dex */
    static class C3696a<Data> implements AbstractC3485d<Data>, AbstractC3485d.AbstractC3486a<Data> {

        /* renamed from: a */
        private final List<AbstractC3485d<Data>> f14462a;

        /* renamed from: b */
        private final AbstractC1060e<List<Throwable>> f14463b;

        /* renamed from: c */
        private int f14464c = 0;

        /* renamed from: d */
        private EnumC3430h f14465d;

        /* renamed from: e */
        private AbstractC3485d.AbstractC3486a<? super Data> f14466e;

        /* renamed from: f */
        private List<Throwable> f14467f;

        /* renamed from: g */
        private boolean f14468g;

        C3696a(List<AbstractC3485d<Data>> list, AbstractC1060e<List<Throwable>> abstractC1060e) {
            this.f14463b = abstractC1060e;
            C3938j.m17438c(list);
            this.f14462a = list;
        }

        /* renamed from: f */
        private void m16538f() {
            if (this.f14468g) {
                return;
            }
            if (this.f14464c < this.f14462a.size() - 1) {
                this.f14464c++;
                mo12958e(this.f14465d, this.f14466e);
                return;
            }
            C3938j.m17439d(this.f14467f);
            this.f14466e.mo12965c(new C3633q("Fetch failed", new ArrayList(this.f14467f)));
        }

        @Override // com.bumptech.glide.load.data.AbstractC3485d
        /* renamed from: a */
        public Class<Data> mo12949a() {
            return this.f14462a.get(0).mo12949a();
        }

        @Override // com.bumptech.glide.load.data.AbstractC3485d
        /* renamed from: b */
        public void mo12954b() {
            List<Throwable> list = this.f14467f;
            if (list != null) {
                this.f14463b.mo5914a(list);
            }
            this.f14467f = null;
            for (AbstractC3485d<Data> abstractC3485d : this.f14462a) {
                abstractC3485d.mo12954b();
            }
        }

        @Override // com.bumptech.glide.load.data.AbstractC3485d.AbstractC3486a
        /* renamed from: c */
        public void mo12965c(Exception exc) {
            ((List) C3938j.m17439d(this.f14467f)).add(exc);
            m16538f();
        }

        @Override // com.bumptech.glide.load.data.AbstractC3485d
        public void cancel() {
            this.f14468g = true;
            for (AbstractC3485d<Data> abstractC3485d : this.f14462a) {
                abstractC3485d.cancel();
            }
        }

        @Override // com.bumptech.glide.load.data.AbstractC3485d.AbstractC3486a
        /* renamed from: d */
        public void mo12966d(Data data) {
            if (data != null) {
                this.f14466e.mo12966d(data);
            } else {
                m16538f();
            }
        }

        @Override // com.bumptech.glide.load.data.AbstractC3485d
        /* renamed from: e */
        public void mo12958e(EnumC3430h enumC3430h, AbstractC3485d.AbstractC3486a<? super Data> abstractC3486a) {
            this.f14465d = enumC3430h;
            this.f14466e = abstractC3486a;
            this.f14467f = this.f14463b.mo5915b();
            this.f14462a.get(this.f14464c).mo12958e(enumC3430h, this);
            if (this.f14468g) {
                cancel();
            }
        }

        @Override // com.bumptech.glide.load.data.AbstractC3485d
        public EnumC3477a getDataSource() {
            return this.f14462a.get(0).getDataSource();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3695q(List<AbstractC3689n<Model, Data>> list, AbstractC1060e<List<Throwable>> abstractC1060e) {
        this.f14460a = list;
        this.f14461b = abstractC1060e;
    }

    @Override // com.bumptech.glide.load.p279p.AbstractC3689n
    /* renamed from: a */
    public boolean mo13255a(Model model) {
        for (AbstractC3689n<Model, Data> abstractC3689n : this.f14460a) {
            if (abstractC3689n.mo13255a(model)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bumptech.glide.load.p279p.AbstractC3689n
    /* renamed from: b */
    public AbstractC3689n.C3690a<Data> mo13256b(Model model, int i, int i2, C3524j c3524j) {
        AbstractC3689n.C3690a<Data> mo13256b;
        int size = this.f14460a.size();
        ArrayList arrayList = new ArrayList(size);
        AbstractC3519g abstractC3519g = null;
        for (int i3 = 0; i3 < size; i3++) {
            AbstractC3689n<Model, Data> abstractC3689n = this.f14460a.get(i3);
            if (abstractC3689n.mo13255a(model) && (mo13256b = abstractC3689n.mo13256b(model, i, i2, c3524j)) != null) {
                abstractC3519g = mo13256b.f14453a;
                arrayList.add(mo13256b.f14455c);
            }
        }
        if (arrayList.isEmpty() || abstractC3519g == null) {
            return null;
        }
        return new AbstractC3689n.C3690a<>(abstractC3519g, new C3696a(arrayList, this.f14461b));
    }

    public String toString() {
        return "MultiModelLoader{modelLoaders=" + Arrays.toString(this.f14460a.toArray()) + '}';
    }
}
