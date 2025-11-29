package a.b.v.j;

import a.b.a.g0;
import a.b.a.h0;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.provider.DocumentsContract;
import java.io.File;

/* compiled from: DocumentFile.java */
/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: b  reason: collision with root package name */
    static final String f424b = "DocumentFile";
    @h0

    /* renamed from: a  reason: collision with root package name */
    private final a f425a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(@h0 a aVar) {
        this.f425a = aVar;
    }

    @g0
    public static a a(@g0 File file) {
        return new e(null, file);
    }

    @h0
    public static a b(@g0 Context context, @g0 Uri uri) {
        if (Build.VERSION.SDK_INT >= 21) {
            return new h(null, context, DocumentsContract.buildDocumentUriUsingTree(uri, DocumentsContract.getTreeDocumentId(uri)));
        }
        return null;
    }

    public static boolean c(@g0 Context context, @h0 Uri uri) {
        if (Build.VERSION.SDK_INT >= 19) {
            return DocumentsContract.isDocumentUri(context, uri);
        }
        return false;
    }

    @h0
    public abstract a a(@g0 String str);

    @h0
    public abstract a a(@g0 String str, @g0 String str2);

    public abstract boolean a();

    public abstract boolean b();

    public abstract boolean c();

    public abstract boolean c(@g0 String str);

    public abstract boolean d();

    @h0
    public abstract String e();

    @h0
    public a f() {
        return this.f425a;
    }

    @h0
    public abstract String g();

    @g0
    public abstract Uri h();

    public abstract boolean i();

    public abstract boolean j();

    public abstract boolean k();

    public abstract long l();

    public abstract long m();

    @g0
    public abstract a[] n();

    @h0
    public static a a(@g0 Context context, @g0 Uri uri) {
        if (Build.VERSION.SDK_INT >= 19) {
            return new g(null, context, uri);
        }
        return null;
    }

    @h0
    public a b(@g0 String str) {
        a[] n;
        for (a aVar : n()) {
            if (str.equals(aVar.e())) {
                return aVar;
            }
        }
        return null;
    }
}
