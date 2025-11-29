package com.one.cucumber.p292ui.mine;

import android.content.Intent;
import android.os.Bundle;
import android.os.Message;
import android.support.p022v7.widget.GridLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.one.cucumber.C8607R;
import com.one.cucumber.C8932e;
import com.one.cucumber.adapter.FeedBackImgAdapter;
import com.one.cucumber.adapter.FeedBackQuesAdapter;
import com.one.cucumber.base.BaseFragment;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.BaseModel;
import com.one.cucumber.entity.QuesBean;
import com.one.cucumber.net.CucumberCallback;
import com.one.cucumber.net.CucumberCallbackNoEny;
import com.one.cucumber.net.CucumberParams;
import com.one.cucumber.net.ResponseObserver;
import com.one.cucumber.p287g.C8967c;
import com.one.cucumber.p290i.C8987b;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.utils.C10650ay;
import com.one.cucumber.utils.C10680c;
import com.tbruyelle.rxpermissions2.RxPermissions;
import com.umeng.socialize.net.dplus.C16398a;
import com.umeng.socialize.p421e.p425d.C16323b;
import com.xiaomi.mipush.sdk.C16737c;
import com.zhihu.matisse.C17381b;
import com.zhihu.matisse.C17384c;
import com.zhihu.matisse.MimeType;
import com.zhihu.matisse.internal.entity.C17399a;
import com.zhihu.matisse.p452b.p453a.C17383a;
import io.reactivex.AbstractC17742ag;
import io.reactivex.disposables.AbstractC17789b;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import org.jsoup.helper.C21214b;

/* renamed from: com.one.cucumber.ui.mine.FeedbackFragment */
/* loaded from: classes4.dex */
public class FeedbackFragment extends BaseFragment {

    /* renamed from: a */
    private static final int f33116a = 1001;

    /* renamed from: b */
    private static final int f33117b = 1002;

    /* renamed from: c */
    private static final int f33118c = 1003;

    /* renamed from: f */
    private RecyclerView f33121f;

    /* renamed from: g */
    private RecyclerView f33122g;

    /* renamed from: h */
    private EditText f33123h;

    /* renamed from: i */
    private TextView f33124i;

    /* renamed from: j */
    private List<QuesBean> f33125j;

    /* renamed from: l */
    private List<String> f33127l;

    /* renamed from: m */
    private FeedBackImgAdapter f33128m;

    /* renamed from: n */
    private FeedBackQuesAdapter f33129n;

    /* renamed from: o */
    private String f33130o;

    /* renamed from: p */
    private String f33131p;

    /* renamed from: d */
    private int[] f33119d = {C8607R.string.problem_01, C8607R.string.problem_02, C8607R.string.problem_03, C8607R.string.problem_04, C8607R.string.problem_05, C8607R.string.problem_06, C8607R.string.problem_07, C8607R.string.problem_08};

    /* renamed from: e */
    private String[] f33120e = {"无法播放", "播放卡顿", "标签错误", "分类错误", "搜索不准", "推荐不准", "无法下载", "其他"};

