package org.aspectj.p539a.p540a.p542b;

import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;
import org.aspectj.lang.p547a.AbstractC20307b;
import org.aspectj.lang.p547a.AbstractC20308c;
import org.aspectj.lang.p547a.AbstractC20309d;
import org.aspectj.lang.p547a.AbstractC20310e;
import org.aspectj.lang.p547a.AbstractC20311f;
import org.aspectj.lang.p547a.AbstractC20312g;
import org.aspectj.lang.p547a.AbstractC20314i;
import org.aspectj.lang.p547a.AbstractC20316k;
import org.aspectj.lang.p547a.AbstractC20317l;
import org.aspectj.lang.p547a.AbstractC20318m;
import org.aspectj.lang.p547a.AbstractC20319n;
import org.aspectj.lang.reflect.AbstractC20329a;
import org.aspectj.lang.reflect.AbstractC20334c;
import org.aspectj.lang.reflect.AbstractC20339h;
import org.aspectj.lang.reflect.AbstractC20340i;
import org.aspectj.lang.reflect.AbstractC20341j;
import org.aspectj.lang.reflect.AbstractC20342k;
import org.aspectj.lang.reflect.AbstractC20345n;
import org.aspectj.lang.reflect.AbstractC20347p;
import org.aspectj.lang.reflect.AbstractC20348q;
import org.aspectj.lang.reflect.AbstractC20352u;
import org.aspectj.lang.reflect.AbstractC20353v;
import org.aspectj.lang.reflect.AdviceKind;
import org.aspectj.lang.reflect.C20335d;
import org.aspectj.lang.reflect.DeclareAnnotation;
import org.aspectj.lang.reflect.NoSuchAdviceException;
import org.aspectj.lang.reflect.NoSuchPointcutException;
import org.aspectj.lang.reflect.PerClauseKind;
import org.aspectj.p539a.p540a.p541a.AbstractC20236a;
import org.aspectj.p539a.p540a.p541a.AbstractC20237b;
import org.aspectj.p539a.p540a.p541a.AbstractC20238c;
import org.aspectj.p539a.p540a.p541a.AbstractC20239d;
import org.aspectj.p539a.p540a.p541a.AbstractC20240e;
import org.aspectj.p539a.p540a.p541a.AbstractC20241f;
import org.aspectj.p539a.p540a.p541a.AbstractC20242g;

/* renamed from: org.aspectj.a.a.b.b */
/* loaded from: classes.dex */
public class C20245b<T> implements AbstractC20334c<T> {

    /* renamed from: a */
    private static final String f62498a = "ajc$";

    /* renamed from: b */
    private Class<T> f62499b;

    /* renamed from: c */
    private AbstractC20353v[] f62500c = null;

    /* renamed from: d */
    private AbstractC20353v[] f62501d = null;

    /* renamed from: e */
    private AbstractC20329a[] f62502e = null;

    /* renamed from: f */
    private AbstractC20329a[] f62503f = null;

    /* renamed from: g */
    private AbstractC20348q[] f62504g = null;

    /* renamed from: h */
    private AbstractC20348q[] f62505h = null;

    /* renamed from: i */
    private AbstractC20347p[] f62506i = null;

    /* renamed from: j */
    private AbstractC20347p[] f62507j = null;

    /* renamed from: k */
    private AbstractC20345n[] f62508k = null;

    /* renamed from: l */
    private AbstractC20345n[] f62509l = null;

    /* renamed from: b */
    private void m7256b(List<AbstractC20347p> list, boolean z) {
    }

    public C20245b(Class<T> cls) {
        this.f62499b = cls;
    }

    @Override // org.aspectj.lang.reflect.AbstractC20334c
    /* renamed from: a */
    public String mo6995a() {
        return this.f62499b.getName();
    }

    @Override // org.aspectj.lang.reflect.AbstractC20334c
    /* renamed from: b */
    public Package mo6986b() {
        return this.f62499b.getPackage();
    }

    @Override // org.aspectj.lang.reflect.AbstractC20334c
    /* renamed from: c */
    public AbstractC20334c<?>[] mo6978c() {
        return m7258a(this.f62499b.getInterfaces());
    }

    @Override // org.aspectj.lang.reflect.AbstractC20334c
    /* renamed from: d */
    public int mo6976d() {
        return this.f62499b.getModifiers();
    }

    @Override // org.aspectj.lang.reflect.AbstractC20334c
    /* renamed from: e */
    public Class<T> mo6974e() {
        return this.f62499b;
    }

    @Override // org.aspectj.lang.reflect.AbstractC20334c
    /* renamed from: f */
    public AbstractC20334c<? super T> mo6972f() {
        Class<? super T> superclass = this.f62499b.getSuperclass();
        if (superclass == null) {
            return null;
        }
        return new C20245b(superclass);
    }

    @Override // org.aspectj.lang.reflect.AbstractC20334c
    /* renamed from: g */
    public Type mo6970g() {
        return this.f62499b.getGenericSuperclass();
    }

    @Override // org.aspectj.lang.reflect.AbstractC20334c
    /* renamed from: h */
    public Method mo6969h() {
        return this.f62499b.getEnclosingMethod();
    }

    @Override // org.aspectj.lang.reflect.AbstractC20334c
    /* renamed from: i */
    public Constructor mo6968i() {
        return this.f62499b.getEnclosingConstructor();
    }

    @Override // org.aspectj.lang.reflect.AbstractC20334c
    /* renamed from: j */
    public AbstractC20334c<?> mo6967j() {
        Class<?> enclosingClass = this.f62499b.getEnclosingClass();
        if (enclosingClass != null) {
            return new C20245b(enclosingClass);
        }
        return null;
    }

