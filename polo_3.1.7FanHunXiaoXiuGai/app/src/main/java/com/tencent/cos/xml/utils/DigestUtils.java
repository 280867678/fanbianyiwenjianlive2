package com.tencent.cos.xml.utils;

import android.text.TextUtils;
import android.util.Base64;
import com.slzhibo.library.http.utils.EncryptUtil;
import com.slzhibo.library.utils.litepal.crud.LitePalSupport;
import com.tencent.cos.xml.common.ClientErrorCode;
import com.tencent.cos.xml.exception.CosXmlClientException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes2.dex */
public class DigestUtils {
    public static String getBase64(String str) throws CosXmlClientException {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        try {
            return Base64.encodeToString(str.getBytes(EncryptUtil.CHARSET), 2);
        } catch (UnsupportedEncodingException e) {
            throw new CosXmlClientException(ClientErrorCode.INTERNAL_ERROR.getCode(), e);
        }
    }

    public static String getHmacSha1(String str, String str2) throws CosXmlClientException {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(str2.getBytes(Charset.forName("UTF-8")), "HmacSHA1");
            Mac instance = Mac.getInstance("HmacSHA1");
            instance.init(secretKeySpec);
            return StringUtils.toHexString(instance.doFinal(str.getBytes(Charset.forName("UTF-8"))));
        } catch (InvalidKeyException e) {
            throw new CosXmlClientException(ClientErrorCode.INTERNAL_ERROR.getCode(), e);
        } catch (NoSuchAlgorithmException e2) {
            throw new CosXmlClientException(ClientErrorCode.INTERNAL_ERROR.getCode(), e2);
        }
    }

    public static String getMD5(String str) throws CosXmlClientException {
        Throwable th;
        NoSuchAlgorithmException e;
        FileNotFoundException e2;
        IOException e3;
        if (str != null) {
            File file = new File(str);
            if (file.exists()) {
                try {
                    try {
                        MessageDigest instance = MessageDigest.getInstance(LitePalSupport.MD5);
                        FileInputStream fileInputStream = new FileInputStream(file);
                        try {
                            byte[] bArr = new byte[32768];
                            while (true) {
                                int read = fileInputStream.read(bArr);
                                if (read != -1) {
                                    instance.update(bArr, 0, read);
                                } else {
                                    String hexString = StringUtils.toHexString(instance.digest());
                                    CloseUtil.closeQuietly(fileInputStream);
                                    return hexString;
                                }
                            }
                        } catch (FileNotFoundException e4) {
                            e2 = e4;
                            throw new CosXmlClientException(ClientErrorCode.INVALID_ARGUMENT.getCode(), e2);
                        } catch (IOException e5) {
                            e3 = e5;
                            throw new CosXmlClientException(ClientErrorCode.IO_ERROR.getCode(), e3);
                        } catch (NoSuchAlgorithmException e6) {
                            e = e6;
                            throw new CosXmlClientException(ClientErrorCode.INTERNAL_ERROR.getCode(), e);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        CloseUtil.closeQuietly(null);
                        throw th;
                    }
                } catch (FileNotFoundException e7) {
                    e2 = e7;
                } catch (IOException e8) {
                    e3 = e8;
                } catch (NoSuchAlgorithmException e9) {
                    e = e9;
                } catch (Throwable th3) {
                    th = th3;
                    CloseUtil.closeQuietly(null);
                    throw th;
                }
            } else {
                throw new CosXmlClientException(ClientErrorCode.INVALID_ARGUMENT.getCode(), "file Path is not exist");
            }
        } else {
            throw new CosXmlClientException(ClientErrorCode.INVALID_ARGUMENT.getCode(), "file Path is null");
        }
    }

    public static String getSHA1FromBytes(byte[] bArr, int i, int i2) throws CosXmlClientException {
        if (bArr == null || i2 <= 0 || i < 0) {
            throw new CosXmlClientException(ClientErrorCode.INVALID_ARGUMENT.getCode(), "data == null | len <= 0 |offset < 0 |offset >= len");
        }
        try {
            MessageDigest instance = MessageDigest.getInstance("SHA-1");
            instance.update(bArr, i, i2);
            return StringUtils.toHexString(instance.digest());
        } catch (OutOfMemoryError e) {
            throw new CosXmlClientException(ClientErrorCode.INTERNAL_ERROR.getCode(), e);
        } catch (NoSuchAlgorithmException e2) {
            throw new CosXmlClientException(ClientErrorCode.INTERNAL_ERROR.getCode(), e2);
        }
    }

    public static String getSHA1FromPath(String str) throws CosXmlClientException {
        Throwable th;
        FileNotFoundException e;
        IOException e2;
        NoSuchAlgorithmException e3;
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2 = null;
        try {
            try {
                fileInputStream = new FileInputStream(str);
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (FileNotFoundException e4) {
            e = e4;
        } catch (IOException e5) {
            e2 = e5;
        } catch (NoSuchAlgorithmException e6) {
            e3 = e6;
        }
        try {
            MessageDigest instance = MessageDigest.getInstance("SHA-1");
            byte[] bArr = new byte[65536];
            while (true) {
                int read = fileInputStream.read(bArr, 0, bArr.length);
                if (read != -1) {
                    instance.update(bArr, 0, read);
                } else {
                    String hexString = StringUtils.toHexString(instance.digest());
                    CloseUtil.closeQuietly(fileInputStream);
                    return hexString;
                }
            }
        } catch (FileNotFoundException e7) {
            e = e7;
            throw new CosXmlClientException(ClientErrorCode.INVALID_ARGUMENT.getCode(), e);
        } catch (IOException e8) {
            e2 = e8;
            throw new CosXmlClientException(ClientErrorCode.IO_ERROR.getCode(), e2);
        } catch (NoSuchAlgorithmException e9) {
            e3 = e9;
            throw new CosXmlClientException(ClientErrorCode.INTERNAL_ERROR.getCode(), e3);
        } catch (Throwable th3) {
            th = th3;
            fileInputStream2 = fileInputStream;
            CloseUtil.closeQuietly(fileInputStream2);
            throw th;
        }
    }

    public static String getSha1(String str) throws CosXmlClientException {
        try {
            return StringUtils.toHexString(MessageDigest.getInstance("SHA-1").digest(str.getBytes(Charset.forName("UTF-8"))));
        } catch (NoSuchAlgorithmException e) {
            throw new CosXmlClientException(ClientErrorCode.INTERNAL_ERROR.getCode(), e);
        }
    }
}
