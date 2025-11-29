package com.one.cucumber.p292ui.mine;

import android.app.AlertDialog;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Message;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.bigkoo.pickerview.p111b.C3504b;
import com.bigkoo.pickerview.p113d.AbstractC3512g;
import com.bigkoo.pickerview.p115f.View$OnClickListenerC3524c;
import com.google.gson.reflect.TypeToken;
import com.one.cucumber.C8607R;
import com.one.cucumber.C8932e;
import com.one.cucumber.base.BackBaseActivity;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.BaseModel;
import com.one.cucumber.entity.UserExtraInfoBean;
import com.one.cucumber.entity.UserInfoBean;
import com.one.cucumber.net.CucumberCallback;
import com.one.cucumber.net.CucumberCallbackNoEny;
import com.one.cucumber.net.CucumberParams;
import com.one.cucumber.net.ResponseObserver;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.utils.C10624ag;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10650ay;
import com.one.cucumber.utils.C10680c;
import com.one.cucumber.utils.C10703i;
import com.one.cucumber.utils.C10713q;
import com.one.cucumber.utils.p298a.C10611a;
import com.one.cucumber.widget.C11019c;
import com.tbruyelle.rxpermissions2.RxPermissions;
import com.tomatolive.library.TomatoLiveSDK;
import com.tomatolive.library.utils.SoftKeyboardUtils;
import com.zhihu.matisse.C17381b;
import com.zhihu.matisse.C17384c;
import com.zhihu.matisse.MimeType;
import com.zhihu.matisse.internal.entity.C17399a;
import com.zhihu.matisse.internal.p456ui.widget.CropImageView;
import com.zhihu.matisse.p452b.p453a.C17383a;
import io.fabric.sdk.android.services.settings.C17720u;
import io.reactivex.AbstractC17742ag;
import io.reactivex.disposables.AbstractC17789b;
import java.io.File;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import org.json.JSONException;
import org.json.JSONObject;
import org.jsoup.helper.C21214b;
import org.xutils.common.util.DensityUtil;
import p026c.p027a.C1002b;

/* renamed from: com.one.cucumber.ui.mine.UserManagerActivity */
/* loaded from: classes4.dex */
public class UserManagerActivity extends BackBaseActivity implements AbstractC3512g {

    /* renamed from: d */
    private static final int f33407d = 1000;

    /* renamed from: e */
    private static final int f33408e = 2001;

    /* renamed from: f */
    private static final int f33409f = 2002;

    /* renamed from: g */
    private static final int f33410g = 2003;

    /* renamed from: h */
    private static final int f33411h = 2004;

    /* renamed from: i */
    private static final int f33412i = 2006;

    /* renamed from: j */
    private static final int f33413j = 2008;

    /* renamed from: k */
    private TextView f33414k;

    /* renamed from: l */
    private ImageView f33415l;

    /* renamed from: m */
    private TextView f33416m;

    /* renamed from: n */
    private TextView f33417n;

    /* renamed from: o */
    private TextView f33418o;

    /* renamed from: p */
    private TextView f33419p;

    /* renamed from: q */
    private TextView f33420q;

    /* renamed from: r */
    private TextView f33421r;

    /* renamed from: s */
    private UserInfoBean f33422s;

    /* renamed from: t */
    private UserExtraInfoBean f33423t;

    /* renamed from: u */
    private String f33424u;

    /* renamed from: v */
    private View$OnClickListenerC3524c f33425v;

    /* renamed from: w */
    private C10703i f33426w;

