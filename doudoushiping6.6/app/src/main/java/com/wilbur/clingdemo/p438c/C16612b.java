package com.wilbur.clingdemo.p438c;

import org.fourthline.cling.support.model.container.Container;
import org.fourthline.cling.support.model.item.Item;

/* renamed from: com.wilbur.clingdemo.c.b */
/* loaded from: classes5.dex */
public class C16612b {

    /* renamed from: a */
    private Container f52196a;

    /* renamed from: b */
    private Item f52197b;

    /* renamed from: c */
    private String f52198c;

    /* renamed from: d */
    private String f52199d;

    /* renamed from: e */
    private boolean f52200e;

    public C16612b(String str, Container container) {
        this.f52198c = str;
        this.f52196a = container;
        this.f52199d = null;
        this.f52200e = false;
    }

    public C16612b(String str, Item item, String str2) {
        this.f52198c = str;
        this.f52197b = item;
        this.f52199d = str2;
        this.f52200e = true;
    }

    /* renamed from: a */
    public String m22224a() {
        return this.f52198c;
    }

    /* renamed from: b */
    public Container m22223b() {
        return this.f52196a;
    }

    /* renamed from: c */
    public Item m22222c() {
        return this.f52197b;
    }

    /* renamed from: d */
    public String m22221d() {
        String str;
        if (!this.f52200e || (str = this.f52199d) == null) {
            return null;
        }
        return str;
    }

    /* renamed from: e */
    public boolean m22220e() {
        return this.f52200e;
    }
}
