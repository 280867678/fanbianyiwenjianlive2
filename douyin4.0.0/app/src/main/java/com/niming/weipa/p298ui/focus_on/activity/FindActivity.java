package com.niming.weipa.p298ui.focus_on.activity;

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
import androidx.fragment.app.FragmentTransaction;
import com.blankj.utilcode.util.KeyboardUtils;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.lzy.okgo.cache.CacheEntity;
import com.niming.framework.basedb.ConfigUtil;
import com.niming.weipa.C5205R;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.AuthLoginDeviceModel;
import com.niming.weipa.model.NoticeEvent;
import com.niming.weipa.model.SearchBus;
import com.niming.weipa.p292a.AbstractC5211a;
import com.niming.weipa.p297db.HistroySearchUtil;
import com.niming.weipa.p298ui.focus_on.FindSampleFragment;
import com.niming.weipa.p298ui.search.fragment.FindFragment2;
import com.niming.weipa.utils.C6545i;
import com.wechat.gogogo_0423.R;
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
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u0000  2\u00020\u0001:\u0001 B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0002J\b\u0010\u0013\u001a\u00020\u0012H\u0002J\u0012\u0010\u0014\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0012H\u0016J\u0010\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u001aH\u0007J\u001a\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\u001fH\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006!"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/activity/FindActivity;", "Lcom/niming/weipa/base/BaseActivity;", "()V", "findFragment", "Lcom/niming/weipa/ui/search/fragment/FindFragment2;", "getFindFragment", "()Lcom/niming/weipa/ui/search/fragment/FindFragment2;", "setFindFragment", "(Lcom/niming/weipa/ui/search/fragment/FindFragment2;)V", "findSampleFragment", "Lcom/niming/weipa/ui/focus_on/FindSampleFragment;", "getFindSampleFragment", "()Lcom/niming/weipa/ui/focus_on/FindSampleFragment;", "setFindSampleFragment", "(Lcom/niming/weipa/ui/focus_on/FindSampleFragment;)V", "getViewRes", "", "initListener", "", "initSearchNum", "initView", "savedInstanceState", "Landroid/os/Bundle;", "onBackPressed", "onMessageEvent", NotificationCompat.f4165ai, "Lcom/niming/weipa/model/NoticeEvent;", "searchKey", CacheEntity.KEY, "", "isByInput", "", "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.activity.FindActivity */
/* loaded from: classes2.dex */
public final class FindActivity extends BaseActivity {

    /* renamed from: c */
    public static final C5514a f29949c = new C5514a(null);
    @NotNull

    /* renamed from: a */
    public FindSampleFragment f29950a;
    @NotNull

    /* renamed from: b */
    public FindFragment2 f29951b;

    /* renamed from: d */
    private HashMap f29952d;

