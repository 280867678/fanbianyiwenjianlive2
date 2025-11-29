package com.android.p331dx.p332cf.code;

import com.android.p331dx.rop.type.Type;
import com.android.p331dx.rop.type.TypeBearer;
import com.android.p331dx.util.Hex;

/* renamed from: com.android.dx.cf.code.Merger */
/* loaded from: classes.dex */
public final class Merger {
    /* renamed from: a */
    public static OneLocalsArray m34881a(OneLocalsArray oneLocalsArray, OneLocalsArray oneLocalsArray2) {
        if (oneLocalsArray == oneLocalsArray2) {
            return oneLocalsArray;
        }
        int s = oneLocalsArray.m34866s();
        OneLocalsArray oneLocalsArray3 = null;
        if (oneLocalsArray2.m34866s() == s) {
            for (int i = 0; i < s; i++) {
                TypeBearer a = oneLocalsArray.m34878a(i);
                TypeBearer b = m34879b(a, oneLocalsArray2.m34878a(i));
                if (b != a) {
                    if (oneLocalsArray3 == null) {
                        oneLocalsArray3 = oneLocalsArray.mo34868q();
                    }
                    if (b == null) {
                        oneLocalsArray3.m34869c(i);
                    } else {
                        oneLocalsArray3.mo34877a(i, b);
                    }
                }
            }
            if (oneLocalsArray3 == null) {
                return oneLocalsArray;
            }
            oneLocalsArray3.mo33273j();
            return oneLocalsArray3;
        }
        throw new SimException("mismatched maxLocals values");
    }

    /* renamed from: b */
    public static TypeBearer m34879b(TypeBearer typeBearer, TypeBearer typeBearer2) {
        if (typeBearer == null || typeBearer.equals(typeBearer2)) {
            return typeBearer;
        }
        if (typeBearer2 == null) {
            return null;
        }
        Type type = typeBearer.getType();
        Type type2 = typeBearer2.getType();
        if (type == type2) {
            return type;
        }
        if (type.m33711x() && type2.m33711x()) {
            Type type3 = Type.f10907k;
            if (type == type3) {
                return type2;
            }
            if (type2 == type3) {
                return type;
            }
            if (!type.m33717r() || !type2.m33717r()) {
                return Type.f10915s;
            }
            TypeBearer b = m34879b(type.m33721j(), type2.m33721j());
            if (b == null) {
                return Type.f10915s;
            }
            return ((Type) b).m33730a();
        } else if (!type.m33713v() || !type2.m33713v()) {
            return null;
        } else {
            return Type.f10903g;
        }
    }

    /* renamed from: a */
    public static ExecutionStack m34882a(ExecutionStack executionStack, ExecutionStack executionStack2) {
        if (executionStack == executionStack2) {
            return executionStack;
        }
        int size = executionStack.size();
        ExecutionStack executionStack3 = null;
        if (executionStack2.size() == size) {
            for (int i = 0; i < size; i++) {
                TypeBearer c = executionStack.m34944c(i);
                TypeBearer c2 = executionStack2.m34944c(i);
                TypeBearer b = m34879b(c, c2);
                if (b != c) {
                    if (executionStack3 == null) {
                        executionStack3 = executionStack.m34940r();
                    }
                    if (b != null) {
                        try {
                            executionStack3.m34951a(i, b);
                        } catch (SimException e) {
                            e.m35148a("...while merging stack[" + Hex.m33308e(i) + "]");
                            throw e;
                        }
                    } else {
                        throw new SimException("incompatible: " + c + ", " + c2);
                    }
                    e.m35148a("...while merging stack[" + Hex.m33308e(i) + "]");
                    throw e;
                }
            }
            if (executionStack3 == null) {
                return executionStack;
            }
            executionStack3.mo33273j();
            return executionStack3;
        }
        throw new SimException("mismatched stack depths");
    }

    /* renamed from: a */
    public static boolean m34880a(TypeBearer typeBearer, TypeBearer typeBearer2) {
        Type type = typeBearer.getType();
        Type type2 = typeBearer2.getType();
        if (type.equals(type2)) {
            return true;
        }
        int d = type.mo33709d();
        int d2 = type2.mo33709d();
        if (d == 10) {
            type = Type.f10915s;
            d = 9;
        }
        if (d2 == 10) {
            type2 = Type.f10915s;
            d2 = 9;
        }
        if (d != 9 || d2 != 9) {
            return type.m33713v() && type2.m33713v();
        }
        Type type3 = Type.f10907k;
        if (type == type3) {
            return false;
        }
        if (type2 == type3 || type == Type.f10915s) {
            return true;
        }
        if (!type.m33717r()) {
            return !type2.m33717r() || type == Type.f10916t || type == Type.f10911o;
        }
        if (!type2.m33717r()) {
            return false;
        }
        do {
            type = type.m33721j();
            type2 = type2.m33721j();
            if (!type.m33717r()) {
                break;
            }
        } while (type2.m33717r());
        return m34880a(type, type2);
    }
}
