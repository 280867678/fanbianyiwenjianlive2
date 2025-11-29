package org.apache.http.entity.mime;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import org.apache.http.NameValuePair;
import org.apache.http.entity.ContentType;
import org.apache.http.message.BasicNameValuePair;

/* loaded from: classes3.dex */
public class MultipartEntityBuilder {

    /* renamed from: a */
    public static final char[] f43002a = "-_1234567890abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();

    /* renamed from: b */
    public ContentType f43003b;

    /* renamed from: c */
    public HttpMultipartMode f43004c = HttpMultipartMode.STRICT;

    /* renamed from: d */
    public String f43005d = null;

    /* renamed from: e */
    public Charset f43006e = null;

    /* renamed from: f */
    public List<FormBodyPart> f43007f = null;

    /* renamed from: org.apache.http.entity.mime.MultipartEntityBuilder$1 */
    /* loaded from: classes3.dex */
    static /* synthetic */ class C53131 {

        /* renamed from: a */
        public static final /* synthetic */ int[] f43008a = new int[HttpMultipartMode.values().length];

        static {
            try {
                f43008a[HttpMultipartMode.BROWSER_COMPATIBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f43008a[HttpMultipartMode.RFC6532.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* renamed from: a */
    public MultipartEntityBuilder m1707a(HttpMultipartMode httpMultipartMode) {
        this.f43004c = httpMultipartMode;
        return this;
    }

    /* renamed from: b */
    public final String m1706b() {
        StringBuilder sb = new StringBuilder();
        Random random = new Random();
        int nextInt = random.nextInt(11) + 30;
        for (int i = 0; i < nextInt; i++) {
            char[] cArr = f43002a;
            sb.append(cArr[random.nextInt(cArr.length)]);
        }
        return sb.toString();
    }

    /* renamed from: a */
    public MultipartEntityBuilder m1709a(String str) {
        this.f43005d = str;
        return this;
    }

    /* renamed from: a */
    public MultipartEntityBuilder m1708a(Charset charset) {
        this.f43006e = charset;
        return this;
    }

    /* renamed from: a */
    public MultipartFormEntity m1710a() {
        AbstractMultipartForm abstractMultipartForm;
        ContentType contentType;
        ContentType contentType2;
        String str = this.f43005d;
        if (str == null && (contentType2 = this.f43003b) != null) {
            str = contentType2.m1730c("boundary");
        }
        if (str == null) {
            str = m1706b();
        }
        Charset charset = this.f43006e;
        if (charset == null && (contentType = this.f43003b) != null) {
            charset = contentType.m1734b();
        }
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(new BasicNameValuePair("boundary", str));
        if (charset != null) {
            arrayList.add(new BasicNameValuePair("charset", charset.name()));
        }
        NameValuePair[] nameValuePairArr = (NameValuePair[]) arrayList.toArray(new NameValuePair[arrayList.size()]);
        ContentType contentType3 = this.f43003b;
        ContentType a = contentType3 != null ? contentType3.m1735a(nameValuePairArr) : ContentType.m1739a("multipart/form-data", nameValuePairArr);
        List<FormBodyPart> list = this.f43007f;
        List arrayList2 = list != null ? new ArrayList(list) : Collections.emptyList();
        HttpMultipartMode httpMultipartMode = this.f43004c;
        if (httpMultipartMode == null) {
            httpMultipartMode = HttpMultipartMode.STRICT;
        }
        int i = C53131.f43008a[httpMultipartMode.ordinal()];
        if (i == 1) {
            abstractMultipartForm = new HttpBrowserCompatibleMultipart(charset, str, arrayList2);
        } else if (i != 2) {
            abstractMultipartForm = new HttpStrictMultipart(charset, str, arrayList2);
        } else {
            abstractMultipartForm = new HttpRFC6532Multipart(charset, str, arrayList2);
        }
        return new MultipartFormEntity(abstractMultipartForm, a, abstractMultipartForm.m1719b());
    }
}
