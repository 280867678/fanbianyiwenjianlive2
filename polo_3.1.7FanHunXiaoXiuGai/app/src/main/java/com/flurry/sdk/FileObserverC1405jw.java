package com.flurry.sdk;

import android.os.FileObserver;

/* renamed from: com.flurry.sdk.jw */
/* loaded from: classes.dex */
public final class FileObserverC1405jw extends FileObserver {

    /* renamed from: a */
    public AbstractC1401ju f3164a;

    /* renamed from: b */
    public String f3165b;

    public FileObserverC1405jw(String str, AbstractC1401ju juVar) {
        super(str);
        this.f3165b = str;
        this.f3164a = juVar;
    }

    @Override // android.os.FileObserver
    public final void onEvent(int i, String str) {
        if (str != null) {
            StringBuilder sb = new StringBuilder();
            if ((i & 8) != 0) {
                sb.append(this.f3165b + "/" + str + " is written and closed\n");
                StringBuilder sb2 = new StringBuilder("Observer triggered ");
                sb2.append(sb.toString());
                C1150cy.m19609a(3, "VNodeObserver", sb2.toString());
                this.f3164a.mo19309a(str);
            }
        }
    }
}
