package android.support.p019v4.provider;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.provider.DocumentsContract;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import java.io.File;

/* renamed from: android.support.v4.provider.DocumentFile */
/* loaded from: classes3.dex */
public abstract class DocumentFile {
    static final String TAG = "DocumentFile";
    @AbstractC0209ag
    private final DocumentFile mParent;

    public abstract boolean canRead();

    public abstract boolean canWrite();

    @AbstractC0209ag
    public abstract DocumentFile createDirectory(@AbstractC0208af String str);

    @AbstractC0209ag
    public abstract DocumentFile createFile(@AbstractC0208af String str, @AbstractC0208af String str2);

    public abstract boolean delete();

    public abstract boolean exists();

    @AbstractC0209ag
    public abstract String getName();

    @AbstractC0209ag
    public abstract String getType();

    @AbstractC0208af
    public abstract Uri getUri();

    public abstract boolean isDirectory();

    public abstract boolean isFile();

    public abstract boolean isVirtual();

    public abstract long lastModified();

    public abstract long length();

    @AbstractC0208af
    public abstract DocumentFile[] listFiles();

    public abstract boolean renameTo(@AbstractC0208af String str);

    /* JADX INFO: Access modifiers changed from: package-private */
    public DocumentFile(@AbstractC0209ag DocumentFile documentFile) {
        this.mParent = documentFile;
    }

    @AbstractC0208af
    public static DocumentFile fromFile(@AbstractC0208af File file) {
        return new RawDocumentFile(null, file);
    }

    @AbstractC0209ag
    public static DocumentFile fromSingleUri(@AbstractC0208af Context context, @AbstractC0208af Uri uri) {
        if (Build.VERSION.SDK_INT >= 19) {
            return new SingleDocumentFile(null, context, uri);
        }
        return null;
    }

    @AbstractC0209ag
    public static DocumentFile fromTreeUri(@AbstractC0208af Context context, @AbstractC0208af Uri uri) {
        if (Build.VERSION.SDK_INT >= 21) {
            return new TreeDocumentFile(null, context, DocumentsContract.buildDocumentUriUsingTree(uri, DocumentsContract.getTreeDocumentId(uri)));
        }
        return null;
    }

    public static boolean isDocumentUri(@AbstractC0208af Context context, @AbstractC0209ag Uri uri) {
        if (Build.VERSION.SDK_INT >= 19) {
            return DocumentsContract.isDocumentUri(context, uri);
        }
        return false;
    }

    @AbstractC0209ag
    public DocumentFile getParentFile() {
        return this.mParent;
    }

    @AbstractC0209ag
    public DocumentFile findFile(@AbstractC0208af String str) {
        DocumentFile[] listFiles;
        for (DocumentFile documentFile : listFiles()) {
            if (str.equals(documentFile.getName())) {
                return documentFile;
            }
        }
        return null;
    }
}
