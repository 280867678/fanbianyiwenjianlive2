package com.alipay.share.sdk.openapi;

import android.os.Bundle;
import com.alipay.share.sdk.Constant;
import com.alipay.share.sdk.openapi.APMediaMessage;
import com.alipay.share.sdk.openapi.p089ui.C2828Ui;
import com.google.android.exoplayer2.text.p214f.C6639b;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONStringer;

/* loaded from: classes2.dex */
public class APFundObject implements APMediaMessage.IMediaObject {
    public String extraDesc1;
    public String extraDesc2;
    public String extraValue1;
    public String extraValue2;
    public String fundCode;
    public String fundName;
    public String fundPrice;
    public String fundTag;
    public long time;

    /* renamed from: ui */
    public C2828Ui f5860ui;
    public String webpageUrl;

    @Override // com.alipay.share.sdk.openapi.APMediaMessage.IMediaObject
    public boolean checkArgs() {
        return true;
    }

    @Override // com.alipay.share.sdk.openapi.APMediaMessage.IMediaObject
    public int type() {
        return 122;
    }

    @Override // com.alipay.share.sdk.openapi.APMediaMessage.IMediaObject
    public void unserialize(Bundle bundle) {
    }

    @Override // com.alipay.share.sdk.openapi.APMediaMessage.IMediaObject
    public void serialize(Bundle bundle) {
        bundle.putString(Constant.EXTRA_WEB_PAGE_OBJECT_URL, this.webpageUrl);
        bundle.putString(Constant.EXTRA_FUND_TAG, this.fundTag);
        bundle.putString(Constant.EXTRA_FUND_TITLE, this.fundName);
        bundle.putString(Constant.EXTRA_FUND_CODE, this.fundCode);
        bundle.putString(Constant.EXTRA_FUND_PRICE, this.fundPrice);
        bundle.putString(Constant.EXTRA_FUND_EXTRA_DESC1, this.extraDesc1);
        bundle.putString(Constant.EXTRA_FUND_EXTRA_DESC2, this.extraDesc2);
        bundle.putString(Constant.EXTRA_FUND_EXTRA_VALUE1, this.extraValue1);
        bundle.putString(Constant.EXTRA_FUND_EXTRA_VALUE2, this.extraValue2);
        bundle.putLong(Constant.EXTRA_FUND_TIME, this.time);
        if (this.f5860ui != null) {
            JSONStringer jSONStringer = new JSONStringer();
            try {
                jSONStringer.object();
                jSONStringer.key("skin").value(this.f5860ui.skin);
                if (this.f5860ui.style != null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("tagBgColor", this.f5860ui.style.tagBgColor);
                    jSONObject.put("priceColor", this.f5860ui.style.priceColor);
                    jSONObject.put("tip1Color", this.f5860ui.style.tip1Color);
                    jSONObject.put("tip2Color", this.f5860ui.style.tip2Color);
                    jSONObject.put("dayIncreaseColor", this.f5860ui.style.dayIncreaseColor);
                    jSONObject.put("weekIncreaseColor", this.f5860ui.style.weekIncreaseColor);
                    jSONObject.put("timeColor", this.f5860ui.style.timeColor);
                    jSONStringer.key(C6639b.f21512h).value(jSONObject);
                }
                jSONStringer.endObject();
                bundle.putString(Constant.EXTRA_UI, jSONStringer.toString());
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
    }
}
