package com.junge.algorithmAide.Activity;

import a.b.c.j;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import android.widget.Button;
import androidx.appcompat.widget.Toolbar;
import com.junge.algorithmAide.R;

/* loaded from: classes.dex */
public class UserAgreement extends j {

    /* loaded from: classes.dex */
    public class a implements View.OnClickListener {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ Button f2873b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ SharedPreferences f2874c;

        public a(Button button, SharedPreferences sharedPreferences) {
            this.f2873b = button;
            this.f2874c = sharedPreferences;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f2873b.setBackgroundColor(UserAgreement.this.getResources().getColor(R.color.darkgray));
            this.f2873b.setText("已同意");
            SharedPreferences.Editor edit = this.f2874c.edit();
            edit.putBoolean("accept", true);
            edit.apply();
            Intent intent = new Intent();
            intent.setClass(UserAgreement.this, MainActivity.class);
            UserAgreement.this.startActivity(intent);
            UserAgreement.this.finish();
        }
    }

    @Override // a.b.c.j, a.l.a.e, androidx.activity.ComponentActivity, a.h.b.h, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_user_agreement);
        w((Toolbar) findViewById(R.id.toolbar));
        Button button = (Button) findViewById(R.id.ok);
        SharedPreferences sharedPreferences = getSharedPreferences("config", 0);
        if (sharedPreferences.getBoolean("accept", false)) {
            button.setBackgroundColor(getResources().getColor(R.color.darkgray));
            button.setText("已同意");
            return;
        }
        button.setOnClickListener(new a(button, sharedPreferences));
    }

    @Override // a.l.a.e, android.app.Activity
    public void onResume() {
        ((WebView) findViewById(R.id.web_eula)).loadUrl("file:///android_asset/eula.html");
        super.onResume();
    }
}
