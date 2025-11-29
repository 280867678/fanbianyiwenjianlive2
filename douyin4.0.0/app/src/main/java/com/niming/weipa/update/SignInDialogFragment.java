package com.niming.weipa.update;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.lzy.okgo.OkGo;
import com.lzy.okgo.model.Progress;
import com.niming.framework.base.BaseDialogFragment;
import com.niming.framework.image.GlideApp;
import com.niming.framework.image.GlideRequest;
import com.niming.weipa.model.SignInModel;
import com.niming.weipa.p294b.ImageLoaderUtils;
import com.niming.weipa.p298ui.main.SignInDetailActivity;
import com.niming.weipa.utils.FireBaseUtil;
import com.wechat.gogogo_0423.R;
import java.io.Serializable;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: SignInDialogFragment.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u0000 #2\u00020\u0001:\u0002#$B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u0014H\u0014J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0014J\b\u0010\u001a\u001a\u00020\u0017H\u0016J\u000e\u0010\u001b\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\nJ\u0010\u0010\u001c\u001a\u00020\u00172\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eJ\u001a\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"H\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u00020\fX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006%"}, m3940d2 = {"Lcom/niming/weipa/update/SignInDialogFragment;", "Lcom/niming/framework/base/BaseDialogFragment;", "()V", "ivSignIn", "Landroid/widget/ImageView;", "getIvSignIn", "()Landroid/widget/ImageView;", "setIvSignIn", "(Landroid/widget/ImageView;)V", "onSignInDialogFragmentListener", "Lcom/niming/weipa/update/SignInDialogFragment$OnSignInDialogFragmentListener;", "signInModel", "Lcom/niming/weipa/model/SignInModel;", "getSignInModel", "()Lcom/niming/weipa/model/SignInModel;", "setSignInModel", "(Lcom/niming/weipa/model/SignInModel;)V", "getDimAmount", "", "getGravity", "", "getViewRes", "initView", "", "view", "Landroid/view/View;", "onDestroy", "setOnSignInDialogFragmentListener", "show", "activity", "Landroid/app/Activity;", "manager", "Landroidx/fragment/app/FragmentManager;", Progress.TAG, "", "Companion", "OnSignInDialogFragmentListener", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* loaded from: classes2.dex */
public final class SignInDialogFragment extends BaseDialogFragment {

    /* renamed from: d */
    public static final C6504a f32492d = new C6504a(null);
    @NotNull

    /* renamed from: a */
    public SignInModel f32493a;
    @NotNull

    /* renamed from: b */
    public ImageView f32494b;

    /* renamed from: e */
    private AbstractC6505b f32495e;

    /* renamed from: f */
    private HashMap f32496f;

    /* compiled from: SignInDialogFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&¨\u0006\u0005"}, m3940d2 = {"Lcom/niming/weipa/update/SignInDialogFragment$OnSignInDialogFragmentListener;", "", "dismiss", "", "show", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.update.SignInDialogFragment$b */
    /* loaded from: classes2.dex */
    public interface AbstractC6505b {
        /* renamed from: a */
        void m6751a();

        /* renamed from: b */
        void m6750b();
    }

