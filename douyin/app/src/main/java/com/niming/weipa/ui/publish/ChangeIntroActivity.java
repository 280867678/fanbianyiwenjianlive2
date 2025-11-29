package com.niming.weipa.ui.publish;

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
import com.blankj.utilcode.util.ToastUtils;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.niming.framework.net.Result;
import com.niming.framework.widget.TitleView;
import com.niming.weipa.R;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.DateCenterModel;
import java.io.Serializable;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.danmaku.ijk.media.player.h;

/* compiled from: ChangeIntroActivity.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0002J\u0012\u0010\u0012\u001a\u00020\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u0011H\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/niming/weipa/ui/publish/ChangeIntroActivity;", "Lcom/niming/weipa/base/BaseActivity;", "()V", "dateCenterModel", "Lcom/niming/weipa/model/DateCenterModel;", "getDateCenterModel", "()Lcom/niming/weipa/model/DateCenterModel;", "setDateCenterModel", "(Lcom/niming/weipa/model/DateCenterModel;)V", "isChangeContact", "", "()Z", "setChangeContact", "(Z)V", "getViewRes", "", "initUI", "", "initView", "savedInstanceState", "Landroid/os/Bundle;", "yuepaShopMyUpdate", "Companion", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class ChangeIntroActivity extends BaseActivity {
    @Nullable
    private DateCenterModel o0;
    private boolean p0 = true;
    private HashMap q0;
    public static final a t0 = new a(null);
    private static final int r0 = 11;
    private static final int s0 = 22;

    /* compiled from: ChangeIntroActivity.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        private a() {
        }

        public final int a() {
            return ChangeIntroActivity.r0;
        }

        public final int b() {
            return ChangeIntroActivity.s0;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final void a(@NotNull Activity activity, boolean z, @NotNull DateCenterModel dateCenterModel) {
            Intrinsics.checkParameterIsNotNull(activity, "activity");
            Intrinsics.checkParameterIsNotNull(dateCenterModel, "dateCenterModel");
            Intent intent = new Intent(activity, ChangeIntroActivity.class);
            intent.putExtra("isChangeContact", z);
            intent.putExtra("dateCenterModel", dateCenterModel);
            activity.startActivityForResult(intent, a());
        }
    }

    /* compiled from: ChangeIntroActivity.kt */
    /* loaded from: classes2.dex */
    public static final class b implements TextWatcher {
        b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(@NotNull Editable s) {
            Intrinsics.checkParameterIsNotNull(s, "s");
            if (ChangeIntroActivity.this.d()) {
                TextView tvTextNum = (TextView) ChangeIntroActivity.this.a(R.id.tvTextNum);
                Intrinsics.checkExpressionValueIsNotNull(tvTextNum, "tvTextNum");
                tvTextNum.setText(s.toString().length() + "/100");
                return;
            }
            TextView tvTextNum2 = (TextView) ChangeIntroActivity.this.a(R.id.tvTextNum);
            Intrinsics.checkExpressionValueIsNotNull(tvTextNum2, "tvTextNum");
            tvTextNum2.setText(s.toString().length() + "/300");
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    /* compiled from: ChangeIntroActivity.kt */
    /* loaded from: classes2.dex */
    public static final class c extends InputFilter.LengthFilter {
        c(int i) {
            super(i);
        }
    }

    /* compiled from: ChangeIntroActivity.kt */
    /* loaded from: classes2.dex */
    public static final class d extends InputFilter.LengthFilter {
        d(int i) {
            super(i);
        }
    }

    /* compiled from: ChangeIntroActivity.kt */
    /* loaded from: classes2.dex */
    static final class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ChangeIntroActivity.this.j();
        }
    }

    /* compiled from: ChangeIntroActivity.kt */
    /* loaded from: classes2.dex */
    public static final class f extends com.niming.weipa.e.a {
        f() {
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                ToastUtils.c("修改成功", new Object[0]);
                Intent intent = new Intent();
                intent.putExtra("isChangeContact", ChangeIntroActivity.this.d());
                EditText etContent = (EditText) ChangeIntroActivity.this.a(R.id.etContent);
                Intrinsics.checkExpressionValueIsNotNull(etContent, "etContent");
                intent.putExtra(FirebaseAnalytics.b.N, etContent.getText().toString());
                ChangeIntroActivity.this.setResult(ChangeIntroActivity.t0.b(), intent);
                ChangeIntroActivity.this.finish();
                return;
            }
            ToastUtils.c(result.getMessage(), new Object[0]);
        }
    }

    @JvmStatic
    public static final void a(@NotNull Activity activity, boolean z, @NotNull DateCenterModel dateCenterModel) {
        t0.a(activity, z, dateCenterModel);
    }

    private final void i() {
        String serving_intro;
        String contact;
        ((EditText) a(R.id.etContent)).addTextChangedListener(new b());
        String str = null;
        if (this.p0) {
            TextView tvContact = (TextView) a(R.id.tvContact);
            Intrinsics.checkExpressionValueIsNotNull(tvContact, "tvContact");
            tvContact.setText("联系方式");
            EditText etContent = (EditText) a(R.id.etContent);
            Intrinsics.checkExpressionValueIsNotNull(etContent, "etContent");
            etContent.setHint("请填写联系方式");
            EditText etContent2 = (EditText) a(R.id.etContent);
            Intrinsics.checkExpressionValueIsNotNull(etContent2, "etContent");
            etContent2.setFilters(new InputFilter[]{new c(100)});
            DateCenterModel dateCenterModel = this.o0;
            if (!TextUtils.isEmpty(dateCenterModel != null ? dateCenterModel.getContact() : null)) {
                EditText editText = (EditText) a(R.id.etContent);
                DateCenterModel dateCenterModel2 = this.o0;
                if (dateCenterModel2 != null) {
                    str = dateCenterModel2.getContact();
                }
                editText.setText(str);
                DateCenterModel dateCenterModel3 = this.o0;
                if (!(dateCenterModel3 == null || (contact = dateCenterModel3.getContact()) == null)) {
                    ((EditText) a(R.id.etContent)).setSelection(contact.length());
                }
            }
            TextView tvTextNum = (TextView) a(R.id.tvTextNum);
            Intrinsics.checkExpressionValueIsNotNull(tvTextNum, "tvTextNum");
            tvTextNum.setText("0/100");
            TextView tvTips = (TextView) a(R.id.tvTips);
            Intrinsics.checkExpressionValueIsNotNull(tvTips, "tvTips");
            tvTips.setText("例\nXV：XXXXXXXXXX\nQQ：XXXXXXXXX\n电话：XXXXXXXXXX");
            return;
        }
        TextView tvContact2 = (TextView) a(R.id.tvContact);
        Intrinsics.checkExpressionValueIsNotNull(tvContact2, "tvContact");
        tvContact2.setText("服务介绍");
        EditText etContent3 = (EditText) a(R.id.etContent);
        Intrinsics.checkExpressionValueIsNotNull(etContent3, "etContent");
        etContent3.setHint("请填写服务介绍");
        EditText etContent4 = (EditText) a(R.id.etContent);
        Intrinsics.checkExpressionValueIsNotNull(etContent4, "etContent");
        etContent4.setFilters(new InputFilter[]{new d(h.i)});
        DateCenterModel dateCenterModel4 = this.o0;
        if (!TextUtils.isEmpty(dateCenterModel4 != null ? dateCenterModel4.getServing_intro() : null)) {
            EditText editText2 = (EditText) a(R.id.etContent);
            DateCenterModel dateCenterModel5 = this.o0;
            if (dateCenterModel5 != null) {
                str = dateCenterModel5.getServing_intro();
            }
            editText2.setText(str);
            DateCenterModel dateCenterModel6 = this.o0;
            if (!(dateCenterModel6 == null || (serving_intro = dateCenterModel6.getServing_intro()) == null)) {
                ((EditText) a(R.id.etContent)).setSelection(serving_intro.length());
            }
        }
        TextView tvTextNum2 = (TextView) a(R.id.tvTextNum);
        Intrinsics.checkExpressionValueIsNotNull(tvTextNum2, "tvTextNum");
        tvTextNum2.setText("0/300");
        TextView tvTips2 = (TextView) a(R.id.tvTips);
        Intrinsics.checkExpressionValueIsNotNull(tvTips2, "tvTips");
        tvTips2.setText("请详细填写服务介绍\n1、服务地区\n2、MM人数\n3、MM质量\n4、MM年龄\n5、服务项目\n6、服务过程\n等");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j() {
        String str;
        String str2 = null;
        String str3 = "";
        if (this.p0) {
            EditText etContent = (EditText) a(R.id.etContent);
            Intrinsics.checkExpressionValueIsNotNull(etContent, "etContent");
            str = etContent.getText().toString();
            DateCenterModel dateCenterModel = this.o0;
            if (dateCenterModel != null) {
                str2 = dateCenterModel.getContact();
            }
            if (Intrinsics.areEqual(str, str2)) {
                finish();
                return;
            }
        } else {
            EditText etContent2 = (EditText) a(R.id.etContent);
            Intrinsics.checkExpressionValueIsNotNull(etContent2, "etContent");
            str3 = etContent2.getText().toString();
            DateCenterModel dateCenterModel2 = this.o0;
            if (dateCenterModel2 != null) {
                str2 = dateCenterModel2.getServing_intro();
            }
            if (Intrinsics.areEqual(str3, str2)) {
                finish();
                return;
            }
            str = str3;
        }
        com.niming.weipa.e.c.b().j(str, str3, new f());
    }

    public View a(int i) {
        if (this.q0 == null) {
            this.q0 = new HashMap();
        }
        View view = (View) this.q0.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.q0.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public void b() {
        HashMap hashMap = this.q0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public final void b(boolean z) {
        this.p0 = z;
    }

    @Nullable
    public final DateCenterModel c() {
        return this.o0;
    }

    public final boolean d() {
        return this.p0;
    }

    @Override // com.niming.framework.base.e
    public int getViewRes() {
        return com.wechat.zeroone_twenty_five_0125.R.layout.activity_change_intro;
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.e
    public void initView(@Nullable Bundle bundle) {
        super.initView(bundle);
        this.p0 = getIntent().getBooleanExtra("isChangeContact", true);
        Serializable serializableExtra = getIntent().getSerializableExtra("dateCenterModel");
        if (serializableExtra != null) {
            if (serializableExtra != null) {
                this.o0 = (DateCenterModel) serializableExtra;
            } else {
                throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.model.DateCenterModel");
            }
        }
        i();
        if (this.p0) {
            initTitle((TitleView) a(R.id.titleView), "联系方式");
        } else {
            initTitle((TitleView) a(R.id.titleView), "服务介绍");
        }
        ((TitleView) a(R.id.titleView)).b("保存", new e());
    }

    public final void a(@Nullable DateCenterModel dateCenterModel) {
        this.o0 = dateCenterModel;
    }
}
