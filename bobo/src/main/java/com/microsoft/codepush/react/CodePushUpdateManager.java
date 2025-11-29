package com.microsoft.codepush.react;

import com.facebook.react.animated.InterpolationAnimatedNode;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.ByteBuffer;
import org.json.JSONObject;

public class CodePushUpdateManager {
    private String mDocumentsDirectory;

    public CodePushUpdateManager(String str) {
        this.mDocumentsDirectory = str;
    }

    private String getDownloadFilePath() {
        return CodePushUtils.appendPathComponent(getCodePushPath(), CodePushConstants.DOWNLOAD_FILE_NAME);
    }

    private String getUnzippedFolderPath() {
        return CodePushUtils.appendPathComponent(getCodePushPath(), CodePushConstants.UNZIPPED_FOLDER_NAME);
    }

    private String getDocumentsDirectory() {
        return this.mDocumentsDirectory;
    }

    private String getCodePushPath() {
        String appendPathComponent = CodePushUtils.appendPathComponent(getDocumentsDirectory(), "CodePush");
        return CodePush.isUsingTestConfiguration() ? CodePushUtils.appendPathComponent(appendPathComponent, "TestPackages") : appendPathComponent;
    }

    private String getStatusFilePath() {
        return CodePushUtils.appendPathComponent(getCodePushPath(), CodePushConstants.STATUS_FILE);
    }

    public JSONObject getCurrentPackageInfo() {
        String statusFilePath = getStatusFilePath();
        if (!FileUtils.fileAtPathExists(statusFilePath)) {
            return new JSONObject();
        }
        try {
            return CodePushUtils.getJsonObjectFromFile(statusFilePath);
        } catch (IOException e) {
            throw new CodePushUnknownException("Error getting current package info", e);
        }
    }

    public void updateCurrentPackageInfo(JSONObject jSONObject) {
        try {
            CodePushUtils.writeJsonToFile(jSONObject, getStatusFilePath());
        } catch (IOException e) {
            throw new CodePushUnknownException("Error updating current package info", e);
        }
    }

    public String getCurrentPackageFolderPath() {
        String optString = getCurrentPackageInfo().optString(CodePushConstants.CURRENT_PACKAGE_KEY, null);
        if (optString == null) {
            return null;
        }
        return getPackageFolderPath(optString);
    }

    public String getCurrentPackageBundlePath(String str) {
        JSONObject currentPackage;
        String currentPackageFolderPath = getCurrentPackageFolderPath();
        if (currentPackageFolderPath == null || (currentPackage = getCurrentPackage()) == null) {
            return null;
        }
        String optString = currentPackage.optString(CodePushConstants.RELATIVE_BUNDLE_PATH_KEY, null);
        if (optString == null) {
            return CodePushUtils.appendPathComponent(currentPackageFolderPath, str);
        }
        return CodePushUtils.appendPathComponent(currentPackageFolderPath, optString);
    }

    public String getPackageFolderPath(String str) {
        return CodePushUtils.appendPathComponent(getCodePushPath(), str);
    }

    public String getCurrentPackageHash() {
        return getCurrentPackageInfo().optString(CodePushConstants.CURRENT_PACKAGE_KEY, null);
    }

    public String getPreviousPackageHash() {
        return getCurrentPackageInfo().optString(CodePushConstants.PREVIOUS_PACKAGE_KEY, null);
    }

    public JSONObject getCurrentPackage() {
        String currentPackageHash = getCurrentPackageHash();
        if (currentPackageHash == null) {
            return null;
        }
        return getPackage(currentPackageHash);
    }

    public JSONObject getPreviousPackage() {
        String previousPackageHash = getPreviousPackageHash();
        if (previousPackageHash == null) {
            return null;
        }
        return getPackage(previousPackageHash);
    }

