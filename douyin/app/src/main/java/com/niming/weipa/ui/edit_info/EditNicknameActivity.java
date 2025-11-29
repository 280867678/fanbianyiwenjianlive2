package com.niming.weipa.ui.edit_info;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.OnClick;
import com.niming.framework.b.d;
import com.niming.framework.basedb.h;
import com.niming.framework.net.Result;
import com.niming.framework.widget.TitleView;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.NicknameBus;
import com.niming.weipa.model.RefreshEvent;
import com.niming.weipa.model.UserInfo2;
import com.niming.weipa.utils.q;
import com.wechat.zeroone_twenty_five_0125.R;

/* loaded from: classes2.dex */
public class EditNicknameActivity extends BaseActivity {
    @BindView(R.id.etEditNickname)
    EditText etEditNickname;
    private String o0;
    @BindView(R.id.title_view)
    TitleView title_view;
    @BindView(R.id.tvTextNum)
    TextView tvTextNum;

    /* loaded from: classes2.dex */
    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            String trim = EditNicknameActivity.this.etEditNickname.getText().toString().trim();
            if (!TextUtils.isEmpty(trim)) {
                EditNicknameActivity.this.b(trim);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class b implements TextWatcher {
        b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            TextView textView = EditNicknameActivity.this.tvTextNum;
            textView.setText(charSequence.length() + "/8");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class c extends com.niming.weipa.e.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f8483a;

        c(String str) {
            this.f8483a = str;
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(Result result) {
            if (result.isOk()) {
                q.b().b("编辑资料-更改昵称");
                UserInfo2 userInfo2 = EditNicknameActivity.this.getUserInfo2();
                userInfo2.setNick(this.f8483a);
                h.a().a(com.niming.weipa.b.a.e, userInfo2);
                d.b(new RefreshEvent(18, new NicknameBus(this.f8483a)));
                EditNicknameActivity.this.finish();
                return;
            }
            cc.shinichi.library.b.a.f.b.a().b(((com.niming.framework.base.BaseActivity) EditNicknameActivity.this).activity, result.getMessage());
        }
    }

    private void b() {
        this.etEditNickname.addTextChangedListener(new b());
    }

    private void c() {
        if (this.o0.length() > 8) {
            this.o0 = this.o0.substring(0, 8);
        }
        this.etEditNickname.setText(this.o0);
        this.etEditNickname.setSelection(this.o0.length());
        TextView textView = this.tvTextNum;
        textView.setText(this.o0.length() + "/8");
    }

    @Override // com.niming.framework.base.e
    public int getViewRes() {
        return R.layout.activity_edit_nickname;
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.e
    public void init() {
        super.init();
        this.o0 = getIntent().getStringExtra("nickname");
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.e
    public void initView(Bundle bundle) {
        super.initView(bundle);
        initTitle(this.title_view, "修改昵稱");
        this.title_view.b("保存", new a());
        c();
        b();
    }

    @OnClick({R.id.ivClear})
    public void onClick(View view) {
        if (view.getId() == R.id.ivClear) {
            this.etEditNickname.setText("");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(String str) {
        com.niming.weipa.e.c.b().t(str, new c(str));
    }

    public static void a(Context context, String str) {
        Intent intent = new Intent(context, EditNicknameActivity.class);
        intent.putExtra("nickname", str);
        context.startActivity(intent);
    }
}
