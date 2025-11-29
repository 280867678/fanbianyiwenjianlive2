package com.niming.weipa.p298ui.focus_on;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.niming.framework.widget.TitleView;
import com.niming.weipa.C5205R;
import com.niming.weipa.base.BaseActivity;
import com.wechat.gogogo_0423.R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: MoreModuleVideoActivity.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002J\u0012\u0010\u000b\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016¨\u0006\u000f"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/MoreModuleVideoActivity;", "Lcom/niming/weipa/base/BaseActivity;", "()V", "getViewRes", "", "inflaterFragment", "", "moduleId", "", "isLongVideo", "", "initView", "savedInstanceState", "Landroid/os/Bundle;", "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.MoreModuleVideoActivity */
/* loaded from: classes2.dex */
public final class MoreModuleVideoActivity extends BaseActivity {

    /* renamed from: a */
    public static final C5460a f29828a = new C5460a(null);

    /* renamed from: b */
    private HashMap f29829b;

    /* renamed from: a */
    public View m10634a(int i) {
        if (this.f29829b == null) {
            this.f29829b = new HashMap();
        }
        View view = (View) this.f29829b.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f29829b.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: a */
    public void m10635a() {
        HashMap hashMap = this.f29829b;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.IActivity
    public int getViewRes() {
        return R.layout.activity_more_long_video;
    }

    /* compiled from: MoreModuleVideoActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J&\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000b¨\u0006\f"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/MoreModuleVideoActivity$Companion;", "", "()V", "newInstance", "", "context", "Landroid/content/Context;", "moduleId", "", "moduleTitle", "isLongVideo", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.MoreModuleVideoActivity$a */
    /* loaded from: classes2.dex */
    public static final class C5460a {
        private C5460a() {
        }

        public /* synthetic */ C5460a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final void m10632a(@NotNull Context context, @NotNull String moduleId, @NotNull String moduleTitle, boolean z) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intrinsics.checkParameterIsNotNull(moduleId, "moduleId");
            Intrinsics.checkParameterIsNotNull(moduleTitle, "moduleTitle");
            Intent intent = new Intent(context, MoreModuleVideoActivity.class);
            intent.putExtra("moduleId", moduleId);
            intent.putExtra("moduleTitle", moduleTitle);
            intent.putExtra("isLongVideo", z);
            context.startActivity(intent);
        }
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void initView(@Nullable Bundle bundle) {
        super.initView(bundle);
        String moduleId = getIntent().getStringExtra("moduleId");
        String stringExtra = getIntent().getStringExtra("moduleTitle");
        boolean booleanExtra = getIntent().getBooleanExtra("isLongVideo", true);
        initTitle((TitleView) m10634a(C5205R.C5207id.titleView), stringExtra);
        Intrinsics.checkExpressionValueIsNotNull(moduleId, "moduleId");
        m10633a(moduleId, booleanExtra);
    }

    /* renamed from: a */
    private final void m10633a(String str, boolean z) {
        MoreShortVideoFragment vVar;
        if (z) {
            vVar = MoreLongVideoFragment.f30290j.m9730a(str);
        } else {
            vVar = MoreShortVideoFragment.f30294j.m9723a(str);
        }
        getSupportFragmentManager().mo37677a().m37528a(R.id.frameLayout, vVar, vVar.getClass().getSimpleName()).mo37503h();
    }
}
