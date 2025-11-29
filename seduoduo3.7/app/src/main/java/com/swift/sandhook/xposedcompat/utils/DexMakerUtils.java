package com.swift.sandhook.xposedcompat.utils;

import com.android.p331dx.Code;
import com.android.p331dx.Local;
import com.android.p331dx.TypeId;
import com.android.p331dx.rop.code.Insn;
import com.android.p331dx.rop.code.PlainInsn;
import com.android.p331dx.rop.code.RegisterSpec;
import com.android.p331dx.rop.code.RegisterSpecList;
import com.android.p331dx.rop.code.Rops;
import com.android.p331dx.rop.code.SourcePosition;
import com.android.p331dx.rop.type.Type;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public class DexMakerUtils {
    public static volatile Method addInstMethod;
    public static volatile Method specMethod;

    public static String MD5(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(str.getBytes());
            return new BigInteger(1, messageDigest.digest()).toString(32);
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
            return str;
        }
    }

    public static void addInstruction(Code code, Insn insn) {
        if (addInstMethod == null) {
            try {
                addInstMethod = Code.class.getDeclaredMethod("a", Insn.class);
                addInstMethod.setAccessible(true);
            } catch (NoSuchMethodException e) {
                e.printStackTrace();
            }
        }
        try {
            addInstMethod.invoke(code, insn);
        } catch (IllegalAccessException | InvocationTargetException e2) {
            e2.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void autoBoxIfNecessary(Code code, Local<Object> local, Local local2) {
        TypeId a = local2.m35057a();
        if (a.equals(TypeId.f9251a)) {
            TypeId a2 = TypeId.m35046a(Boolean.class);
            code.m35112a(a2.m35047a(a2, "valueOf", TypeId.f9251a), local, local2);
        } else if (a.equals(TypeId.f9252b)) {
            TypeId a3 = TypeId.m35046a(Byte.class);
            code.m35112a(a3.m35047a(a3, "valueOf", TypeId.f9252b), local, local2);
        } else if (a.equals(TypeId.f9253c)) {
            TypeId a4 = TypeId.m35046a(Character.class);
            code.m35112a(a4.m35047a(a4, "valueOf", TypeId.f9253c), local, local2);
        } else if (a.equals(TypeId.f9254d)) {
            TypeId a5 = TypeId.m35046a(Double.class);
            code.m35112a(a5.m35047a(a5, "valueOf", TypeId.f9254d), local, local2);
        } else if (a.equals(TypeId.f9255e)) {
            TypeId a6 = TypeId.m35046a(Float.class);
            code.m35112a(a6.m35047a(a6, "valueOf", TypeId.f9255e), local, local2);
        } else if (a.equals(TypeId.f9256f)) {
            TypeId a7 = TypeId.m35046a(Integer.class);
            code.m35112a(a7.m35047a(a7, "valueOf", TypeId.f9256f), local, local2);
        } else if (a.equals(TypeId.f9257g)) {
            TypeId a8 = TypeId.m35046a(Long.class);
            code.m35112a(a8.m35047a(a8, "valueOf", TypeId.f9257g), local, local2);
        } else if (a.equals(TypeId.f9258h)) {
            TypeId a9 = TypeId.m35046a(Short.class);
            code.m35112a(a9.m35047a(a9, "valueOf", TypeId.f9258h), local, local2);
        } else if (a.equals(TypeId.f9259i)) {
            code.m35116a((Local<Local<Object>>) local, (Local<Object>) null);
        } else {
            code.m35092c(local, local2);
        }
    }

    public static void autoUnboxIfNecessary(Code code, Local local, Local local2, Map<TypeId, Local> map, boolean z) {
        TypeId a = local.m35057a();
        if (a.equals(TypeId.f9251a)) {
            TypeId a2 = TypeId.m35045a("Ljava/lang/Boolean;");
            Local local3 = map.get(a2);
            code.m35099b(local3, local2);
            code.m35097b(a2.m35047a(TypeId.f9251a, "booleanValue", new TypeId[0]), local, local3, new Local[0]);
        } else if (a.equals(TypeId.f9252b)) {
            TypeId a3 = TypeId.m35045a("Ljava/lang/Byte;");
            Local local4 = map.get(a3);
            code.m35099b(local4, local2);
            code.m35097b(a3.m35047a(TypeId.f9252b, "byteValue", new TypeId[0]), local, local4, new Local[0]);
        } else if (a.equals(TypeId.f9253c)) {
            TypeId a4 = TypeId.m35045a("Ljava/lang/Character;");
            Local local5 = map.get(a4);
            code.m35099b(local5, local2);
            code.m35097b(a4.m35047a(TypeId.f9253c, "charValue", new TypeId[0]), local, local5, new Local[0]);
        } else if (a.equals(TypeId.f9254d)) {
            TypeId a5 = TypeId.m35045a("Ljava/lang/Double;");
            Local local6 = map.get(a5);
            code.m35099b(local6, local2);
            code.m35097b(a5.m35047a(TypeId.f9254d, "doubleValue", new TypeId[0]), local, local6, new Local[0]);
        } else if (a.equals(TypeId.f9255e)) {
            TypeId a6 = TypeId.m35045a("Ljava/lang/Float;");
            Local local7 = map.get(a6);
            code.m35099b(local7, local2);
            code.m35097b(a6.m35047a(TypeId.f9255e, "floatValue", new TypeId[0]), local, local7, new Local[0]);
        } else if (a.equals(TypeId.f9256f)) {
            TypeId a7 = TypeId.m35045a("Ljava/lang/Integer;");
            Local local8 = map.get(a7);
            code.m35099b(local8, local2);
            code.m35097b(a7.m35047a(TypeId.f9256f, "intValue", new TypeId[0]), local, local8, new Local[0]);
        } else if (a.equals(TypeId.f9257g)) {
            TypeId a8 = TypeId.m35045a("Ljava/lang/Long;");
            Local local9 = map.get(a8);
            code.m35099b(local9, local2);
            code.m35097b(a8.m35047a(TypeId.f9257g, "longValue", new TypeId[0]), local, local9, new Local[0]);
        } else if (a.equals(TypeId.f9258h)) {
            TypeId a9 = TypeId.m35045a("Ljava/lang/Short;");
            Local local10 = map.get(a9);
            code.m35099b(local10, local2);
            code.m35097b(a9.m35047a(TypeId.f9258h, "shortValue", new TypeId[0]), local, local10, new Local[0]);
        } else if (a.equals(TypeId.f9259i)) {
            code.m35116a((Local<Local>) local, (Local) null);
        } else if (z) {
            code.m35099b(local, local2);
        } else {
            code.m35092c(local, local2);
        }
    }

    public static Map<TypeId, Local> createResultLocals(Code code) {
        HashMap hashMap = new HashMap();
        Local a = code.m35111a(TypeId.f9251a);
        Local a2 = code.m35111a(TypeId.f9252b);
        Local a3 = code.m35111a(TypeId.f9253c);
        Local a4 = code.m35111a(TypeId.f9254d);
        Local a5 = code.m35111a(TypeId.f9255e);
        Local a6 = code.m35111a(TypeId.f9256f);
        Local a7 = code.m35111a(TypeId.f9257g);
        Local a8 = code.m35111a(TypeId.f9258h);
        Local a9 = code.m35111a(TypeId.f9259i);
        Local a10 = code.m35111a(TypeId.f9260j);
        Local a11 = code.m35111a(TypeId.m35045a("Ljava/lang/Boolean;"));
        Local a12 = code.m35111a(TypeId.m35045a("Ljava/lang/Byte;"));
        Local a13 = code.m35111a(TypeId.m35045a("Ljava/lang/Character;"));
        Local a14 = code.m35111a(TypeId.m35045a("Ljava/lang/Double;"));
        Local a15 = code.m35111a(TypeId.m35045a("Ljava/lang/Float;"));
        Local a16 = code.m35111a(TypeId.m35045a("Ljava/lang/Integer;"));
        Local a17 = code.m35111a(TypeId.m35045a("Ljava/lang/Long;"));
        Local a18 = code.m35111a(TypeId.m35045a("Ljava/lang/Short;"));
        Local a19 = code.m35111a(TypeId.m35045a("Ljava/lang/Void;"));
        code.m35116a((Local<Local>) a, (Local) false);
        code.m35116a((Local<Local>) a2, (Local) (byte) 0);
        code.m35116a((Local<Local>) a3, (Local) (char) 0);
        code.m35116a((Local<Local>) a4, (Local) Double.valueOf(0.0d));
        code.m35116a((Local<Local>) a5, (Local) Float.valueOf(0.0f));
        code.m35116a((Local<Local>) a6, (Local) 0);
        code.m35116a((Local<Local>) a7, (Local) 0L);
        code.m35116a((Local<Local>) a8, (Local) (short) 0);
        code.m35116a((Local<Local>) a9, (Local) null);
        code.m35116a((Local<Local>) a10, (Local) null);
        code.m35116a((Local<Local>) a11, (Local) null);
        code.m35116a((Local<Local>) a12, (Local) null);
        code.m35116a((Local<Local>) a13, (Local) null);
        code.m35116a((Local<Local>) a14, (Local) null);
        code.m35116a((Local<Local>) a15, (Local) null);
        code.m35116a((Local<Local>) a16, (Local) null);
        code.m35116a((Local<Local>) a17, (Local) null);
        code.m35116a((Local<Local>) a18, (Local) null);
        code.m35116a((Local<Local>) a19, (Local) null);
        hashMap.put(TypeId.f9251a, a);
        hashMap.put(TypeId.f9252b, a2);
        hashMap.put(TypeId.f9253c, a3);
        hashMap.put(TypeId.f9254d, a4);
        hashMap.put(TypeId.f9255e, a5);
        hashMap.put(TypeId.f9256f, a6);
        hashMap.put(TypeId.f9257g, a7);
        hashMap.put(TypeId.f9258h, a8);
        hashMap.put(TypeId.f9259i, a9);
        hashMap.put(TypeId.f9260j, a10);
        hashMap.put(TypeId.m35045a("Ljava/lang/Boolean;"), a11);
        hashMap.put(TypeId.m35045a("Ljava/lang/Byte;"), a12);
        hashMap.put(TypeId.m35045a("Ljava/lang/Character;"), a13);
        hashMap.put(TypeId.m35045a("Ljava/lang/Double;"), a14);
        hashMap.put(TypeId.m35045a("Ljava/lang/Float;"), a15);
        hashMap.put(TypeId.m35045a("Ljava/lang/Integer;"), a16);
        hashMap.put(TypeId.m35045a("Ljava/lang/Long;"), a17);
        hashMap.put(TypeId.m35045a("Ljava/lang/Short;"), a18);
        hashMap.put(TypeId.m35045a("Ljava/lang/Void;"), a19);
        return hashMap;
    }

    public static TypeId getObjTypeIdIfPrimitive(TypeId typeId) {
        if (typeId.equals(TypeId.f9251a)) {
            return TypeId.m35045a("Ljava/lang/Boolean;");
        }
        if (typeId.equals(TypeId.f9252b)) {
            return TypeId.m35045a("Ljava/lang/Byte;");
        }
        if (typeId.equals(TypeId.f9253c)) {
            return TypeId.m35045a("Ljava/lang/Character;");
        }
        if (typeId.equals(TypeId.f9254d)) {
            return TypeId.m35045a("Ljava/lang/Double;");
        }
        if (typeId.equals(TypeId.f9255e)) {
            return TypeId.m35045a("Ljava/lang/Float;");
        }
        if (typeId.equals(TypeId.f9256f)) {
            return TypeId.m35045a("Ljava/lang/Integer;");
        }
        if (typeId.equals(TypeId.f9257g)) {
            return TypeId.m35045a("Ljava/lang/Long;");
        }
        if (typeId.equals(TypeId.f9258h)) {
            return TypeId.m35045a("Ljava/lang/Short;");
        }
        return typeId.equals(TypeId.f9259i) ? TypeId.m35045a("Ljava/lang/Void;") : typeId;
    }

    public static void moveException(Code code, Local<?> local) {
        addInstruction(code, new PlainInsn(Rops.m33877j(Type.f10918v), SourcePosition.f10762a, spec(local), RegisterSpecList.f10535c));
    }

    public static void returnRightValue(Code code, Class<?> cls, Map<Class, Local> map) {
        code.m35100b(map.get(cls));
    }

    public static RegisterSpec spec(Local<?> local) {
        if (specMethod == null) {
            try {
                specMethod = Local.class.getDeclaredMethod("c", new Class[0]);
                specMethod.setAccessible(true);
            } catch (NoSuchMethodException e) {
                e.printStackTrace();
            }
        }
        try {
            return (RegisterSpec) specMethod.invoke(local, new Object[0]);
        } catch (IllegalAccessException | InvocationTargetException e2) {
            e2.printStackTrace();
            return null;
        }
    }
}
