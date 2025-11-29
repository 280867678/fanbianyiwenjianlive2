package com.umeng.socialize.editorpage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import com.umeng.socialize.bean.SHARE_MEDIA;
import com.umeng.socialize.p418c.C16308b;
import com.umeng.socialize.p418c.C16310c;
import com.umeng.socialize.utils.C16504c;
import com.umeng.socialize.utils.C16506e;
import com.umeng.socialize.utils.C16508g;
import java.io.File;

/* loaded from: classes5.dex */
public class ShareActivity extends Activity implements View.OnClickListener {

    /* renamed from: c */
    private static final String f50996c = "ShareActivity";

    /* renamed from: d */
    private static int f50997d = 140;

    /* renamed from: a */
    protected ImageView f50998a;

    /* renamed from: f */
    private String f51001f;

    /* renamed from: g */
    private String f51002g;

    /* renamed from: h */
    private String f51003h;

    /* renamed from: i */
    private C16308b f51004i;

    /* renamed from: j */
    private EditText f51005j;

    /* renamed from: k */
    private TextView f51006k;

    /* renamed from: l */
    private Context f51007l;

    /* renamed from: m */
    private boolean f51008m;

    /* renamed from: n */
    private SHARE_MEDIA f51009n;

    /* renamed from: p */
    private ImageView f51011p;

    /* renamed from: q */
    private TextView f51012q;

    /* renamed from: e */
    private String f51000e = "6.7.1";

    /* renamed from: o */
    private boolean f51010o = false;

