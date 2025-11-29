package com.fanchen.imovie.retrofit.coverter;

import com.fanchen.imovie.util.StreamUtil;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.zip.GZIPInputStream;
import okhttp3.ResponseBody;
import retrofit2.Converter;
import retrofit2.Retrofit;

/* loaded from: classes.dex */
public class StringResponseConverter implements Converter<ResponseBody, Object> {

    /* renamed from: a */
    public Retrofit f12857a;

    public StringResponseConverter() {
    }

    /* renamed from: a */
    public Object mo31540a(String str) throws IOException {
        return str;
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: a */
    public Object convert(ResponseBody responseBody) throws IOException {
        String str;
        String str2;
        if (responseBody != null) {
            byte[] b = responseBody.m3099b();
            if (b != null) {
                try {
                    if (b.length != 0) {
                        try {
                            String a = mo31541a();
                            if (m31537b(b)) {
                                byte[] a2 = m31538a(b);
                                if (a2 == null || a2.length <= 0) {
                                    str2 = new String(b, a);
                                } else {
                                    str = new String(a2, a);
                                    responseBody.close();
                                    return mo31540a(str);
                                }
                            } else {
                                str2 = new String(b, a);
                            }
                            str = str2;
                            responseBody.close();
                            return mo31540a(str);
                        } catch (UnsupportedEncodingException e) {
                            e.printStackTrace();
                            throw new IOException("charset is not supported.");
                        }
                    }
                } catch (Throwable th) {
                    responseBody.close();
                    throw th;
                }
            }
            throw new IOException("response body is empty");
        }
        throw new IOException("response body is empty");
    }

    /* renamed from: a */
    public String mo31541a() {
        return "UTF-8";
    }

    /* renamed from: b */
    public final boolean m31537b(byte[] bArr) {
        if (bArr != null && bArr.length >= 2) {
            if ((((bArr[1] & 255) << 8) | (bArr[0] & 255)) == 35615) {
                return true;
            }
        }
        return false;
    }

    public StringResponseConverter(Retrofit retrofit) {
        this.f12857a = retrofit;
    }

    /* renamed from: a */
    public byte[] m31538a(byte[] bArr) {
        try {
            return StreamUtil.m31507a(new GZIPInputStream(new ByteArrayInputStream(bArr)));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
