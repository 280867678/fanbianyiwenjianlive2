package tencent.p562rb;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.util.Log;
import android.util.TypedValue;
import androidx.core.content.FileProvider;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.shuyu.gsyvideoplayer.utils.NeuQuant;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import net.lucode.hackware.magicindicator.MagicIndicator;
import tencent.p037ah.LaiLiaoApi;
import tencent.p049at.Charsets;
import tencent.p064bd.IgnoreSSLSocketClient;
import tencent.p127dc.C1549q;
import tencent.p258hh.LSJApi;
import tencent.p332jt.AbstractC2790h0;
import tencent.p332jt.MediaType;
import tencent.p332jt.OkHttpClient;
import tencent.p444nh.LSJImageCryptUtils;
import tencent.p444nh.LSJUtil;
import tencent.p461o3.AbstractApplicationC3661k;
import tencent.p578rr.Single;
import tencent.p583s1.outline;
import tencent.p605sn.XJUtil;
import tencent.p655ub.ViewPagerIndicatorExt;
import tencent.p659uf.HXBase64Decoder;
import tencent.p686vb.GsonUtil;
import tencent.p703vs.C5964j;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: tencent.rb.a */
/* loaded from: classes.dex */
public class OkHttpUtils {

    /* renamed from: a */
    public static OkHttpClient f19853a;

    /* renamed from: b */
    public static OkHttpClient f19854b;

    /* renamed from: c */
    public static String f19855c;

    /* renamed from: A */
    public static OkHttpClient m3801A() {
        if (f19854b == null) {
            OkHttpClient.C2775b bVar = new OkHttpClient.C2775b();
            TimeUnit timeUnit = TimeUnit.SECONDS;
            bVar.m7673c(10L, timeUnit);
            bVar.m7672d(10L, timeUnit);
            bVar.m7670f(10L, timeUnit);
            bVar.f12077w = true;
            bVar.m7674b(null);
            f19854b = new OkHttpClient(bVar);
        }
        return f19854b;
    }

    /* renamed from: B */
    public static SSLSocketFactory m3800B() {
        try {
            SSLContext sSLContext = SSLContext.getInstance("SSL");
            sSLContext.init(null, new TrustManager[]{new IgnoreSSLSocketClient()}, new SecureRandom());
            return sSLContext.getSocketFactory();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: D */
    public static /* synthetic */ Single m3798D(LaiLiaoApi aVar, String str, String str2, String str3, String str4, int i, int i2, Object obj) {
        String str5;
        String str6 = null;
        String str7 = (i2 & 1) != 0 ? "Home.videoSearch" : null;
        if ((i2 & 2) != 0) {
            String str8 = C1549q.f7686c;
            C5964j.m2154d(str8, "USER_ID");
            str5 = str8;
        } else {
            str5 = null;
        }
        if ((i2 & 4) != 0) {
            str6 = C1549q.f7687d;
            C5964j.m2154d(str6, "TOKEN");
        }
        return aVar.m9879b(str7, str5, str6, str4, i);
    }

    /* renamed from: E */
    public static /* synthetic */ Single m3797E(LSJApi eVar, int i, String str, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = 30;
        }
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        if ((i4 & 8) != 0) {
            i3 = 1;
        }
        return eVar.m8263a(i, str, i2, i3);
    }

    /* renamed from: F */
    public static byte[] m3796F(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        while (true) {
            int read = inputStream.read(bArr);
            if (-1 == read) {
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr, 0, read);
        }
    }

    /* renamed from: G */
    public static final AbstractC2790h0 m3795G(Object obj) {
        String str;
        C5964j.m2153e(obj, "<this>");
        MediaType c = MediaType.m7568c("Content-Type, application/json");
        try {
            str = LSJUtil.m6739u(GsonUtil.f22560b.m5363h(obj));
        } catch (Exception unused) {
            str = "";
        }
        AbstractC2790h0 c2 = AbstractC2790h0.m7646c(c, str);
        C5964j.m2154d(c2, "create(\n        MediaTyp…erializeNull(this))\n    )");
        return c2;
    }

    /* renamed from: a */
    public static byte[][] m3794a(int i, int i2, byte[] bArr, byte[] bArr2, int i3) {
        int i4;
        MessageDigest messageDigest = MessageDigest.getInstance("md5");
        byte[] bArr3 = new byte[i];
        byte[] bArr4 = new byte[i2];
        byte[][] bArr5 = {bArr3, bArr4};
        if (bArr2 == null) {
            return bArr5;
        }
        byte[] bArr6 = null;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            messageDigest.reset();
            i5++;
            if (i5 > 0) {
                messageDigest.update(bArr6);
            }
            messageDigest.update(bArr2);
            bArr6 = messageDigest.digest();
            for (int i8 = 1; i8 < i3; i8++) {
                messageDigest.reset();
                messageDigest.update(bArr6);
                bArr6 = messageDigest.digest();
            }
            if (i > 0) {
                i4 = 0;
                while (i != 0 && i4 != bArr6.length) {
                    bArr3[i6] = bArr6[i4];
                    i--;
                    i4++;
                    i6++;
                }
            } else {
                i4 = 0;
            }
            if (i2 > 0 && i4 != bArr6.length) {
                while (i2 != 0 && i4 != bArr6.length) {
                    bArr4[i7] = bArr6[i4];
                    i2--;
                    i4++;
                    i7++;
                }
            }
            if (i == 0 && i2 == 0) {
                break;
            }
        }
        for (int i9 = 0; i9 < bArr6.length; i9++) {
            bArr6[i9] = 0;
        }
        return bArr5;
    }

