package com.taobao.sophix.aidl;

import android.app.Service;
import android.content.Intent;
import android.net.Uri;
import android.os.IBinder;
import com.taobao.sophix.SophixManager;
import com.taobao.sophix.aidl.AbstractC6373a;
import com.taobao.sophix.p369a.C6370e;
import com.taobao.sophix.p374c.C6392c;

/* loaded from: classes.dex */
public class DownloadService extends Service {

    /* renamed from: a */
    private final AbstractC6373a.AbstractBinderC6374a f25643a = new AbstractC6373a.AbstractBinderC6374a() { // from class: com.taobao.sophix.aidl.DownloadService.1
        @Override // com.taobao.sophix.aidl.AbstractC6373a
        /* renamed from: a */
        public void mo4754a(String str, AbstractC6375b abstractC6375b) {
            C6392c c6392c = new C6392c(1);
            c6392c.f25685d = -1;
            ((C6370e) SophixManager.getInstance()).m4760a(str, c6392c, new C6378c(abstractC6375b));
        }

        @Override // com.taobao.sophix.aidl.AbstractC6373a
        /* renamed from: b */
        public void mo4753b(String str, AbstractC6375b abstractC6375b) {
            if (str.startsWith("content://")) {
                ((C6370e) SophixManager.getInstance()).m4762a(Uri.parse(str), new C6378c(abstractC6375b));
            } else {
                ((C6370e) SophixManager.getInstance()).m4759a(str, new C6378c(abstractC6375b));
            }
        }
    };

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.f25643a;
    }
}
