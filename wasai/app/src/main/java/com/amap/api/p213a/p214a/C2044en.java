package com.amap.api.p213a.p214a;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import android.os.Build;
import android.util.Log;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.amap.api.maps.AMapUtils;
import com.amap.api.maps.model.BaseHoleOptions;
import com.amap.api.maps.model.CircleHoleOptions;
import com.amap.api.maps.model.LatLng;
import com.amap.api.maps.model.LatLngBounds;
import com.amap.api.maps.model.PolygonHoleOptions;
import com.amap.api.maps.utils.SpatialRelationUtil;
import com.amap.api.p213a.p214a.SDKInfo;
import com.autonavi.amap.mapcore.AbstractCameraUpdateMessage;
import com.autonavi.amap.mapcore.AeUtil;
import com.autonavi.amap.mapcore.DPoint;
import com.autonavi.amap.mapcore.FPoint;
import com.autonavi.amap.mapcore.FPoint3;
import com.autonavi.amap.mapcore.FileUtil;
import com.autonavi.amap.mapcore.IPoint;
import com.autonavi.amap.mapcore.MapConfig;
import com.autonavi.amap.mapcore.VirtualEarthProjection;
import com.autonavi.p231ae.gmap.GLMapState;
import com.huawei.hms.framework.common.ContainerUtils;
import com.p416ut.device.AidConstants;
import com.tencent.imsdk.TIMImageElem;
import com.zhihu.matisse.filter.Filter;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: Util.java */
/* renamed from: com.amap.api.a.a.en */
/* loaded from: classes.dex */
public class C2044en {

    /* renamed from: a */
    private static FPoint[] f9444a = {FPoint.obtain(), FPoint.obtain(), FPoint.obtain(), FPoint.obtain()};

    /* renamed from: b */
    private static List<Float> f9445b = new ArrayList(4);

    /* renamed from: c */
    private static List<Float> f9446c = new ArrayList(4);

    /* renamed from: a */
    public static double m15447a(double d, double d2, double d3, double d4, double d5, double d6) {
        return ((d3 - d) * (d6 - d2)) - ((d5 - d) * (d4 - d2));
    }

    /* renamed from: a */
    public static float m15444a(float f, float f2) {
        int i;
        if (f <= 40.0f) {
            return f;
        }
        if (f2 <= 15.0f) {
            i = 40;
        } else if (f2 <= 16.0f) {
            i = 56;
        } else if (f2 <= 17.0f) {
            i = 66;
        } else {
            int i2 = (f2 > 18.0f ? 1 : (f2 == 18.0f ? 0 : -1));
            i = i2 <= 0 ? 74 : i2 <= 0 ? 78 : 80;
        }
        float f3 = i;
        return f > f3 ? f3 : f;
    }

