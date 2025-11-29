package com.xiaomi.mipush.sdk;

import android.content.Context;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.EnumC17027hk;
import com.xiaomi.push.service.C17219s;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.xiaomi.mipush.sdk.ax */
/* loaded from: classes3.dex */
public class C16716ax implements AbstractC16690a {

    /* renamed from: a */
    private static volatile C16716ax f52540a;

    /* renamed from: b */
    private Context f52541b;

    /* renamed from: c */
    private C16768v f52542c;

    /* renamed from: d */
    private boolean f52543d = false;

    /* renamed from: e */
    private Map<EnumC16739e, AbstractC16690a> f52544e = new HashMap();

    private C16716ax(Context context) {
        this.f52541b = context.getApplicationContext();
    }

    /* renamed from: a */
    public static C16716ax m21743a(Context context) {
        if (f52540a == null) {
            synchronized (C16716ax.class) {
                if (f52540a == null) {
                    f52540a = new C16716ax(context);
                }
            }
        }
        return f52540a;
    }

    /* renamed from: c */
    private void m21734c() {
        AbstractC16690a c;
        AbstractC16690a c2;
        AbstractC16690a c3;
        AbstractC16690a c4;
        C16768v vVar = this.f52542c;
        if (vVar != null) {
            if (vVar.m21497b()) {
                StringBuilder sb = new StringBuilder();
                sb.append("ASSEMBLE_PUSH : ");
                sb.append(" HW user switch : " + this.f52542c.m21497b() + " HW online switch : " + C16720ba.m21712b(this.f52541b, EnumC16739e.ASSEMBLE_PUSH_HUAWEI) + " HW isSupport : " + EnumC16696af.HUAWEI.equals(C16726bf.m21698a(this.f52541b)));
                AbstractC16662c.m22023a(sb.toString());
            }
            if (this.f52542c.m21497b() && C16720ba.m21712b(this.f52541b, EnumC16739e.ASSEMBLE_PUSH_HUAWEI) && EnumC16696af.HUAWEI.equals(C16726bf.m21698a(this.f52541b))) {
                if (!m21735b(EnumC16739e.ASSEMBLE_PUSH_HUAWEI)) {
                    m21739a(EnumC16739e.ASSEMBLE_PUSH_HUAWEI, C16698ah.m21865a(this.f52541b, EnumC16739e.ASSEMBLE_PUSH_HUAWEI));
                }
                AbstractC16662c.m22015c("hw manager add to list");
            } else if (m21735b(EnumC16739e.ASSEMBLE_PUSH_HUAWEI) && (c4 = m21733c(EnumC16739e.ASSEMBLE_PUSH_HUAWEI)) != null) {
                m21740a(EnumC16739e.ASSEMBLE_PUSH_HUAWEI);
                c4.mo21737b();
            }
            if (this.f52542c.m21495c()) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("ASSEMBLE_PUSH : ");
                sb2.append(" FCM user switch : " + this.f52542c.m21495c() + " FCM online switch : " + C16720ba.m21712b(this.f52541b, EnumC16739e.ASSEMBLE_PUSH_FCM) + " FCM isSupport : " + C16726bf.m21697b(this.f52541b));
                AbstractC16662c.m22023a(sb2.toString());
            }
            if (this.f52542c.m21495c() && C16720ba.m21712b(this.f52541b, EnumC16739e.ASSEMBLE_PUSH_FCM) && C16726bf.m21697b(this.f52541b)) {
                if (!m21735b(EnumC16739e.ASSEMBLE_PUSH_FCM)) {
                    m21739a(EnumC16739e.ASSEMBLE_PUSH_FCM, C16698ah.m21865a(this.f52541b, EnumC16739e.ASSEMBLE_PUSH_FCM));
                }
                AbstractC16662c.m22015c("fcm manager add to list");
            } else if (m21735b(EnumC16739e.ASSEMBLE_PUSH_FCM) && (c3 = m21733c(EnumC16739e.ASSEMBLE_PUSH_FCM)) != null) {
                m21740a(EnumC16739e.ASSEMBLE_PUSH_FCM);
                c3.mo21737b();
            }
            if (this.f52542c.m21493d()) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append("ASSEMBLE_PUSH : ");
                sb3.append(" COS user switch : " + this.f52542c.m21493d() + " COS online switch : " + C16720ba.m21712b(this.f52541b, EnumC16739e.ASSEMBLE_PUSH_COS) + " COS isSupport : " + C16726bf.m21696c(this.f52541b));
                AbstractC16662c.m22023a(sb3.toString());
            }
            if (this.f52542c.m21493d() && C16720ba.m21712b(this.f52541b, EnumC16739e.ASSEMBLE_PUSH_COS) && C16726bf.m21696c(this.f52541b)) {
                m21739a(EnumC16739e.ASSEMBLE_PUSH_COS, C16698ah.m21865a(this.f52541b, EnumC16739e.ASSEMBLE_PUSH_COS));
            } else if (m21735b(EnumC16739e.ASSEMBLE_PUSH_COS) && (c2 = m21733c(EnumC16739e.ASSEMBLE_PUSH_COS)) != null) {
                m21740a(EnumC16739e.ASSEMBLE_PUSH_COS);
                c2.mo21737b();
            }
            if (this.f52542c.m21491e() && C16720ba.m21712b(this.f52541b, EnumC16739e.ASSEMBLE_PUSH_FTOS) && C16726bf.m21695d(this.f52541b)) {
                m21739a(EnumC16739e.ASSEMBLE_PUSH_FTOS, C16698ah.m21865a(this.f52541b, EnumC16739e.ASSEMBLE_PUSH_FTOS));
            } else if (m21735b(EnumC16739e.ASSEMBLE_PUSH_FTOS) && (c = m21733c(EnumC16739e.ASSEMBLE_PUSH_FTOS)) != null) {
                m21740a(EnumC16739e.ASSEMBLE_PUSH_FTOS);
                c.mo21737b();
            }
        }
    }

    @Override // com.xiaomi.mipush.sdk.AbstractC16690a
    /* renamed from: a */
    public void mo21744a() {
        AbstractC16662c.m22023a("ASSEMBLE_PUSH : assemble push register");
        if (this.f52544e.size() <= 0) {
            m21734c();
        }
        if (this.f52544e.size() > 0) {
            for (AbstractC16690a aVar : this.f52544e.values()) {
                if (aVar != null) {
                    aVar.mo21744a();
                }
            }
            C16720ba.m21722a(this.f52541b);
        }
    }

    /* renamed from: a */
    public void m21740a(EnumC16739e eVar) {
        this.f52544e.remove(eVar);
    }

    /* renamed from: a */
    public void m21739a(EnumC16739e eVar, AbstractC16690a aVar) {
        if (aVar != null) {
            if (this.f52544e.containsKey(eVar)) {
                this.f52544e.remove(eVar);
            }
            this.f52544e.put(eVar, aVar);
        }
    }

    /* renamed from: a */
    public void m21738a(C16768v vVar) {
        this.f52542c = vVar;
        this.f52543d = C17219s.m19098a(this.f52541b).m19099a(EnumC17027hk.AggregatePushSwitch.m20262a(), true);
        if (this.f52542c.m21497b() || this.f52542c.m21495c() || this.f52542c.m21493d()) {
            C17219s.m19098a(this.f52541b).m19096a(new C16717ay(this, 101, "assemblePush"));
        }
    }

    @Override // com.xiaomi.mipush.sdk.AbstractC16690a
    /* renamed from: b */
    public void mo21737b() {
        AbstractC16662c.m22023a("ASSEMBLE_PUSH : assemble push unregister");
        for (AbstractC16690a aVar : this.f52544e.values()) {
            if (aVar != null) {
                aVar.mo21737b();
            }
        }
        this.f52544e.clear();
    }

    /* renamed from: b */
    public boolean m21735b(EnumC16739e eVar) {
        return this.f52544e.containsKey(eVar);
    }

    /* renamed from: c */
    public AbstractC16690a m21733c(EnumC16739e eVar) {
        return this.f52544e.get(eVar);
    }

    /* renamed from: d */
    public boolean m21732d(EnumC16739e eVar) {
        int i = C16718az.f52546a[eVar.ordinal()];
        boolean z = false;
        if (i == 1) {
            C16768v vVar = this.f52542c;
            if (vVar != null) {
                return vVar.m21497b();
            }
            return false;
        } else if (i != 2) {
            if (i == 3) {
                C16768v vVar2 = this.f52542c;
                if (vVar2 != null) {
                    z = vVar2.m21493d();
                }
            } else if (i != 4) {
                return false;
            }
            C16768v vVar3 = this.f52542c;
            return vVar3 != null ? vVar3.m21491e() : z;
        } else {
            C16768v vVar4 = this.f52542c;
            if (vVar4 != null) {
                return vVar4.m21495c();
            }
            return false;
        }
    }
}
