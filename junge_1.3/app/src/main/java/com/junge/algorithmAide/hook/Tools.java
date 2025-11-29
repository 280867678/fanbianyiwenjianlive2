package com.junge.algorithmAide.hook;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Environment;
import android.util.Base64;
import b.a.a.a.a;
import b.b.b.i;
import com.junge.algorithmAide.db.DaoMaster;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Locale;

/* loaded from: classes.dex */
public class Tools {
    public static Object a(String str, Class cls) {
        try {
            String name = cls.getName();
            char c2 = 65535;
            switch (name.hashCode()) {
                case -1325958191:
                    if (name.equals("double")) {
                        c2 = 6;
                        break;
                    }
                    break;
                case 104431:
                    if (name.equals("int")) {
                        c2 = 0;
                        break;
                    }
                    break;
                case 3039496:
                    if (name.equals("byte")) {
                        c2 = 2;
                        break;
                    }
                    break;
                case 3327612:
                    if (name.equals("long")) {
                        c2 = 4;
                        break;
                    }
                    break;
                case 64711720:
                    if (name.equals("boolean")) {
                        c2 = 1;
                        break;
                    }
                    break;
                case 97526364:
                    if (name.equals("float")) {
                        c2 = 5;
                        break;
                    }
                    break;
                case 109413500:
                    if (name.equals("short")) {
                        c2 = 3;
                        break;
                    }
                    break;
            }
            switch (c2) {
                case 0:
                    return Integer.valueOf(Integer.parseInt(str));
                case DaoMaster.SCHEMA_VERSION /* 1 */:
                    return Boolean.valueOf(Boolean.parseBoolean(str));
                case 2:
                    return Byte.valueOf(Byte.parseByte(str));
                case 3:
                    return Short.valueOf(Short.parseShort(str));
                case 4:
                    return Long.valueOf(Long.parseLong(str));
                case 5:
                    return Float.valueOf(Float.parseFloat(str));
                case 6:
                    return Double.valueOf(Double.parseDouble(str));
                default:
                    return new i().b(str, cls);
            }
        } catch (Exception unused) {
            return null;
        }
    }

    public static String b(byte[] bArr) {
        StringBuilder sb = new StringBuilder("");
        for (byte b2 : bArr) {
            String hexString = Integer.toHexString(b2 & 255);
            if (hexString.length() == 1) {
                hexString = a.e("0", hexString);
            }
            sb.append(hexString);
        }
        return sb.toString().trim();
    }

    public static Constructor c(Class cls, String str) {
        Constructor<?>[] declaredConstructors;
        if (!str.startsWith("(")) {
            str = a.e("(", str);
        }
        if (!str.startsWith(")")) {
            str = a.e(str, ")");
        }
        for (Constructor<?> constructor : cls.getDeclaredConstructors()) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("(");
            for (Class<?> cls2 : constructor.getParameterTypes()) {
                stringBuffer.append(b.b.a.a.a.y(cls2));
            }
            stringBuffer.append(")");
            stringBuffer.append(b.b.a.a.a.y(Void.class));
            if (stringBuffer.toString().contains(str)) {
                return constructor;
            }
        }
        return null;
    }

    public static Method d(Class cls, String str, String str2) {
        Method[] declaredMethods;
        if (!str2.startsWith("(")) {
            str2 = a.e("(", str2);
        }
        if (!str2.startsWith(")")) {
            str2 = a.e(str2, ")");
        }
        for (Method method : cls.getDeclaredMethods()) {
            if (method.getName().equals(str)) {
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append("(");
                for (Class<?> cls2 : method.getParameterTypes()) {
                    stringBuffer.append(b.b.a.a.a.y(cls2));
                }
                stringBuffer.append(")");
                stringBuffer.append(b.b.a.a.a.y(method.getReturnType()));
                if (stringBuffer.toString().contains(str2)) {
                    return method;
                }
            }
        }
        return null;
    }

    public static String e() {
        StackTraceElement[] stackTrace = new Throwable().getStackTrace();
        int length = stackTrace.length;
        String str = "";
        for (int i = 4; i < length; i++) {
            StringBuilder i2 = a.i(str);
            i2.append(stackTrace[i].toString());
            i2.append("\n");
            str = i2.toString();
        }
        return str;
    }

    public static String f(String str) {
        if (!"mounted".equals(Environment.getExternalStorageState())) {
            return null;
        }
        String e2 = a.e(Environment.getExternalStorageDirectory().toString(), "/algorithmAide/databases");
        String f2 = a.f(e2, "/", str);
        File file = new File(e2);
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(f2);
        if (file2.exists()) {
            return f2;
        }
        try {
            return file2.createNewFile() ? f2 : f2;
        } catch (IOException e3) {
            e3.printStackTrace();
            return "";
        }
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00e1 -> B:42:0x00e2). Please submit an issue!!! */
    public static String g(Object obj) {
        int i;
        int i2;
        Object obj2;
        String str = "null";
        if (obj == null) {
            return str;
        }
        String name = obj.getClass().getName();
        try {
        } catch (Exception unused) {
        }
        if (name.equals("[B")) {
            return Base64.encodeToString((byte[]) obj, 0);
        }
        if (name.equals("[C")) {
            return new String((char[]) obj);
        }
        if (!obj.getClass().isArray() && !name.equals("java.util.ArrayList")) {
            str = obj.toString();
            if (str.contains(name + "@")) {
                return new i().e(obj);
            }
            return str;
        }
        ArrayList arrayList = null;
        char c2 = name.equals("java.util.ArrayList") ? (char) 2 : (char) 1;
        String str2 = "{";
        try {
            if (c2 == 2) {
                arrayList = (ArrayList) obj;
                i2 = arrayList.size();
            } else {
                i2 = Array.getLength(obj);
            }
            for (i = 0; i < i2; i++) {
                str2 = (c2 == 2 ? arrayList.get(i) : Array.get(obj, i)) == null ? str2 + str : str2 + g(obj2);
                if (i < i2 - 1) {
                    str2 = str2 + ",";
                }
            }
            return str2 + "}";
        } catch (Exception unused2) {
            str = str2;
        }
    }

    public static int h(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException e2) {
            e2.printStackTrace();
            return 0;
        }
    }

    public static String i(long j, String... strArr) {
        return (strArr.length < 1 ? new SimpleDateFormat("yyyy-MM-dd HH:mm:ss ", Locale.getDefault()) : new SimpleDateFormat(strArr[0], Locale.getDefault())).format(Long.valueOf(j));
    }

    public static boolean isModuleActive() {
        return false;
    }
}
