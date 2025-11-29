package cc.shinichi.library.p072b.p073a.p076c;

import android.content.Context;
import android.media.MediaScannerConnection;
import android.net.Uri;

/* renamed from: cc.shinichi.library.b.a.c.b */
/* loaded from: classes.dex */
public class SingleMediaScanner implements MediaScannerConnection.MediaScannerConnectionClient {

    /* renamed from: a */
    private MediaScannerConnection f8611a;

    /* renamed from: b */
    private String f8612b;

    /* renamed from: c */
    private AbstractC1241a f8613c;

    /* compiled from: SingleMediaScanner.java */
    /* renamed from: cc.shinichi.library.b.a.c.b$a */
    /* loaded from: classes.dex */
    public interface AbstractC1241a {
        /* renamed from: a */
        void mo30236a();
    }

    public SingleMediaScanner(Context context, String str, AbstractC1241a aVar) {
        this.f8612b = str;
        this.f8613c = aVar;
        this.f8611a = new MediaScannerConnection(context, this);
        this.f8611a.connect();
    }

    @Override // android.media.MediaScannerConnection.MediaScannerConnectionClient
    public void onMediaScannerConnected() {
        this.f8611a.scanFile(this.f8612b, null);
    }

    @Override // android.media.MediaScannerConnection.OnScanCompletedListener
    public void onScanCompleted(String str, Uri uri) {
        this.f8611a.disconnect();
        AbstractC1241a aVar = this.f8613c;
        if (aVar != null) {
            aVar.mo30236a();
        }
    }
}
