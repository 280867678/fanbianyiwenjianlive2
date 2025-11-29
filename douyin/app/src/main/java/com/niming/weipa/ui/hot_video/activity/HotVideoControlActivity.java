package com.niming.weipa.ui.hot_video.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.m;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.VideoLoadModel2;
import com.niming.weipa.ui.hot_video.f;
import com.wechat.zeroone_twenty_five_0125.R;
import java.io.Serializable;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: HotVideoControlActivity.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\t\u001a\u00020\nH\u0016J\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\b\u0010\u000f\u001a\u00020\fH\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u0011"}, d2 = {"Lcom/niming/weipa/ui/hot_video/activity/HotVideoControlActivity;", "Lcom/niming/weipa/base/BaseActivity;", "()V", "fragment", "Lcom/niming/weipa/ui/hot_video/HotVideoControlFragment;", "getFragment", "()Lcom/niming/weipa/ui/hot_video/HotVideoControlFragment;", "setFragment", "(Lcom/niming/weipa/ui/hot_video/HotVideoControlFragment;)V", "getViewRes", "", "initView", "", "savedInstanceState", "Landroid/os/Bundle;", "onBackPressed", "Companion", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class HotVideoControlActivity extends BaseActivity {
    public static final a q0 = new a(null);
    @NotNull
    public f o0;
    private HashMap p0;

    /* compiled from: HotVideoControlActivity.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        private a() {
        }

        @JvmStatic
        public final void a(@NotNull Context context, @NotNull VideoLoadModel2 videoLoadModel2) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intrinsics.checkParameterIsNotNull(videoLoadModel2, "videoLoadModel2");
            context.startActivity(new Intent(context, HotVideoControlActivity.class).putExtra("videoLoadModel2", videoLoadModel2));
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @JvmStatic
    public static final void a(@NotNull Context context, @NotNull VideoLoadModel2 videoLoadModel2) {
        q0.a(context, videoLoadModel2);
    }

    public View a(int i) {
        if (this.p0 == null) {
            this.p0 = new HashMap();
        }
        View view = (View) this.p0.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.p0.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public final void a(@NotNull f fVar) {
        Intrinsics.checkParameterIsNotNull(fVar, "<set-?>");
        this.o0 = fVar;
    }

    public void b() {
        HashMap hashMap = this.p0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @NotNull
    public final f c() {
        f fVar = this.o0;
        if (fVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fragment");
        }
        return fVar;
    }

    @Override // com.niming.framework.base.e
    public int getViewRes() {
        return R.layout.activity_hot_video_control;
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.e
    public void initView(@Nullable Bundle bundle) {
        super.initView(bundle);
        Serializable serializableExtra = getIntent().getSerializableExtra("videoLoadModel2");
        if (serializableExtra == null) {
            return;
        }
        if (serializableExtra != null) {
            this.o0 = f.E0.a((VideoLoadModel2) serializableExtra);
            m a2 = getSupportFragmentManager().a();
            f fVar = this.o0;
            if (fVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fragment");
            }
            f fVar2 = this.o0;
            if (fVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fragment");
            }
            a2.a(R.id.fl_container, fVar, fVar2.getClass().getSimpleName()).g();
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.model.VideoLoadModel2");
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        f fVar = this.o0;
        if (fVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fragment");
        }
        fVar.w();
    }
}
