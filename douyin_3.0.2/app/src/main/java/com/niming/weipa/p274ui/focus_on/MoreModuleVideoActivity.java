package com.niming.weipa.p274ui.focus_on;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.lili.dwalulu.R;
import com.niming.framework.widget.TitleView;
import com.niming.weipa.C4800R;
import com.niming.weipa.base.BaseActivity;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: MoreModuleVideoActivity.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002J\u0012\u0010\u000b\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016¨\u0006\u000f"}, m3936d2 = {"Lcom/niming/weipa/ui/focus_on/MoreModuleVideoActivity;", "Lcom/niming/weipa/base/BaseActivity;", "()V", "getViewRes", "", "inflaterFragment", "", "moduleId", "", "isLongVideo", "", "initView", "savedInstanceState", "Landroid/os/Bundle;", "Companion", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.MoreModuleVideoActivity */
/* loaded from: classes2.dex */
public final class MoreModuleVideoActivity extends BaseActivity {

    /* renamed from: a */
    public static final C4976a f27431a = new C4976a(null);

    /* renamed from: b */
    private HashMap f27432b;

    /* renamed from: a */
    public View m8485a(int i) {
        if (this.f27432b == null) {
            this.f27432b = new HashMap();
        }
        View view = (View) this.f27432b.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f27432b.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: a */
    public void m8486a() {
        HashMap hashMap = this.f27432b;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.IActivity
    public int getViewRes() {
        return R.layout.activity_more_long_video;
    }

    /* compiled from: MoreModuleVideoActivity.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J&\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000b¨\u0006\f"}, m3936d2 = {"Lcom/niming/weipa/ui/focus_on/MoreModuleVideoActivity$Companion;", "", "()V", "newInstance", "", "context", "Landroid/content/Context;", "moduleId", "", "moduleTitle", "isLongVideo", "", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.MoreModuleVideoActivity$a */
    /* loaded from: classes2.dex */
    public static final class C4976a {
        private C4976a() {
        }

        public /* synthetic */ C4976a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final void m8483a(@NotNull Context context, @NotNull String moduleId, @NotNull String moduleTitle, boolean z) {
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
        initTitle((TitleView) m8485a(C4800R.C4802id.titleView), stringExtra);
        Intrinsics.checkExpressionValueIsNotNull(moduleId, "moduleId");
        m8484a(moduleId, booleanExtra);
    }

    /* renamed from: a */
    private final void m8484a(String str, boolean z) {
        MoreShortVideoFragment jVar;
        if (z) {
            jVar = MoreLongVideoFragment.f27591j.m8201a(str);
        } else {
            jVar = MoreShortVideoFragment.f27595j.m8194a(str);
        }
        getSupportFragmentManager().mo33999a().m33850a(R.id.frameLayout, jVar, jVar.getClass().getSimpleName()).mo33825h();
    }
}
