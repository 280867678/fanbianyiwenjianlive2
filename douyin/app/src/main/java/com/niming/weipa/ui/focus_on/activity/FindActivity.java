package com.niming.weipa.ui.focus_on.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.m;
import com.blankj.utilcode.util.KeyboardUtils;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.lzy.okgo.cache.CacheEntity;
import com.niming.weipa.R;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.db.HistroySearchUtil;
import com.niming.weipa.model.AuthLoginDeviceModel;
import com.niming.weipa.model.NoticeEvent;
import com.niming.weipa.model.SearchBus;
import com.niming.weipa.ui.focus_on.h;
import com.niming.weipa.utils.i;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: FindActivity.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u0000  2\u00020\u0001:\u0001 B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0002J\b\u0010\u0013\u001a\u00020\u0012H\u0002J\u0012\u0010\u0014\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0012H\u0016J\u0010\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u001aH\u0007J\u001a\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\u001fH\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006!"}, d2 = {"Lcom/niming/weipa/ui/focus_on/activity/FindActivity;", "Lcom/niming/weipa/base/BaseActivity;", "()V", "findFragment", "Lcom/niming/weipa/ui/search/fragment/FindFragment2;", "getFindFragment", "()Lcom/niming/weipa/ui/search/fragment/FindFragment2;", "setFindFragment", "(Lcom/niming/weipa/ui/search/fragment/FindFragment2;)V", "findSampleFragment", "Lcom/niming/weipa/ui/focus_on/FindSampleFragment;", "getFindSampleFragment", "()Lcom/niming/weipa/ui/focus_on/FindSampleFragment;", "setFindSampleFragment", "(Lcom/niming/weipa/ui/focus_on/FindSampleFragment;)V", "getViewRes", "", "initListener", "", "initSearchNum", "initView", "savedInstanceState", "Landroid/os/Bundle;", "onBackPressed", "onMessageEvent", NotificationCompat.i0, "Lcom/niming/weipa/model/NoticeEvent;", "searchKey", CacheEntity.KEY, "", "isByInput", "", "Companion", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class FindActivity extends BaseActivity {
    public static final a r0 = new a(null);
    @NotNull
    public h o0;
    @NotNull
    public com.niming.weipa.ui.search.fragment.e p0;
    private HashMap q0;

    /* compiled from: FindActivity.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        private a() {
        }

        public final void a(@NotNull Context context) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            context.startActivity(new Intent(context, FindActivity.class));
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FindActivity.kt */
    /* loaded from: classes2.dex */
    public static final class b extends Lambda implements Function1<FrameLayout, Unit> {
        b() {
            super(1);
        }

        public final void a(FrameLayout frameLayout) {
            FindActivity.this.onBackPressed();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FrameLayout frameLayout) {
            a(frameLayout);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FindActivity.kt */
    /* loaded from: classes2.dex */
    public static final class c extends Lambda implements Function1<TextView, Unit> {
        c() {
            super(1);
        }

        public final void a(TextView textView) {
            EditText et_search = (EditText) FindActivity.this.a(R.id.et_search);
            Intrinsics.checkExpressionValueIsNotNull(et_search, "et_search");
            FindActivity.this.a(et_search.getText().toString(), true);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TextView textView) {
            a(textView);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FindActivity.kt */
    /* loaded from: classes2.dex */
    public static final class d implements TextView.OnEditorActionListener {
        d() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
            if (i != 3) {
                return false;
            }
            EditText et_search = (EditText) FindActivity.this.a(R.id.et_search);
            Intrinsics.checkExpressionValueIsNotNull(et_search, "et_search");
            FindActivity.a(FindActivity.this, et_search.getText().toString(), false, 2, null);
            return true;
        }
    }

    /* compiled from: FindActivity.kt */
    /* loaded from: classes2.dex */
    public static final class e implements h.b {
        e() {
        }

        @Override // com.niming.weipa.ui.focus_on.h.b
        public void a(@Nullable String str) {
            ((EditText) FindActivity.this.a(R.id.et_search)).setText(str);
            ((EditText) FindActivity.this.a(R.id.et_search)).setSelection(str != null ? str.length() : 0);
            FindActivity findActivity = FindActivity.this;
            if (str == null) {
                str = "";
            }
            findActivity.a(str, false);
        }
    }

    private final void g() {
        i.a((FrameLayout) a(R.id.ivBack), 0L, new b(), 1, null);
        i.a((TextView) a(R.id.tvSearch), 0L, new c(), 1, null);
        ((TextView) a(R.id.tvSearch)).setOnEditorActionListener(new d());
        h hVar = this.o0;
        if (hVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("findSampleFragment");
        }
        hVar.a((h.b) new e());
    }

    private final void h() {
        AuthLoginDeviceModel authLoginDeviceModel = (AuthLoginDeviceModel) com.niming.framework.basedb.h.a().a(com.niming.weipa.b.a.i, (Class<Object>) AuthLoginDeviceModel.class);
        if (authLoginDeviceModel != null) {
            AuthLoginDeviceModel.ConfigBean config = authLoginDeviceModel.getConfig();
            Intrinsics.checkExpressionValueIsNotNull(config, "config");
            AuthLoginDeviceModel.ConfigBean.RuleBean rule = config.getRule();
            Intrinsics.checkExpressionValueIsNotNull(rule, "config.rule");
            if (rule.getVideo_all() == null) {
                EditText et_search = (EditText) a(R.id.et_search);
                Intrinsics.checkExpressionValueIsNotNull(et_search, "et_search");
                et_search.setHint("搜索10万个视频");
                return;
            }
            EditText et_search2 = (EditText) a(R.id.et_search);
            Intrinsics.checkExpressionValueIsNotNull(et_search2, "et_search");
            StringBuilder sb = new StringBuilder();
            sb.append("搜索");
            AuthLoginDeviceModel.ConfigBean.RuleBean rule2 = config.getRule();
            Intrinsics.checkExpressionValueIsNotNull(rule2, "config.rule");
            sb.append(rule2.getVideo_all());
            sb.append("个视频");
            et_search2.setHint(sb.toString());
        }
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

    @NotNull
    public final com.niming.weipa.ui.search.fragment.e c() {
        com.niming.weipa.ui.search.fragment.e eVar = this.p0;
        if (eVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("findFragment");
        }
        return eVar;
    }

    @NotNull
    public final h d() {
        h hVar = this.o0;
        if (hVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("findSampleFragment");
        }
        return hVar;
    }

    @Override // com.niming.framework.base.e
    public int getViewRes() {
        return com.wechat.zeroone_twenty_five_0125.R.layout.activity_find;
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.e
    public void initView(@Nullable Bundle bundle) {
        super.initView(bundle);
        h hVar = (h) getSupportFragmentManager().a("findSampleFragment");
        if (hVar == null) {
            hVar = h.D0.a();
        }
        this.o0 = hVar;
        com.niming.weipa.ui.search.fragment.e eVar = (com.niming.weipa.ui.search.fragment.e) getSupportFragmentManager().a("findFragment");
        if (eVar == null) {
            eVar = com.niming.weipa.ui.search.fragment.e.E0.a();
        }
        this.p0 = eVar;
        m a2 = getSupportFragmentManager().a();
        Intrinsics.checkExpressionValueIsNotNull(a2, "supportFragmentManager.beginTransaction()");
        h hVar2 = this.o0;
        if (hVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("findSampleFragment");
        }
        if (!hVar2.isAdded()) {
            h hVar3 = this.o0;
            if (hVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("findSampleFragment");
            }
            a2.a(com.wechat.zeroone_twenty_five_0125.R.id.flContainer, hVar3, "findSampleFragment");
        }
        com.niming.weipa.ui.search.fragment.e eVar2 = this.p0;
        if (eVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("findFragment");
        }
        if (!eVar2.isAdded()) {
            com.niming.weipa.ui.search.fragment.e eVar3 = this.p0;
            if (eVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("findFragment");
            }
            a2.a(com.wechat.zeroone_twenty_five_0125.R.id.flContainer, eVar3, "findFragment");
        }
        com.niming.weipa.ui.search.fragment.e eVar4 = this.p0;
        if (eVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("findFragment");
        }
        m c2 = a2.c(eVar4);
        h hVar4 = this.o0;
        if (hVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("findSampleFragment");
        }
        c2.f(hVar4).f();
        h();
        g();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        h hVar = this.o0;
        if (hVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("findSampleFragment");
        }
        if (hVar.isVisible()) {
            super.onBackPressed();
            return;
        }
        com.niming.weipa.ui.search.fragment.e eVar = this.p0;
        if (eVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("findFragment");
        }
        if (eVar.isVisible()) {
            m a2 = getSupportFragmentManager().a();
            com.niming.weipa.ui.search.fragment.e eVar2 = this.p0;
            if (eVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("findFragment");
            }
            m c2 = a2.c(eVar2);
            h hVar2 = this.o0;
            if (hVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("findSampleFragment");
            }
            c2.f(hVar2).f();
        }
    }

    public final void a(@NotNull h hVar) {
        Intrinsics.checkParameterIsNotNull(hVar, "<set-?>");
        this.o0 = hVar;
    }

    public final void a(@NotNull com.niming.weipa.ui.search.fragment.e eVar) {
        Intrinsics.checkParameterIsNotNull(eVar, "<set-?>");
        this.p0 = eVar;
    }

    static /* synthetic */ void a(FindActivity findActivity, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        findActivity.a(str, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            ToastUtils.c("输入搜索关键字呢", new Object[0]);
            return;
        }
        HistroySearchUtil.save(str);
        h hVar = this.o0;
        if (hVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("findSampleFragment");
        }
        hVar.w();
        Object[] objArr = new Object[1];
        StringBuilder sb = new StringBuilder();
        sb.append("findFragment.isHidden = ");
        com.niming.weipa.ui.search.fragment.e eVar = this.p0;
        if (eVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("findFragment");
        }
        sb.append(eVar.isHidden());
        objArr[0] = sb.toString();
        LogUtils.b(objArr);
        com.niming.weipa.ui.search.fragment.e eVar2 = this.p0;
        if (eVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("findFragment");
        }
        if (eVar2.isHidden()) {
            m a2 = getSupportFragmentManager().a();
            h hVar2 = this.o0;
            if (hVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("findSampleFragment");
            }
            m c2 = a2.c(hVar2);
            com.niming.weipa.ui.search.fragment.e eVar3 = this.p0;
            if (eVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("findFragment");
            }
            c2.f(eVar3).f();
        }
        com.niming.weipa.ui.search.fragment.e eVar4 = this.p0;
        if (eVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("findFragment");
        }
        eVar4.a(str, z);
        KeyboardUtils.a((EditText) a(R.id.et_search));
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void a(@NotNull NoticeEvent event) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        if (event.isCode(8)) {
            Object data = event.getData();
            if (data != null) {
                String keyword = ((SearchBus) data).getKeyword();
                ((EditText) a(R.id.et_search)).setText(keyword);
                ((EditText) a(R.id.et_search)).setSelection(keyword != null ? keyword.length() : 0);
                Intrinsics.checkExpressionValueIsNotNull(keyword, "keyword");
                a(keyword, false);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.model.SearchBus");
        }
    }
}
