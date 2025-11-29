package org.greenrobot.eventbus.util;

import android.content.res.Resources;
import android.util.Log;
import org.greenrobot.eventbus.C21094c;

/* renamed from: org.greenrobot.eventbus.util.b */
/* loaded from: classes.dex */
public class C21121b {

    /* renamed from: a */
    final Resources f65603a;

    /* renamed from: b */
    final int f65604b;

    /* renamed from: c */
    final int f65605c;

    /* renamed from: e */
    C21094c f65607e;

    /* renamed from: g */
    String f65609g;

    /* renamed from: h */
    int f65610h;

    /* renamed from: i */
    Class<?> f65611i;

    /* renamed from: f */
    boolean f65608f = true;

    /* renamed from: d */
    final C21125d f65606d = new C21125d();

    public C21121b(Resources resources, int i, int i2) {
        this.f65603a = resources;
        this.f65604b = i;
        this.f65605c = i2;
    }

    /* renamed from: a */
    public C21121b m2803a(Class<? extends Throwable> cls, int i) {
        this.f65606d.m2792a(cls, i);
        return this;
    }

    /* renamed from: a */
    public int m2801a(Throwable th) {
        Integer a = this.f65606d.m2791a(th);
        if (a != null) {
            return a.intValue();
        }
        String str = C21094c.f65485a;
        Log.d(str, "No specific message ressource ID found for " + th);
        return this.f65605c;
    }

    /* renamed from: a */
    public void m2805a(int i) {
        this.f65610h = i;
    }

    /* renamed from: a */
    public void m2804a(Class<?> cls) {
        this.f65611i = cls;
    }

    /* renamed from: a */
    public void m2806a() {
        this.f65608f = false;
    }

    /* renamed from: a */
    public void m2802a(String str) {
        this.f65609g = str;
    }

    /* renamed from: a */
    public void m2800a(C21094c cVar) {
        this.f65607e = cVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public C21094c m2799b() {
        C21094c cVar = this.f65607e;
        return cVar != null ? cVar : C21094c.m2907a();
    }
}
