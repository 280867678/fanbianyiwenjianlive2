package com.one.cucumber.p292ui.mine;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Message;
import android.support.p019v4.app.FragmentTransaction;
import android.text.TextUtils;
import android.view.View;
import com.jaeger.library.C7741b;
import com.one.cucumber.C8607R;
import com.one.cucumber.base.BaseActivity;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.BaseModel;
import com.one.cucumber.entity.UserInfoBean;
import com.one.cucumber.net.CucumberCallbackNoEny;
import com.one.cucumber.net.CucumberParams;
import com.one.cucumber.net.ResponseObserver;
import com.one.cucumber.utils.C10633an;
import com.zhihu.matisse.C17381b;
import java.io.File;
import org.jsoup.helper.C21214b;
import p026c.p027a.C1002b;

/* renamed from: com.one.cucumber.ui.mine.UserSpaceActivity */
/* loaded from: classes2.dex */
public class UserSpaceActivity extends BaseActivity {

    /* renamed from: a */
    private static final String f33449a = "key_invite_code";

    /* renamed from: b */
    private static final String f33450b = "key_user_id";

    /* renamed from: c */
    private static final String f33451c = "from";

    /* renamed from: d */
    private static final int f33452d = 2004;

    /* renamed from: e */
    private UserInfoBean f33453e;

    /* renamed from: f */
    private String f33454f;

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
    }

    /* renamed from: a */
    public static void m38661a(Context context, String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            Intent intent = new Intent(context, UserSpaceActivity.class);
            intent.putExtra(f33449a, str);
            if (TextUtils.isEmpty(str2)) {
                str2 = "";
            }
            intent.putExtra(f33451c, str2);
            context.startActivity(intent);
        }
    }

    /* renamed from: a */
    public static void m38662a(Context context, String str) {
        m38661a(context, str, null);
    }

    /* renamed from: b */
    public static void m38659b(Context context, String str) {
        if (!TextUtils.isEmpty(str)) {
            Intent intent = new Intent(context, UserSpaceActivity.class);
            intent.putExtra(f33450b, str);
            context.startActivity(intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C7741b.m43974d(this, (View) null);
        C7741b.m43973e(this);
        String stringExtra = getIntent().getStringExtra(f33449a);
        String stringExtra2 = getIntent().getStringExtra(f33450b);
        UserSpaceFragment a = TextUtils.isEmpty(stringExtra2) ? UserSpaceFragment.m38647a(stringExtra, getIntent().getStringExtra(f33451c)) : UserSpaceFragment.m38642b(stringExtra2);
        FragmentTransaction beginTransaction = getSupportFragmentManager().beginTransaction();
        beginTransaction.add(C8607R.C8610id.content, a);
        beginTransaction.commit();
        this.f33453e = C10633an.m36595a().m36558l();
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_user_space;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 2006 && i2 == -1) {
            m38660a(C17381b.m18536b(intent).get(0));
        }
    }

    /* renamed from: a */
    public void m38660a(String str) {
        showWaitingDialog();
        C1002b.m70391a(this.TAG).mo70346e("请求头像上传", new Object[0]);
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1003));
        cucumberParams.setMultipart(true);
        cucumberParams.addBodyParameter("file", new File(str), C21214b.f65834d);
        cucumberParams.post(new CucumberCallbackNoEny((ResponseObserver) this, 2004, (Class) null, 111111));
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.net.ResponseObserver
    public boolean handleResponseError(Message message) {
        BaseModel baseModel = (BaseModel) message.obj;
        if (message.what == 2004) {
            this.f33454f = baseModel.url;
            C1002b.AbstractC1005b a = C1002b.m70391a(this.TAG);
            a.mo70346e("上传成功：" + baseModel.url, new Object[0]);
        }
        return super.handleResponseError(message);
    }
}
