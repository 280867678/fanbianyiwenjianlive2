package io.reactivex.annotations;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.CONSTRUCTOR, ElementType.METHOD, ElementType.TYPE})
@Documented
@Retention(RetentionPolicy.RUNTIME)
/* renamed from: io.reactivex.annotations.g */
/* loaded from: classes3.dex */
public @interface AbstractC17760g {

    /* renamed from: a */
    public static final String f56392a = "none";

    /* renamed from: b */
    public static final String f56393b = "custom";

    /* renamed from: c */
    public static final String f56394c = "io.reactivex:computation";

    /* renamed from: d */
    public static final String f56395d = "io.reactivex:io";

    /* renamed from: e */
    public static final String f56396e = "io.reactivex:new-thread";

    /* renamed from: f */
    public static final String f56397f = "io.reactivex:trampoline";
    @AbstractC17757d

    /* renamed from: g */
    public static final String f56398g = "io.reactivex:single";

    /* renamed from: a */
    String m17164a();
}