    @Override // org.aspectj.lang.reflect.AbstractC20334c
    /* renamed from: k */
    public AbstractC20334c<?> mo6966k() {
        Class<?> declaringClass = this.f62499b.getDeclaringClass();
        if (declaringClass != null) {
            return new C20245b(declaringClass);
        }
        return null;
    }

    @Override // org.aspectj.lang.reflect.AbstractC20334c
    /* renamed from: l */
    public AbstractC20352u mo6965l() {
        if (!mo6998P()) {
            return null;
        }
        String a = ((AbstractC20311f) this.f62499b.getAnnotation(AbstractC20311f.class)).m7084a();
        if (a.equals("")) {
            if (mo6972f().mo6998P()) {
                return mo6972f().mo6965l();
            }
            return new C20256l(PerClauseKind.SINGLETON);
        } else if (a.startsWith("perthis(")) {
            return new C20257m(PerClauseKind.PERTHIS, a.substring(8, a.length() - 1));
        } else {
            if (a.startsWith("pertarget(")) {
                return new C20257m(PerClauseKind.PERTARGET, a.substring(10, a.length() - 1));
            }
            if (a.startsWith("percflow(")) {
                return new C20257m(PerClauseKind.PERCFLOW, a.substring(9, a.length() - 1));
            }
            if (a.startsWith("percflowbelow(")) {
                return new C20257m(PerClauseKind.PERCFLOWBELOW, a.substring(14, a.length() - 1));
            }
            if (a.startsWith("pertypewithin")) {
                return new C20264r(PerClauseKind.PERTYPEWITHIN, a.substring(14, a.length() - 1));
            }
            throw new IllegalStateException("Per-clause not recognized: " + a);
        }
    }

    @Override // java.lang.reflect.AnnotatedElement
    public boolean isAnnotationPresent(Class<? extends Annotation> cls) {
        return this.f62499b.isAnnotationPresent(cls);
    }

    @Override // java.lang.reflect.AnnotatedElement
    public <A extends Annotation> A getAnnotation(Class<A> cls) {
        return (A) this.f62499b.getAnnotation(cls);
    }

    @Override // java.lang.reflect.AnnotatedElement
    public Annotation[] getAnnotations() {
        return this.f62499b.getAnnotations();
    }

    @Override // java.lang.reflect.AnnotatedElement
    public Annotation[] getDeclaredAnnotations() {
        return this.f62499b.getDeclaredAnnotations();
    }

    @Override // org.aspectj.lang.reflect.AbstractC20334c
    /* renamed from: m */
    public AbstractC20334c<?>[] mo6964m() {
        return m7258a(this.f62499b.getClasses());
    }

    @Override // org.aspectj.lang.reflect.AbstractC20334c
    /* renamed from: n */
    public AbstractC20334c<?>[] mo6963n() {
        return m7258a(this.f62499b.getDeclaredClasses());
    }

    @Override // org.aspectj.lang.reflect.AbstractC20334c
    /* renamed from: a */
    public Constructor mo6987a(AbstractC20334c<?>... cVarArr) throws NoSuchMethodException {
        return this.f62499b.getConstructor(m7253c(cVarArr));
    }

    @Override // org.aspectj.lang.reflect.AbstractC20334c
    /* renamed from: o */
    public Constructor[] mo6962o() {
        return this.f62499b.getConstructors();
    }

    @Override // org.aspectj.lang.reflect.AbstractC20334c
    /* renamed from: b */
    public Constructor mo6979b(AbstractC20334c<?>... cVarArr) throws NoSuchMethodException {
        return this.f62499b.getDeclaredConstructor(m7253c(cVarArr));
    }

    @Override // org.aspectj.lang.reflect.AbstractC20334c
    /* renamed from: p */
    public Constructor[] mo6961p() {
        return this.f62499b.getDeclaredConstructors();
    }

    @Override // org.aspectj.lang.reflect.AbstractC20334c
    /* renamed from: a */
    public Field mo6993a(String str) throws NoSuchFieldException {
        Field declaredField = this.f62499b.getDeclaredField(str);
        if (!declaredField.getName().startsWith(f62498a)) {
            return declaredField;
        }
        throw new NoSuchFieldException(str);
    }

    @Override // org.aspectj.lang.reflect.AbstractC20334c
    /* renamed from: q */
    public Field[] mo6960q() {
        Field[] declaredFields = this.f62499b.getDeclaredFields();
        ArrayList arrayList = new ArrayList();
        for (Field field : declaredFields) {
            if (!field.getName().startsWith(f62498a) && !field.isAnnotationPresent(AbstractC20318m.class) && !field.isAnnotationPresent(AbstractC20314i.class)) {
                arrayList.add(field);
            }
        }
        Field[] fieldArr = new Field[arrayList.size()];
        arrayList.toArray(fieldArr);
        return fieldArr;
    }

    @Override // org.aspectj.lang.reflect.AbstractC20334c
    /* renamed from: b */
    public Field mo6985b(String str) throws NoSuchFieldException {
        Field field = this.f62499b.getField(str);
        if (!field.getName().startsWith(f62498a)) {
            return field;
        }
        throw new NoSuchFieldException(str);
    }

