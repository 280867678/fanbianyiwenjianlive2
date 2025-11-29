package com.umeng.p412qq.p413a;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import com.umeng.p412qq.handler.QQConstant;

/* renamed from: com.umeng.qq.a.g */
/* loaded from: classes5.dex */
public class C16238g extends C16233b {
    public C16238g(Context context, C16239h hVar) {
        super(hVar);
    }

    /* renamed from: a */
    public void m23506a(Activity activity, Bundle bundle, AbstractC16235d dVar) {
        if (C16237f.m23514a(activity, "4.5.0")) {
            dVar.mo23418a(new C16244l(-6, "低版本手Q不支持该项功能!", null));
        } else if (C16237f.m23515a(activity)) {
            m23505b(activity, bundle, dVar);
        }
    }

    /* renamed from: b */
    private void m23505b(Activity activity, Bundle bundle, AbstractC16235d dVar) {
        if (!TextUtils.isEmpty(bundle.getString("imageUrl"))) {
            dVar.mo23418a(new C16244l(-1, "分享类型解析出问题，不能有url图片，请联系技术人员", ""));
        } else {
            m23504c(activity, bundle, dVar);
        }
    }

    /* renamed from: c */
    private void m23504c(Activity activity, Bundle bundle, AbstractC16235d dVar) {
        StringBuffer stringBuffer = new StringBuffer("mqqapi://share/to_fri?src_type=app&version=1&file_type=news");
        String string = bundle.getString("imageUrl");
        String string2 = bundle.getString("title");
        String string3 = bundle.getString(QQConstant.f50556d);
        String string4 = bundle.getString(QQConstant.f50560h);
        String string5 = bundle.getString(QQConstant.f50562j);
        int i = bundle.getInt(QQConstant.f50563k, 1);
        int i2 = bundle.getInt(QQConstant.f50566n, 0);
        String string6 = bundle.getString("share_qq_ext_str");
        String b = C16237f.m23512b(activity);
        if (b == null) {
            b = bundle.getString(QQConstant.f50561i);
        }
        String string7 = bundle.getString(QQConstant.f50554b);
        String b2 = this.f50529b.m23500b();
        String d = this.f50529b.m23498d();
        if (!TextUtils.isEmpty(string)) {
            stringBuffer.append("&image_url=" + Base64.encodeToString(C16237f.m23507e(string), 2));
        }
        if (!TextUtils.isEmpty(string7)) {
            stringBuffer.append("&file_data=" + Base64.encodeToString(C16237f.m23507e(string7), 2));
        }
        if (!TextUtils.isEmpty(string2)) {
            stringBuffer.append("&title=" + Base64.encodeToString(C16237f.m23507e(string2), 2));
        }
        if (!TextUtils.isEmpty(string3)) {
            stringBuffer.append("&description=" + Base64.encodeToString(C16237f.m23507e(string3), 2));
        }
        if (!TextUtils.isEmpty(b2)) {
            stringBuffer.append("&share_id=" + b2);
        }
        if (!TextUtils.isEmpty(string4)) {
            stringBuffer.append("&url=" + Base64.encodeToString(C16237f.m23507e(string4), 2));
        }
        if (!TextUtils.isEmpty(b)) {
            if (b.length() > 20) {
                b = b.substring(0, 20) + "...";
            }
            stringBuffer.append("&app_name=" + Base64.encodeToString(C16237f.m23507e(b), 2));
        }
        if (!TextUtils.isEmpty(d)) {
            stringBuffer.append("&open_id=" + Base64.encodeToString(C16237f.m23507e(d), 2));
        }
        if (!TextUtils.isEmpty(string5)) {
            stringBuffer.append("&audioUrl=" + Base64.encodeToString(C16237f.m23507e(string5), 2));
        }
        stringBuffer.append("&req_type=" + Base64.encodeToString(C16237f.m23507e(String.valueOf(i)), 2));
        if (!TextUtils.isEmpty(string6)) {
            stringBuffer.append("&share_qq_ext_str=" + Base64.encodeToString(C16237f.m23507e(string6), 2));
        }
        stringBuffer.append("&cflag=" + Base64.encodeToString(C16237f.m23507e(String.valueOf(i2)), 2));
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(stringBuffer.toString()));
        intent.putExtra("pkg_name", activity.getPackageName());
        if (!C16237f.m23514a(activity, "4.6.0")) {
            C16242k.m23481a().m23475a("shareToQQ", dVar);
            if (m23521a(intent)) {
                m23524a(activity, 10103, intent, true);
            }
        } else if (m23521a(intent)) {
            C16242k.m23481a().m23478a(11103, dVar);
            m23522a(activity, intent, 11103);
        }
    }
}
