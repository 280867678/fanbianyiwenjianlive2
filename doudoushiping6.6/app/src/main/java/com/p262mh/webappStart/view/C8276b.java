package com.p262mh.webappStart.view;

import android.view.View;
import com.gen.p172mh.webapps.listener.IWebFragmentController;
import com.p262mh.webappStart.util.HandlerC8254i;

/* renamed from: com.mh.webappStart.view.b */
/* loaded from: classes4.dex */
public class C8276b {

    /* renamed from: a */
    private IWebFragmentController f26552a;

    /* renamed from: b */
    private View f26553b;

    /* renamed from: c */
    private boolean f26554c;

    public C8276b(IWebFragmentController iWebFragmentController, View view) {
        this.f26554c = false;
        this.f26552a = iWebFragmentController;
        this.f26553b = view;
        this.f26554c = false;
    }

    /* renamed from: a */
    public void m43262a() {
        if (!this.f26554c) {
            HandlerC8254i.m43332a().post(new Runnable() { // from class: com.mh.webappStart.view.b.1
                @Override // java.lang.Runnable
                public void run() {
                    C8276b.this.f26552a.getContentView().removeView(C8276b.this.f26553b);
                    C8276b.this.f26554c = true;
                }
            });
        }
    }
}
