package com.xiaomi.push;

import com.xiaomi.push.C16852ch;
import java.io.File;
import java.util.Date;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.push.ci */
/* loaded from: classes5.dex */
public class C16856ci extends C16852ch.C16854b {

    /* renamed from: a */
    File f52902a;

    /* renamed from: d */
    final /* synthetic */ int f52903d;

    /* renamed from: e */
    final /* synthetic */ Date f52904e;

    /* renamed from: f */
    final /* synthetic */ Date f52905f;

    /* renamed from: g */
    final /* synthetic */ String f52906g;

    /* renamed from: h */
    final /* synthetic */ String f52907h;

    /* renamed from: i */
    final /* synthetic */ boolean f52908i;

    /* renamed from: j */
    final /* synthetic */ C16852ch f52909j;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C16856ci(C16852ch chVar, int i, Date date, Date date2, String str, String str2, boolean z) {
        super();
        this.f52909j = chVar;
        this.f52903d = i;
        this.f52904e = date;
        this.f52905f = date2;
        this.f52906g = str;
        this.f52907h = str2;
        this.f52908i = z;
    }

    @Override // com.xiaomi.push.C16852ch.C16854b, com.xiaomi.push.C17095q.AbstractC17097b
    /* renamed from: b */
    public void mo19434b() {
        if (C16808b.m21321d()) {
            try {
                File file = new File(this.f52909j.f52891b.getExternalFilesDir(null) + "/.logcache");
                file.mkdirs();
                if (file.isDirectory()) {
                    C16851cg cgVar = new C16851cg();
                    cgVar.m21136a(this.f52903d);
                    this.f52902a = cgVar.m21135a(this.f52909j.f52891b, this.f52904e, this.f52905f, file);
                }
            } catch (NullPointerException unused) {
            }
        }
    }

    @Override // com.xiaomi.push.C17095q.AbstractC17097b
    /* renamed from: c */
    public void mo19433c() {
        File file = this.f52902a;
        if (file != null && file.exists()) {
            this.f52909j.f52890a.add(new C16852ch.C16855c(this.f52906g, this.f52907h, this.f52902a, this.f52908i));
        }
        this.f52909j.m21129a(0L);
    }
}
