package com.toad.jcchat.view;

import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.AbstractC0209ag;
import android.support.p022v7.widget.Toolbar;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import co.tinode.tinodesdk.JCCoreInterface;
import co.tinode.tinodesdk.basic.JCCoreBasicActivity;
import com.toad.jcchat.C13465R;

/* loaded from: classes5.dex */
public class EditNicknameGroupActivity extends JCCoreBasicActivity {

    /* renamed from: a */
    Toolbar f47699a;

    /* renamed from: b */
    EditText f47700b;

    /* renamed from: c */
    TextView f47701c;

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
        setContentView(C13465R.C13469layout.jcchat_activity_edit_nickname_group);
        Toolbar toolbar = (Toolbar) findViewById(C13465R.C13468id.toolbar);
        this.f47699a = toolbar;
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setHomeButtonEnabled(true);
        getSupportActionBar().setDisplayShowTitleEnabled(true);
        getSupportActionBar().setTitle("设置群名称");
        this.f47700b = (EditText) findViewById(C13465R.C13468id.et_groupName);
        TextView textView = (TextView) findViewById(C13465R.C13468id.btn_save);
        this.f47701c = textView;
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.view.EditNicknameGroupActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                String trim = EditNicknameGroupActivity.this.f47700b.getText().toString().trim();
                Intent intent = new Intent();
                intent.putExtra("nickName", trim);
                EditNicknameGroupActivity.this.setResult(-1, intent);
                EditNicknameGroupActivity.this.finish();
            }
        });
    }

    @Override // android.support.p022v7.app.AppCompatActivity
    public boolean onSupportNavigateUp() {
        finish();
        return super.onSupportNavigateUp();
    }
}
