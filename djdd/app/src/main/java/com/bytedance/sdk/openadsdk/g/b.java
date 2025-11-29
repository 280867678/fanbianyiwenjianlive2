package com.bytedance.sdk.openadsdk.g;

import android.text.TextUtils;
import com.heytap.mcssdk.n.d;
import com.pgl.sys.ces.out.ISdkLite;
import d.c.b.a.e.c;
import d.c.b.a.e.m;
import d.c.b.a.e.p;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: MultiPartRequest.java */
/* loaded from: classes.dex */
public class b extends c<String> {

    /* renamed from: e  reason: collision with root package name */
    private p.a<String> f3126e;

    /* renamed from: f  reason: collision with root package name */
    private Map<String, String> f3127f;

    /* renamed from: g  reason: collision with root package name */
    private Map<String, String> f3128g;

    /* renamed from: h  reason: collision with root package name */
    private final String f3129h = m2110("傴铑\ud8eeﾓ傇铇\ud8af").intern() + System.currentTimeMillis();

    /* renamed from: i  reason: collision with root package name */
    private final String f3130i = m2110("僯钴").intern();

    /* renamed from: j  reason: collision with root package name */
    private final String f3131j = m2110("像钓").intern();

    /* renamed from: c  reason: collision with root package name */
    ByteArrayOutputStream f3124c = new ByteArrayOutputStream();

    /* renamed from: d  reason: collision with root package name */
    private final Object f3125d = new Object();

    public b(String str, p.a<String> aVar) {
        super(1, str, aVar);
        this.f3127f = null;
        this.f3128g = null;
        this.f3126e = aVar;
        this.f3127f = new HashMap();
        this.f3128g = new HashMap();
    }

