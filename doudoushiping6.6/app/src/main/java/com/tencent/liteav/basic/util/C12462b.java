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
import com.google.android.exoplayer2.trackselection.C6676a;
import com.google.android.exoplayer2.util.C6828n;
import com.tencent.avroom.TXCAVRoomConstants;
import com.tencent.liteav.basic.datareport.TXCDRApi;
import com.tencent.liteav.basic.p362d.AbstractC12414a;
import com.tencent.liteav.basic.p363e.C12416a;
import com.tencent.ugc.TXRecordCommon;
import com.tomatolive.library.utils.ConstantUtils;
import io.fabric.sdk.android.services.settings.C17720u;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.UUID;

/* renamed from: com.tencent.liteav.basic.util.b */
/* loaded from: classes5.dex */
public class C12462b {

    /* renamed from: b */
    private static float f42725b = 0.0f;

    /* renamed from: c */
    private static float f42726c = 0.0f;

    /* renamed from: d */
    private static float f42727d = 0.0f;

    /* renamed from: e */
    private static float f42728e = 0.0f;

    /* renamed from: f */
    private static float f42729f = 0.0f;

    /* renamed from: g */
    private static float f42730g = 0.0f;

    /* renamed from: h */
    private static boolean f42731h = true;

    /* renamed from: i */
    private static int[] f42732i = new int[2];

    /* renamed from: j */
    private static long f42733j = 0;

    /* renamed from: k */
    private static String f42734k = "";

    /* renamed from: a */
    public static long f42724a = 0;

    /* renamed from: l */
    private static int f42735l = 0;

    /* renamed from: m */
    private static long f42736m = 0;

    /* renamed from: n */
    private static final Object f42737n = new Object();

    /* renamed from: o */
    private static boolean f42738o = false;

    /* renamed from: p */
    private static int[] f42739p = {96000, 88200, C17720u.f56317ao, TXRecordCommon.AUDIO_SAMPLERATE_48000, TXRecordCommon.AUDIO_SAMPLERATE_44100, TXRecordCommon.AUDIO_SAMPLERATE_32000, 24000, 22050, TXRecordCommon.AUDIO_SAMPLERATE_16000, 12000, 11025, 8000, 7350};

