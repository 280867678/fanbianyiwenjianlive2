package com.one.cucumber.p282e.p284b;

import com.one.cucumber.constants.C8917j;
import com.one.cucumber.entity.UserInfoBean;
import com.one.cucumber.p282e.p283a.C8938d;
import com.one.cucumber.p282e.p285c.C8948b;
import com.one.cucumber.utils.C10633an;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.one.cucumber.e.b.c */
/* loaded from: classes3.dex */
public class C8944c {

    /* renamed from: a */
    private static final long f29469a = 259200000;

    /* renamed from: a */
    public static void m41285a(int i) {
        if (m41283b() != null) {
            C8938d dVar = new C8938d();
            dVar.setLimitMovId(m41283b() + i);
            dVar.setMyInviteCode(m41283b());
            dVar.setSaveTime(System.currentTimeMillis());
            m41284a(dVar);
        }
    }

    /* renamed from: a */
    public static void m41284a(C8938d dVar) {
        if (m41283b() != null) {
            try {
                C8948b.getInstance().getDbManager().saveOrUpdate(dVar);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: b */
    public static C8938d m41282b(int i) {
        List list;
        try {
            list = C8948b.getInstance().getDbManager().selector(C8938d.class).where("mic", "=", m41283b()).and(C8917j.C8922e.f29413e, "=", m41283b() + i).limit(1).findAll();
        } catch (Exception e) {
            e.printStackTrace();
            list = null;
        }
        if (list == null || list.size() < 1) {
            return null;
        }
        return (C8938d) list.get(0);
    }

    /* renamed from: b */
    public static void m41281b(C8938d dVar) {
        try {
            C8948b.getInstance().getDbManager().replace(dVar);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: c */
    public static void m41280c(int i) {
        if (m41283b() != null) {
            C8938d dVar = new C8938d();
            dVar.setMyInviteCode(m41283b());
            dVar.setLimitMovId(m41283b() + i);
            dVar.setSaveTime(System.currentTimeMillis());
            m41281b(dVar);
        }
    }

    /* renamed from: a */
    public static void m41286a() {
        List arrayList = new ArrayList();
        try {
            arrayList = C8948b.getInstance().getDbManager().findAll(C8938d.class);
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (arrayList != null) {
            try {
                if (arrayList.size() > 0) {
                    for (int i = 0; i < arrayList.size(); i++) {
                        C8938d dVar = (C8938d) arrayList.get(i);
                        if (System.currentTimeMillis() - dVar.getSaveTime() > 259200000) {
                            m41279c(dVar);
                        }
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* renamed from: c */
    public static void m41279c(C8938d dVar) {
        try {
            C8948b.getInstance().getDbManager().delete(dVar);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: b */
    public static String m41283b() {
        UserInfoBean l = C10633an.m36595a().m36558l();
        if (l != null) {
            return l.getMyInviteCode();
        }
        return null;
    }
}