    @Override // org.aspectj.lang.reflect.AbstractC20334c
    /* renamed from: r */
    public Field[] mo6959r() {
        Field[] fields = this.f62499b.getFields();
        ArrayList arrayList = new ArrayList();
        for (Field field : fields) {
            if (!field.getName().startsWith(f62498a) && !field.isAnnotationPresent(AbstractC20318m.class) && !field.isAnnotationPresent(AbstractC20314i.class)) {
                arrayList.add(field);
            }
        }
        Field[] fieldArr = new Field[arrayList.size()];
        arrayList.toArray(fieldArr);
        return fieldArr;
    }

    @Override // org.aspectj.lang.reflect.AbstractC20334c
    /* renamed from: a */
    public Method mo6990a(String str, AbstractC20334c<?>... cVarArr) throws NoSuchMethodException {
        Method declaredMethod = this.f62499b.getDeclaredMethod(str, m7253c(cVarArr));
        if (m7262a(declaredMethod)) {
            return declaredMethod;
        }
        throw new NoSuchMethodException(str);
    }

    @Override // org.aspectj.lang.reflect.AbstractC20334c
    /* renamed from: b */
    public Method mo6982b(String str, AbstractC20334c<?>... cVarArr) throws NoSuchMethodException {
        Method method = this.f62499b.getMethod(str, m7253c(cVarArr));
        if (m7262a(method)) {
            return method;
        }
        throw new NoSuchMethodException(str);
    }

    @Override // org.aspectj.lang.reflect.AbstractC20334c
    /* renamed from: s */
    public Method[] mo6958s() {
        Method[] declaredMethods = this.f62499b.getDeclaredMethods();
        ArrayList arrayList = new ArrayList();
        for (Method method : declaredMethods) {
            if (m7262a(method)) {
                arrayList.add(method);
            }
        }
        Method[] methodArr = new Method[arrayList.size()];
        arrayList.toArray(methodArr);
        return methodArr;
    }

    @Override // org.aspectj.lang.reflect.AbstractC20334c
    /* renamed from: t */
    public Method[] mo6957t() {
        Method[] methods = this.f62499b.getMethods();
        ArrayList arrayList = new ArrayList();
        for (Method method : methods) {
            if (m7262a(method)) {
                arrayList.add(method);
            }
        }
        Method[] methodArr = new Method[arrayList.size()];
        arrayList.toArray(methodArr);
        return methodArr;
    }

    /* renamed from: a */
    private boolean m7262a(Method method) {
        if (method.getName().startsWith(f62498a)) {
            return false;
        }
        if (method.getAnnotations().length == 0) {
            return true;
        }
        return !method.isAnnotationPresent(AbstractC20319n.class) && !method.isAnnotationPresent(AbstractC20312g.class) && !method.isAnnotationPresent(AbstractC20307b.class) && !method.isAnnotationPresent(AbstractC20308c.class) && !method.isAnnotationPresent(AbstractC20309d.class) && !method.isAnnotationPresent(AbstractC20310e.class);
    }

    @Override // org.aspectj.lang.reflect.AbstractC20334c
    /* renamed from: c */
    public AbstractC20353v mo6977c(String str) throws NoSuchPointcutException {
        AbstractC20353v[] u;
        for (AbstractC20353v vVar : mo6956u()) {
            if (vVar.mo6906b().equals(str)) {
                return vVar;
            }
        }
        throw new NoSuchPointcutException(str);
    }

    @Override // org.aspectj.lang.reflect.AbstractC20334c
    /* renamed from: d */
    public AbstractC20353v mo6975d(String str) throws NoSuchPointcutException {
        AbstractC20353v[] v;
        for (AbstractC20353v vVar : mo6955v()) {
            if (vVar.mo6906b().equals(str)) {
                return vVar;
            }
        }
        throw new NoSuchPointcutException(str);
    }

    @Override // org.aspectj.lang.reflect.AbstractC20334c
    /* renamed from: u */
    public AbstractC20353v[] mo6956u() {
        AbstractC20353v[] vVarArr = this.f62500c;
        if (vVarArr != null) {
            return vVarArr;
        }
        ArrayList arrayList = new ArrayList();
        for (Method method : this.f62499b.getDeclaredMethods()) {
            AbstractC20353v b = m7257b(method);
            if (b != null) {
                arrayList.add(b);
            }
        }
        AbstractC20353v[] vVarArr2 = new AbstractC20353v[arrayList.size()];
        arrayList.toArray(vVarArr2);
        this.f62500c = vVarArr2;
        return vVarArr2;
    }

    @Override // org.aspectj.lang.reflect.AbstractC20334c
    /* renamed from: v */
    public AbstractC20353v[] mo6955v() {
        AbstractC20353v[] vVarArr = this.f62501d;
        if (vVarArr != null) {
            return vVarArr;
        }
        ArrayList arrayList = new ArrayList();
        for (Method method : this.f62499b.getMethods()) {
            AbstractC20353v b = m7257b(method);
            if (b != null) {
                arrayList.add(b);
            }
        }
        AbstractC20353v[] vVarArr2 = new AbstractC20353v[arrayList.size()];
        arrayList.toArray(vVarArr2);
        this.f62501d = vVarArr2;
        return vVarArr2;
    }

    /* renamed from: b */
    private AbstractC20353v m7257b(Method method) {
        int indexOf;
        AbstractC20319n nVar = (AbstractC20319n) method.getAnnotation(AbstractC20319n.class);
        if (nVar == null) {
            return null;
        }
        String name = method.getName();
        if (name.startsWith(f62498a) && (indexOf = (name = name.substring(name.indexOf("$$") + 2, name.length())).indexOf("$")) != -1) {
            name = name.substring(0, indexOf);
        }
        return new C20260o(name, nVar.m7073a(), method, C20335d.m6950a(method.getDeclaringClass()), nVar.m7072b());
    }

