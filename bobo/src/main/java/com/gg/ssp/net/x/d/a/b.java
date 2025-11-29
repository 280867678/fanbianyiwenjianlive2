package com.gg.ssp.net.x.d.a;

import com.gg.ssp.net.x.d.b.i;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
/* compiled from: HttpResponse */
public @interface b {
    Class<? extends i> a();
}
