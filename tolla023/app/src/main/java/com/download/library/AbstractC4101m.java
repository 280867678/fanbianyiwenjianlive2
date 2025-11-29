package com.download.library;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* renamed from: com.download.library.m */
/* loaded from: classes.dex */
public interface AbstractC4101m {

    @Target({ElementType.METHOD})
    @Retention(RetentionPolicy.RUNTIME)
    /* renamed from: com.download.library.m$a */
    /* loaded from: classes.dex */
    public @interface AbstractC4102a {
    }

    void onProgress(String str, long j, long j2, long j3);
}
