package com.seven.movie.hotfix.pack;

import android.app.Application;
import android.content.Context;
import com.common.use.util.FileUtils;
import com.common.use.util.StringUtils;
import com.common.use.util.ZipUtils;
import com.seven.movie.common.utils.ZipManager;
import com.seven.movie.commonservice.common.BizCallback;
import com.seven.movie.hotfix.pack.axmleditor.ManifestEditor;
import com.seven.movie.hotfix.pack.signing.JarMap;
import com.seven.movie.hotfix.pack.signing.Keygen;
import com.seven.movie.hotfix.pack.signing.SignApk;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.List;
import timber.log.Timber;

/* loaded from: classes12.dex */
public class EditApk {
    public static final String ANDROID_MANIFEST = "AndroidManifest.xml";
    public static final String APK_FOLDER_NAME = "apk-resource";
    public static final int CODE_ERROR_SRC_APK_EXCEPTION = 13;
    public static final int CODE_ERROR_SRC_APK_NOT_EXIST = 10;
    public static final int CODE_ERROR_SRC_APK_TEMP_NOT_EXIST = 12;
    public static final int CODE_ERROR_SRC_LIBRARY_NOT_EXIST = 14;
    public static final int CODE_ERROR_SRC_PACKAGE_NAME = 11;
    private Context mContext;
    private String packageName;
    private String rootPath;
    private String srcApkPath;

    public EditApk(Context context, String str) {
        this.mContext = context;
        this.rootPath = str;
    }

    private void fetchLocalApkInfo() {
        this.packageName = this.mContext.getPackageManager().getPackageArchiveInfo(this.srcApkPath, 1).packageName;
    }

    public void modifyApkPkgName(final String str, final String str2, final BizCallback<String> bizCallback) {
        new Thread(new Runnable() { // from class: com.seven.movie.hotfix.pack.EditApk.1
            @Override // java.lang.Runnable
            public void run() {
                EditApk.this.newPackageNameApk(str, str2, bizCallback);
            }
        }).start();
    }

    public void apkAddLibrary(final String str, final String str2, final String str3, final BizCallback<String> bizCallback) {
        new Thread(new Runnable() { // from class: com.seven.movie.hotfix.pack.EditApk.2
            @Override // java.lang.Runnable
            public void run() {
                EditApk.this.addLibraryForFull(str, str2, str3, bizCallback);
            }
        }).start();
    }

