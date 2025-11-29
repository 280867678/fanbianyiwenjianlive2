package cc.shinichi.library.b.a.c;

import android.content.Context;
import android.media.MediaScannerConnection;
import android.net.Uri;

/* compiled from: SingleMediaScanner.java */
/* loaded from: classes.dex */
public class b implements MediaScannerConnection.MediaScannerConnectionClient {

    /* renamed from: a  reason: collision with root package name */
    private MediaScannerConnection f2845a;

    /* renamed from: b  reason: collision with root package name */
    private String f2846b;

    /* renamed from: c  reason: collision with root package name */
    private a f2847c;

    /* compiled from: SingleMediaScanner.java */
    /* loaded from: classes.dex */
    public interface a {
        void a();
    }

    public b(Context context, String str, a aVar) {
        this.f2846b = str;
        this.f2847c = aVar;
        this.f2845a = new MediaScannerConnection(context, this);
        this.f2845a.connect();
    }

    @Override // android.media.MediaScannerConnection.MediaScannerConnectionClient
    public void onMediaScannerConnected() {
        this.f2845a.scanFile(this.f2846b, null);
    }

    @Override // android.media.MediaScannerConnection.OnScanCompletedListener
    public void onScanCompleted(String str, Uri uri) {
        this.f2845a.disconnect();
        a aVar = this.f2847c;
        if (aVar != null) {
            aVar.a();
        }
    }
}
