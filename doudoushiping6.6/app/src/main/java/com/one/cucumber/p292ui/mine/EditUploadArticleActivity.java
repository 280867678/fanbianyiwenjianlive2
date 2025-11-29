package com.one.cucumber.p292ui.mine;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import com.one.cucumber.C8607R;
import com.one.cucumber.base.BaseActivity;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.LabelSearch;
import com.one.cucumber.entity.TopicBean;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.p282e.C8949d;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.p292ui.mine.TopicListActivity;
import com.one.cucumber.utils.C10650ay;
import com.one.cucumber.utils.C10680c;
import com.one.cucumber.utils.C10708m;
import com.one.cucumber.widget.C11019c;
import com.one.cucumber.widget.RichEditor;
import com.umeng.socialize.net.dplus.C16398a;
import com.xiaomi.mipush.sdk.C16737c;
import java.util.ArrayList;

/* renamed from: com.one.cucumber.ui.mine.EditUploadArticleActivity */
/* loaded from: classes4.dex */
public class EditUploadArticleActivity extends BaseActivity {

    /* renamed from: a */
    private static final String f32971a = "key_topic";

    /* renamed from: b */
    private TextView f32972b;

    /* renamed from: c */
    private EditText f32973c;

    /* renamed from: d */
    private RichEditor f32974d;

    /* renamed from: e */
    private TextView f32975e;

    /* renamed from: f */
    private TextView f32976f;

    /* renamed from: g */
    private int f32977g = 102;

    /* renamed from: h */
    private ArrayList<LabelSearch.SubclassBean> f32978h;

    /* renamed from: i */
    private TopicBean f32979i;

    /* renamed from: a */
    public static void m39011a(Context context) {
        m39010a(context, (TopicBean) null);
    }

