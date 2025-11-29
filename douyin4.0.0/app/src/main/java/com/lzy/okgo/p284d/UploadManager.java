package com.lzy.okgo.p284d;

import android.content.ContentValues;
import android.database.Cursor;
import com.lzy.okgo.model.Progress;
import com.niming.weipa.model.PayType;
import java.util.List;

/* renamed from: com.lzy.okgo.d.i */
/* loaded from: classes2.dex */
public class UploadManager extends BaseDao<Progress> {
    @Override // com.lzy.okgo.p284d.BaseDao
    /* renamed from: e */
    public String mo12642e() {
        return "upload";
    }

    @Override // com.lzy.okgo.p284d.BaseDao
    /* renamed from: f */
    public void mo12641f() {
    }

    private UploadManager() {
        super(new DBHelper());
    }

    /* renamed from: g */
    public static UploadManager m12640g() {
        return C5018a.f28348a;
    }

    /* compiled from: UploadManager.java */
    /* renamed from: com.lzy.okgo.d.i$a */
    /* loaded from: classes2.dex */
    private static class C5018a {

        /* renamed from: a */
        private static final UploadManager f28348a = new UploadManager();

        private C5018a() {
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
    public Progress m12647a(String str) {
        return m12688c("tag=?", new String[]{str});
    }

    /* renamed from: b */
    public void m12644b(String str) {
        m12701a("tag=?", new String[]{str});
    }

    /* renamed from: b */
    public boolean m12645b(Progress progress) {
        return m12702a((UploadManager) progress, "tag=?", new String[]{progress.tag});
    }

    /* renamed from: a */
    public boolean m12650a(ContentValues contentValues, String str) {
        return m12714a(contentValues, "tag=?", new String[]{str});
    }

    /* renamed from: h */
    public List<Progress> m12639h() {
        return m12699a(null, null, null, null, null, "date ASC", null);
    }

    /* renamed from: i */
    public List<Progress> m12638i() {
        return m12699a(null, "status=?", new String[]{PayType.TYPE_DAICONG}, null, null, "date ASC", null);
    }

    /* renamed from: j */
    public List<Progress> m12637j() {
        return m12699a(null, "status not in(?)", new String[]{PayType.TYPE_DAICONG}, null, null, "date ASC", null);
    }

    /* renamed from: k */
    public boolean m12636k() {
        return m12690c();
    }
}