    @Override // org.aspectj.lang.reflect.AbstractC20334c
    /* renamed from: a */
    public AbstractC20329a[] mo6988a(AdviceKind... adviceKindArr) {
        EnumSet enumSet;
        if (adviceKindArr.length == 0) {
            enumSet = EnumSet.allOf(AdviceKind.class);
        } else {
            EnumSet noneOf = EnumSet.noneOf(AdviceKind.class);
            noneOf.addAll(Arrays.asList(adviceKindArr));
            enumSet = noneOf;
        }
        return m7259a((Set) enumSet);
    }

    @Override // org.aspectj.lang.reflect.AbstractC20334c
    /* renamed from: b */
    public AbstractC20329a[] mo6980b(AdviceKind... adviceKindArr) {
        EnumSet enumSet;
        if (adviceKindArr.length == 0) {
            enumSet = EnumSet.allOf(AdviceKind.class);
        } else {
            EnumSet noneOf = EnumSet.noneOf(AdviceKind.class);
            noneOf.addAll(Arrays.asList(adviceKindArr));
            enumSet = noneOf;
        }
        return m7255b(enumSet);
    }

    /* renamed from: a */
    private AbstractC20329a[] m7259a(Set set) {
        AbstractC20329a[] aVarArr;
        if (this.f62502e == null) {
            m7264S();
        }
        ArrayList arrayList = new ArrayList();
        for (AbstractC20329a aVar : this.f62502e) {
            if (set.contains(aVar.mo7020e())) {
                arrayList.add(aVar);
            }
        }
        AbstractC20329a[] aVarArr2 = new AbstractC20329a[arrayList.size()];
        arrayList.toArray(aVarArr2);
        return aVarArr2;
    }

    /* renamed from: S */
    private void m7264S() {
        Method[] declaredMethods = this.f62499b.getDeclaredMethods();
        ArrayList arrayList = new ArrayList();
        for (Method method : declaredMethods) {
            AbstractC20329a c = m7254c(method);
            if (c != null) {
                arrayList.add(c);
            }
        }
        this.f62502e = new AbstractC20329a[arrayList.size()];
        arrayList.toArray(this.f62502e);
    }

    /* renamed from: b */
    private AbstractC20329a[] m7255b(Set set) {
        AbstractC20329a[] aVarArr;
        if (this.f62503f == null) {
            m7263T();
        }
        ArrayList arrayList = new ArrayList();
        for (AbstractC20329a aVar : this.f62503f) {
            if (set.contains(aVar.mo7020e())) {
                arrayList.add(aVar);
            }
        }
        AbstractC20329a[] aVarArr2 = new AbstractC20329a[arrayList.size()];
        arrayList.toArray(aVarArr2);
        return aVarArr2;
    }

    /* renamed from: T */
    private void m7263T() {
        Method[] methods = this.f62499b.getMethods();
        ArrayList arrayList = new ArrayList();
        for (Method method : methods) {
            AbstractC20329a c = m7254c(method);
            if (c != null) {
                arrayList.add(c);
            }
        }
        this.f62503f = new AbstractC20329a[arrayList.size()];
        arrayList.toArray(this.f62503f);
    }

    @Override // org.aspectj.lang.reflect.AbstractC20334c
    /* renamed from: e */
    public AbstractC20329a mo6973e(String str) throws NoSuchAdviceException {
        AbstractC20329a[] aVarArr;
        if (!str.equals("")) {
            if (this.f62503f == null) {
                m7263T();
            }
            for (AbstractC20329a aVar : this.f62503f) {
                if (aVar.mo7019f().equals(str)) {
                    return aVar;
                }
            }
            throw new NoSuchAdviceException(str);
        }
        throw new IllegalArgumentException("use getAdvice(AdviceType...) instead for un-named advice");
    }

    @Override // org.aspectj.lang.reflect.AbstractC20334c
    /* renamed from: f */
    public AbstractC20329a mo6971f(String str) throws NoSuchAdviceException {
        AbstractC20329a[] aVarArr;
        if (!str.equals("")) {
            if (this.f62502e == null) {
                m7264S();
            }
            for (AbstractC20329a aVar : this.f62502e) {
                if (aVar.mo7019f().equals(str)) {
                    return aVar;
                }
            }
            throw new NoSuchAdviceException(str);
        }
        throw new IllegalArgumentException("use getAdvice(AdviceType...) instead for un-named advice");
    }

    /* renamed from: c */
    private AbstractC20329a m7254c(Method method) {
        if (method.getAnnotations().length == 0) {
            return null;
        }
        AbstractC20312g gVar = (AbstractC20312g) method.getAnnotation(AbstractC20312g.class);
        if (gVar != null) {
            return new C20243a(method, gVar.m7083a(), AdviceKind.BEFORE);
        }
        AbstractC20307b bVar = (AbstractC20307b) method.getAnnotation(AbstractC20307b.class);
        if (bVar != null) {
            return new C20243a(method, bVar.m7096a(), AdviceKind.AFTER);
        }
        AbstractC20308c cVar = (AbstractC20308c) method.getAnnotation(AbstractC20308c.class);
        if (cVar != null) {
            String b = cVar.m7093b();
            if (b.equals("")) {
                b = cVar.m7094a();
            }
            return new C20243a(method, b, AdviceKind.AFTER_RETURNING, cVar.m7092c());
        }
        AbstractC20309d dVar = (AbstractC20309d) method.getAnnotation(AbstractC20309d.class);
        if (dVar != null) {
            String b2 = dVar.m7089b();
            if (b2 == null) {
                b2 = dVar.m7090a();
            }
            return new C20243a(method, b2, AdviceKind.AFTER_THROWING, dVar.m7088c());
        }
        AbstractC20310e eVar = (AbstractC20310e) method.getAnnotation(AbstractC20310e.class);
        if (eVar != null) {
            return new C20243a(method, eVar.m7086a(), AdviceKind.AROUND);
        }
        return null;
    }

