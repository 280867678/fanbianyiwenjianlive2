package com.niming.weipa.p298ui.record_video.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.blankj.utilcode.util.BarUtils;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.niming.framework.p291a.XStatusBarHelper;
import com.niming.weipa.C5205R;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p298ui.focus_on.BaseVideoDetailActivity;
import com.niming.weipa.widget.XVideoPlayer;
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

/* compiled from: PlayVideoActivity.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\u0012\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¨\u0006\n"}, m3940d2 = {"Lcom/niming/weipa/ui/record_video/activity/PlayVideoActivity;", "Lcom/niming/weipa/ui/focus_on/BaseVideoDetailActivity;", "()V", "getViewRes", "", "initView", "", "savedInstanceState", "Landroid/os/Bundle;", "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.record_video.activity.PlayVideoActivity */
/* loaded from: classes2.dex */
public final class PlayVideoActivity extends BaseVideoDetailActivity {

    /* renamed from: c */
    public static final C6264a f31851c = new C6264a(null);

    /* renamed from: d */
    private HashMap f31852d;

    @JvmStatic
    /* renamed from: a */
    public static final void m7535a(@NotNull Context context, @NotNull VideoInfo2 videoInfo2) {
        f31851c.m7533a(context, videoInfo2);
    }

    /* renamed from: a */
    public View m7536a(int i) {
        if (this.f31852d == null) {
            this.f31852d = new HashMap();
        }
        View view = (View) this.f31852d.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f31852d.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: b */
    public void m7534b() {
        HashMap hashMap = this.f31852d;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.IActivity
    public int getViewRes() {
        return R.layout.activity_play_video;
    }

    /* compiled from: PlayVideoActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007¨\u0006\t"}, m3940d2 = {"Lcom/niming/weipa/ui/record_video/activity/PlayVideoActivity$Companion;", "", "()V", TtmlNode.f19458L, "", "context", "Landroid/content/Context;", "videoInfo2", "Lcom/niming/weipa/model/VideoInfo2;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.record_video.activity.PlayVideoActivity$a */
    /* loaded from: classes2.dex */
    public static final class C6264a {
        private C6264a() {
        }

        public /* synthetic */ C6264a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        /* renamed from: a */
        public final void m7533a(@NotNull Context context, @NotNull VideoInfo2 videoInfo2) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intrinsics.checkParameterIsNotNull(videoInfo2, "videoInfo2");
            context.startActivity(new Intent(context, PlayVideoActivity.class).putExtra("VideoInfo2", videoInfo2));
        }
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void initView(@Nullable Bundle bundle) {
        super.initView(bundle);
        if (BarUtils.m29517d()) {
            BarUtils.m29531b(this.activity, getResources().getColor(R.color.main_tab_bg_color));
        }
        BarUtils.m29529b(this.activity, false);
        BarUtils.m29547a(this.activity, getResources().getColor(R.color.main_tab_bg_color));
        XStatusBarHelper.m12140b(this.activity, (XVideoPlayer) m7536a(C5205R.C5207id.detailVideoPlayer));
        Serializable serializableExtra = getIntent().getSerializableExtra("VideoInfo2");
        if (serializableExtra != null) {
            m10641a((VideoInfo2) serializableExtra);
            ((XVideoPlayer) m7536a(C5205R.C5207id.detailVideoPlayer)).setClickEnable(true);
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.model.VideoInfo2");
    }
}
