package kotlin.internal;

import io.fabric.sdk.android.services.settings.C17720u;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import kotlin.AbstractC19148ah;
import kotlin.AbstractC19741t;
import kotlin.DeprecationLevel;
import kotlin.annotation.AbstractC19156b;
import kotlin.annotation.AbstractC19157c;
import kotlin.annotation.AbstractC19158d;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.AnnotationTarget;

@Target({ElementType.TYPE, ElementType.METHOD, ElementType.CONSTRUCTOR})
@Retention(RetentionPolicy.SOURCE)
@AbstractC19156b
@AbstractC19157c(m14468a = AnnotationRetention.SOURCE)
@AbstractC19158d(m14467a = {AnnotationTarget.CLASS, AnnotationTarget.FUNCTION, AnnotationTarget.PROPERTY, AnnotationTarget.CONSTRUCTOR, AnnotationTarget.TYPEALIAS})
@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0081\u0002\u0018\u00002\u00020\u0001B0\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\nR\u000f\u0010\t\u001a\u00020\n¢\u0006\u0006\u001a\u0004\b\t\u0010\u000bR\u000f\u0010\u0005\u001a\u00020\u0006¢\u0006\u0006\u001a\u0004\b\u0005\u0010\fR\u000f\u0010\u0004\u001a\u00020\u0003¢\u0006\u0006\u001a\u0004\b\u0004\u0010\rR\u000f\u0010\u0002\u001a\u00020\u0003¢\u0006\u0006\u001a\u0004\b\u0002\u0010\rR\u000f\u0010\u0007\u001a\u00020\b¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u000e¨\u0006\u000f"}, m10020e = {"Lkotlin/internal/RequireKotlin;", "", "version", "", C17720u.f56325aw, "level", "Lkotlin/DeprecationLevel;", "versionKind", "Lkotlin/internal/RequireKotlinVersionKind;", "errorCode", "", "()I", "()Lkotlin/DeprecationLevel;", "()Ljava/lang/String;", "()Lkotlin/internal/RequireKotlinVersionKind;", "kotlin-stdlib"})
@AbstractC19148ah(m14484a = "1.2")
/* renamed from: kotlin.internal.o */
/* loaded from: classes3.dex */
public @interface AbstractC19487o {
    /* renamed from: a */
    String m10978a();

    /* renamed from: b */
    String m10977b() default "";

    /* renamed from: c */
    DeprecationLevel m10976c() default DeprecationLevel.ERROR;

    /* renamed from: d */
    RequireKotlinVersionKind m10975d() default RequireKotlinVersionKind.LANGUAGE_VERSION;

    /* renamed from: e */
    int m10974e() default -1;
}
