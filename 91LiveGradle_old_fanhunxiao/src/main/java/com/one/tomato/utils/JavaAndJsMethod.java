package com.one.tomato.utils;

import android.app.Activity;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import com.one.tomato.mvp.p080ui.agent.view.AgentIncomeRankActivity;
import com.one.tomato.mvp.p080ui.agent.view.AgentPerformanceActivity;
import com.one.tomato.mvp.p080ui.login.view.LoginActivity;
import com.one.tomato.p083ui.mine.MyShareActivity;
import org.json.JSONException;
import org.json.JSONObject;

public class JavaAndJsMethod {
    private Activity activity;

    public JavaAndJsMethod(Activity activity2, WebView webView) {
        this.activity = activity2;
    }

    @JavascriptInterface
    public void login(String str) {
        LoginActivity.Companion.startActivity(this.activity);
    }

    @JavascriptInterface
    public void finish(String str) {
        Activity activity2 = this.activity;
        if (activity2 != null && !activity2.isDestroyed()) {
            this.activity.finish();
        }
    }

    @JavascriptInterface
    public void jumpToPotato(String str) {
        AppUtil.startBrowseView(DBUtil.getSystemParam().potatoUrl);
    }

    @JavascriptInterface
    public void startActionView(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            AppUtil.startActionView(jSONObject.getInt("type"), jSONObject.getString("url"), this.activity);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    @JavascriptInterface
    public void startActionView(int i, String str) {
        AppUtil.startActionView(i, str, this.activity);
    }

    @JavascriptInterface
    public void startShareView(String str) {
        MyShareActivity.startActivity(this.activity);
    }

    @JavascriptInterface
    public void performance(String str) {
        AgentPerformanceActivity.Companion.startAct(this.activity);
    }

    @JavascriptInterface
    public void dtList(String str) {
        AgentIncomeRankActivity.Companion.startAct(this.activity);
    }
}