    /* renamed from: b */
    TextWatcher f50999b = new TextWatcher() { // from class: com.umeng.socialize.editorpage.ShareActivity.1
        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            ShareActivity shareActivity = ShareActivity.this;
            shareActivity.f51008m = shareActivity.m23175e();
        }
    };

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        this.f51004i = C16308b.m23283a(this);
        this.f51010o = C16506e.m22528c(this);
        super.onCreate(bundle);
        this.f51007l = this;
        setContentView(this.f51004i.m23280a("umeng_socialize_share"));
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        attributes.softInputMode = 32;
        if (this.f51010o) {
            int[] b = C16506e.m22532b(this.f51007l);
            attributes.width = b[0];
            attributes.height = b[1];
        }
        getWindow().setAttributes(attributes);
        C16504c.m22575c("shareview version:" + this.f51000e);
        Bundle extras = getIntent().getExtras();
        this.f51009n = m23180a(extras.getString(C16310c.f50904r));
        if (this.f51009n == SHARE_MEDIA.RENREN) {
            f50997d = 120;
        } else {
            f50997d = 140;
        }
        this.f51001f = extras.getString(C16310c.f50906t);
        this.f51003h = extras.getString("pic");
        this.f51002g = extras.getString("title");
        m23179b();
        this.f51011p = (ImageView) findViewById(this.f51004i.m23278b("umeng_del"));
        this.f51005j.addTextChangedListener(this.f50999b);
        ((TextView) findViewById(this.f51004i.m23278b("umeng_title"))).setText(m23178b(extras.getString(C16310c.f50904r)));
        findViewById(this.f51004i.m23278b("umeng_back")).setOnClickListener(this);
        findViewById(this.f51004i.m23278b("umeng_share_btn")).setOnClickListener(this);
        this.f51011p.setOnClickListener(this);
        this.f51006k = (TextView) findViewById(this.f51004i.m23278b("umeng_socialize_share_word_num"));
        this.f51008m = m23175e();
    }

    /* renamed from: a */
    private SHARE_MEDIA m23180a(String str) {
        if (str.equals("TENCENT")) {
            return SHARE_MEDIA.TENCENT;
        }
        if (str.equals("RENREN")) {
            return SHARE_MEDIA.RENREN;
        }
        if (str.equals("DOUBAN")) {
            return SHARE_MEDIA.DOUBAN;
        }
        if (str.equals("TWITTER")) {
            return SHARE_MEDIA.TWITTER;
        }
        if (str.equals("LINKEDIN")) {
            return SHARE_MEDIA.LINKEDIN;
        }
        return SHARE_MEDIA.SINA;
    }

    /* renamed from: b */
    private String m23178b(String str) {
        if (str.equals("TENCENT")) {
            return getResources().getString(this.f51004i.m23274e("umeng_socialize_sharetotencent"));
        }
        if (str.equals("RENREN")) {
            return getResources().getString(this.f51004i.m23274e("umeng_socialize_sharetorenren"));
        }
        if (str.equals("DOUBAN")) {
            return getResources().getString(this.f51004i.m23274e("umeng_socialize_sharetodouban"));
        }
        if (str.equals("TWITTER")) {
            return getResources().getString(this.f51004i.m23274e("umeng_socialize_sharetotwitter"));
        }
        if (str.equals("LINKEDIN")) {
            return getResources().getString(this.f51004i.m23274e("umeng_socialize_sharetolinkin"));
        }
        return getResources().getString(this.f51004i.m23274e("umeng_socialize_sharetosina"));
    }

    @Override // android.app.Activity
    protected void onResume() {
        this.f51005j.requestFocus();
        super.onResume();
    }

    /* renamed from: b */
    private void m23179b() {
        this.f51005j = (EditText) findViewById(this.f51004i.m23278b("umeng_socialize_share_edittext"));
        if (!TextUtils.isEmpty(this.f51001f)) {
            this.f51005j.setText(this.f51001f);
            this.f51005j.setSelection(this.f51001f.length());
        }
        this.f51012q = (TextView) findViewById(this.f51004i.m23278b("umeng_web_title"));
        this.f50998a = (ImageView) findViewById(this.f51004i.m23278b("umeng_share_icon"));
        if (this.f51003h != null) {
            findViewById(this.f51004i.m23278b("umeng_socialize_share_bottom_area")).setVisibility(0);
            this.f50998a = (ImageView) findViewById(this.f51004i.m23278b("umeng_share_icon"));
            this.f50998a.setVisibility(0);
            if (this.f51003h.equals("video")) {
                this.f50998a.setImageResource(C16308b.m23281a(this.f51007l, "drawable", "umeng_socialize_share_video"));
            } else if (this.f51003h.equals("music")) {
                this.f50998a.setImageResource(C16308b.m23281a(this.f51007l, "drawable", "umeng_socialize_share_music"));
            } else if (this.f51003h.equals("web")) {
                this.f50998a.setImageResource(C16308b.m23281a(this.f51007l, "drawable", "umeng_socialize_share_web"));
            } else {
                this.f50998a.setImageURI(Uri.fromFile(new File(this.f51003h)));
            }
            if (!TextUtils.isEmpty(this.f51002g)) {
                this.f51012q.setVisibility(0);
                this.f51012q.setText(this.f51002g);
            }
            findViewById(this.f51004i.m23278b("root")).setBackgroundColor(-1);
        } else if (!TextUtils.isEmpty(this.f51002g)) {
            this.f50998a.setImageResource(C16308b.m23281a(this.f51007l, "drawable", "umeng_socialize_share_web"));
            this.f51012q.setVisibility(0);
            this.f51012q.setText(this.f51002g);
        }
    }

    /* renamed from: c */
    private void m23177c() {
        String obj = this.f51005j.getText().toString();
        if (TextUtils.isEmpty(obj.trim()) && this.f51009n == SHARE_MEDIA.SINA && (TextUtils.isEmpty(this.f51003h) || this.f51003h.equals("web") || this.f51003h.equals("video") || this.f51003h.equals("music"))) {
            Toast.makeText(this.f51007l, C16508g.f51761ab, 0).show();
        } else if (C16506e.m22527c(obj) > f50997d && this.f51009n != SHARE_MEDIA.TWITTER && this.f51009n != SHARE_MEDIA.LINKEDIN) {
        } else {
            if (!this.f51008m || this.f51009n == SHARE_MEDIA.TWITTER) {
                Intent intent = new Intent();
                Bundle bundle = new Bundle();
                bundle.putString(C16310c.f50906t, obj);
                bundle.putString("pic", this.f51003h);
                intent.putExtras(bundle);
                setResult(-1, intent);
                m23183a();
                return;
            }
            Toast.makeText(this.f51007l, C16508g.f51762ac, 0).show();
        }
    }

    public void onCancel(View view) {
        setResult(1000);
        m23183a();
    }

    /* renamed from: d */
    private void m23176d() {
        this.f51003h = null;
        findViewById(this.f51004i.m23278b("root")).setBackgroundColor(Color.parseColor("#D4E0E5"));
        findViewById(this.f51004i.m23278b("umeng_socialize_share_bottom_area")).setVisibility(8);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == this.f51004i.m23278b("umeng_back")) {
            onCancel(view);
        } else if (id == this.f51004i.m23278b("umeng_share_btn")) {
            m23177c();
        } else if (id == this.f51004i.m23278b("umeng_del")) {
            m23176d();
        }
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        return super.onKeyUp(i, keyEvent);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 4 && keyEvent.getRepeatCount() == 0) {
            setResult(1000);
        }
        return super.onKeyDown(i, keyEvent);
    }

    /* renamed from: a */
    protected void m23183a() {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public boolean m23175e() {
        int c = f50997d - C16506e.m22527c(this.f51005j.getText().toString());
        TextView textView = this.f51006k;
        textView.setText(C16506e.m22527c(this.f51005j.getText().toString()) + "/" + f50997d);
        return c < 0;
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!C16310c.f50898l || keyEvent.getKeyCode() != 4) {
            return super.dispatchKeyEvent(keyEvent);
        }
        new Handler().postDelayed(new Runnable() { // from class: com.umeng.socialize.editorpage.ShareActivity.2
            @Override // java.lang.Runnable
            public void run() {
                ShareActivity.this.setResult(1000);
                ShareActivity.this.finish();
            }
        }, 400L);
        return true;
    }
}
