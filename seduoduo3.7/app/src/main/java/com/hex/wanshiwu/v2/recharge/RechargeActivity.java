package com.hex.wanshiwu.v2.recharge;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.util.Log;
import com.aiyouni.sdd67.R;
import com.awesomedialog.blennersilva.awesomedialoglibrary.AwesomeInfoDialog;
import com.awesomedialog.blennersilva.awesomedialoglibrary.AwesomeProgressDialog;
import com.awesomedialog.blennersilva.awesomedialoglibrary.interfaces.Closure;
import com.fanchen.imovie.util.DeviceUtil;
import com.fanchen.imovie.util.SystemUtil;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.hex.entity.PayMake;
import com.hex.entity.PayParam;
import com.hex.entity.PayQuery;
import com.hex.entity.UserLogin;
import com.hex.entity.UserReg;
import com.hex.specific.api.SpecificApi;
import com.hex.specific.config.SpecificConfig;
import com.hex.wanshiwu.http.Result;
import com.hex.wanshiwu.http.RetrofitClient;
import com.hex.wanshiwu.http.RetrofitResultObserver;
import com.hex.wanshiwu.http.api.BDHttpApi;
import com.hex.wanshiwu.ui.DialogUtil;
import com.hex.wanshiwu.v2.core.component.SingleFragmentActivity;
import com.hex.wanshiwu.v2.event.LoginSuccessEvent;
import com.hex.wanshiwu.v2.event.RefreshVIPEvent;
import com.hex.wanshiwu.v2.fuck.Fuck;
import com.hex.wanshiwu.v2.model.account.Account;
import com.hex.wanshiwu.v2.p353na.NativeInvoker;
import com.hex.wanshiwu.v2.repository.AccountRepo;
import com.hex.wanshiwu.v2.repository.SPRepo;
import com.hex.wanshiwu.v2.util.AccountUtil;
import com.hex.wanshiwu.v2.util.RandomStringGenerator;
import com.hex.wanshiwu.util.MD5;
import com.hex.wanshiwu.util.RouterUtil;
import com.hjq.toast.ToastUtils;
import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.lang.reflect.Type;
import java.util.concurrent.Callable;
import kotlin.Triple;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: RechargeActivity.kt */
/* renamed from: com.hex.wanshiwu.v2.recharge.RechargeActivity */
/* loaded from: classes2.dex */
public final class RechargeActivity extends SingleFragmentActivity<RechargeFragmentV2Fragment> implements ChargeItemAdapter.OnChargeItemSelectListener, ChoosePayChannelFragment.OnPayChannelChooseListener, DialogUtil.OnEditDialogListener {
    @NotNull
    public static final Companion Companion = new Companion(null);

    /* renamed from: A */
    public AwesomeInfoDialog f32224A;

    /* renamed from: F */
    public int f32229F;
    @Nullable

    /* renamed from: J */
    public Dialog f32233J;
    @Nullable

    /* renamed from: t */
    public PayParam f32234t;
    @NotNull

    /* renamed from: u */
    public String f32235u;

    /* renamed from: v */
    public AwesomeProgressDialog f32236v;

    /* renamed from: w */
    public AwesomeProgressDialog f32237w;

    /* renamed from: x */
    public AwesomeInfoDialog f32238x;

    /* renamed from: y */
    public AwesomeInfoDialog f32239y;

    /* renamed from: z */
    public AwesomeInfoDialog f32240z;
    @NotNull

    /* renamed from: B */
    public CompositeDisposable f32225B = new CompositeDisposable();
    @NotNull

    /* renamed from: C */
    public String f32226C = "";
    @NotNull

    /* renamed from: D */
    public String f32227D = "";
    @NotNull

    /* renamed from: E */
    public final LoopPayStatusHandler f32228E = new LoopPayStatusHandler(this);
    @NotNull

    /* renamed from: G */
    public final Gson f32230G = new Gson();

    /* renamed from: H */
    public final Type f32231H = new TypeToken<Result<UserReg>>() { // from class: com.hex.wanshiwu.v2.recharge.RechargeActivity$visitorRegisterType$1
    }.getType();

    /* renamed from: I */
    public final Type f32232I = new TypeToken<Result<UserLogin>>() { // from class: com.hex.wanshiwu.v2.recharge.RechargeActivity$visitorLoginType$1
    }.getType();

