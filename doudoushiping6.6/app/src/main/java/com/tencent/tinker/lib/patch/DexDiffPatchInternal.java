package com.tencent.tinker.lib.patch;

import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import com.tencent.tinker.commons.dexpatcher.DexPatchApplier;
import com.tencent.tinker.commons.util.IOHelper;
import com.tencent.tinker.lib.tinker.Tinker;
import com.tencent.tinker.lib.util.TinkerLog;
import com.tencent.tinker.loader.TinkerDexOptimizer;
import com.tencent.tinker.loader.TinkerRuntimeException;
import com.tencent.tinker.loader.shareutil.ShareConstants;
import com.tencent.tinker.loader.shareutil.ShareDexDiffPatchInfo;
import com.tencent.tinker.loader.shareutil.ShareElfFile;
import com.tencent.tinker.loader.shareutil.SharePatchFileUtil;
import com.tencent.tinker.loader.shareutil.ShareSecurityCheck;
import com.tencent.tinker.loader.shareutil.ShareTinkerInternals;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Vector;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipInputStream;
import java.util.zip.ZipOutputStream;

/* loaded from: classes3.dex */
public class DexDiffPatchInternal extends BasePatchInternal {
    protected static final int MAX_WAIT_COUNT = 120;
    protected static final String TAG = "Tinker.DexDiffPatchInternal";
    protected static final int WAIT_ASYN_OAT_TIME = 10000;
    private static ArrayList<File> optFiles = new ArrayList<>();
    private static ArrayList<ShareDexDiffPatchInfo> patchList = new ArrayList<>();
    private static HashMap<ShareDexDiffPatchInfo, File> classNDexInfo = new HashMap<>();
    private static boolean isVmArt = ShareTinkerInternals.isVmArt();