    /* renamed from: a */
    public static void m39010a(Context context, TopicBean topicBean) {
        Intent intent = new Intent(context, EditUploadArticleActivity.class);
        if (topicBean != null) {
            intent.putExtra(f32971a, topicBean);
        }
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStatusBarFullScreen();
        initView();
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.base.AbstractC8854b
    public void initView() {
        super.initView();
        this.f32972b.setText("上传短文");
        this.f32974d.setEditorHeight(200);
        this.f32974d.setEditorFontSize(16);
        this.f32974d.setPlaceholder("请输入短文内容（最多不超过3500字符）");
        this.f32974d.setEditorFontColor(getResources().getColor(C8607R.color.dd_title));
        Intent intent = getIntent();
        if (intent != null) {
            this.f32979i = (TopicBean) intent.getSerializableExtra(f32971a);
            TopicBean topicBean = this.f32979i;
            if (topicBean != null) {
                this.f32976f.setText(topicBean.getTopicName());
            }
        }
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_eidt_upload_article;
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.base.AbstractC8854b
    public void initEvent() {
        super.initEvent();
        addClickListener(C8607R.C8610id.iv_back, C8607R.C8610id.rl_label, C8607R.C8610id.rl_talk, C8607R.C8610id.tv_upload);
    }

    @Override // com.one.cucumber.base.BaseActivity, android.view.View.OnClickListener, com.one.cucumber.base.AbstractC8854b
    public void onClick(View view) {
        super.onClick(view);
        int id = view.getId();
        if (id == C8607R.C8610id.iv_back) {
            finish();
        } else if (id == C8607R.C8610id.rl_label) {
            UploadLabelActivity.m38799a(this, 4, this.f32977g, this.f32978h);
        } else if (id == C8607R.C8610id.rl_talk) {
            TopicListActivity.m38814a(this, new TopicListActivity.AbstractC9913a() { // from class: com.one.cucumber.ui.mine.-$$Lambda$EditUploadArticleActivity$sGNb4M34R5JMYeeb5trbc8tfzjU
                @Override // com.one.cucumber.p292ui.mine.TopicListActivity.AbstractC9913a
                public final void callback(TopicBean topicBean) {
                    EditUploadArticleActivity.this.m39009a(topicBean);
                }
            });
        } else if (id == C8607R.C8610id.tv_upload) {
            String trim = this.f32973c.getText().toString().trim();
            if (TextUtils.isEmpty(trim)) {
                C10650ay.m36472a(C8607R.string.title_cannot_empty);
            } else if (C10680c.m36294f(trim)) {
                C10650ay.m36467a(getString(C8607R.string.cant_input_emoji));
            } else {
                String html = this.f32974d.getHtml();
                if (TextUtils.isEmpty(html)) {
                    C10650ay.m36467a("内容不能为空");
                } else if (C10680c.m36294f(html)) {
                    C10650ay.m36467a(getString(C8607R.string.cant_input_emoji));
                } else {
                    boolean z = false;
                    if (C10708m.m36155a(html).length() > 3500) {
                        C10650ay.m36464b("内容不能超过3500字", 0);
                        return;
                    }
                    ArrayList<LabelSearch.SubclassBean> arrayList = this.f32978h;
                    if (arrayList == null || arrayList.size() <= 0) {
                        C10650ay.m36467a(getString(C8607R.string.choose_one_label));
                        return;
                    }
                    StringBuilder sb = new StringBuilder();
                    ArrayList<LabelSearch.SubclassBean> arrayList2 = this.f32978h;
                    if (arrayList2 != null) {
                        for (int i = 0; i < arrayList2.size(); i++) {
                            sb.append(arrayList2.get(i).getId());
                            if (i != arrayList2.size() - 1) {
                                sb.append(C16737c.f52602r);
                            }
                        }
                    }
                    TopicBean topicBean = this.f32979i;
                    int id2 = topicBean != null ? topicBean.getId() : 0;
                    C8949d<String> a = C8940b.m41303c(C8915i.f29155aX).m41250a("movName", trim).m41250a(C16398a.f51310e, html).m41250a("resourceType", (Object) 8).m41249a("tagids", sb.toString(), !TextUtils.isEmpty(sb));
                    Integer valueOf = Integer.valueOf(id2);
                    if (this.f32979i != null) {
                        z = true;
                    }
                    a.m41249a("topicId", valueOf, z).m41253a(new RequestCallback<String>() { // from class: com.one.cucumber.ui.mine.EditUploadArticleActivity.1
                        @Override // com.one.cucumber.net.net2.RequestCallback
                        public void before() {
                            super.before();
                            EditUploadArticleActivity.this.showWaitingDialog();
                        }

                        @Override // com.one.cucumber.net.net2.RequestCallback
                        public void onSuccess(BaseModel2<String> baseModel2, boolean z2) {
                            Toast.makeText(EditUploadArticleActivity.this.mContext, C9025c.C9102z.C9112j.f30162k, 0).show();
                            EditUploadArticleActivity.this.finish();
                        }

                        @Override // com.one.cucumber.net.net2.RequestCallback
                        public void onFail(BaseModel2<String> baseModel2, Throwable th) {
                            super.onFail(baseModel2, th);
                            Toast.makeText(EditUploadArticleActivity.this.mContext, C9025c.C9102z.C9112j.f30163l, 0).show();
                        }

                        @Override // com.one.cucumber.net.net2.RequestCallback
                        public void onFinish() {
                            super.onFinish();
                            EditUploadArticleActivity.this.hideWaitingDialog();
                        }
                    });
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m39009a(TopicBean topicBean) {
        this.f32979i = topicBean;
        if (topicBean != null) {
            this.f32976f.setText(topicBean.getTopicName());
        } else {
            this.f32976f.setText("选择话题");
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (this.f32977g == i && i2 == -1) {
            this.f32978h = (ArrayList) intent.getSerializableExtra("label_result");
            this.f32975e.setText(m39006a(this.f32978h));
        }
    }

    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
        if (!TextUtils.isEmpty(this.f32974d.getHtml())) {
            final C11019c cVar = new C11019c(this);
            cVar.m35009a(C8607R.C8611layout.dialog_custom_common_layout);
            cVar.m35007a(C8607R.C8610id.tv_title, "提示");
            cVar.m35007a(C8607R.C8610id.tv_des, "请问您是否退出上传，如果退出您上传的内容将被清空？");
            ((TextView) cVar.m35000c(C8607R.C8610id.tv_des)).setTextColor(getResources().getColor(C8607R.color.title));
            cVar.m35007a(C8607R.C8610id.tv_cancel, getString(C8607R.string.cancel));
            cVar.m35007a(C8607R.C8610id.tv_confirm, getString(C8607R.string.sure));
            cVar.m35005a(new View.OnClickListener() { // from class: com.one.cucumber.ui.mine.-$$Lambda$EditUploadArticleActivity$SN8XdwZI8wMPAkX8HK8KpxBfRAc
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    EditUploadArticleActivity.this.m39007a(cVar, view);
                }
            }, C8607R.C8610id.tv_cancel, C8607R.C8610id.tv_confirm);
            cVar.showAtLocation(getWindow().getDecorView(), 17, 0, 0);
            return;
        }
        super.onBackPressed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m39007a(C11019c cVar, View view) {
        if (view.getId() == C8607R.C8610id.tv_confirm) {
            finish();
        } else {
            cVar.dismiss();
        }
    }

    /* renamed from: a */
    private String m39006a(ArrayList<LabelSearch.SubclassBean> arrayList) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < arrayList.size(); i++) {
            sb.append(arrayList.get(i).getName());
            if (i != arrayList.size() - 1) {
                sb.append(" | ");
            }
        }
        return sb.toString();
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f32972b = (TextView) findViewById(C8607R.C8610id.tv_title);
        this.f32973c = (EditText) findViewById(C8607R.C8610id.et_title);
        this.f32975e = (TextView) findViewById(C8607R.C8610id.tv_label);
        this.f32976f = (TextView) findViewById(C8607R.C8610id.tv_talk);
        this.f32974d = (RichEditor) findViewById(C8607R.C8610id.rich_editor);
    }
}
