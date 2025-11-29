package com.taobao.sophix.aidl;

import android.app.Service;
import android.content.Intent;
import android.net.Uri;
import android.os.IBinder;
import com.taobao.sophix.SophixManager;
import com.taobao.sophix.aidl.AbstractC6715a;
import com.taobao.sophix.p374a.C6712e;
import com.taobao.sophix.p379c.C6734c;

/* loaded from: classes.dex */
public class DownloadService extends Service {

    /* renamed from: a */
    private final AbstractC6715a.AbstractBinderC6716a f26401a = new AbstractC6715a.AbstractBinderC6716a() { // from class: com.taobao.sophix.aidl.DownloadService.1
        @Override // com.taobao.sophix.aidl.AbstractC6715a
        /* renamed from: a */
        public void mo4883a(String str, AbstractC6717b abstractC6717b) {
            C6734c c6734c = new C6734c(1);
            c6734c.f26443d = -1;
            ((C6712e) SophixManager.getInstance()).m4889a(str, c6734c, new C6720c(abstractC6717b));
        }

        @Override // com.taobao.sophix.aidl.AbstractC6715a
        /* renamed from: b */
        public void mo4882b(String str, AbstractC6717b abstractC6717b) {
            if (str.startsWith("content://")) {
                ((C6712e) SophixManager.getInstance()).m4891a(Uri.parse(str), new C6720c(abstractC6717b));
            } else {
                ((C6712e) SophixManager.getInstance()).m4888a(str, new C6720c(abstractC6717b));
            }
        }
    };

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.f26401a;
    }
}
