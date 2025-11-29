package com.eg.android.AlipayGphone.a17a0c4424e01.jinchanpay;

import android.content.Intent;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import org.json.JSONException;
import org.json.JSONObject;

public class JinChanPayModule extends ReactContextBaseJavaModule {
    static ReactApplicationContext RCTContext;

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "JinChanPayModule";
    }

    public JinChanPayModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        RCTContext = reactApplicationContext;
    }

    @ReactMethod
    public void openJinChanMallAuto(String str, Promise promise) {
        Intent intent = new Intent(RCTContext.getCurrentActivity(), JinChanActivity.class);
        intent.putExtra("url", str);
        intent.setFlags(536870912);
        getCurrentActivity().startActivity(intent);
        promise.resolve(true);
    }

    @ReactMethod
    public void openJinChanMall(String str, Promise promise) {
        Intent intent = new Intent(RCTContext.getCurrentActivity(), JinChanActivity.class);
        try {
            intent.putExtra("url", new JSONObject(str).getJSONObject("payConfig").getString("url"));
        } catch (JSONException e) {
            e.printStackTrace();
        }
        intent.setFlags(536870912);
        getCurrentActivity().startActivity(intent);
        promise.resolve(true);
    }
}
