package com.asha.vrlib.common;

import android.app.ActivityManager;
import android.content.Context;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import android.opengl.Matrix;
import android.util.Log;
import com.asha.vrlib.p101c.AbstractC3312a;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import com.tomatolive.library.utils.ConstantUtils;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: com.asha.vrlib.common.b */
/* loaded from: classes2.dex */
public class C3323b {

    /* renamed from: a */
    public static final float[] f9913a = new float[16];

    /* renamed from: b */
    private static final String f9914b = "GLUtil";

    static {
        Matrix.setIdentityM(f9913a, 0);
    }

    /* renamed from: a */
    public static float[] m60882a() {
        return f9913a;
    }

    /* renamed from: a */
    public static boolean m60879a(Context context) {
        return ((ActivityManager) context.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME)).getDeviceConfigurationInfo().reqGlEsVersion >= 131072;
    }

    /* renamed from: a */
    public static void m60876a(String str) {
        while (true) {
            int glGetError = GLES20.glGetError();
            if (glGetError != 0) {
                Log.e(f9914b, str + ": glError " + GLUtils.getEGLErrorString(glGetError));
            } else {
                return;
            }
        }
    }

    /* renamed from: a */
    public static String m60878a(Context context, int i) {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(context.getResources().openRawResource(i)));
        StringBuilder sb = new StringBuilder();
        while (true) {
            try {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    return sb.toString();
                }
                sb.append(readLine);
                sb.append('\n');
            } catch (IOException unused) {
                return null;
            }
        }
    }

    /* renamed from: a */
    public static int m60880a(int i, String str) {
        int glCreateShader = GLES20.glCreateShader(i);
        if (glCreateShader != 0) {
            GLES20.glShaderSource(glCreateShader, str);
            GLES20.glCompileShader(glCreateShader);
            int[] iArr = new int[1];
            GLES20.glGetShaderiv(glCreateShader, 35713, iArr, 0);
            if (iArr[0] == 0) {
                Log.e(f9914b, "Error compiling shader: " + GLES20.glGetShaderInfoLog(glCreateShader));
                GLES20.glDeleteShader(glCreateShader);
                glCreateShader = 0;
            }
        }
        if (glCreateShader != 0) {
            return glCreateShader;
        }
        throw new RuntimeException("Error creating shader.");
    }

    /* renamed from: a */
    public static int m60881a(int i, int i2, String[] strArr) {
        int glCreateProgram = GLES20.glCreateProgram();
        if (glCreateProgram != 0) {
            GLES20.glAttachShader(glCreateProgram, i);
            GLES20.glAttachShader(glCreateProgram, i2);
            if (strArr != null) {
                int length = strArr.length;
                for (int i3 = 0; i3 < length; i3++) {
                    GLES20.glBindAttribLocation(glCreateProgram, i3, strArr[i3]);
                }
            }
            GLES20.glLinkProgram(glCreateProgram);
            int[] iArr = new int[1];
            GLES20.glGetProgramiv(glCreateProgram, 35714, iArr, 0);
            if (iArr[0] == 0) {
                Log.e(f9914b, "Error compiling program: " + GLES20.glGetProgramInfoLog(glCreateProgram));
                GLES20.glDeleteProgram(glCreateProgram);
                glCreateProgram = 0;
            }
        }
        if (glCreateProgram != 0) {
            return glCreateProgram;
        }
        throw new RuntimeException("Error creating program.");
    }

    /* renamed from: a */
    public static void m60877a(Context context, int i, AbstractC3312a aVar) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(context.getResources().openRawResource(i)));
        while (true) {
            try {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                if (readLine.startsWith("v ")) {
                    arrayList.add(readLine.substring(2));
                }
                if (readLine.startsWith("vt ")) {
                    arrayList2.add(readLine.substring(3));
                }
                if (readLine.startsWith("f ")) {
                    arrayList3.add(readLine.substring(2));
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        float[] fArr = new float[arrayList3.size() * 3 * 3];
        float[] fArr2 = new float[arrayList3.size() * 3 * 2];
        short[] sArr = new short[arrayList3.size() * 3];
        Iterator it2 = arrayList3.iterator();
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (it2.hasNext()) {
            String[] split = ((String) it2.next()).split(ConstantUtils.PLACEHOLDER_STR_ONE);
            int length = split.length;
            int i5 = i4;
            int i6 = i2;
            int i7 = 0;
            while (i7 < length) {
                String str = split[i7];
                i3++;
                sArr[i3] = (short) i3;
                String[] split2 = str.split("/");
                String[] split3 = ((String) arrayList.get(Integer.parseInt(split2[0]) - 1)).split(ConstantUtils.PLACEHOLDER_STR_ONE);
                String[] split4 = ((String) arrayList2.get(Integer.parseInt(split2[1]) - 1)).split(ConstantUtils.PLACEHOLDER_STR_ONE);
                int i8 = i6;
                for (String str2 : split3) {
                    i8++;
                    fArr[i8] = Float.parseFloat(str2);
                }
                for (String str3 : split4) {
                    i5++;
                    fArr2[i5] = Float.parseFloat(str3);
                }
                i7++;
                i6 = i8;
            }
            i2 = i6;
            i4 = i5;
        }
        FloatBuffer put = ByteBuffer.allocateDirect(fArr.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer().put(fArr);
        put.position(0);
        FloatBuffer put2 = ByteBuffer.allocateDirect(fArr2.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer().put(fArr2);
        put2.position(0);
        aVar.m60907a(0, put);
        aVar.m60907a(1, put);
        aVar.m60903b(0, put2);
        aVar.m60903b(1, put2);
        aVar.m60908a(sArr.length);
    }
}
