package com.gen.p060mh.webapps.database;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.RUNTIME)
/* renamed from: com.gen.mh.webapps.database.DatabaseTable */
public @interface DatabaseTable {
    String value() default "";

    String version() default "1.0";
}