    /* JADX INFO: Access modifiers changed from: protected */
    public static boolean tryRecoverDexFiles(Tinker tinker, ShareSecurityCheck shareSecurityCheck, Context context, String str, File file) {
        if (!tinker.isEnabledForDex()) {
            TinkerLog.m26424w(TAG, "patch recover, dex is not enabled", new Object[0]);
            return true;
        }
        String str2 = shareSecurityCheck.getMetaContentMap().get(ShareConstants.DEX_META_FILE);
        if (str2 == null) {
            TinkerLog.m26424w(TAG, "patch recover, dex is not contained", new Object[0]);
            return true;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean patchDexExtractViaDexDiff = patchDexExtractViaDexDiff(context, str, str2, file);
        TinkerLog.m26426i(TAG, "recover dex result:%b, cost:%d", Boolean.valueOf(patchDexExtractViaDexDiff), Long.valueOf(SystemClock.elapsedRealtime() - elapsedRealtime));
        return patchDexExtractViaDexDiff;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static boolean waitAndCheckDexOptFile(File file, Tinker tinker) {
        if (optFiles.isEmpty()) {
            return true;
        }
        int size = patchList.size() * 30;
        if (size > 120) {
            size = 120;
        }
        TinkerLog.m26426i(TAG, "raw dex count: %d, dex opt dex count: %d, final wait times: %d", Integer.valueOf(patchList.size()), Integer.valueOf(optFiles.size()), Integer.valueOf(size));
        int i = 0;
        while (i < size) {
            i++;
            if (!checkAllDexOptFile(optFiles, i)) {
                try {
                    Thread.sleep(10000L);
                } catch (InterruptedException e) {
                    TinkerLog.m26427e(TAG, "thread sleep InterruptedException e:" + e, new Object[0]);
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        Iterator<File> it2 = optFiles.iterator();
        while (it2.hasNext()) {
            File next = it2.next();
            TinkerLog.m26426i(TAG, "check dex optimizer file exist: %s, size %d", next.getPath(), Long.valueOf(next.length()));
            if (!SharePatchFileUtil.isLegalFile(next) && !SharePatchFileUtil.shouldAcceptEvenIfIllegal(next)) {
                TinkerLog.m26427e(TAG, "final parallel dex optimizer file %s is not exist, return false", next.getName());
                arrayList.add(next);
            }
        }
        if (!arrayList.isEmpty()) {
            tinker.getPatchReporter().onPatchDexOptFail(file, arrayList, new TinkerRuntimeException(ShareConstants.CHECK_DEX_OAT_EXIST_FAIL));
            return false;
        }
        if (Build.VERSION.SDK_INT >= 21) {
            Iterator<File> it3 = optFiles.iterator();
            ShareElfFile shareElfFile = null;
            Throwable th = shareElfFile;
            while (it3.hasNext()) {
                File next2 = it3.next();
                if (!SharePatchFileUtil.shouldAcceptEvenIfIllegal(next2)) {
                    TinkerLog.m26426i(TAG, "check dex optimizer file format: %s, size %d", next2.getName(), Long.valueOf(next2.length()));
                    try {
                        if (ShareElfFile.getFileTypeByMagic(next2) == 1) {
                            try {
                                shareElfFile = new ShareElfFile(next2);
                            } catch (Throwable th2) {
                                th = th2;
                                try {
                                    TinkerLog.m26427e(TAG, "final parallel dex optimizer file %s is not elf format, return false", next2.getName());
                                    arrayList.add(next2);
                                } finally {
                                    IOHelper.closeQuietly(shareElfFile);
                                }
                            }
                        } else {
                            continue;
                        }
                    } catch (IOException unused) {
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                tinker.getPatchReporter().onPatchDexOptFail(file, arrayList, th == null ? new TinkerRuntimeException(ShareConstants.CHECK_DEX_OAT_FORMAT_FAIL) : new TinkerRuntimeException(ShareConstants.CHECK_DEX_OAT_FORMAT_FAIL, th));
                return false;
            }
        }
        return true;
    }

    private static boolean patchDexExtractViaDexDiff(Context context, String str, String str2, File file) {
        String str3 = str + "/" + ShareConstants.DEX_PATH + "/";
        if (!extractDexDiffInternals(context, str3, str2, file, 3)) {
            TinkerLog.m26424w(TAG, "patch recover, extractDiffInternals fail", new Object[0]);
            return false;
        }
        File[] listFiles = new File(str3).listFiles();
        ArrayList arrayList = new ArrayList();
        if (listFiles != null) {
            for (File file2 : listFiles) {
                String name = file2.getName();
                if (file2.isFile() && (name.endsWith(ShareConstants.DEX_SUFFIX) || name.endsWith(ShareConstants.JAR_SUFFIX) || name.endsWith(".apk"))) {
                    arrayList.add(file2);
                }
            }
        }
        TinkerLog.m26426i(TAG, "legal files to do dexopt: " + arrayList, new Object[0]);
        return dexOptimizeDexFiles(context, arrayList, str + "/odex/", file);
    }

    private static boolean checkClassNDexFiles(String str) {
        boolean z = false;
        if (!patchList.isEmpty() && isVmArt) {
            Iterator<ShareDexDiffPatchInfo> it2 = patchList.iterator();
            ShareDexDiffPatchInfo shareDexDiffPatchInfo = null;
            File file = null;
            while (it2.hasNext()) {
                ShareDexDiffPatchInfo next = it2.next();
                File file2 = new File(str + next.realName);
                if (ShareConstants.CLASS_N_PATTERN.matcher(file2.getName()).matches()) {
                    classNDexInfo.put(next, file2);
                }
                if (next.rawName.startsWith(ShareConstants.TEST_DEX_NAME)) {
                    shareDexDiffPatchInfo = next;
                    file = file2;
                }
            }
            if (shareDexDiffPatchInfo != null) {
                HashMap<ShareDexDiffPatchInfo, File> hashMap = classNDexInfo;
                hashMap.put(ShareTinkerInternals.changeTestDexToClassN(shareDexDiffPatchInfo, hashMap.size() + 1), file);
            }
            File file3 = new File(str, ShareConstants.CLASS_N_APK_NAME);
            if (file3.exists()) {
                Iterator<ShareDexDiffPatchInfo> it3 = classNDexInfo.keySet().iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        z = true;
                        break;
                    }
                    ShareDexDiffPatchInfo next2 = it3.next();
                    if (!SharePatchFileUtil.verifyDexFileMd5(file3, next2.rawName, next2.destMd5InArt)) {
                        TinkerLog.m26427e(TAG, "verify dex file md5 error, entry name; %s, file len: %d", next2.rawName, Long.valueOf(file3.length()));
                        break;
                    }
                }
                if (!z) {
                    SharePatchFileUtil.safeDeleteFile(file3);
                }
            }
            if (z) {
                for (File file4 : classNDexInfo.values()) {
                    SharePatchFileUtil.safeDeleteFile(file4);
                }
            }
        }
        return z;
    }

    private static ZipEntry makeStoredZipEntry(ZipEntry zipEntry, String str) {
        ZipEntry zipEntry2 = new ZipEntry(str);
        zipEntry2.setMethod(0);
        zipEntry2.setCompressedSize(zipEntry.getSize());
        zipEntry2.setSize(zipEntry.getSize());
        zipEntry2.setCrc(zipEntry.getCrc());
        return zipEntry2;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0159  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static boolean mergeClassNDexFiles(android.content.Context r14, java.io.File r15, java.lang.String r16) {
        /*
            Method dump skipped, instructions count: 420
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.tinker.lib.patch.DexDiffPatchInternal.mergeClassNDexFiles(android.content.Context, java.io.File, java.lang.String):boolean");
    }

    private static boolean dexOptimizeDexFiles(Context context, List<File> list, String str, File file) {
        Tinker with = Tinker.with(context);
        optFiles.clear();
        if (list != null) {
            File file2 = new File(str);
            if (file2.exists() || file2.mkdirs()) {
                for (File file3 : list) {
                    optFiles.add(new File(SharePatchFileUtil.optimizedPathFor(file3, file2)));
                }
                TinkerLog.m26426i(TAG, "patch recover, try to optimize dex file count:%d, optimizeDexDirectory:%s", Integer.valueOf(list.size()), str);
                final Vector vector = new Vector();
                final Throwable[] thArr = new Throwable[1];
                TinkerDexOptimizer.optimizeAll(context, list, file2, new TinkerDexOptimizer.ResultCallback() { // from class: com.tencent.tinker.lib.patch.DexDiffPatchInternal.1
                    long startTime;

                    @Override // com.tencent.tinker.loader.TinkerDexOptimizer.ResultCallback
                    public void onStart(File file4, File file5) {
                        this.startTime = System.currentTimeMillis();
                        TinkerLog.m26426i(DexDiffPatchInternal.TAG, "start to parallel optimize dex %s, size: %d", file4.getPath(), Long.valueOf(file4.length()));
                    }

                    @Override // com.tencent.tinker.loader.TinkerDexOptimizer.ResultCallback
                    public void onSuccess(File file4, File file5, File file6) {
                        TinkerLog.m26426i(DexDiffPatchInternal.TAG, "success to parallel optimize dex %s, opt file:%s, opt file size: %d, use time %d", file4.getPath(), file6.getPath(), Long.valueOf(file6.length()), Long.valueOf(System.currentTimeMillis() - this.startTime));
                    }

                    @Override // com.tencent.tinker.loader.TinkerDexOptimizer.ResultCallback
                    public void onFailed(File file4, File file5, Throwable th) {
                        TinkerLog.m26426i(DexDiffPatchInternal.TAG, "fail to parallel optimize dex %s use time %d", file4.getPath(), Long.valueOf(System.currentTimeMillis() - this.startTime));
                        vector.add(file4);
                        thArr[0] = th;
                    }
                });
                if (!vector.isEmpty()) {
                    with.getPatchReporter().onPatchDexOptFail(file, vector, thArr[0]);
                    return false;
                }
            } else {
                TinkerLog.m26424w(TAG, "patch recover, make optimizeDexDirectoryFile fail", new Object[0]);
                return false;
            }
        }
        return true;
    }

    private static boolean checkAllDexOptFile(ArrayList<File> arrayList, int i) {
        Iterator<File> it2 = arrayList.iterator();
        while (it2.hasNext()) {
            File next = it2.next();
            if (!SharePatchFileUtil.isLegalFile(next) && !SharePatchFileUtil.shouldAcceptEvenIfIllegal(next)) {
                TinkerLog.m26427e(TAG, "parallel dex optimizer file %s is not exist, just wait %d times", next.getName(), Integer.valueOf(i));
                return false;
            }
        }
        return true;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:94:0x036b
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:92)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    private static boolean extractDexDiffInternals(android.content.Context r25, java.lang.String r26, java.lang.String r27, java.io.File r28, int r29) {
        /*
            Method dump skipped, instructions count: 947
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.tinker.lib.patch.DexDiffPatchInternal.extractDexDiffInternals(android.content.Context, java.lang.String, java.lang.String, java.io.File, int):boolean");
    }

    private static boolean extractDexToJar(ZipFile zipFile, ZipEntry zipEntry, File file, String str) throws IOException {
        Throwable th;
        ZipOutputStream zipOutputStream;
        int i = 0;
        boolean z = false;
        while (i < 2 && !z) {
            i++;
            TinkerLog.m26426i(TAG, "try Extracting " + file.getPath(), new Object[0]);
            BufferedInputStream bufferedInputStream = null;
            try {
                zipOutputStream = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(file)));
                try {
                    BufferedInputStream bufferedInputStream2 = new BufferedInputStream(zipFile.getInputStream(zipEntry));
                    try {
                        byte[] bArr = new byte[16384];
                        zipOutputStream.putNextEntry(new ZipEntry("classes.dex"));
                        for (int read = bufferedInputStream2.read(bArr); read != -1; read = bufferedInputStream2.read(bArr)) {
                            zipOutputStream.write(bArr, 0, read);
                        }
                        zipOutputStream.closeEntry();
                        IOHelper.closeQuietly(bufferedInputStream2);
                        IOHelper.closeQuietly(zipOutputStream);
                        z = SharePatchFileUtil.verifyDexFileMd5(file, str);
                        TinkerLog.m26426i(TAG, "isExtractionSuccessful: %b", Boolean.valueOf(z));
                        if (!z && (!file.delete() || file.exists())) {
                            TinkerLog.m26427e(TAG, "Failed to delete corrupted dex " + file.getPath(), new Object[0]);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        bufferedInputStream = bufferedInputStream2;
                        IOHelper.closeQuietly(bufferedInputStream);
                        IOHelper.closeQuietly(zipOutputStream);
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Throwable th4) {
                th = th4;
                zipOutputStream = null;
            }
        }
        return z;
    }

    private static boolean extractDexFile(ZipFile zipFile, ZipEntry zipEntry, File file, ShareDexDiffPatchInfo shareDexDiffPatchInfo) throws IOException {
        String str = isVmArt ? shareDexDiffPatchInfo.destMd5InArt : shareDexDiffPatchInfo.destMd5InDvm;
        String str2 = shareDexDiffPatchInfo.rawName;
        boolean z = shareDexDiffPatchInfo.isJarMode;
        if (!SharePatchFileUtil.isRawDexFile(str2) || !z) {
            return extract(zipFile, zipEntry, file, str, true);
        }
        return extractDexToJar(zipFile, zipEntry, file, str);
    }

    private static void patchDexFile(ZipFile zipFile, ZipFile zipFile2, ZipEntry zipEntry, ZipEntry zipEntry2, ShareDexDiffPatchInfo shareDexDiffPatchInfo, File file) throws IOException {
        Throwable th;
        BufferedInputStream bufferedInputStream;
        BufferedInputStream bufferedInputStream2;
        ZipOutputStream zipOutputStream;
        Throwable th2;
        Throwable th3;
        ZipInputStream zipInputStream;
        ZipEntry nextEntry;
        try {
            bufferedInputStream2 = new BufferedInputStream(zipFile.getInputStream(zipEntry));
            if (zipEntry2 != null) {
                try {
                    bufferedInputStream = new BufferedInputStream(zipFile2.getInputStream(zipEntry2));
                } catch (Throwable th4) {
                    th = th4;
                    bufferedInputStream = null;
                    IOHelper.closeQuietly(bufferedInputStream2);
                    IOHelper.closeQuietly(bufferedInputStream);
                    throw th;
                }
            } else {
                bufferedInputStream = null;
            }
            try {
                boolean isRawDexFile = SharePatchFileUtil.isRawDexFile(shareDexDiffPatchInfo.rawName);
                try {
                    try {
                        if (isRawDexFile && !shareDexDiffPatchInfo.isJarMode) {
                            new DexPatchApplier(bufferedInputStream2, bufferedInputStream).executeAndSaveTo(file);
                            IOHelper.closeQuietly(bufferedInputStream2);
                            IOHelper.closeQuietly(bufferedInputStream);
                            return;
                        }
                        zipOutputStream.putNextEntry(new ZipEntry("classes.dex"));
                        if (!isRawDexFile) {
                            try {
                                zipInputStream = new ZipInputStream(bufferedInputStream2);
                                do {
                                    try {
                                        nextEntry = zipInputStream.getNextEntry();
                                        if (nextEntry == null) {
                                            break;
                                        }
                                    } catch (Throwable th5) {
                                        th3 = th5;
                                        IOHelper.closeQuietly(zipInputStream);
                                        throw th3;
                                    }
                                } while (!"classes.dex".equals(nextEntry.getName()));
                                if (nextEntry != null) {
                                    new DexPatchApplier(zipInputStream, bufferedInputStream).executeAndSaveTo(zipOutputStream);
                                    IOHelper.closeQuietly(zipInputStream);
                                } else {
                                    throw new TinkerRuntimeException("can't recognize zip dex format file:" + file.getAbsolutePath());
                                }
                            } catch (Throwable th6) {
                                th3 = th6;
                                zipInputStream = null;
                            }
                        } else {
                            new DexPatchApplier(bufferedInputStream2, bufferedInputStream).executeAndSaveTo(zipOutputStream);
                        }
                        zipOutputStream.closeEntry();
                        IOHelper.closeQuietly(zipOutputStream);
                        IOHelper.closeQuietly(bufferedInputStream2);
                        IOHelper.closeQuietly(bufferedInputStream);
                        return;
                    } catch (Throwable th7) {
                        th2 = th7;
                        IOHelper.closeQuietly(zipOutputStream);
                        throw th2;
                    }
                    zipOutputStream = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(file)));
                } catch (Throwable th8) {
                    th2 = th8;
                    zipOutputStream = null;
                }
            } catch (Throwable th9) {
                th = th9;
                IOHelper.closeQuietly(bufferedInputStream2);
                IOHelper.closeQuietly(bufferedInputStream);
                throw th;
            }
        } catch (Throwable th10) {
            th = th10;
            bufferedInputStream = null;
            bufferedInputStream2 = null;
        }
    }
}
