package org.aspectj.lang.reflect;

import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

/* renamed from: org.aspectj.lang.reflect.c */
/* loaded from: classes.dex */
public interface AbstractC20334c<T> extends AnnotatedElement, Type {
    /* renamed from: A */
    AbstractC20347p[] mo7013A();

    /* renamed from: B */
    AbstractC20347p[] mo7012B();

    /* renamed from: C */
    AbstractC20339h[] mo7011C();

    /* renamed from: D */
    AbstractC20340i[] mo7010D();

    /* renamed from: E */
    AbstractC20342k[] mo7009E();

    /* renamed from: F */
    DeclareAnnotation[] mo7008F();

    /* renamed from: G */
    AbstractC20341j[] mo7007G();

    /* renamed from: H */
    T[] mo7006H();

    /* renamed from: I */
    TypeVariable<Class<T>>[] mo7005I();

    /* renamed from: J */
    boolean mo7004J();

    /* renamed from: K */
    boolean mo7003K();

    /* renamed from: L */
    boolean mo7002L();

    /* renamed from: M */
    boolean mo7001M();

    /* renamed from: N */
    boolean mo7000N();

    /* renamed from: O */
    boolean mo6999O();

    /* renamed from: P */
    boolean mo6998P();

    /* renamed from: Q */
    boolean mo6997Q();

    /* renamed from: R */
    boolean mo6996R();

    /* renamed from: a */
    String mo6995a();

    /* renamed from: a */
    Constructor mo6987a(AbstractC20334c<?>... cVarArr) throws NoSuchMethodException;

    /* renamed from: a */
    Field mo6993a(String str) throws NoSuchFieldException;

    /* renamed from: a */
    Method mo6990a(String str, AbstractC20334c<?>... cVarArr) throws NoSuchMethodException;

    /* renamed from: a */
    AbstractC20345n mo6989a(AbstractC20334c<?> cVar, AbstractC20334c<?>... cVarArr) throws NoSuchMethodException;

    /* renamed from: a */
    AbstractC20347p mo6992a(String str, AbstractC20334c<?> cVar) throws NoSuchFieldException;

    /* renamed from: a */
    AbstractC20348q mo6991a(String str, AbstractC20334c<?> cVar, AbstractC20334c<?>... cVarArr) throws NoSuchMethodException;

    /* renamed from: a */
    boolean mo6994a(Object obj);

    /* renamed from: a */
    AbstractC20329a[] mo6988a(AdviceKind... adviceKindArr);

    /* renamed from: b */
    Package mo6986b();

    /* renamed from: b */
    Constructor mo6979b(AbstractC20334c<?>... cVarArr) throws NoSuchMethodException;

    /* renamed from: b */
    Field mo6985b(String str) throws NoSuchFieldException;

    /* renamed from: b */
    Method mo6982b(String str, AbstractC20334c<?>... cVarArr) throws NoSuchMethodException;

    /* renamed from: b */
    AbstractC20345n mo6981b(AbstractC20334c<?> cVar, AbstractC20334c<?>... cVarArr) throws NoSuchMethodException;

    /* renamed from: b */
    AbstractC20347p mo6984b(String str, AbstractC20334c<?> cVar) throws NoSuchFieldException;

    /* renamed from: b */
    AbstractC20348q mo6983b(String str, AbstractC20334c<?> cVar, AbstractC20334c<?>... cVarArr) throws NoSuchMethodException;

    /* renamed from: b */
    AbstractC20329a[] mo6980b(AdviceKind... adviceKindArr);

    /* renamed from: c */
    AbstractC20353v mo6977c(String str) throws NoSuchPointcutException;

    /* renamed from: c */
    AbstractC20334c<?>[] mo6978c();

    /* renamed from: d */
    int mo6976d();

    /* renamed from: d */
    AbstractC20353v mo6975d(String str) throws NoSuchPointcutException;

    /* renamed from: e */
    Class<T> mo6974e();

    /* renamed from: e */
    AbstractC20329a mo6973e(String str) throws NoSuchAdviceException;

    /* renamed from: f */
    AbstractC20329a mo6971f(String str) throws NoSuchAdviceException;

    /* renamed from: f */
    AbstractC20334c<?> mo6972f();

    /* renamed from: g */
    Type mo6970g();

    /* renamed from: h */
    Method mo6969h();

    /* renamed from: i */
    Constructor mo6968i();

    /* renamed from: j */
    AbstractC20334c<?> mo6967j();

    /* renamed from: k */
    AbstractC20334c<?> mo6966k();

    /* renamed from: l */
    AbstractC20352u mo6965l();

    /* renamed from: m */
    AbstractC20334c<?>[] mo6964m();

    /* renamed from: n */
    AbstractC20334c<?>[] mo6963n();

    /* renamed from: o */
    Constructor[] mo6962o();

    /* renamed from: p */
    Constructor[] mo6961p();

    /* renamed from: q */
    Field[] mo6960q();

    /* renamed from: r */
    Field[] mo6959r();

    /* renamed from: s */
    Method[] mo6958s();

    /* renamed from: t */
    Method[] mo6957t();

    /* renamed from: u */
    AbstractC20353v[] mo6956u();

    /* renamed from: v */
    AbstractC20353v[] mo6955v();

    /* renamed from: w */
    AbstractC20348q[] mo6954w();

    /* renamed from: x */
    AbstractC20348q[] mo6953x();

    /* renamed from: y */
    AbstractC20345n[] mo6952y();

    /* renamed from: z */
    AbstractC20345n[] mo6951z();
}
