package com.tencent.tinker.lib.patch;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.SystemClock;
import com.tencent.tinker.commons.util.IOHelper;
import com.tencent.tinker.lib.tinker.Tinker;
import com.tencent.tinker.lib.util.TinkerLog;
import com.tencent.tinker.loader.TinkerRuntimeException;
import com.tencent.tinker.loader.shareutil.ShareConstants;
import com.tencent.tinker.loader.shareutil.SharePatchFileUtil;
import com.tencent.tinker.loader.shareutil.ShareResPatchInfo;
import com.tencent.tinker.loader.shareutil.ShareSecurityCheck;
import com.tencent.tinker.loader.shareutil.ShareTinkerInternals;
import com.tencent.tinker.ziputils.ziputil.TinkerZipEntry;
import com.tencent.tinker.ziputils.ziputil.TinkerZipFile;
import com.tencent.tinker.ziputils.ziputil.TinkerZipOutputStream;
import com.tencent.tinker.ziputils.ziputil.TinkerZipUtil;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.util.Enumeration;
import java.util.Iterator;

/* loaded from: classes3.dex */
public class ResDiffPatchInternal extends BasePatchInternal {
    protected static final String TAG = "Tinker.ResDiffPatchInternal";

    /* JADX INFO: Access modifiers changed from: protected */
    public static boolean tryRecoverResourceFiles(Tinker tinker, ShareSecurityCheck shareSecurityCheck, Context context, String str, File file) {
        if (!tinker.isEnabledForResource()) {
            TinkerLog.m26424w(TAG, "patch recover, resource is not enabled", new Object[0]);
            return true;
        }
        String str2 = shareSecurityCheck.getMetaContentMap().get(ShareConstants.RES_META_FILE);
        if (str2 == null || str2.length() == 0) {
            TinkerLog.m26424w(TAG, "patch recover, resource is not contained", new Object[0]);
            return true;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean patchResourceExtractViaResourceDiff = patchResourceExtractViaResourceDiff(context, str, str2, file);
        TinkerLog.m26426i(TAG, "recover resource result:%b, cost:%d", Boolean.valueOf(patchResourceExtractViaResourceDiff), Long.valueOf(SystemClock.elapsedRealtime() - elapsedRealtime));
        return patchResourceExtractViaResourceDiff;
    }

    private static boolean patchResourceExtractViaResourceDiff(Context context, String str, String str2, File file) {
        if (extractResourceDiffInternals(context, str + "/" + ShareConstants.RES_PATH + "/", str2, file, 6)) {
            return true;
        }
        TinkerLog.m26424w(TAG, "patch recover, extractDiffInternals fail", new Object[0]);
        return false;
    }

    private static boolean extractResourceDiffInternals(Context context, String str, String str2, File file, int i) {
        TinkerZipFile tinkerZipFile;
        TinkerZipFile tinkerZipFile2;
        TinkerZipOutputStream tinkerZipOutputStream;
        Throwable th;
        File file2 = file;
        int i2 = i;
        ShareResPatchInfo shareResPatchInfo = new ShareResPatchInfo();
        ShareResPatchInfo.parseAllResPatchInfo(str2, shareResPatchInfo);
        TinkerLog.m26426i(TAG, "res dir: %s, meta: %s", str, shareResPatchInfo.toString());
        Tinker with = Tinker.with(context);
        if (!SharePatchFileUtil.checkIfMd5Valid(shareResPatchInfo.resArscMd5)) {
            TinkerLog.m26424w(TAG, "resource meta file md5 mismatch, type:%s, md5: %s", ShareTinkerInternals.getTypeString(i), shareResPatchInfo.resArscMd5);
            with.getPatchReporter().onPatchPackageCheckFail(file2, BasePatchInternal.getMetaCorruptedCode(i));
            return false;
        }
        File file3 = new File(str);
        File file4 = new File(file3, "res_temp");
        File file5 = new File(file3, ShareConstants.RES_NAME);
        if (!file5.exists()) {
            file5.getParentFile().mkdirs();
        } else if (SharePatchFileUtil.checkResourceArscMd5(file5, shareResPatchInfo.resArscMd5)) {
            TinkerLog.m26424w(TAG, "resource file %s is already exist, and md5 match, just return true", file5.getPath());
            return true;
        } else {
            TinkerLog.m26424w(TAG, "have a mismatch corrupted resource " + file5.getPath(), new Object[0]);
            file5.delete();
        }
        try {
            ApplicationInfo applicationInfo = context.getApplicationInfo();
            if (applicationInfo == null) {
                TinkerLog.m26424w(TAG, "applicationInfo == null!!!!", new Object[0]);
                return false;
            }
            String str3 = applicationInfo.sourceDir;
            if (!checkAndExtractResourceLargeFile(context, str3, file3, file4, file, shareResPatchInfo, i)) {
                return false;
            }
            try {
                tinkerZipOutputStream = new TinkerZipOutputStream(new BufferedOutputStream(new FileOutputStream(file5)));
            } catch (Throwable th2) {
                th = th2;
                tinkerZipOutputStream = null;
                tinkerZipFile2 = null;
            }
            try {
                tinkerZipFile2 = new TinkerZipFile(str3);
                try {
                    tinkerZipFile = new TinkerZipFile(file2);
                    try {
                        Enumeration<? extends TinkerZipEntry> entries = tinkerZipFile2.entries();
                        int i3 = 0;
                        while (entries.hasMoreElements()) {
                            TinkerZipEntry nextElement = entries.nextElement();
                            if (nextElement != null) {
                                String name = nextElement.getName();
                                if (!name.contains("../") && ShareResPatchInfo.checkFileInPattern(shareResPatchInfo.patterns, name) && !shareResPatchInfo.deleteRes.contains(name) && !shareResPatchInfo.modRes.contains(name) && !shareResPatchInfo.largeModRes.contains(name) && !name.equals(ShareConstants.RES_MANIFEST)) {
                                    TinkerZipUtil.extractTinkerEntry(tinkerZipFile2, nextElement, tinkerZipOutputStream);
                                    i3++;
                                }
                            } else {
                                throw new TinkerRuntimeException("zipEntry is null when get from oldApk");
                            }
                        }
                        TinkerZipEntry entry = tinkerZipFile2.getEntry(ShareConstants.RES_MANIFEST);
                        if (entry == null) {
                            TinkerLog.m26424w(TAG, "manifest patch entry is null. path:AndroidManifest.xml", new Object[0]);
                            with.getPatchReporter().onPatchTypeExtractFail(file2, file5, ShareConstants.RES_MANIFEST, i2);
                            IOHelper.closeQuietly(tinkerZipOutputStream);
                            IOHelper.closeQuietly(tinkerZipFile2);
                            IOHelper.closeQuietly(tinkerZipFile);
                            SharePatchFileUtil.deleteDir(file4);
                            return false;
                        }
                        TinkerZipUtil.extractTinkerEntry(tinkerZipFile2, entry, tinkerZipOutputStream);
                        int i4 = i3 + 1;
                        Iterator<String> it2 = shareResPatchInfo.largeModRes.iterator();
                        while (it2.hasNext()) {
                            try {
                                String next = it2.next();
                                TinkerZipEntry entry2 = tinkerZipFile2.getEntry(next);
                                if (entry2 == null) {
                                    TinkerLog.m26424w(TAG, "large patch entry is null. path:" + next, new Object[0]);
                                    with.getPatchReporter().onPatchTypeExtractFail(file2, file5, next, i2);
                                    IOHelper.closeQuietly(tinkerZipOutputStream);
                                    IOHelper.closeQuietly(tinkerZipFile2);
                                    IOHelper.closeQuietly(tinkerZipFile);
                                    SharePatchFileUtil.deleteDir(file4);
                                    return false;
                                }
                                ShareResPatchInfo.LargeModeInfo largeModeInfo = shareResPatchInfo.largeModMap.get(next);
                                TinkerZipUtil.extractLargeModifyFile(entry2, largeModeInfo.file, largeModeInfo.crc, tinkerZipOutputStream);
                                i4++;
                                file2 = file;
                                i2 = i;
                            } catch (Throwable th3) {
                                th = th3;
                                IOHelper.closeQuietly(tinkerZipOutputStream);
                                IOHelper.closeQuietly(tinkerZipFile2);
                                IOHelper.closeQuietly(tinkerZipFile);
                                SharePatchFileUtil.deleteDir(file4);
                                throw th;
                            }
                        }
                        Iterator<String> it3 = shareResPatchInfo.addRes.iterator();
                        while (it3.hasNext()) {
                            String next2 = it3.next();
                            TinkerZipEntry entry3 = tinkerZipFile.getEntry(next2);
                            if (entry3 == null) {
                                TinkerLog.m26424w(TAG, "add patch entry is null. path:" + next2, new Object[0]);
                                with.getPatchReporter().onPatchTypeExtractFail(file, file5, next2, i);
                                IOHelper.closeQuietly(tinkerZipOutputStream);
                                IOHelper.closeQuietly(tinkerZipFile2);
                                IOHelper.closeQuietly(tinkerZipFile);
                                SharePatchFileUtil.deleteDir(file4);
                                return false;
                            }
                            if (shareResPatchInfo.storeRes.containsKey(next2)) {
                                TinkerZipUtil.extractLargeModifyFile(entry3, shareResPatchInfo.storeRes.get(next2), entry3.getCrc(), tinkerZipOutputStream);
                            } else {
                                TinkerZipUtil.extractTinkerEntry(tinkerZipFile, entry3, tinkerZipOutputStream);
                            }
                            i4++;
                        }
                        Iterator<String> it4 = shareResPatchInfo.modRes.iterator();
                        while (it4.hasNext()) {
                            String next3 = it4.next();
                            TinkerZipEntry entry4 = tinkerZipFile.getEntry(next3);
                            if (entry4 == null) {
                                TinkerLog.m26424w(TAG, "mod patch entry is null. path:" + next3, new Object[0]);
                                with.getPatchReporter().onPatchTypeExtractFail(file, file5, next3, i);
                                IOHelper.closeQuietly(tinkerZipOutputStream);
                                IOHelper.closeQuietly(tinkerZipFile2);
                                IOHelper.closeQuietly(tinkerZipFile);
                                SharePatchFileUtil.deleteDir(file4);
                                return false;
                            }
                            if (shareResPatchInfo.storeRes.containsKey(next3)) {
                                TinkerZipUtil.extractLargeModifyFile(entry4, shareResPatchInfo.storeRes.get(next3), entry4.getCrc(), tinkerZipOutputStream);
                            } else {
                                TinkerZipUtil.extractTinkerEntry(tinkerZipFile, entry4, tinkerZipOutputStream);
                            }
                            i4++;
                        }
                        tinkerZipOutputStream.setComment(tinkerZipFile2.getComment());
                        IOHelper.closeQuietly(tinkerZipOutputStream);
                        IOHelper.closeQuietly(tinkerZipFile2);
                        IOHelper.closeQuietly(tinkerZipFile);
                        SharePatchFileUtil.deleteDir(file4);
                        if (!SharePatchFileUtil.checkResourceArscMd5(file5, shareResPatchInfo.resArscMd5)) {
                            TinkerLog.m26426i(TAG, "check final new resource file fail path:%s, entry count:%d, size:%d", file5.getAbsolutePath(), Integer.valueOf(i4), Long.valueOf(file5.length()));
                            SharePatchFileUtil.safeDeleteFile(file5);
                            with.getPatchReporter().onPatchTypeExtractFail(file, file5, ShareConstants.RES_NAME, i);
                            return false;
                        }
                        TinkerLog.m26426i(TAG, "final new resource file:%s, entry count:%d, size:%d", file5.getAbsolutePath(), Integer.valueOf(i4), Long.valueOf(file5.length()));
                        return true;
                    } catch (Throwable th4) {
                        th = th4;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    tinkerZipFile = null;
                }
            } catch (Throwable th6) {
                th = th6;
                tinkerZipFile2 = null;
                tinkerZipFile = tinkerZipFile2;
                IOHelper.closeQuietly(tinkerZipOutputStream);
                IOHelper.closeQuietly(tinkerZipFile2);
                IOHelper.closeQuietly(tinkerZipFile);
                SharePatchFileUtil.deleteDir(file4);
                throw th;
            }
        } catch (Throwable th7) {
            throw new TinkerRuntimeException("patch " + ShareTinkerInternals.getTypeString(i) + " extract failed (" + th7.getMessage() + ").", th7);
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:10:0x003f
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:92)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    private static boolean checkAndExtractResourceLargeFile(android.content.Context r23, java.lang.String r24, java.io.File r25, java.io.File r26, java.io.File r27, com.tencent.tinker.loader.shareutil.ShareResPatchInfo r28, int r29) {
        /*
            Method dump skipped, instructions count: 790
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.tinker.lib.patch.ResDiffPatchInternal.checkAndExtractResourceLargeFile(android.content.Context, java.lang.String, java.io.File, java.io.File, java.io.File, com.tencent.tinker.loader.shareutil.ShareResPatchInfo, int):boolean");
    }
}
