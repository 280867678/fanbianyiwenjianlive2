package a.p;

import a.p.o;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.util.Xml;
import b.a.a.a.a;
import java.io.Serializable;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes.dex */
public final class m {

    /* renamed from: c  reason: collision with root package name */
    public static final ThreadLocal<TypedValue> f1206c = new ThreadLocal<>();

    /* renamed from: a  reason: collision with root package name */
    public Context f1207a;

    /* renamed from: b  reason: collision with root package name */
    public q f1208b;

    public m(Context context, q qVar) {
        this.f1207a = context;
        this.f1208b = qVar;
    }

    public static o a(TypedValue typedValue, o oVar, o oVar2, String str, String str2) {
        if (oVar == null || oVar == oVar2) {
            return oVar != null ? oVar : oVar2;
        }
        throw new XmlPullParserException("Type is " + str + " but found " + str2 + ": " + typedValue.data);
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x0168, code lost:
        r9.isEmpty();
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x016f, code lost:
        if (r4.e() == false) goto L_0x0191;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0171, code lost:
        if (r14 == 0) goto L_0x0189;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0175, code lost:
        if (r4.f1198g != null) goto L_0x0180;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0177, code lost:
        r4.f1198g = new a.e.i<>(10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0180, code lost:
        r4.f1198g.g(r14, r6);
        r7.recycle();
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0190, code lost:
        throw new java.lang.IllegalArgumentException("Cannot have an action with actionId 0");
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x01b4, code lost:
        throw new java.lang.UnsupportedOperationException("Cannot add action " + r14 + " to " + r4 + " as it does not support actions, indicating that it is a terminal destination in your navigation graph and will never trigger actions.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x01f3, code lost:
        return r4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final a.p.i b(android.content.res.Resources r20, android.content.res.XmlResourceParser r21, android.util.AttributeSet r22, int r23) {
        /*
            Method dump skipped, instructions count: 500
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: a.p.m.b(android.content.res.Resources, android.content.res.XmlResourceParser, android.util.AttributeSet, int):a.p.i");
    }

    @SuppressLint({"ResourceType"})
    public j c(int i) {
        int next;
        Resources resources = this.f1207a.getResources();
        XmlResourceParser xml = resources.getXml(i);
        AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
        while (true) {
            try {
                try {
                    next = xml.next();
                    if (next == 2 || next == 1) {
                        break;
                    }
                } catch (Exception e2) {
                    throw new RuntimeException("Exception inflating " + resources.getResourceName(i) + " line " + xml.getLineNumber(), e2);
                }
            } finally {
                xml.close();
            }
        }
        if (next == 2) {
            String name = xml.getName();
            i b2 = b(resources, xml, asAttributeSet, i);
            if (b2 instanceof j) {
                return (j) b2;
            }
            throw new IllegalArgumentException("Root element <" + name + "> did not inflate into a NavGraph");
        }
        throw new XmlPullParserException("No start tag found");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final d d(TypedArray typedArray, Resources resources, int i) {
        boolean z;
        o oVar;
        Object obj;
        boolean z2;
        int i2;
        String str;
        o oVar2 = o.f1217c;
        o oVar3 = o.h;
        o oVar4 = o.l;
        o oVar5 = o.j;
        o oVar6 = o.f1220f;
        o oVar7 = o.f1218d;
        o oVar8 = o.f1219e;
        o oVar9 = o.f1221g;
        o oVar10 = o.k;
        o oVar11 = o.i;
        o oVar12 = o.f1216b;
        boolean z3 = typedArray.getBoolean(3, false);
        ThreadLocal<TypedValue> threadLocal = f1206c;
        TypedValue typedValue = threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        String string = typedArray.getString(2);
        o oVar13 = null;
        if (string != null) {
            oVar = oVar6;
            String resourcePackageName = resources.getResourcePackageName(i);
            if ("integer".equals(string)) {
                oVar = oVar7;
                oVar2 = oVar12;
            } else {
                oVar = oVar7;
                if ("integer[]".equals(string)) {
                    z = z3;
                    oVar2 = oVar;
                } else if ("long".equals(string)) {
                    oVar2 = oVar8;
                } else if ("long[]".equals(string)) {
                    z = z3;
                    oVar2 = oVar;
                } else if ("boolean".equals(string)) {
                    oVar2 = oVar11;
                } else if ("boolean[]".equals(string)) {
                    z = z3;
                    oVar2 = oVar5;
                } else if ("string".equals(string)) {
                    oVar2 = oVar10;
                } else if ("string[]".equals(string)) {
                    z = z3;
                    oVar2 = oVar4;
                } else if ("float".equals(string)) {
                    oVar2 = oVar9;
                } else if ("float[]".equals(string)) {
                    z = z3;
                    oVar2 = oVar3;
                } else if ("reference".equals(string)) {
                    oVar2 = oVar2;
                } else if (!string.isEmpty()) {
                    try {
                        if (!string.startsWith(".") || resourcePackageName == null) {
                            str = string;
                        } else {
                            str = resourcePackageName + string;
                        }
                        if (string.endsWith("[]")) {
                            z = z3;
                            str = str.substring(0, str.length() - 2);
                            Class<?> cls = Class.forName(str);
                            if (Parcelable.class.isAssignableFrom(cls)) {
                                oVar2 = new o.m(cls);
                            } else {
                                if (Serializable.class.isAssignableFrom(cls)) {
                                    oVar2 = new o.C0025o(cls);
                                }
                                throw new IllegalArgumentException(str + " is not Serializable or Parcelable.");
                            }
                        } else {
                            z = z3;
                            Class<?> cls2 = Class.forName(str);
                            if (Parcelable.class.isAssignableFrom(cls2)) {
                                oVar2 = new o.n(cls2);
                            } else if (Enum.class.isAssignableFrom(cls2)) {
                                oVar2 = new o.l(cls2);
                            } else {
                                if (Serializable.class.isAssignableFrom(cls2)) {
                                    oVar2 = new o.p(cls2);
                                }
                                throw new IllegalArgumentException(str + " is not Serializable or Parcelable.");
                            }
                        }
                    } catch (ClassNotFoundException e2) {
                        throw new RuntimeException(e2);
                    }
                } else {
                    z = z3;
                    oVar2 = oVar10;
                }
            }
            z = z3;
        } else {
            oVar = oVar6;
            oVar = oVar7;
            z = z3;
            oVar2 = null;
        }
        if (!typedArray.getValue(1, typedValue)) {
            oVar = oVar8;
            obj = null;
        } else if (oVar2 == oVar2) {
            int i3 = typedValue.resourceId;
            if (i3 != 0) {
                obj = Integer.valueOf(i3);
                oVar = oVar8;
            } else if (typedValue.type == 16 && typedValue.data == 0) {
                obj = 0;
                oVar2 = oVar2;
                oVar = oVar8;
            } else {
                StringBuilder i4 = a.i("unsupported value '");
                i4.append((Object) typedValue.string);
                i4.append("' for ");
                i4.append(oVar2.b());
                i4.append(". Must be a reference to a resource.");
                throw new XmlPullParserException(i4.toString());
            }
        } else {
            int i5 = typedValue.resourceId;
            if (i5 == 0) {
                if (oVar2 == oVar10) {
                    obj = typedArray.getString(1);
                } else {
                    int i6 = typedValue.type;
                    if (i6 == 3) {
                        String charSequence = typedValue.string.toString();
                        if (oVar2 == null) {
                            try {
                                oVar12.c(charSequence);
                                oVar2 = oVar12;
                            } catch (IllegalArgumentException unused) {
                                oVar = oVar8;
                                try {
                                    try {
                                        try {
                                            oVar.c(charSequence);
                                            oVar2 = oVar;
                                        } catch (IllegalArgumentException unused2) {
                                            oVar9.c(charSequence);
                                            oVar2 = oVar9;
                                        }
                                    } catch (IllegalArgumentException unused3) {
                                        oVar2 = oVar10;
                                    }
                                } catch (IllegalArgumentException unused4) {
                                    oVar11.c(charSequence);
                                    oVar2 = oVar11;
                                }
                            }
                        }
                        oVar = oVar8;
                        obj = oVar2.c(charSequence);
                    } else if (i6 != 4) {
                        if (i6 == 5) {
                            oVar2 = a(typedValue, oVar2, oVar12, string, "dimension");
                            i2 = (int) typedValue.getDimension(resources.getDisplayMetrics());
                        } else if (i6 == 18) {
                            oVar2 = a(typedValue, oVar2, oVar11, string, "boolean");
                            obj = Boolean.valueOf(typedValue.data != 0);
                        } else if (i6 < 16 || i6 > 31) {
                            StringBuilder i7 = a.i("unsupported argument type ");
                            i7.append(typedValue.type);
                            throw new XmlPullParserException(i7.toString());
                        } else {
                            oVar2 = a(typedValue, oVar2, oVar12, string, "integer");
                            i2 = typedValue.data;
                        }
                        obj = Integer.valueOf(i2);
                    } else {
                        oVar2 = a(typedValue, oVar2, oVar9, string, "float");
                        obj = Float.valueOf(typedValue.getFloat());
                    }
                }
                oVar = oVar8;
            } else if (oVar2 == null) {
                obj = Integer.valueOf(i5);
                oVar = oVar8;
            } else {
                StringBuilder i8 = a.i("unsupported value '");
                i8.append((Object) typedValue.string);
                i8.append("' for ");
                i8.append(oVar2.b());
                i8.append(". You must use a \"");
                throw new XmlPullParserException(a.g(i8, "reference", "\" type to reference other resources."));
            }
        }
        if (obj != null) {
            z2 = true;
        } else {
            z2 = false;
            obj = null;
        }
        if (oVar2 != null) {
            oVar13 = oVar2;
        }
        if (oVar13 != null) {
            oVar = oVar13;
        } else if (obj instanceof Integer) {
            oVar = oVar12;
        } else if (!(obj instanceof int[]) && !(obj instanceof Long) && !(obj instanceof long[])) {
            if (obj instanceof Float) {
                oVar = oVar9;
            } else if (obj instanceof float[]) {
                oVar = oVar3;
            } else if (obj instanceof Boolean) {
                oVar = oVar11;
            } else if (obj instanceof boolean[]) {
                oVar = oVar5;
            } else if ((obj instanceof String) || obj == null) {
                oVar = oVar10;
            } else if (obj instanceof String[]) {
                oVar = oVar4;
            } else if (obj.getClass().isArray() && Parcelable.class.isAssignableFrom(obj.getClass().getComponentType())) {
                oVar = new o.m(obj.getClass().getComponentType());
            } else if (obj.getClass().isArray() && Serializable.class.isAssignableFrom(obj.getClass().getComponentType())) {
                oVar = new o.C0025o(obj.getClass().getComponentType());
            } else if (obj instanceof Parcelable) {
                oVar = new o.n(obj.getClass());
            } else if (obj instanceof Enum) {
                oVar = new o.l(obj.getClass());
            } else if (obj instanceof Serializable) {
                oVar = new o.p(obj.getClass());
            } else {
                StringBuilder i9 = a.i("Object of type ");
                i9.append(obj.getClass().getName());
                i9.append(" is not supported for navigation arguments.");
                throw new IllegalArgumentException(i9.toString());
            }
        }
        return new d(oVar, z, obj, z2);
    }
}
