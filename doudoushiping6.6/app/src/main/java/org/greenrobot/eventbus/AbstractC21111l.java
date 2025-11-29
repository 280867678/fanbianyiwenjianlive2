package org.greenrobot.eventbus;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.METHOD})
@Documented
@Retention(RetentionPolicy.RUNTIME)
/* renamed from: org.greenrobot.eventbus.l */
/* loaded from: classes3.dex */
public @interface AbstractC21111l {
    /* renamed from: a */
    ThreadMode m2848a() default ThreadMode.POSTING;

    /* renamed from: b */
    boolean m2847b() default false;

    /* renamed from: c */
    int m2846c() default 0;
}
