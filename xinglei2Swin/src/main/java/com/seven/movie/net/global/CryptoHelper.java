package com.seven.movie.net.global;

import com.alipay.sdk.sys.a;
import com.common.use.util.EncodeUtils;
import com.common.use.util.EncryptUtils;
import com.common.use.util.Md5Utils;
import com.common.use.util.StringUtils;
import com.seven.movie.commonsdk.utils.RSAUtils;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.net.transfer.ServiceTransfer;
import java.math.BigInteger;
import java.util.UUID;
import javax.crypto.spec.IvParameterSpec;
import timber.log.Timber;
import timber.log.Timber.Tree;

public class CryptoHelper {
    private String appKey;
    private String iv;
    public long mServerTime;
    private int mTerminal;
    private String publicKey;
    private String temp;

    public CryptoHelper() {
        this.appKey = "a70f318a787706d612b83336acd4f297";
        this.publicKey = "919b6b41f2814f25b5e5fb7c64b03d67602dc07001e5d42aff525c743fdf8434a8b751a7849d5dafb3c3cda4309d739bbb86702214c110a4a431df6f3b8374fd";
        this.temp = "1f5cec6336a772cadf5e887eb1c9fea2675393c0986796f7628a72157b02643a9968518ee54f8171fcb074aa4bd75becc2284028c59c3a8a900d976760823105017beae3a3a1a31be16a18c0892fc1c9e05657ff16ad9c9e7888a6ce9a6fadde73ba4da0ec87a84267ed518da60978dbab3b97641c0f80f3385bf38873d35565";
        this.iv = "a396202596eacb41";
        this.mTerminal = 2;
        this.appKey = ServiceTransfer.getInstance().getAppKey();
    }

    public CryptoHelper(long j) {
        this.appKey = "a70f318a787706d612b83336acd4f297";
        this.publicKey = "919b6b41f2814f25b5e5fb7c64b03d67602dc07001e5d42aff525c743fdf8434a8b751a7849d5dafb3c3cda4309d739bbb86702214c110a4a431df6f3b8374fd";
        this.temp = "1f5cec6336a772cadf5e887eb1c9fea2675393c0986796f7628a72157b02643a9968518ee54f8171fcb074aa4bd75becc2284028c59c3a8a900d976760823105017beae3a3a1a31be16a18c0892fc1c9e05657ff16ad9c9e7888a6ce9a6fadde73ba4da0ec87a84267ed518da60978dbab3b97641c0f80f3385bf38873d35565";
        this.iv = "a396202596eacb41";
        this.mTerminal = 2;
        this.appKey = ServiceTransfer.getInstance().getAppKey();
        this.mServerTime = j;
    }

    public CryptoHelper(long j, String str) {
        this.appKey = "a70f318a787706d612b83336acd4f297";
        this.publicKey = "919b6b41f2814f25b5e5fb7c64b03d67602dc07001e5d42aff525c743fdf8434a8b751a7849d5dafb3c3cda4309d739bbb86702214c110a4a431df6f3b8374fd";
        this.temp = "1f5cec6336a772cadf5e887eb1c9fea2675393c0986796f7628a72157b02643a9968518ee54f8171fcb074aa4bd75becc2284028c59c3a8a900d976760823105017beae3a3a1a31be16a18c0892fc1c9e05657ff16ad9c9e7888a6ce9a6fadde73ba4da0ec87a84267ed518da60978dbab3b97641c0f80f3385bf38873d35565";
        this.iv = "a396202596eacb41";
        this.mTerminal = 2;
        this.mServerTime = j;
        this.appKey = str;
    }

    public String getKey() {
        String uuid = UUID.randomUUID().toString();
        String valueOf = String.valueOf(this.mServerTime);
        valueOf = valueOf.substring(valueOf.length() - 6, valueOf.length());
        uuid = uuid.substring(0, 10);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(valueOf);
        stringBuilder.append(uuid);
        return stringBuilder.toString();
    }

