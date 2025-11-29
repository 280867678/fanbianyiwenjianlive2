package com.one.cucumber.p282e.p284b;

import com.one.cucumber.constants.C8917j;
import com.one.cucumber.entity.UserInfoBean;
import com.one.cucumber.p282e.p283a.C8937c;
import com.one.cucumber.p282e.p285c.C8948b;
import com.one.cucumber.utils.C10633an;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.one.cucumber.e.b.b */
/* loaded from: classes3.dex */
public class C8943b {

    /* renamed from: a */
    private static final long f29468a = 259200000;

    /* renamed from: a */
    public static void m41293a(int i) {
        if (m41291b() != null) {
            C8937c cVar = new C8937c();
            cVar.setHotMovId(m41291b() + i);
            cVar.setMyInviteCode(m41291b());
            cVar.setSaveHotTime(System.currentTimeMillis());
            m41289b(cVar);
        }
    }

    /* renamed from: b */
    private static void m41289b(C8937c cVar) {
        if (m41291b() != null) {
            try {
                C8948b.getInstance().getDbManager().saveOrUpdate(cVar);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: b */
    public static C8937c m41290b(int i) {
        List list;
        try {
            list = C8948b.getInstance().getDbManager().selector(C8937c.class).where(C8917j.C8921d.f29406c, "=", m41291b()).and(C8917j.C8921d.f29408e, "=", m41291b() + i).limit(1).findAll();
        } catch (Exception e) {
            e.printStackTrace();
            list = null;
        }
        if (list == null || list.size() < 1) {
            return null;
        }
        return (C8937c) list.get(0);
    }

    /* renamed from: c */
    private static void m41287c(C8937c cVar) {
        try {
            C8948b.getInstance().getDbManager().replace(cVar);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: c */
    public static void m41288c(int i) {
        if (m41291b() != null) {
            C8937c cVar = new C8937c();
            cVar.setMyInviteCode(m41291b());
            cVar.setHotMovId(m41291b() + i);
            cVar.setSaveHotTime(System.currentTimeMillis());
            m41287c(cVar);
        }
    }

    /* renamed from: a */
    public static void m41292a(C8937c cVar) {
        try {
            C8948b.getInstance().getDbManager().delete(cVar);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    public static void m41294a() {
        List arrayList = new ArrayList();
        try {
            arrayList = C8948b.getInstance().getDbManager().findAll(C8937c.class);
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (arrayList != null) {
            try {
                if (arrayList.size() > 0) {
                    for (int i = 0; i < arrayList.size(); i++) {
                        C8937c cVar = (C8937c) arrayList.get(i);
                        if (System.currentTimeMillis() - cVar.getSaveHotTime() > 259200000) {
                            m41292a(cVar);
                        }
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* renamed from: b */
    public static String m41291b() {
        UserInfoBean l = C10633an.m36595a().m36558l();
        if (l != null) {
            return l.getMyInviteCode();
        }
        return null;
    }
}
