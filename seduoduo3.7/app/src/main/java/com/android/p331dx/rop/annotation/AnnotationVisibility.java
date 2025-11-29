package com.android.p331dx.rop.annotation;

import com.android.p331dx.util.ToHuman;

/* renamed from: com.android.dx.rop.annotation.AnnotationVisibility */
/* loaded from: classes.dex */
public enum AnnotationVisibility implements ToHuman {
    RUNTIME("runtime"),
    BUILD("build"),
    SYSTEM("system"),
    EMBEDDED("embedded");
    

    /* renamed from: f */
    public final String f10471f;

    AnnotationVisibility(String str) {
        this.f10471f = str;
    }

    @Override // com.android.p331dx.util.ToHuman
    /* renamed from: c */
    public String mo33264c() {
        return this.f10471f;
    }
}
