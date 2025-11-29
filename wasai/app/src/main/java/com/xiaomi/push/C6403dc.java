package com.xiaomi.push;

import com.xiaomi.push.C6399db;
import java.io.File;
import java.util.Date;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.push.dc */
/* loaded from: classes2.dex */
public class C6403dc extends C6399db.C6401b {

    /* renamed from: a */
    final /* synthetic */ int f24241a;

    /* renamed from: a */
    final /* synthetic */ C6399db f24242a;

    /* renamed from: a */
    File f24243a;

    /* renamed from: a */
    final /* synthetic */ String f24244a;

    /* renamed from: a */
    final /* synthetic */ Date f24245a;

    /* renamed from: a */
    final /* synthetic */ boolean f24246a;

    /* renamed from: b */
    final /* synthetic */ String f24247b;

    /* renamed from: b */
    final /* synthetic */ Date f24248b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6403dc(C6399db dbVar, int i, Date date, Date date2, String str, String str2, boolean z) {
        super();
        this.f24242a = dbVar;
        this.f24241a = i;
        this.f24245a = date;
        this.f24248b = date2;
        this.f24244a = str;
        this.f24247b = str2;
        this.f24246a = z;
    }

    @Override // com.xiaomi.push.C6399db.C6401b, com.xiaomi.push.C6307al.AbstractC6309b
    /* renamed from: b */
    public void mo26296b() {
        if (C6294aa.m2701d()) {
            try {
                File file = new File(this.f24242a.f24229a.getExternalFilesDir(null) + "/.logcache");
                file.mkdirs();
                if (file.isDirectory()) {
                    C6398da daVar = new C6398da();
                    daVar.m2301a(this.f24241a);
                    this.f24243a = daVar.m2300a(this.f24242a.f24229a, this.f24245a, this.f24248b, file);
                }
            } catch (NullPointerException unused) {
            }
        }
    }

    @Override // com.xiaomi.push.C6307al.AbstractC6309b
    /* renamed from: c */
    public void mo579c() {
        File file = this.f24243a;
        if (file != null && file.exists()) {
            this.f24242a.f24230a.add(new C6399db.C6402c(this.f24244a, this.f24247b, this.f24243a, this.f24246a));
        }
        this.f24242a.m2294a(0L);
    }
}
