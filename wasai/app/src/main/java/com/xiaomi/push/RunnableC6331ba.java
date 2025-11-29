package com.xiaomi.push;

import android.content.Context;
import android.os.IBinder;
import com.xiaomi.push.C6325ay;

/* renamed from: com.xiaomi.push.ba */
/* loaded from: classes2.dex */
class RunnableC6331ba implements Runnable {

    /* renamed from: a */
    final /* synthetic */ IBinder f24076a;

    /* renamed from: a */
    final /* synthetic */ C6325ay.ServiceConnectionC6327b f24077a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC6331ba(C6325ay.ServiceConnectionC6327b bVar, IBinder iBinder) {
        this.f24077a = bVar;
        this.f24076a = iBinder;
    }

    @Override // java.lang.Runnable
    public void run() {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Context context;
        String e;
        Object obj5;
        Object obj6;
        try {
            context = C6325ay.this.f24055a;
            String packageName = context.getPackageName();
            e = C6325ay.this.m2615e();
            C6325ay.C6326a aVar = new C6325ay.C6326a();
            aVar.f24060a = C6325ay.C6328c.m2614a(this.f24076a, packageName, e, "GUID");
            aVar.f24061b = C6325ay.C6328c.m2614a(this.f24076a, packageName, e, "OUID");
            aVar.f24062c = C6325ay.C6328c.m2614a(this.f24076a, packageName, e, "DUID");
            aVar.f24063d = C6325ay.C6328c.m2614a(this.f24076a, packageName, e, "AUID");
            C6325ay.this.f24057a = aVar;
            C6325ay.this.m2616b();
            C6325ay.this.f24054a = 2;
            obj5 = C6325ay.this.f24058a;
            synchronized (obj5) {
                try {
                    obj6 = C6325ay.this.f24058a;
                    obj6.notifyAll();
                } catch (Exception unused) {
                }
            }
        } catch (Exception unused2) {
            C6325ay.this.m2616b();
            C6325ay.this.f24054a = 2;
            obj = C6325ay.this.f24058a;
            synchronized (obj) {
                try {
                    obj2 = C6325ay.this.f24058a;
                    obj2.notifyAll();
                } catch (Exception unused3) {
                }
            }
        } catch (Throwable th) {
            C6325ay.this.m2616b();
            C6325ay.this.f24054a = 2;
            obj3 = C6325ay.this.f24058a;
            synchronized (obj3) {
                try {
                    obj4 = C6325ay.this.f24058a;
                    obj4.notifyAll();
                } catch (Exception unused4) {
                }
                throw th;
            }
        }
    }
}
