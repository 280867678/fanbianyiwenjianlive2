package androidx.constraintlayout.motion.widget;

import android.util.Log;
import com.slzhibo.library.utils.ConstantUtils;
import java.io.PrintStream;

public class Debug {
    public static void logStack(String str, String str2, int i) {
        StackTraceElement[] stackTrace = new Throwable().getStackTrace();
        int i2 = 1;
        i = Math.min(i, stackTrace.length - 1);
        String str3 = ConstantUtils.PLACEHOLDER_STR_ONE;
        String str4 = str3;
        while (i2 <= i) {
            StackTraceElement stackTraceElement = stackTrace[i2];
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(".(");
            stringBuilder.append(stackTrace[i2].getFileName());
            stringBuilder.append(":");
            stringBuilder.append(stackTrace[i2].getLineNumber());
            stringBuilder.append(") ");
            stringBuilder.append(stackTrace[i2].getMethodName());
            String stringBuilder2 = stringBuilder.toString();
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append(str4);
            stringBuilder3.append(str3);
            str4 = stringBuilder3.toString();
            stringBuilder3 = new StringBuilder();
            stringBuilder3.append(str2);
            stringBuilder3.append(str4);
            stringBuilder3.append(stringBuilder2);
            stringBuilder3.append(str4);
            Log.v(str, stringBuilder3.toString());
            i2++;
        }
    }

    public static void printStack(String str, int i) {
        StackTraceElement[] stackTrace = new Throwable().getStackTrace();
        int i2 = 1;
        i = Math.min(i, stackTrace.length - 1);
        String str2 = ConstantUtils.PLACEHOLDER_STR_ONE;
        String str3 = str2;
        while (i2 <= i) {
            StackTraceElement stackTraceElement = stackTrace[i2];
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(".(");
            stringBuilder.append(stackTrace[i2].getFileName());
            stringBuilder.append(":");
            stringBuilder.append(stackTrace[i2].getLineNumber());
            stringBuilder.append(") ");
            String stringBuilder2 = stringBuilder.toString();
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append(str3);
            stringBuilder3.append(str2);
            str3 = stringBuilder3.toString();
            PrintStream printStream = System.out;
            StringBuilder stringBuilder4 = new StringBuilder();
            stringBuilder4.append(str);
            stringBuilder4.append(str3);
            stringBuilder4.append(stringBuilder2);
            stringBuilder4.append(str3);
            printStream.println(stringBuilder4.toString());
            i2++;
        }
    }

