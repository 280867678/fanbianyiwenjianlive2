package android.support.constraint.motion;

import android.content.Context;
import android.content.res.Resources;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.tomatolive.library.utils.ConstantUtils;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;

/* loaded from: classes5.dex */
public class Debug {
    /*  JADX ERROR: NullPointerException in pass: RegionMakerVisitor
        java.lang.NullPointerException
        */
    public static void logStack(java.lang.String r6, java.lang.String r7, int r8) {
        /*
            java.lang.Throwable r0 = new java.lang.Throwable
            r0.<init>()
            java.lang.StackTraceElement[] r0 = r0.getStackTrace()
            int r1 = r0.length
            r2 = 1
            int r1 = r1 - r2
            int r8 = java.lang.Math.min(r8, r1)
            java.lang.String r1 = " "
            r3 = r1
        L14:
            if (r2 > r8) goto L78
            r4 = r0[r2]
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = ".("
            r4.append(r5)
            r5 = r0[r2]
            java.lang.String r5 = r5.getFileName()
            r4.append(r5)
            java.lang.String r5 = ":"
            r4.append(r5)
            r5 = r0[r2]
            int r5 = r5.getLineNumber()
            r4.append(r5)
            java.lang.String r5 = ") "
            r4.append(r5)
            r5 = r0[r2]
            java.lang.String r5 = r5.getMethodName()
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r3)
            r5.append(r1)
            java.lang.String r3 = r5.toString()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r7)
            r5.append(r3)
            r5.append(r4)
            r5.append(r3)
            java.lang.String r4 = r5.toString()
            android.util.Log.v(r6, r4)
            int r2 = r2 + 1
            goto L14
        L78:
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.Debug.logStack(java.lang.String, java.lang.String, int):void");
    }

    /*  JADX ERROR: NullPointerException in pass: RegionMakerVisitor
        java.lang.NullPointerException
        */
    public static void printStack(java.lang.String r7, int r8) {
        /*
            java.lang.Throwable r0 = new java.lang.Throwable
            r0.<init>()
            java.lang.StackTraceElement[] r0 = r0.getStackTrace()
            int r1 = r0.length
            r2 = 1
            int r1 = r1 - r2
            int r8 = java.lang.Math.min(r8, r1)
            java.lang.String r1 = " "
            r3 = r1
        L14:
            if (r2 > r8) goto L71
            r4 = r0[r2]
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = ".("
            r4.append(r5)
            r5 = r0[r2]
            java.lang.String r5 = r5.getFileName()
            r4.append(r5)
            java.lang.String r5 = ":"
            r4.append(r5)
            r5 = r0[r2]
            int r5 = r5.getLineNumber()
            r4.append(r5)
            java.lang.String r5 = ") "
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r3)
            r5.append(r1)
            java.lang.String r3 = r5.toString()
            java.io.PrintStream r5 = java.lang.System.out
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r6.append(r7)
            r6.append(r3)
            r6.append(r4)
            r6.append(r3)
            java.lang.String r4 = r6.toString()
            r5.println(r4)
            int r2 = r2 + 1
            goto L14
        L71:
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.Debug.printStack(java.lang.String, int):void");
    }

    public static String getName(View view) {
        try {
            return view.getContext().getResources().getResourceEntryName(view.getId());
        } catch (Exception unused) {
            return "UNKNOWN";
        }
    }

    public static void dumpPoc(Object obj) {
        Field[] fields;
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[1];
        String str = ".(" + stackTraceElement.getFileName() + ":" + stackTraceElement.getLineNumber() + ")";
        Class<?> cls = obj.getClass();
        System.out.println(str + "------------- " + cls.getName() + " --------------------");
        for (Field field : cls.getFields()) {
            try {
                Object obj2 = field.get(obj);
                if (field.getName().startsWith("layout_constraint") && ((!(obj2 instanceof Integer) || !obj2.toString().equals("-1")) && ((!(obj2 instanceof Integer) || !obj2.toString().equals("0")) && ((!(obj2 instanceof Float) || !obj2.toString().equals("1.0")) && (!(obj2 instanceof Float) || !obj2.toString().equals("0.5")))))) {
                    System.out.println(str + "    " + field.getName() + ConstantUtils.PLACEHOLDER_STR_ONE + obj2);
                }
            } catch (IllegalAccessException unused) {
            }
        }
        System.out.println(str + "------------- " + cls.getSimpleName() + " --------------------");
    }

    public static String getName(Context context, int i) {
        if (i == -1) {
            return "UNKNOWN";
        }
        try {
            return context.getResources().getResourceEntryName(i);
        } catch (Exception unused) {
            return "?" + i;
        }
    }

    public static String getName(Context context, int[] iArr) {
        String str;
        try {
            String str2 = iArr.length + "[";
            int i = 0;
            while (i < iArr.length) {
                StringBuilder sb = new StringBuilder();
                sb.append(str2);
                sb.append(i == 0 ? "" : ConstantUtils.PLACEHOLDER_STR_ONE);
                String sb2 = sb.toString();
                try {
                    str = context.getResources().getResourceEntryName(iArr[i]);
                } catch (Resources.NotFoundException unused) {
                    str = "? " + iArr[i] + ConstantUtils.PLACEHOLDER_STR_ONE;
                }
                str2 = sb2 + str;
                i++;
            }
            return str2 + "]";
        } catch (Exception e) {
            Log.v("DEBUG", e.toString());
            return "UNKNOWN";
        }
    }

    public static String getState(MotionLayout motionLayout, int i) {
        return i == -1 ? "UNDEFINED" : motionLayout.getContext().getResources().getResourceEntryName(i);
    }

    public static String getActionType(MotionEvent motionEvent) {
        Field[] fields;
        int action = motionEvent.getAction();
        for (Field field : MotionEvent.class.getFields()) {
            try {
                if (Modifier.isStatic(field.getModifiers()) && field.getType().equals(Integer.TYPE) && field.getInt(null) == action) {
                    return field.getName();
                }
            } catch (IllegalAccessException unused) {
            }
        }
        return "---";
    }

    public static String getLocation() {
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[1];
        return ".(" + stackTraceElement.getFileName() + ":" + stackTraceElement.getLineNumber() + ")";
    }

    public static String getLoc() {
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[1];
        return ".(" + stackTraceElement.getFileName() + ":" + stackTraceElement.getLineNumber() + ") " + stackTraceElement.getMethodName() + "()";
    }

    public static String getLocation2() {
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[2];
        return ".(" + stackTraceElement.getFileName() + ":" + stackTraceElement.getLineNumber() + ")";
    }

    public static String getCallFrom(int i) {
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[i + 2];
        return ".(" + stackTraceElement.getFileName() + ":" + stackTraceElement.getLineNumber() + ")";
    }

    /*  JADX ERROR: NullPointerException in pass: RegionMakerVisitor
        java.lang.NullPointerException
        */
    public static void dumpLayoutParams(android.view.ViewGroup r11, java.lang.String r12) {
        /*
            java.lang.Throwable r0 = new java.lang.Throwable
            r0.<init>()
            java.lang.StackTraceElement[] r0 = r0.getStackTrace()
            r1 = 1
            r0 = r0[r1]
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = ".("
            r1.append(r2)
            java.lang.String r2 = r0.getFileName()
            r1.append(r2)
            java.lang.String r2 = ":"
            r1.append(r2)
            int r0 = r0.getLineNumber()
            r1.append(r0)
            java.lang.String r0 = ") "
            r1.append(r0)
            r1.append(r12)
            java.lang.String r0 = "  "
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            int r1 = r11.getChildCount()
            java.io.PrintStream r2 = java.lang.System.out
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r12)
            java.lang.String r12 = " children "
            r3.append(r12)
            r3.append(r1)
            java.lang.String r12 = r3.toString()
            r2.println(r12)
            r12 = 0
            r2 = 0
        L5e:
            if (r2 >= r1) goto Le2
            android.view.View r3 = r11.getChildAt(r2)
            java.io.PrintStream r4 = java.lang.System.out
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r0)
            java.lang.String r6 = "     "
            r5.append(r6)
            java.lang.String r6 = getName(r3)
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            r4.println(r5)
            android.view.ViewGroup$LayoutParams r3 = r3.getLayoutParams()
            java.lang.Class r4 = r3.getClass()
            java.lang.reflect.Field[] r4 = r4.getFields()
            r5 = 0
        L8f:
            int r6 = r4.length
            if (r5 >= r6) goto Lde
            r6 = r4[r5]
            java.lang.Object r7 = r6.get(r3)     // Catch: java.lang.IllegalAccessException -> Ldb
            java.lang.String r8 = r6.getName()     // Catch: java.lang.IllegalAccessException -> Ldb
            java.lang.String r9 = "To"
            boolean r8 = r8.contains(r9)     // Catch: java.lang.IllegalAccessException -> Ldb
            if (r8 != 0) goto La6
            goto Ldb
        La6:
            java.lang.String r8 = r7.toString()     // Catch: java.lang.IllegalAccessException -> Ldb
            java.lang.String r9 = "-1"
            boolean r8 = r8.equals(r9)     // Catch: java.lang.IllegalAccessException -> Ldb
            if (r8 == 0) goto Lb4
            goto Ldb
        Lb4:
            java.io.PrintStream r8 = java.lang.System.out     // Catch: java.lang.IllegalAccessException -> Ldb
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch: java.lang.IllegalAccessException -> Ldb
            r9.<init>()     // Catch: java.lang.IllegalAccessException -> Ldb
            r9.append(r0)     // Catch: java.lang.IllegalAccessException -> Ldb
            java.lang.String r10 = "       "
            r9.append(r10)     // Catch: java.lang.IllegalAccessException -> Ldb
            java.lang.String r6 = r6.getName()     // Catch: java.lang.IllegalAccessException -> Ldb
            r9.append(r6)     // Catch: java.lang.IllegalAccessException -> Ldb
            java.lang.String r6 = " "
            r9.append(r6)     // Catch: java.lang.IllegalAccessException -> Ldb
            r9.append(r7)     // Catch: java.lang.IllegalAccessException -> Ldb
            java.lang.String r6 = r9.toString()     // Catch: java.lang.IllegalAccessException -> Ldb
            r8.println(r6)     // Catch: java.lang.IllegalAccessException -> Ldb
        Ldb:
            int r5 = r5 + 1
            goto L8f
        Lde:
            int r2 = r2 + 1
            goto L5e
        Le2:
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.Debug.dumpLayoutParams(android.view.ViewGroup, java.lang.String):void");
    }

    public static void dumpLayoutParams(ViewGroup.LayoutParams layoutParams, String str) {
        Field[] fields;
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[1];
        String str2 = ".(" + stackTraceElement.getFileName() + ":" + stackTraceElement.getLineNumber() + ") " + str + ConstantUtils.PLACEHOLDER_STR_TWO;
        System.out.println(" >>>>>>>>>>>>>>>>>>. dump " + str2 + ConstantUtils.PLACEHOLDER_STR_TWO + layoutParams.getClass().getName());
        for (Field field : layoutParams.getClass().getFields()) {
            try {
                Object obj = field.get(layoutParams);
                String name = field.getName();
                if (name.contains("To") && !obj.toString().equals("-1")) {
                    System.out.println(str2 + "       " + name + ConstantUtils.PLACEHOLDER_STR_ONE + obj);
                }
            } catch (IllegalAccessException unused) {
            }
        }
        System.out.println(" <<<<<<<<<<<<<<<<< dump " + str2);
    }
}
