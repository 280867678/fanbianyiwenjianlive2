package com;

import arm.q6;
import arm.t7;
import arm.y;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: ۖۖۖۖۖۖۖۖۖۢۢۢۖۖۖۖۖۖۢۖۢۖۖۢۖۖۖۢۢۖ */
/* renamed from: com.G */
/* loaded from: classes6.dex */
public class C2019G<Data> implements t7<Data>, t7.a<Data> {

    /* renamed from: a */
    public final List<t7<Data>> f4005a;

    /* renamed from: b */
    public final y<List<Throwable>> f4006b;

    /* renamed from: c */
    public int f4007c;

    /* renamed from: d */
    public EnumC8499mm f4008d;

    /* renamed from: e */
    public t7.a<? super Data> f4009e;

    /* renamed from: f */
    public List<Throwable> f4010f;

    /* renamed from: g */
    public boolean f4011g;

    public C2019G(List<t7<Data>> list, y<List<Throwable>> yVar) {
        this.f4006b = yVar;
        if (!list.isEmpty()) {
            this.f4005a = list;
            this.f4007c = 0;
            return;
        }
        throw new IllegalArgumentException("Must not be empty.");
    }

    /* renamed from: a */
    public Class<Data> m68461a() {
        return this.f4005a.get(0).m68468a();
    }

    /* renamed from: a */
    public void m68460a(q6 q6Var, t7.a<? super Data> aVar) {
        this.f4008d = q6Var;
        this.f4009e = aVar;
        this.f4010f = (List) this.f4006b.m44028a();
        this.f4005a.get(this.f4007c).m68467a(q6Var, this);
        if (this.f4011g) {
            m68456c();
        }
    }

    /* renamed from: a */
    public void m68459a(Exception exc) {
        List<Throwable> list = this.f4010f;
        C11458rl.m33503a(list, "Argument must not be null");
        list.add(exc);
        m68454e();
    }

    /* renamed from: a */
    public void m68458a(Data data) {
        if (data != null) {
            this.f4009e.m68462a(data);
        } else {
            m68454e();
        }
    }

    /* renamed from: b */
    public void m68457b() {
        List<Throwable> list = this.f4010f;
        if (list != null) {
            this.f4006b.m44027a(list);
        }
        this.f4010f = null;
        Iterator<t7<Data>> it2 = this.f4005a.iterator();
        while (it2.hasNext()) {
            it2.next().m68466b();
        }
    }

    /* renamed from: c */
    public void m68456c() {
        this.f4011g = true;
        Iterator<t7<Data>> it2 = this.f4005a.iterator();
        while (it2.hasNext()) {
            it2.next().m68465c();
        }
    }

    /* renamed from: d */
    public EnumC4534do m68455d() {
        return this.f4005a.get(0).m68464d();
    }

    /* renamed from: e */
    public final void m68454e() {
        if (!this.f4011g) {
            if (this.f4007c < this.f4005a.size() - 1) {
                this.f4007c++;
                m68460a(this.f4008d, this.f4009e);
                return;
            }
            C11458rl.m33503a(this.f4010f, "Argument must not be null");
            this.f4009e.m68463a(new C2013A("Fetch failed", new ArrayList(this.f4010f)));
        }
    }
}
