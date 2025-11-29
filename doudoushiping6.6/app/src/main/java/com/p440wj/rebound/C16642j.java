package com.p440wj.rebound;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: com.wj.rebound.j */
/* loaded from: classes5.dex */
public class C16642j implements AbstractC16645m {

    /* renamed from: b */
    private static final int f52323b = 40;

    /* renamed from: c */
    private static final int f52324c = 6;

    /* renamed from: d */
    private static final int f52325d = 70;

    /* renamed from: e */
    private static final int f52326e = 10;

    /* renamed from: g */
    private final C16647o f52328g;

    /* renamed from: h */
    private final CopyOnWriteArrayList<AbstractC16645m> f52329h;

    /* renamed from: i */
    private final CopyOnWriteArrayList<C16639i> f52330i;

    /* renamed from: j */
    private int f52331j;

    /* renamed from: k */
    private final C16643k f52332k;

    /* renamed from: l */
    private final C16643k f52333l;

    /* renamed from: a */
    private static final C16644l f52322a = C16644l.m22075a();

    /* renamed from: f */
    private static int f52327f = 0;

    /* renamed from: a */
    public static C16642j m22085a() {
        return new C16642j();
    }

    /* renamed from: a */
    public static C16642j m22083a(int i, int i2, int i3, int i4) {
        return new C16642j(i, i2, i3, i4);
    }

    private C16642j() {
        this(40, 6, 70, 10);
    }

    private C16642j(int i, int i2, int i3, int i4) {
        this.f52328g = C16647o.m22069e();
        this.f52329h = new CopyOnWriteArrayList<>();
        this.f52330i = new CopyOnWriteArrayList<>();
        this.f52331j = -1;
        this.f52332k = C16643k.m22077a(i, i2);
        this.f52333l = C16643k.m22077a(i3, i4);
        C16644l lVar = f52322a;
        C16643k kVar = this.f52332k;
        StringBuilder sb = new StringBuilder();
        sb.append("main spring ");
        int i5 = f52327f;
        f52327f = i5 + 1;
        sb.append(i5);
        lVar.m22073a(kVar, sb.toString());
        C16644l lVar2 = f52322a;
        C16643k kVar2 = this.f52333l;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("attachment spring ");
        int i6 = f52327f;
        f52327f = i6 + 1;
        sb2.append(i6);
        lVar2.m22073a(kVar2, sb2.toString());
    }

    /* renamed from: b */
    public C16643k m22081b() {
        return this.f52332k;
    }

    /* renamed from: c */
    public C16643k m22080c() {
        return this.f52333l;
    }

    /* renamed from: a */
    public C16642j m22082a(AbstractC16645m mVar) {
        this.f52330i.add(this.f52328g.m22150b().m22111a(this).m22112a(this.f52333l));
        this.f52329h.add(mVar);
        return this;
    }

    /* renamed from: a */
    public C16642j m22084a(int i) {
        this.f52331j = i;
        if (this.f52330i.get(this.f52331j) == null) {
            return null;
        }
        for (C16639i iVar : this.f52328g.m22145c()) {
            iVar.m22112a(this.f52333l);
        }
        m22079d().m22112a(this.f52332k);
        return this;
    }

    /* renamed from: d */
    public C16639i m22079d() {
        return this.f52330i.get(this.f52331j);
    }

    /* renamed from: e */
    public List<C16639i> m22078e() {
        return this.f52330i;
    }

    @Override // com.p440wj.rebound.AbstractC16645m
    public void onSpringUpdate(C16639i iVar) {
        int i;
        int i2;
        int indexOf = this.f52330i.indexOf(iVar);
        AbstractC16645m mVar = this.f52329h.get(indexOf);
        int i3 = this.f52331j;
        if (indexOf == i3) {
            i = indexOf - 1;
            i2 = indexOf + 1;
        } else if (indexOf < i3) {
            i = indexOf - 1;
            i2 = -1;
        } else {
            i2 = indexOf > i3 ? indexOf + 1 : -1;
            i = -1;
        }
        if (i2 > -1 && i2 < this.f52330i.size()) {
            this.f52330i.get(i2).m22108b(iVar.m22102e());
        }
        if (i > -1 && i < this.f52330i.size()) {
            this.f52330i.get(i).m22108b(iVar.m22102e());
        }
        mVar.onSpringUpdate(iVar);
    }

    @Override // com.p440wj.rebound.AbstractC16645m
    public void onSpringAtRest(C16639i iVar) {
        this.f52329h.get(this.f52330i.indexOf(iVar)).onSpringAtRest(iVar);
    }

    @Override // com.p440wj.rebound.AbstractC16645m
    public void onSpringActivate(C16639i iVar) {
        this.f52329h.get(this.f52330i.indexOf(iVar)).onSpringActivate(iVar);
    }

    @Override // com.p440wj.rebound.AbstractC16645m
    public void onSpringEndStateChange(C16639i iVar) {
        this.f52329h.get(this.f52330i.indexOf(iVar)).onSpringEndStateChange(iVar);
    }
}
