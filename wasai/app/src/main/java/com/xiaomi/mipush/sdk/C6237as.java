package com.xiaomi.mipush.sdk;

import android.content.Context;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.push.EnumC6549hk;
import com.xiaomi.push.service.C6665aq;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.xiaomi.mipush.sdk.as */
/* loaded from: classes2.dex */
public class C6237as implements AbstractC6216a {

    /* renamed from: a */
    private static volatile C6237as f23869a;

    /* renamed from: b */
    private Context f23870b;

    /* renamed from: c */
    private C6283q f23871c;

    /* renamed from: d */
    private boolean f23872d = false;

    /* renamed from: e */
    private Map<EnumC6236ar, AbstractC6216a> f23873e = new HashMap();

    private C6237as(Context context) {
        this.f23870b = context.getApplicationContext();
    }

    /* renamed from: a */
    public static C6237as m2930a(Context context) {
        if (f23869a == null) {
            synchronized (C6237as.class) {
                if (f23869a == null) {
                    f23869a = new C6237as(context);
                }
            }
        }
        return f23869a;
    }

    /* renamed from: c */
    private void m2921c() {
        AbstractC6216a c;
        AbstractC6216a c2;
        AbstractC6216a c3;
        AbstractC6216a c4;
        C6283q qVar = this.f23871c;
        if (qVar != null) {
            if (qVar.m2736a()) {
                StringBuilder sb = new StringBuilder();
                sb.append("ASSEMBLE_PUSH : ");
                sb.append(" HW user switch : " + this.f23871c.m2736a() + " HW online switch : " + C6240av.m2917a(this.f23870b, EnumC6236ar.ASSEMBLE_PUSH_HUAWEI) + " HW isSupport : " + EnumC6291y.HUAWEI.equals(C6247ba.m2900a(this.f23870b)));
                AbstractC6188c.m3173a(sb.toString());
            }
            if (this.f23871c.m2736a() && C6240av.m2917a(this.f23870b, EnumC6236ar.ASSEMBLE_PUSH_HUAWEI) && EnumC6291y.HUAWEI.equals(C6247ba.m2900a(this.f23870b))) {
                if (!m2923b(EnumC6236ar.ASSEMBLE_PUSH_HUAWEI)) {
                    m2928a(EnumC6236ar.ASSEMBLE_PUSH_HUAWEI, C6218ab.m3044a(this.f23870b, EnumC6236ar.ASSEMBLE_PUSH_HUAWEI));
                }
                AbstractC6188c.m3165c("hw manager add to list");
            } else if (m2923b(EnumC6236ar.ASSEMBLE_PUSH_HUAWEI) && (c4 = m2920c(EnumC6236ar.ASSEMBLE_PUSH_HUAWEI)) != null) {
                m2929a(EnumC6236ar.ASSEMBLE_PUSH_HUAWEI);
                c4.mo2924b();
            }
            if (this.f23871c.m2735b()) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("ASSEMBLE_PUSH : ");
                sb2.append(" FCM user switch : " + this.f23871c.m2735b() + " FCM online switch : " + C6240av.m2917a(this.f23870b, EnumC6236ar.ASSEMBLE_PUSH_FCM) + " FCM isSupport : " + C6247ba.m2899b(this.f23870b));
                AbstractC6188c.m3173a(sb2.toString());
            }
            if (this.f23871c.m2735b() && C6240av.m2917a(this.f23870b, EnumC6236ar.ASSEMBLE_PUSH_FCM) && C6247ba.m2899b(this.f23870b)) {
                if (!m2923b(EnumC6236ar.ASSEMBLE_PUSH_FCM)) {
                    m2928a(EnumC6236ar.ASSEMBLE_PUSH_FCM, C6218ab.m3044a(this.f23870b, EnumC6236ar.ASSEMBLE_PUSH_FCM));
                }
                AbstractC6188c.m3165c("fcm manager add to list");
            } else if (m2923b(EnumC6236ar.ASSEMBLE_PUSH_FCM) && (c3 = m2920c(EnumC6236ar.ASSEMBLE_PUSH_FCM)) != null) {
                m2929a(EnumC6236ar.ASSEMBLE_PUSH_FCM);
                c3.mo2924b();
            }
            if (this.f23871c.m2734c()) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append("ASSEMBLE_PUSH : ");
                sb3.append(" COS user switch : " + this.f23871c.m2734c() + " COS online switch : " + C6240av.m2917a(this.f23870b, EnumC6236ar.ASSEMBLE_PUSH_COS) + " COS isSupport : " + C6247ba.m2898c(this.f23870b));
                AbstractC6188c.m3173a(sb3.toString());
            }
            if (this.f23871c.m2734c() && C6240av.m2917a(this.f23870b, EnumC6236ar.ASSEMBLE_PUSH_COS) && C6247ba.m2898c(this.f23870b)) {
                m2928a(EnumC6236ar.ASSEMBLE_PUSH_COS, C6218ab.m3044a(this.f23870b, EnumC6236ar.ASSEMBLE_PUSH_COS));
            } else if (m2923b(EnumC6236ar.ASSEMBLE_PUSH_COS) && (c2 = m2920c(EnumC6236ar.ASSEMBLE_PUSH_COS)) != null) {
                m2929a(EnumC6236ar.ASSEMBLE_PUSH_COS);
                c2.mo2924b();
            }
            if (this.f23871c.m2733d() && C6240av.m2917a(this.f23870b, EnumC6236ar.ASSEMBLE_PUSH_FTOS) && C6247ba.m2897d(this.f23870b)) {
                m2928a(EnumC6236ar.ASSEMBLE_PUSH_FTOS, C6218ab.m3044a(this.f23870b, EnumC6236ar.ASSEMBLE_PUSH_FTOS));
            } else if (m2923b(EnumC6236ar.ASSEMBLE_PUSH_FTOS) && (c = m2920c(EnumC6236ar.ASSEMBLE_PUSH_FTOS)) != null) {
                m2929a(EnumC6236ar.ASSEMBLE_PUSH_FTOS);
                c.mo2924b();
            }
        }
    }

    @Override // com.xiaomi.mipush.sdk.AbstractC6216a
    /* renamed from: a */
    public void mo2931a() {
        AbstractC6188c.m3173a("ASSEMBLE_PUSH : assemble push register");
        if (this.f23873e.size() <= 0) {
            m2921c();
        }
        if (this.f23873e.size() > 0) {
            for (AbstractC6216a aVar : this.f23873e.values()) {
                if (aVar != null) {
                    aVar.mo2931a();
                }
            }
            C6240av.m2918a(this.f23870b);
        }
    }

    /* renamed from: a */
    public void m2929a(EnumC6236ar arVar) {
        this.f23873e.remove(arVar);
    }

    /* renamed from: a */
    public void m2928a(EnumC6236ar arVar, AbstractC6216a aVar) {
        if (aVar != null) {
            if (this.f23873e.containsKey(arVar)) {
                this.f23873e.remove(arVar);
            }
            this.f23873e.put(arVar, aVar);
        }
    }

    /* renamed from: a */
    public void m2925a(C6283q qVar) {
        this.f23871c = qVar;
        this.f23872d = C6665aq.m676a(this.f23870b).m677a(EnumC6549hk.AggregatePushSwitch.m1596a(), true);
        if (this.f23871c.m2736a() || this.f23871c.m2735b() || this.f23871c.m2734c()) {
            C6665aq.m676a(this.f23870b).m674a(new C6238at(this, 101, "assemblePush"));
        }
    }

    @Override // com.xiaomi.mipush.sdk.AbstractC6216a
    /* renamed from: b */
    public void mo2924b() {
        AbstractC6188c.m3173a("ASSEMBLE_PUSH : assemble push unregister");
        for (AbstractC6216a aVar : this.f23873e.values()) {
            if (aVar != null) {
                aVar.mo2924b();
            }
        }
        this.f23873e.clear();
    }

    /* renamed from: b */
    public boolean m2923b(EnumC6236ar arVar) {
        return this.f23873e.containsKey(arVar);
    }

    /* renamed from: c */
    public AbstractC6216a m2920c(EnumC6236ar arVar) {
        return this.f23873e.get(arVar);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: d */
    public boolean m2919d(EnumC6236ar arVar) {
        boolean z = false;
        switch (arVar) {
            case ASSEMBLE_PUSH_HUAWEI:
                C6283q qVar = this.f23871c;
                if (qVar != null) {
                    return qVar.m2736a();
                }
                return false;
            case ASSEMBLE_PUSH_FCM:
                C6283q qVar2 = this.f23871c;
                if (qVar2 != null) {
                    return qVar2.m2735b();
                }
                return false;
            case ASSEMBLE_PUSH_COS:
                C6283q qVar3 = this.f23871c;
                if (qVar3 != null) {
                    z = qVar3.m2734c();
                    break;
                }
                break;
            case ASSEMBLE_PUSH_FTOS:
                break;
            default:
                return false;
        }
        C6283q qVar4 = this.f23871c;
        return qVar4 != null ? qVar4.m2733d() : z;
    }
}
