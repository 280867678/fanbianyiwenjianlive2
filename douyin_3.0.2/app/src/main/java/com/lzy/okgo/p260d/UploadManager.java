package com.lzy.okgo.p260d;

import android.content.ContentValues;
import android.database.Cursor;
import com.lzy.okgo.model.Progress;
import com.niming.weipa.model.PayType;
import java.util.List;

/* renamed from: com.lzy.okgo.d.i */
/* loaded from: classes2.dex */
public class UploadManager extends BaseDao<Progress> {
    @Override // com.lzy.okgo.p260d.BaseDao
    /* renamed from: e */
    public String mo10229e() {
        return "upload";
    }

    @Override // com.lzy.okgo.p260d.BaseDao
    /* renamed from: f */
    public void mo10228f() {
    }

    private UploadManager() {
        super(new DBHelper());
    }

    /* renamed from: g */
    public static UploadManager m10227g() {
        return C4629a.f26164a;
    }

    /* compiled from: UploadManager.java */
    /* renamed from: com.lzy.okgo.d.i$a */
    /* loaded from: classes2.dex */
    private static class C4629a {

        /* renamed from: a */
        private static final UploadManager f26164a = new UploadManager();

        private C4629a() {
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
    public Progress m10234a(String str) {
        return m10275c("tag=?", new String[]{str});
    }

    /* renamed from: b */
    public void m10231b(String str) {
        m10288a("tag=?", new String[]{str});
    }

    /* renamed from: b */
    public boolean m10232b(Progress progress) {
        return m10289a((UploadManager) progress, "tag=?", new String[]{progress.tag});
    }

    /* renamed from: a */
    public boolean m10237a(ContentValues contentValues, String str) {
        return m10301a(contentValues, "tag=?", new String[]{str});
    }

    /* renamed from: h */
    public List<Progress> m10226h() {
        return m10286a(null, null, null, null, null, "date ASC", null);
    }

    /* renamed from: i */
    public List<Progress> m10225i() {
        return m10286a(null, "status=?", new String[]{PayType.TYPE_DAICONG}, null, null, "date ASC", null);
    }

    /* renamed from: j */
    public List<Progress> m10224j() {
        return m10286a(null, "status not in(?)", new String[]{PayType.TYPE_DAICONG}, null, null, "date ASC", null);
    }

    /* renamed from: k */
    public boolean m10223k() {
        return m10277c();
    }
}