    @Override // org.aspectj.lang.reflect.AbstractC20334c
    /* renamed from: a */
    public AbstractC20348q mo6991a(String str, AbstractC20334c<?> cVar, AbstractC20334c<?>... cVarArr) throws NoSuchMethodException {
        AbstractC20348q[] w;
        for (AbstractC20348q qVar : mo6954w()) {
            try {
                if (qVar.mo6917a().equals(str) && qVar.mo6922e().equals(cVar)) {
                    AbstractC20334c<?>[] g = qVar.mo6914g();
                    if (g.length == cVarArr.length) {
                        for (int i = 0; i < g.length; i++) {
                            if (!g[i].equals(cVarArr[i])) {
                                break;
                            }
                        }
                        return qVar;
                    }
                    continue;
                }
            } catch (ClassNotFoundException unused) {
            }
        }
        throw new NoSuchMethodException(str);
    }

    @Override // org.aspectj.lang.reflect.AbstractC20334c
    /* renamed from: w */
    public AbstractC20348q[] mo6954w() {
        Method[] declaredMethods;
        if (this.f62504g == null) {
            List<AbstractC20348q> arrayList = new ArrayList<>();
            for (Method method : this.f62499b.getDeclaredMethods()) {
                if (method.getName().contains("ajc$interMethodDispatch1$") && method.isAnnotationPresent(AbstractC20241f.class)) {
                    AbstractC20241f fVar = (AbstractC20241f) method.getAnnotation(AbstractC20241f.class);
                    arrayList.add(new C20255k(this, fVar.m7266b(), fVar.m7267a(), fVar.m7265c(), method));
                }
            }
            m7260a(arrayList, false);
            this.f62504g = new AbstractC20348q[arrayList.size()];
            arrayList.toArray(this.f62504g);
        }
        return this.f62504g;
    }

    @Override // org.aspectj.lang.reflect.AbstractC20334c
    /* renamed from: b */
    public AbstractC20348q mo6983b(String str, AbstractC20334c<?> cVar, AbstractC20334c<?>... cVarArr) throws NoSuchMethodException {
        AbstractC20348q[] x;
        for (AbstractC20348q qVar : mo6953x()) {
            try {
                if (qVar.mo6917a().equals(str) && qVar.mo6922e().equals(cVar)) {
                    AbstractC20334c<?>[] g = qVar.mo6914g();
                    if (g.length == cVarArr.length) {
                        for (int i = 0; i < g.length; i++) {
                            if (!g[i].equals(cVarArr[i])) {
                                break;
                            }
                        }
                        return qVar;
                    }
                    continue;
                }
            } catch (ClassNotFoundException unused) {
            }
        }
        throw new NoSuchMethodException(str);
    }

    @Override // org.aspectj.lang.reflect.AbstractC20334c
    /* renamed from: x */
    public AbstractC20348q[] mo6953x() {
        Method[] declaredMethods;
        if (this.f62505h == null) {
            List<AbstractC20348q> arrayList = new ArrayList<>();
            for (Method method : this.f62499b.getDeclaredMethods()) {
                if (method.getName().contains("ajc$interMethod$") && method.isAnnotationPresent(AbstractC20241f.class)) {
                    AbstractC20241f fVar = (AbstractC20241f) method.getAnnotation(AbstractC20241f.class);
                    if (Modifier.isPublic(fVar.m7267a())) {
                        arrayList.add(new C20255k(this, fVar.m7266b(), fVar.m7267a(), fVar.m7265c(), method));
                    }
                }
            }
            m7260a(arrayList, true);
            this.f62505h = new AbstractC20348q[arrayList.size()];
            arrayList.toArray(this.f62505h);
        }
        return this.f62505h;
    }

    /* renamed from: a */
    private void m7260a(List<AbstractC20348q> list, boolean z) {
        Field[] declaredFields;
        Method[] declaredMethods;
        if (mo6998P()) {
            for (Field field : this.f62499b.getDeclaredFields()) {
                if (field.getType().isInterface() && field.isAnnotationPresent(AbstractC20316k.class) && ((AbstractC20316k) field.getAnnotation(AbstractC20316k.class)).m7076b() != AbstractC20316k.class) {
                    for (Method method : field.getType().getDeclaredMethods()) {
                        if (Modifier.isPublic(method.getModifiers()) || !z) {
                            list.add(new C20255k(this, C20335d.m6950a(field.getType()), method, 1));
                        }
                    }
                }
            }
        }
    }

    @Override // org.aspectj.lang.reflect.AbstractC20334c
    /* renamed from: a */
    public AbstractC20345n mo6989a(AbstractC20334c<?> cVar, AbstractC20334c<?>... cVarArr) throws NoSuchMethodException {
        AbstractC20345n[] y;
        for (AbstractC20345n nVar : mo6952y()) {
            try {
                if (nVar.mo6922e().equals(cVar)) {
                    AbstractC20334c<?>[] a = nVar.mo6926a();
                    if (a.length == cVarArr.length) {
                        for (int i = 0; i < a.length; i++) {
                            if (!a[i].equals(cVarArr[i])) {
                                break;
                            }
                        }
                        return nVar;
                    }
                    continue;
                } else {
                    continue;
                }
            } catch (ClassNotFoundException unused) {
            }
        }
        throw new NoSuchMethodException();
    }

