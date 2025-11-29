package androidx.core.view.q0;

import android.content.ClipDescription;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.ResultReceiver;
import android.text.TextUtils;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* compiled from: InputConnectionCompat.java */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private static final String f1192a = "androidx.core.view.inputmethod.InputConnectionCompat.COMMIT_CONTENT";

    /* renamed from: b  reason: collision with root package name */
    private static final String f1193b = "android.support.v13.view.inputmethod.InputConnectionCompat.COMMIT_CONTENT";

    /* renamed from: c  reason: collision with root package name */
    private static final String f1194c = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_URI";

    /* renamed from: d  reason: collision with root package name */
    private static final String f1195d = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_URI";
    private static final String e = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_DESCRIPTION";
    private static final String f = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_DESCRIPTION";
    private static final String g = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_LINK_URI";
    private static final String h = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_LINK_URI";
    private static final String i = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_OPTS";
    private static final String j = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_OPTS";
    private static final String k = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_FLAGS";
    private static final String l = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_FLAGS";
    private static final String m = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_RESULT_RECEIVER";
    private static final String n = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_RESULT_RECEIVER";
    public static final int o = 1;

    /* compiled from: InputConnectionCompat.java */
    /* loaded from: classes.dex */
    class a extends InputConnectionWrapper {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c f1196a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(InputConnection inputConnection, boolean z, c cVar) {
            super(inputConnection, z);
            this.f1196a = cVar;
        }

        @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
        public boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
            if (this.f1196a.a(androidx.core.view.q0.c.a(inputContentInfo), i, bundle)) {
                return true;
            }
            return super.commitContent(inputContentInfo, i, bundle);
        }
    }

    /* compiled from: InputConnectionCompat.java */
    /* renamed from: androidx.core.view.q0.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class C0034b extends InputConnectionWrapper {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c f1197a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0034b(InputConnection inputConnection, boolean z, c cVar) {
            super(inputConnection, z);
            this.f1197a = cVar;
        }

        @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
        public boolean performPrivateCommand(String str, Bundle bundle) {
            if (b.a(str, bundle, this.f1197a)) {
                return true;
            }
            return super.performPrivateCommand(str, bundle);
        }
    }

    /* compiled from: InputConnectionCompat.java */
    /* loaded from: classes.dex */
    public interface c {
        boolean a(androidx.core.view.q0.c cVar, int i, Bundle bundle);
    }

    static boolean a(@Nullable String str, @NonNull Bundle bundle, @NonNull c cVar) {
        boolean z;
        Throwable th;
        ResultReceiver resultReceiver;
        boolean z2 = false;
        z2 = false;
        if (bundle == null) {
            return false;
        }
        if (TextUtils.equals(f1192a, str)) {
            z = false;
        } else if (!TextUtils.equals(f1193b, str)) {
            return false;
        } else {
            z = true;
        }
        try {
            resultReceiver = (ResultReceiver) bundle.getParcelable(z ? n : m);
            try {
                Uri uri = (Uri) bundle.getParcelable(z ? f1195d : f1194c);
                ClipDescription clipDescription = (ClipDescription) bundle.getParcelable(z ? f : e);
                Uri uri2 = (Uri) bundle.getParcelable(z ? h : g);
                int i2 = bundle.getInt(z ? l : k);
                Bundle bundle2 = (Bundle) bundle.getParcelable(z ? j : i);
                if (!(uri == null || clipDescription == null)) {
                    z2 = cVar.a(new androidx.core.view.q0.c(uri, clipDescription, uri2), i2, bundle2);
                }
                if (resultReceiver != null) {
                    int i3 = z2 ? 1 : 0;
                    int i4 = z2 ? 1 : 0;
                    int i5 = z2 ? 1 : 0;
                    resultReceiver.send(i3, null);
                }
                return z2;
            } catch (Throwable th2) {
                th = th2;
                if (resultReceiver != null) {
                    resultReceiver.send(0, null);
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            resultReceiver = null;
        }
    }

    public static boolean a(@NonNull InputConnection inputConnection, @NonNull EditorInfo editorInfo, @NonNull androidx.core.view.q0.c cVar, int i2, @Nullable Bundle bundle) {
        boolean z;
        ClipDescription b2 = cVar.b();
        String[] a2 = androidx.core.view.q0.a.a(editorInfo);
        int length = a2.length;
        boolean z2 = false;
        int i3 = 0;
        while (true) {
            if (i3 >= length) {
                z = false;
                break;
            } else if (b2.hasMimeType(a2[i3])) {
                z = true;
                break;
            } else {
                i3++;
            }
        }
        if (!z) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 25) {
            return inputConnection.commitContent((InputContentInfo) cVar.f(), i2, bundle);
        }
        int b3 = androidx.core.view.q0.a.b(editorInfo);
        if (b3 == 2) {
            z2 = true;
        } else if (!(b3 == 3 || b3 == 4)) {
            return false;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putParcelable(z2 ? f1195d : f1194c, cVar.a());
        bundle2.putParcelable(z2 ? f : e, cVar.b());
        bundle2.putParcelable(z2 ? h : g, cVar.c());
        bundle2.putInt(z2 ? l : k, i2);
        bundle2.putParcelable(z2 ? j : i, bundle);
        return inputConnection.performPrivateCommand(z2 ? f1193b : f1192a, bundle2);
    }

    @NonNull
    public static InputConnection a(@NonNull InputConnection inputConnection, @NonNull EditorInfo editorInfo, @NonNull c cVar) {
        if (inputConnection == null) {
            throw new IllegalArgumentException("inputConnection must be non-null");
        } else if (editorInfo == null) {
            throw new IllegalArgumentException("editorInfo must be non-null");
        } else if (cVar == null) {
            throw new IllegalArgumentException("onCommitContentListener must be non-null");
        } else if (Build.VERSION.SDK_INT >= 25) {
            return new a(inputConnection, false, cVar);
        } else {
            return androidx.core.view.q0.a.a(editorInfo).length == 0 ? inputConnection : new C0034b(inputConnection, false, cVar);
        }
    }
}
