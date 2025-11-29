package com.prolificinteractive.materialcalendarview;

import android.graphics.drawable.Drawable;
import android.support.annotation.AbstractC0208af;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/* renamed from: com.prolificinteractive.materialcalendarview.g */
/* loaded from: classes4.dex */
public class C11347g {

    /* renamed from: b */
    private Drawable f38880b = null;

    /* renamed from: c */
    private Drawable f38881c = null;

    /* renamed from: d */
    private final LinkedList<C11348a> f38882d = new LinkedList<>();

    /* renamed from: e */
    private boolean f38883e = false;

    /* renamed from: a */
    private boolean f38879a = false;

    /* renamed from: a */
    public void m33786a(@AbstractC0208af Drawable drawable) {
        if (drawable != null) {
            this.f38880b = drawable;
            this.f38879a = true;
            return;
        }
        throw new IllegalArgumentException("Cannot be null");
    }

    /* renamed from: b */
    public void m33781b(@AbstractC0208af Drawable drawable) {
        if (drawable != null) {
            this.f38881c = drawable;
            this.f38879a = true;
            return;
        }
        throw new IllegalArgumentException("Cannot be null");
    }

    /* renamed from: a */
    public void m33784a(@AbstractC0208af Object obj) {
        LinkedList<C11348a> linkedList = this.f38882d;
        if (linkedList != null) {
            linkedList.add(new C11348a(obj));
            this.f38879a = true;
        }
    }

    /* renamed from: a */
    public void m33783a(boolean z) {
        this.f38883e = z;
        this.f38879a = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m33787a() {
        this.f38880b = null;
        this.f38881c = null;
        this.f38882d.clear();
        this.f38879a = false;
        this.f38883e = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m33785a(C11347g gVar) {
        Drawable drawable = this.f38881c;
        if (drawable != null) {
            gVar.m33781b(drawable);
        }
        Drawable drawable2 = this.f38880b;
        if (drawable2 != null) {
            gVar.m33786a(drawable2);
        }
        gVar.f38882d.addAll(this.f38882d);
        gVar.f38879a |= this.f38879a;
        gVar.f38883e = this.f38883e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public boolean m33782b() {
        return this.f38879a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public Drawable m33780c() {
        return this.f38881c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public Drawable m33779d() {
        return this.f38880b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public List<C11348a> m33778e() {
        return Collections.unmodifiableList(this.f38882d);
    }

    /* renamed from: f */
    public boolean m33777f() {
        return this.f38883e;
    }

    /* renamed from: com.prolificinteractive.materialcalendarview.g$a */
    /* loaded from: classes4.dex */
    static class C11348a {

        /* renamed from: a */
        final Object f38884a;

        public C11348a(Object obj) {
            this.f38884a = obj;
        }
    }
}
