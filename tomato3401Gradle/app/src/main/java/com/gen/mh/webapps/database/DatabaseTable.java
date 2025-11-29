package com.gen.mh.webapps.database;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.RUNTIME)
/* loaded from: classes2.dex */
public @interface DatabaseTable {
    String value() default "";

    String version() default "1.0";
}