    public JSONObject getPackage(String str) {
        try {
            return CodePushUtils.getJsonObjectFromFile(CodePushUtils.appendPathComponent(getPackageFolderPath(str), CodePushConstants.PACKAGE_FILE_NAME));
        } catch (IOException unused) {
            return null;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:32:0x00ba, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x00bb, code lost:
        r16 = r4;
        r4 = r10;
        r2 = "Error closing IO resources.";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:87:0x01d7, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:88:0x01d8, code lost:
        r2 = "Error closing IO resources.";
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Removed duplicated region for block: B:122:0x0227 A[SYNTHETIC, Splitter:B:122:0x0227] */
    /* JADX WARNING: Removed duplicated region for block: B:127:0x022f A[Catch:{ IOException -> 0x022b }] */
    /* JADX WARNING: Removed duplicated region for block: B:129:0x0234 A[Catch:{ IOException -> 0x022b }] */
    /* JADX WARNING: Removed duplicated region for block: B:131:0x0239 A[Catch:{ IOException -> 0x022b }] */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x01d7 A[ExcHandler: all (th java.lang.Throwable), Splitter:B:17:0x0072] */
    public void downloadPackage(JSONObject jSONObject, String str, DownloadProgressCallback downloadProgressCallback, String str2) throws IOException {
        BufferedOutputStream bufferedOutputStream;
        BufferedInputStream bufferedInputStream;
        HttpURLConnection httpURLConnection;
        FileOutputStream fileOutputStream;
        String str3;
        Throwable th;
        String str4;
        FileOutputStream fileOutputStream2;
        HttpURLConnection httpURLConnection2;
        MalformedURLException e;
        long contentLength;
        File file;
        byte[] bArr;
        boolean z;
        String str5;
        JSONObject jSONObject2;
        String str6;
        String str7;
        String optString = jSONObject.optString("packageHash", null);
        String packageFolderPath = getPackageFolderPath(optString);
        String appendPathComponent = CodePushUtils.appendPathComponent(packageFolderPath, CodePushConstants.PACKAGE_FILE_NAME);
        if (FileUtils.fileAtPathExists(packageFolderPath)) {
            FileUtils.deleteDirectoryAtPath(packageFolderPath);
        }
        String optString2 = jSONObject.optString(CodePushConstants.DOWNLOAD_URL_KEY, null);
        try {
            httpURLConnection = (HttpURLConnection) new URL(optString2).openConnection();
            try {
                httpURLConnection.setRequestProperty("Accept-Encoding", InterpolationAnimatedNode.EXTRAPOLATE_TYPE_IDENTITY);
                bufferedInputStream = new BufferedInputStream(httpURLConnection.getInputStream());
            } catch (MalformedURLException e2) {
                e = e2;
                str3 = "Error closing IO resources.";
                str4 = optString2;
                httpURLConnection2 = httpURLConnection;
                bufferedInputStream = null;
                bufferedOutputStream = null;
                fileOutputStream2 = null;
                try {
                    throw new CodePushMalformedDataException(str4, e);
                } catch (Throwable th2) {
                    th = th2;
                    httpURLConnection = httpURLConnection2;
                    fileOutputStream = fileOutputStream2;
                    if (bufferedOutputStream != null) {
                        try {
                            bufferedOutputStream.close();
                        } catch (IOException e3) {
                            throw new CodePushUnknownException(str3, e3);
                        }
                    }
                    if (fileOutputStream != null) {
                        fileOutputStream.close();
                    }
                    if (bufferedInputStream != null) {
                        bufferedInputStream.close();
                    }
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                str3 = "Error closing IO resources.";
                fileOutputStream = null;
                bufferedInputStream = null;
                bufferedOutputStream = null;
                if (bufferedOutputStream != null) {
                }
                if (fileOutputStream != null) {
                }
                if (bufferedInputStream != null) {
                }
                if (httpURLConnection != null) {
                }
                throw th;
            }
            try {
                contentLength = (long) httpURLConnection.getContentLength();
                File file2 = new File(getCodePushPath());
                file2.mkdirs();
                file = new File(file2, CodePushConstants.DOWNLOAD_FILE_NAME);
                fileOutputStream = new FileOutputStream(file);
            } catch (MalformedURLException e4) {
                e = e4;
                str3 = "Error closing IO resources.";
                str4 = optString2;
                httpURLConnection2 = httpURLConnection;
                bufferedOutputStream = null;
                fileOutputStream2 = null;
                throw new CodePushMalformedDataException(str4, e);
            } catch (Throwable th4) {
                th = th4;
                str3 = "Error closing IO resources.";
                fileOutputStream = null;
                bufferedOutputStream = null;
                if (bufferedOutputStream != null) {
                }
                if (fileOutputStream != null) {
                }
                if (bufferedInputStream != null) {
                }
                if (httpURLConnection != null) {
                }
                throw th;
            }
            try {
                bufferedOutputStream = new BufferedOutputStream(fileOutputStream, 262144);
                str4 = optString2;
                try {
                    bArr = new byte[262144];
                } catch (MalformedURLException e5) {
                    e = e5;
                    str3 = "Error closing IO resources.";
                    fileOutputStream2 = fileOutputStream;
                    httpURLConnection2 = httpURLConnection;
                    throw new CodePushMalformedDataException(str4, e);
                } catch (Throwable th5) {
                    th = th5;
                    str3 = "Error closing IO resources.";
                    if (bufferedOutputStream != null) {
                    }
                    if (fileOutputStream != null) {
                    }
                    if (bufferedInputStream != null) {
                    }
                    if (httpURLConnection != null) {
                    }
                    throw th;
                }
            } catch (MalformedURLException e6) {
                e = e6;
                str3 = "Error closing IO resources.";
                str4 = optString2;
                fileOutputStream2 = fileOutputStream;
                httpURLConnection2 = httpURLConnection;
                bufferedOutputStream = null;
                throw new CodePushMalformedDataException(str4, e);
            } catch (Throwable th6) {
                th = th6;
                str3 = "Error closing IO resources.";
                bufferedOutputStream = null;
                if (bufferedOutputStream != null) {
                }
                if (fileOutputStream != null) {
                }
                if (bufferedInputStream != null) {
                }
                if (httpURLConnection != null) {
                }
                throw th;
            }
            try {
                byte[] bArr2 = new byte[4];
                long j = 0;
                while (true) {
                    z = false;
                    int read = bufferedInputStream.read(bArr, 0, 262144);
                    if (read < 0) {
                        break;
                    }
                    if (j < 4) {
                        int i = 0;
                        while (true) {
                            if (i >= read) {
                                break;
                            }
                            int i2 = ((int) j) + i;
                            str7 = appendPathComponent;
                            if (i2 >= 4) {
                                break;
                            }
                            bArr2[i2] = bArr[i];
                            i++;
                            appendPathComponent = str7;
                        }
                    }
                    str7 = appendPathComponent;
                    j += (long) read;
                    bufferedOutputStream.write(bArr, 0, read);
                    downloadProgressCallback.call(new DownloadProgress(contentLength, j));
                    optString = optString;
                    appendPathComponent = str7;
                }
                if (contentLength == j) {
                    boolean z2 = ByteBuffer.wrap(bArr2).getInt() == 1347093252;
                    try {
                        bufferedOutputStream.close();
                        fileOutputStream.close();
                        bufferedInputStream.close();
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        if (z2) {
                            String unzippedFolderPath = getUnzippedFolderPath();
                            FileUtils.unzipFile(file, unzippedFolderPath);
                            FileUtils.deleteFileOrFolderSilently(file);
                            String appendPathComponent2 = CodePushUtils.appendPathComponent(unzippedFolderPath, CodePushConstants.DIFF_MANIFEST_FILE_NAME);
                            boolean fileAtPathExists = FileUtils.fileAtPathExists(appendPathComponent2);
                            if (fileAtPathExists) {
                                str6 = packageFolderPath;
                                CodePushUpdateUtils.copyNecessaryFilesFromCurrentPackage(appendPathComponent2, getCurrentPackageFolderPath(), str6);
                                new File(appendPathComponent2).delete();
                            } else {
                                str6 = packageFolderPath;
                            }
                            FileUtils.copyDirectoryContents(unzippedFolderPath, str6);
                            FileUtils.deleteFileAtPathSilently(unzippedFolderPath);
                            String findJSBundleInUpdateContents = CodePushUpdateUtils.findJSBundleInUpdateContents(str6, str);
                            if (findJSBundleInUpdateContents != null) {
                                if (FileUtils.fileAtPathExists(appendPathComponent)) {
                                    str5 = appendPathComponent;
                                    new File(str5).delete();
                                } else {
                                    str5 = appendPathComponent;
                                }
                                if (fileAtPathExists) {
                                    CodePushUtils.log("Applying diff update.");
                                } else {
                                    CodePushUtils.log("Applying full update.");
                                }
                                if (str2 != null) {
                                    z = true;
                                }
                                boolean fileAtPathExists2 = FileUtils.fileAtPathExists(CodePushUpdateUtils.getSignatureFilePath(str6));
                                if (z) {
                                    if (fileAtPathExists2) {
                                        CodePushUpdateUtils.verifyFolderHash(str6, optString);
                                        CodePushUpdateUtils.verifyUpdateSignature(str6, optString, str2);
                                    } else {
                                        throw new CodePushInvalidUpdateException("Error! Public key was provided but there is no JWT signature within app bundle to verify. Possible reasons, why that might happen: \n1. You've been released CodePush bundle update using version of CodePush CLI that is not support code signing.\n2. You've been released CodePush bundle update without providing --privateKeyPath option.");
                                    }
                                } else if (fileAtPathExists2) {
                                    CodePushUtils.log("Warning! JWT signature exists in codepush update but code integrity check couldn't be performed because there is no public key configured. Please ensure that public key is properly configured within your application.");
                                    CodePushUpdateUtils.verifyFolderHash(str6, optString);
                                } else if (fileAtPathExists) {
                                    CodePushUpdateUtils.verifyFolderHash(str6, optString);
                                }
                                jSONObject2 = jSONObject;
                                CodePushUtils.setJSONValueForKey(jSONObject2, CodePushConstants.RELATIVE_BUNDLE_PATH_KEY, findJSBundleInUpdateContents);
                            } else {
                                throw new CodePushInvalidUpdateException("Update is invalid - A JS bundle file named \"" + str + "\" could not be found within the downloaded contents. Please check that you are releasing your CodePush updates using the exact same JS bundle file name that was shipped with your app's binary.");
                            }
                        } else {
                            jSONObject2 = jSONObject;
                            str5 = appendPathComponent;
                            FileUtils.moveFile(file, packageFolderPath, str);
                        }
                        CodePushUtils.writeJsonToFile(jSONObject2, str5);
                    } catch (IOException e7) {
                        throw new CodePushUnknownException("Error closing IO resources.", e7);
                    }
                } else {
                    str3 = "Error closing IO resources.";
                    try {
                        throw new CodePushUnknownException("Received " + j + " bytes, expected " + contentLength);
                    } catch (MalformedURLException e8) {
                        e = e8;
                        fileOutputStream2 = fileOutputStream;
                        httpURLConnection2 = httpURLConnection;
                        throw new CodePushMalformedDataException(str4, e);
                    } catch (Throwable th7) {
                        th = th7;
                        if (bufferedOutputStream != null) {
                        }
                        if (fileOutputStream != null) {
                        }
                        if (bufferedInputStream != null) {
                        }
                        if (httpURLConnection != null) {
                        }
                        throw th;
                    }
                }
            } catch (MalformedURLException e9) {
                e = e9;
                str3 = "Error closing IO resources.";
                fileOutputStream2 = fileOutputStream;
                httpURLConnection2 = httpURLConnection;
                throw new CodePushMalformedDataException(str4, e);
            } catch (Throwable th8) {
            }
        } catch (MalformedURLException e10) {
            e = e10;
            str3 = "Error closing IO resources.";
            str4 = optString2;
            httpURLConnection2 = null;
            bufferedInputStream = null;
            bufferedOutputStream = null;
            fileOutputStream2 = null;
            throw new CodePushMalformedDataException(str4, e);
        } catch (Throwable th9) {
            th = th9;
            str3 = "Error closing IO resources.";
            fileOutputStream = null;
            httpURLConnection = null;
            bufferedInputStream = null;
            bufferedOutputStream = null;
            if (bufferedOutputStream != null) {
            }
            if (fileOutputStream != null) {
            }
            if (bufferedInputStream != null) {
            }
            if (httpURLConnection != null) {
            }
            throw th;
        }
    }

    public void installPackage(JSONObject jSONObject, boolean z) {
        String optString = jSONObject.optString("packageHash", null);
        JSONObject currentPackageInfo = getCurrentPackageInfo();
        String optString2 = currentPackageInfo.optString(CodePushConstants.CURRENT_PACKAGE_KEY, null);
        if (optString == null || !optString.equals(optString2)) {
            if (z) {
                String currentPackageFolderPath = getCurrentPackageFolderPath();
                if (currentPackageFolderPath != null) {
                    FileUtils.deleteDirectoryAtPath(currentPackageFolderPath);
                }
            } else {
                String previousPackageHash = getPreviousPackageHash();
                if (previousPackageHash != null && !previousPackageHash.equals(optString)) {
                    FileUtils.deleteDirectoryAtPath(getPackageFolderPath(previousPackageHash));
                }
                CodePushUtils.setJSONValueForKey(currentPackageInfo, CodePushConstants.PREVIOUS_PACKAGE_KEY, currentPackageInfo.optString(CodePushConstants.CURRENT_PACKAGE_KEY, null));
            }
            CodePushUtils.setJSONValueForKey(currentPackageInfo, CodePushConstants.CURRENT_PACKAGE_KEY, optString);
            updateCurrentPackageInfo(currentPackageInfo);
        }
    }

    public void rollbackPackage() {
        JSONObject currentPackageInfo = getCurrentPackageInfo();
        FileUtils.deleteDirectoryAtPath(getCurrentPackageFolderPath());
        CodePushUtils.setJSONValueForKey(currentPackageInfo, CodePushConstants.CURRENT_PACKAGE_KEY, currentPackageInfo.optString(CodePushConstants.PREVIOUS_PACKAGE_KEY, null));
        CodePushUtils.setJSONValueForKey(currentPackageInfo, CodePushConstants.PREVIOUS_PACKAGE_KEY, null);
        updateCurrentPackageInfo(currentPackageInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v14, types: [java.io.OutputStream, java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x0089 A[SYNTHETIC, Splitter:B:48:0x0089] */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x0091 A[Catch:{ IOException -> 0x008d }] */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x0096 A[Catch:{ IOException -> 0x008d }] */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x009b A[Catch:{ IOException -> 0x008d }] */
    /* JADX WARNING: Unknown variable types count: 3 */
    public void downloadAndReplaceCurrentBundle(String str, String str2) throws IOException {
        ?? r11;
        Throwable th;
        BufferedInputStream bufferedInputStream;
        ?? r2;
        BufferedOutputStream bufferedOutputStream;
        BufferedOutputStream bufferedOutputStream2;
        BufferedOutputStream bufferedOutputStream3;
        MalformedURLException e;
        BufferedOutputStream bufferedOutputStream4;
        ?? fileOutputStream;
        BufferedOutputStream bufferedOutputStream5;
        BufferedOutputStream bufferedOutputStream6 = null;
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            try {
                bufferedInputStream = new BufferedInputStream(httpURLConnection.getInputStream());
                try {
                    File file = new File(getCurrentPackageBundlePath(str2));
                    file.delete();
                    fileOutputStream = new FileOutputStream(file);
                    try {
                        bufferedOutputStream2 = new BufferedOutputStream(fileOutputStream, 262144);
                    } catch (MalformedURLException e2) {
                        bufferedOutputStream5 = httpURLConnection;
                        bufferedOutputStream4 = fileOutputStream;
                        e = e2;
                        bufferedOutputStream2 = null;
                        bufferedOutputStream6 = bufferedOutputStream5;
                        try {
                            throw new CodePushMalformedDataException(str, e);
                        } catch (Throwable th2) {
                            th = th2;
                            bufferedOutputStream = bufferedOutputStream4;
                            bufferedOutputStream3 = bufferedOutputStream6;
                            bufferedOutputStream6 = bufferedOutputStream2;
                            r2 = bufferedOutputStream3;
                            r11 = bufferedOutputStream;
                            if (bufferedOutputStream6 != null) {
                            }
                            if (r11 != 0) {
                            }
                            if (bufferedInputStream != null) {
                            }
                            if (r2 != 0) {
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        r2 = httpURLConnection;
                        r11 = fileOutputStream;
                        if (bufferedOutputStream6 != null) {
                        }
                        if (r11 != 0) {
                        }
                        if (bufferedInputStream != null) {
                        }
                        if (r2 != 0) {
                        }
                        throw th;
                    }
                } catch (MalformedURLException e3) {
                    e = e3;
                    bufferedOutputStream2 = null;
                    bufferedOutputStream6 = httpURLConnection;
                    bufferedOutputStream4 = bufferedOutputStream2;
                    throw new CodePushMalformedDataException(str, e);
                } catch (Throwable th4) {
                    th = th4;
                    r11 = 0;
                    r2 = httpURLConnection;
                    if (bufferedOutputStream6 != null) {
                        try {
                            bufferedOutputStream6.close();
                        } catch (IOException e4) {
                            throw new CodePushUnknownException("Error closing IO resources.", e4);
                        }
                    }
                    if (r11 != 0) {
                        r11.close();
                    }
                    if (bufferedInputStream != null) {
                        bufferedInputStream.close();
                    }
                    if (r2 != 0) {
                        r2.disconnect();
                    }
                    throw th;
                }
                try {
                    byte[] bArr = new byte[262144];
                    while (true) {
                        int read = bufferedInputStream.read(bArr, 0, 262144);
                        if (read >= 0) {
                            bufferedOutputStream2.write(bArr, 0, read);
                        } else {
                            try {
                                break;
                            } catch (IOException e5) {
                                throw new CodePushUnknownException("Error closing IO resources.", e5);
                            }
                        }
                    }
                    bufferedOutputStream2.close();
                    fileOutputStream.close();
                    bufferedInputStream.close();
                    if (httpURLConnection != 0) {
                        httpURLConnection.disconnect();
                    }
                } catch (MalformedURLException e6) {
                    bufferedOutputStream5 = httpURLConnection;
                    bufferedOutputStream4 = fileOutputStream;
                    e = e6;
                    bufferedOutputStream6 = bufferedOutputStream5;
                    throw new CodePushMalformedDataException(str, e);
                } catch (Throwable th5) {
                    th = th5;
                    bufferedOutputStream3 = httpURLConnection;
                    bufferedOutputStream = fileOutputStream;
                    bufferedOutputStream6 = bufferedOutputStream2;
                    r2 = bufferedOutputStream3;
                    r11 = bufferedOutputStream;
                    if (bufferedOutputStream6 != null) {
                    }
                    if (r11 != 0) {
                    }
                    if (bufferedInputStream != null) {
                    }
                    if (r2 != 0) {
                    }
                    throw th;
                }
            } catch (MalformedURLException e7) {
                e = e7;
                bufferedInputStream = null;
                bufferedOutputStream2 = null;
                bufferedOutputStream6 = httpURLConnection;
                bufferedOutputStream4 = bufferedOutputStream2;
                throw new CodePushMalformedDataException(str, e);
            } catch (Throwable th6) {
                th = th6;
                r11 = 0;
                bufferedInputStream = null;
                r2 = httpURLConnection;
                if (bufferedOutputStream6 != null) {
                }
                if (r11 != 0) {
                }
                if (bufferedInputStream != null) {
                }
                if (r2 != 0) {
                }
                throw th;
            }
        } catch (MalformedURLException e8) {
            e = e8;
            bufferedOutputStream4 = null;
            bufferedInputStream = null;
            bufferedOutputStream2 = null;
            throw new CodePushMalformedDataException(str, e);
        } catch (Throwable th7) {
            th = th7;
            r11 = 0;
            r2 = 0;
            bufferedInputStream = null;
            if (bufferedOutputStream6 != null) {
            }
            if (r11 != 0) {
            }
            if (bufferedInputStream != null) {
            }
            if (r2 != 0) {
            }
            throw th;
        }
    }

    public void clearUpdates() {
        FileUtils.deleteDirectoryAtPath(getCodePushPath());
    }
}
