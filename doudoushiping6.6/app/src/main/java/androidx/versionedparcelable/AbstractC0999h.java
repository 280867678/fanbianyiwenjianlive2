package androidx.versionedparcelable;

import android.support.annotation.RestrictTo;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.TYPE})
@Retention(RetentionPolicy.SOURCE)
@RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.versionedparcelable.h */
/* loaded from: classes3.dex */
public @interface AbstractC0999h {
    /* renamed from: a */
    boolean m70401a() default false;

    /* renamed from: b */
    boolean m70400b() default false;

    /* renamed from: c */
    boolean m70399c() default false;

    /* renamed from: d */
    int[] m70398d() default {};

    /* renamed from: e */
    String m70397e() default "";
}
