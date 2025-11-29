package com.taobao.sophix.aidl;

import android.app.Service;
import android.content.Intent;
import android.net.Uri;
import android.os.IBinder;
import com.taobao.sophix.SophixManager;
import com.taobao.sophix.aidl.AbstractC6346a;
import com.taobao.sophix.p370a.C6343e;
import com.taobao.sophix.p375c.C6365c;

/* loaded from: classes.dex */
public class DownloadService extends Service {

    /* renamed from: a */
    private final AbstractC6346a.AbstractBinderC6347a f23486a = new AbstractC6346a.AbstractBinderC6347a() { // from class: com.taobao.sophix.aidl.DownloadService.1
        @Override // com.taobao.sophix.aidl.AbstractC6346a
        /* renamed from: a */
        public void mo23305a(String str, AbstractC6348b abstractC6348b) {
            C6365c c6365c = new C6365c(1);
            c6365c.f23528d = -1;
            ((C6343e) SophixManager.getInstance()).mo23298a(str, c6365c, new C6351c(abstractC6348b));
        }

        @Override // com.taobao.sophix.aidl.AbstractC6346a
        /* renamed from: b */
        public void mo23306b(String str, AbstractC6348b abstractC6348b) {
            if (str.startsWith("content://")) {
                ((C6343e) SophixManager.getInstance()).mo23297a(Uri.parse(str), new C6351c(abstractC6348b));
            } else {
                ((C6343e) SophixManager.getInstance()).mo23299a(str, new C6351c(abstractC6348b));
            }
        }
    };

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.f23486a;
    }
}
