package com.lzy.okgo.p260d;

import android.content.ContentValues;
import android.database.Cursor;
import com.lzy.okgo.model.Progress;
import com.niming.weipa.model.PayType;
import java.util.List;

/* renamed from: com.lzy.okgo.d.g */
/* loaded from: classes2.dex */
public class DownloadManager extends BaseDao<Progress> {
    @Override // com.lzy.okgo.p260d.BaseDao
    /* renamed from: e */
    public String mo10229e() {
        return "download";
    }

    @Override // com.lzy.okgo.p260d.BaseDao
    /* renamed from: f */
    public void mo10228f() {
    }

    private DownloadManager() {
        super(new DBHelper());
    }

    /* renamed from: g */
    public static DownloadManager m10248g() {
        return C4627a.f26161a;
    }

    /* compiled from: DownloadManager.java */
    /* renamed from: com.lzy.okgo.d.g$a */
    /* loaded from: classes2.dex */
    private static class C4627a {

        /* renamed from: a */
        private static final DownloadManager f26161a = new DownloadManager();

        private C4627a() {
        }
    }

    /* renamed from: b */
    public Progress mo10236a(Cursor cursor) {
        return Progress.parseCursorToBean(cursor);
    }

    /* renamed from: a */
    public ContentValues mo10230c(Progress progress) {
        return Progress.buildContentValues(progress);
    }

    /* renamed from: a */
    public Progress m10252a(String str) {
        return m10275c("tag=?", new String[]{str});
    }

    /* renamed from: b */
    public void m10249b(String str) {
        m10288a("tag=?", new String[]{str});
    }

    /* renamed from: b */
    public boolean m10250b(Progress progress) {
        return m10289a((DownloadManager) progress, "tag=?", new String[]{progress.tag});
    }

    /* renamed from: a */
    public boolean m10254a(ContentValues contentValues, String str) {
        return m10301a(contentValues, "tag=?", new String[]{str});
    }

    /* renamed from: h */
    public List<Progress> m10247h() {
        return m10286a(null, null, null, null, null, "date ASC", null);
    }

    /* renamed from: i */
    public List<Progress> m10246i() {
        return m10286a(null, "status=?", new String[]{PayType.TYPE_DAICONG}, null, null, "date ASC", null);
    }

    /* renamed from: j */
    public List<Progress> m10245j() {
        return m10286a(null, "status not in(?)", new String[]{PayType.TYPE_DAICONG}, null, null, "date ASC", null);
    }

    /* renamed from: k */
    public boolean m10244k() {
        return m10277c();
    }
}
