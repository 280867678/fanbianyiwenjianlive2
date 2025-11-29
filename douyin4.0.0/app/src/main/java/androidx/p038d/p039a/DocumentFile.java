package androidx.p038d.p039a;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.provider.DocumentsContract;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.File;

/* renamed from: androidx.d.a.a */
/* loaded from: classes.dex */
public abstract class DocumentFile {

    /* renamed from: a */
    static final String f5785a = "DocumentFile";
    @Nullable

    /* renamed from: b */
    private final DocumentFile f5786b;

    @NonNull
    /* renamed from: a */
    public abstract Uri mo38009a();

    @Nullable
    /* renamed from: a */
    public abstract DocumentFile mo38006a(@NonNull String str);

    @Nullable
    /* renamed from: a */
    public abstract DocumentFile mo38005a(@NonNull String str, @NonNull String str2);

    @Nullable
    /* renamed from: b */
    public abstract String mo38004b();

    @Nullable
    /* renamed from: c */
    public abstract String mo38003c();

    /* renamed from: c */
    public abstract boolean mo38002c(@NonNull String str);

    /* renamed from: e */
    public abstract boolean mo38001e();

    /* renamed from: f */
    public abstract boolean mo38000f();

    /* renamed from: g */
    public abstract boolean mo37999g();

    /* renamed from: h */
    public abstract long mo37998h();

    /* renamed from: i */
    public abstract long mo37997i();

    /* renamed from: j */
    public abstract boolean mo37996j();

    /* renamed from: k */
    public abstract boolean mo37995k();

    /* renamed from: l */
    public abstract boolean mo37994l();

    /* renamed from: m */
    public abstract boolean mo37993m();

    @NonNull
    /* renamed from: n */
    public abstract DocumentFile[] mo37992n();

    /* JADX INFO: Access modifiers changed from: package-private */
    public DocumentFile(@Nullable DocumentFile aVar) {
        this.f5786b = aVar;
    }

    @NonNull
    /* renamed from: a */
    public static DocumentFile m38032a(@NonNull File file) {
        return new RawDocumentFile(null, file);
    }

    @Nullable
    /* renamed from: a */
    public static DocumentFile m38033a(@NonNull Context context, @NonNull Uri uri) {
        if (Build.VERSION.SDK_INT >= 19) {
            return new SingleDocumentFile(null, context, uri);
        }
        return null;
    }

    @Nullable
    /* renamed from: b */
    public static DocumentFile m38031b(@NonNull Context context, @NonNull Uri uri) {
        if (Build.VERSION.SDK_INT >= 21) {
            return new TreeDocumentFile(null, context, DocumentsContract.buildDocumentUriUsingTree(uri, DocumentsContract.getTreeDocumentId(uri)));
        }
        return null;
    }

    /* renamed from: c */
    public static boolean m38029c(@NonNull Context context, @Nullable Uri uri) {
        if (Build.VERSION.SDK_INT >= 19) {
            return DocumentsContract.isDocumentUri(context, uri);
        }
        return false;
    }

    @Nullable
    /* renamed from: d */
    public DocumentFile m38028d() {
        return this.f5786b;
    }

    @Nullable
    /* renamed from: b */
    public DocumentFile m38030b(@NonNull String str) {
        DocumentFile[] n;
        for (DocumentFile aVar : mo37992n()) {
            if (str.equals(aVar.mo38004b())) {
                return aVar;
            }
        }
        return null;
    }
}