    /* renamed from: a */
    public static boolean m15446a(double d, double d2, double d3, double d4, double d5, double d6, double d7, double d8) {
        double d9 = d3 - d;
        double d10 = d8 - d6;
        double d11 = d4 - d2;
        double d12 = d7 - d5;
        double d13 = (d9 * d10) - (d11 * d12);
        if (d13 != 0.0d) {
            double d14 = d2 - d6;
            double d15 = d - d5;
            double d16 = ((d12 * d14) - (d10 * d15)) / d13;
            double d17 = ((d14 * d9) - (d15 * d11)) / d13;
            if (d16 >= 0.0d && d16 <= 1.0d && d17 >= 0.0d && d17 <= 1.0d) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public static Bitmap m15433a(Context context, String str) {
        try {
            InputStream open = ResourcesUtil.m15467a(context).open(str);
            Bitmap decodeStream = BitmapFactory.decodeStream(open);
            open.close();
            return decodeStream;
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "Util", "fromAsset");
            return null;
        }
    }

    /* renamed from: a */
    public static void m15427a(Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    /* renamed from: a */
    public static String m15407a(String str, Object obj) {
        return str + ContainerUtils.KEY_VALUE_DELIMITER + String.valueOf(obj);
    }

    /* renamed from: a */
    public static float m15412a(MapConfig mapConfig, float f) {
        if (mapConfig != null) {
            if (f > mapConfig.maxZoomLevel) {
                return mapConfig.maxZoomLevel;
            }
            return f < mapConfig.minZoomLevel ? mapConfig.minZoomLevel : f;
        } else if (f > 20.0f) {
            return 20.0f;
        } else {
            if (f < 3.0f) {
                return 3.0f;
            }
            return f;
        }
    }

    /* renamed from: a */
    public static FloatBuffer m15400a(float[] fArr) {
        try {
            ByteBuffer allocateDirect = ByteBuffer.allocateDirect(fArr.length * 4);
            allocateDirect.order(ByteOrder.nativeOrder());
            FloatBuffer asFloatBuffer = allocateDirect.asFloatBuffer();
            asFloatBuffer.put(fArr);
            asFloatBuffer.position(0);
            return asFloatBuffer;
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "Util", "makeFloatBuffer1");
            th.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public static FloatBuffer m15399a(float[] fArr, FloatBuffer floatBuffer) {
        try {
            floatBuffer.clear();
            floatBuffer.put(fArr);
            floatBuffer.position(0);
            return floatBuffer;
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "Util", "makeFloatBuffer2");
            th.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public static int m15440a(int i, int i2) {
        return m15435a(0, Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888), true);
    }

    /* renamed from: a */
    public static int m15432a(Bitmap bitmap) {
        return m15430a(bitmap, false);
    }

    /* renamed from: a */
    public static int m15430a(Bitmap bitmap, boolean z) {
        return m15435a(0, bitmap, z);
    }

    /* renamed from: a */
    public static int m15435a(int i, Bitmap bitmap, boolean z) {
        int b = m15390b(i, bitmap, z);
        if (bitmap != null) {
            bitmap.recycle();
        }
        return b;
    }

    /* renamed from: b */
    public static int m15390b(int i, Bitmap bitmap, boolean z) {
        if (bitmap == null || bitmap.isRecycled()) {
            return 0;
        }
        if (i == 0) {
            int[] iArr = {0};
            GLES20.glGenTextures(1, iArr, 0);
            i = iArr[0];
        }
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, i);
        GLES20.glTexParameterf(3553, 10241, 9729.0f);
        GLES20.glTexParameterf(3553, 10240, 9729.0f);
        if (z) {
            GLES20.glTexParameterf(3553, 10242, 10497.0f);
            GLES20.glTexParameterf(3553, 10243, 10497.0f);
        } else {
            GLES20.glTexParameterf(3553, 10242, 33071.0f);
            GLES20.glTexParameterf(3553, 10243, 33071.0f);
        }
        GLUtils.texImage2D(3553, 0, bitmap, 0);
        return i;
    }

    /* renamed from: a */
    public static int m15436a(int i, Bitmap bitmap, int i2, int i3) {
        if (bitmap == null || bitmap.isRecycled()) {
            return 0;
        }
        if (i == 0) {
            int[] iArr = {0};
            GLES20.glGenTextures(1, iArr, 0);
            i = iArr[0];
        }
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, i);
        GLUtils.texSubImage2D(3553, 0, i2, i3, bitmap);
        return i;
    }

    /* renamed from: a */
    public static String m15395a(String... strArr) {
        StringBuilder sb = new StringBuilder();
        int i = 0;
        for (String str : strArr) {
            sb.append(str);
            if (i != strArr.length - 1) {
                sb.append(",");
            }
            i++;
        }
        return sb.toString();
    }

    /* renamed from: a */
    public static int m15396a(Object[] objArr) {
        return Arrays.hashCode(objArr);
    }

    /* renamed from: a */
    public static Bitmap m15431a(Bitmap bitmap, float f) {
        if (bitmap == null) {
            return null;
        }
        return Bitmap.createScaledBitmap(bitmap, (int) (bitmap.getWidth() * f), (int) (bitmap.getHeight() * f), true);
    }

    /* renamed from: a */
    public static String m15434a(Context context) {
        File file = new File(FileUtil.getMapBaseStorage(context), AeUtil.ROOT_DATA_PATH_NAME);
        if (!file.exists()) {
            file.mkdir();
        }
        File file2 = new File(file.toString() + File.separator);
        if (!file2.exists()) {
            file2.mkdir();
        }
        return file.toString() + File.separator;
    }

    /* renamed from: b */
    public static String m15389b(Context context) {
        return FileUtil.getMapBaseStorage(context) + File.separator + "data" + File.separator;
    }

    /* renamed from: c */
    public static String m15379c(Context context) {
        String a = m15434a(context);
        if (a == null) {
            return null;
        }
        File file = new File(a, "VMAP2");
        if (!file.exists()) {
            file.mkdir();
        }
        return file.toString() + File.separator;
    }

    /* renamed from: a */
    public static String m15441a(int i) {
        if (i < 1000) {
            return i + "m";
        }
        return (i / AidConstants.EVENT_REQUEST_STARTED) + "km";
    }

    /* renamed from: d */
    public static boolean m15377d(Context context) {
        ConnectivityManager connectivityManager;
        NetworkInfo activeNetworkInfo;
        NetworkInfo.State state;
        return (context == null || (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")) == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null || (state = activeNetworkInfo.getState()) == null || state == NetworkInfo.State.DISCONNECTED || state == NetworkInfo.State.DISCONNECTING) ? false : true;
    }

    /* renamed from: a */
    public static boolean m15448a() {
        return Build.VERSION.SDK_INT >= 8;
    }

    /* renamed from: b */
    public static boolean m15394b() {
        return Build.VERSION.SDK_INT >= 9;
    }

    /* renamed from: c */
    public static boolean m15380c() {
        return Build.VERSION.SDK_INT >= 11;
    }

    /* renamed from: d */
    public static boolean m15378d() {
        return Build.VERSION.SDK_INT >= 12;
    }

    /* renamed from: b */
    public static void m15392b(int i) {
        GLES20.glDeleteTextures(1, new int[]{i}, 0);
    }

    /* renamed from: a */
    public static String m15408a(InputStream inputStream) {
        try {
            return new String(m15384b(inputStream), "utf-8");
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "Util", "decodeAssetResData");
            th.printStackTrace();
            return null;
        }
    }

    /* renamed from: b */
    public static byte[] m15384b(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[2048];
        while (true) {
            int read = inputStream.read(bArr, 0, 2048);
            if (read == -1) {
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr, 0, read);
        }
    }

    /* renamed from: a */
    public static String m15409a(File file) {
        BufferedReader bufferedReader;
        Throwable th;
        FileNotFoundException e;
        IOException e2;
        StringBuffer stringBuffer = new StringBuffer();
        FileInputStream fileInputStream = null;
        try {
            try {
                try {
                    FileInputStream fileInputStream2 = new FileInputStream(file);
                    try {
                        BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(fileInputStream2, "utf-8"));
                        while (true) {
                            try {
                                String readLine = bufferedReader2.readLine();
                                if (readLine != null) {
                                    stringBuffer.append(readLine);
                                } else {
                                    try {
                                        try {
                                            break;
                                        } catch (IOException e3) {
                                            e3.printStackTrace();
                                            bufferedReader2.close();
                                        }
                                    } catch (Throwable th2) {
                                        try {
                                            bufferedReader2.close();
                                        } catch (IOException e4) {
                                            e4.printStackTrace();
                                        }
                                        throw th2;
                                    }
                                }
                            } catch (FileNotFoundException e5) {
                                e = e5;
                                fileInputStream = fileInputStream2;
                                bufferedReader = bufferedReader2;
                                SDKLogHandler.m14807c(e, "Util", "readFile fileNotFound");
                                e.printStackTrace();
                                try {
                                    if (fileInputStream != null) {
                                        try {
                                            fileInputStream.close();
                                        } catch (IOException e6) {
                                            e6.printStackTrace();
                                            if (bufferedReader != null) {
                                                bufferedReader.close();
                                            }
                                            return stringBuffer.toString();
                                        }
                                    }
                                    if (bufferedReader != null) {
                                        bufferedReader.close();
                                    }
                                    return stringBuffer.toString();
                                } finally {
                                }
                            } catch (IOException e7) {
                                e2 = e7;
                                fileInputStream = fileInputStream2;
                                bufferedReader = bufferedReader2;
                                SDKLogHandler.m14807c(e2, "Util", "readFile io");
                                e2.printStackTrace();
                                if (fileInputStream != null) {
                                    try {
                                        try {
                                            fileInputStream.close();
                                        } catch (IOException e8) {
                                            e8.printStackTrace();
                                            if (bufferedReader != null) {
                                                bufferedReader.close();
                                            }
                                            return stringBuffer.toString();
                                        }
                                    } finally {
                                    }
                                }
                                if (bufferedReader != null) {
                                    bufferedReader.close();
                                }
                                return stringBuffer.toString();
                            } catch (Throwable th3) {
                                th = th3;
                                fileInputStream = fileInputStream2;
                                bufferedReader = bufferedReader2;
                                if (fileInputStream != null) {
                                    try {
                                        try {
                                            try {
                                                fileInputStream.close();
                                            } catch (IOException e9) {
                                                e9.printStackTrace();
                                                if (bufferedReader != null) {
                                                    bufferedReader.close();
                                                }
                                                throw th;
                                            }
                                        } catch (IOException e10) {
                                            e10.printStackTrace();
                                            throw th;
                                        }
                                    } finally {
                                        if (bufferedReader != null) {
                                            try {
                                                bufferedReader.close();
                                            } catch (IOException e11) {
                                                e11.printStackTrace();
                                            }
                                        }
                                    }
                                }
                                if (bufferedReader != null) {
                                    bufferedReader.close();
                                }
                                throw th;
                            }
                        }
                        fileInputStream2.close();
                        bufferedReader2.close();
                    } catch (FileNotFoundException e12) {
                        e = e12;
                        fileInputStream = fileInputStream2;
                        bufferedReader = null;
                    } catch (IOException e13) {
                        e2 = e13;
                        fileInputStream = fileInputStream2;
                        bufferedReader = null;
                    } catch (Throwable th4) {
                        th = th4;
                        bufferedReader = null;
                        fileInputStream = fileInputStream2;
                    }
                } catch (Throwable th5) {
                    th = th5;
                }
            } catch (FileNotFoundException e14) {
                e = e14;
                bufferedReader = null;
            } catch (IOException e15) {
                e2 = e15;
                bufferedReader = null;
            } catch (Throwable th6) {
                th = th6;
                bufferedReader = null;
            }
        } catch (IOException e16) {
            e16.printStackTrace();
        }
        return stringBuffer.toString();
    }

    /* renamed from: a */
    public static boolean m15421a(LatLng latLng, List<LatLng> list) {
        List<LatLng> list2 = list;
        double d = latLng.longitude;
        double d2 = latLng.latitude;
        double d3 = latLng.latitude;
        if (list.size() < 3) {
            return false;
        }
        if (!list2.get(0).equals(list2.get(list.size() - 1))) {
            list2.add(list2.get(0));
        }
        int i = 0;
        int i2 = 0;
        while (i < list.size() - 1) {
            double d4 = list2.get(i).longitude;
            double d5 = list2.get(i).latitude;
            int i3 = i + 1;
            double d6 = list2.get(i3).longitude;
            double d7 = list2.get(i3).latitude;
            if (m15393b(d, d2, d4, d5, d6, d7)) {
                return true;
            }
            if (Math.abs(d7 - d5) < 1.0E-9d) {
                d = d;
            } else if (m15393b(d4, d5, d, d2, 180.0d, d3)) {
                if (d5 > d7) {
                    i2++;
                    d = d;
                } else {
                    d = d;
                }
            } else if (!m15393b(d6, d7, d, d2, 180.0d, d3)) {
                d = d;
                if (m15446a(d4, d5, d6, d7, d, d2, 180.0d, d3)) {
                    i2++;
                }
            } else if (d7 > d5) {
                i2++;
                d = d;
            } else {
                d = d;
            }
            d3 = d3;
            d2 = d2;
            list2 = list;
            i = i3;
        }
        return i2 % 2 != 0;
    }

    /* renamed from: b */
    public static boolean m15393b(double d, double d2, double d3, double d4, double d5, double d6) {
        return Math.abs(m15447a(d, d2, d3, d4, d5, d6)) < 1.0E-9d && (d - d3) * (d - d5) <= 0.0d && (d2 - d4) * (d2 - d6) <= 0.0d;
    }

    /* renamed from: a */
    public static boolean m15424a(BaseHoleOptions baseHoleOptions, LatLng latLng) {
        if (baseHoleOptions instanceof CircleHoleOptions) {
            CircleHoleOptions circleHoleOptions = (CircleHoleOptions) baseHoleOptions;
            LatLng center = circleHoleOptions.getCenter();
            return center != null && ((double) AMapUtils.calculateLineDistance(center, latLng)) <= circleHoleOptions.getRadius();
        }
        List<LatLng> points = ((PolygonHoleOptions) baseHoleOptions).getPoints();
        if (points == null || points.size() == 0) {
            return false;
        }
        return m15421a(latLng, points);
    }

    /* renamed from: a */
    public static List<FPoint> m15398a(FPoint[] fPointArr, List<FPoint> list, boolean z) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(list);
        for (byte b = 0; b < 4; b = (byte) (b + 1)) {
            arrayList.clear();
            int size = arrayList2.size();
            int i = 0;
            while (true) {
                if (i >= (z ? size : size - 1)) {
                    break;
                }
                FPoint fPoint = (FPoint) arrayList2.get(i % size);
                int i2 = i + 1;
                FPoint fPoint2 = (FPoint) arrayList2.get(i2 % size);
                if (i == 0 && m15417a(fPoint, fPointArr[b], fPointArr[(b + 1) % fPointArr.length])) {
                    arrayList.add(fPoint);
                }
                int i3 = b + 1;
                if (m15417a(fPoint, fPointArr[b], fPointArr[i3 % fPointArr.length])) {
                    if (m15417a(fPoint2, fPointArr[b], fPointArr[i3 % fPointArr.length])) {
                        arrayList.add(fPoint2);
                    } else {
                        arrayList.add(m15416a(fPointArr[b], fPointArr[i3 % fPointArr.length], fPoint, fPoint2));
                    }
                } else if (m15417a(fPoint2, fPointArr[b], fPointArr[i3 % fPointArr.length])) {
                    arrayList.add(m15416a(fPointArr[b], fPointArr[i3 % fPointArr.length], fPoint, fPoint2));
                    arrayList.add(fPoint2);
                }
                i = i2;
            }
            arrayList2.clear();
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                arrayList2.add(arrayList.get(i4));
            }
        }
        return arrayList2;
    }

    /* renamed from: b */
    public static List<FPoint> m15381b(FPoint[] fPointArr, List<FPoint> list, boolean z) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(list);
        for (byte b = 0; b < 4; b = (byte) (b + 1)) {
            arrayList.clear();
            int size = arrayList2.size();
            int i = 0;
            while (true) {
                if (i >= (z ? size : size - 1)) {
                    break;
                }
                FPoint3 fPoint3 = (FPoint3) arrayList2.get(i % size);
                int i2 = i + 1;
                FPoint3 fPoint32 = (FPoint3) arrayList2.get(i2 % size);
                if (i == 0 && m15417a(fPoint3, fPointArr[b], fPointArr[(b + 1) % fPointArr.length])) {
                    arrayList.add(fPoint3);
                }
                int i3 = b + 1;
                if (m15417a(fPoint3, fPointArr[b], fPointArr[i3 % fPointArr.length])) {
                    if (m15417a(fPoint32, fPointArr[b], fPointArr[i3 % fPointArr.length])) {
                        arrayList.add(fPoint32);
                    } else {
                        arrayList.add(m15418a(fPointArr[b], fPointArr[i3 % fPointArr.length], fPoint3, fPoint32, fPoint32.colorIndex));
                    }
                } else if (m15417a(fPoint32, fPointArr[b], fPointArr[i3 % fPointArr.length])) {
                    arrayList.add(m15418a(fPointArr[b], fPointArr[i3 % fPointArr.length], fPoint3, fPoint32, fPoint3.colorIndex));
                    arrayList.add(fPoint32);
                }
                i = i2;
            }
            arrayList2.clear();
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                arrayList2.add(arrayList.get(i4));
            }
        }
        return arrayList2;
    }

    /* renamed from: a */
    public static FPoint[] m15425a(IAMapDelegate lmVar, boolean z) {
        int i;
        int i2;
        float skyHeight = lmVar.getSkyHeight();
        if (z) {
            i = 100;
            i2 = 10;
        } else {
            i = 0;
            i2 = 0;
        }
        FPoint obtain = FPoint.obtain();
        int i3 = -i;
        int i4 = (int) (skyHeight - i2);
        lmVar.mo13949a(i3, i4, (PointF) obtain);
        f9444a[0].set(obtain.x, obtain.y);
        FPoint obtain2 = FPoint.obtain();
        lmVar.mo13949a(lmVar.getMapWidth() + i, i4, (PointF) obtain2);
        f9444a[1].set(obtain2.x, obtain2.y);
        FPoint obtain3 = FPoint.obtain();
        lmVar.mo13949a(lmVar.getMapWidth() + i, lmVar.getMapHeight() + i, (PointF) obtain3);
        f9444a[2].set(obtain3.x, obtain3.y);
        FPoint obtain4 = FPoint.obtain();
        lmVar.mo13949a(i3, lmVar.getMapHeight() + i, (PointF) obtain4);
        f9444a[3].set(obtain4.x, obtain4.y);
        obtain.recycle();
        obtain2.recycle();
        obtain3.recycle();
        obtain4.recycle();
        return f9444a;
    }

    /* renamed from: a */
    private static FPoint3 m15418a(FPoint fPoint, FPoint fPoint2, FPoint3 fPoint3, FPoint3 fPoint32, int i) {
        FPoint3 fPoint33 = new FPoint3(0.0f, 0.0f, i);
        double d = ((fPoint2.y - fPoint.y) * (fPoint.x - fPoint3.x)) - ((fPoint2.x - fPoint.x) * (fPoint.y - fPoint3.y));
        double d2 = ((fPoint2.y - fPoint.y) * (fPoint32.x - fPoint3.x)) - ((fPoint2.x - fPoint.x) * (fPoint32.y - fPoint3.y));
        fPoint33.x = (float) (fPoint3.x + (((fPoint32.x - fPoint3.x) * d) / d2));
        fPoint33.y = (float) (fPoint3.y + (((fPoint32.y - fPoint3.y) * d) / d2));
        return fPoint33;
    }

    /* renamed from: a */
    private static FPoint m15416a(FPoint fPoint, FPoint fPoint2, FPoint fPoint3, FPoint fPoint4) {
        FPoint obtain = FPoint.obtain(0.0f, 0.0f);
        double d = ((fPoint2.y - fPoint.y) * (fPoint.x - fPoint3.x)) - ((fPoint2.x - fPoint.x) * (fPoint.y - fPoint3.y));
        double d2 = ((fPoint2.y - fPoint.y) * (fPoint4.x - fPoint3.x)) - ((fPoint2.x - fPoint.x) * (fPoint4.y - fPoint3.y));
        obtain.x = (float) (fPoint3.x + (((fPoint4.x - fPoint3.x) * d) / d2));
        obtain.y = (float) (fPoint3.y + (((fPoint4.y - fPoint3.y) * d) / d2));
        return obtain;
    }

    /* renamed from: a */
    public static boolean m15415a(FPoint fPoint, FPoint[] fPointArr) {
        if (fPointArr == null) {
            return false;
        }
        byte b = 0;
        while (b < fPointArr.length) {
            FPoint fPoint2 = fPointArr[b];
            int i = b + 1;
            if (!m15417a(fPoint, fPoint2, fPointArr[i % fPointArr.length])) {
                return false;
            }
            b = (byte) i;
        }
        return true;
    }

    /* renamed from: a */
    private static boolean m15417a(FPoint fPoint, FPoint fPoint2, FPoint fPoint3) {
        return ((double) (((fPoint3.x - fPoint2.x) * (fPoint.y - fPoint2.y)) - ((fPoint.x - fPoint2.x) * (fPoint3.y - fPoint2.y)))) >= 0.0d;
    }

    /* renamed from: a */
    public static List<IPoint> m15397a(IPoint[] iPointArr, List<IPoint> list, boolean z) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(list);
        for (byte b = 0; b < 4; b = (byte) (b + 1)) {
            arrayList.clear();
            int size = arrayList2.size();
            int i = 0;
            while (true) {
                if (i >= (z ? size : size - 1)) {
                    break;
                }
                IPoint iPoint = (IPoint) arrayList2.get(i % size);
                int i2 = i + 1;
                IPoint iPoint2 = (IPoint) arrayList2.get(i2 % size);
                if (i == 0 && m15414a(iPoint, iPointArr[b], iPointArr[(b + 1) % iPointArr.length])) {
                    arrayList.add(iPoint);
                }
                int i3 = b + 1;
                if (m15414a(iPoint, iPointArr[b], iPointArr[i3 % iPointArr.length])) {
                    if (m15414a(iPoint2, iPointArr[b], iPointArr[i3 % iPointArr.length])) {
                        arrayList.add(iPoint2);
                    } else {
                        arrayList.add(m15413a(iPointArr[b], iPointArr[i3 % iPointArr.length], iPoint, iPoint2));
                    }
                } else if (m15414a(iPoint2, iPointArr[b], iPointArr[i3 % iPointArr.length])) {
                    arrayList.add(m15413a(iPointArr[b], iPointArr[i3 % iPointArr.length], iPoint, iPoint2));
                    arrayList.add(iPoint2);
                }
                i = i2;
            }
            arrayList2.clear();
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                arrayList2.add(arrayList.get(i4));
            }
        }
        return arrayList2;
    }

    /* renamed from: a */
    private static IPoint m15413a(IPoint iPoint, IPoint iPoint2, IPoint iPoint3, IPoint iPoint4) {
        IPoint obtain = IPoint.obtain(0, 0);
        double d = ((iPoint2.y - iPoint.y) * (iPoint.x - iPoint3.x)) - ((iPoint2.x - iPoint.x) * (iPoint.y - iPoint3.y));
        double d2 = ((iPoint2.y - iPoint.y) * (iPoint4.x - iPoint3.x)) - ((iPoint2.x - iPoint.x) * (iPoint4.y - iPoint3.y));
        obtain.x = (int) (iPoint3.x + (((iPoint4.x - iPoint3.x) * d) / d2));
        obtain.y = (int) (iPoint3.y + (((iPoint4.y - iPoint3.y) * d) / d2));
        return obtain;
    }

    /* renamed from: a */
    public static boolean m15406a(List<IPoint> list, int i, int i2) {
        if (i2 < 3) {
            return false;
        }
        int i3 = i2 - 1;
        double d = 0.0d;
        int i4 = 0;
        while (i4 < i2) {
            IPoint iPoint = list.get(i3);
            IPoint iPoint2 = list.get(i4);
            d += ((iPoint.x / 1000000.0d) * (iPoint2.y / 1000000.0d)) - ((iPoint2.x / 1000000.0d) * (iPoint.y / 1000000.0d));
            i4++;
            i3 = i4;
        }
        return d < 0.0d;
    }

    /* renamed from: a */
    private static boolean m15414a(IPoint iPoint, IPoint iPoint2, IPoint iPoint3) {
        return m15437a(iPoint.x, iPoint.y, iPoint2, iPoint3);
    }

    /* renamed from: a */
    private static boolean m15437a(int i, int i2, IPoint iPoint, IPoint iPoint2) {
        return (((double) (iPoint2.x - iPoint.x)) * ((double) (i2 - iPoint.y))) - (((double) (i - iPoint.x)) * ((double) (iPoint2.y - iPoint.y))) >= 0.0d;
    }

    /* renamed from: a */
    public static Bitmap m15439a(int i, int i2, int i3, int i4) {
        int i5 = i3 * i4;
        try {
            int[] iArr = new int[i5];
            int[] iArr2 = new int[i5];
            IntBuffer wrap = IntBuffer.wrap(iArr);
            wrap.position(0);
            GLES20.glReadPixels(i, i2, i3, i4, 6408, 5121, wrap);
            for (int i6 = 0; i6 < i4; i6++) {
                for (int i7 = 0; i7 < i3; i7++) {
                    int i8 = iArr[(i6 * i3) + i7];
                    iArr2[(((i4 - i6) - 1) * i3) + i7] = (i8 & (-16711936)) | ((i8 << 16) & 16711680) | ((i8 >> 16) & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN);
                }
            }
            Bitmap createBitmap = Bitmap.createBitmap(i3, i4, Bitmap.Config.ARGB_8888);
            createBitmap.setPixels(iArr2, 0, i3, 0, 0, i3, i4);
            return createBitmap;
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "AMapDelegateImpGLSurfaceView", "SavePixels");
            th.printStackTrace();
            return null;
        }
    }

    /* renamed from: e */
    public static SDKInfo m15376e() {
        try {
            if (ConfigableConst.f10689e == null) {
                return new SDKInfo.C2108a("3dmap", "6.5.0", ConfigableConst.f10687c).m14898a(new String[]{"com.amap.api.maps", "com.amap.api.mapcore", "com.autonavi.amap.mapcore", "com.amap.api.3dmap.admic", "com.amap.api.trace", "com.amap.api.trace.core"}).m14899a("6.5.0").m14901a();
            }
            return ConfigableConst.f10689e;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: b */
    private static void m15386b(View view) {
        int i = 0;
        if (view instanceof ViewGroup) {
            while (true) {
                ViewGroup viewGroup = (ViewGroup) view;
                if (i < viewGroup.getChildCount()) {
                    m15386b(viewGroup.getChildAt(i));
                    i++;
                } else {
                    return;
                }
            }
        } else if (view instanceof TextView) {
            ((TextView) view).setHorizontallyScrolling(false);
        }
    }

    /* renamed from: a */
    public static Bitmap m15426a(View view) {
        try {
            m15386b(view);
            view.destroyDrawingCache();
            view.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
            Bitmap drawingCache = view.getDrawingCache();
            if (drawingCache != null) {
                return drawingCache.copy(Bitmap.Config.ARGB_8888, false);
            }
            return null;
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "Utils", "getBitmapFromView");
            th.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public static DPoint m15422a(LatLng latLng) {
        double sin = Math.sin(Math.toRadians(latLng.latitude));
        return DPoint.obtain(((latLng.longitude / 360.0d) + 0.5d) * 1.0d, (((Math.log((sin + 1.0d) / (1.0d - sin)) * 0.5d) / (-6.283185307179586d)) + 0.5d) * 1.0d);
    }

    /* renamed from: a */
    public static boolean m15428a(Rect rect, int i, int i2) {
        return rect.contains(i, i2);
    }

    /* renamed from: a */
    public static Pair<Float, IPoint> m15420a(AbstractCameraUpdateMessage abstractCameraUpdateMessage, GLMapState gLMapState, MapConfig mapConfig) {
        return m15410a(mapConfig, Math.max(abstractCameraUpdateMessage.paddingLeft, 1), Math.max(abstractCameraUpdateMessage.paddingRight, 1), Math.max(abstractCameraUpdateMessage.paddingTop, 1), Math.max(abstractCameraUpdateMessage.paddingBottom, 1), abstractCameraUpdateMessage.bounds, abstractCameraUpdateMessage.width, abstractCameraUpdateMessage.height);
    }

    /* renamed from: a */
    public static Pair<Float, IPoint> m15410a(MapConfig mapConfig, int i, int i2, int i3, int i4, LatLngBounds latLngBounds, int i5, int i6) {
        int i7;
        int i8;
        if (latLngBounds == null || latLngBounds.northeast == null || latLngBounds.southwest == null || mapConfig == null) {
            return null;
        }
        Point latLongToPixels = VirtualEarthProjection.latLongToPixels(latLngBounds.northeast.latitude, latLngBounds.northeast.longitude, 20);
        Point latLongToPixels2 = VirtualEarthProjection.latLongToPixels(latLngBounds.southwest.latitude, latLngBounds.southwest.longitude, 20);
        int i9 = latLongToPixels.x - latLongToPixels2.x;
        int i10 = latLongToPixels2.y - latLongToPixels.y;
        int i11 = i5 - (i + i2);
        int i12 = i6 - (i3 + i4);
        if (i9 < 0 && i10 < 0) {
            return null;
        }
        int i13 = i9 <= 0 ? 1 : i9;
        int i14 = i10 <= 0 ? 1 : i10;
        Pair<Float, Boolean> a = m15411a(mapConfig, latLongToPixels.x, latLongToPixels.y, latLongToPixels2.x, latLongToPixels2.y, i11 <= 0 ? 1 : i11, i12 <= 0 ? 1 : i12);
        float floatValue = ((Float) a.first).floatValue();
        boolean booleanValue = ((Boolean) a.second).booleanValue();
        float a2 = m15443a(mapConfig.getMapZoomScale(), floatValue, i13);
        float a3 = m15443a(mapConfig.getMapZoomScale(), floatValue, i14);
        if (floatValue >= mapConfig.maxZoomLevel) {
            i8 = (int) (latLongToPixels2.x + ((((i2 - i) + a2) * i13) / (a2 * 2.0f)));
            i7 = (int) (latLongToPixels.y + ((((i4 - i3) + a3) * i14) / (a3 * 2.0f)));
        } else if (booleanValue) {
            i8 = (int) (latLongToPixels2.x + ((((i5 / 2) - i) / a2) * i13));
            i7 = (int) (latLongToPixels.y + ((((i4 - i3) + a3) * i14) / (a3 * 2.0f)));
        } else {
            i8 = (int) (latLongToPixels2.x + ((((i2 - i) + a2) * i13) / (a2 * 2.0f)));
            i7 = (int) (latLongToPixels.y + ((((i6 / 2) - i3) / a3) * i14));
        }
        return new Pair<>(Float.valueOf(floatValue), IPoint.obtain((int) (i8 + m15442a(mapConfig.getMapZoomScale(), floatValue, mapConfig.getAnchorX() - (mapConfig.getMapWidth() >> 1))), (int) (i7 + m15442a(mapConfig.getMapZoomScale(), floatValue, mapConfig.getAnchorY() - (mapConfig.getMapHeight() >> 1)))));
    }

    /* renamed from: a */
    public static double m15445a(float f, double d, double d2) {
        return 20.0d - (Math.log(d2 / (d * f)) / Math.log(2.0d));
    }

    /* renamed from: a */
    private static float m15443a(float f, float f2, double d) {
        return (float) (d / (Math.pow(2.0d, 20.0f - f2) * f));
    }

    /* renamed from: a */
    private static float m15442a(float f, float f2, float f3) {
        return (float) (f3 * Math.pow(2.0d, 20.0f - f2) * f);
    }

    /* renamed from: a */
    public static Pair<Float, Boolean> m15411a(MapConfig mapConfig, int i, int i2, int i3, int i4, int i5, int i6) {
        float f;
        mapConfig.getSZ();
        boolean z = true;
        if (i == i3 && i2 == i4) {
            f = mapConfig.getMaxZoomLevel();
        } else {
            float a = (float) m15445a(mapConfig.getMapZoomScale(), i6, Math.abs(i4 - i2));
            float a2 = (float) m15445a(mapConfig.getMapZoomScale(), i5, Math.abs(i3 - i));
            float min = Math.min(a2, a);
            if (min != a2) {
                z = false;
            }
            f = Math.min(mapConfig.getMaxZoomLevel(), Math.max(mapConfig.getMinZoomLevel(), min));
        }
        return new Pair<>(Float.valueOf(f), Boolean.valueOf(z));
    }

    /* renamed from: b */
    public static float m15385b(MapConfig mapConfig, int i, int i2, int i3, int i4, int i5, int i6) {
        float sz = mapConfig.getSZ();
        if (i == i3 || i2 == i4) {
            return sz;
        }
        return Math.max((float) m15445a(mapConfig.getMapZoomScale(), i5, Math.abs(i3 - i)), (float) m15445a(mapConfig.getMapZoomScale(), i6, Math.abs(i4 - i2)));
    }

    /* renamed from: b */
    public static boolean m15391b(int i, int i2) {
        if (i > 0 && i2 > 0) {
            return true;
        }
        Log.w("3dmap", "the map must have a size");
        return false;
    }

    /* renamed from: a */
    public static synchronized int[] m15438a(int i, int i2, int i3, int i4, MapConfig mapConfig, GLMapState gLMapState, int i5, int i6) {
        int[] iArr;
        synchronized (C2044en.class) {
            int mapWidth = mapConfig.getMapWidth();
            int mapHeight = mapConfig.getMapHeight();
            int anchorX = mapConfig.getAnchorX();
            int anchorY = mapConfig.getAnchorY();
            iArr = new int[]{(int) Math.max(i3 + m15442a(mapConfig.getMapZoomScale(), gLMapState.getMapZoomer(), anchorX), Math.min(i5, i - m15442a(mapConfig.getMapZoomScale(), gLMapState.getMapZoomer(), mapWidth - anchorX))), (int) Math.max(i2 + m15442a(mapConfig.getMapZoomScale(), gLMapState.getMapZoomer(), anchorY), Math.min(i6, i4 - m15442a(mapConfig.getMapZoomScale(), gLMapState.getMapZoomer(), mapHeight - anchorY)))};
        }
        return iArr;
    }

    /* renamed from: a */
    public static void m15429a(Rect rect) {
        if (rect != null) {
            rect.set(Filter.MAX, Integer.MIN_VALUE, Integer.MIN_VALUE, Filter.MAX);
        }
    }

    /* renamed from: b */
    public static void m15387b(Rect rect, int i, int i2) {
        if (rect != null) {
            if (i < rect.left) {
                rect.left = i;
            }
            if (i > rect.right) {
                rect.right = i;
            }
            if (i2 > rect.top) {
                rect.top = i2;
            }
            if (i2 < rect.bottom) {
                rect.bottom = i2;
            }
        }
    }

    /* renamed from: a */
    public static byte[] m15401a(byte[] bArr, int[] iArr) {
        try {
            int i = 0;
            Bitmap decodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
            int i2 = 1;
            Bitmap copy = decodeByteArray.copy(decodeByteArray.getConfig(), true);
            decodeByteArray.getWidth();
            decodeByteArray.getHeight();
            int i3 = 6;
            int i4 = 6;
            while (i2 < 72) {
                for (int i5 = 8; i5 < 12; i5++) {
                    decodeByteArray.getPixel(i5, i2);
                    if (i2 < 4 * i4) {
                        copy.setPixel(i5, i2, iArr[i]);
                    } else {
                        i++;
                        i3--;
                        i4 += i3;
                    }
                }
                i2++;
                i = i;
                i3 = i3;
            }
            byte[] b = m15388b(copy);
            if (b == null) {
                b = bArr;
            }
            copy.recycle();
            decodeByteArray.recycle();
            return b;
        } catch (Throwable th) {
            th.printStackTrace();
            return bArr;
        }
    }

    /* renamed from: a */
    public static byte[] m15402a(byte[] bArr, int i) {
        try {
            Bitmap decodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
            Bitmap copy = decodeByteArray.copy(decodeByteArray.getConfig(), true);
            int width = decodeByteArray.getWidth();
            int height = decodeByteArray.getHeight();
            for (int i2 = 1; i2 < width; i2++) {
                for (int i3 = 1; i3 < height; i3++) {
                    copy.setPixel(i2, i3, i);
                }
            }
            byte[] b = m15388b(copy);
            if (b == null) {
                b = bArr;
            }
            copy.recycle();
            decodeByteArray.recycle();
            return b;
        } catch (Throwable th) {
            th.printStackTrace();
            return bArr;
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:9:0x001a
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:90)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    /* renamed from: b */
    private static byte[] m15388b(android.graphics.Bitmap r4) {
        /*
            r0 = 0
            java.io.ByteArrayOutputStream r1 = new java.io.ByteArrayOutputStream     // Catch: Throwable -> 0x0029
            r1.<init>()     // Catch: Throwable -> 0x0029
            android.graphics.Bitmap$CompressFormat r2 = android.graphics.Bitmap.CompressFormat.PNG     // Catch: Throwable -> 0x002a
            r3 = 100
            r4.compress(r2, r3, r1)     // Catch: Throwable -> 0x002a
            byte[] r4 = r1.toByteArray()     // Catch: Throwable -> 0x002a
            r1.close()     // Catch: Throwable -> 0x0015
            goto L_0x0019
        L_0x0015:
            r0 = move-exception
            r0.printStackTrace()
        L_0x0019:
            return r4
        L_0x001a:
            r4 = move-exception
            goto L_0x001e
        L_0x001c:
            r4 = move-exception
            r1 = r0
        L_0x001e:
            if (r1 == 0) goto L_0x0028
            r1.close()     // Catch: Throwable -> 0x0024
            goto L_0x0028
        L_0x0024:
            r0 = move-exception
            r0.printStackTrace()
        L_0x0028:
            throw r4
        L_0x0029:
            r1 = r0
        L_0x002a:
            if (r1 == 0) goto L_0x0034
            r1.close()     // Catch: Throwable -> 0x0030
            goto L_0x0034
        L_0x0030:
            r4 = move-exception
            r4.printStackTrace()
        L_0x0034:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.p213a.p214a.C2044en.m15388b(android.graphics.Bitmap):byte[]");
    }

    /* renamed from: a */
    public static boolean m15404a(List<BaseHoleOptions> list, PolygonHoleOptions polygonHoleOptions) {
        boolean z = false;
        for (int i = 0; i < list.size(); i++) {
            BaseHoleOptions baseHoleOptions = list.get(i);
            if (baseHoleOptions instanceof PolygonHoleOptions) {
                z = m15403a(((PolygonHoleOptions) baseHoleOptions).getPoints(), polygonHoleOptions.getPoints());
                if (z) {
                    return true;
                }
            } else if (baseHoleOptions instanceof CircleHoleOptions) {
                z = m15383b(polygonHoleOptions.getPoints(), (CircleHoleOptions) baseHoleOptions);
                if (z) {
                    return true;
                }
            } else {
                continue;
            }
        }
        return z;
    }

    /* renamed from: a */
    public static boolean m15405a(List<BaseHoleOptions> list, CircleHoleOptions circleHoleOptions) {
        boolean z = false;
        for (int i = 0; i < list.size(); i++) {
            BaseHoleOptions baseHoleOptions = list.get(i);
            if (baseHoleOptions instanceof PolygonHoleOptions) {
                z = m15383b(((PolygonHoleOptions) baseHoleOptions).getPoints(), circleHoleOptions);
                if (z) {
                    return true;
                }
            } else if ((baseHoleOptions instanceof CircleHoleOptions) && (z = m15423a(circleHoleOptions, (CircleHoleOptions) baseHoleOptions))) {
                return true;
            }
        }
        return z;
    }

    /* renamed from: a */
    public static boolean m15423a(CircleHoleOptions circleHoleOptions, CircleHoleOptions circleHoleOptions2) {
        try {
            return ((double) AMapUtils.calculateLineDistance(circleHoleOptions2.getCenter(), circleHoleOptions.getCenter())) < circleHoleOptions.getRadius() + circleHoleOptions2.getRadius();
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "Util", "isPolygon2CircleIntersect");
            th.printStackTrace();
            return false;
        }
    }

    /* renamed from: b */
    public static boolean m15383b(List<LatLng> list, CircleHoleOptions circleHoleOptions) {
        int i;
        try {
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < list.size(); i2++) {
                arrayList.add(list.get(i2));
            }
            arrayList.add(list.get(0));
            ArrayList arrayList2 = new ArrayList();
            int i3 = 0;
            while (i3 < arrayList.size() && (i = i3 + 1) < arrayList.size()) {
                if (circleHoleOptions.getRadius() < AMapUtils.calculateLineDistance(circleHoleOptions.getCenter(), (LatLng) arrayList.get(i3)) && circleHoleOptions.getRadius() < AMapUtils.calculateLineDistance(circleHoleOptions.getCenter(), (LatLng) arrayList.get(i))) {
                    arrayList2.clear();
                    arrayList2.add(arrayList.get(i3));
                    arrayList2.add(arrayList.get(i));
                    if (circleHoleOptions.getRadius() >= ((double) AMapUtils.calculateLineDistance(circleHoleOptions.getCenter(), (LatLng) SpatialRelationUtil.calShortestDistancePoint(arrayList2, circleHoleOptions.getCenter()).second))) {
                        return true;
                    }
                    i3 = i;
                }
                return true;
            }
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "Util", "isPolygon2CircleIntersect");
            th.printStackTrace();
        }
        return false;
    }

    /* renamed from: a */
    public static boolean m15403a(List<LatLng> list, List<LatLng> list2) {
        for (int i = 0; i < list2.size(); i++) {
            try {
                if (m15421a(list2.get(i), list)) {
                    return true;
                }
            } catch (Throwable th) {
                SDKLogHandler.m14807c(th, "Util", "isPolygon2PolygonIntersect");
                th.printStackTrace();
                return false;
            }
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            if (m15421a(list.get(i2), list2)) {
                return true;
            }
        }
        return m15382b(list, list2);
    }

    /* renamed from: b */
    private static boolean m15382b(List<LatLng> list, List<LatLng> list2) {
        int i;
        int i2;
        int i3 = 0;
        while (i3 < list.size() && (i = i3 + 1) < list.size()) {
            try {
                int i4 = 0;
                while (i4 < list2.size() && (i2 = i4 + 1) < list2.size()) {
                    boolean a = SegmentsIntersect.m15463a(list.get(i3), list.get(i), list2.get(i4), list2.get(i2));
                    if (a) {
                        return a;
                    }
                    i4 = i2;
                }
                i3 = i;
            } catch (Throwable th) {
                SDKLogHandler.m14807c(th, "Util", "isSegmentsIntersect");
                th.printStackTrace();
            }
        }
        return false;
    }

    /* renamed from: e */
    public static boolean m15375e(Context context) {
        File file = new File(m15389b(context));
        if (!file.exists()) {
            return true;
        }
        return FileUtil.deleteFile(file);
    }

    /* renamed from: a */
    public static float m15419a(DPoint dPoint, DPoint dPoint2) {
        if (dPoint == null || dPoint2 == null) {
            return 0.0f;
        }
        double d = dPoint.f12347x;
        double d2 = dPoint2.f12347x;
        return (float) ((Math.atan2(dPoint2.f12348y - dPoint.f12348y, d2 - d) / 3.141592653589793d) * 180.0d);
    }
}
