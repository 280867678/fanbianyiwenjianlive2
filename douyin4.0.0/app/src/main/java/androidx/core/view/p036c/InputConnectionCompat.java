package androidx.core.view.p036c;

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

/* renamed from: androidx.core.view.c.b */
/* loaded from: classes.dex */
public final class InputConnectionCompat {

    /* renamed from: a */
    public static final int f5433a = 1;

    /* renamed from: b */
    private static final String f5434b = "androidx.core.view.inputmethod.InputConnectionCompat.COMMIT_CONTENT";

    /* renamed from: c */
    private static final String f5435c = "android.support.v13.view.inputmethod.InputConnectionCompat.COMMIT_CONTENT";

    /* renamed from: d */
    private static final String f5436d = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_URI";

    /* renamed from: e */
    private static final String f5437e = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_URI";

    /* renamed from: f */
    private static final String f5438f = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_DESCRIPTION";

    /* renamed from: g */
    private static final String f5439g = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_DESCRIPTION";

    /* renamed from: h */
    private static final String f5440h = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_LINK_URI";

    /* renamed from: i */
    private static final String f5441i = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_LINK_URI";

    /* renamed from: j */
    private static final String f5442j = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_OPTS";

    /* renamed from: k */
    private static final String f5443k = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_OPTS";

    /* renamed from: l */
    private static final String f5444l = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_FLAGS";

    /* renamed from: m */
    private static final String f5445m = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_FLAGS";

    /* renamed from: n */
    private static final String f5446n = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_RESULT_RECEIVER";

    /* renamed from: o */
    private static final String f5447o = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_RESULT_RECEIVER";

    /* compiled from: InputConnectionCompat.java */
    /* renamed from: androidx.core.view.c.b$a */
    /* loaded from: classes.dex */
    public interface AbstractC0629a {
        /* renamed from: a */
        boolean m38448a(InputContentInfoCompat cVar, int i, Bundle bundle);
    }

    /* renamed from: a */
    static boolean m38449a(@Nullable String str, @NonNull Bundle bundle, @NonNull AbstractC0629a aVar) {
        boolean z;
        Throwable th;
        ResultReceiver resultReceiver;
        int i = 0;
        if (bundle == null) {
            return false;
        }
        if (TextUtils.equals(f5434b, str)) {
            z = false;
        } else if (!TextUtils.equals(f5435c, str)) {
            return false;
        } else {
            z = true;
        }
        try {
            resultReceiver = (ResultReceiver) bundle.getParcelable(z ? f5447o : f5446n);
            try {
                Uri uri = (Uri) bundle.getParcelable(z ? f5437e : f5436d);
                ClipDescription clipDescription = (ClipDescription) bundle.getParcelable(z ? f5439g : f5438f);
                boolean a = (uri == null || clipDescription == null) ? false : aVar.m38448a(new InputContentInfoCompat(uri, clipDescription, (Uri) bundle.getParcelable(z ? f5441i : f5440h)), bundle.getInt(z ? f5445m : f5444l), (Bundle) bundle.getParcelable(z ? f5443k : f5442j));
                if (resultReceiver != null) {
                    if (a) {
                        i = 1;
                    }
                    resultReceiver.send(i, null);
                }
                return a;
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

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: a */
    public static boolean m38450a(@NonNull InputConnection inputConnection, @NonNull EditorInfo editorInfo, @NonNull InputContentInfoCompat cVar, int i, @Nullable Bundle bundle) {
        boolean z;
        ClipDescription b = cVar.m38445b();
        String[] a = EditorInfoCompat.m38457a(editorInfo);
        int length = a.length;
        boolean z2 = false;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                z = false;
                break;
            } else if (b.hasMimeType(a[i2])) {
                z = true;
                break;
            } else {
                i2++;
            }
        }
        if (!z) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 25) {
            return inputConnection.commitContent((InputContentInfo) cVar.m38443d(), i, bundle);
        }
        switch (EditorInfoCompat.m38454b(editorInfo)) {
            case 2:
                z2 = true;
                break;
            case 3:
            case 4:
                break;
            default:
                return false;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putParcelable(z2 ? f5437e : f5436d, cVar.m38447a());
        bundle2.putParcelable(z2 ? f5439g : f5438f, cVar.m38445b());
        bundle2.putParcelable(z2 ? f5441i : f5440h, cVar.m38444c());
        bundle2.putInt(z2 ? f5445m : f5444l, i);
        bundle2.putParcelable(z2 ? f5443k : f5442j, bundle);
        return inputConnection.performPrivateCommand(z2 ? f5435c : f5434b, bundle2);
    }

    @NonNull
    /* renamed from: a */
    public static InputConnection m38451a(@NonNull InputConnection inputConnection, @NonNull EditorInfo editorInfo, @NonNull final AbstractC0629a aVar) {
        if (inputConnection == null) {
            throw new IllegalArgumentException("inputConnection must be non-null");
        } else if (editorInfo == null) {
            throw new IllegalArgumentException("editorInfo must be non-null");
        } else if (aVar == null) {
            throw new IllegalArgumentException("onCommitContentListener must be non-null");
        } else if (Build.VERSION.SDK_INT >= 25) {
            return new InputConnectionWrapper(inputConnection, false) { // from class: androidx.core.view.c.b.1
                @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
                public boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
                    if (aVar.m38448a(InputContentInfoCompat.m38446a(inputContentInfo), i, bundle)) {
                        return true;
                    }
                    return super.commitContent(inputContentInfo, i, bundle);
                }
            };
        } else {
            return EditorInfoCompat.m38457a(editorInfo).length == 0 ? inputConnection : new InputConnectionWrapper(inputConnection, false) { // from class: androidx.core.view.c.b.2
                @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
                public boolean performPrivateCommand(String str, Bundle bundle) {
                    if (InputConnectionCompat.m38449a(str, bundle, aVar)) {
                        return true;
                    }
                    return super.performPrivateCommand(str, bundle);
                }
            };
        }
    }
}
