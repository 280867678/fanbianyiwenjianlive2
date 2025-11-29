package kotlin;

import co.tinode.tinodesdk.account.Utils;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import kotlin.annotation.AbstractC19157c;
import kotlin.annotation.AbstractC19158d;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.AnnotationTarget;
import kotlin.jvm.AbstractC19544e;

@Target({ElementType.TYPE})
@AbstractC19157c(m14468a = AnnotationRetention.RUNTIME)
@AbstractC19158d(m14467a = {AnnotationTarget.CLASS})
@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0087\u0002\u0018\u00002\u00020\u0001B\\\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\t\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003R\u0011\u0010\u0006\u001a\u00020\u00058\u0007¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0007¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0007¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0011R\u0012\u0010\r\u001a\u00020\u0003X\u0087\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u000b\u001a\u00020\t8\u0007¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0002\u001a\u00020\u00038\u0007¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u00058\u0007¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u000fR\u0012\u0010\f\u001a\u00020\tX\u0087\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0016¨\u0006\u001a"}, m10020e = {"Lkotlin/Metadata;", "", "kind", "", "metadataVersion", "", "bytecodeVersion", Utils.DATA_PID, "", "", Utils.DATA_SUMMARY, "extraString", "packageName", "extraInt", "bv", "()[I", "d1", "()[Ljava/lang/String;", "d2", "xi", "()I", "xs", "()Ljava/lang/String;", "k", "mv", "pn", "kotlin-stdlib"})
@AbstractC19148ah(m14484a = "1.3")
@Retention(RetentionPolicy.RUNTIME)
/* renamed from: kotlin.t */
/* loaded from: classes3.dex */
public @interface AbstractC19741t {
    @AbstractC19544e(m10785a = "k")
    /* renamed from: a */
    int m10024a() default 1;

    @AbstractC19544e(m10785a = "mv")
    /* renamed from: b */
    int[] m10023b() default {};

    @AbstractC19544e(m10785a = "bv")
    /* renamed from: c */
    int[] m10022c() default {};

    @AbstractC19544e(m10785a = "d1")
    /* renamed from: d */
    String[] m10021d() default {};

    @AbstractC19544e(m10785a = "d2")
    /* renamed from: e */
    String[] m10020e() default {};

    @AbstractC19544e(m10785a = "xs")
    /* renamed from: f */
    String m10019f() default "";

    @AbstractC19544e(m10785a = "pn")
    /* renamed from: g */
    String m10018g() default "";

    @AbstractC19544e(m10785a = "xi")
    /* renamed from: h */
    int m10017h() default 0;
}
