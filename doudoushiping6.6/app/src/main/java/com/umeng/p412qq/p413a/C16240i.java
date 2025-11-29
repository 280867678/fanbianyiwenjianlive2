package com.umeng.p412qq.p413a;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import com.alipay.sdk.util.C2794j;
import com.umeng.p412qq.handler.QQConstant;
import java.net.URLEncoder;
import java.util.ArrayList;

/* renamed from: com.umeng.qq.a.i */
/* loaded from: classes5.dex */
public class C16240i extends C16233b {
    public C16240i(Context context, C16239h hVar) {
        super(hVar);
    }

    /* renamed from: a */
    public void m23497a(Activity activity, Bundle bundle, AbstractC16235d dVar) {
        String string = bundle.getString(QQConstant.f50569q);
        if (string == null || !string.equals(QQConstant.f50570r)) {
            m23496b(activity, bundle, dVar);
        } else {
            m23495c(activity, bundle, dVar);
        }
    }

    /* renamed from: b */
    private void m23496b(Activity activity, Bundle bundle, AbstractC16235d dVar) {
        StringBuffer stringBuffer = new StringBuffer("mqqapi://share/to_qzone?src_type=app&version=1&file_type=news");
        ArrayList<String> stringArrayList = bundle.getStringArrayList("imageUrl");
        String string = bundle.getString("title");
        String string2 = bundle.getString(QQConstant.f50556d);
        String string3 = bundle.getString(QQConstant.f50560h);
        String string4 = bundle.getString(QQConstant.f50562j);
        int i = bundle.getInt(QQConstant.f50563k, 1);
        String string5 = bundle.getString(QQConstant.f50561i);
        int i2 = bundle.getInt(QQConstant.f50566n, 0);
        String string6 = bundle.getString("share_qq_ext_str");
        String b = this.f50529b.m23500b();
        String d = this.f50529b.m23498d();
        if (stringArrayList != null) {
            StringBuffer stringBuffer2 = new StringBuffer();
            int i3 = 9;
            if (stringArrayList.size() <= 9) {
                i3 = stringArrayList.size();
            }
            for (int i4 = 0; i4 < i3; i4++) {
                stringArrayList = stringArrayList;
                stringBuffer2.append(URLEncoder.encode(stringArrayList.get(i4)));
                if (i4 != i3 - 1) {
                    stringBuffer2.append(C2794j.f5764b);
                }
            }
            stringBuffer.append("&image_url=" + Base64.encodeToString(C16237f.m23507e(stringBuffer2.toString()), 2));
        }
        if (!TextUtils.isEmpty(string)) {
            stringBuffer.append("&title=" + Base64.encodeToString(C16237f.m23507e(string), 2));
        }
        if (!TextUtils.isEmpty(string2)) {
            stringBuffer.append("&description=" + Base64.encodeToString(C16237f.m23507e(string2), 2));
        }
        if (!TextUtils.isEmpty(b)) {
            stringBuffer.append("&share_id=" + b);
        }
        if (!TextUtils.isEmpty(string3)) {
            stringBuffer.append("&url=" + Base64.encodeToString(C16237f.m23507e(string3), 2));
        }
        if (!TextUtils.isEmpty(string5)) {
            stringBuffer.append("&app_name=" + Base64.encodeToString(C16237f.m23507e(string5), 2));
        }
        if (!C16237f.m23509c(d)) {
            stringBuffer.append("&open_id=" + Base64.encodeToString(C16237f.m23507e(d), 2));
        }
        if (!C16237f.m23509c(string4)) {
            stringBuffer.append("&audioUrl=" + Base64.encodeToString(C16237f.m23507e(string4), 2));
        }
        stringBuffer.append("&req_type=" + Base64.encodeToString(C16237f.m23507e(String.valueOf(i)), 2));
        if (!C16237f.m23509c(string6)) {
            stringBuffer.append("&share_qq_ext_str=" + Base64.encodeToString(C16237f.m23507e(string6), 2));
        }
        stringBuffer.append("&cflag=" + Base64.encodeToString(C16237f.m23507e(String.valueOf(i2)), 2));
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(stringBuffer.toString()));
        intent.putExtra("pkg_name", activity.getPackageName());
        if (!C16237f.m23514a(activity, "4.6.0")) {
            C16242k.m23481a().m23475a("shareToQzone", dVar);
            if (m23521a(intent)) {
                m23524a(activity, 10104, intent, false);
            }
        } else if (m23521a(intent)) {
            C16242k.m23481a().m23478a(11104, dVar);
            m23522a(activity, intent, 11104);
        }
    }

    /* renamed from: c */
    private void m23495c(Activity activity, Bundle bundle, AbstractC16235d dVar) {
        StringBuffer stringBuffer = new StringBuffer("mqqapi://qzone/publish?src_type=app&version=1&file_type=news");
        ArrayList<String> stringArrayList = bundle.getStringArrayList("imageUrl");
        String string = bundle.getString(QQConstant.f50556d);
        int i = bundle.getInt(QQConstant.f50563k, 3);
        String string2 = bundle.getString(QQConstant.f50561i);
        String string3 = bundle.getString("videoPath");
        int i2 = bundle.getInt("videoDuration");
        long j = bundle.getLong("videoSize");
        String b = this.f50529b.m23500b();
        String d = this.f50529b.m23498d();
        if (3 == i && stringArrayList != null) {
            StringBuffer stringBuffer2 = new StringBuffer();
            int size = stringArrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                stringBuffer2.append(URLEncoder.encode(stringArrayList.get(i3)));
                if (i3 != size - 1) {
                    stringBuffer2.append(C2794j.f5764b);
                }
            }
            stringBuffer.append("&image_url=" + Base64.encodeToString(C16237f.m23507e(stringBuffer2.toString()), 2));
        }
        if (4 == i) {
            stringBuffer.append("&videoPath=" + Base64.encodeToString(C16237f.m23507e(string3), 2));
            stringBuffer.append("&videoDuration=" + Base64.encodeToString(C16237f.m23507e(String.valueOf(i2)), 2));
            stringBuffer.append("&videoSize=" + Base64.encodeToString(C16237f.m23507e(String.valueOf(j)), 2));
        }
        if (!TextUtils.isEmpty(string)) {
            stringBuffer.append("&description=" + Base64.encodeToString(C16237f.m23507e(string), 2));
        }
        if (!TextUtils.isEmpty(b)) {
            stringBuffer.append("&share_id=" + b);
        }
        if (!TextUtils.isEmpty(string2)) {
            stringBuffer.append("&app_name=" + Base64.encodeToString(C16237f.m23507e(string2), 2));
        }
        if (!C16237f.m23509c(d)) {
            stringBuffer.append("&open_id=" + Base64.encodeToString(C16237f.m23507e(d), 2));
        }
        stringBuffer.append("&req_type=" + Base64.encodeToString(C16237f.m23507e(String.valueOf(i)), 2));
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(stringBuffer.toString()));
        intent.putExtra("pkg_name", activity.getPackageName());
        if (m23521a(intent)) {
            m23524a(activity, 10104, intent, false);
        }
    }
}
