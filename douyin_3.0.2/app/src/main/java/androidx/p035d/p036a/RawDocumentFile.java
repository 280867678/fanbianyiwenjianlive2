package androidx.p035d.p036a;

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
    private File f4384b;

    @Override // androidx.p035d.p036a.DocumentFile
    /* renamed from: g */
    public boolean mo34295g() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public RawDocumentFile(@Nullable DocumentFile aVar, File file) {
        super(aVar);
        this.f4384b = file;
    }

    @Override // androidx.p035d.p036a.DocumentFile
    @Nullable
    /* renamed from: a */
    public DocumentFile mo34301a(String str, String str2) {
        String extensionFromMimeType = MimeTypeMap.getSingleton().getExtensionFromMimeType(str);
        if (extensionFromMimeType != null) {
            str2 = str2 + "." + extensionFromMimeType;
        }
        File file = new File(this.f4384b, str2);
        try {
            file.createNewFile();
            return new RawDocumentFile(this, file);
        } catch (IOException e) {
            Log.w("DocumentFile", "Failed to createFile: " + e);
            return null;
        }
    }

    @Override // androidx.p035d.p036a.DocumentFile
    @Nullable
    /* renamed from: a */
    public DocumentFile mo34302a(String str) {
        File file = new File(this.f4384b, str);
        if (file.isDirectory() || file.mkdir()) {
            return new RawDocumentFile(this, file);
        }
        return null;
    }

    @Override // androidx.p035d.p036a.DocumentFile
    /* renamed from: a */
    public Uri mo34305a() {
        return Uri.fromFile(this.f4384b);
    }

    @Override // androidx.p035d.p036a.DocumentFile
    /* renamed from: b */
    public String mo34300b() {
        return this.f4384b.getName();
    }

    @Override // androidx.p035d.p036a.DocumentFile
    @Nullable
    /* renamed from: c */
    public String mo34299c() {
        if (this.f4384b.isDirectory()) {
            return null;
        }
        return m34306d(this.f4384b.getName());
    }

    @Override // androidx.p035d.p036a.DocumentFile
    /* renamed from: e */
    public boolean mo34297e() {
        return this.f4384b.isDirectory();
    }

    @Override // androidx.p035d.p036a.DocumentFile
    /* renamed from: f */
    public boolean mo34296f() {
        return this.f4384b.isFile();
    }

    @Override // androidx.p035d.p036a.DocumentFile
    /* renamed from: h */
    public long mo34294h() {
        return this.f4384b.lastModified();
    }

    @Override // androidx.p035d.p036a.DocumentFile
    /* renamed from: i */
    public long mo34293i() {
        return this.f4384b.length();
    }

    @Override // androidx.p035d.p036a.DocumentFile
    /* renamed from: j */
    public boolean mo34292j() {
        return this.f4384b.canRead();
    }

    @Override // androidx.p035d.p036a.DocumentFile
    /* renamed from: k */
    public boolean mo34291k() {
        return this.f4384b.canWrite();
    }

    @Override // androidx.p035d.p036a.DocumentFile
    /* renamed from: l */
    public boolean mo34290l() {
        m34307b(this.f4384b);
        return this.f4384b.delete();
    }

    @Override // androidx.p035d.p036a.DocumentFile
    /* renamed from: m */
    public boolean mo34289m() {
        return this.f4384b.exists();
    }

    @Override // androidx.p035d.p036a.DocumentFile
    /* renamed from: n */
    public DocumentFile[] mo34288n() {
        ArrayList arrayList = new ArrayList();
        File[] listFiles = this.f4384b.listFiles();
        if (listFiles != null) {
            for (File file : listFiles) {
                arrayList.add(new RawDocumentFile(this, file));
            }
        }
        return (DocumentFile[]) arrayList.toArray(new DocumentFile[arrayList.size()]);
    }

    @Override // androidx.p035d.p036a.DocumentFile
    /* renamed from: c */
    public boolean mo34298c(String str) {
        File file = new File(this.f4384b.getParentFile(), str);
        if (!this.f4384b.renameTo(file)) {
            return false;
        }
        this.f4384b = file;
        return true;
    }

    /* renamed from: d */
    private static String m34306d(String str) {
        int lastIndexOf = str.lastIndexOf(46);
        if (lastIndexOf < 0) {
            return "application/octet-stream";
        }
        String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(str.substring(lastIndexOf + 1).toLowerCase());
        return mimeTypeFromExtension != null ? mimeTypeFromExtension : "application/octet-stream";
    }

    /* renamed from: b */
    private static boolean m34307b(File file) {
        File[] listFiles = file.listFiles();
        if (listFiles == null) {
            return true;
        }
        boolean z = true;
        for (File file2 : listFiles) {
            if (file2.isDirectory()) {
                z &= m34307b(file2);
            }
            if (!file2.delete()) {
                Log.w("DocumentFile", "Failed to delete " + file2);
                z = false;
            }
        }
        return z;
    }
}
