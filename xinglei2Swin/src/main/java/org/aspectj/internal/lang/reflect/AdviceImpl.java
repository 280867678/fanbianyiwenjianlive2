package org.aspectj.internal.lang.reflect;

import com.slzhibo.library.utils.ConstantUtils;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import org.aspectj.lang.annotation.AdviceName;
import org.aspectj.lang.reflect.Advice;
import org.aspectj.lang.reflect.AdviceKind;
import org.aspectj.lang.reflect.AjType;
import org.aspectj.lang.reflect.AjTypeSystem;
import org.aspectj.lang.reflect.PointcutExpression;

public class AdviceImpl implements Advice {
    private static final String AJC_INTERNAL = "org.aspectj.runtime.internal";
    private final Method adviceMethod;
    private AjType[] exceptionTypes;
    private Type[] genericParameterTypes;
    private boolean hasExtraParam = false;
    private final AdviceKind kind;
    private AjType[] parameterTypes;
    private PointcutExpression pointcutExpression;

    /* renamed from: org.aspectj.internal.lang.reflect.AdviceImpl$1 */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$org$aspectj$lang$reflect$AdviceKind = new int[AdviceKind.values().length];

        static {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r0 = org.aspectj.lang.reflect.AdviceKind.values();
            r0 = r0.length;
            r0 = new int[r0];
            $SwitchMap$org$aspectj$lang$reflect$AdviceKind = r0;
            r0 = $SwitchMap$org$aspectj$lang$reflect$AdviceKind;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = org.aspectj.lang.reflect.AdviceKind.AFTER;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0014 }
            r2 = 1;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0014 }
        L_0x0014:
            r0 = $SwitchMap$org$aspectj$lang$reflect$AdviceKind;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = org.aspectj.lang.reflect.AdviceKind.AFTER_RETURNING;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x001f }
            r2 = 2;	 Catch:{ NoSuchFieldError -> 0x001f }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x001f }
        L_0x001f:
            r0 = $SwitchMap$org$aspectj$lang$reflect$AdviceKind;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = org.aspectj.lang.reflect.AdviceKind.AFTER_THROWING;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x002a }
            r2 = 3;	 Catch:{ NoSuchFieldError -> 0x002a }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x002a }
        L_0x002a:
            r0 = $SwitchMap$org$aspectj$lang$reflect$AdviceKind;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r1 = org.aspectj.lang.reflect.AdviceKind.AROUND;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0035 }
            r2 = 4;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0035 }
        L_0x0035:
            r0 = $SwitchMap$org$aspectj$lang$reflect$AdviceKind;	 Catch:{ NoSuchFieldError -> 0x0040 }
            r1 = org.aspectj.lang.reflect.AdviceKind.BEFORE;	 Catch:{ NoSuchFieldError -> 0x0040 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0040 }
            r2 = 5;	 Catch:{ NoSuchFieldError -> 0x0040 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0040 }
        L_0x0040:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: org.aspectj.internal.lang.reflect.AdviceImpl.1.<clinit>():void");
        }
    }

    protected AdviceImpl(Method method, String str, AdviceKind adviceKind) {
        this.kind = adviceKind;
        this.adviceMethod = method;
        this.pointcutExpression = new PointcutExpressionImpl(str);
    }

    protected AdviceImpl(Method method, String str, AdviceKind adviceKind, String str2) {
        this(method, str, adviceKind);
    }

    public AjType getDeclaringType() {
        return AjTypeSystem.getAjType(this.adviceMethod.getDeclaringClass());
    }

    public Type[] getGenericParameterTypes() {
        if (this.genericParameterTypes == null) {
            Type[] genericParameterTypes = this.adviceMethod.getGenericParameterTypes();
            int i = 0;
            int i2 = 0;
            for (Type type : genericParameterTypes) {
                if ((type instanceof Class) && ((Class) type).getPackage().getName().equals(AJC_INTERNAL)) {
                    i2++;
                }
            }
            this.genericParameterTypes = new Type[(genericParameterTypes.length - i2)];
            while (true) {
                Type[] typeArr = this.genericParameterTypes;
                if (i >= typeArr.length) {
                    break;
                }
                if (genericParameterTypes[i] instanceof Class) {
                    typeArr[i] = AjTypeSystem.getAjType((Class) genericParameterTypes[i]);
                } else {
                    typeArr[i] = genericParameterTypes[i];
                }
                i++;
            }
        }
        return this.genericParameterTypes;
    }

    public AjType<?>[] getParameterTypes() {
        if (this.parameterTypes == null) {
            Class[] parameterTypes = this.adviceMethod.getParameterTypes();
            int i = 0;
            int i2 = 0;
            for (Class cls : parameterTypes) {
                if (cls.getPackage().getName().equals(AJC_INTERNAL)) {
                    i2++;
                }
            }
            this.parameterTypes = new AjType[(parameterTypes.length - i2)];
            while (true) {
                AjType[] ajTypeArr = this.parameterTypes;
                if (i >= ajTypeArr.length) {
                    break;
                }
                ajTypeArr[i] = AjTypeSystem.getAjType(parameterTypes[i]);
                i++;
            }
        }
        return this.parameterTypes;
    }

    public AjType<?>[] getExceptionTypes() {
        if (this.exceptionTypes == null) {
            Class[] exceptionTypes = this.adviceMethod.getExceptionTypes();
            this.exceptionTypes = new AjType[exceptionTypes.length];
            for (int i = 0; i < exceptionTypes.length; i++) {
                this.exceptionTypes[i] = AjTypeSystem.getAjType(exceptionTypes[i]);
            }
        }
        return this.exceptionTypes;
    }

    public AdviceKind getKind() {
        return this.kind;
    }

    public String getName() {
        String name = this.adviceMethod.getName();
        if (!name.startsWith("ajc$")) {
            return name;
        }
        AdviceName adviceName = (AdviceName) this.adviceMethod.getAnnotation(AdviceName.class);
        return adviceName != null ? adviceName.value() : "";
    }

    public PointcutExpression getPointcutExpression() {
        return this.pointcutExpression;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        if (getName().length() > 0) {
            stringBuffer.append("@AdviceName(\"");
            stringBuffer.append(getName());
            stringBuffer.append("\") ");
        }
        AdviceKind kind = getKind();
        AdviceKind adviceKind = AdviceKind.AROUND;
        String str = ConstantUtils.PLACEHOLDER_STR_ONE;
        if (kind == adviceKind) {
            stringBuffer.append(this.adviceMethod.getGenericReturnType().toString());
            stringBuffer.append(str);
        }
        int i = AnonymousClass1.$SwitchMap$org$aspectj$lang$reflect$AdviceKind[getKind().ordinal()];
        String str2 = "after(";
        if (i == 1) {
            stringBuffer.append(str2);
        } else if (i == 2) {
            stringBuffer.append(str2);
        } else if (i == 3) {
            stringBuffer.append(str2);
        } else if (i == 4) {
            stringBuffer.append("around(");
        } else if (i == 5) {
            stringBuffer.append("before(");
        }
        AjType[] parameterTypes = getParameterTypes();
        int length = parameterTypes.length;
        if (this.hasExtraParam) {
            length--;
        }
        int i2 = 0;
        int i3 = 0;
        while (true) {
            String str3 = ",";
            if (i3 >= length) {
                break;
            }
            stringBuffer.append(parameterTypes[i3].getName());
            i3++;
            if (i3 < length) {
                stringBuffer.append(str3);
            }
        }
        String str4 = ") ";
        stringBuffer.append(str4);
        int i4 = AnonymousClass1.$SwitchMap$org$aspectj$lang$reflect$AdviceKind[getKind().ordinal()];
        String str5 = "(";
        if (i4 == 2) {
            stringBuffer.append("returning");
            if (this.hasExtraParam) {
                stringBuffer.append(str5);
                stringBuffer.append(parameterTypes[length - 1].getName());
                stringBuffer.append(str4);
            }
        } else if (i4 != 3) {
            parameterTypes = getExceptionTypes();
            if (parameterTypes.length > 0) {
                stringBuffer.append("throws ");
                while (i2 < parameterTypes.length) {
                    stringBuffer.append(parameterTypes[i2].getName());
                    i2++;
                    if (i2 < parameterTypes.length) {
                        stringBuffer.append(str3);
                    }
                }
                stringBuffer.append(str);
            }
            stringBuffer.append(": ");
            stringBuffer.append(getPointcutExpression().asString());
            return stringBuffer.toString();
        }
        stringBuffer.append("throwing");
        if (this.hasExtraParam) {
            stringBuffer.append(str5);
            stringBuffer.append(parameterTypes[length - 1].getName());
            stringBuffer.append(str4);
        }
        parameterTypes = getExceptionTypes();
        if (parameterTypes.length > 0) {
            stringBuffer.append("throws ");
            while (i2 < parameterTypes.length) {
                stringBuffer.append(parameterTypes[i2].getName());
                i2++;
                if (i2 < parameterTypes.length) {
                    stringBuffer.append(str3);
                }
            }
            stringBuffer.append(str);
        }
        stringBuffer.append(": ");
        stringBuffer.append(getPointcutExpression().asString());
        return stringBuffer.toString();
    }
}
