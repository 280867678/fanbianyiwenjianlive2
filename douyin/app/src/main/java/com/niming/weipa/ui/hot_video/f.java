package com.niming.weipa.ui.hot_video;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.g;
import androidx.viewpager.widget.ViewPager;
import com.niming.weipa.R;
import com.niming.weipa.model.NoticeEvent;
import com.niming.weipa.model.VideoLoadModel2;
import com.niming.weipa.ui.hot_video.d;
import com.niming.weipa.widget.BanSlideViewPager;
import java.io.Serializable;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: HotVideoControlFragment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000  2\u00020\u0001:\u0001 B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\b\u0010\u0014\u001a\u00020\u0011H\u0016J\u0012\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u0016H\u0002J\u0006\u0010\u001a\u001a\u00020\u0016J\u0012\u0010\u001b\u001a\u00020\u00162\b\u0010\u001c\u001a\u0004\u0018\u00010\u0018H\u0016J\u0010\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u001fH\u0007R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006!"}, d2 = {"Lcom/niming/weipa/ui/hot_video/HotVideoControlFragment;", "Lcom/niming/weipa/base/BaseFragment;", "()V", "userCodeCache", "", "getUserCodeCache", "()Ljava/lang/String;", "setUserCodeCache", "(Ljava/lang/String;)V", "videoLoadModel2", "Lcom/niming/weipa/model/VideoLoadModel2;", "getVideoLoadModel2", "()Lcom/niming/weipa/model/VideoLoadModel2;", "setVideoLoadModel2", "(Lcom/niming/weipa/model/VideoLoadModel2;)V", "getPositionFragment", "position", "", "viewPager", "Landroidx/viewpager/widget/ViewPager;", "getViewRes", "initView", "", "view", "Landroid/view/View;", "initViewPager", "onBackPressed", "onClick", "v", "onMessageEvent", NotificationCompat.i0, "Lcom/niming/weipa/model/NoticeEvent;", "Companion", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class f extends com.niming.weipa.base.a {
    public static final a E0 = new a(null);
    @NotNull
    public VideoLoadModel2 B0;
    @NotNull
    private String C0 = "";
    private HashMap D0;

    /* compiled from: HotVideoControlFragment.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        private a() {
        }

        @JvmStatic
        @NotNull
        public final f a(@NotNull VideoLoadModel2 videoLoadModel2) {
            Intrinsics.checkParameterIsNotNull(videoLoadModel2, "videoLoadModel2");
            Bundle bundle = new Bundle();
            f fVar = new f();
            bundle.putSerializable("videoLoadModel2", videoLoadModel2);
            fVar.setArguments(bundle);
            return fVar;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* compiled from: HotVideoControlFragment.kt */
    /* loaded from: classes2.dex */
    public static final class b implements d.c {
        b() {
        }

        @Override // com.niming.weipa.ui.hot_video.d.c
        public void a(boolean z) {
            ((BanSlideViewPager) f.this.a(R.id.controlViewPager)).setCanRightScroll(z);
        }
    }

    /* compiled from: HotVideoControlFragment.kt */
    /* loaded from: classes2.dex */
    public static final class c implements ViewPager.h {
        c() {
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public void onPageScrollStateChanged(int i) {
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public void onPageScrolled(int i, float f, int i2) {
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x0072  */
        /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
        @Override // androidx.viewpager.widget.ViewPager.h
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void onPageSelected(int r5) {
            /*
                r4 = this;
                r0 = 1
                if (r5 != r0) goto L_0x007c
                com.niming.weipa.ui.hot_video.f r5 = com.niming.weipa.ui.hot_video.f.this
                r1 = 0
                int r2 = com.niming.weipa.R.id.controlViewPager
                android.view.View r2 = r5.a(r2)
                com.niming.weipa.widget.BanSlideViewPager r2 = (com.niming.weipa.widget.BanSlideViewPager) r2
                java.lang.String r3 = "controlViewPager"
                kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r2, r3)
                com.niming.weipa.base.a r5 = r5.a(r1, r2)
                com.niming.weipa.ui.hot_video.f r1 = com.niming.weipa.ui.hot_video.f.this
                int r2 = com.niming.weipa.R.id.controlViewPager
                android.view.View r2 = r1.a(r2)
                com.niming.weipa.widget.BanSlideViewPager r2 = (com.niming.weipa.widget.BanSlideViewPager) r2
                kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r2, r3)
                com.niming.weipa.base.a r1 = r1.a(r0, r2)
                boolean r2 = r5 instanceof com.niming.weipa.ui.hot_video.d
                if (r2 == 0) goto L_0x007c
                com.niming.weipa.ui.hot_video.d r5 = (com.niming.weipa.ui.hot_video.d) r5
                com.niming.weipa.model.VideoInfo2 r5 = r5.A()
                boolean r2 = r1 instanceof com.niming.weipa.ui.profile.profile_home.d
                if (r2 == 0) goto L_0x007c
                com.niming.weipa.model.VideoInfo2$UserBean r2 = r5.getUser()
                if (r2 == 0) goto L_0x005d
                com.niming.weipa.model.VideoInfo2$UserBean r2 = r5.getUser()
                java.lang.String r3 = "currentVideoInfo.user"
                kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r2, r3)
                java.lang.String r2 = r2.getCode()
                if (r2 != 0) goto L_0x004c
                goto L_0x005d
            L_0x004c:
                com.niming.weipa.model.VideoInfo2$UserBean r5 = r5.getUser()
                kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r5, r3)
                java.lang.String r5 = r5.getCode()
                java.lang.String r2 = "currentVideoInfo.user.code"
                kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r5, r2)
                goto L_0x0065
            L_0x005d:
                r5 = r1
                com.niming.weipa.ui.profile.profile_home.d r5 = (com.niming.weipa.ui.profile.profile_home.d) r5
                r5.d(r0)
                java.lang.String r5 = ""
            L_0x0065:
                com.niming.weipa.ui.hot_video.f r2 = com.niming.weipa.ui.hot_video.f.this
                java.lang.String r2 = r2.u()
                boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r2)
                r0 = r0 ^ r2
                if (r0 == 0) goto L_0x007c
                com.niming.weipa.ui.hot_video.f r0 = com.niming.weipa.ui.hot_video.f.this
                r0.b(r5)
                com.niming.weipa.ui.profile.profile_home.d r1 = (com.niming.weipa.ui.profile.profile_home.d) r1
                r1.b(r5)
            L_0x007c:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.niming.weipa.ui.hot_video.f.c.onPageSelected(int):void");
        }
    }

    @JvmStatic
    @NotNull
    public static final f b(@NotNull VideoLoadModel2 videoLoadModel2) {
        return E0.a(videoLoadModel2);
    }

    private final void x() {
        BanSlideViewPager controlViewPager = (BanSlideViewPager) a(R.id.controlViewPager);
        Intrinsics.checkExpressionValueIsNotNull(controlViewPager, "controlViewPager");
        g childFragmentManager = getChildFragmentManager();
        Intrinsics.checkExpressionValueIsNotNull(childFragmentManager, "childFragmentManager");
        VideoLoadModel2 videoLoadModel2 = this.B0;
        if (videoLoadModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoLoadModel2");
        }
        controlViewPager.setAdapter(new com.niming.weipa.ui.hot_video.m.a(childFragmentManager, videoLoadModel2));
        ((BanSlideViewPager) a(R.id.controlViewPager)).a(new c());
        BanSlideViewPager controlViewPager2 = (BanSlideViewPager) a(R.id.controlViewPager);
        Intrinsics.checkExpressionValueIsNotNull(controlViewPager2, "controlViewPager");
        com.niming.weipa.base.a a2 = a(0, controlViewPager2);
        if (a2 != null && (a2 instanceof d)) {
            ((d) a2).b(new b());
        }
    }

    public View a(int i) {
        if (this.D0 == null) {
            this.D0 = new HashMap();
        }
        View view = (View) this.D0.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.D0.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public final void a(@NotNull VideoLoadModel2 videoLoadModel2) {
        Intrinsics.checkParameterIsNotNull(videoLoadModel2, "<set-?>");
        this.B0 = videoLoadModel2;
    }

    public final void b(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.C0 = str;
    }

    @Override // com.niming.framework.base.f
    public int getViewRes() {
        return com.wechat.zeroone_twenty_five_0125.R.layout.fragment_hot_video_control;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View view) {
    }

    @Override // com.niming.weipa.base.a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        t();
    }

    public void t() {
        HashMap hashMap = this.D0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @NotNull
    public final String u() {
        return this.C0;
    }

    @NotNull
    public final VideoLoadModel2 v() {
        VideoLoadModel2 videoLoadModel2 = this.B0;
        if (videoLoadModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoLoadModel2");
        }
        return videoLoadModel2;
    }

    public final void w() {
        BanSlideViewPager controlViewPager = (BanSlideViewPager) a(R.id.controlViewPager);
        Intrinsics.checkExpressionValueIsNotNull(controlViewPager, "controlViewPager");
        if (controlViewPager.getCurrentItem() == 1) {
            BanSlideViewPager controlViewPager2 = (BanSlideViewPager) a(R.id.controlViewPager);
            Intrinsics.checkExpressionValueIsNotNull(controlViewPager2, "controlViewPager");
            controlViewPager2.setCurrentItem(0);
            return;
        }
        this.q0.finish();
    }

    @Override // com.niming.weipa.base.a, com.niming.framework.base.f
    public void a(@Nullable View view) {
        super.a(view);
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("videoLoadModel2") : null;
        if (serializable != null) {
            this.B0 = (VideoLoadModel2) serializable;
            x();
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.model.VideoLoadModel2");
    }

    @Nullable
    public final com.niming.weipa.base.a a(int i, @NotNull ViewPager viewPager) {
        Intrinsics.checkParameterIsNotNull(viewPager, "viewPager");
        androidx.viewpager.widget.a adapter = viewPager.getAdapter();
        Object a2 = adapter != null ? adapter.a((ViewGroup) viewPager, i) : null;
        if (a2 instanceof com.niming.weipa.base.a) {
            return (com.niming.weipa.base.a) a2;
        }
        return null;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void a(@NotNull NoticeEvent event) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        if (event.getCode() == 7) {
            BanSlideViewPager controlViewPager = (BanSlideViewPager) a(R.id.controlViewPager);
            Intrinsics.checkExpressionValueIsNotNull(controlViewPager, "controlViewPager");
            controlViewPager.setCurrentItem(1);
        }
    }
}