    /* renamed from: b */
    public static byte[][] m3793b(int i, int i2, byte[] bArr, byte[] bArr2, int i3) {
        int i4;
        MessageDigest messageDigest = MessageDigest.getInstance("md5");
        byte[] bArr3 = new byte[i];
        byte[] bArr4 = new byte[i2];
        byte[][] bArr5 = {bArr3, bArr4};
        if (bArr2 == null) {
            return bArr5;
        }
        byte[] bArr6 = null;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            messageDigest.reset();
            i5++;
            if (i5 > 0) {
                messageDigest.update(bArr6);
            }
            messageDigest.update(bArr2);
            bArr6 = messageDigest.digest();
            for (int i8 = 1; i8 < i3; i8++) {
                messageDigest.reset();
                messageDigest.update(bArr6);
                bArr6 = messageDigest.digest();
            }
            if (i > 0) {
                i4 = 0;
                while (i != 0 && i4 != bArr6.length) {
                    bArr3[i6] = bArr6[i4];
                    i--;
                    i4++;
                    i6++;
                }
            } else {
                i4 = 0;
            }
            if (i2 > 0 && i4 != bArr6.length) {
                while (i2 != 0 && i4 != bArr6.length) {
                    bArr4[i7] = bArr6[i4];
                    i2--;
                    i4++;
                    i7++;
                }
            }
            if (i == 0 && i2 == 0) {
                break;
            }
        }
        for (int i9 = 0; i9 < bArr6.length; i9++) {
            bArr6[i9] = 0;
        }
        return bArr5;
    }

    /* renamed from: c */
    public static byte[][] m3792c(int i, int i2, byte[] bArr, byte[] bArr2, int i3) {
        int i4;
        MessageDigest messageDigest = MessageDigest.getInstance("md5");
        byte[] bArr3 = new byte[i];
        byte[] bArr4 = new byte[i2];
        byte[][] bArr5 = {bArr3, bArr4};
        if (bArr2 == null) {
            return bArr5;
        }
        byte[] bArr6 = null;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            messageDigest.reset();
            i5++;
            if (i5 > 0) {
                messageDigest.update(bArr6);
            }
            messageDigest.update(bArr2);
            bArr6 = messageDigest.digest();
            for (int i8 = 1; i8 < i3; i8++) {
                messageDigest.reset();
                messageDigest.update(bArr6);
                bArr6 = messageDigest.digest();
            }
            if (i > 0) {
                i4 = 0;
                while (i != 0 && i4 != bArr6.length) {
                    bArr3[i6] = bArr6[i4];
                    i--;
                    i4++;
                    i6++;
                }
            } else {
                i4 = 0;
            }
            if (i2 > 0 && i4 != bArr6.length) {
                while (i2 != 0 && i4 != bArr6.length) {
                    bArr4[i7] = bArr6[i4];
                    i2--;
                    i4++;
                    i7++;
                }
            }
            if (i == 0 && i2 == 0) {
                break;
            }
        }
        for (int i9 = 0; i9 < bArr6.length; i9++) {
            bArr6[i9] = 0;
        }
        return bArr5;
    }

    /* renamed from: d */
    public static String m3791d(byte[] bArr) {
        String str;
        StringBuilder sb;
        String str2 = "";
        for (byte b : bArr) {
            String hexString = Integer.toHexString(b & 255);
            if (hexString.length() == 1) {
                sb = outline.m3646T(str2);
                str = "0";
            } else {
                sb = new StringBuilder();
                str = str2;
            }
            str2 = outline.m3653M(sb, str, hexString);
        }
        return str2.toUpperCase();
    }

    /* renamed from: e */
    public static byte[][] m3790e(int i, int i2, byte[] bArr, byte[] bArr2, int i3) {
        int i4;
        MessageDigest messageDigest = MessageDigest.getInstance("md5");
        byte[] bArr3 = new byte[i];
        byte[] bArr4 = new byte[i2];
        byte[][] bArr5 = {bArr3, bArr4};
        if (bArr2 == null) {
            return bArr5;
        }
        byte[] bArr6 = null;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            messageDigest.reset();
            i5++;
            if (i5 > 0) {
                messageDigest.update(bArr6);
            }
            messageDigest.update(bArr2);
            bArr6 = messageDigest.digest();
            for (int i8 = 1; i8 < i3; i8++) {
                messageDigest.reset();
                messageDigest.update(bArr6);
                bArr6 = messageDigest.digest();
            }
            if (i > 0) {
                i4 = 0;
                while (i != 0 && i4 != bArr6.length) {
                    bArr3[i6] = bArr6[i4];
                    i--;
                    i4++;
                    i6++;
                }
            } else {
                i4 = 0;
            }
            if (i2 > 0 && i4 != bArr6.length) {
                while (i2 != 0 && i4 != bArr6.length) {
                    bArr4[i7] = bArr6[i4];
                    i2--;
                    i4++;
                    i7++;
                }
            }
            if (i == 0 && i2 == 0) {
                break;
            }
        }
        for (int i9 = 0; i9 < bArr6.length; i9++) {
            bArr6[i9] = 0;
        }
        return bArr5;
    }

    /* renamed from: f */
    public static String m3789f(String str) {
        try {
            byte[] digest = MessageDigest.getInstance("MD5").digest(str.getBytes());
            StringBuilder sb = new StringBuilder();
            for (byte b : digest) {
                String hexString = Integer.toHexString(b & 255);
                if (hexString.length() < 2) {
                    sb.append(0);
                }
                sb.append(hexString);
            }
            return sb.toString();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: g */
    public static byte[][] m3788g(int i, int i2, byte[] bArr, byte[] bArr2, int i3) {
        int i4;
        MessageDigest messageDigest = MessageDigest.getInstance("md5");
        byte[] bArr3 = new byte[i];
        byte[] bArr4 = new byte[i2];
        byte[][] bArr5 = {bArr3, bArr4};
        if (bArr2 == null) {
            return bArr5;
        }
        byte[] bArr6 = null;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            messageDigest.reset();
            i5++;
            if (i5 > 0) {
                messageDigest.update(bArr6);
            }
            messageDigest.update(bArr2);
            bArr6 = messageDigest.digest();
            for (int i8 = 1; i8 < i3; i8++) {
                messageDigest.reset();
                messageDigest.update(bArr6);
                bArr6 = messageDigest.digest();
            }
            if (i > 0) {
                i4 = 0;
                while (i != 0 && i4 != bArr6.length) {
                    bArr3[i6] = bArr6[i4];
                    i--;
                    i4++;
                    i6++;
                }
            } else {
                i4 = 0;
            }
            if (i2 > 0 && i4 != bArr6.length) {
                while (i2 != 0 && i4 != bArr6.length) {
                    bArr4[i7] = bArr6[i4];
                    i2--;
                    i4++;
                    i7++;
                }
            }
            if (i == 0 && i2 == 0) {
                break;
            }
        }
        for (int i9 = 0; i9 < bArr6.length; i9++) {
            bArr6[i9] = 0;
        }
        return bArr5;
    }

    /* renamed from: h */
    public static byte[][] m3787h(int i, int i2, byte[] bArr, byte[] bArr2, int i3) {
        int i4;
        MessageDigest messageDigest = MessageDigest.getInstance("md5");
        byte[] bArr3 = new byte[i];
        byte[] bArr4 = new byte[i2];
        byte[][] bArr5 = {bArr3, bArr4};
        if (bArr2 == null) {
            return bArr5;
        }
        byte[] bArr6 = null;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            messageDigest.reset();
            i5++;
            if (i5 > 0) {
                messageDigest.update(bArr6);
            }
            messageDigest.update(bArr2);
            bArr6 = messageDigest.digest();
            for (int i8 = 1; i8 < i3; i8++) {
                messageDigest.reset();
                messageDigest.update(bArr6);
                bArr6 = messageDigest.digest();
            }
            if (i > 0) {
                i4 = 0;
                while (i != 0 && i4 != bArr6.length) {
                    bArr3[i6] = bArr6[i4];
                    i--;
                    i4++;
                    i6++;
                }
            } else {
                i4 = 0;
            }
            if (i2 > 0 && i4 != bArr6.length) {
                while (i2 != 0 && i4 != bArr6.length) {
                    bArr4[i7] = bArr6[i4];
                    i2--;
                    i4++;
                    i7++;
                }
            }
            if (i == 0 && i2 == 0) {
                break;
            }
        }
        for (int i9 = 0; i9 < bArr6.length; i9++) {
            bArr6[i9] = 0;
        }
        return bArr5;
    }

    /* renamed from: i */
    public static String m3786i(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer();
        for (byte b : bArr) {
            String hexString = Integer.toHexString(b & 255);
            if (hexString.length() == 1) {
                stringBuffer.append("0");
            }
            stringBuffer.append(hexString);
        }
        return stringBuffer.toString();
    }

    /* renamed from: j */
    public static final void m3785j(MagicIndicator magicIndicator, ViewPager2 viewPager2) {
        C5964j.m2153e(magicIndicator, "<this>");
        C5964j.m2153e(viewPager2, "viewPager");
        viewPager2.registerOnPageChangeCallback(new ViewPagerIndicatorExt(magicIndicator));
    }

    /* renamed from: k */
    public static String m3784k() {
        StringBuilder sb = new StringBuilder();
        try {
            NetworkInterface byName = NetworkInterface.getByName("eth1");
            if (byName == null) {
                byName = NetworkInterface.getByName("wlan0");
            }
            if (byName == null) {
                return "";
            }
            byte[] hardwareAddress = byName.getHardwareAddress();
            int length = hardwareAddress.length;
            for (int i = 0; i < length; i++) {
                sb.append(String.format("%02X:", Byte.valueOf(hardwareAddress[i])));
            }
            if (sb.length() > 0) {
                sb.deleteCharAt(sb.length() - 1);
            }
            return sb.toString();
        } catch (SocketException e) {
            e.printStackTrace();
            return "";
        }
    }

    /* renamed from: l */
    public static String m3783l(String str) {
        byte[] bArr;
        byte[] bytes = "1dF%Uj$OQ7j8p6H6".getBytes();
        char[] cArr = HXBase64Decoder.f21378c;
        byte[] bArr2 = null;
        try {
            bArr = str.getBytes("UTF-8");
        } catch (UnsupportedEncodingException unused) {
            bArr = null;
        }
        HXBase64Decoder aVar = new HXBase64Decoder(new ByteArrayInputStream(bArr));
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream((int) (bArr.length * 0.67d));
        try {
            byte[] bArr3 = new byte[RecyclerView.AbstractC0155d0.FLAG_APPEARED_IN_PRE_LAYOUT];
            while (true) {
                int read = aVar.read(bArr3);
                if (read == -1) {
                    break;
                }
                byteArrayOutputStream.write(bArr3, 0, read);
            }
            byteArrayOutputStream.close();
            bArr2 = byteArrayOutputStream.toByteArray();
        } catch (IOException unused2) {
        }
        SecretKeySpec secretKeySpec = new SecretKeySpec(bytes, "AES");
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(2, secretKeySpec, new IvParameterSpec(bytes));
        return new String(cipher.doFinal(bArr2), StandardCharsets.UTF_8);
    }

    /* renamed from: m */
    public static String m3782m(String str) {
        try {
            Charset charset = Charsets.f5648a;
            SecretKeySpec secretKeySpec = new SecretKeySpec("625222f9149e961d".getBytes(charset), "AES");
            IvParameterSpec ivParameterSpec = new IvParameterSpec("5efdtf6060e2o330".getBytes(charset));
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(2, secretKeySpec, ivParameterSpec);
            String upperCase = str.toUpperCase();
            int length = upperCase.length() / 2;
            char[] charArray = upperCase.toCharArray();
            byte[] bArr = new byte[length];
            for (int i = 0; i < length; i++) {
                int i2 = i * 2;
                bArr[i] = (byte) ((((byte) "0123456789ABCDEF".indexOf(charArray[i2])) << 4) | ((byte) "0123456789ABCDEF".indexOf(charArray[i2 + 1])));
            }
            return new String(cipher.doFinal(bArr), "utf-8");
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    /* renamed from: n */
    public static String m3781n(String str, String str2) {
        byte[] bArr;
        if (str != null) {
            try {
                int length = str.length();
                if (length % 2 != 1) {
                    int i = length / 2;
                    bArr = new byte[i];
                    for (int i2 = 0; i2 != i; i2++) {
                        int i3 = i2 * 2;
                        bArr[i2] = (byte) Integer.parseInt(str.substring(i3, i3 + 2), 16);
                    }
                    byte[] copyOfRange = Arrays.copyOfRange(bArr, 0, 16);
                    byte[] copyOfRange2 = Arrays.copyOfRange(bArr, 16, bArr.length);
                    byte[][] e = m3790e(32, 16, null, str2.getBytes("UTF-8"), 0);
                    IvParameterSpec ivParameterSpec = new IvParameterSpec(copyOfRange);
                    SecretKeySpec secretKeySpec = new SecretKeySpec(e[0], "AES");
                    Cipher cipher = Cipher.getInstance("AES/CFB/NoPadding");
                    cipher.init(2, secretKeySpec, ivParameterSpec);
                    return new String(cipher.doFinal(copyOfRange2), "UTF-8");
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                return null;
            }
        }
        bArr = null;
        byte[] copyOfRange3 = Arrays.copyOfRange(bArr, 0, 16);
        byte[] copyOfRange22 = Arrays.copyOfRange(bArr, 16, bArr.length);
        byte[][] e3 = m3790e(32, 16, null, str2.getBytes("UTF-8"), 0);
        IvParameterSpec ivParameterSpec2 = new IvParameterSpec(copyOfRange3);
        SecretKeySpec secretKeySpec2 = new SecretKeySpec(e3[0], "AES");
        Cipher cipher2 = Cipher.getInstance("AES/CFB/NoPadding");
        cipher2.init(2, secretKeySpec2, ivParameterSpec2);
        return new String(cipher2.doFinal(copyOfRange22), "UTF-8");
    }

    /* renamed from: o */
    public static byte[] m3780o(byte[] bArr) {
        byte[] bArr2;
        try {
            String str = new String(bArr);
            int length = str.length();
            if (length % 2 == 1) {
                bArr2 = null;
            } else {
                int i = length / 2;
                bArr2 = new byte[i];
                for (int i2 = 0; i2 != i; i2++) {
                    int i3 = i2 * 2;
                    bArr2[i2] = (byte) Integer.parseInt(str.substring(i3, i3 + 2), 16);
                }
            }
            if (bArr2 == null || bArr2.length <= 0) {
                Log.e("TAG", "----encrypt_data--->");
                return null;
            }
            byte[] copyOfRange = Arrays.copyOfRange(bArr2, 0, 16);
            byte[] copyOfRange2 = Arrays.copyOfRange(bArr2, 16, bArr2.length);
            byte[][] a = m3794a(32, 16, null, "e79465cfbbimgkcusimcuekd3b066a6e".getBytes("UTF-8"), 0);
            IvParameterSpec ivParameterSpec = new IvParameterSpec(copyOfRange);
            SecretKeySpec secretKeySpec = new SecretKeySpec(a[0], "AES");
            Cipher cipher = Cipher.getInstance("AES/CFB/NoPadding");
            cipher.init(2, secretKeySpec, ivParameterSpec);
            return cipher.doFinal(copyOfRange2);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: p */
    public static byte[] m3779p(byte[] bArr) {
        int length = bArr.length - 2;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, bArr.length - length, bArr2, 0, length);
        byte[] bArr3 = new byte[4];
        System.arraycopy(bArr2, length - 4, bArr3, 0, 4);
        byte[] bArr4 = {bArr3[3], bArr3[2], bArr3[1], bArr3[0]};
        int i = ((bArr4[0] & NeuQuant.maxnetpos) << 24) + ((bArr4[1] & NeuQuant.maxnetpos) << 16) + ((bArr4[2] & NeuQuant.maxnetpos) << 8) + (bArr4[3] & NeuQuant.maxnetpos);
        byte[] bArr5 = new byte[i];
        System.arraycopy(bArr2, 0, bArr5, 0, i);
        int[] iArr = {85, 106, 159, 3, 161, 63, 142, IjkMediaMeta.FF_PROFILE_H264_HIGH_444, 236, 251, 248, 69};
        for (int i2 = 0; i2 < i; i2++) {
            bArr5[i2] = (byte) ((bArr[i2 + 2] ^ iArr[i2 % 12]) + 186);
        }
        int i3 = length - (i + 4);
        int i4 = i + i3;
        byte[] bArr6 = new byte[i4];
        System.arraycopy(bArr2, i, bArr6, 0, i3);
        byte[] bArr7 = new byte[i + i4];
        System.arraycopy(bArr5, 0, bArr7, 0, i);
        System.arraycopy(bArr6, 0, bArr7, i, i4);
        return bArr7;
    }

    /* renamed from: q */
    public static byte[] m3778q(InputStream inputStream) {
        byte[] bArr = new byte[100];
        int read = inputStream.read(bArr);
        while (read < 100 && read != -1) {
            int read2 = inputStream.read(bArr, read, 100 - read);
            if (read2 != -1) {
                read += read2;
            } else {
                throw new IllegalStateException();
            }
        }
        byte[] bArr2 = LSJImageCryptUtils.f14872c;
        boolean z = true;
        if (bArr2[1] == bArr[1] && bArr2[2] == bArr[2] && bArr2[3] == bArr[3] && bArr2[4] == bArr[4] && bArr2[5] == bArr[5] && bArr2[6] == bArr[6] && bArr2[7] == bArr[7]) {
            Log.e("解密--->", "---->png");
        } else {
            byte[] bArr3 = LSJImageCryptUtils.f14870a;
            if (bArr3[0] == bArr[0] && bArr3[1] == bArr[1] && bArr3[2] == bArr[2]) {
                Log.e("解密--->", "---->gif");
            } else {
                byte[] bArr4 = LSJImageCryptUtils.f14871b;
                if (!(bArr4[0] == bArr[0] && bArr4[1] == bArr[1] && bArr4[2] == bArr[2])) {
                    z = false;
                }
                if (z) {
                    Log.e("解密--->", "---->jpg");
                } else {
                    byte[] bArr5 = new byte[100];
                    byte[] bytes = "2020-zq3-888".getBytes();
                    for (int i = 0; i < 100; i++) {
                        bArr5[i] = (byte) (bArr[i] ^ bytes[i % bytes.length]);
                    }
                    bArr = bArr5;
                }
            }
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(bArr, 0, 100);
        while (true) {
            int read3 = inputStream.read(bArr);
            if (read3 == -1) {
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr, 0, read3);
        }
    }

    /* renamed from: r */
    public static final float m3777r(float f) {
        return TypedValue.applyDimension(1, f, Resources.getSystem().getDisplayMetrics());
    }

    /* renamed from: s */
    public static String m3776s(String str) {
        try {
            Charset charset = Charsets.f5648a;
            SecretKeySpec secretKeySpec = new SecretKeySpec("625222f9149e961d".getBytes(charset), "AES");
            IvParameterSpec ivParameterSpec = new IvParameterSpec("5efdtf6060e2o330".getBytes(charset));
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(1, secretKeySpec, ivParameterSpec);
            byte[] doFinal = cipher.doFinal(str.getBytes(charset));
            StringBuilder sb = new StringBuilder();
            for (byte b : doFinal) {
                String hexString = Integer.toHexString(b & 255);
                if (hexString.length() < 2) {
                    sb.append("0");
                }
                sb.append(hexString);
            }
            return sb.toString();
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    /* renamed from: x */
    public static String m3771x() {
        StringBuilder sb = new StringBuilder();
        try {
            AbstractApplicationC3661k kVar = AbstractApplicationC3661k.f15444c;
            sb.append(XJUtil.m3452z(20));
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
            AbstractApplicationC3661k kVar2 = AbstractApplicationC3661k.f15444c;
            sb.append(m3784k().replace(":", ""));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        if (sb.length() <= 0) {
            sb.append(UUID.randomUUID().toString().replace("-", ""));
            sb.append(System.currentTimeMillis());
        }
        return m3789f(sb.toString());
    }

    /* renamed from: y */
    public static Intent m3770y(Context context, String str) {
        File file = new File(str);
        try {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.addFlags(268435456);
            Uri b = FileProvider.m12328a(context, "com.qq.ssw6.file.provider").mo12325b(file);
            intent.addFlags(1);
            intent.setDataAndType(b, "application/vnd.android.package-archive");
            return intent;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: z */
    public static final float m3769z(int i) {
        return m3777r(i);
    }
}
