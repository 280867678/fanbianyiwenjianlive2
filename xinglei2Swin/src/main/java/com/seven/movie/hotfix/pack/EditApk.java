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
import timber.log.Timber.Tree;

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
        new Thread(new Runnable() {
            public void run() {
                EditApk.this.newPackageNameApk(str, str2, bizCallback);
            }
        }).start();
    }

    public void apkAddLibrary(String str, String str2, String str3, BizCallback<String> bizCallback) {
        final String str4 = str;
        final String str5 = str2;
        final String str6 = str3;
        final BizCallback<String> bizCallback2 = bizCallback;
        new Thread(new Runnable() {
            public void run() {
                EditApk.this.addLibraryForFull(str4, str5, str6, bizCallback2);
            }
        }).start();
    }

    public void addLibraryForFull(String str, String str2, String str3, BizCallback<String> bizCallback) {
        String str4 = str;
        String str5 = str2;
        BizCallback<String> bizCallback2 = bizCallback;
        String str6 = "AndroidManifest.xml";
        this.srcApkPath = str4;
        if (!FileUtils.isFileExists(str)) {
            if (bizCallback2 != null) {
                bizCallback2.onError(10);
            }
        } else if (FileUtils.isFileExists(str2)) {
            fetchLocalApkInfo();
            String str7 = "EditApk";
            Tree tag = Timber.tag(str7);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("1. fetchLocalApkInfo packageName:");
            stringBuilder.append(r1.packageName);
            tag.i(stringBuilder.toString(), new Object[0]);
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(r1.rootPath);
            stringBuilder2.append(File.separator);
            String str8 = APK_FOLDER_NAME;
            stringBuilder2.append(str8);
            String stringBuilder3 = stringBuilder2.toString();
            if (FileUtils.isDir(stringBuilder3)) {
                FileUtils.deleteDir(stringBuilder3);
            }
            FileUtils.createOrExistsDir(stringBuilder3);
            unzipToLibrary(str5, stringBuilder3);
            StringBuilder stringBuilder4 = new StringBuilder();
            stringBuilder4.append(r1.rootPath);
            stringBuilder4.append(File.separator);
            stringBuilder4.append(str8);
            stringBuilder4.append(File.separator);
            stringBuilder4.append("temp.apk");
            String stringBuilder5 = stringBuilder4.toString();
            if (FileUtils.isFile(stringBuilder5)) {
                FileUtils.delete(stringBuilder5);
            }
            Timber.tag(str7).i("2. copy apk file .", new Object[0]);
            FileUtils.copyFile(str4, stringBuilder5);
            File file = new File(stringBuilder5);
            try {
                StringBuilder stringBuilder6 = new StringBuilder();
                stringBuilder6.append(stringBuilder3);
                stringBuilder6.append("/");
                stringBuilder6.append(str6);
                String stringBuilder7 = stringBuilder6.toString();
                if (FileUtils.isFile(stringBuilder7)) {
                    FileUtils.delete(stringBuilder7);
                }
                if (FileUtils.isFileExists(file)) {
                    Timber.tag(str7).i("3. fetch AndroidManifest .", new Object[0]);
                    ZipManager.extraZipEntry(file, new String[]{str6}, new String[]{stringBuilder7});
                    Timber.tag(str7).i("4. modify AndroidManifest .", new Object[0]);
                    ManifestEditor manifestEditor = new ManifestEditor(stringBuilder7);
                    manifestEditor.changePackageName(r1.packageName, str3);
                    manifestEditor.changeLibraryVersion();
                    ZipManager.replaceZipEntry(new File(stringBuilder5), new String[]{str6}, new String[]{stringBuilder7});
                    List unzipFile = ZipUtils.unzipFile(str5, stringBuilder3);
                    List arrayList = new ArrayList();
                    for (int i = 0; i < unzipFile.size(); i++) {
                        File file2 = (File) unzipFile.get(i);
                        if (file2.getAbsolutePath().endsWith(".so")) {
                            arrayList.add(file2);
                        }
                    }
                    String[] strArr = new String[arrayList.size()];
                    String[] strArr2 = new String[arrayList.size()];
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        File file3 = (File) arrayList.get(i2);
                        StringBuilder stringBuilder8 = new StringBuilder();
                        stringBuilder8.append("/lib/armeabi-v7a/");
                        stringBuilder8.append(file3.getName());
                        strArr[i2] = stringBuilder8.toString();
                        strArr2[i2] = file3.getAbsolutePath();
                        Tree tag2 = Timber.tag(str7);
                        stringBuilder8 = new StringBuilder();
                        stringBuilder8.append("add library name:");
                        stringBuilder8.append(strArr[i2]);
                        stringBuilder8.append(",mapFiles:");
                        stringBuilder8.append(strArr2[i2]);
                        tag2.i(stringBuilder8.toString(), new Object[0]);
                    }
                    ZipManager.addEntrys(file, strArr, strArr2);
                    Timber.tag(str7).i("5. delete sign file .", new Object[0]);
                    ZipManager.deleteZipEntry3(new File(stringBuilder5), new String[]{".SF", ".RSA", ".MF"});
                    StringBuilder stringBuilder9 = new StringBuilder();
                    stringBuilder9.append(r1.rootPath);
                    stringBuilder9.append(File.separator);
                    stringBuilder9.append(str8);
                    stringBuilder9.append(File.separator);
                    stringBuilder9.append("sign-temp.apk");
                    str5 = stringBuilder9.toString();
                    Timber.tag(str7).i("6. sign apk .", new Object[0]);
                    signApk(stringBuilder5, str5);
                    Timber.tag(str7).i("7. delete temp apk .", new Object[0]);
                    if (FileUtils.isFileExists(stringBuilder5)) {
                        FileUtils.delete(stringBuilder5);
                    }
                    if (FileUtils.isFileExists(str)) {
                        FileUtils.delete(str);
                    }
                    Timber.tag(str7).i("8. replace src apk .", new Object[0]);
                    FileUtils.moveFile(str5, str4);
                    Timber.tag(str7).i("9. clean temp .", new Object[0]);
                    if (FileUtils.isDir(stringBuilder3)) {
                        FileUtils.deleteDir(stringBuilder3);
                    }
                    Tree tag3 = Timber.tag(str7);
                    StringBuilder stringBuilder10 = new StringBuilder();
                    stringBuilder10.append("10. add library success. path:");
                    stringBuilder10.append(str5);
                    stringBuilder10.append(", callback:");
                    stringBuilder10.append(bizCallback2);
                    tag3.i(stringBuilder10.toString(), new Object[0]);
                    if (bizCallback2 != null) {
                        bizCallback2.onSuccess(str4);
                    }
                    return;
                }
                if (bizCallback2 != null) {
                    bizCallback2.onError(12);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            if (bizCallback2 != null) {
                bizCallback2.onError(14);
            }
        }
    }

    void unzipToLibrary(String str, String str2) {
        try {
            ZipUtils.unzipFile(str, str2);
        } catch (String str3) {
            str3.printStackTrace();
        }
    }

    void newPackageNameApk(String str, String str2, BizCallback<String> bizCallback) {
        this.srcApkPath = str;
        if (FileUtils.isFileExists(str)) {
            fetchLocalApkInfo();
            String str3 = "EditApk";
            Tree tag = Timber.tag(str3);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("1. fetchLocalApkInfo packageName:");
            stringBuilder.append(this.packageName);
            tag.i(stringBuilder.toString(), new Object[0]);
            if (StringUtils.isEmpty(this.packageName)) {
                if (bizCallback != null) {
                    bizCallback.onError(11);
                }
                return;
            }
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(this.rootPath);
            stringBuilder2.append(File.separator);
            String str4 = APK_FOLDER_NAME;
            stringBuilder2.append(str4);
            String stringBuilder3 = stringBuilder2.toString();
            if (FileUtils.isDir(stringBuilder3)) {
                FileUtils.deleteDir(stringBuilder3);
            }
            FileUtils.createOrExistsDir(stringBuilder3);
            StringBuilder stringBuilder4 = new StringBuilder();
            stringBuilder4.append(this.rootPath);
            stringBuilder4.append(File.separator);
            stringBuilder4.append(str4);
            stringBuilder4.append(File.separator);
            stringBuilder4.append("temp.apk");
            String stringBuilder5 = stringBuilder4.toString();
            if (FileUtils.isFile(stringBuilder5)) {
                FileUtils.delete(stringBuilder5);
            }
            Timber.tag(str3).i("2. copy apk file .", new Object[0]);
            FileUtils.copyFile(str, stringBuilder5);
            File file = new File(stringBuilder5);
            StringBuilder stringBuilder6 = new StringBuilder();
            stringBuilder6.append(stringBuilder3);
            stringBuilder6.append("/");
            String str5 = "AndroidManifest.xml";
            stringBuilder6.append(str5);
            String stringBuilder7 = stringBuilder6.toString();
            if (FileUtils.isFile(stringBuilder7)) {
                FileUtils.delete(stringBuilder7);
            }
            try {
                if (FileUtils.isFileExists(file)) {
                    Timber.tag(str3).i("3. fetch AndroidManifest .", new Object[0]);
                    ZipManager.extraZipEntry(file, new String[]{str5}, new String[]{stringBuilder7});
                    Timber.tag(str3).i("4. modify AndroidManifest .", new Object[0]);
                    new ManifestEditor(stringBuilder7).changePackageName(this.packageName, str2);
                    ZipManager.replaceZipEntry(new File(stringBuilder5), new String[]{str5}, new String[]{stringBuilder7});
                    Timber.tag(str3).i("5. delete sign file .", new Object[0]);
                    ZipManager.deleteZipEntry3(new File(stringBuilder5), new String[]{".SF", ".RSA", ".MF"});
                    str2 = new StringBuilder();
                    str2.append(this.rootPath);
                    str2.append(File.separator);
                    str2.append(str4);
                    str2.append(File.separator);
                    str2.append("sign-temp.apk");
                    str2 = str2.toString();
                    Timber.tag(str3).i("6. sign apk .", new Object[0]);
                    signApk(stringBuilder5, str2);
                    Timber.tag(str3).i("7. delete temp apk .", new Object[0]);
                    if (FileUtils.isFileExists(stringBuilder5)) {
                        FileUtils.delete(stringBuilder5);
                    }
                    if (FileUtils.isFileExists(str)) {
                        FileUtils.delete(str);
                    }
                    Timber.tag(str3).i("8. replace src apk .", new Object[0]);
                    FileUtils.moveFile(str2, str);
                    Timber.tag(str3).i("9. clean temp .", new Object[0]);
                    if (FileUtils.isDir(stringBuilder3) != null) {
                        FileUtils.deleteDir(stringBuilder3);
                    }
                    if (bizCallback != null) {
                        bizCallback.onSuccess(str);
                    }
                    return;
                }
                if (bizCallback != null) {
                    bizCallback.onError(12);
                }
            } catch (String str6) {
                str6.printStackTrace();
                if (bizCallback != null) {
                    bizCallback.onError(13);
                }
            }
        } else {
            if (bizCallback != null) {
                bizCallback.onError(10);
            }
        }
    }

    private void signApk(String str, String str2) {
        try {
            str = JarMap.open(new File(str), true);
            Keygen keygen = new Keygen(getApplicationUsingReflection());
            SignApk.sign(keygen.getCert(), keygen.getKey(), str, new FileOutputStream(str2));
        } catch (String str3) {
            str3.printStackTrace();
        }
    }

    private Application getApplicationUsingReflection() throws Exception {
        return (Application) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null);
    }
}