    public String cryptoBody(String str, String str2) {
        Tree tag = Timber.tag("TTT");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("cryptoBody key:");
        stringBuilder.append(str2);
        stringBuilder.append(" iv:");
        stringBuilder.append(this.iv);
        tag.i(stringBuilder.toString(), new Object[0]);
        return EncodeUtils.base64Encode2String(EncryptUtils.encryptAES(str.getBytes(), str2.getBytes(), "AES/CBC/PKCS7Padding", this.iv.getBytes()));
    }

    public String decryptBody(String str, String str2) {
        Tree tag = Timber.tag("TTT");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("decryptBody key:");
        stringBuilder.append(str2);
        stringBuilder.append(" iv:");
        stringBuilder.append(this.iv);
        stringBuilder.append(" body:");
        stringBuilder.append(str);
        tag.i(stringBuilder.toString(), new Object[0]);
        return new String(EncryptUtils.decryptAES(EncodeUtils.base64Decode(str), str2.getBytes(), "AES/CBC/PKCS7Padding", this.iv.getBytes()));
    }

    public String decryptBody(String str, String str2, IvParameterSpec ivParameterSpec) {
        Tree tag = Timber.tag("TTT");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("decryptBody key:");
        stringBuilder.append(str2);
        stringBuilder.append(" iv:");
        stringBuilder.append(ivParameterSpec);
        stringBuilder.append("body:");
        stringBuilder.append(str);
        tag.i(stringBuilder.toString(), new Object[0]);
        return new String(EncryptUtils.decryptAES(EncodeUtils.base64Decode(str), str2.getBytes(), "AES/CBC/PKCS7Padding", ivParameterSpec.getIV()));
    }

    public String decryptBodyWithIV(String str, String str2) {
        return new String(EncryptUtils.decryptAES(EncodeUtils.base64Decode(str), str2.getBytes(), "AES/CBC/PKCS7Padding", new IvParameterSpec(str2.getBytes()).getIV()));
    }

    public String cryptoAESKey(String str) {
        try {
            return EncodeUtils.base64Encode2String(new RSAUtils(1024).encode(str.getBytes(), new BigInteger(this.publicKey, 16), new BigInteger(this.temp, 16)));
        } catch (String str2) {
            str2.printStackTrace();
            return "";
        } catch (String str22) {
            str22.printStackTrace();
            return "";
        }
    }

    public String decryptoAESKey(String str, String str2) {
        try {
            return new String(EncodeUtils.base64Decode(new RSAUtils(1024).decode(str2.getBytes(), new BigInteger(str, 16), new BigInteger(this.temp, 16))), "UTF-8");
        } catch (String str3) {
            str3.printStackTrace();
            return "";
        } catch (String str32) {
            str32.printStackTrace();
            return "";
        }
    }

    public String signImplData(String str, String str2) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(str);
        str = a.b;
        stringBuffer.append(str);
        stringBuffer.append(this.mServerTime);
        stringBuffer.append(str);
        stringBuffer.append(this.mTerminal);
        stringBuffer.append(str);
        stringBuffer.append(str2);
        stringBuffer.append(str);
        stringBuffer.append(this.appKey);
        str = Timber.tag("TTT");
        str2 = new StringBuilder();
        str2.append("sign:");
        str2.append(stringBuffer.toString());
        str.i(str2.toString(), new Object[0]);
        return Md5Utils.MD5(stringBuffer.toString());
    }

    public String signImplPromotionData(String str) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(SessionManager.getDefault().getUserId());
        String str2 = a.b;
        stringBuffer.append(str2);
        stringBuffer.append(ServiceTransfer.getInstance().getMerchantId());
        stringBuffer.append(str2);
        stringBuffer.append(this.mServerTime);
        stringBuffer.append(str2);
        if (StringUtils.isNotEmpty(str)) {
            stringBuffer.append(str);
            stringBuffer.append(str2);
        }
        stringBuffer.append(this.appKey);
        str = Timber.tag("TTT");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("sign:");
        stringBuilder.append(stringBuffer.toString());
        str.i(stringBuilder.toString(), new Object[0]);
        return Md5Utils.MD5(stringBuffer.toString());
    }
}
