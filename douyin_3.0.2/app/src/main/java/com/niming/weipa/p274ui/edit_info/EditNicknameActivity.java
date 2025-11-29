package com.niming.weipa.p274ui.edit_info;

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
import cc.shinichi.library.p072b.p073a.p079f.ToastUtil;
import com.lili.dwalulu.R;
import com.niming.framework.basedb.ConfigUtil;
import com.niming.framework.net.Result;
import com.niming.framework.p267a.EventUtils;
import com.niming.framework.widget.TitleView;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.NicknameBus;
import com.niming.weipa.model.RefreshEvent;
import com.niming.weipa.model.UserInfo2;
import com.niming.weipa.p268a.AbstractC4806a;
import com.niming.weipa.p272d.AbsHttpCallback;
import com.niming.weipa.p272d.HttpHelper2;
import com.niming.weipa.utils.FireBaseUtil;

/* renamed from: com.niming.weipa.ui.edit_info.EditNicknameActivity */
/* loaded from: classes2.dex */
public class EditNicknameActivity extends BaseActivity {

    /* renamed from: a */
    private String f27249a;
    @BindView(R.id.etEditNickname)
    EditText etEditNickname;
    @BindView(R.id.title_view)
    TitleView title_view;
    @BindView(R.id.tvTextNum)
    TextView tvTextNum;

    @Override // com.niming.framework.base.IActivity
    public int getViewRes() {
        return R.layout.activity_edit_nickname;
    }

    /* renamed from: a */
    public static void m8620a(Context context, String str) {
        Intent intent = new Intent(context, EditNicknameActivity.class);
        intent.putExtra("nickname", str);
        context.startActivity(intent);
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void init() {
        super.init();
        this.f27249a = getIntent().getStringExtra("nickname");
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void initView(Bundle bundle) {
        super.initView(bundle);
        initTitle(this.title_view, "修改昵稱");
        this.title_view.m9353a("保存", new View.OnClickListener() { // from class: com.niming.weipa.ui.edit_info.EditNicknameActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                String trim = EditNicknameActivity.this.etEditNickname.getText().toString().trim();
                if (!TextUtils.isEmpty(trim)) {
                    EditNicknameActivity.this.m8617a(trim);
                }
            }
        });
        m8621a();
        m8616b();
    }

    /* renamed from: a */
    private void m8621a() {
        if (this.f27249a.length() > 8) {
            this.f27249a = this.f27249a.substring(0, 8);
        }
        this.etEditNickname.setText(this.f27249a);
        this.etEditNickname.setSelection(this.f27249a.length());
        TextView textView = this.tvTextNum;
        textView.setText(this.f27249a.length() + "/8");
    }

    /* renamed from: b */
    private void m8616b() {
        this.etEditNickname.addTextChangedListener(new TextWatcher() { // from class: com.niming.weipa.ui.edit_info.EditNicknameActivity.2
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                TextView textView = EditNicknameActivity.this.tvTextNum;
                textView.setText(charSequence.length() + "/10");
            }
        });
    }

    @OnClick({R.id.ivClear})
    public void onClick(View view) {
        if (view.getId() == R.id.ivClear) {
            this.etEditNickname.setText("");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m8617a(final String str) {
        HttpHelper2.m8877a().m8845c(str, new AbsHttpCallback() { // from class: com.niming.weipa.ui.edit_info.EditNicknameActivity.3
            @Override // com.niming.weipa.p272d.AbsHttpCallback
            protected void onSuccess(Result result) {
                if (result.isOk()) {
                    FireBaseUtil.m6407a().m6401b("编辑资料-更改昵称");
                    UserInfo2 userInfo2 = EditNicknameActivity.this.getUserInfo2();
                    userInfo2.setNick(str);
                    ConfigUtil.m9667a().m9664a(AbstractC4806a.f26849e, userInfo2);
                    EventUtils.m9790c(new RefreshEvent(18, new NicknameBus(str)));
                    EditNicknameActivity.this.finish();
                    return;
                }
                ToastUtil.m30205a().m30204a(EditNicknameActivity.this.activity, result.getMessage());
            }
        });
    }
}