    public void addLibraryForFull(String str, String str2, String str3, BizCallback<String> bizCallback) {
        this.srcApkPath = str;
        if (!FileUtils.isFileExists(str)) {
            if (bizCallback != null) {
                bizCallback.onError(10);
            }
        } else if (FileUtils.isFileExists(str2)) {
            fetchLocalApkInfo();
            Timber.tag("EditApk").i("1. fetchLocalApkInfo packageName:" + this.packageName, new Object[0]);
            String str4 = this.rootPath + File.separator + APK_FOLDER_NAME;
            if (FileUtils.isDir(str4)) {
                FileUtils.deleteDir(str4);
            }
            FileUtils.createOrExistsDir(str4);
            unzipToLibrary(str2, str4);
            String str5 = this.rootPath + File.separator + APK_FOLDER_NAME + File.separator + "temp.apk";
            if (FileUtils.isFile(str5)) {
                FileUtils.delete(str5);
            }
            Timber.tag("EditApk").i("2. copy apk file .", new Object[0]);
            FileUtils.copyFile(str, str5);
            File file = new File(str5);
            try {
                String str6 = str4 + "/AndroidManifest.xml";
                if (FileUtils.isFile(str6)) {
                    FileUtils.delete(str6);
                }
                if (FileUtils.isFileExists(file)) {
                    Timber.tag("EditApk").i("3. fetch AndroidManifest .", new Object[0]);
                    ZipManager.extraZipEntry(file, new String[]{"AndroidManifest.xml"}, new String[]{str6});
                    Timber.tag("EditApk").i("4. modify AndroidManifest .", new Object[0]);
                    ManifestEditor manifestEditor = new ManifestEditor(str6);
                    manifestEditor.changePackageName(this.packageName, str3);
                    manifestEditor.changeLibraryVersion();
                    ZipManager.replaceZipEntry(new File(str5), new String[]{"AndroidManifest.xml"}, new String[]{str6});
                    List<File> unzipFile = ZipUtils.unzipFile(str2, str4);
                    ArrayList arrayList = new ArrayList();
                    for (int i = 0; i < unzipFile.size(); i++) {
                        File file2 = unzipFile.get(i);
                        if (file2.getAbsolutePath().endsWith(".so")) {
                            arrayList.add(file2);
                        }
                    }
                    String[] strArr = new String[arrayList.size()];
                    String[] strArr2 = new String[arrayList.size()];
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        File file3 = (File) arrayList.get(i2);
                        strArr[i2] = "/lib/armeabi-v7a/" + file3.getName();
                        strArr2[i2] = file3.getAbsolutePath();
                        Timber.tag("EditApk").i("add library name:" + strArr[i2] + ",mapFiles:" + strArr2[i2], new Object[0]);
                    }
                    ZipManager.addEntrys(file, strArr, strArr2);
                    Timber.tag("EditApk").i("5. delete sign file .", new Object[0]);
                    ZipManager.deleteZipEntry3(new File(str5), new String[]{".SF", ".RSA", ".MF"});
                    String str7 = this.rootPath + File.separator + APK_FOLDER_NAME + File.separator + "sign-temp.apk";
                    Timber.tag("EditApk").i("6. sign apk .", new Object[0]);
                    signApk(str5, str7);
                    Timber.tag("EditApk").i("7. delete temp apk .", new Object[0]);
                    if (FileUtils.isFileExists(str5)) {
                        FileUtils.delete(str5);
                    }
                    if (FileUtils.isFileExists(str)) {
                        FileUtils.delete(str);
                    }
                    Timber.tag("EditApk").i("8. replace src apk .", new Object[0]);
                    FileUtils.moveFile(str7, str);
                    Timber.tag("EditApk").i("9. clean temp .", new Object[0]);
                    if (FileUtils.isDir(str4)) {
                        FileUtils.deleteDir(str4);
                    }
                    Timber.tag("EditApk").i("10. add library success. path:" + str7 + ", callback:" + bizCallback, new Object[0]);
                    if (bizCallback != null) {
                        bizCallback.onSuccess(str);
                    }
                } else if (bizCallback != null) {
                    bizCallback.onError(12);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else if (bizCallback != null) {
            bizCallback.onError(14);
        }
    }

    void unzipToLibrary(String str, String str2) {
        try {
            ZipUtils.unzipFile(str, str2);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    void newPackageNameApk(String str, String str2, BizCallback<String> bizCallback) {
        this.srcApkPath = str;
        if (FileUtils.isFileExists(str)) {
            fetchLocalApkInfo();
            Timber.tag("EditApk").i("1. fetchLocalApkInfo packageName:" + this.packageName, new Object[0]);
            if (!StringUtils.isEmpty(this.packageName)) {
                String str3 = this.rootPath + File.separator + APK_FOLDER_NAME;
                if (FileUtils.isDir(str3)) {
                    FileUtils.deleteDir(str3);
                }
                FileUtils.createOrExistsDir(str3);
                String str4 = this.rootPath + File.separator + APK_FOLDER_NAME + File.separator + "temp.apk";
                if (FileUtils.isFile(str4)) {
                    FileUtils.delete(str4);
                }
                Timber.tag("EditApk").i("2. copy apk file .", new Object[0]);
                FileUtils.copyFile(str, str4);
                File file = new File(str4);
                String str5 = str3 + "/AndroidManifest.xml";
                if (FileUtils.isFile(str5)) {
                    FileUtils.delete(str5);
                }
                try {
                    if (FileUtils.isFileExists(file)) {
                        Timber.tag("EditApk").i("3. fetch AndroidManifest .", new Object[0]);
                        ZipManager.extraZipEntry(file, new String[]{"AndroidManifest.xml"}, new String[]{str5});
                        Timber.tag("EditApk").i("4. modify AndroidManifest .", new Object[0]);
                        new ManifestEditor(str5).changePackageName(this.packageName, str2);
                        ZipManager.replaceZipEntry(new File(str4), new String[]{"AndroidManifest.xml"}, new String[]{str5});
                        Timber.tag("EditApk").i("5. delete sign file .", new Object[0]);
                        ZipManager.deleteZipEntry3(new File(str4), new String[]{".SF", ".RSA", ".MF"});
                        String str6 = this.rootPath + File.separator + APK_FOLDER_NAME + File.separator + "sign-temp.apk";
                        Timber.tag("EditApk").i("6. sign apk .", new Object[0]);
                        signApk(str4, str6);
                        Timber.tag("EditApk").i("7. delete temp apk .", new Object[0]);
                        if (FileUtils.isFileExists(str4)) {
                            FileUtils.delete(str4);
                        }
                        if (FileUtils.isFileExists(str)) {
                            FileUtils.delete(str);
                        }
                        Timber.tag("EditApk").i("8. replace src apk .", new Object[0]);
                        FileUtils.moveFile(str6, str);
                        Timber.tag("EditApk").i("9. clean temp .", new Object[0]);
                        if (FileUtils.isDir(str3)) {
                            FileUtils.deleteDir(str3);
                        }
                        if (bizCallback != null) {
                            bizCallback.onSuccess(str);
                        }
                    } else if (bizCallback != null) {
                        bizCallback.onError(12);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    if (bizCallback != null) {
                        bizCallback.onError(13);
                    }
                }
            } else if (bizCallback != null) {
                bizCallback.onError(11);
            }
        } else if (bizCallback != null) {
            bizCallback.onError(10);
        }
    }

    private void signApk(String str, String str2) {
        try {
            JarMap open = JarMap.open(new File(str), true);
            Keygen keygen = new Keygen(getApplicationUsingReflection());
            SignApk.sign(keygen.getCert(), keygen.getKey(), open, new FileOutputStream(str2));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private Application getApplicationUsingReflection() throws Exception {
        return (Application) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null);
    }
}
