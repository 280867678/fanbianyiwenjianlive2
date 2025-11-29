package com.autonavi.amap.mapcore;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import com.amap.api.p213a.p214a.AMapCoreException;
import com.amap.api.p213a.p214a.DynamicSoUtil;
import com.amap.api.p213a.p214a.SDKLogHandler;
import com.amap.api.p213a.p214a.SoLoader;
import com.amap.api.p213a.p214a.ThreadPool;
import com.amap.api.p213a.p214a.ThreadTask;
import com.autonavi.p231ae.gmap.GLMapEngine;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.CRC32;
import java.util.zip.CheckedInputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

@SuppressLint({"NewApi"})
/* loaded from: classes.dex */
public class AeUtil {
    private static final int BUFFER = 1024;
    public static final String CONFIGNAME = "GNaviConfig.xml";
    public static final boolean IS_AE = true;
    public static final String RESZIPNAME = "res.zip";
    public static final String ROOTPATH = "/amap/";
    public static final String ROOT_DATA_PATH_NAME = "data_v6";
    public static final String ROOT_DATA_PATH_OLD_NAME = "data";
    public static final String SO_FILENAME = "AMapSDK_MAP_v6_5_0";
    public static final String SO_FILENAME_NAVI = "AMapSDK_NAVI_v6_3_0";

    /* loaded from: classes.dex */
    public static class UnZipFileBrake {
        public boolean mIsAborted = false;
    }

    /* loaded from: classes.dex */
    public interface ZipCompressProgressListener {
        void onFinishProgress(long j);
    }

