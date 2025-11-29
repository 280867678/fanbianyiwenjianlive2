package b.e.b;

import android.net.Uri;
import android.util.Log;
import android.webkit.MimeTypeMap;
import androidx.annotation.Nullable;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

/* compiled from: RawDocumentFile.java */
/* loaded from: classes.dex */
class c extends a {

    /* renamed from: c  reason: collision with root package name */
    private File f2493c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(@Nullable a aVar, File file) {
        super(aVar);
        this.f2493c = file;
    }

    @Override // b.e.b.a
    @Nullable
    public a a(String str, String str2) {
        String extensionFromMimeType = MimeTypeMap.getSingleton().getExtensionFromMimeType(str);
        if (extensionFromMimeType != null) {
            str2 = str2 + "." + extensionFromMimeType;
        }
        File file = new File(this.f2493c, str2);
        try {
            file.createNewFile();
            return new c(this, file);
        } catch (IOException e) {
            Log.w("DocumentFile", "Failed to createFile: " + e);
            return null;
        }
    }

    @Override // b.e.b.a
    public boolean b() {
        return this.f2493c.canWrite();
    }

    @Override // b.e.b.a
    public boolean c() {
        b(this.f2493c);
        return this.f2493c.delete();
    }

    @Override // b.e.b.a
    public boolean d() {
        return this.f2493c.exists();
    }

    @Override // b.e.b.a
    public String e() {
        return this.f2493c.getName();
    }

    @Override // b.e.b.a
    @Nullable
    public String g() {
        if (this.f2493c.isDirectory()) {
            return null;
        }
        return d(this.f2493c.getName());
    }

    @Override // b.e.b.a
    public Uri h() {
        return Uri.fromFile(this.f2493c);
    }

    @Override // b.e.b.a
    public boolean i() {
        return this.f2493c.isDirectory();
    }

    @Override // b.e.b.a
    public boolean j() {
        return this.f2493c.isFile();
    }

    @Override // b.e.b.a
    public boolean k() {
        return false;
    }

    @Override // b.e.b.a
    public long l() {
        return this.f2493c.lastModified();
    }

    @Override // b.e.b.a
    public long m() {
        return this.f2493c.length();
    }

    @Override // b.e.b.a
    public a[] n() {
        ArrayList arrayList = new ArrayList();
        File[] listFiles = this.f2493c.listFiles();
        if (listFiles != null) {
            for (File file : listFiles) {
                arrayList.add(new c(this, file));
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
            return "application/octet-stream";
        }
        String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(str.substring(lastIndexOf + 1).toLowerCase());
        return mimeTypeFromExtension != null ? mimeTypeFromExtension : "application/octet-stream";
    }

    @Override // b.e.b.a
    public boolean c(String str) {
        File file = new File(this.f2493c.getParentFile(), str);
        if (!this.f2493c.renameTo(file)) {
            return false;
        }
        this.f2493c = file;
        return true;
    }

    @Override // b.e.b.a
    @Nullable
    public a a(String str) {
        File file = new File(this.f2493c, str);
        if (file.isDirectory() || file.mkdir()) {
            return new c(this, file);
        }
        return null;
    }

    @Override // b.e.b.a
    public boolean a() {
        return this.f2493c.canRead();
    }
}
