package com.niming.weipa.ui.record_video.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.blankj.utilcode.util.e;
import com.niming.framework.b.i;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.ui.focus_on.BaseVideoDetailActivity;
import com.niming.weipa.widget.XVideoPlayer;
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

/* compiled from: PlayVideoActivity.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\u0012\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¨\u0006\n"}, d2 = {"Lcom/niming/weipa/ui/record_video/activity/PlayVideoActivity;", "Lcom/niming/weipa/ui/focus_on/BaseVideoDetailActivity;", "()V", "getViewRes", "", "initView", "", "savedInstanceState", "Landroid/os/Bundle;", "Companion", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class PlayVideoActivity extends BaseVideoDetailActivity {
    public static final a s0 = new a(null);
    private HashMap r0;

    /* compiled from: PlayVideoActivity.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        private a() {
        }

        @JvmStatic
        public final void a(@NotNull Context context, @NotNull VideoInfo2 videoInfo2) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intrinsics.checkParameterIsNotNull(videoInfo2, "videoInfo2");
            context.startActivity(new Intent(context, PlayVideoActivity.class).putExtra("VideoInfo2", videoInfo2));
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @JvmStatic
    public static final void a(@NotNull Context context, @NotNull VideoInfo2 videoInfo2) {
        s0.a(context, videoInfo2);
    }

    public View a(int i) {
        if (this.r0 == null) {
            this.r0 = new HashMap();
        }
        View view = (View) this.r0.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.r0.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public void c() {
        HashMap hashMap = this.r0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.e
    public int getViewRes() {
        return R.layout.activity_play_video;
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.e
    public void initView(@Nullable Bundle bundle) {
        super.initView(bundle);
        if (e.d()) {
            e.a(this.activity, getResources().getColor(R.color.main_tab_bg_color));
        }
        e.c(this.activity, false);
        e.b(this.activity, getResources().getColor(R.color.main_tab_bg_color));
        i.c(this.activity, (XVideoPlayer) a(com.niming.weipa.R.id.detailVideoPlayer));
        Serializable serializableExtra = getIntent().getSerializableExtra("VideoInfo2");
        if (serializableExtra != null) {
            a((VideoInfo2) serializableExtra);
            ((XVideoPlayer) a(com.niming.weipa.R.id.detailVideoPlayer)).setClickEnable(true);
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.model.VideoInfo2");
    }
}
