package com.umeng.socialize.net.p430a;

import com.umeng.socialize.bean.SHARE_MEDIA;
import com.umeng.socialize.net.base.C16395b;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: com.umeng.socialize.net.a.b */
/* loaded from: classes5.dex */
public class C16389b extends C16395b {

    /* renamed from: a */
    public Map<SHARE_MEDIA, Integer> f51241a;

    /* renamed from: b */
    public String f51242b;

    /* renamed from: c */
    public SHARE_MEDIA f51243c;

    public C16389b(Integer num, JSONObject jSONObject) {
        super(jSONObject);
    }

    public String toString() {
        return "ShareMultiResponse [mInfoMap=" + this.f51241a + ", mWeiboId=" + this.f51242b + ", mMsg=" + this.f51262f + ", mStCode=" + this.f51263g + "]";
    }
}