    public static void loadLib(Context context) {
        try {
            SoLoader.m14614a().m14610a(context, DynamicSoUtil.m15564a(), SO_FILENAME);
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "AeUtil", "loadLib");
        }
    }

    public static GLMapEngine.InitParam initResource(final Context context) {
        final String mapBaseStorage = FileUtil.getMapBaseStorage(context);
        String str = mapBaseStorage + ROOT_DATA_PATH_NAME + "/";
        File file = new File(mapBaseStorage);
        if (!file.exists()) {
            file.mkdir();
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            try {
                ThreadPool.m14318a(1).m14316a(new ThreadTask() { // from class: com.autonavi.amap.mapcore.AeUtil.1
                    @Override // com.amap.api.p213a.p214a.ThreadTask
                    public void runTask() {
                        AeUtil.loadEngineRes(mapBaseStorage, context);
                    }
                });
            } catch (AMapCoreException e) {
                e.printStackTrace();
            }
        } else {
            loadEngineRes(mapBaseStorage, context);
        }
        GLMapEngine.InitParam initParam = new GLMapEngine.InitParam();
        File file2 = new File(mapBaseStorage, CONFIGNAME);
        if (!file2.exists() || !file2.isFile() || file2.length() <= 0) {
            readAssetsFileAndSave("ae/GNaviConfig.xml", mapBaseStorage + CONFIGNAME, context);
        }
        initParam.mRootPath = mapBaseStorage;
        initParam.mConfigPath = mapBaseStorage + CONFIGNAME;
        initParam.mOfflineDataPath = str + "/map/";
        initParam.mP3dCrossPath = str;
        return initParam;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x004b -> B:30:0x005a). Please submit an issue!!! */
    public static void loadEngineRes(String str, Context context) {
        File file = new File(str, "res");
        if (!file.exists() || !file.isDirectory()) {
            file.mkdirs();
        }
        if (!checkEngineRes(file)) {
            InputStream inputStream = null;
            inputStream = null;
            inputStream = null;
            try {
                try {
                    try {
                        inputStream = context.getAssets().open("ae/res.zip");
                        decompress(inputStream, file.getAbsolutePath());
                        inputStream = inputStream;
                        if (inputStream != null) {
                            inputStream.close();
                            inputStream = inputStream;
                        }
                    } catch (IOException e) {
                        e.printStackTrace();
                        inputStream = e;
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                    if (inputStream != null) {
                        inputStream.close();
                        inputStream = inputStream;
                    }
                } catch (OutOfMemoryError e3) {
                    e3.printStackTrace();
                    if (inputStream != null) {
                        inputStream.close();
                        inputStream = inputStream;
                    }
                }
            } catch (Throwable th) {
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException e4) {
                        e4.printStackTrace();
                    }
                }
                throw th;
            }
        }
    }

    private static boolean checkEngineRes(File file) {
        File[] listFiles = file.listFiles();
        return listFiles != null && listFiles.length >= 2;
    }

    public static void decompress(InputStream inputStream, String str) throws Exception {
        decompress(inputStream, str, 0L, null);
    }

    private static void decompress(InputStream inputStream, String str, long j, ZipCompressProgressListener zipCompressProgressListener) throws Exception {
        CheckedInputStream checkedInputStream = new CheckedInputStream(inputStream, new CRC32());
        ZipInputStream zipInputStream = new ZipInputStream(checkedInputStream);
        decompress(null, new File(str), zipInputStream, j, zipCompressProgressListener, null);
        zipInputStream.close();
        checkedInputStream.close();
    }

    private static void decompress(File file, File file2, ZipInputStream zipInputStream, long j, ZipCompressProgressListener zipCompressProgressListener, UnZipFileBrake unZipFileBrake) throws Exception {
        boolean z = false;
        int i = 0;
        while (true) {
            ZipEntry nextEntry = zipInputStream.getNextEntry();
            if (nextEntry == null) {
                break;
            } else if (unZipFileBrake == null || !unZipFileBrake.mIsAborted) {
                String name = nextEntry.getName();
                if (TextUtils.isEmpty(name) || name.contains("../")) {
                    break;
                }
                File file3 = new File(file2.getPath() + File.separator + name);
                fileProber(file3);
                if (nextEntry.isDirectory()) {
                    file3.mkdirs();
                } else {
                    i += decompressFile(file3, zipInputStream, i, j, zipCompressProgressListener, unZipFileBrake);
                }
                zipInputStream.closeEntry();
            } else {
                zipInputStream.closeEntry();
                return;
            }
        }
        z = true;
        if (z && file != null) {
            try {
                file.delete();
            } catch (Exception unused) {
            }
        }
    }

    private static void fileProber(File file) {
        File parentFile = file.getParentFile();
        if (!parentFile.exists()) {
            fileProber(parentFile);
            parentFile.mkdir();
        }
    }

    private static int decompressFile(File file, ZipInputStream zipInputStream, long j, long j2, ZipCompressProgressListener zipCompressProgressListener, UnZipFileBrake unZipFileBrake) throws Exception {
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file));
        byte[] bArr = new byte[1024];
        int i = 0;
        while (true) {
            int read = zipInputStream.read(bArr, 0, 1024);
            if (read == -1) {
                bufferedOutputStream.close();
                return i;
            } else if (unZipFileBrake == null || !unZipFileBrake.mIsAborted) {
                bufferedOutputStream.write(bArr, 0, read);
                i += read;
                if (j2 > 0 && zipCompressProgressListener != null) {
                    long j3 = ((i + j) * 100) / j2;
                    if (unZipFileBrake == null || !unZipFileBrake.mIsAborted) {
                        zipCompressProgressListener.onFinishProgress(j3);
                    }
                }
            } else {
                bufferedOutputStream.close();
                return i;
            }
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:21:0x0043
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:90)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    public static void readAssetsFileAndSave(java.lang.String r4, java.lang.String r5, android.content.Context r6) {
        /*
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            if (r0 == 0) goto L_0x0007
            return
        L_0x0007:
            r0 = 0
            android.content.res.AssetManager r6 = r6.getAssets()     // Catch: Throwable -> 0x0056
            java.io.InputStream r4 = r6.open(r4)     // Catch: Throwable -> 0x0056
            java.io.File r6 = new java.io.File     // Catch: Throwable -> 0x004e
            r6.<init>(r5)     // Catch: Throwable -> 0x004e
            boolean r5 = r6.exists()     // Catch: Throwable -> 0x004e
            if (r5 == 0) goto L_0x001e
            r6.delete()     // Catch: Throwable -> 0x004e
        L_0x001e:
            r6.createNewFile()     // Catch: Throwable -> 0x004e
            java.io.FileOutputStream r5 = new java.io.FileOutputStream     // Catch: Throwable -> 0x004e
            r5.<init>(r6)     // Catch: Throwable -> 0x004e
            r6 = 1024(0x400, float:1.435E-42)
            byte[] r0 = new byte[r6]     // Catch: Throwable -> 0x0047
        L_0x002a:
            r1 = 0
            int r2 = r4.read(r0, r1, r6)     // Catch: Throwable -> 0x0047
            if (r2 <= 0) goto L_0x0035
            r5.write(r0, r1, r2)     // Catch: Throwable -> 0x0047
            goto L_0x002a
        L_0x0035:
            if (r4 == 0) goto L_0x003f
            r4.close()     // Catch: IOException -> 0x003b
            goto L_0x003f
        L_0x003b:
            r4 = move-exception
            r4.printStackTrace()
        L_0x003f:
            r5.close()     // Catch: IOException -> 0x006b
            goto L_0x006f
        L_0x0043:
            r6 = move-exception
            r0 = r5
            r5 = r6
            goto L_0x0074
        L_0x0047:
            r6 = move-exception
            r0 = r4
            r4 = r5
            r5 = r6
            goto L_0x0058
        L_0x004c:
            r5 = move-exception
            goto L_0x0074
        L_0x004e:
            r5 = move-exception
            r3 = r0
            r0 = r4
            r4 = r3
            goto L_0x0058
        L_0x0053:
            r5 = move-exception
            r4 = r0
            goto L_0x0074
        L_0x0056:
            r5 = move-exception
            r4 = r0
        L_0x0058:
            r5.printStackTrace()     // Catch: all -> 0x0070
            if (r0 == 0) goto L_0x0065
            r0.close()     // Catch: IOException -> 0x0061
            goto L_0x0065
        L_0x0061:
            r5 = move-exception
            r5.printStackTrace()
        L_0x0065:
            if (r4 == 0) goto L_0x006f
            r4.close()     // Catch: IOException -> 0x006b
            goto L_0x006f
        L_0x006b:
            r4 = move-exception
            r4.printStackTrace()
        L_0x006f:
            return
        L_0x0070:
            r5 = move-exception
            r3 = r0
            r0 = r4
            r4 = r3
        L_0x0074:
            if (r4 == 0) goto L_0x007e
            r4.close()     // Catch: IOException -> 0x007a
            goto L_0x007e
        L_0x007a:
            r4 = move-exception
            r4.printStackTrace()
        L_0x007e:
            if (r0 == 0) goto L_0x0088
            r0.close()     // Catch: IOException -> 0x0084
            goto L_0x0088
        L_0x0084:
            r4 = move-exception
            r4.printStackTrace()
        L_0x0088:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.autonavi.amap.mapcore.AeUtil.readAssetsFileAndSave(java.lang.String, java.lang.String, android.content.Context):void");
    }
}
