package androidx.p035d.p036a;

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
    static final String f4380a = "DocumentFile";
    @Nullable

    /* renamed from: b */
    private final DocumentFile f4381b;

    @NonNull
    /* renamed from: a */
    public abstract Uri mo34305a();

    @Nullable
    /* renamed from: a */
    public abstract DocumentFile mo34302a(@NonNull String str);

    @Nullable
    /* renamed from: a */
    public abstract DocumentFile mo34301a(@NonNull String str, @NonNull String str2);

    @Nullable
    /* renamed from: b */
    public abstract String mo34300b();

    @Nullable
    /* renamed from: c */
    public abstract String mo34299c();

    /* renamed from: c */
    public abstract boolean mo34298c(@NonNull String str);

    /* renamed from: e */
    public abstract boolean mo34297e();

    /* renamed from: f */
    public abstract boolean mo34296f();

    /* renamed from: g */
    public abstract boolean mo34295g();

    /* renamed from: h */
    public abstract long mo34294h();

    /* renamed from: i */
    public abstract long mo34293i();

    /* renamed from: j */
    public abstract boolean mo34292j();

    /* renamed from: k */
    public abstract boolean mo34291k();

    /* renamed from: l */
    public abstract boolean mo34290l();

    /* renamed from: m */
    public abstract boolean mo34289m();

    @NonNull
    /* renamed from: n */
    public abstract DocumentFile[] mo34288n();

    /* JADX INFO: Access modifiers changed from: package-private */
    public DocumentFile(@Nullable DocumentFile aVar) {
        this.f4381b = aVar;
    }

    @NonNull
    /* renamed from: a */
    public static DocumentFile m34328a(@NonNull File file) {
        return new RawDocumentFile(null, file);
    }

    @Nullable
    /* renamed from: a */
    public static DocumentFile m34329a(@NonNull Context context, @NonNull Uri uri) {
        if (Build.VERSION.SDK_INT >= 19) {
            return new SingleDocumentFile(null, context, uri);
        }
        return null;
    }

    @Nullable
    /* renamed from: b */
    public static DocumentFile m34327b(@NonNull Context context, @NonNull Uri uri) {
        if (Build.VERSION.SDK_INT >= 21) {
            return new TreeDocumentFile(null, context, DocumentsContract.buildDocumentUriUsingTree(uri, DocumentsContract.getTreeDocumentId(uri)));
        }
        return null;
    }

    /* renamed from: c */
    public static boolean m34325c(@NonNull Context context, @Nullable Uri uri) {
        if (Build.VERSION.SDK_INT >= 19) {
            return DocumentsContract.isDocumentUri(context, uri);
        }
        return false;
    }

    @Nullable
    /* renamed from: d */
    public DocumentFile m34324d() {
        return this.f4381b;
    }

    @Nullable
    /* renamed from: b */
    public DocumentFile m34326b(@NonNull String str) {
        DocumentFile[] n;
        for (DocumentFile aVar : mo34288n()) {
            if (str.equals(aVar.mo34300b())) {
                return aVar;
            }
        }
        return null;
    }
}
