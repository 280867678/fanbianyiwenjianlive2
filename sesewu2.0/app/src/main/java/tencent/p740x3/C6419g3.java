package tencent.p740x3;

import android.text.TextUtils;
import java.util.HashSet;
import java.util.Set;
import tencent.p740x3.AbstractC6434h3;
import tencent.p740x3.C6666y3;

/* renamed from: tencent.x3.g3 */
/* loaded from: classes.dex */
public final class C6419g3 implements AbstractC6434h3 {

    /* renamed from: m */
    public final Set<Integer> f24240m = new HashSet();

    /* renamed from: n */
    public final Set<Integer> f24241n = new HashSet();

    /* renamed from: o */
    public final Set<String> f24242o = new HashSet();

    /* renamed from: p */
    public final Set<Integer> f24243p = new HashSet();

    /* renamed from: q */
    public final Set<Integer> f24244q = new HashSet();

    /* renamed from: b */
    public static boolean m1599b(C6666y3 y3Var) {
        return y3Var.f24858g && !y3Var.f24859h;
    }

    @Override // tencent.p740x3.AbstractC6434h3
    /* renamed from: a */
    public final AbstractC6434h3.C6435a mo1575a(AbstractC6642w6 w6Var) {
        if (w6Var.mo1464a().equals(EnumC6626v6.FLUSH_FRAME)) {
            return new AbstractC6434h3.C6435a(AbstractC6434h3.EnumC6436b.DO_NOT_DROP, new C6679z3(new C6340a4(this.f24240m.size(), this.f24241n.isEmpty())));
        }
        if (!w6Var.mo1464a().equals(EnumC6626v6.ANALYTICS_EVENT)) {
            return AbstractC6434h3.f24268a;
        }
        C6666y3 y3Var = (C6666y3) w6Var.mo1489f();
        String str = y3Var.f24853b;
        int i = y3Var.f24854c;
        this.f24240m.add(Integer.valueOf(i));
        if (y3Var.f24855d != C6666y3.EnumC6667a.CUSTOM) {
            if (this.f24244q.size() < 1000 || m1599b(y3Var)) {
                this.f24244q.add(Integer.valueOf(i));
                return AbstractC6434h3.f24268a;
            }
            this.f24241n.add(Integer.valueOf(i));
            return AbstractC6434h3.f24272e;
        } else if (TextUtils.isEmpty(str)) {
            this.f24241n.add(Integer.valueOf(i));
            return AbstractC6434h3.f24270c;
        } else if (m1599b(y3Var) && !this.f24243p.contains(Integer.valueOf(i))) {
            this.f24241n.add(Integer.valueOf(i));
            return AbstractC6434h3.f24273f;
        } else if (this.f24243p.size() >= 1000 && !m1599b(y3Var)) {
            this.f24241n.add(Integer.valueOf(i));
            return AbstractC6434h3.f24271d;
        } else if (this.f24242o.contains(str) || this.f24242o.size() < 500) {
            this.f24242o.add(str);
            this.f24243p.add(Integer.valueOf(i));
            return AbstractC6434h3.f24268a;
        } else {
            this.f24241n.add(Integer.valueOf(i));
            return AbstractC6434h3.f24269b;
        }
    }

    @Override // tencent.p740x3.AbstractC6434h3
    /* renamed from: a */
    public final void mo1576a() {
        this.f24240m.clear();
        this.f24241n.clear();
        this.f24242o.clear();
        this.f24243p.clear();
        this.f24244q.clear();
    }
}