    /* renamed from: x */
    private C11019c f33427x;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BackBaseActivity, com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f33426w = new C10703i(this);
        Calendar calendar = Calendar.getInstance();
        calendar.set(1, 1949);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.set(1, 2001);
        Calendar calendar3 = Calendar.getInstance();
        calendar3.set(1, 1993);
        this.f33425v = new C3504b(this, this).m60262a(new boolean[]{true, false, false, false, false, false}).m60257c(getString(C8607R.string.age_limit)).m60248h(DensityUtil.dip2px((!TextUtils.equals(C10680c.m36285j(), "Meizu") || !TextUtils.equals(C10680c.m36287i(), "M6")) ? 4 : 6)).m60267a(getString(C8607R.string.sure)).m60260b(getString(C8607R.string.cancel)).m60264a(calendar, calendar2).m60251f(getResources().getColor(C8607R.color.dd_black_desc)).m60261b(getResources().getColor(C8607R.color.dd_black_title)).m60258c(getResources().getColor(C8607R.color.dd_black_title)).m60265a(calendar3).m60276a();
    }

    @Override // com.one.cucumber.base.BackBaseActivity
    /* renamed from: b */
    public int mo37851b() {
        return C8607R.string.user_info;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.f33422s = C10633an.m36595a().m36558l();
        m38667g();
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.net.ResponseObserver
    public boolean handleResponseError(Message message) {
        BaseModel baseModel = (BaseModel) message.obj;
        if (baseModel.code == -1) {
            C10650ay.m36467a(baseModel.msg);
        }
        int i = message.what;
        if (i == 2001) {
            this.f33427x.dismiss();
            String str = this.TAG;
            C10624ag.m36653d(str, "handleResponseError: " + baseModel.result);
        } else if (i == 2004) {
            C1002b.AbstractC1005b a = C1002b.m70391a(this.TAG);
            a.mo70346e("头像上传失败：" + message.obj, new Object[0]);
        }
        hideWaitingDialog();
        return false;
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.net.ResponseObserver
    public void handleResponse(Message message) {
        int i;
        super.handleResponse(message);
        BaseModel baseModel = (BaseModel) message.obj;
        switch (message.what) {
            case 2001:
                this.f33427x.dismiss();
                String str = this.TAG;
                C10624ag.m36653d(str, "handleResponse: " + baseModel.result);
                String string = message.getData().getString("nice_name");
                C10650ay.m36466a("修改昵称成功", 0);
                this.f33422s.setAliasName(string);
                this.f33414k.setText(string);
                C10633an.m36595a().m36587a(this.f33422s);
                TomatoLiveSDK.getSingleton().onUpdateUserNickName(this, string);
                return;
            case 2002:
                C10650ay.m36466a("设置性别成功", 0);
                this.f33422s.setGender(message.arg1);
                int gender = this.f33422s.getGender();
                if (gender == 0) {
                    i = C8607R.string.female;
                } else {
                    i = gender == 1 ? C8607R.string.male : C8607R.string.no_setting;
                }
                this.f33416m.setText(getString(i));
                C10633an.m36595a().m36587a(this.f33422s);
                TomatoLiveSDK singleton = TomatoLiveSDK.getSingleton();
                singleton.onUpdateUserSex(this, i + "");
                return;
            case 2003:
                C10650ay.m36466a("设置头像成功", 0);
                C8930b.m41342a(this.f33415l, this.f33424u);
                C10633an.m36595a().m36584a("default_head", -1);
                C10624ag.m36660a("PAT", "修改头像mPath=" + this.f33424u);
                TomatoLiveSDK singleton2 = TomatoLiveSDK.getSingleton();
                singleton2.onUpdateUserSex(this, C8915i.m41417a(1002) + this.f33424u);
                m38679c();
                return;
            case 2004:
                this.f33424u = baseModel.url;
                C1002b.AbstractC1005b a = C1002b.m70391a(this.TAG);
                a.mo70346e("上传成功：" + baseModel.url, new Object[0]);
                m38677c(baseModel.url);
                return;
            default:
                return;
        }
    }

    /* renamed from: c */
    private void m38679c() {
        C8940b.m41306a(C8915i.f29165ah, UserInfoBean.class).m41253a(new RequestCallback<UserInfoBean>() { // from class: com.one.cucumber.ui.mine.UserManagerActivity.1
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<UserInfoBean> baseModel2, boolean z) {
                if (baseModel2.dataList.size() > 0) {
                    UserManagerActivity.this.f33422s = baseModel2.dataList.get(0);
                    C10633an.m36595a().m36587a(UserManagerActivity.this.f33422s);
                    UserManagerActivity.this.m38665h();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i != 1000) {
            if (i == 2006 && i2 == -1) {
                m38674d(C17381b.m18536b(intent).get(0));
            }
        } else if (i2 == -1) {
            String stringExtra = intent.getStringExtra(CareerActivity.f32891d);
            TextView textView = this.f33418o;
            if (TextUtils.isEmpty(stringExtra)) {
                stringExtra = getString(C8607R.string.no_setting);
            }
            textView.setText(stringExtra);
        }
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.base.AbstractC8854b
    public void initEvent() {
        super.initEvent();
        addClickListener(C8607R.C8610id.rl_head, C8607R.C8610id.rl_name, C8607R.C8610id.rl_sex, C8607R.C8610id.rl_age, C8607R.C8610id.rl_job, C8607R.C8610id.rl_marriage, C8607R.C8610id.rl_movie_habit, C8607R.C8610id.rl_intro);
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_user_manager;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f33414k = (TextView) findViewById(C8607R.C8610id.tv_name);
        this.f33415l = (ImageView) findViewById(C8607R.C8610id.civ_head);
        this.f33416m = (TextView) findViewById(C8607R.C8610id.tv_sex);
        this.f33417n = (TextView) findViewById(C8607R.C8610id.tv_age);
        this.f33418o = (TextView) findViewById(C8607R.C8610id.tv_job);
        this.f33419p = (TextView) findViewById(C8607R.C8610id.tv_marriage);
        this.f33420q = (TextView) findViewById(C8607R.C8610id.tv_movie_habit);
        this.f33421r = (TextView) findViewById(C8607R.C8610id.tv_intro);
    }

    @Override // com.one.cucumber.base.BaseActivity, android.view.View.OnClickListener, com.one.cucumber.base.AbstractC8854b
    public void onClick(View view) {
        String str;
        int id = view.getId();
        String str2 = "否";
        boolean z = false;
        if (id == C8607R.C8610id.rl_head) {
            if (!TextUtils.isEmpty(this.f33422s.getIcon())) {
                str2 = "是";
            }
            C8932e.m41311a("我的", C9025c.C9102z.C9110h.f30118a, C9025c.C9102z.C9110h.f30119b, str2);
            final C11019c cVar = new C11019c(this);
            cVar.m35009a(C8607R.C8611layout.pop_modify_head);
            cVar.m35005a(new View.OnClickListener() { // from class: com.one.cucumber.ui.mine.UserManagerActivity.6
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    int id2 = view2.getId();
                    if (id2 == C8607R.C8610id.tv_default_head) {
                        C8932e.m41311a("我的", C9025c.C9102z.C9110h.f30118a, C9025c.C9102z.C9110h.f30120c);
                        DefaultHeadActivity.m39087a(UserManagerActivity.this);
                    } else if (id2 == C8607R.C8610id.tv_choice_album) {
                        C8932e.m41311a("我的", C9025c.C9102z.C9110h.f30118a, C9025c.C9102z.C9110h.f30122e);
                        if (C10611a.m36710a(C10633an.m36595a().m36558l())) {
                            UserManagerActivity.this.m38670f();
                        } else {
                            C10650ay.m36466a("付费会员可以自定义头像", 0);
                        }
                    }
                    cVar.dismiss();
                }
            }, C8607R.C8610id.tv_default_head, C8607R.C8610id.tv_choice_album, C8607R.C8610id.tv_cancel);
            cVar.m35004a(findViewById(C8607R.C8610id.f27765ll));
        } else if (id == C8607R.C8610id.rl_name) {
            if (!TextUtils.isEmpty(this.f33422s.getName())) {
                str2 = "是";
            }
            C8932e.m41311a("我的", C9025c.C9102z.C9110h.f30118a, C9025c.C9102z.C9110h.f30123f, str2);
            m38673e();
        } else if (id == C8607R.C8610id.rl_intro) {
            if (this.f33423t != null) {
                m38676d();
            }
        } else if (id == C8607R.C8610id.rl_sex) {
            if (this.f33422s.getGender() != -1) {
                str2 = "是";
            }
            C8932e.m41311a("我的", C9025c.C9102z.C9110h.f30118a, C9025c.C9102z.C9110h.f30124g, str2);
            final C11019c cVar2 = new C11019c(this);
            cVar2.m35009a(C8607R.C8611layout.pop_modify_sex);
            cVar2.m35005a(new View.OnClickListener() { // from class: com.one.cucumber.ui.mine.UserManagerActivity.7
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    int id2 = view2.getId();
                    if (id2 == C8607R.C8610id.tv_male) {
                        UserManagerActivity.this.m38691a(1);
                    } else if (id2 == C8607R.C8610id.tv_female) {
                        UserManagerActivity.this.m38691a(0);
                    } else {
                        int i = C8607R.C8610id.tv_cancel;
                    }
                    cVar2.dismiss();
                }
            }, C8607R.C8610id.tv_male, C8607R.C8610id.tv_female, C8607R.C8610id.tv_cancel);
            cVar2.m35004a(findViewById(C8607R.C8610id.f27765ll));
        } else if (id == C8607R.C8610id.rl_age) {
            if (!TextUtils.isEmpty(this.f33422s.getBirth())) {
                str2 = "是";
            }
            C8932e.m41311a("我的", C9025c.C9102z.C9110h.f30118a, C9025c.C9102z.C9110h.f30125h, str2);
            this.f33425v.m60195d();
        } else if (id == C8607R.C8610id.rl_job) {
            if (!TextUtils.isEmpty(this.f33422s.getJob())) {
                str2 = "是";
            }
            C8932e.m41311a("我的", C9025c.C9102z.C9110h.f30118a, C9025c.C9102z.C9110h.f30126i, str2);
            if (!TextUtils.isEmpty(this.f33422s.getJob())) {
                str = this.f33422s.getJob();
            } else {
                UserExtraInfoBean userExtraInfoBean = this.f33423t;
                str = (userExtraInfoBean == null || TextUtils.isEmpty(userExtraInfoBean.getJob())) ? "" : this.f33423t.getJob();
            }
            CareerActivity.m39095a(this, str, 1000);
        } else if (id == C8607R.C8610id.rl_marriage) {
            if (!TextUtils.isEmpty(this.f33422s.getCompanion())) {
                str2 = "是";
            }
            C8932e.m41311a("我的", C9025c.C9102z.C9110h.f30118a, C9025c.C9102z.C9110h.f30127j, str2);
            final C11019c cVar3 = new C11019c(this);
            cVar3.m35009a(C8607R.C8611layout.pop_modify_marriage);
            cVar3.m35005a(new View.OnClickListener() { // from class: com.one.cucumber.ui.mine.UserManagerActivity.8
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    String str3;
                    int id2 = view2.getId();
                    if (id2 == C8607R.C8610id.tv_single) {
                        str3 = "0";
                    } else if (id2 == C8607R.C8610id.tv_married) {
                        str3 = "1";
                    } else {
                        str3 = id2 == C8607R.C8610id.tv_love ? "2" : "";
                    }
                    cVar3.dismiss();
                    UserManagerActivity.this.m38666g(str3);
                }
            }, C8607R.C8610id.tv_married, C8607R.C8610id.tv_single, C8607R.C8610id.tv_love, C8607R.C8610id.tv_cancel);
            cVar3.m35004a(findViewById(C8607R.C8610id.f27765ll));
        } else if (id == C8607R.C8610id.rl_movie_habit) {
            if (!TextUtils.isEmpty(this.f33422s.getTagIds())) {
                str2 = "是";
            }
            C8932e.m41311a("我的", C9025c.C9102z.C9110h.f30118a, C9025c.C9102z.C9110h.f30128k, str2);
            String preferenceCustom = this.f33422s.getPreferenceCustom();
            String tagNames = this.f33422s.getTagNames();
            if (TextUtils.isEmpty(preferenceCustom) && TextUtils.isEmpty(tagNames)) {
                z = true;
            }
            WatchPrefActivity.m38540a(this, !z);
        }
    }

    /* renamed from: d */
    private void m38676d() {
        View inflate = LayoutInflater.from(this.mContext).inflate(C8607R.C8611layout.dialog_intro, (ViewGroup) null);
        final AlertDialog create = new AlertDialog.Builder(this.mContext).setView(inflate).create();
        create.setCancelable(false);
        Window window = create.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            TextView textView = (TextView) inflate.findViewById(C8607R.C8610id.tv_cancel);
            TextView textView2 = (TextView) inflate.findViewById(C8607R.C8610id.tv_confirm);
            final EditText editText = (EditText) inflate.findViewById(C8607R.C8610id.et_input);
            final TextView textView3 = (TextView) inflate.findViewById(C8607R.C8610id.tv_input);
            String userDescs = this.f33423t.getUserDescs() != null ? this.f33423t.getUserDescs() : "";
            editText.setText(userDescs);
            editText.setSelection(userDescs.length());
            create.show();
            Display defaultDisplay = getWindowManager().getDefaultDisplay();
            WindowManager.LayoutParams attributes = create.getWindow().getAttributes();
            double width = defaultDisplay.getWidth();
            Double.isNaN(width);
            attributes.width = (int) (width * 0.83d);
            create.getWindow().setAttributes(attributes);
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.mine.-$$Lambda$UserManagerActivity$s-uJe8HYzmjxT5tjf_wrR9WNGjI
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    create.dismiss();
                }
            });
            textView2.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.mine.-$$Lambda$UserManagerActivity$7yMiwAHHaQexzp5XVzVw-6qbX9Q
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    UserManagerActivity.this.m38689a(editText, create, view);
                }
            });
            editText.addTextChangedListener(new TextWatcher() { // from class: com.one.cucumber.ui.mine.UserManagerActivity.9
                @Override // android.text.TextWatcher
                public void afterTextChanged(Editable editable) {
                }

                @Override // android.text.TextWatcher
                public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                    TextView textView4 = textView3;
                    textView4.setText(charSequence.length() + "/120");
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m38689a(EditText editText, AlertDialog alertDialog, View view) {
        SoftKeyboardUtils.hideSoftKeyboard(editText);
        m38671e(editText.getText().toString());
        alertDialog.dismiss();
    }

    /* renamed from: e */
    private void m38671e(final String str) {
        showWaitingDialog();
        C8940b.m41303c(C8915i.f29334dr).m41250a("userDescs", str).m41253a(new RequestCallback<String>() { // from class: com.one.cucumber.ui.mine.UserManagerActivity.10
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<String> baseModel2, boolean z) {
                UserManagerActivity.this.f33423t.setUserDescs(str);
                UserManagerActivity.this.f33421r.setText(str);
                C10650ay.m36467a("简介设置成功");
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(BaseModel2<String> baseModel2, Throwable th) {
                super.onFail(baseModel2, th);
                if (!TextUtils.isEmpty(baseModel2.msg)) {
                    C10650ay.m36467a(baseModel2.msg);
                } else {
                    C10650ay.m36467a("简介设置失败");
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                super.onFinish();
                UserManagerActivity.this.hideWaitingDialog();
            }
        });
    }

    @Override // com.bigkoo.pickerview.p113d.AbstractC3512g
    public void onTimeSelect(Date date, View view) {
        m38683a(date);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m38668f(String str) {
        try {
            try {
                this.f33417n.setText(getString(C8607R.string.no_setting));
                if (!TextUtils.isEmpty(str)) {
                    int a = C10713q.m36118a(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(str));
                    TextView textView = this.f33417n;
                    textView.setText(a + getString(C8607R.string.year_old));
                }
            } catch (ParseException unused) {
                this.f33417n.setText(getString(C8607R.string.no_setting));
            }
        } catch (ParseException unused2) {
            int a2 = C10713q.m36118a(new SimpleDateFormat("yyyy").parse(str));
            TextView textView2 = this.f33417n;
            textView2.setText(a2 + getString(C8607R.string.year_old));
        }
    }

    /* renamed from: e */
    private void m38673e() {
        if (this.f33427x == null) {
            this.f33427x = new C11019c(this);
            this.f33427x.m35009a(C8607R.C8611layout.layout_dialog_modify_nickname);
            final EditText editText = (EditText) this.f33427x.m35000c(C8607R.C8610id.etName);
            final TextView textView = (TextView) this.f33427x.m35000c(C8607R.C8610id.tvCount);
            this.f33427x.m35005a(new View.OnClickListener() { // from class: com.one.cucumber.ui.mine.-$$Lambda$UserManagerActivity$yaODnMIVjq3SAQGBq7KzcOzQ4Ck
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    UserManagerActivity.this.m38688a(editText, view);
                }
            }, C8607R.C8610id.tvSave, C8607R.C8610id.tvCancel);
            editText.addTextChangedListener(new TextWatcher() { // from class: com.one.cucumber.ui.mine.UserManagerActivity.11
                @Override // android.text.TextWatcher
                public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public void afterTextChanged(Editable editable) {
                    int length = editable.length();
                    TextView textView2 = textView;
                    textView2.setText(length + "/7");
                }
            });
        }
        this.f33427x.showAtLocation(getWindow().getDecorView(), 17, 0, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m38688a(EditText editText, View view) {
        if (view.getId() != C8607R.C8610id.tvSave) {
            this.f33427x.dismiss();
        } else if (TextUtils.isEmpty(editText.getText().toString())) {
            C10650ay.m36472a(C8607R.string.cant_input_empty);
        } else {
            m38680b(editText.getText().toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m38670f() {
        new RxPermissions(this).request("android.permission.CAMERA", "android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE").subscribe(new C994712());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.one.cucumber.ui.mine.UserManagerActivity$12 */
    /* loaded from: classes4.dex */
    public class C994712 implements AbstractC17742ag<Boolean> {
        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
        }

        C994712() {
        }

        /* renamed from: a */
        public void onNext(Boolean bool) {
            if (!bool.booleanValue()) {
                C10650ay.m36467a("请打开拍照和存储权限");
                return;
            }
            C17384c a = C17381b.m18542a(UserManagerActivity.this).m18538a(MimeType.ofImage(), true).m18519a(true).m18517b(true).m18515c(true).m18528a(C8607R.style.Matisse_theme1);
            a.m18523a(new C17399a(true, C10680c.m36263u() + ".imgProvider")).m18518b(1).m18513d(true).m18521a(CropImageView.Style.CIRCLE).m18511e(false).m18525a(new C17383a()).m18522a($$Lambda$UserManagerActivity$12$TnAnh_BZHKy9fFHQegAVvY7Mmk.INSTANCE).m18506j(2006);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public static /* synthetic */ void m38664a() {
            C8932e.m41311a("我的", C9025c.C9102z.C9110h.f30118a, C9025c.C9102z.C9110h.f30121d);
        }
    }

    /* renamed from: b */
    public void m38680b(String str) {
        showWaitingDialog();
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29164ag);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("aliasName", str);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        cucumberParams.setBodyContent(jSONObject.toString());
        cucumberParams.setAsJsonContent(true);
        Bundle bundle = new Bundle();
        bundle.putString("nice_name", str);
        cucumberParams.post(new CucumberCallback(this, 2001, new TypeToken<String>() { // from class: com.one.cucumber.ui.mine.UserManagerActivity.13
        }.getType(), bundle));
    }

    /* renamed from: a */
    public void m38691a(int i) {
        showWaitingDialog();
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29167aj);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("gender", i);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        cucumberParams.setBodyContent(jSONObject.toString());
        cucumberParams.setAsJsonContent(true);
        cucumberParams.post(new CucumberCallback(this, 2002, new TypeToken<String>() { // from class: com.one.cucumber.ui.mine.UserManagerActivity.2
        }.getType(), i));
    }

    /* renamed from: c */
    public void m38677c(String str) {
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29168ak);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(C17720u.f56303aa, str);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        cucumberParams.setBodyContent(jSONObject.toString());
        cucumberParams.setAsJsonContent(true);
        cucumberParams.post(new CucumberCallback(this, 2003));
    }

    /* renamed from: d */
    public void m38674d(String str) {
        showWaitingDialog();
        C1002b.m70391a(this.TAG).mo70346e("请求头像上传", new Object[0]);
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1003));
        cucumberParams.setMultipart(true);
        cucumberParams.addBodyParameter("file", new File(str), C21214b.f65834d);
        cucumberParams.post(new CucumberCallbackNoEny((ResponseObserver) this, 2004, (Class) null, 111111));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void m38666g(final String str) {
        showWaitingDialog();
        C8940b.m41306a(C8915i.f29221bk, String.class).m41250a("companion", str).m41245c(2).m41253a(new RequestCallback<String>() { // from class: com.one.cucumber.ui.mine.UserManagerActivity.3
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<String> baseModel2, boolean z) {
                int i;
                if (TextUtils.equals(str, "0")) {
                    i = C8607R.string.single;
                } else if (TextUtils.equals(str, "1")) {
                    i = C8607R.string.married;
                } else {
                    i = TextUtils.equals(str, "2") ? C8607R.string.loving : C8607R.string.no_setting;
                }
                UserManagerActivity.this.f33419p.setText(UserManagerActivity.this.getString(i));
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(BaseModel2<String> baseModel2, Throwable th) {
                super.onFail(baseModel2, th);
                C10650ay.m36467a(baseModel2.msg);
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                super.onFinish();
                UserManagerActivity.this.hideWaitingDialog();
            }
        });
    }

    /* renamed from: a */
    private void m38683a(Date date) {
        showWaitingDialog();
        final String format = new SimpleDateFormat("yyyy-MM-dd").format(date);
        C8940b.m41306a(C8915i.f29222bl, String.class).m41250a("birth", format).m41245c(2).m41253a(new RequestCallback<String>() { // from class: com.one.cucumber.ui.mine.UserManagerActivity.4
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<String> baseModel2, boolean z) {
                UserManagerActivity.this.m38668f(format);
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(BaseModel2<String> baseModel2, Throwable th) {
                super.onFail(baseModel2, th);
                C10650ay.m36467a(baseModel2.msg);
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                super.onFinish();
                UserManagerActivity.this.hideWaitingDialog();
            }
        });
    }

    /* renamed from: g */
    private void m38667g() {
        if (this.f33423t == null) {
            showWaitingDialog();
        }
        C8940b.m41306a(C8915i.f29333dq, UserExtraInfoBean.class).m41253a(new RequestCallback<UserExtraInfoBean>() { // from class: com.one.cucumber.ui.mine.UserManagerActivity.5
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<UserExtraInfoBean> baseModel2, boolean z) {
                if (baseModel2.dataList.size() > 0) {
                    UserManagerActivity.this.f33423t = baseModel2.dataList.get(0);
                    UserManagerActivity.this.m38665h();
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                super.onFinish();
                UserManagerActivity.this.hideWaitingDialog();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public void m38665h() {
        int i;
        int i2;
        UserInfoBean userInfoBean = this.f33422s;
        if (userInfoBean != null) {
            if (!TextUtils.isEmpty(userInfoBean.getAliasName())) {
                this.f33414k.setText(this.f33422s.getAliasName());
            }
            if (TextUtils.isEmpty(this.f33422s.getIcon())) {
                this.f33415l.setImageResource(C8607R.C8609drawable.mine_default_head);
            } else {
                C8930b.m41342a(this.f33415l, this.f33422s.getIcon());
            }
            int gender = this.f33422s.getGender();
            if (gender == 0) {
                i2 = C8607R.string.female;
            } else {
                i2 = gender == 1 ? C8607R.string.male : C8607R.string.no_setting;
            }
            this.f33416m.setText(getString(i2));
        }
        UserExtraInfoBean userExtraInfoBean = this.f33423t;
        if (userExtraInfoBean != null) {
            String a = this.f33426w.m36177a(userExtraInfoBean.getJob());
            if (TextUtils.isEmpty(a)) {
                a = getString(C8607R.string.no_setting);
            }
            this.f33418o.setText(a);
            m38668f(this.f33423t.getBirth());
            int companion = this.f33423t.getCompanion();
            if (companion == 0) {
                i = C8607R.string.single;
            } else {
                i = companion == 1 ? C8607R.string.married : companion == 2 ? C8607R.string.loving : C8607R.string.no_setting;
            }
            this.f33419p.setText(getString(i));
            String tagNames = TextUtils.isEmpty(this.f33423t.getTagNames()) ? null : this.f33423t.getTagNames();
            if (TextUtils.isEmpty(tagNames)) {
                tagNames = getString(TextUtils.isEmpty(this.f33423t.getPreferenceCustom()) ? C8607R.string.no_setting : C8607R.string.preference_custom);
            }
            this.f33420q.setText(tagNames);
            if (!TextUtils.isEmpty(this.f33423t.getUserDescs())) {
                this.f33421r.setText(this.f33423t.getUserDescs());
            }
        }
    }
}
