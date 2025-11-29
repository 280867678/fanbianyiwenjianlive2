package tencent.p492p3;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX WARN: Method from annotation default annotation not found: value */
@Target({ElementType.METHOD, ElementType.TYPE})
@Documented
@Retention(RetentionPolicy.RUNTIME)
/* renamed from: tencent.p3.f */
/* loaded from: classes.dex */
public @interface RetrofitType {
    boolean isBaiduResponse() default false;

    boolean isJsonRequest() default false;

    boolean isJsonResponse() default false;

    JsoupSource isJsoupResponse() default JsoupSource.TYPE_VIDEO;
}
