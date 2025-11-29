package com.lzy.okgo.p284d;

import android.content.ContentValues;
import android.database.Cursor;
import com.lzy.okgo.model.Progress;
import com.niming.weipa.model.PayType;
import java.util.List;

/* renamed from: com.lzy.okgo.d.g */
/* loaded from: classes2.dex */
public class DownloadManager extends BaseDao<Progress> {
    @Override // com.lzy.okgo.p284d.BaseDao
    /* renamed from: e */
    public String mo12642e() {
        return "download";
    }

    @Override // com.lzy.okgo.p284d.BaseDao
    /* renamed from: f */
    public void mo12641f() {
    }

    private DownloadManager() {
        super(new DBHelper());
    }

    /* renamed from: g */
    public static DownloadManager m12661g() {
        return C5016a.f28345a;
    }

    /* compiled from: DownloadManager.java */
    /* renamed from: com.lzy.okgo.d.g$a */
    /* loaded from: classes2.dex */
    private static class C5016a {

        /* renamed from: a */
        private static final DownloadManager f28345a = new DownloadManager();

        private C5016a() {
        }
    }

    /* renamed from: b */
    public Progress mo12649a(Cursor cursor) {
        return Progress.parseCursorToBean(cursor);
    }

    /* renamed from: a */
    public ContentValues mo12643c(Progress progress) {
        return Progress.buildContentValues(progress);
    }

    /* renamed from: a */
    public Progress m12665a(String str) {
        return m12688c("tag=?", new String[]{str});
    }

    /* renamed from: b */
    public void m12662b(String str) {
        m12701a("tag=?", new String[]{str});
    }

    /* renamed from: b */
    public boolean m12663b(Progress progress) {
        return m12702a((DownloadManager) progress, "tag=?", new String[]{progress.tag});
    }

    /* renamed from: a */
    public boolean m12667a(ContentValues contentValues, String str) {
        return m12714a(contentValues, "tag=?", new String[]{str});
    }

    /* renamed from: h */
    public List<Progress> m12660h() {
        return m12699a(null, null, null, null, null, "date ASC", null);
    }

    /* renamed from: i */
    public List<Progress> m12659i() {
        return m12699a(null, "status=?", new String[]{PayType.TYPE_DAICONG}, null, null, "date ASC", null);
    }

    /* renamed from: j */
    public List<Progress> m12658j() {
        return m12699a(null, "status not in(?)", new String[]{PayType.TYPE_DAICONG}, null, null, "date ASC", null);
    }

    /* renamed from: k */
    public boolean m12657k() {
        return m12690c();
    }
}
