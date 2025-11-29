package com.gg.ssp.video.a;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.io.File;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* access modifiers changed from: package-private */
/* compiled from: HttpProxyCacheServerClients */
public final class l extends Handler implements b {
    private final String a;
    private final List<b> b = new CopyOnWriteArrayList();

    public l(String str) {
        super(Looper.getMainLooper());
        this.a = str;
    }

    public void a(b bVar) {
        if (bVar != null) {
            this.b.add(bVar);
        }
    }

    public void b(b bVar) {
        if (bVar != null) {
            this.b.remove(bVar);
        }
    }

    public void a() {
        this.b.clear();
    }

    @Override // com.gg.ssp.video.a.b
    public void a(File file, String str, int i) {
        Message obtainMessage = obtainMessage();
        obtainMessage.arg1 = i;
        obtainMessage.obj = file;
        sendMessage(obtainMessage);
    }

    @Override // com.gg.ssp.video.a.b
    public void a(Throwable th) {
        for (b bVar : this.b) {
            bVar.a(th);
        }
    }

    public void handleMessage(Message message) {
        for (b bVar : this.b) {
            bVar.a((File) message.obj, this.a, message.arg1);
        }
    }
}