    public static java.lang.String getName(android.view.View r1) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = r1.getContext();	 Catch:{ Exception -> 0x0011 }
        r0 = r0.getResources();	 Catch:{ Exception -> 0x0011 }
        r1 = r1.getId();	 Catch:{ Exception -> 0x0011 }
        r1 = r0.getResourceEntryName(r1);	 Catch:{ Exception -> 0x0011 }
        return r1;
    L_0x0011:
        r1 = "UNKNOWN";
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.Debug.getName(android.view.View):java.lang.String");
    }

    public static void dumpPoc(java.lang.Object r11) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = new java.lang.Throwable;
        r0.<init>();
        r0 = r0.getStackTrace();
        r1 = 1;
        r0 = r0[r1];
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = ".(";
        r1.append(r2);
        r2 = r0.getFileName();
        r1.append(r2);
        r2 = ":";
        r1.append(r2);
        r0 = r0.getLineNumber();
        r1.append(r0);
        r0 = ")";
        r1.append(r0);
        r0 = r1.toString();
        r1 = r11.getClass();
        r2 = java.lang.System.out;
        r3 = new java.lang.StringBuilder;
        r3.<init>();
        r3.append(r0);
        r4 = "------------- ";
        r3.append(r4);
        r5 = r1.getName();
        r3.append(r5);
        r5 = " --------------------";
        r3.append(r5);
        r3 = r3.toString();
        r2.println(r3);
        r2 = r1.getFields();
        r3 = 0;
    L_0x005d:
        r6 = r2.length;
        if (r3 >= r6) goto L_0x00e0;
    L_0x0060:
        r6 = r2[r3];
        r7 = r6.get(r11);	 Catch:{ IllegalAccessException -> 0x00dc }
        r8 = r6.getName();	 Catch:{ IllegalAccessException -> 0x00dc }
        r9 = "layout_constraint";	 Catch:{ IllegalAccessException -> 0x00dc }
        r8 = r8.startsWith(r9);	 Catch:{ IllegalAccessException -> 0x00dc }
        if (r8 != 0) goto L_0x0073;	 Catch:{ IllegalAccessException -> 0x00dc }
    L_0x0072:
        goto L_0x00dc;	 Catch:{ IllegalAccessException -> 0x00dc }
    L_0x0073:
        r8 = r7 instanceof java.lang.Integer;	 Catch:{ IllegalAccessException -> 0x00dc }
        if (r8 == 0) goto L_0x0084;	 Catch:{ IllegalAccessException -> 0x00dc }
    L_0x0077:
        r8 = r7.toString();	 Catch:{ IllegalAccessException -> 0x00dc }
        r9 = "-1";	 Catch:{ IllegalAccessException -> 0x00dc }
        r8 = r8.equals(r9);	 Catch:{ IllegalAccessException -> 0x00dc }
        if (r8 == 0) goto L_0x0084;	 Catch:{ IllegalAccessException -> 0x00dc }
    L_0x0083:
        goto L_0x00dc;	 Catch:{ IllegalAccessException -> 0x00dc }
    L_0x0084:
        r8 = r7 instanceof java.lang.Integer;	 Catch:{ IllegalAccessException -> 0x00dc }
        if (r8 == 0) goto L_0x0095;	 Catch:{ IllegalAccessException -> 0x00dc }
    L_0x0088:
        r8 = r7.toString();	 Catch:{ IllegalAccessException -> 0x00dc }
        r9 = "0";	 Catch:{ IllegalAccessException -> 0x00dc }
        r8 = r8.equals(r9);	 Catch:{ IllegalAccessException -> 0x00dc }
        if (r8 == 0) goto L_0x0095;	 Catch:{ IllegalAccessException -> 0x00dc }
    L_0x0094:
        goto L_0x00dc;	 Catch:{ IllegalAccessException -> 0x00dc }
    L_0x0095:
        r8 = r7 instanceof java.lang.Float;	 Catch:{ IllegalAccessException -> 0x00dc }
        if (r8 == 0) goto L_0x00a6;	 Catch:{ IllegalAccessException -> 0x00dc }
    L_0x0099:
        r8 = r7.toString();	 Catch:{ IllegalAccessException -> 0x00dc }
        r9 = "1.0";	 Catch:{ IllegalAccessException -> 0x00dc }
        r8 = r8.equals(r9);	 Catch:{ IllegalAccessException -> 0x00dc }
        if (r8 == 0) goto L_0x00a6;	 Catch:{ IllegalAccessException -> 0x00dc }
    L_0x00a5:
        goto L_0x00dc;	 Catch:{ IllegalAccessException -> 0x00dc }
    L_0x00a6:
        r8 = r7 instanceof java.lang.Float;	 Catch:{ IllegalAccessException -> 0x00dc }
        if (r8 == 0) goto L_0x00b7;	 Catch:{ IllegalAccessException -> 0x00dc }
    L_0x00aa:
        r8 = r7.toString();	 Catch:{ IllegalAccessException -> 0x00dc }
        r9 = "0.5";	 Catch:{ IllegalAccessException -> 0x00dc }
        r8 = r8.equals(r9);	 Catch:{ IllegalAccessException -> 0x00dc }
        if (r8 == 0) goto L_0x00b7;	 Catch:{ IllegalAccessException -> 0x00dc }
    L_0x00b6:
        goto L_0x00dc;	 Catch:{ IllegalAccessException -> 0x00dc }
    L_0x00b7:
        r8 = java.lang.System.out;	 Catch:{ IllegalAccessException -> 0x00dc }
        r9 = new java.lang.StringBuilder;	 Catch:{ IllegalAccessException -> 0x00dc }
        r9.<init>();	 Catch:{ IllegalAccessException -> 0x00dc }
        r9.append(r0);	 Catch:{ IllegalAccessException -> 0x00dc }
        r10 = "    ";	 Catch:{ IllegalAccessException -> 0x00dc }
        r9.append(r10);	 Catch:{ IllegalAccessException -> 0x00dc }
        r6 = r6.getName();	 Catch:{ IllegalAccessException -> 0x00dc }
        r9.append(r6);	 Catch:{ IllegalAccessException -> 0x00dc }
        r6 = " ";	 Catch:{ IllegalAccessException -> 0x00dc }
        r9.append(r6);	 Catch:{ IllegalAccessException -> 0x00dc }
        r9.append(r7);	 Catch:{ IllegalAccessException -> 0x00dc }
        r6 = r9.toString();	 Catch:{ IllegalAccessException -> 0x00dc }
        r8.println(r6);	 Catch:{ IllegalAccessException -> 0x00dc }
    L_0x00dc:
        r3 = r3 + 1;
        goto L_0x005d;
    L_0x00e0:
        r11 = java.lang.System.out;
        r2 = new java.lang.StringBuilder;
        r2.<init>();
        r2.append(r0);
        r2.append(r4);
        r0 = r1.getSimpleName();
        r2.append(r0);
        r2.append(r5);
        r0 = r2.toString();
        r11.println(r0);
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.Debug.dumpPoc(java.lang.Object):void");
    }

    public static java.lang.String getName(android.content.Context r2, int r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = -1;
        r1 = "UNKNOWN";
        if (r3 == r0) goto L_0x000e;
    L_0x0005:
        r2 = r2.getResources();	 Catch:{ Exception -> 0x000e }
        r2 = r2.getResourceEntryName(r3);	 Catch:{ Exception -> 0x000e }
        return r2;
    L_0x000e:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.Debug.getName(android.content.Context, int):java.lang.String");
    }

    public static java.lang.String getName(android.content.Context r5, int[] r6) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = 0;
        r1 = "";
        r2 = r1;
    L_0x0004:
        r3 = r6.length;	 Catch:{ Exception -> 0x0039 }
        if (r0 >= r3) goto L_0x0038;	 Catch:{ Exception -> 0x0039 }
    L_0x0007:
        r3 = new java.lang.StringBuilder;	 Catch:{ Exception -> 0x0039 }
        r3.<init>();	 Catch:{ Exception -> 0x0039 }
        r3.append(r2);	 Catch:{ Exception -> 0x0039 }
        if (r0 != 0) goto L_0x0013;	 Catch:{ Exception -> 0x0039 }
    L_0x0011:
        r2 = r1;	 Catch:{ Exception -> 0x0039 }
        goto L_0x0015;	 Catch:{ Exception -> 0x0039 }
    L_0x0013:
        r2 = " ";	 Catch:{ Exception -> 0x0039 }
    L_0x0015:
        r3.append(r2);	 Catch:{ Exception -> 0x0039 }
        r2 = r3.toString();	 Catch:{ Exception -> 0x0039 }
        r3 = new java.lang.StringBuilder;	 Catch:{ Exception -> 0x0039 }
        r3.<init>();	 Catch:{ Exception -> 0x0039 }
        r3.append(r2);	 Catch:{ Exception -> 0x0039 }
        r2 = r5.getResources();	 Catch:{ Exception -> 0x0039 }
        r4 = r6[r0];	 Catch:{ Exception -> 0x0039 }
        r2 = r2.getResourceEntryName(r4);	 Catch:{ Exception -> 0x0039 }
        r3.append(r2);	 Catch:{ Exception -> 0x0039 }
        r2 = r3.toString();	 Catch:{ Exception -> 0x0039 }
        r0 = r0 + 1;
        goto L_0x0004;
    L_0x0038:
        return r2;
    L_0x0039:
        r5 = "UNKNOWN";
        return r5;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.Debug.getName(android.content.Context, int[]):java.lang.String");
    }

    public static String getState(MotionLayout motionLayout, int i) {
        if (i == -1) {
            return "UNDEFINED";
        }
        return motionLayout.getContext().getResources().getResourceEntryName(i);
    }

    public static java.lang.String getActionType(android.view.MotionEvent r5) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r5 = r5.getAction();
        r0 = android.view.MotionEvent.class;
        r0 = r0.getFields();
        r1 = 0;
    L_0x000b:
        r2 = r0.length;
        if (r1 >= r2) goto L_0x0035;
    L_0x000e:
        r2 = r0[r1];
        r3 = r2.getModifiers();	 Catch:{ IllegalAccessException -> 0x0032 }
        r3 = java.lang.reflect.Modifier.isStatic(r3);	 Catch:{ IllegalAccessException -> 0x0032 }
        if (r3 == 0) goto L_0x0032;	 Catch:{ IllegalAccessException -> 0x0032 }
    L_0x001a:
        r3 = r2.getType();	 Catch:{ IllegalAccessException -> 0x0032 }
        r4 = java.lang.Integer.TYPE;	 Catch:{ IllegalAccessException -> 0x0032 }
        r3 = r3.equals(r4);	 Catch:{ IllegalAccessException -> 0x0032 }
        if (r3 == 0) goto L_0x0032;	 Catch:{ IllegalAccessException -> 0x0032 }
    L_0x0026:
        r3 = 0;	 Catch:{ IllegalAccessException -> 0x0032 }
        r3 = r2.getInt(r3);	 Catch:{ IllegalAccessException -> 0x0032 }
        if (r3 != r5) goto L_0x0032;	 Catch:{ IllegalAccessException -> 0x0032 }
    L_0x002d:
        r5 = r2.getName();	 Catch:{ IllegalAccessException -> 0x0032 }
        return r5;
    L_0x0032:
        r1 = r1 + 1;
        goto L_0x000b;
    L_0x0035:
        r5 = "---";
        return r5;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.Debug.getActionType(android.view.MotionEvent):java.lang.String");
    }

    public static String getLocation() {
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[1];
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(".(");
        stringBuilder.append(stackTraceElement.getFileName());
        stringBuilder.append(":");
        stringBuilder.append(stackTraceElement.getLineNumber());
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public static String getLoc() {
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[1];
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(".(");
        stringBuilder.append(stackTraceElement.getFileName());
        stringBuilder.append(":");
        stringBuilder.append(stackTraceElement.getLineNumber());
        stringBuilder.append(") ");
        stringBuilder.append(stackTraceElement.getMethodName());
        stringBuilder.append("()");
        return stringBuilder.toString();
    }

    public static String getLocation2() {
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[2];
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(".(");
        stringBuilder.append(stackTraceElement.getFileName());
        stringBuilder.append(":");
        stringBuilder.append(stackTraceElement.getLineNumber());
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public static String getCallFrom(int i) {
        i = new Throwable().getStackTrace()[i + 2];
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(".(");
        stringBuilder.append(i.getFileName());
        stringBuilder.append(":");
        stringBuilder.append(i.getLineNumber());
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public static void dumpLayoutParams(android.view.ViewGroup r11, java.lang.String r12) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = new java.lang.Throwable;
        r0.<init>();
        r0 = r0.getStackTrace();
        r1 = 1;
        r0 = r0[r1];
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = ".(";
        r1.append(r2);
        r2 = r0.getFileName();
        r1.append(r2);
        r2 = ":";
        r1.append(r2);
        r0 = r0.getLineNumber();
        r1.append(r0);
        r0 = ") ";
        r1.append(r0);
        r1.append(r12);
        r0 = "  ";
        r1.append(r0);
        r0 = r1.toString();
        r1 = r11.getChildCount();
        r2 = java.lang.System.out;
        r3 = new java.lang.StringBuilder;
        r3.<init>();
        r3.append(r12);
        r12 = " children ";
        r3.append(r12);
        r3.append(r1);
        r12 = r3.toString();
        r2.println(r12);
        r12 = 0;
        r2 = 0;
    L_0x0059:
        if (r2 >= r1) goto L_0x00d7;
    L_0x005b:
        r3 = r11.getChildAt(r2);
        r4 = java.lang.System.out;
        r5 = new java.lang.StringBuilder;
        r5.<init>();
        r5.append(r0);
        r6 = "     ";
        r5.append(r6);
        r6 = getName(r3);
        r5.append(r6);
        r5 = r5.toString();
        r4.println(r5);
        r3 = r3.getLayoutParams();
        r4 = r3.getClass();
        r4 = r4.getFields();
        r5 = 0;
    L_0x0089:
        r6 = r4.length;
        if (r5 >= r6) goto L_0x00d4;
    L_0x008c:
        r6 = r4[r5];
        r7 = r6.get(r3);	 Catch:{ IllegalAccessException -> 0x00d1 }
        r8 = r6.getName();	 Catch:{ IllegalAccessException -> 0x00d1 }
        r9 = "To";	 Catch:{ IllegalAccessException -> 0x00d1 }
        r8 = r8.contains(r9);	 Catch:{ IllegalAccessException -> 0x00d1 }
        if (r8 != 0) goto L_0x009f;	 Catch:{ IllegalAccessException -> 0x00d1 }
    L_0x009e:
        goto L_0x00d1;	 Catch:{ IllegalAccessException -> 0x00d1 }
    L_0x009f:
        r8 = r7.toString();	 Catch:{ IllegalAccessException -> 0x00d1 }
        r9 = "-1";	 Catch:{ IllegalAccessException -> 0x00d1 }
        r8 = r8.equals(r9);	 Catch:{ IllegalAccessException -> 0x00d1 }
        if (r8 == 0) goto L_0x00ac;	 Catch:{ IllegalAccessException -> 0x00d1 }
    L_0x00ab:
        goto L_0x00d1;	 Catch:{ IllegalAccessException -> 0x00d1 }
    L_0x00ac:
        r8 = java.lang.System.out;	 Catch:{ IllegalAccessException -> 0x00d1 }
        r9 = new java.lang.StringBuilder;	 Catch:{ IllegalAccessException -> 0x00d1 }
        r9.<init>();	 Catch:{ IllegalAccessException -> 0x00d1 }
        r9.append(r0);	 Catch:{ IllegalAccessException -> 0x00d1 }
        r10 = "       ";	 Catch:{ IllegalAccessException -> 0x00d1 }
        r9.append(r10);	 Catch:{ IllegalAccessException -> 0x00d1 }
        r6 = r6.getName();	 Catch:{ IllegalAccessException -> 0x00d1 }
        r9.append(r6);	 Catch:{ IllegalAccessException -> 0x00d1 }
        r6 = " ";	 Catch:{ IllegalAccessException -> 0x00d1 }
        r9.append(r6);	 Catch:{ IllegalAccessException -> 0x00d1 }
        r9.append(r7);	 Catch:{ IllegalAccessException -> 0x00d1 }
        r6 = r9.toString();	 Catch:{ IllegalAccessException -> 0x00d1 }
        r8.println(r6);	 Catch:{ IllegalAccessException -> 0x00d1 }
    L_0x00d1:
        r5 = r5 + 1;
        goto L_0x0089;
    L_0x00d4:
        r2 = r2 + 1;
        goto L_0x0059;
    L_0x00d7:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.Debug.dumpLayoutParams(android.view.ViewGroup, java.lang.String):void");
    }

    public static void dumpLayoutParams(android.view.ViewGroup.LayoutParams r7, java.lang.String r8) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = new java.lang.Throwable;
        r0.<init>();
        r0 = r0.getStackTrace();
        r1 = 1;
        r0 = r0[r1];
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = ".(";
        r1.append(r2);
        r2 = r0.getFileName();
        r1.append(r2);
        r2 = ":";
        r1.append(r2);
        r0 = r0.getLineNumber();
        r1.append(r0);
        r0 = ") ";
        r1.append(r0);
        r1.append(r8);
        r8 = "  ";
        r1.append(r8);
        r0 = r1.toString();
        r1 = java.lang.System.out;
        r2 = new java.lang.StringBuilder;
        r2.<init>();
        r3 = " >>>>>>>>>>>>>>>>>>. dump ";
        r2.append(r3);
        r2.append(r0);
        r2.append(r8);
        r8 = r7.getClass();
        r8 = r8.getName();
        r2.append(r8);
        r8 = r2.toString();
        r1.println(r8);
        r8 = r7.getClass();
        r8 = r8.getFields();
        r1 = 0;
    L_0x0067:
        r2 = r8.length;
        if (r1 >= r2) goto L_0x00ae;
    L_0x006a:
        r2 = r8[r1];
        r3 = r2.get(r7);	 Catch:{ IllegalAccessException -> 0x00ab }
        r2 = r2.getName();	 Catch:{ IllegalAccessException -> 0x00ab }
        r4 = "To";	 Catch:{ IllegalAccessException -> 0x00ab }
        r4 = r2.contains(r4);	 Catch:{ IllegalAccessException -> 0x00ab }
        if (r4 != 0) goto L_0x007d;	 Catch:{ IllegalAccessException -> 0x00ab }
    L_0x007c:
        goto L_0x00ab;	 Catch:{ IllegalAccessException -> 0x00ab }
    L_0x007d:
        r4 = r3.toString();	 Catch:{ IllegalAccessException -> 0x00ab }
        r5 = "-1";	 Catch:{ IllegalAccessException -> 0x00ab }
        r4 = r4.equals(r5);	 Catch:{ IllegalAccessException -> 0x00ab }
        if (r4 == 0) goto L_0x008a;	 Catch:{ IllegalAccessException -> 0x00ab }
    L_0x0089:
        goto L_0x00ab;	 Catch:{ IllegalAccessException -> 0x00ab }
    L_0x008a:
        r4 = java.lang.System.out;	 Catch:{ IllegalAccessException -> 0x00ab }
        r5 = new java.lang.StringBuilder;	 Catch:{ IllegalAccessException -> 0x00ab }
        r5.<init>();	 Catch:{ IllegalAccessException -> 0x00ab }
        r5.append(r0);	 Catch:{ IllegalAccessException -> 0x00ab }
        r6 = "       ";	 Catch:{ IllegalAccessException -> 0x00ab }
        r5.append(r6);	 Catch:{ IllegalAccessException -> 0x00ab }
        r5.append(r2);	 Catch:{ IllegalAccessException -> 0x00ab }
        r2 = " ";	 Catch:{ IllegalAccessException -> 0x00ab }
        r5.append(r2);	 Catch:{ IllegalAccessException -> 0x00ab }
        r5.append(r3);	 Catch:{ IllegalAccessException -> 0x00ab }
        r2 = r5.toString();	 Catch:{ IllegalAccessException -> 0x00ab }
        r4.println(r2);	 Catch:{ IllegalAccessException -> 0x00ab }
    L_0x00ab:
        r1 = r1 + 1;
        goto L_0x0067;
    L_0x00ae:
        r7 = java.lang.System.out;
        r8 = new java.lang.StringBuilder;
        r8.<init>();
        r1 = " <<<<<<<<<<<<<<<<< dump ";
        r8.append(r1);
        r8.append(r0);
        r8 = r8.toString();
        r7.println(r8);
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.Debug.dumpLayoutParams(android.view.ViewGroup$LayoutParams, java.lang.String):void");
    }
}
