package d.l.c;

import android.content.SharedPreferences;
import d.l.c.j;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class k extends j.b {

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ String f10508b;

    /* renamed from: c  reason: collision with root package name */
    final /* synthetic */ j f10509c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(j jVar, j.a aVar, String str) {
        super(aVar);
        this.f10509c = jVar;
        this.f10508b = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // d.l.c.j.b
    public void a() {
        super.a();
    }

    @Override // d.l.c.j.b
    void b() {
        SharedPreferences sharedPreferences;
        sharedPreferences = this.f10509c.f10380d;
        sharedPreferences.edit().putLong(this.f10508b, System.currentTimeMillis()).commit();
    }
}
