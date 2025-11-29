package com.umeng.socialize.net.base;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.umeng.commonsdk.p406a.C15963a;
import com.umeng.socialize.Config;
import com.umeng.socialize.SocializeException;
import com.umeng.socialize.media.AbstractC16378c;
import com.umeng.socialize.media.UMediaObject;
import com.umeng.socialize.net.utils.C16443b;
import com.umeng.socialize.net.utils.URequest;
import com.umeng.socialize.p414a.p415a.C16287a;
import com.umeng.socialize.p418c.C16310c;
import com.umeng.socialize.utils.C16503b;
import com.umeng.socialize.utils.C16504c;
import com.umeng.socialize.utils.C16506e;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public abstract class SocializeRequest extends URequest {

    /* renamed from: a */
    public static final int f51249a = 0;

    /* renamed from: b */
    public static final int f51250b = 1;

    /* renamed from: c */
    public static final int f51251c = 2;

    /* renamed from: q */
    private static final String f51252q = "https://log.umsns.com/";

    /* renamed from: t */
    private static final String f51253t = "SocializeRequest";

    /* renamed from: d */
    public int f51254d;

    /* renamed from: r */
    private Map<String, URequest.C16441a> f51255r = new HashMap();

    /* renamed from: s */
    private int f51256s = 1;

    /* loaded from: classes5.dex */
    public enum FILE_TYPE {
        IMAGE,
        VEDIO
    }

    @Override // com.umeng.socialize.net.utils.URequest
    /* renamed from: b */
    public JSONObject mo22828b() {
        return null;
    }

    /* renamed from: e */
    protected abstract String mo22963e();

    @Override // com.umeng.socialize.net.utils.URequest
    /* renamed from: g */
    public String mo22821g(String str) {
        return str;
    }

    @Override // com.umeng.socialize.net.utils.URequest
    /* renamed from: h */
    public String mo22819h(String str) {
        return str;
    }

    public SocializeRequest(Context context, String str, Class<? extends C16395b> cls, int i, URequest.RequestMethod requestMethod) {
        super("");
        this.f51453h = cls;
        this.f51254d = i;
        this.f51454i = context;
        this.f51455j = requestMethod;
        mo22823f("https://log.umsns.com/");
    }

    /* renamed from: a */
    public void m22968a(int i) {
        this.f51256s = i;
    }

    /* renamed from: a */
    public void m22966a(byte[] bArr, FILE_TYPE file_type, String str) {
        if (FILE_TYPE.IMAGE == file_type) {
            String c = C16287a.m23305c(bArr);
            if (TextUtils.isEmpty(c)) {
                c = "png";
            }
            this.f51255r.put(C16443b.f51510v, new URequest.C16441a(C16506e.m22529b(bArr) + "." + c, bArr));
        }
    }

    /* renamed from: b */
    public void m22965b(UMediaObject uMediaObject) {
        if (uMediaObject != null) {
            if (uMediaObject instanceof AbstractC16378c) {
                m22831a(C16443b.f51513y, ((AbstractC16378c) uMediaObject).m23072e());
            }
            if (uMediaObject.mo23073d()) {
                for (Map.Entry<String, Object> entry : uMediaObject.mo23012g().entrySet()) {
                    m22831a(entry.getKey(), entry.getValue().toString());
                }
                return;
            }
            byte[] f = uMediaObject.mo23014f();
            if (f != null) {
                m22966a(f, FILE_TYPE.IMAGE, null);
            }
        }
    }

    @Override // com.umeng.socialize.net.utils.URequest
    /* renamed from: f */
    public Map<String, Object> mo22824f() {
        return mo22832a();
    }

    @Override // com.umeng.socialize.net.utils.URequest
    /* renamed from: g */
    public Map<String, URequest.C16441a> mo22822g() {
        return this.f51255r;
    }

    @Override // com.umeng.socialize.net.utils.URequest
    /* renamed from: c */
    public String mo22826c() {
        return m22830a(m22818i(), mo22832a());
    }

    @Override // com.umeng.socialize.net.utils.URequest
    /* renamed from: a */
    public Map<String, Object> mo22832a() {
        Map<String, Object> a = m22967a(this.f51454i);
        if (!TextUtils.isEmpty(Config.EntityKey)) {
            a.put(C16443b.f51504p, Config.EntityKey);
        }
        if (!TextUtils.isEmpty(Config.SessionId)) {
            a.put(C16443b.f51505q, Config.SessionId);
        }
        a.put(C16443b.f51506r, Integer.valueOf(this.f51256s));
        a.put(C16443b.f51502n, Integer.valueOf(this.f51254d));
        a.put("uid", C15963a.m24715u(this.f51454i));
        a.putAll(this.f51452g);
        return a;
    }

    @Override // com.umeng.socialize.net.utils.URequest
    /* renamed from: f */
    public void mo22823f(String str) {
        try {
            super.mo22823f(!TextUtils.isEmpty(mo22963e()) ? new URL(new URL(str), mo22963e()).toString() : "");
        } catch (Exception e) {
            throw new SocializeException("Can not generate correct url in SocializeRequest [" + str + "]", e);
        }
    }

    @Override // com.umeng.socialize.net.utils.URequest
    /* renamed from: d */
    public void mo22825d() {
        m22831a("pcv", C16310c.f50895i);
        m22831a(C16310c.f50911y, Config.shareType);
        m22831a("imei", C16503b.m22595a(this.f51454i));
        m22831a(C16443b.f51498j, Build.MODEL);
        m22831a(C16443b.f51494f, C16503b.m22585f(this.f51454i));
        m22831a("os", "Android");
        m22831a(C16443b.f51497i, C16503b.m22591b(this.f51454i)[0]);
        m22831a("uid", (String) null);
        m22831a(C16443b.f51499k, "6.7.1");
        m22831a(C16443b.f51501m, String.valueOf(System.currentTimeMillis()));
    }

    /* renamed from: b */
    private String m22964b(Map<String, Object> map) {
        if (this.f51452g.isEmpty()) {
            return null;
        }
        try {
            return new JSONObject(map).toString();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: com.umeng.socialize.net.base.SocializeRequest$1 */
    /* loaded from: classes5.dex */
    static /* synthetic */ class C163931 {

        /* renamed from: a */
        static final /* synthetic */ int[] f51257a = new int[URequest.RequestMethod.values().length];

        static {
            try {
                f51257a[URequest.RequestMethod.POST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f51257a[URequest.RequestMethod.GET.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.umeng.socialize.net.utils.URequest
    /* renamed from: h */
    public String mo22820h() {
        if (C163931.f51257a[this.f51455j.ordinal()] != 1) {
            return f51447m;
        }
        return f51446l;
    }

    /* renamed from: a */
    public static Map<String, Object> m22967a(Context context) {
        HashMap hashMap = new HashMap();
        String a = C16503b.m22595a(context);
        if (!TextUtils.isEmpty(a)) {
            hashMap.put("imei", a);
        }
        String f = C16503b.m22585f(context);
        if (TextUtils.isEmpty(f)) {
            C16504c.m22568e(f51253t, "Get MacAddress failed. Check permission android.permission.ACCESS_WIFI_STATE [" + C16503b.m22594a(context, "android.permission.ACCESS_WIFI_STATE") + "]");
        } else {
            hashMap.put(C16443b.f51494f, f);
        }
        if (!TextUtils.isEmpty(C16310c.f50891e)) {
            hashMap.put("uid", C16310c.f50891e);
        }
        try {
            hashMap.put(C16443b.f51497i, C16503b.m22591b(context)[0]);
        } catch (Exception unused) {
            hashMap.put(C16443b.f51497i, "Unknown");
        }
        hashMap.put(C16443b.f51498j, Build.MODEL);
        hashMap.put(C16443b.f51499k, "6.7.1");
        hashMap.put("os", "Android");
        hashMap.put(C16443b.f51489a, C16503b.m22586e(context));
        hashMap.put("sn", C16503b.m22596a());
        hashMap.put("os_version", C16503b.m22589c());
        hashMap.put(C16443b.f51501m, Long.valueOf(System.currentTimeMillis()));
        hashMap.put(C16443b.f51503o, C16506e.m22542a(context));
        hashMap.put(C16443b.f51464A, C16310c.f50895i);
        hashMap.put(C16310c.f50911y, Config.shareType);
        if (!TextUtils.isEmpty(Config.EntityKey)) {
            hashMap.put(C16443b.f51504p, Config.EntityKey);
        }
        if (!TextUtils.isEmpty(Config.SessionId)) {
            hashMap.put(C16443b.f51505q, Config.SessionId);
        }
        try {
            hashMap.put(C16443b.f51506r, 0);
        } catch (Exception unused2) {
        }
        return hashMap;
    }
}
