package com.niming.weipa.p298ui.hot_video.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentTransaction;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.VideoLoadModel2;
import com.niming.weipa.p298ui.hot_video.HotVideoControlFragment;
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

/* compiled from: HotVideoControlActivity.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\t\u001a\u00020\nH\u0016J\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\b\u0010\u000f\u001a\u00020\fH\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u0011"}, m3940d2 = {"Lcom/niming/weipa/ui/hot_video/activity/HotVideoControlActivity;", "Lcom/niming/weipa/base/BaseActivity;", "()V", "fragment", "Lcom/niming/weipa/ui/hot_video/HotVideoControlFragment;", "getFragment", "()Lcom/niming/weipa/ui/hot_video/HotVideoControlFragment;", "setFragment", "(Lcom/niming/weipa/ui/hot_video/HotVideoControlFragment;)V", "getViewRes", "", "initView", "", "savedInstanceState", "Landroid/os/Bundle;", "onBackPressed", "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.hot_video.activity.HotVideoControlActivity */
/* loaded from: classes2.dex */
public final class HotVideoControlActivity extends BaseActivity {

    /* renamed from: b */
    public static final C5816a f30668b = new C5816a(null);
    @NotNull

    /* renamed from: a */
    public HotVideoControlFragment f30669a;

    /* renamed from: c */
    private HashMap f30670c;

    @JvmStatic
    /* renamed from: a */
    public static final void m9168a(@NotNull Context context, @NotNull VideoLoadModel2 videoLoadModel2) {
        f30668b.m9165a(context, videoLoadModel2);
    }

    /* renamed from: a */
    public View m9169a(int i) {
        if (this.f30670c == null) {
            this.f30670c = new HashMap();
        }
        View view = (View) this.f30670c.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f30670c.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: b */
    public void m9166b() {
        HashMap hashMap = this.f30670c;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.IActivity
    public int getViewRes() {
        return R.layout.activity_hot_video_control;
    }

    @NotNull
    /* renamed from: a */
    public final HotVideoControlFragment m9170a() {
        HotVideoControlFragment fVar = this.f30669a;
        if (fVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fragment");
        }
        return fVar;
    }

    /* renamed from: a */
    public final void m9167a(@NotNull HotVideoControlFragment fVar) {
        Intrinsics.checkParameterIsNotNull(fVar, "<set-?>");
        this.f30669a = fVar;
    }

    /* compiled from: HotVideoControlActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007¨\u0006\t"}, m3940d2 = {"Lcom/niming/weipa/ui/hot_video/activity/HotVideoControlActivity$Companion;", "", "()V", TtmlNode.f19458L, "", "context", "Landroid/content/Context;", "videoLoadModel2", "Lcom/niming/weipa/model/VideoLoadModel2;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.hot_video.activity.HotVideoControlActivity$a */
    /* loaded from: classes2.dex */
    public static final class C5816a {
        private C5816a() {
        }

        public /* synthetic */ C5816a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        /* renamed from: a */
        public final void m9165a(@NotNull Context context, @NotNull VideoLoadModel2 videoLoadModel2) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intrinsics.checkParameterIsNotNull(videoLoadModel2, "videoLoadModel2");
            context.startActivity(new Intent(context, HotVideoControlActivity.class).putExtra("videoLoadModel2", videoLoadModel2));
        }
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void initView(@Nullable Bundle bundle) {
        super.initView(bundle);
        Serializable serializableExtra = getIntent().getSerializableExtra("videoLoadModel2");
        if (serializableExtra == null) {
            return;
        }
        if (serializableExtra != null) {
            this.f30669a = HotVideoControlFragment.f30819k.m8954a((VideoLoadModel2) serializableExtra);
            FragmentTransaction a = getSupportFragmentManager().mo37677a();
            HotVideoControlFragment fVar = this.f30669a;
            if (fVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fragment");
            }
            HotVideoControlFragment fVar2 = fVar;
            HotVideoControlFragment fVar3 = this.f30669a;
            if (fVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fragment");
            }
            a.m37528a(R.id.fl_container, fVar2, fVar3.getClass().getSimpleName()).mo37503h();
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.model.VideoLoadModel2");
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        HotVideoControlFragment fVar = this.f30669a;
        if (fVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fragment");
        }
        fVar.m8957t();
    }
}
