package com.seven.movie.hotfix.tk.shareutil;

import android.annotation.SuppressLint;
import android.content.Context;
import com.seven.movie.common.utils.IOUtils;
import com.seven.movie.hotfix.tk.TinkerRuntimeException;
import java.io.File;
import java.io.IOException;
import java.security.cert.Certificate;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;

public class ShareSecurityCheck {
    private static final String TAG = "Tinker.SecurityCheck";
    private static String mPublicKeyMd5;
    private final Context mContext;
    private final HashMap<String, String> metaContentMap = new HashMap();
    private final HashMap<String, String> packageProperties = new HashMap();

    public ShareSecurityCheck(Context context) {
        this.mContext = context;
        if (mPublicKeyMd5 == null) {
            init(this.mContext);
        }
    }

    public HashMap<String, String> getMetaContentMap() {
        return this.metaContentMap;
    }

    public HashMap<String, String> getPackagePropertiesIfPresent() {
        if (!this.packageProperties.isEmpty()) {
            return this.packageProperties;
        }
        String str = (String) this.metaContentMap.get(ShareConstants.PACKAGE_META_FILE);
        if (str == null) {
            return null;
        }
        for (String str2 : str.split(IOUtils.LINE_SEPARATOR_UNIX)) {
            if (str2 != null) {
                if (str2.length() > 0) {
                    if (!str2.startsWith("#")) {
                        String[] split = str2.split("=", 2);
                        if (split != null) {
                            if (split.length >= 2) {
                                this.packageProperties.put(split[0].trim(), split[1].trim());
                            }
                        }
                    }
                }
            }
        }
        return this.packageProperties;
    }

    public boolean verifyPatchMetaSignature(File file) {
        Throwable e;
        Throwable th;
        String str = TAG;
        if (!SharePatchFileUtil.isLegalFile(file)) {
            return false;
        }
        JarFile jarFile;
        try {
            jarFile = new JarFile(file);
            try {
                Enumeration entries = jarFile.entries();
                while (entries.hasMoreElements()) {
                    JarEntry jarEntry = (JarEntry) entries.nextElement();
                    if (jarEntry != null) {
                        String name = jarEntry.getName();
                        if (!name.startsWith("META-INF/")) {
                            if (name.endsWith(ShareConstants.META_SUFFIX)) {
                                this.metaContentMap.put(name, SharePatchFileUtil.loadDigestes(jarFile, jarEntry));
                                Certificate[] certificates = jarEntry.getCertificates();
                                if (certificates == null || !check(file, certificates)) {
                                    try {
                                        jarFile.close();
                                    } catch (IOException e2) {
                                        ShareTinkerLog.e(str, file.getAbsolutePath(), e2);
                                    }
                                    return false;
                                }
                            }
                        }
                    }
                }
                try {
                    jarFile.close();
                } catch (IOException e22) {
                    ShareTinkerLog.e(str, file.getAbsolutePath(), e22);
                }
                return true;
            } catch (Exception e3) {
                e = e3;
                try {
                    throw new TinkerRuntimeException(String.format("ShareSecurityCheck file %s, size %d verifyPatchMetaSignature fail", new Object[]{file.getAbsolutePath(), Long.valueOf(file.length())}), e);
                } catch (Throwable th2) {
                    e = th2;
                    if (jarFile != null) {
                        try {
                            jarFile.close();
                        } catch (IOException e4) {
                            ShareTinkerLog.e(str, file.getAbsolutePath(), e4);
                        }
                    }
                    throw e;
                }
            }
        } catch (Throwable e5) {
            th = e5;
            jarFile = null;
            e = th;
            throw new TinkerRuntimeException(String.format("ShareSecurityCheck file %s, size %d verifyPatchMetaSignature fail", new Object[]{file.getAbsolutePath(), Long.valueOf(file.length())}), e);
        } catch (Throwable e52) {
            th = e52;
            jarFile = null;
            e = th;
            if (jarFile != null) {
                jarFile.close();
            }
            throw e;
        }
    }

    private boolean check(File file, Certificate[] certificateArr) {
        if (certificateArr.length > 0) {
            int length = certificateArr.length - 1;
            while (length >= 0) {
                try {
                    if (mPublicKeyMd5.equals(SharePatchFileUtil.getMD5(certificateArr[length].getEncoded()))) {
                        return true;
                    }
                    length--;
                } catch (Exception e) {
                    ShareTinkerLog.e(TAG, file.getAbsolutePath(), e);
                }
            }
        }
        return false;
    }

    @SuppressLint({"PackageManagerGetSignatures"})
    private void init(Context context) {
        try {
            mPublicKeyMd5 = SharePatchFileUtil.getMD5(context.getPackageManager().getPackageInfo(context.getPackageName(), 64).signatures[0].toByteArray());
            if (mPublicKeyMd5 != null) {
                SharePatchFileUtil.closeQuietly(null);
                return;
            }
            throw new TinkerRuntimeException("get public key md5 is null");
        } catch (Context context2) {
            throw new TinkerRuntimeException("ShareSecurityCheck init public key fail", context2);
        } catch (Throwable th) {
            SharePatchFileUtil.closeQuietly(null);
        }
    }
}
