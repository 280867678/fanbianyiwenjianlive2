package cc.shinichi.library.p074b.p075a.p078c;

import android.content.Context;
import android.media.MediaScannerConnection;
import android.net.Uri;

/* renamed from: cc.shinichi.library.b.a.c.b */
/* loaded from: classes.dex */
public class SingleMediaScanner implements MediaScannerConnection.MediaScannerConnectionClient {

    /* renamed from: a */
    private MediaScannerConnection f10135a;

    /* renamed from: b */
    private String f10136b;

    /* renamed from: c */
    private AbstractC1447a f10137c;

    /* compiled from: SingleMediaScanner.java */
    /* renamed from: cc.shinichi.library.b.a.c.b$a */
    /* loaded from: classes.dex */
    public interface AbstractC1447a {
        /* renamed from: a */
        void mo34093a();
    }

    public SingleMediaScanner(Context context, String str, AbstractC1447a aVar) {
        this.f10136b = str;
        this.f10137c = aVar;
        this.f10135a = new MediaScannerConnection(context, this);
        this.f10135a.connect();
    }

    @Override // android.media.MediaScannerConnection.MediaScannerConnectionClient
    public void onMediaScannerConnected() {
        this.f10135a.scanFile(this.f10136b, null);
    }

    @Override // android.media.MediaScannerConnection.OnScanCompletedListener
    public void onScanCompleted(String str, Uri uri) {
        this.f10135a.disconnect();
        AbstractC1447a aVar = this.f10137c;
        if (aVar != null) {
            aVar.mo34093a();
        }
    }
}
