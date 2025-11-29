package com.flurry.sdk;

import android.os.FileObserver;

/* loaded from: classes.dex */
public final class jw extends FileObserver {

    /* renamed from: a  reason: collision with root package name */
    public ju f2304a;

    /* renamed from: b  reason: collision with root package name */
    public String f2305b;

    public jw(String str, ju juVar) {
        super(str);
        this.f2305b = str;
        this.f2304a = juVar;
    }

    @Override // android.os.FileObserver
    public final void onEvent(int i2, String str) {
        if (str != null) {
            StringBuilder sb = new StringBuilder();
            if ((i2 & 8) != 0) {
                sb.append(this.f2305b + "/" + str + " is written and closed\n");
                StringBuilder sb2 = new StringBuilder("Observer triggered ");
                sb2.append(sb.toString());
                cy.a(3, "VNodeObserver", sb2.toString());
                this.f2304a.a(str);
            }
        }
    }
}