    @Override // org.aspectj.lang.reflect.AbstractC20334c
    /* renamed from: y */
    public AbstractC20345n[] mo6952y() {
        Method[] declaredMethods;
        if (this.f62509l == null) {
            ArrayList arrayList = new ArrayList();
            for (Method method : this.f62499b.getDeclaredMethods()) {
                if (method.getName().contains("ajc$postInterConstructor") && method.isAnnotationPresent(AbstractC20241f.class)) {
                    AbstractC20241f fVar = (AbstractC20241f) method.getAnnotation(AbstractC20241f.class);
                    arrayList.add(new C20252h(this, fVar.m7266b(), fVar.m7267a(), method));
                }
            }
            this.f62509l = new AbstractC20345n[arrayList.size()];
            arrayList.toArray(this.f62509l);
        }
        return this.f62509l;
    }

    @Override // org.aspectj.lang.reflect.AbstractC20334c
    /* renamed from: b */
    public AbstractC20345n mo6981b(AbstractC20334c<?> cVar, AbstractC20334c<?>... cVarArr) throws NoSuchMethodException {
        AbstractC20345n[] z;
        for (AbstractC20345n nVar : mo6951z()) {
            try {
                if (nVar.mo6922e().equals(cVar)) {
                    AbstractC20334c<?>[] a = nVar.mo6926a();
                    if (a.length == cVarArr.length) {
                        for (int i = 0; i < a.length; i++) {
                            if (!a[i].equals(cVarArr[i])) {
                                break;
                            }
                        }
                        return nVar;
                    }
                    continue;
                } else {
                    continue;
                }
            } catch (ClassNotFoundException unused) {
            }
        }
        throw new NoSuchMethodException();
    }

    @Override // org.aspectj.lang.reflect.AbstractC20334c
    /* renamed from: z */
    public AbstractC20345n[] mo6951z() {
        Method[] methods;
        if (this.f62508k == null) {
            ArrayList arrayList = new ArrayList();
            for (Method method : this.f62499b.getMethods()) {
                if (method.getName().contains("ajc$postInterConstructor") && method.isAnnotationPresent(AbstractC20241f.class)) {
                    AbstractC20241f fVar = (AbstractC20241f) method.getAnnotation(AbstractC20241f.class);
                    if (Modifier.isPublic(fVar.m7267a())) {
                        arrayList.add(new C20252h(this, fVar.m7266b(), fVar.m7267a(), method));
                    }
                }
            }
            this.f62508k = new AbstractC20345n[arrayList.size()];
            arrayList.toArray(this.f62508k);
        }
        return this.f62508k;
    }

    @Override // org.aspectj.lang.reflect.AbstractC20334c
    /* renamed from: a */
    public AbstractC20347p mo6992a(String str, AbstractC20334c<?> cVar) throws NoSuchFieldException {
        AbstractC20347p[] A;
        for (AbstractC20347p pVar : mo7013A()) {
            if (pVar.mo6920a().equals(str)) {
                try {
                    if (pVar.mo6922e().equals(cVar)) {
                        return pVar;
                    }
                } catch (ClassNotFoundException unused) {
                    continue;
                }
            }
        }
        throw new NoSuchFieldException(str);
    }

    @Override // org.aspectj.lang.reflect.AbstractC20334c
    /* renamed from: A */
    public AbstractC20347p[] mo7013A() {
        Method[] declaredMethods;
        List<AbstractC20347p> arrayList = new ArrayList<>();
        if (this.f62506i == null) {
            for (Method method : this.f62499b.getDeclaredMethods()) {
                if (method.isAnnotationPresent(AbstractC20241f.class) && method.getName().contains("ajc$interFieldInit")) {
                    AbstractC20241f fVar = (AbstractC20241f) method.getAnnotation(AbstractC20241f.class);
                    try {
                        Method declaredMethod = this.f62499b.getDeclaredMethod(method.getName().replace("FieldInit", "FieldGetDispatch"), method.getParameterTypes());
                        arrayList.add(new C20254j(this, fVar.m7266b(), fVar.m7267a(), fVar.m7265c(), C20335d.m6950a(declaredMethod.getReturnType()), declaredMethod.getGenericReturnType()));
                    } catch (NoSuchMethodException unused) {
                        throw new IllegalStateException("Can't find field get dispatch method for " + method.getName());
                    }
                }
            }
            m7256b(arrayList, false);
            this.f62506i = new AbstractC20347p[arrayList.size()];
            arrayList.toArray(this.f62506i);
        }
        return this.f62506i;
    }

    @Override // org.aspectj.lang.reflect.AbstractC20334c
    /* renamed from: b */
    public AbstractC20347p mo6984b(String str, AbstractC20334c<?> cVar) throws NoSuchFieldException {
        AbstractC20347p[] B;
        for (AbstractC20347p pVar : mo7012B()) {
            if (pVar.mo6920a().equals(str)) {
                try {
                    if (pVar.mo6922e().equals(cVar)) {
                        return pVar;
                    }
                } catch (ClassNotFoundException unused) {
                    continue;
                }
            }
        }
        throw new NoSuchFieldException(str);
    }

