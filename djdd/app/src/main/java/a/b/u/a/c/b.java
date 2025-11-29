package a.b.u.a.c;

import a.b.a.g0;
import a.b.a.h0;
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

/* compiled from: InputConnectionCompat.java */
/* loaded from: classes.dex */
public final class b {
    public static final int INPUT_CONTENT_GRANT_READ_URI_PERMISSION = 1;

    /* renamed from: a  reason: collision with root package name */
    private static final String f318a = "android.support.v13.view.inputmethod.InputConnectionCompat.COMMIT_CONTENT";

    /* renamed from: b  reason: collision with root package name */
    private static final String f319b = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_URI";

    /* renamed from: c  reason: collision with root package name */
    private static final String f320c = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_DESCRIPTION";

    /* renamed from: d  reason: collision with root package name */
    private static final String f321d = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_LINK_URI";

    /* renamed from: e  reason: collision with root package name */
    private static final String f322e = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_OPTS";

    /* renamed from: f  reason: collision with root package name */
    private static final String f323f = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_FLAGS";

    /* renamed from: g  reason: collision with root package name */
    private static final String f324g = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_RESULT_RECEIVER";

    /* compiled from: InputConnectionCompat.java */
    /* loaded from: classes.dex */
    static class a extends InputConnectionWrapper {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c f325a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(InputConnection inputConnection, boolean z, c cVar) {
            super(inputConnection, z);
            this.f325a = cVar;
        }

        @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
        public boolean commitContent(InputContentInfo inputContentInfo, int i2, Bundle bundle) {
            if (this.f325a.a(a.b.u.a.c.c.a(inputContentInfo), i2, bundle)) {
                return true;
            }
            return super.commitContent(inputContentInfo, i2, bundle);
        }
    }

    /* compiled from: InputConnectionCompat.java */
    /* renamed from: a.b.u.a.c.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    static class C0019b extends InputConnectionWrapper {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c f326a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0019b(InputConnection inputConnection, boolean z, c cVar) {
            super(inputConnection, z);
            this.f326a = cVar;
        }

        @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
        public boolean performPrivateCommand(String str, Bundle bundle) {
            if (b.a(str, bundle, this.f326a)) {
                return true;
            }
            return super.performPrivateCommand(str, bundle);
        }
    }

    /* compiled from: InputConnectionCompat.java */
    /* loaded from: classes.dex */
    public interface c {
        boolean a(a.b.u.a.c.c cVar, int i2, Bundle bundle);
    }

    static boolean a(@h0 String str, @g0 Bundle bundle, @g0 c cVar) {
        Throwable th;
        ResultReceiver resultReceiver;
        if (!TextUtils.equals(f318a, str) || bundle == null) {
            return false;
        }
        try {
            resultReceiver = (ResultReceiver) bundle.getParcelable(f324g);
            try {
                boolean a2 = cVar.a(new a.b.u.a.c.c((Uri) bundle.getParcelable(f319b), (ClipDescription) bundle.getParcelable(f320c), (Uri) bundle.getParcelable(f321d)), bundle.getInt(f323f), (Bundle) bundle.getParcelable(f322e));
                if (resultReceiver != null) {
                    resultReceiver.send(a2 ? 1 : 0, null);
                }
                return a2;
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

    public static boolean a(@g0 InputConnection inputConnection, @g0 EditorInfo editorInfo, @g0 a.b.u.a.c.c cVar, int i2, @h0 Bundle bundle) {
        boolean z;
        ClipDescription b2 = cVar.b();
        String[] a2 = a.b.u.a.c.a.a(editorInfo);
        int length = a2.length;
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
        Bundle bundle2 = new Bundle();
        bundle2.putParcelable(f319b, cVar.a());
        bundle2.putParcelable(f320c, cVar.b());
        bundle2.putParcelable(f321d, cVar.c());
        bundle2.putInt(f323f, i2);
        bundle2.putParcelable(f322e, bundle);
        return inputConnection.performPrivateCommand(f318a, bundle2);
    }

    @g0
    public static InputConnection a(@g0 InputConnection inputConnection, @g0 EditorInfo editorInfo, @g0 c cVar) {
        if (inputConnection == null) {
            throw new IllegalArgumentException("inputConnection must be non-null");
        } else if (editorInfo == null) {
            throw new IllegalArgumentException("editorInfo must be non-null");
        } else if (cVar == null) {
            throw new IllegalArgumentException("onCommitContentListener must be non-null");
        } else if (Build.VERSION.SDK_INT >= 25) {
            return new a(inputConnection, false, cVar);
        } else {
            return a.b.u.a.c.a.a(editorInfo).length == 0 ? inputConnection : new C0019b(inputConnection, false, cVar);
        }
    }
}
