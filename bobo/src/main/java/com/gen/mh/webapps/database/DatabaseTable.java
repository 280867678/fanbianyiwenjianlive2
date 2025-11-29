package com.gen.mh.webapps.database;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.RUNTIME)
public @interface DatabaseTable {
    String value() default "";

    String version() default "1.0";
}