    @Override // org.aspectj.lang.reflect.AbstractC20334c
    /* renamed from: B */
    public AbstractC20347p[] mo7012B() {
        Method[] methods;
        List<AbstractC20347p> arrayList = new ArrayList<>();
        if (this.f62507j == null) {
            for (Method method : this.f62499b.getMethods()) {
                if (method.isAnnotationPresent(AbstractC20241f.class)) {
                    AbstractC20241f fVar = (AbstractC20241f) method.getAnnotation(AbstractC20241f.class);
                    if (method.getName().contains("ajc$interFieldInit") && Modifier.isPublic(fVar.m7267a())) {
                        try {
                            Method declaredMethod = method.getDeclaringClass().getDeclaredMethod(method.getName().replace("FieldInit", "FieldGetDispatch"), method.getParameterTypes());
                            arrayList.add(new C20254j(this, fVar.m7266b(), fVar.m7267a(), fVar.m7265c(), C20335d.m6950a(declaredMethod.getReturnType()), declaredMethod.getGenericReturnType()));
                        } catch (NoSuchMethodException unused) {
                            throw new IllegalStateException("Can't find field get dispatch method for " + method.getName());
                        }
                    }
                }
            }
            m7256b(arrayList, true);
            this.f62507j = new AbstractC20347p[arrayList.size()];
            arrayList.toArray(this.f62507j);
        }
        return this.f62507j;
    }

    @Override // org.aspectj.lang.reflect.AbstractC20334c
    /* renamed from: C */
    public AbstractC20339h[] mo7011C() {
        Field[] declaredFields;
        Method[] declaredMethods;
        ArrayList arrayList = new ArrayList();
        for (Field field : this.f62499b.getDeclaredFields()) {
            try {
                if (field.isAnnotationPresent(AbstractC20318m.class)) {
                    AbstractC20318m mVar = (AbstractC20318m) field.getAnnotation(AbstractC20318m.class);
                    if (Modifier.isPublic(field.getModifiers()) && Modifier.isStatic(field.getModifiers())) {
                        arrayList.add(new C20248d(mVar.m7074a(), (String) field.get(null), false, this));
                    }
                } else if (field.isAnnotationPresent(AbstractC20314i.class)) {
                    AbstractC20314i iVar = (AbstractC20314i) field.getAnnotation(AbstractC20314i.class);
                    if (Modifier.isPublic(field.getModifiers()) && Modifier.isStatic(field.getModifiers())) {
                        arrayList.add(new C20248d(iVar.m7080a(), (String) field.get(null), true, this));
                    }
                }
            } catch (IllegalAccessException | IllegalArgumentException unused) {
            }
        }
        for (Method method : this.f62499b.getDeclaredMethods()) {
            if (method.isAnnotationPresent(AbstractC20237b.class)) {
                AbstractC20237b bVar = (AbstractC20237b) method.getAnnotation(AbstractC20237b.class);
                arrayList.add(new C20248d(bVar.m7275b(), bVar.m7276a(), bVar.m7274c(), this));
            }
        }
        AbstractC20339h[] hVarArr = new AbstractC20339h[arrayList.size()];
        arrayList.toArray(hVarArr);
        return hVarArr;
    }

    @Override // org.aspectj.lang.reflect.AbstractC20334c
    /* renamed from: D */
    public AbstractC20340i[] mo7010D() {
        Method[] declaredMethods;
        List<AbstractC20340i> arrayList = new ArrayList<>();
        for (Method method : this.f62499b.getDeclaredMethods()) {
            if (method.isAnnotationPresent(AbstractC20238c.class)) {
                AbstractC20238c cVar = (AbstractC20238c) method.getAnnotation(AbstractC20238c.class);
                arrayList.add(new C20249e(cVar.m7273a(), cVar.m7272b(), cVar.m7271c(), this));
            }
        }
        m7261a(arrayList);
        if (mo6972f().mo6998P()) {
            arrayList.addAll(Arrays.asList(mo6972f().mo7010D()));
        }
        AbstractC20340i[] iVarArr = new AbstractC20340i[arrayList.size()];
        arrayList.toArray(iVarArr);
        return iVarArr;
    }

    /* renamed from: a */
    private void m7261a(List<AbstractC20340i> list) {
        Field[] declaredFields;
        for (Field field : this.f62499b.getDeclaredFields()) {
            if (field.isAnnotationPresent(AbstractC20316k.class) && field.getType().isInterface()) {
                list.add(new C20249e(((AbstractC20316k) field.getAnnotation(AbstractC20316k.class)).m7077a(), field.getType().getName(), false, this));
            }
        }
    }

    @Override // org.aspectj.lang.reflect.AbstractC20334c
    /* renamed from: E */
    public AbstractC20342k[] mo7009E() {
        Method[] declaredMethods;
        ArrayList arrayList = new ArrayList();
        for (Method method : this.f62499b.getDeclaredMethods()) {
            if (method.isAnnotationPresent(AbstractC20240e.class)) {
                AbstractC20240e eVar = (AbstractC20240e) method.getAnnotation(AbstractC20240e.class);
                arrayList.add(new C20251g(this, eVar.m7268b(), eVar.m7269a()));
            }
        }
        if (mo6972f().mo6998P()) {
            arrayList.addAll(Arrays.asList(mo6972f().mo7009E()));
        }
        AbstractC20342k[] kVarArr = new AbstractC20342k[arrayList.size()];
        arrayList.toArray(kVarArr);
        return kVarArr;
    }

