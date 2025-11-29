package android.support.p016h.p017a.p018a;

import android.content.ClipDescription;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.ResultReceiver;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.text.TextUtils;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;

/* renamed from: android.support.h.a.a.b */
/* loaded from: classes3.dex */
public final class C0502b {

    /* renamed from: a */
    public static final int f2281a = 1;

    /* renamed from: b */
    private static final String f2282b = "android.support.v13.view.inputmethod.InputConnectionCompat.COMMIT_CONTENT";

    /* renamed from: c */
    private static final String f2283c = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_URI";

    /* renamed from: d */
    private static final String f2284d = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_DESCRIPTION";

    /* renamed from: e */
    private static final String f2285e = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_LINK_URI";

    /* renamed from: f */
    private static final String f2286f = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_OPTS";

    /* renamed from: g */
    private static final String f2287g = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_FLAGS";

    /* renamed from: h */
    private static final String f2288h = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_RESULT_RECEIVER";

    /* renamed from: android.support.h.a.a.b$a */
    /* loaded from: classes3.dex */
    public interface AbstractC0505a {
        /* renamed from: a */
        boolean m70934a(C0506c cVar, int i, Bundle bundle);
    }

    /* renamed from: a */
    static boolean m70935a(@AbstractC0209ag String str, @AbstractC0208af Bundle bundle, @AbstractC0208af AbstractC0505a aVar) {
        Throwable th;
        ResultReceiver resultReceiver;
        if (!TextUtils.equals(f2282b, str) || bundle == null) {
            return false;
        }
        try {
            resultReceiver = (ResultReceiver) bundle.getParcelable(f2288h);
            try {
                boolean a = aVar.m70934a(new C0506c((Uri) bundle.getParcelable(f2283c), (ClipDescription) bundle.getParcelable(f2284d), (Uri) bundle.getParcelable(f2285e)), bundle.getInt(f2287g), (Bundle) bundle.getParcelable(f2286f));
                if (resultReceiver != null) {
                    resultReceiver.send(a ? 1 : 0, null);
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

    /* renamed from: a */
    public static boolean m70936a(@AbstractC0208af InputConnection inputConnection, @AbstractC0208af EditorInfo editorInfo, @AbstractC0208af C0506c cVar, int i, @AbstractC0209ag Bundle bundle) {
        boolean z;
        ClipDescription b = cVar.m70931b();
        String[] a = C0501a.m70939a(editorInfo);
        int length = a.length;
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
            return inputConnection.commitContent((InputContentInfo) cVar.m70929d(), i, bundle);
        }
        Bundle bundle2 = new Bundle();
        bundle2.putParcelable(f2283c, cVar.m70933a());
        bundle2.putParcelable(f2284d, cVar.m70931b());
        bundle2.putParcelable(f2285e, cVar.m70930c());
        bundle2.putInt(f2287g, i);
        bundle2.putParcelable(f2286f, bundle);
        return inputConnection.performPrivateCommand(f2282b, bundle2);
    }

    @AbstractC0208af
    /* renamed from: a */
    public static InputConnection m70937a(@AbstractC0208af InputConnection inputConnection, @AbstractC0208af EditorInfo editorInfo, @AbstractC0208af final AbstractC0505a aVar) {
        if (inputConnection == null) {
            throw new IllegalArgumentException("inputConnection must be non-null");
        } else if (editorInfo == null) {
            throw new IllegalArgumentException("editorInfo must be non-null");
        } else if (aVar == null) {
            throw new IllegalArgumentException("onCommitContentListener must be non-null");
        } else if (Build.VERSION.SDK_INT >= 25) {
            return new InputConnectionWrapper(inputConnection, false) { // from class: android.support.h.a.a.b.1
                @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
                public boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
                    if (aVar.m70934a(C0506c.m70932a(inputContentInfo), i, bundle)) {
                        return true;
                    }
                    return super.commitContent(inputContentInfo, i, bundle);
                }
            };
        } else {
            return C0501a.m70939a(editorInfo).length == 0 ? inputConnection : new InputConnectionWrapper(inputConnection, false) { // from class: android.support.h.a.a.b.2
                @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
                public boolean performPrivateCommand(String str, Bundle bundle) {
                    if (C0502b.m70935a(str, bundle, aVar)) {
                        return true;
                    }
                    return super.performPrivateCommand(str, bundle);
                }
            };
        }
    }
}
