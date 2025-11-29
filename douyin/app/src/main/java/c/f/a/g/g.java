package c.f.a.g;

import android.content.ContentValues;
import android.database.Cursor;
import com.lzy.okgo.model.Progress;
import com.niming.weipa.model.PayType;
import java.util.List;

/* compiled from: DownloadManager.java */
/* loaded from: classes2.dex */
public class g extends c.f.a.g.a<Progress> {

    /* compiled from: DownloadManager.java */
    /* loaded from: classes2.dex */
    private static class b {

        /* renamed from: a  reason: collision with root package name */
        private static final g f2818a = new g();

        private b() {
        }
    }

    public static g k() {
        return b.f2818a;
    }

    public Progress b(String str) {
        return c("tag=?", new String[]{str});
    }

    @Override // c.f.a.g.a
    public String b() {
        return "download";
    }

    @Override // c.f.a.g.a
    public void f() {
    }

    public boolean g() {
        return a();
    }

    public List<Progress> h() {
        return a(null, null, null, null, null, "date ASC", null);
    }

    public List<Progress> i() {
        return a(null, "status not in(?)", new String[]{PayType.TYPE_DAICONG}, null, null, "date ASC", null);
    }

    public List<Progress> j() {
        return a(null, "status=?", new String[]{PayType.TYPE_DAICONG}, null, null, "date ASC", null);
    }

    private g() {
        super(new e());
    }

    public boolean b(Progress progress) {
        return a((g) progress, "tag=?", new String[]{progress.tag});
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // c.f.a.g.a
    public Progress a(Cursor cursor) {
        return Progress.parseCursorToBean(cursor);
    }

    public ContentValues a(Progress progress) {
        return Progress.buildContentValues(progress);
    }

    public void a(String str) {
        a("tag=?", new String[]{str});
    }

    public boolean a(ContentValues contentValues, String str) {
        return a(contentValues, "tag=?", new String[]{str});
    }
}
