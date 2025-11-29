package com.tencent.liteav.basic.util;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.media.MediaFormat;
import android.media.MediaMetadataRetriever;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.Debug;
import android.os.Process;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Log;
import com.iceteck.silicompressorr.videocompression.MediaController;
import com.tencent.avroom.TXCAVRoomConstants;
import com.tencent.liteav.basic.d.a;
import com.tencent.liteav.basic.datareport.TXCDRApi;
import com.tencent.ugc.TXRecordCommon;
import com.tomatolive.library.utils.ConstantUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.UUID;

/* compiled from: TXCSystemUtil.java */
/* loaded from: classes3.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public static long f860a = 0;

    /* renamed from: b  reason: collision with root package name */
    private static float f861b = 0.0f;
    private static float c = 0.0f;
    private static float d = 0.0f;
    private static float e = 0.0f;
    private static float f = 0.0f;
    private static float g = 0.0f;
    private static boolean h = true;
    private static long j = 0;
    private static String k = "";
    private static int l;
    private static long m;
    private static boolean o;
    private static int[] i = new int[2];
    private static final Object n = new Object();
    private static int[] p = {96000, 88200, 64000, TXRecordCommon.AUDIO_SAMPLERATE_48000, TXRecordCommon.AUDIO_SAMPLERATE_44100, TXRecordCommon.AUDIO_SAMPLERATE_32000, 24000, 22050, TXRecordCommon.AUDIO_SAMPLERATE_16000, 12000, 11025, 8000, 7350};

    private static long h() {
        try {
            int myPid = Process.myPid();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream("/proc/" + myPid + "/stat")), 1000);
            String readLine = bufferedReader.readLine();
            bufferedReader.close();
            String[] split = readLine.split(ConstantUtils.PLACEHOLDER_STR_ONE);
            if (split == null || TextUtils.isEmpty(split[13])) {
                return 0L;
            }
            return Long.parseLong(split[13]) + Long.parseLong(split[14]) + Long.parseLong(split[15]) + Long.parseLong(split[16]);
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0L;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void i() {
        long j2;
        Exception e2;
        String[] split;
        long j3 = 0;
        if (Build.VERSION.SDK_INT < 26) {
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream("/proc/stat")), 1000);
                String readLine = bufferedReader.readLine();
                bufferedReader.close();
                split = readLine.split(ConstantUtils.PLACEHOLDER_STR_ONE);
            } catch (Exception e3) {
                e2 = e3;
                j2 = 0;
            }
            if (split != null && split.length >= 9) {
                j2 = Long.parseLong(split[2]) + Long.parseLong(split[3]) + Long.parseLong(split[4]) + Long.parseLong(split[6]) + Long.parseLong(split[5]) + Long.parseLong(split[7]) + Long.parseLong(split[8]);
                try {
                    j3 = Long.parseLong(split[5]) + Long.parseLong(split[6]);
                } catch (Exception e4) {
                    e2 = e4;
                    e2.printStackTrace();
                    if (h) {
                    }
                }
                if (h) {
                    f861b = (float) j2;
                    f = (float) j3;
                    return;
                }
                c = (float) j2;
                g = (float) j3;
                return;
            }
        }
        j2 = 0;
        if (h) {
        }
    }

    public static int[] a() {
        float f2;
        if (j != 0 && TXCTimeUtil.getTimeTick() - j < 2000) {
            return i;
        }
        int[] iArr = new int[2];
        if (h) {
            d = (float) h();
            i();
            h = false;
            iArr[0] = 0;
            iArr[1] = 0;
            return iArr;
        }
        e = (float) h();
        i();
        float f3 = c;
        float f4 = f861b;
        float f5 = 0.0f;
        if (f3 != f4) {
            f5 = ((e - d) * 100.0f) / (f3 - f4);
            f2 = (((f3 - f4) - (g - f)) * 100.0f) / (f3 - f4);
        } else {
            f2 = 0.0f;
        }
        f861b = c;
        d = e;
        f = g;
        iArr[0] = (int) (f5 * 10.0f);
        iArr[1] = (int) (f2 * 10.0f);
        int[] iArr2 = i;
        iArr2[0] = iArr[0];
        iArr2[1] = iArr[1];
        j = TXCTimeUtil.getTimeTick();
        return iArr;
    }

    public static int b() {
        if (m != 0 && TXCTimeUtil.getTimeTick() - m < 10000) {
            return l;
        }
        Debug.MemoryInfo memoryInfo = new Debug.MemoryInfo();
        Debug.getMemoryInfo(memoryInfo);
        int totalPss = memoryInfo.getTotalPss();
        m = TXCTimeUtil.getTimeTick();
        l = totalPss / 1024;
        return l;
    }

    public static String a(Context context) {
        return TXCDRApi.getSimulateIDFA(context);
    }

    public static String b(Context context) {
        if (context != null) {
            try {
                return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).packageName;
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return "";
    }

    public static int c(Context context) {
        if (context == null) {
            return 255;
        }
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
            return 255;
        }
        if (activeNetworkInfo.getType() == 9) {
            return 5;
        }
        if (activeNetworkInfo.getType() == 1) {
            return 1;
        }
        if (activeNetworkInfo.getType() != 0) {
            return 255;
        }
        switch (telephonyManager.getNetworkType()) {
            case 1:
            case 2:
            case 4:
            case 7:
            case 11:
                return 4;
            case 3:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 12:
            case 14:
            case 15:
                return 3;
            case 13:
            default:
                return 2;
        }
    }

    public static String c() {
        return Build.MODEL;
    }

    public static String d() {
        return UUID.randomUUID().toString();
    }

    public static String d(Context context) {
        return TXCDRApi.getDevUUID(context, TXCDRApi.getSimulateIDFA(context));
    }

    public static void a(WeakReference<a> weakReference, long j2, int i2, String str) {
        Bundle bundle = new Bundle();
        bundle.putLong(TXCAVRoomConstants.EVT_USERID, j2);
        bundle.putInt(TXCAVRoomConstants.EVT_ID, i2);
        bundle.putLong("EVT_TIME", TXCTimeUtil.getTimeTick());
        if (str != null) {
            bundle.putCharSequence("EVT_MSG", str);
        }
        a(weakReference, i2, bundle);
    }

    public static void a(WeakReference<a> weakReference, int i2, String str) {
        Bundle bundle = new Bundle();
        bundle.putInt(TXCAVRoomConstants.EVT_ID, i2);
        bundle.putLong("EVT_TIME", TXCTimeUtil.getTimeTick());
        if (str != null) {
            bundle.putCharSequence("EVT_MSG", str);
        }
        a(weakReference, i2, bundle);
    }

    public static void a(WeakReference<a> weakReference, int i2, Bundle bundle) {
        a aVar;
        if (weakReference != null && (aVar = weakReference.get()) != null) {
            aVar.onNotifyEvent(i2, bundle);
        }
    }

    public static void a(WeakReference<a> weakReference, long j2, int i2, Bundle bundle) {
        a aVar;
        if (weakReference != null && (aVar = weakReference.get()) != null) {
            bundle.putLong(TXCAVRoomConstants.EVT_USERID, j2);
            aVar.onNotifyEvent(i2, bundle);
        }
    }

    public static com.tencent.liteav.basic.e.a a(int i2, int i3, int i4, int i5) {
        int i6;
        int i7;
        int i8 = i2 * i5;
        int i9 = i3 * i4;
        if (i8 >= i9) {
            i7 = i9 / i5;
            i6 = i3;
        } else {
            i6 = i8 / i4;
            i7 = i2;
        }
        int i10 = 0;
        int i11 = i2 > i7 ? (i2 - i7) >> 1 : 0;
        if (i3 > i6) {
            i10 = (i3 - i6) >> 1;
        }
        return new com.tencent.liteav.basic.e.a(i11, i10, i7, i6);
    }

    public static void e() {
        synchronized (n) {
            if (!o) {
                a("stlport_shared");
                a("saturn");
                a("txffmpeg");
                a("liteavsdk");
                o = true;
            }
        }
    }

    public static void a(String str) {
        try {
            System.loadLibrary(str);
        } catch (Error e2) {
            Log.d("NativeLoad", "load library : " + e2.toString());
            b(k, str);
        } catch (Exception e3) {
            Log.d("NativeLoad", "load library : " + e3.toString());
            b(k, str);
        }
    }

    private static void b(String str, String str2) {
        try {
            if (!TextUtils.isEmpty(str)) {
                System.load(str + "/lib" + str2 + ".so");
            }
        } catch (Error e2) {
            Log.d("NativeLoad", "load library : " + e2.toString());
        } catch (Exception e3) {
            Log.d("NativeLoad", "load library : " + e3.toString());
        }
    }

    public static void b(String str) {
        k = str;
    }

    public static String f() {
        return k;
    }

    public static int a(int i2) {
        int i3 = 0;
        while (true) {
            int[] iArr = p;
            if (i3 >= iArr.length || iArr[i3] == i2) {
                break;
            }
            i3++;
        }
        if (i3 >= p.length) {
            return -1;
        }
        return i3;
    }

    @TargetApi(16)
    public static MediaFormat a(int i2, int i3, int i4) {
        int a2 = a(i2);
        ByteBuffer allocate = ByteBuffer.allocate(2);
        allocate.put(0, (byte) ((i4 << 3) | (a2 >> 1)));
        allocate.put(1, (byte) (((a2 & 1) << 7) | (i3 << 3)));
        MediaFormat createAudioFormat = MediaFormat.createAudioFormat("audio/mp4a-latm", i2, i3);
        createAudioFormat.setInteger("channel-count", i3);
        createAudioFormat.setInteger("sample-rate", i2);
        createAudioFormat.setByteBuffer("csd-0", allocate);
        return createAudioFormat;
    }

    public static boolean a(String str, String str2) {
        Throwable th;
        MediaMetadataRetriever mediaMetadataRetriever;
        Exception e2;
        Bitmap frameAtTime;
        FileOutputStream fileOutputStream;
        if (str == null || str2 == null) {
            return false;
        }
        FileOutputStream fileOutputStream2 = null;
        try {
            if (!new File(str).exists()) {
                return false;
            }
            mediaMetadataRetriever = new MediaMetadataRetriever();
            try {
                try {
                    mediaMetadataRetriever.setDataSource(str);
                    frameAtTime = mediaMetadataRetriever.getFrameAtTime();
                    File file = new File(str2);
                    if (file.exists()) {
                        file.delete();
                    }
                    fileOutputStream = new FileOutputStream(file);
                } catch (Exception e3) {
                    e2 = e3;
                }
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                frameAtTime.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
                fileOutputStream.flush();
                try {
                    fileOutputStream.close();
                } catch (IOException e4) {
                    e4.printStackTrace();
                }
                mediaMetadataRetriever.release();
                return true;
            } catch (Exception e5) {
                e2 = e5;
                fileOutputStream2 = fileOutputStream;
                e2.printStackTrace();
                if (fileOutputStream2 != null) {
                    try {
                        fileOutputStream2.close();
                    } catch (IOException e6) {
                        e6.printStackTrace();
                    }
                }
                if (mediaMetadataRetriever != null) {
                    mediaMetadataRetriever.release();
                }
                return false;
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream2 = fileOutputStream;
                if (fileOutputStream2 != null) {
                    try {
                        fileOutputStream2.close();
                    } catch (IOException e7) {
                        e7.printStackTrace();
                    }
                }
                if (mediaMetadataRetriever != null) {
                    mediaMetadataRetriever.release();
                }
                throw th;
            }
        } catch (Exception e8) {
            e2 = e8;
            mediaMetadataRetriever = null;
        } catch (Throwable th4) {
            th = th4;
            mediaMetadataRetriever = null;
        }
    }

    public static boolean g() {
        return Build.MANUFACTURER.equalsIgnoreCase("HUAWEI") && Build.MODEL.equalsIgnoreCase("NEM-L22");
    }

    private static void a(String str, MediaFormat mediaFormat, byte[] bArr, int i2, int i3) {
        int i4 = i3 - i2;
        ByteBuffer allocate = ByteBuffer.allocate(i4);
        allocate.put(bArr, i2, i4);
        allocate.position(0);
        mediaFormat.setByteBuffer(str, allocate);
    }

    @TargetApi(16)
    public static MediaFormat a(byte[] bArr, int i2, int i3) {
        MediaFormat createVideoFormat = MediaFormat.createVideoFormat(MediaController.MIME_TYPE, i2, i3);
        int i4 = 0;
        int i5 = 0;
        boolean z = false;
        boolean z2 = false;
        int i6 = 0;
        while (true) {
            int i7 = i4 + 3;
            if (i7 < bArr.length) {
                int i8 = (bArr[i4] == 0 && bArr[i4 + 1] == 0 && bArr[i4 + 2] == 1) ? 3 : 0;
                if (bArr[i4] == 0 && bArr[i4 + 1] == 0 && bArr[i4 + 2] == 0 && bArr[i7] == 1) {
                    i8 = 4;
                }
                if (i8 > 0) {
                    if (i5 == 0) {
                        i4 += i8;
                        i5 = i8;
                    } else {
                        int i9 = bArr[i5] & 31;
                        if (i9 == 7) {
                            a("csd-0", createVideoFormat, bArr, i5, i4);
                            z = true;
                        } else if (i9 == 8) {
                            a("csd-1", createVideoFormat, bArr, i5, i4);
                            z2 = true;
                        }
                        i5 = i4 + i8;
                        if (z && z2) {
                            return createVideoFormat;
                        }
                        i6 = i4;
                        i4 = i5;
                    }
                }
                i4++;
            } else {
                int i10 = bArr[i5] & 31;
                if (z && i10 == 8) {
                    a("csd-1", createVideoFormat, bArr, i5, i6);
                    return createVideoFormat;
                } else if (!z2 || i10 != 7) {
                    return null;
                } else {
                    a("csd-0", createVideoFormat, bArr, i5, i6);
                    return createVideoFormat;
                }
            }
        }
    }
}
