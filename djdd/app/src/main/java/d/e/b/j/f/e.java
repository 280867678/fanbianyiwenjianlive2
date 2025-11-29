package d.e.b.j.f;

import android.text.TextUtils;
import d.e.b.j.f.a;
import java.util.ArrayList;
import java.util.List;

/* compiled from: HttpParser.java */
/* loaded from: classes.dex */
public class e {
    public static final String TAG = "HttpParser";

    /* renamed from: g  reason: collision with root package name */
    private static final String f8181g = "Range: bytes=";

    /* renamed from: h  reason: collision with root package name */
    private static final String f8182h = "Range: bytes=0-";

    /* renamed from: i  reason: collision with root package name */
    private static final String f8183i = "Content-Range: bytes ";

    /* renamed from: j  reason: collision with root package name */
    private static final String f8184j = "Content-Length: ";

    /* renamed from: k  reason: collision with root package name */
    private static final int f8185k = 10240;

    /* renamed from: a  reason: collision with root package name */
    private byte[] f8186a = new byte[f8185k];

    /* renamed from: b  reason: collision with root package name */
    private int f8187b = 0;

    /* renamed from: c  reason: collision with root package name */
    private int f8188c;

    /* renamed from: d  reason: collision with root package name */
    private String f8189d;

    /* renamed from: e  reason: collision with root package name */
    private int f8190e;

    /* renamed from: f  reason: collision with root package name */
    private String f8191f;

    public e(String str, int i2, String str2, int i3) {
        this.f8188c = -1;
        this.f8189d = str;
        this.f8188c = i2;
        this.f8191f = str2;
        this.f8190e = i3;
    }

    public void a() {
        this.f8186a = new byte[f8185k];
        this.f8187b = 0;
    }

    public byte[] b(byte[] bArr, int i2) {
        List<byte[]> a2 = a(a.HTTP_REQUEST_BEGIN, a.HTTP_BODY_END, bArr, i2);
        if (a2.size() > 0) {
            return a2.get(0);
        }
        List<byte[]> a3 = a(a.HTTP_REQUEST_BEGIN2, a.HTTP_BODY_END, bArr, i2);
        if (a3.size() > 0) {
            return a3.get(0);
        }
        return null;
    }

    public a.C0208a a(String str) {
        return a(str.getBytes());
    }

    public a.C0208a a(byte[] bArr) {
        a.C0208a aVar = new a.C0208a();
        aVar.f8145b = new String(bArr);
        aVar.a();
        aVar.f8145b = aVar.f8145b.replace(this.f8191f, this.f8189d);
        if (this.f8188c == -1) {
            aVar.f8145b = aVar.f8145b.replace(":" + this.f8190e, "");
        } else {
            aVar.f8145b = aVar.f8145b.replace(":" + this.f8190e, ":" + this.f8188c);
        }
        if (!aVar.f8145b.contains(f8181g)) {
            aVar.f8145b = aVar.f8145b.replace(a.HTTP_BODY_END, "\r\nRange: bytes=0-\r\n\r\n");
        }
        try {
            String a2 = f.a(aVar.f8145b, f8181g, "-");
            if (!TextUtils.isEmpty(a2) && TextUtils.isDigitsOnly(a2)) {
                aVar.f8146c = Integer.valueOf(a2).intValue();
            }
            String a3 = f.a(aVar.f8145b, f8182h, "\r\n");
            if (!TextUtils.isEmpty(a3) && TextUtils.isDigitsOnly(a3)) {
                aVar.f8147d = Long.parseLong(a3);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return aVar;
    }

    public a.b a(byte[] bArr, int i2) {
        List<byte[]> a2 = a(a.HTTP_RESPONSE_BEGIN, a.HTTP_BODY_END, bArr, i2);
        if (a2.size() == 0) {
            return null;
        }
        a.b bVar = new a.b();
        bVar.f8148a = a2.get(0);
        String str = new String(bVar.f8148a);
        if (a2.size() == 2) {
            bVar.f8149b = a2.get(1);
        }
        try {
            if (str.contains(f8183i)) {
                String a3 = f.a(str, f8183i, "-");
                if (TextUtils.isDigitsOnly(a3)) {
                    bVar.f8150c = Integer.valueOf(a3).intValue();
                }
                String str2 = f8183i + a3 + "-";
                String a4 = f.a(str, str2, com.github.mjdev.libaums.e.e.separator);
                String a5 = f.a(str, str2 + a4 + com.github.mjdev.libaums.e.e.separator, "\r\n");
                if (TextUtils.isDigitsOnly(a4)) {
                    bVar.f8151d = Integer.valueOf(a4).intValue();
                }
                if (TextUtils.isDigitsOnly(a5)) {
                    bVar.f8152e = Integer.valueOf(a5).intValue();
                }
            } else {
                bVar.f8150c = 0L;
                if (str.contains(f8184j)) {
                    String a6 = f.a(str, f8184j, "\r\n");
                    if (TextUtils.isDigitsOnly(a6)) {
                        bVar.f8151d = Long.parseLong(a6);
                        bVar.f8152e = Long.parseLong(a6);
                    }
                }
            }
            if (str.startsWith("HTTP")) {
                String[] split = str.substring(0, str.indexOf("\r\n")).split(" ");
                if (split.length > 1) {
                    bVar.f8153f = Integer.parseInt(split[1]);
                }
            }
        } catch (Exception unused) {
        }
        return bVar;
    }

    public String a(String str, int i2) {
        return str.replaceAll(f.a(str, f8181g, "-") + "-", i2 + "-");
    }

    private List<byte[]> a(String str, String str2, byte[] bArr, int i2) {
        if (this.f8187b + i2 >= this.f8186a.length) {
            a();
        }
        System.arraycopy(bArr, 0, this.f8186a, this.f8187b, i2);
        this.f8187b += i2;
        ArrayList arrayList = new ArrayList();
        String str3 = new String(this.f8186a);
        if (str3.contains(str) && str3.contains(str2)) {
            int indexOf = str3.indexOf(str, 0);
            byte[] bArr2 = new byte[(str3.indexOf(str2, indexOf) + str2.length()) - indexOf];
            System.arraycopy(this.f8186a, indexOf, bArr2, 0, bArr2.length);
            arrayList.add(bArr2);
            int i3 = this.f8187b;
            if (i3 > bArr2.length) {
                byte[] bArr3 = new byte[i3 - bArr2.length];
                System.arraycopy(this.f8186a, bArr2.length, bArr3, 0, bArr3.length);
                arrayList.add(bArr3);
            }
            a();
        }
        return arrayList;
    }
}
