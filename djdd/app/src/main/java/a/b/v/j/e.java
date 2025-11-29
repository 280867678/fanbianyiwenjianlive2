package a.b.v.j;

import a.b.a.h0;
import android.net.Uri;
import android.util.Log;
import android.webkit.MimeTypeMap;
import d.g.a.a.t;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

/* compiled from: RawDocumentFile.java */
/* loaded from: classes.dex */
class e extends a {

    /* renamed from: c  reason: collision with root package name */
    private File f474c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(@h0 a aVar, File file) {
        super(aVar);
        this.f474c = file;
    }

    @Override // a.b.v.j.a
    @h0
    public a a(String str, String str2) {
        String extensionFromMimeType = MimeTypeMap.getSingleton().getExtensionFromMimeType(str);
        if (extensionFromMimeType != null) {
            str2 = str2 + "." + extensionFromMimeType;
        }
        File file = new File(this.f474c, str2);
        try {
            file.createNewFile();
            return new e(this, file);
        } catch (IOException e2) {
            Log.w("DocumentFile", "Failed to createFile: " + e2);
            return null;
        }
    }

    @Override // a.b.v.j.a
    public boolean b() {
        return this.f474c.canWrite();
    }

    @Override // a.b.v.j.a
    public boolean c() {
        b(this.f474c);
        return this.f474c.delete();
    }

    @Override // a.b.v.j.a
    public boolean d() {
        return this.f474c.exists();
    }

    @Override // a.b.v.j.a
    public String e() {
        return this.f474c.getName();
    }

    @Override // a.b.v.j.a
    @h0
    public String g() {
        if (this.f474c.isDirectory()) {
            return null;
        }
        return d(this.f474c.getName());
    }

    @Override // a.b.v.j.a
    public Uri h() {
        return Uri.fromFile(this.f474c);
    }

    @Override // a.b.v.j.a
    public boolean i() {
        return this.f474c.isDirectory();
    }

    @Override // a.b.v.j.a
    public boolean j() {
        return this.f474c.isFile();
    }

    @Override // a.b.v.j.a
    public boolean k() {
        return false;
    }

    @Override // a.b.v.j.a
    public long l() {
        return this.f474c.lastModified();
    }

    @Override // a.b.v.j.a
    public long m() {
        return this.f474c.length();
    }

    @Override // a.b.v.j.a
    public a[] n() {
        ArrayList arrayList = new ArrayList();
        File[] listFiles = this.f474c.listFiles();
        if (listFiles != null) {
            for (File file : listFiles) {
                arrayList.add(new e(this, file));
            }
        }
        return (a[]) arrayList.toArray(new a[arrayList.size()]);
    }

    private static boolean b(File file) {
        File[] listFiles = file.listFiles();
        if (listFiles == null) {
            return true;
        }
        boolean z = true;
        for (File file2 : listFiles) {
            if (file2.isDirectory()) {
                z &= b(file2);
            }
            if (!file2.delete()) {
                Log.w("DocumentFile", "Failed to delete " + file2);
                z = false;
            }
        }
        return z;
    }

    private static String d(String str) {
        int lastIndexOf = str.lastIndexOf(46);
        if (lastIndexOf < 0) {
            return t.APPLICATION_OCTET_STREAM;
        }
        String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(str.substring(lastIndexOf + 1).toLowerCase());
        return mimeTypeFromExtension != null ? mimeTypeFromExtension : t.APPLICATION_OCTET_STREAM;
    }

    @Override // a.b.v.j.a
    public boolean c(String str) {
        File file = new File(this.f474c.getParentFile(), str);
        if (!this.f474c.renameTo(file)) {
            return false;
        }
        this.f474c = file;
        return true;
    }

    @Override // a.b.v.j.a
    @h0
    public a a(String str) {
        File file = new File(this.f474c, str);
        if (file.isDirectory() || file.mkdir()) {
            return new e(this, file);
        }
        return null;
    }

    @Override // a.b.v.j.a
    public boolean a() {
        return this.f474c.canRead();
    }
}
