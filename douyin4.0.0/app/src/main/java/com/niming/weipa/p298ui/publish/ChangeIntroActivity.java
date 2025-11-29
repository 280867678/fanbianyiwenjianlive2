package com.niming.weipa.p298ui.publish;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.alipay.sdk.util.C1708j;
import com.blankj.utilcode.util.ToastUtils;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.niming.framework.net.Result;
import com.niming.framework.widget.TitleView;
import com.niming.weipa.C5205R;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.DateCenterModel;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.wechat.gogogo_0423.R;
import java.io.Serializable;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* compiled from: ChangeIntroActivity.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0002J\u0012\u0010\u0012\u001a\u00020\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u0011H\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u0017"}, m3940d2 = {"Lcom/niming/weipa/ui/publish/ChangeIntroActivity;", "Lcom/niming/weipa/base/BaseActivity;", "()V", "dateCenterModel", "Lcom/niming/weipa/model/DateCenterModel;", "getDateCenterModel", "()Lcom/niming/weipa/model/DateCenterModel;", "setDateCenterModel", "(Lcom/niming/weipa/model/DateCenterModel;)V", "isChangeContact", "", "()Z", "setChangeContact", "(Z)V", "getViewRes", "", "initUI", "", "initView", "savedInstanceState", "Landroid/os/Bundle;", "yuepaShopMyUpdate", "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.publish.ChangeIntroActivity */
/* loaded from: classes2.dex */
public final class ChangeIntroActivity extends BaseActivity {

    /* renamed from: a */
    public static final C6189a f31716a = new C6189a(null);

    /* renamed from: d */
    private static final int f31717d = 11;

    /* renamed from: e */
    private static final int f31718e = 22;
    @Nullable

    /* renamed from: b */
    private DateCenterModel f31719b;

    /* renamed from: c */
    private boolean f31720c = true;

    /* renamed from: f */
    private HashMap f31721f;

    @JvmStatic
    /* renamed from: a */
    public static final void m7754a(@NotNull Activity activity, boolean z, @NotNull DateCenterModel dateCenterModel) {
        f31716a.m7743a(activity, z, dateCenterModel);
    }