    /* renamed from: k */
    private long f33126k = 0;

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        initView();
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.base.AbstractC8854b
    public void initView() {
        this.f33125j = new ArrayList();
        for (int i : this.f33119d) {
            this.f33125j.add(new QuesBean(getString(i)));
        }
        this.f33121f.setLayoutManager(new GridLayoutManager(getActivity(), 3));
        this.f33129n = new FeedBackQuesAdapter(C8607R.C8611layout.item_feedback_ques, this.f33125j);
        this.f33121f.setAdapter(this.f33129n);
        this.f33129n.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.one.cucumber.ui.mine.FeedbackFragment.1
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
                for (int i3 = 0; i3 < FeedbackFragment.this.f33125j.size(); i3++) {
                    if (i3 != i2) {
                        ((QuesBean) FeedbackFragment.this.f33125j.get(i3)).isChoose = false;
                    }
                }
                ((QuesBean) FeedbackFragment.this.f33125j.get(i2)).isChoose = !((QuesBean) FeedbackFragment.this.f33125j.get(i2)).isChoose;
                baseQuickAdapter.notifyDataSetChanged();
            }
        });
        this.f33127l = new ArrayList();
        this.f33127l.add("add");
        this.f33128m = new FeedBackImgAdapter(C8607R.C8611layout.item_feedback_img, this.f33127l);
        this.f33122g.setLayoutManager(new GridLayoutManager(getActivity(), 3));
        this.f33122g.setAdapter(this.f33128m);
        this.f33128m.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.one.cucumber.ui.mine.FeedbackFragment.2
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
                new RxPermissions(FeedbackFragment.this.getActivity()).request("android.permission.CAMERA", "android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE").subscribe(new AbstractC17742ag<Boolean>() { // from class: com.one.cucumber.ui.mine.FeedbackFragment.2.1
                    @Override // io.reactivex.AbstractC17742ag
                    public void onComplete() {
                    }

                    @Override // io.reactivex.AbstractC17742ag
                    public void onError(Throwable th) {
                    }

                    @Override // io.reactivex.AbstractC17742ag
                    public void onSubscribe(AbstractC17789b bVar) {
                    }

                    /* renamed from: a */
                    public void onNext(Boolean bool) {
                        if (!bool.booleanValue()) {
                            C10650ay.m36467a(FeedbackFragment.this.getString(C8607R.string.open_camera_permission));
                            return;
                        }
                        C17384c a = C17381b.m18542a(FeedbackFragment.this.getActivity()).m18538a(MimeType.ofImage(), false).m18519a(true).m18517b(true).m18515c(true).m18528a(C8607R.style.Matisse_theme1);
                        a.m18523a(new C17399a(true, C10680c.m36263u() + ".imgProvider")).m18518b(1).m18513d(false).m18511e(false).m18525a(new C17383a()).m18506j(1003);
                    }
                });
            }
        });
        this.f33123h.addTextChangedListener(new TextWatcher() { // from class: com.one.cucumber.ui.mine.FeedbackFragment.3
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                if (editable.length() >= 10) {
                    FeedbackFragment.this.f33124i.setBackgroundResource(C8607R.C8609drawable.shape_30_theme);
                    FeedbackFragment.this.f33124i.setTextColor(FeedbackFragment.this.getResources().getColor(C8607R.color.title));
                    return;
                }
                FeedbackFragment.this.f33124i.setBackgroundResource(C8607R.C8609drawable.shape_30_promotion_desc);
                FeedbackFragment.this.f33124i.setTextColor(FeedbackFragment.this.getResources().getColor(C8607R.color.desc));
            }
        });
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.fragment_feedback;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f33121f = (RecyclerView) findViewById(C8607R.C8610id.recyclerview);
        this.f33122g = (RecyclerView) findViewById(C8607R.C8610id.rv_img);
        this.f33123h = (EditText) findViewById(C8607R.C8610id.et_feedback);
        this.f33124i = (TextView) findViewById(C8607R.C8610id.bt_submit);
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.base.AbstractC8854b
    public void initEvent() {
        super.initEvent();
        addClickListener(C8607R.C8610id.bt_submit);
    }

    @Override // com.one.cucumber.base.BaseFragment, android.view.View.OnClickListener, com.one.cucumber.base.AbstractC8854b
    public void onClick(View view) {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.f33126k >= 500) {
            this.f33126k = currentTimeMillis;
            if (view.getId() == C8607R.C8610id.bt_submit) {
                C8932e.m41311a("我的", "立即反馈", C9025c.C9102z.C9108f.f30108e);
                m38925a();
                m38921b();
                if (this.f33130o.equals("")) {
                    C10650ay.m36467a(getString(C8607R.string.choose_feedback_type));
                } else if (this.f33123h.getText().toString().equals("")) {
                    C10650ay.m36467a(getString(C8607R.string.input_feedback_desc));
                } else if (this.f33123h.getText().toString().length() < 10) {
                    C10650ay.m36467a(getString(C8607R.string.feedback_text_limit));
                } else if (C10680c.m36294f(this.f33123h.getText().toString())) {
                    C10650ay.m36467a(getString(C8607R.string.cant_input_emoji));
                } else {
                    C8967c.m41225a(C8987b.C8999d.C9000a.C9003b.C9004a.f29682a);
                    showWaitingDialog();
                    if (this.f33127l.get(0).equals("add")) {
                        m38922a(this.f33130o, this.f33123h.getText().toString(), "");
                    } else {
                        m38923a(this.f33127l.get(0));
                    }
                }
            }
        }
    }

    /* renamed from: a */
    private void m38925a() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < this.f33125j.size(); i++) {
            if (this.f33125j.get(i).isChoose) {
                sb.append(this.f33120e[i]);
                sb.append(C16737c.f52602r);
            }
        }
        if (sb.length() > 0) {
            this.f33130o = sb.substring(0, sb.length() - 1);
        } else {
            this.f33130o = "";
        }
    }

    /* renamed from: b */
    private void m38921b() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < this.f33127l.size() - 1; i++) {
            sb.append(this.f33127l.get(i));
            sb.append(C16737c.f52602r);
        }
        if (sb.length() > 0) {
            this.f33131p = sb.substring(0, sb.length() - 1);
        } else {
            this.f33131p = "";
        }
    }

    /* renamed from: a */
    public void m38923a(String str) {
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1003));
        cucumberParams.setMultipart(true);
        cucumberParams.addBodyParameter("file", new File(str), C21214b.f65834d);
        cucumberParams.post(new CucumberCallbackNoEny((ResponseObserver) this, 1002, (Class) null, 111111));
    }

    @Override // android.support.p019v4.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 1003 && i2 == -1) {
            List<String> b = C17381b.m18536b(intent);
            List<String> list = this.f33127l;
            if (list == null) {
                this.f33127l = new ArrayList();
            } else {
                list.clear();
            }
            this.f33127l.add(b.get(0));
            this.f33128m.notifyDataSetChanged();
        }
    }

    /* renamed from: a */
    public void m38922a(String str, String str2, String str3) {
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29170am);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("tags", str);
            jSONObject.put(C16398a.f51310e, str2);
            jSONObject.put(C16323b.f50959s, str3);
            jSONObject.put("equiModel", C10680c.m36287i());
            jSONObject.put("os", C10680c.m36283k());
        } catch (JSONException e) {
            e.printStackTrace();
        }
        cucumberParams.setBodyContent(jSONObject.toString());
        cucumberParams.setAsJsonContent(true);
        cucumberParams.post(new CucumberCallback(this, 1001));
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.net.ResponseObserver
    public boolean handleResponseError(Message message) {
        BaseModel baseModel = (BaseModel) message.obj;
        if (baseModel.code == -1) {
            C10650ay.m36467a(baseModel.msg);
        } else {
            C10650ay.m36467a("提交出错");
        }
        hideWaitingDialog();
        return false;
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.net.ResponseObserver
    public void handleResponse(Message message) {
        super.handleResponse(message);
        BaseModel baseModel = (BaseModel) message.obj;
        int i = message.what;
        if (i == 1001) {
            hideWaitingDialog();
            C10650ay.m36466a(baseModel.msg, 0);
            m38919c();
        } else if (i == 1002) {
            try {
                m38922a(this.f33130o, this.f33123h.getText().toString(), new JSONObject(baseModel.result).getString("url"));
            } catch (JSONException e) {
                e.printStackTrace();
                hideWaitingDialog();
            }
        }
    }

    /* renamed from: c */
    private void m38919c() {
        for (int i = 0; i < this.f33125j.size(); i++) {
            this.f33125j.get(i).isChoose = false;
        }
        this.f33129n.notifyDataSetChanged();
        this.f33127l.clear();
        this.f33127l.add("add");
        this.f33128m.notifyDataSetChanged();
        this.f33123h.setText("");
    }
}
