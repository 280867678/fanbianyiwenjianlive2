package com.bumptech.glide.load.p278p;

import com.bumptech.glide.EnumC3448h;
import com.bumptech.glide.load.AbstractC3537g;
import com.bumptech.glide.load.C3542j;
import com.bumptech.glide.load.EnumC3495a;
import com.bumptech.glide.load.data.AbstractC3503d;
import com.bumptech.glide.load.p274o.C3651q;
import com.bumptech.glide.load.p278p.AbstractC3707n;
import com.bumptech.glide.p295t.C3956j;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p006b.p028g.p037k.AbstractC1078e;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.bumptech.glide.load.p.q */
/* loaded from: classes.dex */
public class C3713q<Model, Data> implements AbstractC3707n<Model, Data> {

    /* renamed from: a */
    private final List<AbstractC3707n<Model, Data>> f14466a;

    /* renamed from: b */
    private final AbstractC1078e<List<Throwable>> f14467b;

    /* renamed from: com.bumptech.glide.load.p.q$a */
    /* loaded from: classes.dex */
    static class C3714a<Data> implements AbstractC3503d<Data>, AbstractC3503d.AbstractC3504a<Data> {

        /* renamed from: a */
        private final List<AbstractC3503d<Data>> f14468a;

        /* renamed from: b */
        private final AbstractC1078e<List<Throwable>> f14469b;

        /* renamed from: c */
        private int f14470c = 0;

        /* renamed from: d */
        private EnumC3448h f14471d;

        /* renamed from: e */
        private AbstractC3503d.AbstractC3504a<? super Data> f14472e;

        /* renamed from: f */
        private List<Throwable> f14473f;

        /* renamed from: g */
        private boolean f14474g;

        C3714a(List<AbstractC3503d<Data>> list, AbstractC1078e<List<Throwable>> abstractC1078e) {
            this.f14469b = abstractC1078e;
            C3956j.m12962c(list);
            this.f14468a = list;
        }

        /* renamed from: f */
        private void m13590f() {
            if (this.f14474g) {
                return;
            }
            if (this.f14470c < this.f14468a.size() - 1) {
                this.f14470c++;
                mo7545e(this.f14471d, this.f14472e);
                return;
            }
            C3956j.m12961d(this.f14473f);
            this.f14472e.mo13592c(new C3651q("Fetch failed", new ArrayList(this.f14473f)));
        }

        @Override // com.bumptech.glide.load.data.AbstractC3503d
        /* renamed from: a */
        public Class<Data> mo7547a() {
            return this.f14468a.get(0).mo7547a();
        }

        @Override // com.bumptech.glide.load.data.AbstractC3503d
        /* renamed from: b */
        public void mo7546b() {
            List<Throwable> list = this.f14473f;
            if (list != null) {
                this.f14469b.mo12928a(list);
            }
            this.f14473f = null;
            for (AbstractC3503d<Data> abstractC3503d : this.f14468a) {
                abstractC3503d.mo7546b();
            }
        }

        @Override // com.bumptech.glide.load.data.AbstractC3503d.AbstractC3504a
        /* renamed from: c */
        public void mo13592c(Exception exc) {
            ((List) C3956j.m12961d(this.f14473f)).add(exc);
            m13590f();
        }

        @Override // com.bumptech.glide.load.data.AbstractC3503d
        public void cancel() {
            this.f14474g = true;
            for (AbstractC3503d<Data> abstractC3503d : this.f14468a) {
                abstractC3503d.cancel();
            }
        }

        @Override // com.bumptech.glide.load.data.AbstractC3503d.AbstractC3504a
        /* renamed from: d */
        public void mo13591d(Data data) {
            if (data != null) {
                this.f14472e.mo13591d(data);
            } else {
                m13590f();
            }
        }

        @Override // com.bumptech.glide.load.data.AbstractC3503d
        /* renamed from: e */
        public void mo7545e(EnumC3448h enumC3448h, AbstractC3503d.AbstractC3504a<? super Data> abstractC3504a) {
            this.f14471d = enumC3448h;
            this.f14472e = abstractC3504a;
            this.f14473f = this.f14469b.mo12927b();
            this.f14468a.get(this.f14470c).mo7545e(enumC3448h, this);
            if (this.f14474g) {
                cancel();
            }
        }

        @Override // com.bumptech.glide.load.data.AbstractC3503d
        public EnumC3495a getDataSource() {
            return this.f14468a.get(0).getDataSource();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3713q(List<AbstractC3707n<Model, Data>> list, AbstractC1078e<List<Throwable>> abstractC1078e) {
        this.f14466a = list;
        this.f14467b = abstractC1078e;
    }

    @Override // com.bumptech.glide.load.p278p.AbstractC3707n
    /* renamed from: a */
    public boolean mo7544a(Model model) {
        for (AbstractC3707n<Model, Data> abstractC3707n : this.f14466a) {
            if (abstractC3707n.mo7544a(model)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bumptech.glide.load.p278p.AbstractC3707n
    /* renamed from: b */
    public AbstractC3707n.C3708a<Data> mo7543b(Model model, int i, int i2, C3542j c3542j) {
        AbstractC3707n.C3708a<Data> mo7543b;
        int size = this.f14466a.size();
        ArrayList arrayList = new ArrayList(size);
        AbstractC3537g abstractC3537g = null;
        for (int i3 = 0; i3 < size; i3++) {
            AbstractC3707n<Model, Data> abstractC3707n = this.f14466a.get(i3);
            if (abstractC3707n.mo7544a(model) && (mo7543b = abstractC3707n.mo7543b(model, i, i2, c3542j)) != null) {
                abstractC3537g = mo7543b.f14459a;
                arrayList.add(mo7543b.f14461c);
            }
        }
        if (arrayList.isEmpty() || abstractC3537g == null) {
            return null;
        }
        return new AbstractC3707n.C3708a<>(abstractC3537g, new C3714a(arrayList, this.f14467b));
    }

    public String toString() {
        return "MultiModelLoader{modelLoaders=" + Arrays.toString(this.f14466a.toArray()) + '}';
    }
}