    /* renamed from: a */
    public View m10371a(int i) {
        if (this.f29952d == null) {
            this.f29952d = new HashMap();
        }
        View view = (View) this.f29952d.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f29952d.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: c */
    public void m10363c() {
        HashMap hashMap = this.f29952d;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.IActivity
    public int getViewRes() {
        return R.layout.activity_find;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FindActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/FrameLayout;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.activity.FindActivity$b */
    /* loaded from: classes2.dex */
    public static final class C5515b extends Lambda implements Function1<FrameLayout, Unit> {
        C5515b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(FrameLayout frameLayout) {
            m10359a(frameLayout);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m10359a(FrameLayout frameLayout) {
            FindActivity.this.onBackPressed();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FindActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.activity.FindActivity$c */
    /* loaded from: classes2.dex */
    public static final class C5516c extends Lambda implements Function1<TextView, Unit> {
        C5516c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(TextView textView) {
            m10358a(textView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m10358a(TextView textView) {
            EditText et_search = (EditText) FindActivity.this.m10371a(C5205R.C5207id.et_search);
            Intrinsics.checkExpressionValueIsNotNull(et_search, "et_search");
            FindActivity.this.m10365a(et_search.getText().toString(), true);
        }
    }

    @NotNull
    /* renamed from: a */
    public final FindSampleFragment m10372a() {
        FindSampleFragment hVar = this.f29950a;
        if (hVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("findSampleFragment");
        }
        return hVar;
    }

    /* renamed from: a */
    public final void m10367a(@NotNull FindSampleFragment hVar) {
        Intrinsics.checkParameterIsNotNull(hVar, "<set-?>");
        this.f29950a = hVar;
    }

    /* renamed from: a */
    public final void m10366a(@NotNull FindFragment2 eVar) {
        Intrinsics.checkParameterIsNotNull(eVar, "<set-?>");
        this.f29951b = eVar;
    }

    @NotNull
    /* renamed from: b */
    public final FindFragment2 m10364b() {
        FindFragment2 eVar = this.f29951b;
        if (eVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("findFragment");
        }
        return eVar;
    }

    /* compiled from: FindActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/activity/FindActivity$Companion;", "", "()V", TtmlNode.f19458L, "", "context", "Landroid/content/Context;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.activity.FindActivity$a */
    /* loaded from: classes2.dex */
    public static final class C5514a {
        private C5514a() {
        }

        public /* synthetic */ C5514a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final void m10360a(@NotNull Context context) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            context.startActivity(new Intent(context, FindActivity.class));
        }
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void initView(@Nullable Bundle bundle) {
        super.initView(bundle);
        FindSampleFragment hVar = (FindSampleFragment) getSupportFragmentManager().mo37644a("findSampleFragment");
        if (hVar == null) {
            hVar = FindSampleFragment.f30208j.m9904a();
        }
        this.f29950a = hVar;
        FindFragment2 eVar = (FindFragment2) getSupportFragmentManager().mo37644a("findFragment");
        if (eVar == null) {
            eVar = FindFragment2.f31977j.m7327a();
        }
        this.f29951b = eVar;
        FragmentTransaction a = getSupportFragmentManager().mo37677a();
        Intrinsics.checkExpressionValueIsNotNull(a, "supportFragmentManager.beginTransaction()");
        FindSampleFragment hVar2 = this.f29950a;
        if (hVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("findSampleFragment");
        }
        if (!hVar2.isAdded()) {
            FindSampleFragment hVar3 = this.f29950a;
            if (hVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("findSampleFragment");
            }
            a.m37528a(R.id.flContainer, hVar3, "findSampleFragment");
        }
        FindFragment2 eVar2 = this.f29951b;
        if (eVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("findFragment");
        }
        if (!eVar2.isAdded()) {
            FindFragment2 eVar3 = this.f29951b;
            if (eVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("findFragment");
            }
            a.m37528a(R.id.flContainer, eVar3, "findFragment");
        }
        FindFragment2 eVar4 = this.f29951b;
        if (eVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("findFragment");
        }
        FragmentTransaction b = a.mo37516b(eVar4);
        FindSampleFragment hVar4 = this.f29950a;
        if (hVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("findSampleFragment");
        }
        b.mo37513c(hVar4).mo37504g();
        m10361e();
        m10362d();
    }

    /* renamed from: d */
    private final void m10362d() {
        C6545i.m6557a((FrameLayout) m10371a(C5205R.C5207id.ivBack), 0L, new C5515b(), 1, null);
        C6545i.m6557a((TextView) m10371a(C5205R.C5207id.tvSearch), 0L, new C5516c(), 1, null);
        ((TextView) m10371a(C5205R.C5207id.tvSearch)).setOnEditorActionListener(new C5517d());
        FindSampleFragment hVar = this.f29950a;
        if (hVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("findSampleFragment");
        }
        hVar.m9916a((FindSampleFragment.AbstractC5619b) new C5518e());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FindActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u000e\u0010\u0007\u001a\n \u0004*\u0004\u0018\u00010\b0\bH\n¢\u0006\u0002\b\t"}, m3940d2 = {"<anonymous>", "", "<anonymous parameter 0>", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "actionId", "", "<anonymous parameter 2>", "Landroid/view/KeyEvent;", "onEditorAction"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.activity.FindActivity$d */
    /* loaded from: classes2.dex */
    public static final class C5517d implements TextView.OnEditorActionListener {
        C5517d() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
            if (i != 3) {
                return false;
            }
            EditText et_search = (EditText) FindActivity.this.m10371a(C5205R.C5207id.et_search);
            Intrinsics.checkExpressionValueIsNotNull(et_search, "et_search");
            FindActivity.m10368a(FindActivity.this, et_search.getText().toString(), false, 2, null);
            return true;
        }
    }

    /* compiled from: FindActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/focus_on/activity/FindActivity$initListener$4", "Lcom/niming/weipa/ui/focus_on/FindSampleFragment$SimpleResultListener;", "clickData", "", "data", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.activity.FindActivity$e */
    /* loaded from: classes2.dex */
    public static final class C5518e implements FindSampleFragment.AbstractC5619b {
        C5518e() {
        }

        @Override // com.niming.weipa.p298ui.focus_on.FindSampleFragment.AbstractC5619b
        /* renamed from: a */
        public void mo9903a(@Nullable String str) {
            ((EditText) FindActivity.this.m10371a(C5205R.C5207id.et_search)).setText(str);
            ((EditText) FindActivity.this.m10371a(C5205R.C5207id.et_search)).setSelection(str != null ? str.length() : 0);
            FindActivity findActivity = FindActivity.this;
            if (str == null) {
                str = "";
            }
            findActivity.m10365a(str, false);
        }
    }

    /* renamed from: e */
    private final void m10361e() {
        AuthLoginDeviceModel authLoginDeviceModel = (AuthLoginDeviceModel) ConfigUtil.m12047a().m12045a(AbstractC5211a.f29091i, (Class<Object>) AuthLoginDeviceModel.class);
        if (authLoginDeviceModel != null) {
            AuthLoginDeviceModel.ConfigBean config = authLoginDeviceModel.getConfig();
            Intrinsics.checkExpressionValueIsNotNull(config, "config");
            AuthLoginDeviceModel.ConfigBean.RuleBean rule = config.getRule();
            Intrinsics.checkExpressionValueIsNotNull(rule, "config.rule");
            if (rule.getVideo_all() == null) {
                EditText et_search = (EditText) m10371a(C5205R.C5207id.et_search);
                Intrinsics.checkExpressionValueIsNotNull(et_search, "et_search");
                et_search.setHint("搜索10万个视频");
                return;
            }
            EditText et_search2 = (EditText) m10371a(C5205R.C5207id.et_search);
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

    /* renamed from: a */
    static /* synthetic */ void m10368a(FindActivity findActivity, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        findActivity.m10365a(str, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m10365a(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            ToastUtils.m30052a("输入搜索关键字呢", new Object[0]);
            return;
        }
        HistroySearchUtil.save(str);
        FindSampleFragment hVar = this.f29950a;
        if (hVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("findSampleFragment");
        }
        hVar.m9911r();
        Object[] objArr = new Object[1];
        StringBuilder sb = new StringBuilder();
        sb.append("findFragment.isHidden = ");
        FindFragment2 eVar = this.f29951b;
        if (eVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("findFragment");
        }
        sb.append(eVar.isHidden());
        objArr[0] = sb.toString();
        LogUtils.m31413b(objArr);
        FindFragment2 eVar2 = this.f29951b;
        if (eVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("findFragment");
        }
        if (eVar2.isHidden()) {
            FragmentTransaction a = getSupportFragmentManager().mo37677a();
            FindSampleFragment hVar2 = this.f29950a;
            if (hVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("findSampleFragment");
            }
            FragmentTransaction b = a.mo37516b(hVar2);
            FindFragment2 eVar3 = this.f29951b;
            if (eVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("findFragment");
            }
            b.mo37513c(eVar3).mo37504g();
        }
        FindFragment2 eVar4 = this.f29951b;
        if (eVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("findFragment");
        }
        eVar4.m7336a(str, z);
        KeyboardUtils.m30787b((EditText) m10371a(C5205R.C5207id.et_search));
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        FindSampleFragment hVar = this.f29950a;
        if (hVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("findSampleFragment");
        }
        if (hVar.isVisible()) {
            super.onBackPressed();
            return;
        }
        FindFragment2 eVar = this.f29951b;
        if (eVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("findFragment");
        }
        if (eVar.isVisible()) {
            FragmentTransaction a = getSupportFragmentManager().mo37677a();
            FindFragment2 eVar2 = this.f29951b;
            if (eVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("findFragment");
            }
            FragmentTransaction b = a.mo37516b(eVar2);
            FindSampleFragment hVar2 = this.f29950a;
            if (hVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("findSampleFragment");
            }
            b.mo37513c(hVar2).mo37504g();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    /* renamed from: a */
    public final void m10370a(@NotNull NoticeEvent event) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        if (event.isCode(8)) {
            Object data = event.getData();
            if (data != null) {
                String keyword = ((SearchBus) data).getKeyword();
                ((EditText) m10371a(C5205R.C5207id.et_search)).setText(keyword);
                ((EditText) m10371a(C5205R.C5207id.et_search)).setSelection(keyword != null ? keyword.length() : 0);
                Intrinsics.checkExpressionValueIsNotNull(keyword, "keyword");
                m10365a(keyword, false);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.model.SearchBus");
        }
    }
}
