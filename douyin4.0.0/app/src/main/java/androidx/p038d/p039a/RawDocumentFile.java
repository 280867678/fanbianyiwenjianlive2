package androidx.p038d.p039a;

import android.net.Uri;
import android.util.Log;
import android.webkit.MimeTypeMap;
import androidx.annotation.Nullable;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

/* renamed from: androidx.d.a.c */
/* loaded from: classes.dex */
class RawDocumentFile extends DocumentFile {

    /* renamed from: b */
    private File f5789b;

    @Override // androidx.p038d.p039a.DocumentFile
    /* renamed from: g */
    public boolean mo37999g() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public RawDocumentFile(@Nullable DocumentFile aVar, File file) {
        super(aVar);
        this.f5789b = file;
    }

    @Override // androidx.p038d.p039a.DocumentFile
    @Nullable
    /* renamed from: a */
    public DocumentFile mo38005a(String str, String str2) {
        String extensionFromMimeType = MimeTypeMap.getSingleton().getExtensionFromMimeType(str);
        if (extensionFromMimeType != null) {
            str2 = str2 + "." + extensionFromMimeType;
        }
        File file = new File(this.f5789b, str2);
        try {
            file.createNewFile();
            return new RawDocumentFile(this, file);
        } catch (IOException e) {
            Log.w("DocumentFile", "Failed to createFile: " + e);
            return null;
        }
    }

    @Override // androidx.p038d.p039a.DocumentFile
    @Nullable
    /* renamed from: a */
    public DocumentFile mo38006a(String str) {
        File file = new File(this.f5789b, str);
        if (file.isDirectory() || file.mkdir()) {
            return new RawDocumentFile(this, file);
        }
        return null;
    }

    @Override // androidx.p038d.p039a.DocumentFile
    /* renamed from: a */
    public Uri mo38009a() {
        return Uri.fromFile(this.f5789b);
    }

    @Override // androidx.p038d.p039a.DocumentFile
    /* renamed from: b */
    public String mo38004b() {
        return this.f5789b.getName();
    }

    @Override // androidx.p038d.p039a.DocumentFile
    @Nullable
    /* renamed from: c */
    public String mo38003c() {
        if (this.f5789b.isDirectory()) {
            return null;
        }
        return m38010d(this.f5789b.getName());
    }

    @Override // androidx.p038d.p039a.DocumentFile
    /* renamed from: e */
    public boolean mo38001e() {
        return this.f5789b.isDirectory();
    }

    @Override // androidx.p038d.p039a.DocumentFile
    /* renamed from: f */
    public boolean mo38000f() {
        return this.f5789b.isFile();
    }

    @Override // androidx.p038d.p039a.DocumentFile
    /* renamed from: h */
    public long mo37998h() {
        return this.f5789b.lastModified();
    }

    @Override // androidx.p038d.p039a.DocumentFile
    /* renamed from: i */
    public long mo37997i() {
        return this.f5789b.length();
    }

    @Override // androidx.p038d.p039a.DocumentFile
    /* renamed from: j */
    public boolean mo37996j() {
        return this.f5789b.canRead();
    }

    @Override // androidx.p038d.p039a.DocumentFile
    /* renamed from: k */
    public boolean mo37995k() {
        return this.f5789b.canWrite();
    }

    @Override // androidx.p038d.p039a.DocumentFile
    /* renamed from: l */
    public boolean mo37994l() {
        m38011b(this.f5789b);
        return this.f5789b.delete();
    }

    @Override // androidx.p038d.p039a.DocumentFile
    /* renamed from: m */
    public boolean mo37993m() {
        return this.f5789b.exists();
    }

    @Override // androidx.p038d.p039a.DocumentFile
    /* renamed from: n */
    public DocumentFile[] mo37992n() {
        ArrayList arrayList = new ArrayList();
        File[] listFiles = this.f5789b.listFiles();
        if (listFiles != null) {
            for (File file : listFiles) {
                arrayList.add(new RawDocumentFile(this, file));
            }
        }
        return (DocumentFile[]) arrayList.toArray(new DocumentFile[arrayList.size()]);
    }

    @Override // androidx.p038d.p039a.DocumentFile
    /* renamed from: c */
    public boolean mo38002c(String str) {
        File file = new File(this.f5789b.getParentFile(), str);
        if (!this.f5789b.renameTo(file)) {
            return false;
        }
        this.f5789b = file;
        return true;
    }

    /* renamed from: d */
    private static String m38010d(String str) {
        int lastIndexOf = str.lastIndexOf(46);
        if (lastIndexOf < 0) {
            return "application/octet-stream";
        }
        String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(str.substring(lastIndexOf + 1).toLowerCase());
        return mimeTypeFromExtension != null ? mimeTypeFromExtension : "application/octet-stream";
    }

    /* renamed from: b */
    private static boolean m38011b(File file) {
        File[] listFiles = file.listFiles();
        if (listFiles == null) {
            return true;
        }
        boolean z = true;
        for (File file2 : listFiles) {
            if (file2.isDirectory()) {
                z &= m38011b(file2);
            }
            if (!file2.delete()) {
                Log.w("DocumentFile", "Failed to delete " + file2);
                z = false;
            }
        }
        return z;
    }
}