    /* renamed from: a */
    public View m7755a(int i) {
        if (this.f31721f == null) {
            this.f31721f = new HashMap();
        }
        View view = (View) this.f31721f.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f31721f.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: e */
    public void m7747e() {
        HashMap hashMap = this.f31721f;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.IActivity
    public int getViewRes() {
        return R.layout.activity_change_intro;
    }

    @Nullable
    /* renamed from: a */
    public final DateCenterModel m7756a() {
        return this.f31719b;
    }

    /* renamed from: a */
    public final void m7753a(@Nullable DateCenterModel dateCenterModel) {
        this.f31719b = dateCenterModel;
    }

    /* renamed from: a */
    public final void m7751a(boolean z) {
        this.f31720c = z;
    }

    /* renamed from: b */
    public final boolean m7750b() {
        return this.f31720c;
    }

    /* compiled from: ChangeIntroActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0007R\u0014\u0010\u0003\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006¨\u0006\u0011"}, m3940d2 = {"Lcom/niming/weipa/ui/publish/ChangeIntroActivity$Companion;", "", "()V", "CHANGE_REQUEST_CODE", "", "getCHANGE_REQUEST_CODE", "()I", "CHANGE_RESULT_CODE", "getCHANGE_RESULT_CODE", TtmlNode.f19458L, "", "activity", "Landroid/app/Activity;", "isChangeContact", "", "dateCenterModel", "Lcom/niming/weipa/model/DateCenterModel;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.publish.ChangeIntroActivity$a */
    /* loaded from: classes2.dex */
    public static final class C6189a {
        private C6189a() {
        }

        public /* synthetic */ C6189a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final int m7744a() {
            return ChangeIntroActivity.f31717d;
        }

        /* renamed from: b */
        public final int m7742b() {
            return ChangeIntroActivity.f31718e;
        }

        @JvmStatic
        /* renamed from: a */
        public final void m7743a(@NotNull Activity activity, boolean z, @NotNull DateCenterModel dateCenterModel) {
            Intrinsics.checkParameterIsNotNull(activity, "activity");
            Intrinsics.checkParameterIsNotNull(dateCenterModel, "dateCenterModel");
            Intent intent = new Intent(activity, ChangeIntroActivity.class);
            intent.putExtra("isChangeContact", z);
            intent.putExtra("dateCenterModel", dateCenterModel);
            activity.startActivityForResult(intent, m7744a());
        }
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void initView(@Nullable Bundle bundle) {
        super.initView(bundle);
        this.f31720c = getIntent().getBooleanExtra("isChangeContact", true);
        Serializable serializableExtra = getIntent().getSerializableExtra("dateCenterModel");
        if (serializableExtra != null) {
            if (serializableExtra != null) {
                this.f31719b = (DateCenterModel) serializableExtra;
            } else {
                throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.model.DateCenterModel");
            }
        }
        m7746f();
        if (this.f31720c) {
            initTitle((TitleView) m7755a(C5205R.C5207id.titleView), "联系方式");
        } else {
            initTitle((TitleView) m7755a(C5205R.C5207id.titleView), "服务介绍");
        }
        ((TitleView) m7755a(C5205R.C5207id.titleView)).m11733a("保存", new View$OnClickListenerC6193e());
    }

    /* compiled from: ChangeIntroActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.publish.ChangeIntroActivity$e */
    /* loaded from: classes2.dex */
    static final class View$OnClickListenerC6193e implements View.OnClickListener {
        View$OnClickListenerC6193e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ChangeIntroActivity.this.m7745g();
        }
    }

    /* compiled from: ChangeIntroActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J*\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016J*\u0010\f\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016¨\u0006\u000e"}, m3940d2 = {"com/niming/weipa/ui/publish/ChangeIntroActivity$initUI$1", "Landroid/text/TextWatcher;", "afterTextChanged", "", "s", "Landroid/text/Editable;", "beforeTextChanged", "", TtmlNode.f19458L, "", "count", "after", "onTextChanged", "before", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.publish.ChangeIntroActivity$b */
    /* loaded from: classes2.dex */
    public static final class C6190b implements TextWatcher {
        @Override // android.text.TextWatcher
        public void beforeTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
        }

        C6190b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(@NotNull Editable s) {
            Intrinsics.checkParameterIsNotNull(s, "s");
            if (ChangeIntroActivity.this.m7750b()) {
                TextView tvTextNum = (TextView) ChangeIntroActivity.this.m7755a(C5205R.C5207id.tvTextNum);
                Intrinsics.checkExpressionValueIsNotNull(tvTextNum, "tvTextNum");
                tvTextNum.setText(s.toString().length() + "/100");
                return;
            }
            TextView tvTextNum2 = (TextView) ChangeIntroActivity.this.m7755a(C5205R.C5207id.tvTextNum);
            Intrinsics.checkExpressionValueIsNotNull(tvTextNum2, "tvTextNum");
            tvTextNum2.setText(s.toString().length() + "/300");
        }
    }

    /* renamed from: f */
    private final void m7746f() {
        String serving_intro;
        String contact;
        ((EditText) m7755a(C5205R.C5207id.etContent)).addTextChangedListener(new C6190b());
        String str = null;
        if (this.f31720c) {
            TextView tvContact = (TextView) m7755a(C5205R.C5207id.tvContact);
            Intrinsics.checkExpressionValueIsNotNull(tvContact, "tvContact");
            tvContact.setText("联系方式");
            EditText etContent = (EditText) m7755a(C5205R.C5207id.etContent);
            Intrinsics.checkExpressionValueIsNotNull(etContent, "etContent");
            etContent.setHint("请填写联系方式");
            EditText etContent2 = (EditText) m7755a(C5205R.C5207id.etContent);
            Intrinsics.checkExpressionValueIsNotNull(etContent2, "etContent");
            etContent2.setFilters(new InputFilter[]{new C6191c(100)});
            DateCenterModel dateCenterModel = this.f31719b;
            if (!TextUtils.isEmpty(dateCenterModel != null ? dateCenterModel.getContact() : null)) {
                EditText editText = (EditText) m7755a(C5205R.C5207id.etContent);
                DateCenterModel dateCenterModel2 = this.f31719b;
                if (dateCenterModel2 != null) {
                    str = dateCenterModel2.getContact();
                }
                editText.setText(str);
                DateCenterModel dateCenterModel3 = this.f31719b;
                if (!(dateCenterModel3 == null || (contact = dateCenterModel3.getContact()) == null)) {
                    ((EditText) m7755a(C5205R.C5207id.etContent)).setSelection(contact.length());
                }
            }
            TextView tvTextNum = (TextView) m7755a(C5205R.C5207id.tvTextNum);
            Intrinsics.checkExpressionValueIsNotNull(tvTextNum, "tvTextNum");
            tvTextNum.setText("0/100");
            TextView tvTips = (TextView) m7755a(C5205R.C5207id.tvTips);
            Intrinsics.checkExpressionValueIsNotNull(tvTips, "tvTips");
            tvTips.setText("例\nXV：XXXXXXXXXX\nQQ：XXXXXXXXX\n电话：XXXXXXXXXX");
            return;
        }
        TextView tvContact2 = (TextView) m7755a(C5205R.C5207id.tvContact);
        Intrinsics.checkExpressionValueIsNotNull(tvContact2, "tvContact");
        tvContact2.setText("服务介绍");
        EditText etContent3 = (EditText) m7755a(C5205R.C5207id.etContent);
        Intrinsics.checkExpressionValueIsNotNull(etContent3, "etContent");
        etContent3.setHint("请填写服务介绍");
        EditText etContent4 = (EditText) m7755a(C5205R.C5207id.etContent);
        Intrinsics.checkExpressionValueIsNotNull(etContent4, "etContent");
        etContent4.setFilters(new InputFilter[]{new C6192d(IjkMediaCodecInfo.f37905e)});
        DateCenterModel dateCenterModel4 = this.f31719b;
        if (!TextUtils.isEmpty(dateCenterModel4 != null ? dateCenterModel4.getServing_intro() : null)) {
            EditText editText2 = (EditText) m7755a(C5205R.C5207id.etContent);
            DateCenterModel dateCenterModel5 = this.f31719b;
            if (dateCenterModel5 != null) {
                str = dateCenterModel5.getServing_intro();
            }
            editText2.setText(str);
            DateCenterModel dateCenterModel6 = this.f31719b;
            if (!(dateCenterModel6 == null || (serving_intro = dateCenterModel6.getServing_intro()) == null)) {
                ((EditText) m7755a(C5205R.C5207id.etContent)).setSelection(serving_intro.length());
            }
        }
        TextView tvTextNum2 = (TextView) m7755a(C5205R.C5207id.tvTextNum);
        Intrinsics.checkExpressionValueIsNotNull(tvTextNum2, "tvTextNum");
        tvTextNum2.setText("0/300");
        TextView tvTips2 = (TextView) m7755a(C5205R.C5207id.tvTips);
        Intrinsics.checkExpressionValueIsNotNull(tvTips2, "tvTips");
        tvTips2.setText("请详细填写服务介绍\n1、服务地区\n2、MM人数\n3、MM质量\n4、MM年龄\n5、服务项目\n6、服务过程\n等");
    }

    /* compiled from: ChangeIntroActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m3940d2 = {"com/niming/weipa/ui/publish/ChangeIntroActivity$initUI$2", "Landroid/text/InputFilter$LengthFilter;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.publish.ChangeIntroActivity$c */
    /* loaded from: classes2.dex */
    public static final class C6191c extends InputFilter.LengthFilter {
        C6191c(int i) {
            super(i);
        }
    }

    /* compiled from: ChangeIntroActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m3940d2 = {"com/niming/weipa/ui/publish/ChangeIntroActivity$initUI$4", "Landroid/text/InputFilter$LengthFilter;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.publish.ChangeIntroActivity$d */
    /* loaded from: classes2.dex */
    public static final class C6192d extends InputFilter.LengthFilter {
        C6192d(int i) {
            super(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public final void m7745g() {
        String str = "";
        String str2 = "";
        String str3 = null;
        if (this.f31720c) {
            EditText etContent = (EditText) m7755a(C5205R.C5207id.etContent);
            Intrinsics.checkExpressionValueIsNotNull(etContent, "etContent");
            str = etContent.getText().toString();
            DateCenterModel dateCenterModel = this.f31719b;
            if (dateCenterModel != null) {
                str3 = dateCenterModel.getContact();
            }
            if (Intrinsics.areEqual(str, str3)) {
                finish();
                return;
            }
        } else {
            EditText etContent2 = (EditText) m7755a(C5205R.C5207id.etContent);
            Intrinsics.checkExpressionValueIsNotNull(etContent2, "etContent");
            str2 = etContent2.getText().toString();
            DateCenterModel dateCenterModel2 = this.f31719b;
            if (dateCenterModel2 != null) {
                str3 = dateCenterModel2.getServing_intro();
            }
            if (Intrinsics.areEqual(str, str3)) {
                finish();
                return;
            }
        }
        HttpHelper2.m11293a().m11209f(str, str2, new C6194f());
    }

    /* compiled from: ChangeIntroActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/publish/ChangeIntroActivity$yuepaShopMyUpdate$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.publish.ChangeIntroActivity$f */
    /* loaded from: classes2.dex */
    public static final class C6194f extends AbsHttpCallback {
        C6194f() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                ToastUtils.m30052a("修改成功", new Object[0]);
                Intent intent = new Intent();
                intent.putExtra("isChangeContact", ChangeIntroActivity.this.m7750b());
                EditText etContent = (EditText) ChangeIntroActivity.this.m7755a(C5205R.C5207id.etContent);
                Intrinsics.checkExpressionValueIsNotNull(etContent, "etContent");
                intent.putExtra(FirebaseAnalytics.C4375b.f24926N, etContent.getText().toString());
                ChangeIntroActivity.this.setResult(ChangeIntroActivity.f31716a.m7742b(), intent);
                ChangeIntroActivity.this.finish();
                return;
            }
            ToastUtils.m30052a(result.getMessage(), new Object[0]);
        }
    }
}
