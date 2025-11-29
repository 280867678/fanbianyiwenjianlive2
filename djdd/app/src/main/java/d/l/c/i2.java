package d.l.c;

import d.l.c.h2;
import java.io.File;
import java.util.Date;

/* loaded from: classes.dex */
class i2 extends h2.b {

    /* renamed from: c  reason: collision with root package name */
    File f10325c;

    /* renamed from: d  reason: collision with root package name */
    final /* synthetic */ int f10326d;

    /* renamed from: e  reason: collision with root package name */
    final /* synthetic */ Date f10327e;

    /* renamed from: f  reason: collision with root package name */
    final /* synthetic */ Date f10328f;

    /* renamed from: g  reason: collision with root package name */
    final /* synthetic */ String f10329g;

    /* renamed from: h  reason: collision with root package name */
    final /* synthetic */ String f10330h;

    /* renamed from: i  reason: collision with root package name */
    final /* synthetic */ boolean f10331i;

    /* renamed from: j  reason: collision with root package name */
    final /* synthetic */ h2 f10332j;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i2(h2 h2Var, int i2, Date date, Date date2, String str, String str2, boolean z) {
        super();
        this.f10332j = h2Var;
        this.f10326d = i2;
        this.f10327e = date;
        this.f10328f = date2;
        this.f10329g = str;
        this.f10330h = str2;
        this.f10331i = z;
    }

    @Override // d.l.c.h2.b, d.l.c.m.b
    /* renamed from: b */
    public void mo5714b() {
        if (b.d()) {
            try {
                File file = new File(this.f10332j.f10275b.getExternalFilesDir(null) + "/.logcache");
                file.mkdirs();
                if (file.isDirectory()) {
                    g2 g2Var = new g2();
                    g2Var.a(this.f10326d);
                    this.f10325c = g2Var.a(this.f10332j.f10275b, this.f10327e, this.f10328f, file);
                }
            } catch (NullPointerException unused) {
            }
        }
    }

    @Override // d.l.c.m.b
    /* renamed from: c */
    public void mo5715c() {
        File file = this.f10325c;
        if (file != null && file.exists()) {
            this.f10332j.f10274a.add(new h2.c(this.f10329g, this.f10330h, this.f10325c, this.f10331i));
        }
        this.f10332j.a(0L);
    }
}
