package com.ali.auth.third.core.rpc;

import android.text.TextUtils;
import com.ali.auth.third.core.config.Environment;
import com.ali.auth.third.core.context.KernelContext;
import com.ali.auth.third.core.model.InternalSession;
import com.ali.auth.third.core.rpc.a.a;
import com.ali.auth.third.core.rpc.protocol.RpcException;
import com.ali.auth.third.core.service.impl.CredentialManager;
import com.ali.auth.third.core.trace.SDKLogger;
import com.ali.auth.third.core.util.IOUtils;
import com.ali.auth.third.core.util.RSAKey;
import com.ali.auth.third.core.util.Rsa;
import com.pgl.sys.ces.out.ISdkLite;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class b extends a {

    /* renamed from: a  reason: collision with root package name */
    private static final String f981a = "b";

    private static String a(InputStream inputStream, String str) {
        String str2;
        JSONException e2;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        while (true) {
            str2 = null;
            try {
                try {
                    int read = inputStream.read(bArr);
                    if (read == -1) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, read);
                } catch (JSONException e3) {
                    e2 = e3;
                }
            } catch (Exception e4) {
                e4.printStackTrace();
                throw new RpcException(m129("涛廀줪\uffdf涂廊줬ﾔ淕廀줬ﾍ涚廗").intern());
            }
        }
        String str3 = new String(byteArrayOutputStream.toByteArray(), str);
        try {
            String a2 = com.ali.auth.third.core.rpc.protocol.b.a();
            String str4 = f981a;
            SDKLogger.e(str4, m129("涇廄줩\uffdf涇廀줭ﾏ涚廋줭ﾚ淕庘쥾").intern() + str3);
            String b2 = a.a().b(str3, a2);
            String str5 = f981a;
            SDKLogger.e(str5, m129("涑廀줽ﾍ涌廕줪\uffdf涒廄줪ﾚ涂廄줧\uffdf涇廀줭ﾏ涚廋줭ﾚ淈").intern() + b2);
            JSONObject jSONObject = new JSONObject(b2);
            int i2 = jSONObject.getInt(m129("涇廀줭ﾊ涙廑줍ﾋ涔廑줫ﾌ").intern());
            if (i2 == 1000) {
                return jSONObject.getString(m129("涇廀줭ﾊ涙廑").intern());
            }
            throw new RpcException(Integer.valueOf(i2), m129("涘廀줳ﾐ").intern());
        } catch (JSONException e5) {
            e2 = e5;
            str2 = str3;
            StringBuilder sb = new StringBuilder();
            sb.append(m129("涇廀줭ﾏ涚廋줭ﾚ淕庅쥣").intern());
            sb.append(str2);
            sb.append(m129("淏").intern());
            sb.append(e2);
            throw new RpcException((Integer) 10, sb.toString() == null ? "" : e2.getMessage());
        }
    }

    public static String a(String str, String str2) {
        String rsaPubkey = RSAKey.getRsaPubkey();
        if (!TextUtils.isEmpty(rsaPubkey)) {
            String encrypt = Rsa.encrypt(str, rsaPubkey);
            String str3 = null;
            try {
                str3 = a.a().a(str2, str);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            return String.format(Locale.getDefault(), m129("淐底쥦ﾧ淐廖쥻ￏ淍廽쥻ﾌ").intern(), Integer.valueOf(encrypt.length()), encrypt, Integer.valueOf(str3.length()), str3);
        }
        throw new IllegalArgumentException(m129("涒廀줪\uffdf涇廖줿\uffdf涓廗줱ﾒ淕廖줻ﾍ涃廀줬\uffdf涓廄줷ﾓ涐廁쥿\uffde淔").intern());
    }

    public static String a(String str, String str2, String str3) {
        Throwable th;
        HttpURLConnection httpURLConnection;
        SDKLogger.d(f981a, m129("涅廊줭ﾋ淕廑줿ﾍ涒廀줪\uffdf淈庅").intern() + str + m129("淕廕줿ﾍ涔廈줭").intern() + str3);
        OutputStreamWriter outputStreamWriter = null;
        try {
            httpURLConnection = (HttpURLConnection) (KernelContext.getEnvironment() == Environment.PRE ? new URL(m129("涝廑줪ﾏ淏床쥱ﾗ涏庋줮ﾍ涐庋줪ﾝ涀廖줻ﾍ涒廒쥰ﾋ涔廊줼ﾞ涚庋줰ﾚ涁床줹ﾈ淛廁줱").intern()).openConnection() : KernelContext.getEnvironment() == Environment.TEST ? new URL(m129("涝廑줪ﾏ淏床쥱ﾗ涏庋줪ﾝ涀廖줻ﾍ涒廒쥰ﾋ涔廊줼ﾞ涚庋줰ﾚ涁床줹ﾈ淛廁줱").intern()).openConnection() : new URL(m129("涝廑줪ﾏ涆废쥱\uffd0涘廂줩\uffd1涘庋줪ﾞ涚廇줿ﾐ淛廆줱ﾒ淚廂줩\uffd1涑廊").intern()).openConnection());
            try {
                httpURLConnection.setDoInput(true);
                httpURLConnection.setDoOutput(true);
                httpURLConnection.setRequestMethod(m129("涥廪줍ﾫ").intern());
                httpURLConnection.setUseCaches(false);
                httpURLConnection.setRequestProperty(m129("涶廊줰ﾋ涐廋줪ￒ涡廜줮ﾚ").intern(), m129("涔廕줮ﾓ涜廆줿ﾋ涜廊줰\uffd0涍庈줩ﾈ涂庈줸ﾐ涇廈쥳ﾊ涇廉줻ﾑ涖廊줺ﾚ涑").intern());
                httpURLConnection.setConnectTimeout(15000);
                httpURLConnection.setReadTimeout(15000);
                InternalSession internalSession = CredentialManager.INSTANCE.getInternalSession();
                if (internalSession.user != null && !TextUtils.isEmpty(internalSession.user.userId)) {
                    httpURLConnection.setRequestProperty(m129("涀廖줻ﾍ涜廁").intern(), internalSession.user.userId);
                }
                OutputStreamWriter outputStreamWriter2 = new OutputStreamWriter(httpURLConnection.getOutputStream());
                try {
                    outputStreamWriter2.write(b(str, str2, str3));
                    outputStreamWriter2.flush();
                    a.a(httpURLConnection.getResponseCode());
                    String a2 = a(httpURLConnection.getInputStream(), a.a(httpURLConnection.getContentType()));
                    IOUtils.closeQuietly(outputStreamWriter2);
                    if (httpURLConnection != null) {
                        try {
                            httpURLConnection.disconnect();
                        } catch (Exception unused) {
                        }
                    }
                    return a2;
                } catch (Throwable th2) {
                    th = th2;
                    outputStreamWriter = outputStreamWriter2;
                    try {
                        throw new RuntimeException(th);
                    } catch (Throwable th3) {
                        IOUtils.closeQuietly(outputStreamWriter);
                        if (httpURLConnection != null) {
                            try {
                                httpURLConnection.disconnect();
                            } catch (Exception unused2) {
                            }
                        }
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Throwable th5) {
            th = th5;
            httpURLConnection = null;
        }
    }

    public static String b(String str, String str2, String str3) {
        String intern = m129("淓").intern();
        String a2 = com.ali.auth.third.core.rpc.protocol.a.a(16);
        com.ali.auth.third.core.rpc.protocol.b.a(a2);
        try {
            StringBuilder sb = new StringBuilder();
            sb.append(m129("涜廁쥣ￎ淓").intern());
            sb.append(m129("涔廕줷ﾱ涔廈줻ￂ").intern() + str + intern);
            sb.append(m129("涔廕줷ﾩ涐廗줭ﾖ涚廋쥣").intern() + str2 + intern);
            StringBuilder sb2 = new StringBuilder();
            sb2.append(m129("涇廀줯ﾊ涐廖줪ﾻ涔廑줿ￂ").intern());
            sb2.append(URLEncoder.encode(a(a2, str3), m129("涠廱줘ￒ淍").intern()));
            sb.append(sb2.toString());
            sb.append(m129("淓廖줧ﾒ涡廜줮ﾚ淈廤줛ﾬ").intern());
            return sb.toString();
        } catch (UnsupportedEncodingException e2) {
            SDKLogger.e(f981a, e2.getMessage());
            throw new RuntimeException(e2);
        }
    }

    /* renamed from: ٌٌٌٍٍٍََُُِِّّّْْٜٕٜٖٕٕٓٓٚٔٙٗٚٔٙٛٞٛٛٗٗٔٔ  reason: not valid java name and contains not printable characters */
    private static int m128(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1964342102;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٌَُِِِِِْْْٖٕٟٖ٘ٔٔٛٔٞٝٚٓٙٛٚٗٚٓٞٝٙٝٞٞٛ  reason: not valid java name and contains not printable characters */
    private static String m129(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 28149));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 24229));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 51550));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }
}
