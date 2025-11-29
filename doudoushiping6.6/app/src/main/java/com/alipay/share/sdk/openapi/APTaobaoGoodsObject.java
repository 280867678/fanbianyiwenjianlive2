package com.alipay.share.sdk.openapi;

import android.os.Bundle;
import android.util.Log;
import com.alipay.share.sdk.Constant;
import com.alipay.share.sdk.openapi.APMediaMessage;
import com.alipay.share.sdk.openapi.p089ui.C2828Ui;
import com.google.android.exoplayer2.text.p214f.C6639b;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONStringer;

/* loaded from: classes2.dex */
public class APTaobaoGoodsObject implements APMediaMessage.IMediaObject {
    private static final String TAG = "APSDK.APTaobaoObject";
    public String tag1;
    public String tag2;

    /* renamed from: ui */
    public C2828Ui f5861ui;
    public String webpageUrl;

    @Override // com.alipay.share.sdk.openapi.APMediaMessage.IMediaObject
    public int type() {
        return 1010;
    }

    @Override // com.alipay.share.sdk.openapi.APMediaMessage.IMediaObject
    public void unserialize(Bundle bundle) {
    }

    public APTaobaoGoodsObject() {
    }

    public APTaobaoGoodsObject(String str) {
        this.webpageUrl = str;
    }

    @Override // com.alipay.share.sdk.openapi.APMediaMessage.IMediaObject
    public void serialize(Bundle bundle) {
        bundle.putString(Constant.EXTRA_WEB_PAGE_OBJECT_URL, this.webpageUrl);
        bundle.putString(Constant.EXTRA_TAOBAO_TAG1, this.tag1);
        bundle.putString(Constant.EXTRA_TAOBAO_TAG2, this.tag2);
        if (this.f5861ui != null) {
            JSONStringer jSONStringer = new JSONStringer();
            try {
                jSONStringer.object();
                jSONStringer.key("skin").value(this.f5861ui.skin);
                if (this.f5861ui.style != null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("midTitleColor", this.f5861ui.style.midTitleColor);
                    jSONObject.put("mColor", this.f5861ui.style.mColor);
                    jSONObject.put("mWithoutLine", this.f5861ui.style.mWithoutLine);
                    jSONObject.put("tip1BgColor", this.f5861ui.style.tip1BgColor);
                    jSONObject.put("tip2BgColor", this.f5861ui.style.tip2BgColor);
                    jSONStringer.key(C6639b.f21512h).value(jSONObject);
                }
                jSONStringer.endObject();
                bundle.putString(Constant.EXTRA_UI, jSONStringer.toString());
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.alipay.share.sdk.openapi.APMediaMessage.IMediaObject
    public boolean checkArgs() {
        String str = this.webpageUrl;
        if (str != null && str.length() != 0 && this.webpageUrl.length() <= 10240) {
            return true;
        }
        Log.e(TAG, "checkArgs fail, webpageUrl is invalid");
        return false;
    }
}
