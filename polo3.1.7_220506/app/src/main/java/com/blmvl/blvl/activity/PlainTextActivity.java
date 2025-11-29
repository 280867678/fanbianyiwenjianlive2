package com.blmvl.blvl.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.TextView;
import com.tencent.qcloud.core.util.IOUtils;
import p067e.p103c.p104a.p113k.LogUtil;
import p067e.p130f.p131a.p135d.TextUtil;
import us.ceubf.qeqeff.R;

/* loaded from: classes.dex */
public class PlainTextActivity extends AbsActivity {

    /* renamed from: b */
    public TextView f633b;

    /* renamed from: a */
    public static void m20998a(Context context, String str, String str2) {
        Intent intent = new Intent(context, PlainTextActivity.class);
        intent.putExtra("content", str);
        intent.putExtra("title", str2);
        context.startActivity(intent);
    }

    /* renamed from: G */
    public final void m20999G() {
        this.f633b = (TextView) findViewById(R.id.tv_content);
        TextUtil.m9115a(this.f633b);
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: z */
    public int mo20588z() {
        return R.layout.activity_plain_text;
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: a */
    public void mo20592a(Bundle bundle) {
        try {
            String stringExtra = getIntent().getStringExtra("content");
            String stringExtra2 = getIntent().getStringExtra("title");
            if (!TextUtils.isEmpty(stringExtra) && !TextUtils.isEmpty(stringExtra2)) {
                m20999G();
                m21291d(stringExtra2);
                this.f633b.setText(stringExtra.replace("##", IOUtils.LINE_SEPARATOR_UNIX));
                LogUtil.m9410a("BL_PLAIN_TEXT_PAGE");
                return;
            }
            finish();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
