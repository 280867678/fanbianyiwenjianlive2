package com.toad.jcchat.view;

import android.os.Bundle;
import android.support.annotation.AbstractC0209ag;
import android.support.p022v7.widget.Toolbar;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import co.tinode.tinodesdk.JCCoreInterface;
import co.tinode.tinodesdk.basic.JCCoreBasicActivity;
import com.one.cucumber.p290i.C9025c;
import com.toad.jcchat.C13465R;
import com.toad.jcchat.p398b.AbstractC13508af;
import com.toad.jcchat.p398b.C13565l;
import java.util.HashMap;

/* loaded from: classes5.dex */
public class EditNicknameActivity extends JCCoreBasicActivity implements AbstractC13958m {

    /* renamed from: a */
    Toolbar f47693a;

    /* renamed from: b */
    EditText f47694b;

    /* renamed from: c */
    AbstractC13508af f47695c;

    /* renamed from: d */
    HashMap<String, Object> f47696d = new HashMap<>();

    /* renamed from: e */
    TextView f47697e;

    @Override // com.toad.jcchat.view.AbstractC13958m
    /* renamed from: a */
    public void mo25569a() {
        showWaitDialog();
    }

    @Override // com.toad.jcchat.view.AbstractC13958m
    /* renamed from: b */
    public void mo25568b() {
        hideWwatDialog();
    }

    @Override // com.toad.jcchat.view.AbstractC13958m
    /* renamed from: c */
    public void mo25567c() {
        setResult(-1);
        finish();
    }

    @Override // android.app.Activity
    public void finish() {
        hideSoftInput();
        super.finish();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // co.tinode.tinodesdk.basic.JCCoreBasicActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(@AbstractC0209ag Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            JCCoreInterface.getInstance().forceOut();
            return;
        }
        setContentView(C13465R.C13469layout.jcchat_activity_edit_nickname);
        Toolbar toolbar = (Toolbar) findViewById(C13465R.C13468id.toolbar);
        this.f47693a = toolbar;
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setHomeButtonEnabled(true);
        getSupportActionBar().setDisplayShowTitleEnabled(true);
        getSupportActionBar().setTitle(C9025c.C9102z.C9110h.f30123f);
        this.f47694b = (EditText) findViewById(C13465R.C13468id.et_nickname);
        this.f47697e = (TextView) findViewById(C13465R.C13468id.btn_save);
        this.f47694b.setText(JCCoreInterface.getInstance().getJcCoreUserData().getNickname());
        this.f47695c = new C13565l(this, this);
        this.f47697e.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.view.EditNicknameActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                EditNicknameActivity.this.f47696d.put("nickname", EditNicknameActivity.this.f47694b.getText().toString().trim());
                EditNicknameActivity editNicknameActivity = EditNicknameActivity.this;
                editNicknameActivity.f47695c.mo25964a(editNicknameActivity.f47696d);
            }
        });
    }

    @Override // android.support.p022v7.app.AppCompatActivity
    public boolean onSupportNavigateUp() {
        finish();
        return super.onSupportNavigateUp();
    }
}
