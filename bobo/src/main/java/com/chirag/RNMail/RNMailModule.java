package com.chirag.RNMail;

import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.text.Html;
import com.RNFetchBlob.RNFetchBlobConst;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.tencent.smtt.sdk.WebView;
import java.io.File;
import java.util.List;

public class RNMailModule extends ReactContextBaseJavaModule {
    ReactApplicationContext reactContext;

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "RNMail";
    }

    public RNMailModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.reactContext = reactApplicationContext;
    }

    private String[] readableArrayToStringArray(ReadableArray readableArray) {
        int size = readableArray.size();
        String[] strArr = new String[size];
        for (int i = 0; i < size; i++) {
            strArr[i] = readableArray.getString(i);
        }
        return strArr;
    }

    @ReactMethod
    public void mail(ReadableMap readableMap, Callback callback) {
        Intent intent = new Intent("android.intent.action.SENDTO");
        intent.setData(Uri.parse(WebView.SCHEME_MAILTO));
        if (readableMap.hasKey("subject") && !readableMap.isNull("subject")) {
            intent.putExtra("android.intent.extra.SUBJECT", readableMap.getString("subject"));
        }
        if (readableMap.hasKey(TtmlNode.TAG_BODY) && !readableMap.isNull(TtmlNode.TAG_BODY)) {
            String string = readableMap.getString(TtmlNode.TAG_BODY);
            if (!readableMap.hasKey("isHTML") || !readableMap.getBoolean("isHTML")) {
                intent.putExtra("android.intent.extra.TEXT", string);
            } else {
                intent.putExtra("android.intent.extra.TEXT", Html.fromHtml(string));
            }
        }
        if (readableMap.hasKey("recipients") && !readableMap.isNull("recipients")) {
            intent.putExtra("android.intent.extra.EMAIL", readableArrayToStringArray(readableMap.getArray("recipients")));
        }
        if (readableMap.hasKey("ccRecipients") && !readableMap.isNull("ccRecipients")) {
            intent.putExtra("android.intent.extra.CC", readableArrayToStringArray(readableMap.getArray("ccRecipients")));
        }
        if (readableMap.hasKey("bccRecipients") && !readableMap.isNull("bccRecipients")) {
            intent.putExtra("android.intent.extra.BCC", readableArrayToStringArray(readableMap.getArray("bccRecipients")));
        }
        if (readableMap.hasKey("attachment") && !readableMap.isNull("attachment")) {
            ReadableMap map = readableMap.getMap("attachment");
            if (map.hasKey(RNFetchBlobConst.RNFB_RESPONSE_PATH) && !map.isNull(RNFetchBlobConst.RNFB_RESPONSE_PATH)) {
                intent.putExtra("android.intent.extra.STREAM", Uri.fromFile(new File(map.getString(RNFetchBlobConst.RNFB_RESPONSE_PATH))));
            }
        }
        List<ResolveInfo> queryIntentActivities = this.reactContext.getPackageManager().queryIntentActivities(intent, 0);
        if (queryIntentActivities == null || queryIntentActivities.size() == 0) {
            callback.invoke("not_available");
        } else if (queryIntentActivities.size() == 1) {
            intent.addFlags(268435456);
            try {
                this.reactContext.startActivity(intent);
            } catch (Exception unused) {
                callback.invoke("error");
            }
        } else {
            Intent createChooser = Intent.createChooser(intent, "Send Mail");
            createChooser.setFlags(268435456);
            try {
                this.reactContext.startActivity(createChooser);
            } catch (Exception unused2) {
                callback.invoke("error");
            }
        }
    }
}