    private void f() throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = this.f3124c;
        byteArrayOutputStream.write((m2110("像钓").intern() + this.f3129h + m2110("僯钴").intern()).getBytes());
    }

    /* renamed from: ًًًٌٌٍََََُُُِِِّّْْْٜٖٜٟٜٟٚٛٚٞٔٝٗٚٗٚٓٚٗ  reason: not valid java name and contains not printable characters */
    private static int m2109(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 700144786;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٌٍِِِّّّّْْْْٕٟٟٟٖٖٔٓٞٝٞٓٓٝٚٝٓٓٛٛٚٝٝٔ  reason: not valid java name and contains not printable characters */
    private static String m2110(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 20706));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 38078));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 55426));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public c<String> a(String str, String str2) {
        this.f3127f.put(str, str2);
        return this;
    }

    public c<String> b(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            this.f3128g.put(str, str2);
        }
        return this;
    }

    @Override // d.c.b.a.e.c
    public byte[] getBody() throws d.c.b.a.f.b {
        FileInputStream fileInputStream;
        Throwable th;
        FileInputStream fileInputStream2;
        Exception e2;
        String intern;
        String intern2;
        String intern3;
        String intern4;
        FileInputStream fileInputStream3;
        String intern5 = m2110("像钓").intern();
        try {
            try {
                DataOutputStream dataOutputStream = new DataOutputStream(this.f3124c);
                Iterator<String> it = this.f3127f.keySet().iterator();
                while (true) {
                    boolean hasNext = it.hasNext();
                    intern = m2110("傷铪\ud8c4ￒ僚").intern();
                    intern2 = m2110("僀").intern();
                    intern3 = m2110("傡铑\ud8ecﾋ傇铐\ud8f6ￒ傦铗\ud8f1ﾏ傍铍\ud8ebﾋ傋铑\ud8ecￅ僂铘\ud8edﾍ傏钓\ud8e6ﾞ傖铟\ud8b9\uffdf傌铟\ud8efﾚ僟钜").intern();
                    intern4 = m2110("僯钴").intern();
                    if (!hasNext) {
                        break;
                    }
                    String next = it.next();
                    f();
                    dataOutputStream.writeBytes(m2110("傡铑\ud8ecﾋ傇铐\ud8f6ￒ傶铇\ud8f2ﾚ僘钞\ud8f6ﾚ傚铊\ud8adﾏ傎铟\ud8ebﾑ僙钞\ud8e1ﾗ傃铌\ud8f1ﾚ傖钃\ud8d7ﾫ傤钓\ud8ba\ufff2僨").intern());
                    dataOutputStream.writeBytes(intern3 + next + intern2 + intern4);
                    dataOutputStream.writeBytes(m2110("傡铑\ud8ecﾋ傇铐\ud8f6ￒ傶铌\ud8e3ﾑ傑铘\ud8e7ﾍ像铻\ud8ecﾜ傍铚\ud8ebﾑ傅钄\ud8a2ￇ傀铗\ud8f6\ufff2僨钳\ud888").intern());
                    dataOutputStream.writeBytes(URLEncoder.encode(this.f3127f.get(next), intern));
                    dataOutputStream.writeBytes(intern4);
                }
                fileInputStream2 = null;
                for (String str : this.f3128g.keySet()) {
                    try {
                        f();
                        File file = new File(this.f3128g.get(str));
                        dataOutputStream.writeBytes(m2110("傡铑\ud8ecﾋ傇铐\ud8f6ￒ傶铇\ud8f2ﾚ僘钞\ud8e3ﾏ傒铒\ud8ebﾜ傃铊\ud8ebﾐ傌钑\ud8edﾜ傖铛\ud8f6ￒ傑铊\ud8f0ﾚ傃铓\ud88f\ufff5").intern());
                        String name = file.getName();
                        dataOutputStream.writeBytes(intern3 + str + m2110("僀钅\ud8a2ﾙ傋铒\ud8e7ﾑ傃铓\ud8e7ￂ僀").intern() + URLEncoder.encode(name, intern) + intern2 + intern4);
                        dataOutputStream.writeBytes(m2110("傡铑\ud8ecﾋ傇铐\ud8f6ￒ傶铌\ud8e3ﾑ傑铘\ud8e7ﾍ像铻\ud8ecﾜ傍铚\ud8ebﾑ傅钄\ud8a2ﾝ傋铐\ud8e3ﾍ傛钳\ud888\ufff2僨").intern());
                        fileInputStream3 = new FileInputStream(file);
                    } catch (Exception e3) {
                        e2 = e3;
                    }
                    try {
                        byte[] bArr = new byte[d.MESSAGE_BASE];
                        while (true) {
                            int read = fileInputStream3.read(bArr);
                            if (read == -1) {
                                break;
                            }
                            this.f3124c.write(bArr, 0, read);
                        }
                        fileInputStream3.close();
                        dataOutputStream.writeBytes(intern4);
                        fileInputStream2 = fileInputStream3;
                    } catch (Exception e4) {
                        e2 = e4;
                        fileInputStream2 = fileInputStream3;
                        e2.printStackTrace();
                        if (fileInputStream2 != null) {
                            try {
                                fileInputStream2.close();
                            } catch (Exception unused) {
                            }
                        }
                        return null;
                    } catch (Throwable th2) {
                        th = th2;
                        fileInputStream = fileInputStream3;
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (Exception unused2) {
                            }
                        }
                        throw th;
                    }
                }
                dataOutputStream.writeBytes(intern4);
                dataOutputStream.writeBytes(intern5 + this.f3129h + intern5 + intern4);
                byte[] byteArray = this.f3124c.toByteArray();
                if (fileInputStream2 != null) {
                    try {
                        fileInputStream2.close();
                    } catch (Exception unused3) {
                    }
                }
                return byteArray;
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception e5) {
            e2 = e5;
            fileInputStream2 = null;
        } catch (Throwable th4) {
            th = th4;
            fileInputStream = null;
        }
    }

    @Override // d.c.b.a.e.c
    public String getBodyContentType() {
        return m2110("傏铋\ud8eeﾋ傋铎\ud8e3ﾍ傖钑\ud8e4ﾐ傐铓\ud8afﾛ傃铊\ud8e3ￄ傀铑\ud8f7ﾑ傆铟\ud8f0ﾆ僟").intern() + this.f3129h;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.c.b.a.e.c
    public p<String> a(m mVar) {
        String str;
        try {
            str = new String(mVar.f7446b, d.c.b.a.d.b.a(mVar.f7447c));
        } catch (UnsupportedEncodingException unused) {
            str = new String(mVar.f7446b);
        }
        return p.a(str, d.c.b.a.d.b.a(mVar));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.c.b.a.e.c
    public void a(p<String> pVar) {
        p.a<String> aVar;
        synchronized (this.f3125d) {
            aVar = this.f3126e;
        }
        if (aVar != null) {
            aVar.a(pVar);
        }
    }
}
