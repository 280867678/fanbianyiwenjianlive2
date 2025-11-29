package com.one.cucumber.p282e.p284b;

import com.one.cucumber.entity.UserInfoBean;
import com.one.cucumber.p282e.p283a.C8935a;
import com.one.cucumber.p282e.p285c.C8948b;
import com.one.cucumber.utils.C10633an;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.one.cucumber.e.b.a */
/* loaded from: classes4.dex */
public class C8942a {
    /* renamed from: a */
    public static void m41300a(int i) {
        if (m41296c() != null) {
            C8935a aVar = new C8935a();
            aVar.setMyInviteCode(m41296c());
            aVar.setMovId(String.valueOf(i));
            aVar.setSaveTime(System.currentTimeMillis());
            m41299a(aVar);
        }
    }

    /* renamed from: a */
    private static void m41299a(C8935a aVar) {
        if (m41296c() != null) {
            try {
                C8948b.getInstance().getDbManager().saveOrUpdate(aVar);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public static boolean m41301a() {
        return m41295d() != null;
    }

    /* renamed from: d */
    private static C8935a m41295d() {
        List list;
        try {
            list = C8948b.getInstance().getDbManager().selector(C8935a.class).where("mic", "=", m41296c()).limit(1).findAll();
        } catch (Exception e) {
            e.printStackTrace();
            list = null;
        }
        if (list == null || list.size() < 1) {
            return null;
        }
        return (C8935a) list.get(0);
    }

    /* renamed from: b */
    public static void m41298b() {
        List arrayList = new ArrayList();
        try {
            arrayList = C8948b.getInstance().getDbManager().findAll(C8935a.class);
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (arrayList != null) {
            try {
                if (arrayList.size() > 0) {
                    for (int i = 0; i < arrayList.size(); i++) {
                        m41297b((C8935a) arrayList.get(i));
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* renamed from: b */
    private static void m41297b(C8935a aVar) {
        try {
            C8948b.getInstance().getDbManager().delete(aVar);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: c */
    public static String m41296c() {
        UserInfoBean l = C10633an.m36595a().m36558l();
        if (l != null) {
            return l.getMyInviteCode();
        }
        return null;
    }
}
