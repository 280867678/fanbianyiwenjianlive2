package com.niming.weipa.ui.focus_on;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.niming.framework.widget.TitleView;
import com.niming.weipa.base.BaseActivity;
import com.wechat.zeroone_twenty_five_0125.R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: MoreModuleVideoActivity.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002J\u0012\u0010\u000b\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016¨\u0006\u000f"}, d2 = {"Lcom/niming/weipa/ui/focus_on/MoreModuleVideoActivity;", "Lcom/niming/weipa/base/BaseActivity;", "()V", "getViewRes", "", "inflaterFragment", "", "moduleId", "", "isLongVideo", "", "initView", "savedInstanceState", "Landroid/os/Bundle;", "Companion", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class MoreModuleVideoActivity extends BaseActivity {
    public static final a p0 = new a(null);
    private HashMap o0;

    /* compiled from: MoreModuleVideoActivity.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        private a() {
        }

        public final void a(@NotNull Context context, @NotNull String moduleId, @NotNull String moduleTitle, boolean z) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intrinsics.checkParameterIsNotNull(moduleId, "moduleId");
            Intrinsics.checkParameterIsNotNull(moduleTitle, "moduleTitle");
            Intent intent = new Intent(context, MoreModuleVideoActivity.class);
            intent.putExtra("moduleId", moduleId);
            intent.putExtra("moduleTitle", moduleTitle);
            intent.putExtra("isLongVideo", z);
            context.startActivity(intent);
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private final void a(String str, boolean z) {
        Fragment fragment;
        if (z) {
            fragment = u.E0.a(str);
        } else {
            fragment = v.E0.a(str);
        }
        getSupportFragmentManager().a().a(R.id.frameLayout, fragment, fragment.getClass().getSimpleName()).g();
    }

    public View a(int i) {
        if (this.o0 == null) {
            this.o0 = new HashMap();
        }
        View view = (View) this.o0.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.o0.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public void b() {
        HashMap hashMap = this.o0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.e
    public int getViewRes() {
        return R.layout.activity_more_long_video;
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.e
    public void initView(@Nullable Bundle bundle) {
        super.initView(bundle);
        String moduleId = getIntent().getStringExtra("moduleId");
        String stringExtra = getIntent().getStringExtra("moduleTitle");
        boolean booleanExtra = getIntent().getBooleanExtra("isLongVideo", true);
        initTitle((TitleView) a(com.niming.weipa.R.id.titleView), stringExtra);
        Intrinsics.checkExpressionValueIsNotNull(moduleId, "moduleId");
        a(moduleId, booleanExtra);
    }
}