    /* renamed from: a */
    public View m6760a(int i) {
        if (this.f32496f == null) {
            this.f32496f = new HashMap();
        }
        View view = (View) this.f32496f.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f32496f.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: c */
    public float mo6178c() {
        return 0.7f;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: d */
    public int mo6177d() {
        return 17;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: f */
    protected int mo6175f() {
        return R.layout.dialog_fragment_sign_in;
    }

    /* renamed from: h */
    public void m6753h() {
        HashMap hashMap = this.f32496f;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.BaseDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        m6753h();
    }

    /* renamed from: a */
    public final void m6757a(@NotNull SignInModel signInModel) {
        Intrinsics.checkParameterIsNotNull(signInModel, "<set-?>");
        this.f32493a = signInModel;
    }

    @NotNull
    /* renamed from: e */
    public final SignInModel m6755e() {
        SignInModel signInModel = this.f32493a;
        if (signInModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("signInModel");
        }
        return signInModel;
    }

    /* renamed from: a */
    public final void m6758a(@NotNull ImageView imageView) {
        Intrinsics.checkParameterIsNotNull(imageView, "<set-?>");
        this.f32494b = imageView;
    }

    @NotNull
    /* renamed from: g */
    public final ImageView m6754g() {
        ImageView imageView = this.f32494b;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivSignIn");
        }
        return imageView;
    }

    /* compiled from: SignInDialogFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, m3940d2 = {"Lcom/niming/weipa/update/SignInDialogFragment$Companion;", "", "()V", "instance", "Lcom/niming/weipa/update/SignInDialogFragment;", "signInModel", "Lcom/niming/weipa/model/SignInModel;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.update.SignInDialogFragment$a */
    /* loaded from: classes2.dex */
    public static final class C6504a {
        private C6504a() {
        }

        public /* synthetic */ C6504a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final SignInDialogFragment m6752a(@NotNull SignInModel signInModel) {
            Intrinsics.checkParameterIsNotNull(signInModel, "signInModel");
            Bundle bundle = new Bundle();
            bundle.putSerializable("SignInModel", signInModel);
            SignInDialogFragment signInDialogFragment = new SignInDialogFragment();
            signInDialogFragment.setArguments(bundle);
            return signInDialogFragment;
        }
    }

    @NotNull
    /* renamed from: a */
    public final SignInDialogFragment m6756a(@NotNull AbstractC6505b onSignInDialogFragmentListener) {
        Intrinsics.checkParameterIsNotNull(onSignInDialogFragmentListener, "onSignInDialogFragmentListener");
        this.f32495e = onSignInDialogFragmentListener;
        return this;
    }

    @Override // com.niming.framework.base.BaseDialogFragment, android.support.p002v4.app.BaseDialogFragment, androidx.fragment.app.DialogFragment
    public void show(@NotNull FragmentManager manager, @Nullable String str) {
        Intrinsics.checkParameterIsNotNull(manager, "manager");
        AbstractC6505b bVar = this.f32495e;
        if (bVar != null) {
            bVar.m6751a();
        }
        super.show(manager, str);
    }

    @Override // com.niming.framework.base.BaseDialogFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        AbstractC6505b bVar = this.f32495e;
        if (bVar != null) {
            bVar.m6750b();
        }
        super.onDestroy();
        OkGo.m12789a().m12782a(this);
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    protected void mo6183a(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("SignInModel") : null;
        if (serializable != null) {
            this.f32493a = (SignInModel) serializable;
            ((ImageView) view.findViewById(R.id.ivCancel)).setOnClickListener(new View$OnClickListenerC6506c());
            ((TextView) view.findViewById(R.id.tvDetails)).setOnClickListener(new View$OnClickListenerC6507d());
            View findViewById = view.findViewById(R.id.tvDiamondNum);
            Intrinsics.checkExpressionValueIsNotNull(findViewById, "view.findViewById<TextView>(R.id.tvDiamondNum)");
            TextView textView = (TextView) findViewById;
            SignInModel signInModel = this.f32493a;
            if (signInModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("signInModel");
            }
            SignInModel.SignInfoBean signInfoBean = signInModel.sign_info;
            Intrinsics.checkExpressionValueIsNotNull(signInfoBean, "signInModel.sign_info");
            textView.setText(signInfoBean.getCoins());
            View findViewById2 = view.findViewById(R.id.tvContent);
            Intrinsics.checkExpressionValueIsNotNull(findViewById2, "view.findViewById<TextView>(R.id.tvContent)");
            TextView textView2 = (TextView) findViewById2;
            StringBuilder sb = new StringBuilder();
            sb.append("已連續簽到");
            SignInModel signInModel2 = this.f32493a;
            if (signInModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("signInModel");
            }
            SignInModel.SignInfoBean signInfoBean2 = signInModel2.sign_info;
            Intrinsics.checkExpressionValueIsNotNull(signInfoBean2, "signInModel.sign_info");
            sb.append(signInfoBean2.getSign());
            sb.append((char) 22825);
            textView2.setText(sb.toString());
            View findViewById3 = view.findViewById(R.id.ivSignIn);
            Intrinsics.checkExpressionValueIsNotNull(findViewById3, "view.findViewById(R.id.ivSignIn)");
            this.f32494b = (ImageView) findViewById3;
            SignInModel signInModel3 = this.f32493a;
            if (signInModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("signInModel");
            }
            SignInModel.SignInfoBean sign_info = signInModel3.getSign_info();
            Intrinsics.checkExpressionValueIsNotNull(sign_info, "signInModel.getSign_info()");
            int sign = sign_info.getSign();
            SignInModel signInModel4 = this.f32493a;
            if (signInModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("signInModel");
            }
            SignInModel.SignIniBean sign_ini = signInModel4.getSign_ini();
            Intrinsics.checkExpressionValueIsNotNull(sign_ini, "signInModel.getSign_ini()");
            SignInModel.SignIniBean.IniBean iniBean = sign_ini.getIni().get(sign - 1);
            Intrinsics.checkExpressionValueIsNotNull(iniBean, "signInModel.getSign_ini().ini[sign - 1]");
            String cover = iniBean.getCover();
            if (!ImageLoaderUtils.m11524a(getActivity())) {
                FragmentActivity activity = getActivity();
                if (activity == null) {
                    Intrinsics.throwNpe();
                }
                GlideRequest<Drawable> Z = GlideApp.m12027a(activity).mo11805b(cover).mo11832m().mo11830o().mo11836k();
                ImageView imageView = this.f32494b;
                if (imageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivSignIn");
                }
                Z.m28499a(imageView);
                return;
            }
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.model.SignInModel");
    }

    /* compiled from: SignInDialogFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.update.SignInDialogFragment$c */
    /* loaded from: classes2.dex */
    static final class View$OnClickListenerC6506c implements View.OnClickListener {
        View$OnClickListenerC6506c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            SignInDialogFragment.this.dismissAllowingStateLoss();
        }
    }

    /* compiled from: SignInDialogFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.update.SignInDialogFragment$d */
    /* loaded from: classes2.dex */
    static final class View$OnClickListenerC6507d implements View.OnClickListener {
        View$OnClickListenerC6507d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            FireBaseUtil.m6459a().m6456a("签到标签-点击查看详情");
            SignInDialogFragment.this.dismissAllowingStateLoss();
            SignInDetailActivity.C5945a aVar = SignInDetailActivity.f31156c;
            Context context = SignInDialogFragment.this.getContext();
            if (context == null) {
                Intrinsics.throwNpe();
            }
            Intrinsics.checkExpressionValueIsNotNull(context, "context!!");
            aVar.m8629a(context, SignInDialogFragment.this.m6755e());
        }
    }

    /* renamed from: a */
    public final void m6759a(@Nullable Activity activity) {
        if (activity instanceof FragmentActivity) {
            FragmentManager supportFragmentManager = ((FragmentActivity) activity).getSupportFragmentManager();
            Intrinsics.checkExpressionValueIsNotNull(supportFragmentManager, "activity.supportFragmentManager");
            show(supportFragmentManager, getClass().getSimpleName());
        }
    }
}