    @Override // org.aspectj.lang.reflect.AbstractC20334c
    /* renamed from: F */
    public DeclareAnnotation[] mo7008F() {
        Method[] declaredMethods;
        ArrayList arrayList = new ArrayList();
        for (Method method : this.f62499b.getDeclaredMethods()) {
            if (method.isAnnotationPresent(AbstractC20236a.class)) {
                AbstractC20236a aVar = (AbstractC20236a) method.getAnnotation(AbstractC20236a.class);
                Annotation annotation = null;
                Annotation[] annotations = method.getAnnotations();
                int length = annotations.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        break;
                    }
                    Annotation annotation2 = annotations[i];
                    if (annotation2.annotationType() != AbstractC20236a.class) {
                        annotation = annotation2;
                        break;
                    }
                    i++;
                }
                arrayList.add(new C20246c(this, aVar.m7277c(), aVar.m7279a(), annotation, aVar.m7278b()));
            }
        }
        if (mo6972f().mo6998P()) {
            arrayList.addAll(Arrays.asList(mo6972f().mo7008F()));
        }
        DeclareAnnotation[] declareAnnotationArr = new DeclareAnnotation[arrayList.size()];
        arrayList.toArray(declareAnnotationArr);
        return declareAnnotationArr;
    }

    @Override // org.aspectj.lang.reflect.AbstractC20334c
    /* renamed from: G */
    public AbstractC20341j[] mo7007G() {
        Method[] declaredMethods;
        ArrayList arrayList = new ArrayList();
        if (this.f62499b.isAnnotationPresent(AbstractC20317l.class)) {
            arrayList.add(new C20250f(((AbstractC20317l) this.f62499b.getAnnotation(AbstractC20317l.class)).m7075a(), this));
        }
        for (Method method : this.f62499b.getDeclaredMethods()) {
            if (method.isAnnotationPresent(AbstractC20239d.class)) {
                arrayList.add(new C20250f(((AbstractC20239d) method.getAnnotation(AbstractC20239d.class)).m7270a(), this));
            }
        }
        if (mo6972f().mo6998P()) {
            arrayList.addAll(Arrays.asList(mo6972f().mo7007G()));
        }
        AbstractC20341j[] jVarArr = new AbstractC20341j[arrayList.size()];
        arrayList.toArray(jVarArr);
        return jVarArr;
    }

    @Override // org.aspectj.lang.reflect.AbstractC20334c
    /* renamed from: H */
    public T[] mo7006H() {
        return this.f62499b.getEnumConstants();
    }

    @Override // org.aspectj.lang.reflect.AbstractC20334c
    /* renamed from: I */
    public TypeVariable<Class<T>>[] mo7005I() {
        return this.f62499b.getTypeParameters();
    }

    @Override // org.aspectj.lang.reflect.AbstractC20334c
    /* renamed from: J */
    public boolean mo7004J() {
        return this.f62499b.isEnum();
    }

    @Override // org.aspectj.lang.reflect.AbstractC20334c
    /* renamed from: a */
    public boolean mo6994a(Object obj) {
        return this.f62499b.isInstance(obj);
    }

    @Override // org.aspectj.lang.reflect.AbstractC20334c
    /* renamed from: K */
    public boolean mo7003K() {
        return this.f62499b.isInterface();
    }

    @Override // org.aspectj.lang.reflect.AbstractC20334c
    /* renamed from: L */
    public boolean mo7002L() {
        return this.f62499b.isLocalClass() && !mo6998P();
    }

    @Override // org.aspectj.lang.reflect.AbstractC20334c
    /* renamed from: M */
    public boolean mo7001M() {
        return this.f62499b.isMemberClass() && !mo6998P();
    }

    @Override // org.aspectj.lang.reflect.AbstractC20334c
    /* renamed from: N */
    public boolean mo7000N() {
        return this.f62499b.isArray();
    }

    @Override // org.aspectj.lang.reflect.AbstractC20334c
    /* renamed from: O */
    public boolean mo6999O() {
        return this.f62499b.isPrimitive();
    }

    @Override // org.aspectj.lang.reflect.AbstractC20334c
    /* renamed from: P */
    public boolean mo6998P() {
        return this.f62499b.getAnnotation(AbstractC20311f.class) != null;
    }

    @Override // org.aspectj.lang.reflect.AbstractC20334c
    /* renamed from: Q */
    public boolean mo6997Q() {
        return this.f62499b.isMemberClass() && mo6998P();
    }

    @Override // org.aspectj.lang.reflect.AbstractC20334c
    /* renamed from: R */
    public boolean mo6996R() {
        return mo6998P() && this.f62499b.isAnnotationPresent(AbstractC20242g.class);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C20245b)) {
            return false;
        }
        return ((C20245b) obj).f62499b.equals(this.f62499b);
    }

    public int hashCode() {
        return this.f62499b.hashCode();
    }

    /* renamed from: a */
    private AbstractC20334c<?>[] m7258a(Class<?>[] clsArr) {
        AbstractC20334c<?>[] cVarArr = new AbstractC20334c[clsArr.length];
        for (int i = 0; i < cVarArr.length; i++) {
            cVarArr[i] = C20335d.m6950a(clsArr[i]);
        }
        return cVarArr;
    }

    /* renamed from: c */
    private Class<?>[] m7253c(AbstractC20334c<?>[] cVarArr) {
        Class<?>[] clsArr = new Class[cVarArr.length];
        for (int i = 0; i < clsArr.length; i++) {
            clsArr[i] = cVarArr[i].mo6974e();
        }
        return clsArr;
    }

    public String toString() {
        return mo6995a();
    }
}
