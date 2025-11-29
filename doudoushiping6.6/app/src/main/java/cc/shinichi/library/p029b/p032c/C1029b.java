package cc.shinichi.library.p029b.p032c;

import android.content.Context;
import android.media.MediaScannerConnection;
import android.net.Uri;

/* renamed from: cc.shinichi.library.b.c.b */
/* loaded from: classes2.dex */
public class C1029b implements MediaScannerConnection.MediaScannerConnectionClient {

    /* renamed from: a */
    private MediaScannerConnection f3044a;

    /* renamed from: b */
    private String f3045b;

    /* renamed from: c */
    private AbstractC1030a f3046c;

    /* renamed from: cc.shinichi.library.b.c.b$a */
    /* loaded from: classes2.dex */
    public interface AbstractC1030a {
        /* renamed from: a */
        void mo70143a();
    }

    public C1029b(Context context, String str, AbstractC1030a aVar) {
        this.f3045b = str;
        this.f3046c = aVar;
        this.f3044a = new MediaScannerConnection(context, this);
        this.f3044a.connect();
    }

    @Override // android.media.MediaScannerConnection.MediaScannerConnectionClient
    public void onMediaScannerConnected() {
        this.f3044a.scanFile(this.f3045b, null);
    }

    @Override // android.media.MediaScannerConnection.OnScanCompletedListener
    public void onScanCompleted(String str, Uri uri) {
        this.f3044a.disconnect();
        AbstractC1030a aVar = this.f3046c;
        if (aVar != null) {
            aVar.mo70143a();
        }
    }
}