    /* renamed from: h */
    private static long m29872h() {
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
        } catch (Exception e) {
            e.printStackTrace();
            return 0L;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x008a  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void m29871i() {
        /*
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 0
            r3 = 26
            if (r0 >= r3) goto L7e
            java.io.BufferedReader r0 = new java.io.BufferedReader     // Catch: java.lang.Exception -> L78
            java.io.InputStreamReader r3 = new java.io.InputStreamReader     // Catch: java.lang.Exception -> L78
            java.io.FileInputStream r4 = new java.io.FileInputStream     // Catch: java.lang.Exception -> L78
            java.lang.String r5 = "/proc/stat"
            r4.<init>(r5)     // Catch: java.lang.Exception -> L78
            r3.<init>(r4)     // Catch: java.lang.Exception -> L78
            r4 = 1000(0x3e8, float:1.401E-42)
            r0.<init>(r3, r4)     // Catch: java.lang.Exception -> L78
            java.lang.String r3 = r0.readLine()     // Catch: java.lang.Exception -> L78
            r0.close()     // Catch: java.lang.Exception -> L78
            java.lang.String r0 = " "
            java.lang.String[] r0 = r3.split(r0)     // Catch: java.lang.Exception -> L78
            if (r0 == 0) goto L7e
            int r3 = r0.length     // Catch: java.lang.Exception -> L78
            r4 = 9
            if (r3 < r4) goto L7e
            r3 = 2
            r3 = r0[r3]     // Catch: java.lang.Exception -> L78
            long r3 = java.lang.Long.parseLong(r3)     // Catch: java.lang.Exception -> L78
            r5 = 3
            r5 = r0[r5]     // Catch: java.lang.Exception -> L78
            long r5 = java.lang.Long.parseLong(r5)     // Catch: java.lang.Exception -> L78
            long r3 = r3 + r5
            r5 = 4
            r5 = r0[r5]     // Catch: java.lang.Exception -> L78
            long r5 = java.lang.Long.parseLong(r5)     // Catch: java.lang.Exception -> L78
            long r3 = r3 + r5
            r5 = 6
            r6 = r0[r5]     // Catch: java.lang.Exception -> L78
            long r6 = java.lang.Long.parseLong(r6)     // Catch: java.lang.Exception -> L78
            long r3 = r3 + r6
            r6 = 5
            r7 = r0[r6]     // Catch: java.lang.Exception -> L78
            long r7 = java.lang.Long.parseLong(r7)     // Catch: java.lang.Exception -> L78
            long r3 = r3 + r7
            r7 = 7
            r7 = r0[r7]     // Catch: java.lang.Exception -> L78
            long r7 = java.lang.Long.parseLong(r7)     // Catch: java.lang.Exception -> L78
            long r3 = r3 + r7
            r7 = 8
            r7 = r0[r7]     // Catch: java.lang.Exception -> L78
            long r7 = java.lang.Long.parseLong(r7)     // Catch: java.lang.Exception -> L78
            long r3 = r3 + r7
            r6 = r0[r6]     // Catch: java.lang.Exception -> L76
            long r6 = java.lang.Long.parseLong(r6)     // Catch: java.lang.Exception -> L76
            r0 = r0[r5]     // Catch: java.lang.Exception -> L76
            long r0 = java.lang.Long.parseLong(r0)     // Catch: java.lang.Exception -> L76
            long r6 = r6 + r0
            r1 = r6
            goto L7f
        L76:
            r0 = move-exception
            goto L7a
        L78:
            r0 = move-exception
            r3 = r1
        L7a:
            r0.printStackTrace()
            goto L7f
        L7e:
            r3 = r1
        L7f:
            boolean r0 = com.tencent.liteav.basic.util.C12462b.f42731h
            if (r0 == 0) goto L8a
            float r0 = (float) r3
            com.tencent.liteav.basic.util.C12462b.f42725b = r0
            float r0 = (float) r1
            com.tencent.liteav.basic.util.C12462b.f42729f = r0
            goto L90
        L8a:
            float r0 = (float) r3
            com.tencent.liteav.basic.util.C12462b.f42726c = r0
            float r0 = (float) r1
            com.tencent.liteav.basic.util.C12462b.f42730g = r0
        L90:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.liteav.basic.util.C12462b.m29871i():void");
    }

    /* renamed from: a */
    public static int[] m29896a() {
        float f;
        if (f42733j != 0 && TXCTimeUtil.getTimeTick() - f42733j < C6676a.f21793f) {
            return f42732i;
        }
        int[] iArr = new int[2];
        if (f42731h) {
            f42727d = (float) m29872h();
            m29871i();
            f42731h = false;
            iArr[0] = 0;
            iArr[1] = 0;
            return iArr;
        }
        f42728e = (float) m29872h();
        m29871i();
        float f2 = f42726c;
        float f3 = f42725b;
        float f4 = 0.0f;
        if (f2 != f3) {
            f4 = ((f42728e - f42727d) * 100.0f) / (f2 - f3);
            f = (((f2 - f3) - (f42730g - f42729f)) * 100.0f) / (f2 - f3);
        } else {
            f = 0.0f;
        }
        f42725b = f42726c;
        f42727d = f42728e;
        f42729f = f42730g;
        iArr[0] = (int) (f4 * 10.0f);
        iArr[1] = (int) (f * 10.0f);
        int[] iArr2 = f42732i;
        iArr2[0] = iArr[0];
        iArr2[1] = iArr[1];
        f42733j = TXCTimeUtil.getTimeTick();
        return iArr;
    }

    /* renamed from: b */
    public static int m29883b() {
        if (f42736m != 0 && TXCTimeUtil.getTimeTick() - f42736m < 10000) {
            return f42735l;
        }
        Debug.MemoryInfo memoryInfo = new Debug.MemoryInfo();
        Debug.getMemoryInfo(memoryInfo);
        int totalPss = memoryInfo.getTotalPss();
        f42736m = TXCTimeUtil.getTimeTick();
        f42735l = totalPss / 1024;
        return f42735l;
    }

    /* renamed from: a */
    public static String m29892a(Context context) {
        return TXCDRApi.getSimulateIDFA(context);
    }

    /* renamed from: b */
    public static String m29882b(Context context) {
        if (context != null) {
            try {
                return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).packageName;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return "";
    }

    /* renamed from: c */
    public static int m29878c(Context context) {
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

    /* renamed from: c */
    public static String m29879c() {
        return Build.MODEL;
    }

    /* renamed from: d */
    public static String m29877d() {
        return UUID.randomUUID().toString();
    }

    /* renamed from: d */
    public static String m29876d(Context context) {
        return TXCDRApi.getDevUUID(context, TXCDRApi.getSimulateIDFA(context));
    }

    /* renamed from: a */
    public static void m29885a(WeakReference<AbstractC12414a> weakReference, long j, int i, String str) {
        Bundle bundle = new Bundle();
        bundle.putLong(TXCAVRoomConstants.EVT_USERID, j);
        bundle.putInt(TXCAVRoomConstants.EVT_ID, i);
        bundle.putLong("EVT_TIME", TXCTimeUtil.getTimeTick());
        if (str != null) {
            bundle.putCharSequence("EVT_MSG", str);
        }
        m29888a(weakReference, i, bundle);
    }

    /* renamed from: a */
    public static void m29887a(WeakReference<AbstractC12414a> weakReference, int i, String str) {
        Bundle bundle = new Bundle();
        bundle.putInt(TXCAVRoomConstants.EVT_ID, i);
        bundle.putLong("EVT_TIME", TXCTimeUtil.getTimeTick());
        if (str != null) {
            bundle.putCharSequence("EVT_MSG", str);
        }
        m29888a(weakReference, i, bundle);
    }

    /* renamed from: a */
    public static void m29888a(WeakReference<AbstractC12414a> weakReference, int i, Bundle bundle) {
        AbstractC12414a aVar;
        if (weakReference != null && (aVar = weakReference.get()) != null) {
            aVar.onNotifyEvent(i, bundle);
        }
    }

    /* renamed from: a */
    public static void m29886a(WeakReference<AbstractC12414a> weakReference, long j, int i, Bundle bundle) {
        AbstractC12414a aVar;
        if (weakReference != null && (aVar = weakReference.get()) != null) {
            bundle.putLong(TXCAVRoomConstants.EVT_USERID, j);
            aVar.onNotifyEvent(i, bundle);
        }
    }

    /* renamed from: a */
    public static C12416a m29893a(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7 = i * i4;
        int i8 = i2 * i3;
        if (i7 >= i8) {
            i6 = i8 / i4;
            i5 = i2;
        } else {
            i5 = i7 / i3;
            i6 = i;
        }
        int i9 = 0;
        int i10 = i > i6 ? (i - i6) >> 1 : 0;
        if (i2 > i5) {
            i9 = (i2 - i5) >> 1;
        }
        return new C12416a(i10, i9, i6, i5);
    }

    /* renamed from: e */
    public static void m29875e() {
        synchronized (f42737n) {
            if (!f42738o) {
                m29891a("stlport_shared");
                m29891a("saturn");
                m29891a("txffmpeg");
                m29891a("liteavsdk");
                f42738o = true;
            }
        }
    }

    /* renamed from: a */
    public static void m29891a(String str) {
        try {
            System.loadLibrary(str);
        } catch (Error e) {
            Log.d("NativeLoad", "load library : " + e.toString());
            m29880b(f42734k, str);
        } catch (Exception e2) {
            Log.d("NativeLoad", "load library : " + e2.toString());
            m29880b(f42734k, str);
        }
    }

    /* renamed from: b */
    private static void m29880b(String str, String str2) {
        try {
            if (!TextUtils.isEmpty(str)) {
                System.load(str + "/lib" + str2 + ".so");
            }
        } catch (Error e) {
            Log.d("NativeLoad", "load library : " + e.toString());
        } catch (Exception e2) {
            Log.d("NativeLoad", "load library : " + e2.toString());
        }
    }

    /* renamed from: b */
    public static void m29881b(String str) {
        f42734k = str;
    }

    /* renamed from: f */
    public static String m29874f() {
        return f42734k;
    }

    /* renamed from: a */
    public static int m29895a(int i) {
        int i2 = 0;
        while (true) {
            int[] iArr = f42739p;
            if (i2 >= iArr.length || iArr[i2] == i) {
                break;
            }
            i2++;
        }
        if (i2 >= f42739p.length) {
            return -1;
        }
        return i2;
    }

    @TargetApi(16)
    /* renamed from: a */
    public static MediaFormat m29894a(int i, int i2, int i3) {
        int a = m29895a(i);
        ByteBuffer allocate = ByteBuffer.allocate(2);
        allocate.put(0, (byte) ((i3 << 3) | (a >> 1)));
        allocate.put(1, (byte) (((a & 1) << 7) | (i2 << 3)));
        MediaFormat createAudioFormat = MediaFormat.createAudioFormat(C6828n.f22589r, i, i2);
        createAudioFormat.setInteger("channel-count", i2);
        createAudioFormat.setInteger("sample-rate", i);
        createAudioFormat.setByteBuffer("csd-0", allocate);
        return createAudioFormat;
    }

    /* renamed from: a */
    public static boolean m29889a(String str, String str2) {
        Throwable th;
        MediaMetadataRetriever mediaMetadataRetriever;
        Exception e;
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
                } catch (Exception e2) {
                    e = e2;
                }
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                frameAtTime.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
                fileOutputStream.flush();
                try {
                    fileOutputStream.close();
                } catch (IOException e3) {
                    e3.printStackTrace();
                }
                mediaMetadataRetriever.release();
                return true;
            } catch (Exception e4) {
                e = e4;
                fileOutputStream2 = fileOutputStream;
                e.printStackTrace();
                if (fileOutputStream2 != null) {
                    try {
                        fileOutputStream2.close();
                    } catch (IOException e5) {
                        e5.printStackTrace();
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
                    } catch (IOException e6) {
                        e6.printStackTrace();
                    }
                }
                if (mediaMetadataRetriever != null) {
                    mediaMetadataRetriever.release();
                }
                throw th;
            }
        } catch (Exception e7) {
            e = e7;
            mediaMetadataRetriever = null;
        } catch (Throwable th4) {
            th = th4;
            mediaMetadataRetriever = null;
        }
    }

    /* renamed from: g */
    public static boolean m29873g() {
        return Build.MANUFACTURER.equalsIgnoreCase("HUAWEI") && Build.MODEL.equalsIgnoreCase("NEM-L22");
    }

    /* renamed from: a */
    private static void m29890a(String str, MediaFormat mediaFormat, byte[] bArr, int i, int i2) {
        int i3 = i2 - i;
        ByteBuffer allocate = ByteBuffer.allocate(i3);
        allocate.put(bArr, i, i3);
        allocate.position(0);
        mediaFormat.setByteBuffer(str, allocate);
    }

    @TargetApi(16)
    /* renamed from: a */
    public static MediaFormat m29884a(byte[] bArr, int i, int i2) {
        MediaFormat createVideoFormat = MediaFormat.createVideoFormat("video/avc", i, i2);
        int i3 = 0;
        int i4 = 0;
        boolean z = false;
        boolean z2 = false;
        int i5 = 0;
        while (true) {
            int i6 = i3 + 3;
            if (i6 < bArr.length) {
                int i7 = (bArr[i3] == 0 && bArr[i3 + 1] == 0 && bArr[i3 + 2] == 1) ? 3 : 0;
                if (bArr[i3] == 0 && bArr[i3 + 1] == 0 && bArr[i3 + 2] == 0 && bArr[i6] == 1) {
                    i7 = 4;
                }
                if (i7 > 0) {
                    if (i4 == 0) {
                        i3 += i7;
                        i4 = i7;
                    } else {
                        int i8 = bArr[i4] & 31;
                        if (i8 == 7) {
                            m29890a("csd-0", createVideoFormat, bArr, i4, i3);
                            z = true;
                        } else if (i8 == 8) {
                            m29890a("csd-1", createVideoFormat, bArr, i4, i3);
                            z2 = true;
                        }
                        i4 = i3 + i7;
                        if (z && z2) {
                            return createVideoFormat;
                        }
                        i5 = i3;
                        i3 = i4;
                    }
                }
                i3++;
            } else {
                int i9 = bArr[i4] & 31;
                if (z && i9 == 8) {
                    m29890a("csd-1", createVideoFormat, bArr, i4, i5);
                    return createVideoFormat;
                } else if (!z2 || i9 != 7) {
                    return null;
                } else {
                    m29890a("csd-0", createVideoFormat, bArr, i4, i5);
                    return createVideoFormat;
                }
            }
        }
    }
}
