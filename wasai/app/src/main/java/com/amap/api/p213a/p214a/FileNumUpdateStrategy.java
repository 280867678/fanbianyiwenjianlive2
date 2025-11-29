package com.amap.api.p213a.p214a;

import java.io.File;

/* renamed from: com.amap.api.a.a.jw */
/* loaded from: classes.dex */
public class FileNumUpdateStrategy extends UpdateStrategy {

    /* renamed from: b */
    private int f10379b;

    /* renamed from: c */
    private String f10380c;

    public FileNumUpdateStrategy(int i, String str, UpdateStrategy kaVar) {
        super(kaVar);
        this.f10379b = i;
        this.f10380c = str;
    }

    @Override // com.amap.api.p213a.p214a.UpdateStrategy
    /* renamed from: a */
    protected boolean mo14320a() {
        return m14328a(this.f10380c) >= this.f10379b;
    }

    /* renamed from: a */
    public int m14328a(String str) {
        try {
            File file = new File(str);
            if (!file.exists()) {
                return 0;
            }
            return file.list().length;
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "fus", "gfn");
            return 0;
        }
    }
}
