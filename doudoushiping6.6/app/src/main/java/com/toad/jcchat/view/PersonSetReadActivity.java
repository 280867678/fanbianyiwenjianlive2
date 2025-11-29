package com.toad.jcchat.view;

import android.content.ClipboardManager;
import android.os.Bundle;
import android.support.annotation.AbstractC0209ag;
import android.support.p019v4.app.FragmentActivity;
import android.support.p022v7.widget.Toolbar;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import co.tinode.tinodesdk.JCCoreApplication;
import co.tinode.tinodesdk.JCCoreHttpInterface;
import co.tinode.tinodesdk.JCCoreInterface;
import co.tinode.tinodesdk.basic.JCCoreBasicActivity;
import com.one.cucumber.p290i.C9025c;
import com.toad.jcchat.C13465R;
import p477jc.glide.Glide;
import p477jc.glide.RequestManager;
import p477jc.glide.request.RequestOptions;

/* loaded from: classes5.dex */
public class PersonSetReadActivity extends JCCoreBasicActivity {

    /* renamed from: a */
    Toolbar f48162a;

    /* renamed from: b */
    ImageView f48163b;

    /* renamed from: c */
    TextView f48164c;

    /* renamed from: d */
    TextView f48165d;

    /* renamed from: e */
    TextView f48166e;

    /* renamed from: f */
    TextView f48167f;

    /* renamed from: g */
    ClipboardManager f48168g;

    /* renamed from: h */
    ImageButton f48169h;

    @Override // android.app.Activity
    public void finish() {
        super.finish();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // co.tinode.tinodesdk.basic.JCCoreBasicActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(@AbstractC0209ag Bundle bundle) {
        TextView textView;
        String str;
        super.onCreate(bundle);
        if (bundle != null) {
            JCCoreInterface.getInstance().forceOut();
            return;
        }
        setContentView(C13465R.C13469layout.jcchat_activity_personset_read);
        this.f48168g = (ClipboardManager) getSystemService("clipboard");
        Toolbar toolbar = (Toolbar) findViewById(C13465R.C13468id.toolbar);
        this.f48162a = toolbar;
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setHomeButtonEnabled(true);
        getSupportActionBar().setDisplayShowTitleEnabled(true);
        getSupportActionBar().setTitle(C9025c.C9102z.C9110h.f30118a);
        this.f48163b = (ImageView) findViewById(C13465R.C13468id.iv_logo);
        RequestManager with = Glide.with((FragmentActivity) this);
        with.load("" + JCCoreInterface.getInstance().getJcCoreUserData().getLogo()).apply(new RequestOptions().circleCrop().placeholder(C13465R.C13467drawable.jcchat_bg_pictureloading_big).error(C13465R.C13467drawable.jcchat_photo_right_circle)).into(this.f48163b);
        this.f48167f = (TextView) findViewById(C13465R.C13468id.tv_nickname);
        this.f48164c = (TextView) findViewById(C13465R.C13468id.tv_name);
        this.f48165d = (TextView) findViewById(C13465R.C13468id.tv_birthday);
        this.f48166e = (TextView) findViewById(C13465R.C13468id.tv_sex);
        this.f48169h = (ImageButton) findViewById(C13465R.C13468id.ib_copy);
        this.f48167f.setText(JCCoreInterface.getInstance().getJcCoreUserData().getNickname());
        this.f48164c.setText(JCCoreInterface.getInstance().getJcCoreUserData().getName());
        int sex = JCCoreInterface.getInstance().getJcCoreUserData().getSex();
        if (sex == 1) {
            textView = this.f48166e;
            str = "男";
        } else if (sex == 2) {
            textView = this.f48166e;
            str = "女";
        } else {
            textView = this.f48166e;
            str = "保密";
        }
        textView.setText(str);
        this.f48165d.setText(JCCoreHttpInterface.isNull(JCCoreInterface.getInstance().getJcCoreUserData().getBirthday()) ? "未选择" : JCCoreInterface.getInstance().getJcCoreUserData().getBirthday());
        this.f48169h.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.view.PersonSetReadActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                String trim = PersonSetReadActivity.this.f48164c.getText().toString().trim();
                ClipboardManager clipboardManager = PersonSetReadActivity.this.f48168g;
                clipboardManager.setText("" + trim);
                JCCoreApplication.showJcToast("复制成功");
            }
        });
    }

    @Override // android.support.p022v7.app.AppCompatActivity
    public boolean onSupportNavigateUp() {
        finish();
        return super.onSupportNavigateUp();
    }
}
