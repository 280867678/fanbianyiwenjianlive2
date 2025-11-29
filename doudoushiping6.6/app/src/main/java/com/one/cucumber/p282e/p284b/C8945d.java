package com.one.cucumber.p282e.p284b;

import com.google.gson.Gson;
import com.one.cucumber.constants.C8899c;
import com.one.cucumber.constants.C8917j;
import com.one.cucumber.entity.UploadInfo;
import com.one.cucumber.entity.UserInfoBean;
import com.one.cucumber.p282e.p283a.C8939e;
import com.one.cucumber.p282e.p285c.C8947a;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10723w;
import java.util.ArrayList;
import java.util.List;
import org.xutils.common.util.KeyValue;
import org.xutils.p602db.sqlite.WhereBuilder;

/* renamed from: com.one.cucumber.e.b.d */
/* loaded from: classes3.dex */
public class C8945d {
    /* renamed from: a */
    public static void m41277a(C8939e eVar) {
        C8939e b = m41274b(eVar);
        if (b != null) {
            m41271c(b);
            return;
        }
        try {
            eVar.myInviteCode = m41269d();
            C8947a.getInstance().getDbManager().save(eVar);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    public static void m41276a(UploadInfo uploadInfo) {
        C8939e b = m41273b(uploadInfo);
        if (b != null) {
            String json = new Gson().toJson(uploadInfo, UploadInfo.class);
            b.filePath = uploadInfo.getFilePath();
            b.json = json;
            b.myInviteCode = m41269d();
            m41271c(b);
            return;
        }
        C8939e eVar = new C8939e();
        String json2 = new Gson().toJson(uploadInfo, UploadInfo.class);
        eVar.filePath = uploadInfo.getFilePath();
        eVar.json = json2;
        eVar.myInviteCode = m41269d();
        m41277a(eVar);
    }

    /* renamed from: b */
    public static C8939e m41274b(C8939e eVar) {
        List list;
        try {
            list = C8947a.getInstance().getDbManager().selector(C8939e.class).where("path", "=", eVar.filePath).and(C8917j.C8921d.f29406c, "=", m41269d()).limit(1).findAll();
        } catch (Exception e) {
            e.printStackTrace();
            list = null;
        }
        if (list == null || list.size() < 1) {
            return null;
        }
        return (C8939e) list.get(0);
    }

    /* renamed from: b */
    public static C8939e m41273b(UploadInfo uploadInfo) {
        List list;
        try {
            list = C8947a.getInstance().getDbManager().selector(C8939e.class).where("path", "=", uploadInfo.getFilePath()).and(C8917j.C8921d.f29406c, "=", m41269d()).limit(1).findAll();
        } catch (Exception e) {
            e.printStackTrace();
            list = null;
        }
        if (list == null || list.size() < 1) {
            return null;
        }
        return (C8939e) list.get(0);
    }

    /* renamed from: c */
    public static void m41271c(C8939e eVar) {
        KeyValue keyValue = new KeyValue(C8899c.C8901b.f28958c, eVar.json);
        KeyValue keyValue2 = new KeyValue("path", eVar.filePath);
        KeyValue keyValue3 = new KeyValue(C8917j.C8921d.f29406c, eVar.myInviteCode);
        try {
            C8947a.getInstance().getDbManager().update(C8939e.class, WhereBuilder.m942b("path", "=", eVar.filePath).and(C8917j.C8921d.f29406c, "=", eVar.myInviteCode), keyValue, keyValue2, keyValue3);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: c */
    public static void m41270c(UploadInfo uploadInfo) {
        Gson gson = new Gson();
        C8939e eVar = new C8939e();
        eVar.json = gson.toJson(uploadInfo, UploadInfo.class);
        eVar.filePath = uploadInfo.getFilePath();
        eVar.myInviteCode = m41269d();
        m41271c(eVar);
    }

    /* renamed from: d */
    public static void m41268d(C8939e eVar) {
        try {
            C8947a.getInstance().getDbManager().delete(C8939e.class, WhereBuilder.m942b("path", "=", eVar.getFilePath()).and(C8917j.C8921d.f29406c, "=", eVar.getMyInviteCode()));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: d */
    public static void m41267d(UploadInfo uploadInfo) {
        Gson gson = new Gson();
        C8939e eVar = new C8939e();
        eVar.filePath = uploadInfo.getFilePath();
        eVar.json = gson.toJson(uploadInfo, UploadInfo.class);
        eVar.myInviteCode = m41269d();
        m41268d(eVar);
        C10723w.m36039a(uploadInfo.getSplitFileInfo().getBlockDir(), true);
    }

    /* renamed from: a */
    public static ArrayList<C8939e> m41278a() {
        List arrayList = new ArrayList();
        try {
            arrayList = C8947a.getInstance().getDbManager().selector(C8939e.class).where(C8917j.C8921d.f29406c, "=", m41269d()).findAll();
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        return (ArrayList) arrayList;
    }

    /* renamed from: b */
    public static ArrayList<UploadInfo> m41275b() {
        ArrayList<C8939e> a = m41278a();
        ArrayList<UploadInfo> arrayList = new ArrayList<>();
        for (int i = 0; i < a.size(); i++) {
            arrayList.add(a.get(i).getUploadVideoInfo());
        }
        return arrayList;
    }

    /* renamed from: e */
    public static boolean m41266e(UploadInfo uploadInfo) {
        return m41273b(uploadInfo) != null;
    }

    /* renamed from: c */
    public static void m41272c() {
        List arrayList = new ArrayList();
        try {
            arrayList = C8947a.getInstance().getDbManager().findAll(C8939e.class);
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (arrayList != null) {
            try {
                if (arrayList.size() > 0) {
                    Gson gson = new Gson();
                    for (int i = 0; i < arrayList.size(); i++) {
                        C8939e eVar = (C8939e) arrayList.get(i);
                        UploadInfo uploadVideoInfo = eVar.getUploadVideoInfo();
                        if (uploadVideoInfo.getStatus() != 2 || uploadVideoInfo.getStatus() != 3) {
                            uploadVideoInfo.setStatus(2);
                            C8939e eVar2 = new C8939e();
                            eVar2.json = gson.toJson(uploadVideoInfo, UploadInfo.class);
                            eVar2.filePath = uploadVideoInfo.getFilePath();
                            eVar2.myInviteCode = eVar.myInviteCode;
                            m41271c(eVar2);
                        }
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* renamed from: f */
    public static UploadInfo m41265f(UploadInfo uploadInfo) {
        C8939e b = m41273b(uploadInfo);
        if (b != null) {
            return b.getUploadVideoInfo();
        }
        return null;
    }

    /* renamed from: d */
    private static String m41269d() {
        UserInfoBean l = C10633an.m36595a().m36558l();
        if (l != null) {
            return l.getMyInviteCode();
        }
        return null;
    }
}
