package d.j.b;

/* loaded from: classes.dex */
public abstract class e<R> implements Object<R> {
    public e(int i) {
    }

    @Override // java.lang.Object
    public String toString() {
        h.f2909a.getClass();
        String obj = getClass().getGenericInterfaces()[0].toString();
        if (obj.startsWith("kotlin.jvm.functions.")) {
            obj = obj.substring(21);
        }
        d.c(obj, "Reflection.renderLambdaToString(this)");
        return obj;
    }
}
