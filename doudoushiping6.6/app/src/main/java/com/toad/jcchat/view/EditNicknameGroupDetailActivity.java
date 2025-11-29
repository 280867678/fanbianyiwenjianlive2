package com.toad.jcchat.view;

import android.os.Bundle;
import android.support.annotation.AbstractC0209ag;
import android.support.p022v7.widget.Toolbar;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import co.tinode.tinodesdk.JCCoreApplication;
import co.tinode.tinodesdk.JCCoreHttpInterface;
import co.tinode.tinodesdk.JCCoreInterface;
import co.tinode.tinodesdk.Topic;
import co.tinode.tinodesdk.basic.JCCoreBasicActivity;
import com.toad.jcchat.C13465R;
import com.toad.jcchat.C13472a;
import com.toad.jcchat.p398b.AbstractC13594s;
import com.toad.jcchat.p398b.C13501a;

/* loaded from: classes5.dex */
public class EditNicknameGroupDetailActivity extends JCCoreBasicActivity implements AbstractC13948c {

    /* renamed from: a */
    Toolbar f47703a;

    /* renamed from: b */
    EditText f47704b;

    /* renamed from: c */
    TextView f47705c;

    /* renamed from: d */
    AbstractC13594s f47706d;

    @Override // com.toad.jcchat.view.AbstractC13948c
    /* renamed from: a */
    public void mo25618a() {
        showWaitDialog();
    }

    @Override // com.toad.jcchat.view.AbstractC13948c
    /* renamed from: b */
    public void mo25617b() {
        hideWwatDialog();
    }

    @Override // com.toad.jcchat.view.AbstractC13948c
    /* renamed from: c */
    public void mo25616c() {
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
        Topic d = C13472a.m26100a().m26056d();
        if (d == null) {
            finish();
        }
        setContentView(C13465R.C13469layout.jcchat_activity_edit_nickname_group);
        Toolbar toolbar = (Toolbar) findViewById(C13465R.C13468id.toolbar);
        this.f47703a = toolbar;
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setHomeButtonEnabled(true);
        getSupportActionBar().setDisplayShowTitleEnabled(true);
        getSupportActionBar().setTitle("设置群名称");
        EditText editText = (EditText) findViewById(C13465R.C13468id.et_groupName);
        this.f47704b = editText;
        editText.setText(d.getGroupName());
        TextView textView = (TextView) findViewById(C13465R.C13468id.btn_save);
        this.f47705c = textView;
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.view.EditNicknameGroupDetailActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                String trim = EditNicknameGroupDetailActivity.this.f47704b.getText().toString().trim();
                if (JCCoreHttpInterface.isNull(trim)) {
                    JCCoreApplication.showJcToast("群名称不能为空！");
                } else {
                    EditNicknameGroupDetailActivity.this.f47706d.mo25947a(trim);
                }
            }
        });
        this.f47706d = new C13501a(this, this, d);
    }

    @Override // android.support.p022v7.app.AppCompatActivity
    public boolean onSupportNavigateUp() {
        finish();
        return super.onSupportNavigateUp();
    }
}
