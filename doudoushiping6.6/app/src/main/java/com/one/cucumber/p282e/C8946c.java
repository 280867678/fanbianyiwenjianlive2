package com.one.cucumber.p282e;

import com.one.cucumber.constants.C8899c;
import com.one.cucumber.p282e.p283a.C8936b;
import com.one.cucumber.p282e.p285c.C8947a;
import java.util.ArrayList;
import java.util.List;
import org.xutils.common.util.KeyValue;
import org.xutils.p602db.sqlite.WhereBuilder;
import org.xutils.p603ex.DbException;

/* renamed from: com.one.cucumber.e.c */
/* loaded from: classes3.dex */
public class C8946c {
    /* renamed from: a */
    public static void m41263a(C8936b bVar) throws DbException {
        if (m41258c(bVar) != null) {
            m41260b(bVar);
        } else {
            C8947a.getInstance().getDbManager().save(bVar);
        }
    }

    /* renamed from: a */
    public static List<C8936b> m41264a() throws DbException {
        List<C8936b> findAll = C8947a.getInstance().getDbManager().findAll(C8936b.class);
        return findAll == null ? new ArrayList() : findAll;
    }

    /* renamed from: b */
    public static void m41260b(C8936b bVar) throws DbException {
        KeyValue keyValue = new KeyValue(C8899c.C8901b.f28958c, bVar.json);
        KeyValue keyValue2 = new KeyValue("d", bVar.param);
        KeyValue keyValue3 = new KeyValue(C8899c.C8901b.f28960e, Integer.valueOf(bVar.mode));
        KeyValue keyValue4 = new KeyValue(C8899c.C8901b.f28961f, bVar.url);
        KeyValue keyValue5 = new KeyValue(C8899c.C8901b.f28962g, Integer.valueOf(bVar.state));
        KeyValue keyValue6 = new KeyValue("h", Integer.valueOf(bVar.currentTime));
        KeyValue keyValue7 = new KeyValue("i", Integer.valueOf(bVar.totalTime));
        C8947a.getInstance().getDbManager().update(C8936b.class, WhereBuilder.m942b("d", "=", bVar.getParam()).and(C8899c.C8901b.f28961f, "=", bVar.getUrl()), keyValue, keyValue2, keyValue3, keyValue4, keyValue5, keyValue6, keyValue7);
    }

    /* renamed from: c */
    public static C8936b m41258c(C8936b bVar) throws DbException {
        List findAll = C8947a.getInstance().getDbManager().selector(C8936b.class).where("d", "=", bVar.getParam()).and(C8899c.C8901b.f28960e, "=", Integer.valueOf(bVar.getMode())).and(C8899c.C8901b.f28961f, "=", bVar.getUrl()).limit(1).findAll();
        if (findAll == null || findAll.size() < 1) {
            return null;
        }
        return (C8936b) findAll.get(0);
    }

    /* renamed from: a */
    public static C8936b m41262a(String str, String str2, int i) throws DbException {
        C8936b bVar = new C8936b();
        bVar.setParam(str);
        bVar.setMode(i);
        bVar.setUrl(str2);
        return m41258c(bVar);
    }

    /* renamed from: c */
    private static void m41259c() {
        try {
            C8947a.getInstance().getDbManager().delete(C8936b.class, WhereBuilder.m942b(C8899c.C8901b.f28960e, "=", 1));
        } catch (DbException e) {
            e.printStackTrace();
        }
    }

    /* renamed from: b */
    public static void m41261b() {
        m41259c();
        try {
            List<C8936b> a = m41264a();
            if (a != null) {
                for (int i = 0; i < a.size(); i++) {
                    C8936b bVar = a.get(i);
                    bVar.setState(1);
                    m41260b(bVar);
                }
            }
        } catch (DbException e) {
            e.printStackTrace();
        }
    }
}