    /* compiled from: RechargeActivity.kt */
    /* renamed from: com.hex.wanshiwu.v2.recharge.RechargeActivity$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        /* renamed from: a */
        public final Intent m9119a(@NotNull Context context) {
            Intrinsics.m3923c(context, "context");
            return new Intent(context, RechargeActivity.class);
        }
    }

    /* compiled from: RechargeActivity.kt */
    /* renamed from: com.hex.wanshiwu.v2.recharge.RechargeActivity$LoopPayStatusHandler */
    /* loaded from: classes2.dex */
    public static final class LoopPayStatusHandler extends Handler {
        @NotNull

        /* renamed from: a */
        public final WeakReference<RechargeActivity> f32241a;

        public LoopPayStatusHandler(@NotNull RechargeActivity activity) {
            Intrinsics.m3923c(activity, "activity");
            this.f32241a = new WeakReference<>(activity);
        }

        @Override // android.os.Handler
        public void handleMessage(@NotNull Message msg) {
            Intrinsics.m3923c(msg, "msg");
            RechargeActivity rechargeActivity = this.f32241a.get();
            if (rechargeActivity != null && msg.what == 1000) {
                rechargeActivity.m9132n();
            }
        }
    }

    public RechargeActivity() {
        String simpleName = RechargeActivity.class.getSimpleName();
        Intrinsics.m3926b(simpleName, "RechargeActivity::class.java.simpleName");
        this.f32235u = simpleName;
    }

    @JvmStatic
    @NotNull
    public static final Intent newIntent(@NotNull Context context) {
        return Companion.m9119a(context);
    }

    public void _$_clearFindViewByIdCache() {
    }

    /* renamed from: a */
    public final void m9141a(final int i, final String str) {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Completable.m5755a(new Callable() { // from class: c.c.a.g.d.b
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return RechargeActivity.m9137a(Ref.ObjectRef.this, this);
            }
        }).m5754b(Schedulers.m4529b()).m5757a(AndroidSchedulers.m5648a()).mo5750a(new CompletableObserver() { // from class: com.hex.wanshiwu.v2.recharge.RechargeActivity$doLoginWithOldAccount$2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // io.reactivex.CompletableObserver
            /* renamed from: a */
            public void mo4508a(@NotNull Disposable d) {
                CompositeDisposable compositeDisposable;
                Intrinsics.m3923c(d, "d");
                objectRef.f40581a = d;
                compositeDisposable = this.f32225B;
                compositeDisposable.mo5602b(d);
            }

            @Override // io.reactivex.CompletableObserver
            /* renamed from: c */
            public void mo4503c() {
                this.m9135b(i, str);
            }

            @Override // io.reactivex.CompletableObserver
            /* renamed from: a */
            public void mo4506a(@NotNull Throwable e) {
                Intrinsics.m3923c(e, "e");
                this.m9126t();
            }
        });
    }

    /* renamed from: b */
    public final void m9136b(int i) {
        if (i != 3) {
            m9125u();
            m9135b(i, "");
            return;
        }
        this.f32233J = DialogUtil.m14728a(this, R.string.dialog_new_nikename, R.string.dialog_new_nikename, this);
    }

    /* renamed from: c */
    public final void m9133c(final int i, final String str) {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Completable.m5755a(new Callable() { // from class: c.c.a.g.d.e
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return RechargeActivity.m9140a(RechargeActivity.this, objectRef);
            }
        }).m5754b(Schedulers.m4529b()).m5757a(AndroidSchedulers.m5648a()).mo5750a(new CompletableObserver() { // from class: com.hex.wanshiwu.v2.recharge.RechargeActivity$doVisitorAutoRegister$2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // io.reactivex.CompletableObserver
            /* renamed from: a */
            public void mo4508a(@NotNull Disposable d) {
                CompositeDisposable compositeDisposable;
                Intrinsics.m3923c(d, "d");
                objectRef.f40581a = d;
                compositeDisposable = this.f32225B;
                compositeDisposable.mo5602b(d);
            }

            @Override // io.reactivex.CompletableObserver
            /* renamed from: c */
            public void mo4503c() {
                this.m9135b(i, str);
            }

            @Override // io.reactivex.CompletableObserver
            /* renamed from: a */
            public void mo4506a(@NotNull Throwable e) {
                Intrinsics.m3923c(e, "e");
                this.m9126t();
            }
        });
    }

    @Override // com.hex.wanshiwu.p344ui.DialogUtil.OnEditDialogListener
    public void cancle() {
    }

    /* renamed from: n */
    public final void m9132n() {
        int i = RouterUtil.f28741e.userid;
        JsonObject jsonObject = new JsonObject();
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        jsonObject.m15405a("userid", Integer.valueOf(i));
        jsonObject.m15404a("chargeno", this.f32227D);
        jsonObject.m15405a("timestamp", Long.valueOf(currentTimeMillis));
        jsonObject.m15404a("checkcode", MD5.m14692a(i + this.f32227D + currentTimeMillis + "##@222://EQ1R35|"));
        BDHttpApi.m14817a(new RetrofitResultObserver<PayQuery>() { // from class: com.hex.wanshiwu.v2.recharge.RechargeActivity$checkOrderStatus$1
            /* renamed from: a */
            public void mo9087b(@NotNull PayQuery data) {
                Intrinsics.m3923c(data, "data");
            }

            @Override // com.hex.wanshiwu.http.RetrofitResultObserver, io.reactivex.Observer
            /* renamed from: a */
            public void mo119a(@NotNull Disposable d) {
                CompositeDisposable compositeDisposable;
                Intrinsics.m3923c(d, "d");
                super.mo119a(d);
                compositeDisposable = RechargeActivity.this.f32225B;
                compositeDisposable.mo5602b(d);
            }

            @Override // com.hex.wanshiwu.http.RetrofitResultObserver
            /* renamed from: a */
            public void mo9090a(int i2, @NotNull Result<PayQuery> result) {
                int i3;
                RechargeActivity.LoopPayStatusHandler loopPayStatusHandler;
                int i4;
                Intrinsics.m3923c(result, "result");
                super.mo9090a(i2, result);
                if (i2 == 0 || i2 == 200) {
                    PayQuery payQuery = result.f28655c;
                    if (payQuery != null) {
                        int i5 = payQuery.state;
                        if (i5 == 1) {
                            i3 = RechargeActivity.this.f32229F;
                            if (i3 == 15) {
                                RechargeActivity.this.m9123w();
                                return;
                            }
                            loopPayStatusHandler = RechargeActivity.this.f32228E;
                            loopPayStatusHandler.sendEmptyMessageDelayed(1000, 2000L);
                            RechargeActivity rechargeActivity = RechargeActivity.this;
                            i4 = rechargeActivity.f32229F;
                            rechargeActivity.f32229F = i4 + 1;
                        } else if (i5 == 8) {
                            RechargeActivity.this.m9122x();
                        } else {
                            RechargeActivity.this.m9123w();
                        }
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type com.hex.entity.PayQuery");
                    }
                } else {
                    RechargeActivity.this.m9123w();
                }
            }

            @Override // com.hex.wanshiwu.http.RetrofitResultObserver
            /* renamed from: a */
            public void mo9088a(@NotNull RetrofitResultObserver.RetrofitResultException e) {
                Intrinsics.m3923c(e, "e");
                super.mo9088a(e);
                RechargeActivity.this.m9123w();
            }
        }, jsonObject, i, RouterUtil.f28741e.token);
    }

    /* renamed from: o */
    public final Triple<Boolean, String, String> m9131o() {
        String a = RandomStringGenerator.m8917a();
        boolean z = false;
        String originalPwd = RandomStringGenerator.m8914b();
        String originalAccountName = a;
        int i = 0;
        while (!z && i < 5) {
            Intrinsics.m3926b(originalAccountName, "originalAccountName");
            Intrinsics.m3926b(originalPwd, "originalPwd");
            z = m9134b(originalAccountName, originalPwd);
            i++;
            if (!z) {
                originalAccountName = RandomStringGenerator.m8917a();
                originalPwd = RandomStringGenerator.m8914b();
            }
        }
        String str = this.f32235u;
        Log.d(str, "auto regist time " + i + " and autoRegister " + z);
        return new Triple<>(Boolean.valueOf(z), originalAccountName, originalPwd);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity, me.imid.swipebacklayout.lib.app.SwipeBackActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.f32236v = new AwesomeProgressDialog(this);
        AwesomeProgressDialog awesomeProgressDialog = this.f32236v;
        if (awesomeProgressDialog != null) {
            awesomeProgressDialog.m33245b("订单创建中请稍后").m33248a("感谢您的支持").m33247a(false);
            this.f32237w = new AwesomeProgressDialog(this);
            this.f32238x = new AwesomeInfoDialog(this);
            this.f32239y = new AwesomeInfoDialog(this);
            AwesomeInfoDialog awesomeInfoDialog = this.f32239y;
            if (awesomeInfoDialog != null) {
                awesomeInfoDialog.m33245b((CharSequence) "订单创建失败").m33248a((CharSequence) "订单创建失败,请重试").m33247a(false).m33233b("好的").m33232c(new Closure() { // from class: com.hex.wanshiwu.v2.recharge.RechargeActivity$onCreate$1
                    @Override // com.awesomedialog.blennersilva.awesomedialoglibrary.interfaces.Closure
                    /* renamed from: a */
                    public void mo9084a() {
                        AwesomeInfoDialog awesomeInfoDialog2;
                        awesomeInfoDialog2 = RechargeActivity.this.f32239y;
                        if (awesomeInfoDialog2 != null) {
                            awesomeInfoDialog2.m33244c();
                        } else {
                            Intrinsics.m3918f("makeOrderFailedDialog");
                            throw null;
                        }
                    }
                });
                this.f32240z = new AwesomeInfoDialog(this);
                this.f32224A = new AwesomeInfoDialog(this);
                return;
            }
            Intrinsics.m3918f("makeOrderFailedDialog");
            throw null;
        }
        Intrinsics.m3918f("makeOrderLoadingDialog");
        throw null;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        Account c = AccountRepo.m9074b().m9072c();
        if (c != null && !Intrinsics.m3933a((Object) c.userName, (Object) "") && !Intrinsics.m3933a((Object) c.password, (Object) "")) {
            EventBus.m420a().m418a(new RefreshVIPEvent());
        }
        Dialog dialog = this.f32233J;
        if (dialog != null) {
            dialog.dismiss();
        }
        this.f32225B.mo124a();
        super.onDestroy();
    }

    @Override // com.hex.wanshiwu.p345v2.recharge.ChargeItemAdapter.OnChargeItemSelectListener
    public void onSelect(@Nullable PayParam payParam) {
        this.f32234t = payParam;
    }

    @Override // com.hex.wanshiwu.p345v2.recharge.ChoosePayChannelFragment.OnPayChannelChooseListener
    public void onSelectPayChannel(int i) {
        m9136b(i);
    }

    /* renamed from: p */
    public final void m9130p() {
        AwesomeProgressDialog awesomeProgressDialog = this.f32236v;
        if (awesomeProgressDialog != null) {
            awesomeProgressDialog.m33244c();
        } else {
            Intrinsics.m3918f("makeOrderLoadingDialog");
            throw null;
        }
    }

    /* renamed from: q */
    public final void m9129q() {
        String accountName = AccountRepo.m9074b().m9072c().accountName;
        String tempPw = SPRepo.m9034S().m9055G();
        Intrinsics.m3926b(tempPw, "tempPw");
        if (tempPw.length() > 0) {
            String str = "感谢您的支持,\n请截屏保存您的账号和密码.\n 账号: \n " + ((Object) accountName) + " \n 密码: \n " + ((Object) tempPw) + " \n";
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
            Intrinsics.m3926b(accountName, "accountName");
            int a = StringsKt__StringsKt.m3694a((CharSequence) str, accountName, 0, false, 6, (Object) null);
            int a2 = StringsKt__StringsKt.m3694a((CharSequence) str, tempPw, 0, false, 6, (Object) null);
            spannableStringBuilder.setSpan(new ForegroundColorSpan(-65536), a, accountName.length() + a, 33);
            spannableStringBuilder.setSpan(new ForegroundColorSpan(-65536), a2, tempPw.length() + a2, 33);
            AwesomeInfoDialog awesomeInfoDialog = this.f32238x;
            if (awesomeInfoDialog != null) {
                awesomeInfoDialog.m33248a(spannableStringBuilder);
            } else {
                Intrinsics.m3918f("paySuccessDialog");
                throw null;
            }
        } else {
            AwesomeInfoDialog awesomeInfoDialog2 = this.f32238x;
            if (awesomeInfoDialog2 != null) {
                awesomeInfoDialog2.m33248a((CharSequence) "感谢您的支持");
            } else {
                Intrinsics.m3918f("paySuccessDialog");
                throw null;
            }
        }
        AwesomeInfoDialog awesomeInfoDialog3 = this.f32238x;
        if (awesomeInfoDialog3 != null) {
            awesomeInfoDialog3.m33247a(false).m33245b((CharSequence) "订单支付完成").m33233b("好的").m33232c(new Closure() { // from class: com.hex.wanshiwu.v2.recharge.RechargeActivity$initPaySuccessDialog$1
                @Override // com.awesomedialog.blennersilva.awesomedialoglibrary.interfaces.Closure
                /* renamed from: a */
                public void mo9084a() {
                    AwesomeInfoDialog awesomeInfoDialog4;
                    awesomeInfoDialog4 = RechargeActivity.this.f32238x;
                    if (awesomeInfoDialog4 != null) {
                        awesomeInfoDialog4.m33244c();
                        RechargeActivity.this.finish();
                        return;
                    }
                    Intrinsics.m3918f("paySuccessDialog");
                    throw null;
                }
            });
        } else {
            Intrinsics.m3918f("paySuccessDialog");
            throw null;
        }
    }

    /* renamed from: r */
    public final void m9128r() {
        SystemUtil.m31506a(this, this.f32226C);
    }

    /* renamed from: s */
    public final void m9127s() {
        String a = Intrinsics.m3930a("感谢您的支持,\n请在订单有效期内付款.\n充值一般在 1-3 分钟内生效,\n如充值不到账,请联系客服处理,\n请截屏保存当前订单号\n\n", (Object) this.f32227D);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a);
        int a2 = StringsKt__StringsKt.m3694a((CharSequence) a, this.f32227D, 0, false, 6, (Object) null);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(-65536), a2, this.f32227D.length() + a2, 33);
        AwesomeProgressDialog awesomeProgressDialog = this.f32237w;
        if (awesomeProgressDialog != null) {
            awesomeProgressDialog.m33247a(false).m33245b("订单支付状态查询中").m33248a(spannableStringBuilder);
            AwesomeProgressDialog awesomeProgressDialog2 = this.f32237w;
            if (awesomeProgressDialog2 != null) {
                awesomeProgressDialog2.m33242d();
            } else {
                Intrinsics.m3918f("checkOrderPayStatusDialog");
                throw null;
            }
        } else {
            Intrinsics.m3918f("checkOrderPayStatusDialog");
            throw null;
        }
    }

    @Override // com.hex.wanshiwu.p344ui.DialogUtil.OnEditDialogListener
    public void sure(@NotNull String editText) {
        Intrinsics.m3923c(editText, "editText");
        if (editText.length() < 16 || editText.length() > 32) {
            new AlertDialog.Builder(this, R.style.AlertDialogCustom).setTitle("错误提醒").setMessage("请输入正确的激活码！ ").setNegativeButton(17039379, (DialogInterface.OnClickListener) null).show();
            return;
        }
        m9125u();
        m9135b(3, editText);
    }

    /* renamed from: t */
    public final void m9126t() {
        AwesomeInfoDialog awesomeInfoDialog = this.f32239y;
        if (awesomeInfoDialog != null) {
            awesomeInfoDialog.m33242d();
            AwesomeProgressDialog awesomeProgressDialog = this.f32236v;
            if (awesomeProgressDialog != null) {
                awesomeProgressDialog.m33244c();
            } else {
                Intrinsics.m3918f("makeOrderLoadingDialog");
                throw null;
            }
        } else {
            Intrinsics.m3918f("makeOrderFailedDialog");
            throw null;
        }
    }

    /* renamed from: u */
    public final void m9125u() {
        AwesomeProgressDialog awesomeProgressDialog = this.f32236v;
        if (awesomeProgressDialog != null) {
            awesomeProgressDialog.m33242d();
        } else {
            Intrinsics.m3918f("makeOrderLoadingDialog");
            throw null;
        }
    }

    /* renamed from: v */
    public final void m9124v() {
        String a = Intrinsics.m3930a("感谢您的支持,\n请在订单有效期内付款.\n充值一般在 1-3 分钟内生效,\n如充值不到账,请联系客服处理,\n请截屏保存当前订单号\n\n", (Object) this.f32227D);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a);
        int a2 = StringsKt__StringsKt.m3694a((CharSequence) a, this.f32227D, 0, false, 6, (Object) null);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(-65536), a2, this.f32227D.length() + a2, 33);
        AwesomeInfoDialog awesomeInfoDialog = this.f32240z;
        if (awesomeInfoDialog != null) {
            awesomeInfoDialog.m33233b("已完成支付").m33237a("取消").m33247a(false).m33232c(new Closure() { // from class: com.hex.wanshiwu.v2.recharge.RechargeActivity$showOrderInfoDialog$1
                @Override // com.awesomedialog.blennersilva.awesomedialoglibrary.interfaces.Closure
                /* renamed from: a */
                public void mo9084a() {
                    AwesomeInfoDialog awesomeInfoDialog2;
                    RechargeActivity.this.m9127s();
                    RechargeActivity.this.m9132n();
                    awesomeInfoDialog2 = RechargeActivity.this.f32240z;
                    if (awesomeInfoDialog2 != null) {
                        awesomeInfoDialog2.m33244c();
                    } else {
                        Intrinsics.m3918f("waitingPayResultDialog");
                        throw null;
                    }
                }
            }).m33240a(new Closure() { // from class: com.hex.wanshiwu.v2.recharge.RechargeActivity$showOrderInfoDialog$2
                @Override // com.awesomedialog.blennersilva.awesomedialoglibrary.interfaces.Closure
                /* renamed from: a */
                public void mo9084a() {
                    AwesomeInfoDialog awesomeInfoDialog2;
                    awesomeInfoDialog2 = RechargeActivity.this.f32240z;
                    if (awesomeInfoDialog2 != null) {
                        awesomeInfoDialog2.m33244c();
                    } else {
                        Intrinsics.m3918f("waitingPayResultDialog");
                        throw null;
                    }
                }
            }).m33245b((CharSequence) "请截屏保存订单号").m33248a(spannableStringBuilder);
            AwesomeInfoDialog awesomeInfoDialog2 = this.f32240z;
            if (awesomeInfoDialog2 != null) {
                awesomeInfoDialog2.m33242d();
            } else {
                Intrinsics.m3918f("waitingPayResultDialog");
                throw null;
            }
        } else {
            Intrinsics.m3918f("waitingPayResultDialog");
            throw null;
        }
    }

    /* renamed from: w */
    public final void m9123w() {
        String a = Intrinsics.m3930a("感谢您的支持,\n未查询到您的付款信息.\n充值一般在 1-3 分钟内生效,\n如充值扔不到账,请联系客服处理,\n请截屏保存当前订单号\n\n", (Object) this.f32227D);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a);
        int a2 = StringsKt__StringsKt.m3694a((CharSequence) a, this.f32227D, 0, false, 6, (Object) null);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(-65536), a2, this.f32227D.length() + a2, 33);
        AwesomeInfoDialog awesomeInfoDialog = this.f32224A;
        if (awesomeInfoDialog != null) {
            awesomeInfoDialog.m33247a(false).m33245b((CharSequence) "订单支付状态查询失败").m33233b("好的").m33232c(new Closure() { // from class: com.hex.wanshiwu.v2.recharge.RechargeActivity$showPayStatusCheckError$1
                @Override // com.awesomedialog.blennersilva.awesomedialoglibrary.interfaces.Closure
                /* renamed from: a */
                public void mo9084a() {
                    AwesomeInfoDialog awesomeInfoDialog2;
                    awesomeInfoDialog2 = RechargeActivity.this.f32224A;
                    if (awesomeInfoDialog2 != null) {
                        awesomeInfoDialog2.m33244c();
                        RechargeActivity.this.finish();
                        return;
                    }
                    Intrinsics.m3918f("payResultCheckFailedDialog");
                    throw null;
                }
            }).m33248a(spannableStringBuilder);
            AwesomeInfoDialog awesomeInfoDialog2 = this.f32224A;
            if (awesomeInfoDialog2 != null) {
                awesomeInfoDialog2.m33242d();
                AwesomeInfoDialog awesomeInfoDialog3 = this.f32240z;
                if (awesomeInfoDialog3 != null) {
                    awesomeInfoDialog3.m33244c();
                    AwesomeProgressDialog awesomeProgressDialog = this.f32237w;
                    if (awesomeProgressDialog != null) {
                        awesomeProgressDialog.m33244c();
                    } else {
                        Intrinsics.m3918f("checkOrderPayStatusDialog");
                        throw null;
                    }
                } else {
                    Intrinsics.m3918f("waitingPayResultDialog");
                    throw null;
                }
            } else {
                Intrinsics.m3918f("payResultCheckFailedDialog");
                throw null;
            }
        } else {
            Intrinsics.m3918f("payResultCheckFailedDialog");
            throw null;
        }
    }

    /* renamed from: x */
    public final void m9122x() {
        m9129q();
        AwesomeInfoDialog awesomeInfoDialog = this.f32238x;
        if (awesomeInfoDialog != null) {
            awesomeInfoDialog.m33242d();
            AwesomeInfoDialog awesomeInfoDialog2 = this.f32240z;
            if (awesomeInfoDialog2 != null) {
                awesomeInfoDialog2.m33244c();
            } else {
                Intrinsics.m3918f("waitingPayResultDialog");
                throw null;
            }
        } else {
            Intrinsics.m3918f("paySuccessDialog");
            throw null;
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity
    @NotNull
    public RechargeFragmentV2Fragment createFragment() {
        return RechargeFragmentV2Fragment.f32248da.m9083a();
    }

    /* renamed from: b */
    public final void m9135b(int i, String str) {
        if (AccountUtil.m8929a()) {
            Log.d(this.f32235u, Intrinsics.m3930a("pay with logined account", (Object) AccountRepo.m9074b().m9072c().accountName));
            JsonObject jsonObject = new JsonObject();
            long currentTimeMillis = System.currentTimeMillis() / 1000;
            int i2 = RouterUtil.f28741e.userid;
            PayParam payParam = this.f32234t;
            Intrinsics.m3934a(payParam);
            int i3 = payParam.payid;
            jsonObject.m15405a("userid", Integer.valueOf(i2));
            jsonObject.m15405a("payid", Integer.valueOf(i3));
            int i4 = WXPlatformRechargeUtil.m9081b(i) ? 2 : i != 3 ? 1 : 3;
            jsonObject.m15405a("payway", Integer.valueOf(i4));
            jsonObject.m15405a("timestamp", Long.valueOf(currentTimeMillis));
            jsonObject.m15404a("buycode", str);
            if (i4 != 3) {
                if (WXPlatformRechargeUtil.m9081b(i)) {
                    i = WXPlatformRechargeUtil.m9082a(i);
                }
                jsonObject.m15405a("thirdpay", Integer.valueOf(i));
            }
            jsonObject.m15404a("checkcode", MD5.m14692a(i2 + i3 + i4 + currentTimeMillis + str + "##@222://EQ1R35|"));
            BDHttpApi.m14812b(new RetrofitResultObserver<PayMake>() { // from class: com.hex.wanshiwu.v2.recharge.RechargeActivity$doMakeOrderRequest$1
                /* renamed from: a */
                public void mo9087b(@NotNull PayMake data) {
                    Intrinsics.m3923c(data, "data");
                }

                @Override // com.hex.wanshiwu.http.RetrofitResultObserver, io.reactivex.Observer
                /* renamed from: a */
                public void mo119a(@NotNull Disposable d) {
                    CompositeDisposable compositeDisposable;
                    Intrinsics.m3923c(d, "d");
                    super.mo119a(d);
                    compositeDisposable = RechargeActivity.this.f32225B;
                    compositeDisposable.mo5602b(d);
                }

                @Override // com.hex.wanshiwu.http.RetrofitResultObserver
                /* renamed from: a */
                public void mo9090a(int i5, @NotNull Result<PayMake> result) {
                    Intrinsics.m3923c(result, "result");
                    super.mo9090a(i5, result);
                    if (i5 == 0 || i5 == 200) {
                        PayMake payMake = result.f28655c;
                        if (payMake != null) {
                            PayMake payMake2 = payMake;
                            if (payMake2.payway == 3) {
                                RouterUtil.f28741e.expired = payMake2.expired;
                                RechargeActivity.this.m9122x();
                                RechargeActivity.this.m9130p();
                                return;
                            }
                            RechargeActivity rechargeActivity = RechargeActivity.this;
                            String str2 = payMake2.chargeno;
                            Intrinsics.m3926b(str2, "result.chargeno");
                            rechargeActivity.f32227D = str2;
                            RechargeActivity rechargeActivity2 = RechargeActivity.this;
                            String str3 = payMake2.payurl;
                            Intrinsics.m3926b(str3, "result.payurl");
                            rechargeActivity2.f32226C = str3;
                            RechargeActivity.this.f32229F = 0;
                            RechargeActivity.this.m9124v();
                            RechargeActivity.this.m9130p();
                            RechargeActivity.this.m9128r();
                            return;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type com.hex.entity.PayMake");
                    }
                    mo9088a(new RetrofitResultObserver.RetrofitResultException(1000, ""));
                }

                @Override // com.hex.wanshiwu.http.RetrofitResultObserver
                /* renamed from: a */
                public void mo9088a(@NotNull RetrofitResultObserver.RetrofitResultException e) {
                    Intrinsics.m3923c(e, "e");
                    super.mo9088a(e);
                    ToastUtils.m8718a((CharSequence) "订单创建失败,请尝试其他支付渠道");
                    RechargeActivity.this.m9130p();
                }
            }, jsonObject, i2, RouterUtil.f28741e.token);
        } else if (!AccountUtil.m8928b()) {
            Log.d(this.f32235u, "pay with register account");
            m9133c(i, str);
        } else {
            Log.d(this.f32235u, "pay with old account");
            m9141a(i, str);
        }
    }

    /* renamed from: a */
    public static final Object m9137a(Ref.ObjectRef loginWithOldAccountDisposeable, RechargeActivity this$0) {
        Intrinsics.m3923c(loginWithOldAccountDisposeable, "$loginWithOldAccountDisposeable");
        Intrinsics.m3923c(this$0, "this$0");
        Account c = AccountRepo.m9074b().m9072c();
        Disposable disposable = (Disposable) loginWithOldAccountDisposeable.f40581a;
        if (disposable == null) {
            return null;
        }
        if (disposable.mo123d()) {
            return disposable;
        }
        String str = c.userName;
        Intrinsics.m3926b(str, "savedAccount.userName");
        String str2 = c.password;
        Intrinsics.m3926b(str2, "savedAccount.password");
        String str3 = c.accountName;
        Intrinsics.m3926b(str3, "savedAccount.accountName");
        if (this$0.m9138a(str, str2, str3) != null) {
            EventBus.m420a().m418a(new LoginSuccessEvent());
            return disposable;
        }
        throw new RuntimeException("login with old account failed");
    }

    /* renamed from: a */
    public static final Object m9140a(RechargeActivity this$0, Ref.ObjectRef visitorAutoRegisterDisposable) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(visitorAutoRegisterDisposable, "$visitorAutoRegisterDisposable");
        Log.d(this$0.f32235u, "start visitor regist");
        Disposable disposable = (Disposable) visitorAutoRegisterDisposable.f40581a;
        if (disposable == null) {
            return null;
        }
        Triple<Boolean, String, String> o = this$0.m9131o();
        boolean booleanValue = o.m4408b().booleanValue();
        String c = o.m4407c();
        String d = o.m4406d();
        if (booleanValue) {
            Log.d(this$0.f32235u, "visitor regist success");
            Log.d(this$0.f32235u, "start visitor login");
            if (disposable.mo123d() || this$0.m9139a(c, d)) {
                return disposable;
            }
            throw new RuntimeException("auto login fail");
        }
        Log.d(this$0.f32235u, "visitor regist fail");
        throw new RuntimeException("auto regist fail");
    }

    /* renamed from: a */
    public final boolean m9139a(String str, String str2) {
        try {
            String submitAccountName = SpecificConfig.f28516i ? str : MD5.m14692a(str);
            String submitPwd = MD5.m14692a(str2);
            Intrinsics.m3926b(submitAccountName, "submitAccountName");
            Intrinsics.m3926b(submitPwd, "submitPwd");
            if (m9138a(submitAccountName, submitPwd, str) == null) {
                return false;
            }
            SPRepo.m9034S().m9060D(str2);
            EventBus.m420a().m418a(new LoginSuccessEvent());
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: b */
    public final boolean m9134b(String str, String str2) {
        try {
            if (!SpecificConfig.f28516i) {
                str = MD5.m14692a(str);
            }
            ResponseBody a = RetrofitClient.m14846a().m14836a(NativeInvoker.m14375b(), RequestBody.m3142a(MediaType.m3229b("application/octet-stream"), NativeInvoker.m14378a(SpecificApi.m14986b(str, MD5.m14692a(str2), NativeInvoker.m14379a(), DeviceUtil.m31520e(this)).toString()))).execute().m174a();
            Intrinsics.m3934a(a);
            String a2 = Fuck.m14508a(a.m3104a());
            Log.d(this.f32235u, Intrinsics.m3930a("auto register response ", (Object) a2));
            Object a3 = this.f32230G.m15431a(a2, this.f32231H);
            Intrinsics.m3926b(a3, "gson.fromJson(stringResponse, visitorRegisterType)");
            Integer valueOf = Integer.valueOf(((Result) a3).f28653a);
            if (valueOf != null) {
                if (valueOf.intValue() == 200) {
                    return true;
                }
            }
            return false;
        } catch (Exception unused) {
            return true;
        }
    }

    /* renamed from: a */
    public final UserLogin m9138a(String str, String str2, String str3) {
        Log.d(this.f32235u, Intrinsics.m3930a("do auto login with ", (Object) str3));
        ResponseBody a = RetrofitClient.m14846a().m14823f(NativeInvoker.m14375b(), RequestBody.m3142a(MediaType.m3229b("application/octet-stream"), NativeInvoker.m14378a(SpecificApi.m14987a(str, str2, NativeInvoker.m14379a(), DeviceUtil.m31520e(this)).toString()))).execute().m174a();
        Intrinsics.m3934a(a);
        String a2 = Fuck.m14508a(a.m3104a());
        Log.d(this.f32235u, Intrinsics.m3930a("auto login response ", (Object) a2));
        Object a3 = this.f32230G.m15431a(a2, this.f32232I);
        Intrinsics.m3926b(a3, "gson.fromJson(stringResponse, visitorLoginType)");
        Result result = (Result) a3;
        Integer valueOf = Integer.valueOf(result.f28653a);
        if (valueOf == null || valueOf.intValue() != 200) {
            return null;
        }
        UserLogin userLogin = (UserLogin) result.f28655c;
        Account account = new Account(str, str2, str3);
        AccountRepo.m9074b().m9073b(account);
        RouterUtil.f28741e = userLogin;
        RouterUtil.f28741e.username = account.accountName;
        SPRepo.m9034S().m9012e(RouterUtil.f28741e.expired);
        return userLogin;
    }
}
