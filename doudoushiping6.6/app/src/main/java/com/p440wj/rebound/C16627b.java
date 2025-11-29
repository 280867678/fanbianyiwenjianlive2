package com.p440wj.rebound;

import com.p440wj.rebound.C16633f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/* renamed from: com.wj.rebound.b */
/* loaded from: classes5.dex */
public class C16627b {

    /* renamed from: g */
    private boolean f52276g;

    /* renamed from: b */
    private final Queue<Double> f52271b = new LinkedList();

    /* renamed from: c */
    private final Queue<Double> f52272c = new LinkedList();

    /* renamed from: d */
    private final List<AbstractC16629a> f52273d = new ArrayList();

    /* renamed from: e */
    private final ArrayList<Double> f52274e = new ArrayList<>();

    /* renamed from: a */
    private final C16633f f52270a = C16633f.m22131a();

    /* renamed from: f */
    private final C16633f.AbstractC16634a f52275f = new C16633f.AbstractC16634a() { // from class: com.wj.rebound.b.1
        @Override // com.p440wj.rebound.C16633f.AbstractC16634a
        /* renamed from: a */
        public void mo22122a(long j) {
            C16627b.this.m22164a(j);
        }
    };

    /* renamed from: com.wj.rebound.b$a */
    /* loaded from: classes5.dex */
    public interface AbstractC16629a {
        /* renamed from: a */
        void m22156a(Double d);
    }

    /* renamed from: a */
    public void m22161a(Double d) {
        this.f52271b.add(d);
        m22157c();
    }

    /* renamed from: a */
    public void m22160a(Collection<Double> collection) {
        this.f52271b.addAll(collection);
        m22157c();
    }

    /* renamed from: a */
    public void m22165a() {
        this.f52271b.clear();
    }

    /* renamed from: a */
    public void m22163a(AbstractC16629a aVar) {
        this.f52273d.add(aVar);
    }

    /* renamed from: b */
    public void m22158b(AbstractC16629a aVar) {
        this.f52273d.remove(aVar);
    }

    /* renamed from: b */
    public void m22159b() {
        this.f52273d.clear();
    }

    /* renamed from: c */
    private void m22157c() {
        if (!this.f52276g) {
            this.f52276g = true;
            this.f52270a.m22128a(this.f52275f);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m22164a(long j) {
        int i;
        Double poll = this.f52271b.poll();
        if (poll != null) {
            this.f52272c.offer(poll);
            i = 0;
        } else {
            i = Math.max(this.f52273d.size() - this.f52272c.size(), 0);
        }
        this.f52274e.addAll(this.f52272c);
        int size = this.f52274e.size();
        while (true) {
            size--;
            if (size <= -1) {
                break;
            }
            Double d = this.f52274e.get(size);
            int size2 = ((this.f52274e.size() - 1) - size) + i;
            if (this.f52273d.size() > size2) {
                this.f52273d.get(size2).m22156a(d);
            }
        }
        this.f52274e.clear();
        while (this.f52272c.size() + i >= this.f52273d.size()) {
            this.f52272c.poll();
        }
        if (!this.f52272c.isEmpty() || !this.f52271b.isEmpty()) {
            this.f52270a.m22128a(this.f52275f);
        } else {
            this.f52276g = false;
        }
    }
}
