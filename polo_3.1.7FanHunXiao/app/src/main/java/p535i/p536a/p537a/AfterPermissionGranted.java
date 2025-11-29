package p535i.p536a.p537a;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
/* renamed from: i.a.a.a */
/* loaded from: classes.dex */
public @interface AfterPermissionGranted {
    int value();
}
