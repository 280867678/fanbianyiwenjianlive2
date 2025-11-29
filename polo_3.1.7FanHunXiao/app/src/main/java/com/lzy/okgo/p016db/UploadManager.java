package com.lzy.okgo.p016db;

import android.content.ContentValues;
import android.database.Cursor;
import com.lzy.okgo.model.Progress;
import java.util.List;

/* renamed from: com.lzy.okgo.db.UploadManager */
/* loaded from: classes.dex */
public class UploadManager extends BaseDao<Progress> {

    /* renamed from: com.lzy.okgo.db.UploadManager$UploadManagerHolder */
    /* loaded from: classes.dex */
    public static class UploadManagerHolder {
        public static final UploadManager instance = new UploadManager();
    }

    public static UploadManager getInstance() {
        return UploadManagerHolder.instance;
    }

    public boolean clear() {
        return deleteAll();
    }

    public void delete(String str) {
        delete("tag=?", new String[]{str});
    }

    public Progress get(String str) {
        return queryOne("tag=?", new String[]{str});
    }

    public List<Progress> getAll() {
        return query(null, null, null, null, null, "date ASC", null);
    }

    public List<Progress> getFinished() {
        return query(null, "status=?", new String[]{"5"}, null, null, "date ASC", null);
    }

    @Override // com.lzy.okgo.p016db.BaseDao
    public String getTableName() {
        return DBHelper.TABLE_UPLOAD;
    }

    public List<Progress> getUploading() {
        return query(null, "status not in(?)", new String[]{"5"}, null, null, "date ASC", null);
    }

    @Override // com.lzy.okgo.p016db.BaseDao
    public void unInit() {
    }

    public boolean update(Progress progress) {
        return update((UploadManager) progress, "tag=?", new String[]{progress.tag});
    }

    public UploadManager() {
        super(new DBHelper());
    }

    public ContentValues getContentValues(Progress progress) {
        return Progress.buildContentValues(progress);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.lzy.okgo.p016db.BaseDao
    public Progress parseCursorToBean(Cursor cursor) {
        return Progress.parseCursorToBean(cursor);
    }

    public boolean update(ContentValues contentValues, String str) {
        return update(contentValues, "tag=?", new String[]{str});
    }
}
