package com.niming.weipa.p298ui.hot_video;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.niming.weipa.C5205R;
import com.niming.weipa.base.AbstractC5212a;
import com.niming.weipa.model.NoticeEvent;
import com.niming.weipa.model.VideoLoadModel2;
import com.niming.weipa.p298ui.hot_video.HotShortVideoFragment2;
import com.niming.weipa.p298ui.hot_video.adapter.HotVideoControlPageAdapter;
import com.niming.weipa.widget.BanSlideViewPager;
import com.wechat.gogogo_0423.R;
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
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000  2\u00020\u0001:\u0001 B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\b\u0010\u0014\u001a\u00020\u0011H\u0016J\u0012\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u0016H\u0002J\u0006\u0010\u001a\u001a\u00020\u0016J\u0012\u0010\u001b\u001a\u00020\u00162\b\u0010\u001c\u001a\u0004\u0018\u00010\u0018H\u0016J\u0010\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u001fH\u0007R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006!"}, m3940d2 = {"Lcom/niming/weipa/ui/hot_video/HotVideoControlFragment;", "Lcom/niming/weipa/base/BaseFragment;", "()V", "userCodeCache", "", "getUserCodeCache", "()Ljava/lang/String;", "setUserCodeCache", "(Ljava/lang/String;)V", "videoLoadModel2", "Lcom/niming/weipa/model/VideoLoadModel2;", "getVideoLoadModel2", "()Lcom/niming/weipa/model/VideoLoadModel2;", "setVideoLoadModel2", "(Lcom/niming/weipa/model/VideoLoadModel2;)V", "getPositionFragment", "position", "", "viewPager", "Landroidx/viewpager/widget/ViewPager;", "getViewRes", "initView", "", "view", "Landroid/view/View;", "initViewPager", "onBackPressed", "onClick", "v", "onMessageEvent", NotificationCompat.f4165ai, "Lcom/niming/weipa/model/NoticeEvent;", "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.hot_video.f  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class HotVideoControlFragment extends AbstractC5212a {

    /* renamed from: k */
    public static final C5865a f30819k = new C5865a(null);
    @NotNull

    /* renamed from: j */
    public VideoLoadModel2 f30820j;
    @NotNull

    /* renamed from: l */
    private String f30821l = "";

    /* renamed from: m */
    private HashMap f30822m;

    @JvmStatic
    @NotNull
    /* renamed from: b */
    public static final HotVideoControlFragment m8961b(@NotNull VideoLoadModel2 videoLoadModel2) {
        return f30819k.m8954a(videoLoadModel2);
    }

    /* renamed from: a */
    public View m8965a(int i) {
        if (this.f30822m == null) {
            this.f30822m = new HashMap();
        }
        View view = (View) this.f30822m.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f30822m.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.framework.base.IFragment
    /* renamed from: i */
    public int mo6927i() {
        return R.layout.fragment_hot_video_control;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View view) {
    }

    @Override // com.niming.weipa.base.AbstractC5212a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        m8956u();
    }

    /* renamed from: u */
    public void m8956u() {
        HashMap hashMap = this.f30822m;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* renamed from: a */
    public final void m8962a(@NotNull VideoLoadModel2 videoLoadModel2) {
        Intrinsics.checkParameterIsNotNull(videoLoadModel2, "<set-?>");
        this.f30820j = videoLoadModel2;
    }

    @NotNull
    /* renamed from: r */
    public final VideoLoadModel2 m8959r() {
        VideoLoadModel2 videoLoadModel2 = this.f30820j;
        if (videoLoadModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoLoadModel2");
        }
        return videoLoadModel2;
    }

    /* renamed from: b */
    public final void m8960b(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.f30821l = str;
    }

    @NotNull
    /* renamed from: s */
    public final String m8958s() {
        return this.f30821l;
    }

    /* compiled from: HotVideoControlFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, m3940d2 = {"Lcom/niming/weipa/ui/hot_video/HotVideoControlFragment$Companion;", "", "()V", "newInstance", "Lcom/niming/weipa/ui/hot_video/HotVideoControlFragment;", "videoLoadModel2", "Lcom/niming/weipa/model/VideoLoadModel2;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.hot_video.f$a */
    /* loaded from: classes2.dex */
    public static final class C5865a {
        private C5865a() {
        }

        public /* synthetic */ C5865a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        /* renamed from: a */
        public final HotVideoControlFragment m8954a(@NotNull VideoLoadModel2 videoLoadModel2) {
            Intrinsics.checkParameterIsNotNull(videoLoadModel2, "videoLoadModel2");
            Bundle bundle = new Bundle();
            HotVideoControlFragment fVar = new HotVideoControlFragment();
            bundle.putSerializable("videoLoadModel2", videoLoadModel2);
            fVar.setArguments(bundle);
            return fVar;
        }
    }

    @Override // com.niming.weipa.base.AbstractC5212a, com.niming.framework.base.IFragment
    /* renamed from: a */
    public void mo6934a(@Nullable View view) {
        super.mo6934a(view);
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("videoLoadModel2") : null;
        if (serializable != null) {
            this.f30820j = (VideoLoadModel2) serializable;
            m8955v();
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.model.VideoLoadModel2");
    }

    /* renamed from: v */
    private final void m8955v() {
        BanSlideViewPager controlViewPager = (BanSlideViewPager) m8965a(C5205R.C5207id.controlViewPager);
        Intrinsics.checkExpressionValueIsNotNull(controlViewPager, "controlViewPager");
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkExpressionValueIsNotNull(childFragmentManager, "childFragmentManager");
        VideoLoadModel2 videoLoadModel2 = this.f30820j;
        if (videoLoadModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoLoadModel2");
        }
        controlViewPager.setAdapter(new HotVideoControlPageAdapter(childFragmentManager, videoLoadModel2));
        ((BanSlideViewPager) m8965a(C5205R.C5207id.controlViewPager)).m35130a(new C5867c());
        BanSlideViewPager controlViewPager2 = (BanSlideViewPager) m8965a(C5205R.C5207id.controlViewPager);
        Intrinsics.checkExpressionValueIsNotNull(controlViewPager2, "controlViewPager");
        AbstractC5212a a = m8964a(0, controlViewPager2);
        if (a != null && (a instanceof HotShortVideoFragment2)) {
            ((HotShortVideoFragment2) a).m9041b(new C5866b());
        }
    }

    /* compiled from: HotVideoControlFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J \u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005H\u0016J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0005H\u0016¨\u0006\f"}, m3940d2 = {"com/niming/weipa/ui/hot_video/HotVideoControlFragment$initViewPager$1", "Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;", "onPageScrollStateChanged", "", "state", "", "onPageScrolled", "position", "positionOffset", "", "positionOffsetPixels", "onPageSelected", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.hot_video.f$c */
    /* loaded from: classes2.dex */
    public static final class C5867c implements ViewPager.AbstractC1246d {
        @Override // androidx.viewpager.widget.ViewPager.AbstractC1246d
        /* renamed from: a */
        public void mo6018a(int i, float f, int i2) {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC1246d
        /* renamed from: b */
        public void mo6017b(int i) {
        }

        C5867c() {
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x007a  */
        /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
        @Override // androidx.viewpager.widget.ViewPager.AbstractC1246d
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void mo6019a(int r6) {
            /*
                r5 = this;
                r0 = 1
                if (r6 != r0) goto L_0x0084
                com.niming.weipa.ui.hot_video.f r6 = com.niming.weipa.p298ui.hot_video.HotVideoControlFragment.this
                r1 = 0
                int r2 = com.niming.weipa.C5205R.C5207id.controlViewPager
                android.view.View r2 = r6.m8965a(r2)
                com.niming.weipa.widget.BanSlideViewPager r2 = (com.niming.weipa.widget.BanSlideViewPager) r2
                java.lang.String r3 = "controlViewPager"
                kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r2, r3)
                androidx.viewpager.widget.ViewPager r2 = (androidx.viewpager.widget.ViewPager) r2
                com.niming.weipa.base.a r6 = r6.m8964a(r1, r2)
                com.niming.weipa.ui.hot_video.f r1 = com.niming.weipa.p298ui.hot_video.HotVideoControlFragment.this
                int r2 = com.niming.weipa.C5205R.C5207id.controlViewPager
                android.view.View r2 = r1.m8965a(r2)
                com.niming.weipa.widget.BanSlideViewPager r2 = (com.niming.weipa.widget.BanSlideViewPager) r2
                java.lang.String r3 = "controlViewPager"
                kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r2, r3)
                androidx.viewpager.widget.ViewPager r2 = (androidx.viewpager.widget.ViewPager) r2
                com.niming.weipa.base.a r1 = r1.m8964a(r0, r2)
                boolean r2 = r6 instanceof com.niming.weipa.p298ui.hot_video.HotShortVideoFragment2
                if (r2 == 0) goto L_0x0084
                com.niming.weipa.ui.hot_video.d r6 = (com.niming.weipa.p298ui.hot_video.HotShortVideoFragment2) r6
                com.niming.weipa.model.VideoInfo2 r6 = r6.m9072A()
                boolean r2 = r1 instanceof com.niming.weipa.p298ui.profile.profile_home.PersonalHomePageFragment3
                if (r2 == 0) goto L_0x0084
                java.lang.String r2 = ""
                com.niming.weipa.model.VideoInfo2$UserBean r3 = r6.getUser()
                if (r3 == 0) goto L_0x0067
                com.niming.weipa.model.VideoInfo2$UserBean r3 = r6.getUser()
                java.lang.String r4 = "currentVideoInfo.user"
                kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r3, r4)
                java.lang.String r3 = r3.getCode()
                if (r3 != 0) goto L_0x0054
                goto L_0x0067
            L_0x0054:
                com.niming.weipa.model.VideoInfo2$UserBean r6 = r6.getUser()
                java.lang.String r2 = "currentVideoInfo.user"
                kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r6, r2)
                java.lang.String r2 = r6.getCode()
                java.lang.String r6 = "currentVideoInfo.user.code"
                kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r2, r6)
                goto L_0x006d
            L_0x0067:
                r6 = r1
                com.niming.weipa.ui.profile.profile_home.e r6 = (com.niming.weipa.p298ui.profile.profile_home.PersonalHomePageFragment3) r6
                r6.m8045d(r0)
            L_0x006d:
                com.niming.weipa.ui.hot_video.f r6 = com.niming.weipa.p298ui.hot_video.HotVideoControlFragment.this
                java.lang.String r6 = r6.m8958s()
                boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r6)
                r6 = r6 ^ r0
                if (r6 == 0) goto L_0x0084
                com.niming.weipa.ui.hot_video.f r6 = com.niming.weipa.p298ui.hot_video.HotVideoControlFragment.this
                r6.m8960b(r2)
                com.niming.weipa.ui.profile.profile_home.e r1 = (com.niming.weipa.p298ui.profile.profile_home.PersonalHomePageFragment3) r1
                r1.m8041f(r2)
            L_0x0084:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.niming.weipa.p298ui.hot_video.HotVideoControlFragment.C5867c.mo6019a(int):void");
        }
    }

    /* compiled from: HotVideoControlFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006¸\u0006\u0000"}, m3940d2 = {"com/niming/weipa/ui/hot_video/HotVideoControlFragment$initViewPager$2$1", "Lcom/niming/weipa/ui/hot_video/HotShortVideoFragment2$OnVideoTypeListener;", "onVideoTypeListener", "", "isVideo", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.hot_video.f$b */
    /* loaded from: classes2.dex */
    public static final class C5866b implements HotShortVideoFragment2.AbstractC5835c {
        C5866b() {
        }

        @Override // com.niming.weipa.p298ui.hot_video.HotShortVideoFragment2.AbstractC5835c
        /* renamed from: a */
        public void mo8953a(boolean z) {
            ((BanSlideViewPager) HotVideoControlFragment.this.m8965a(C5205R.C5207id.controlViewPager)).setCanRightScroll(z);
        }
    }

    @Nullable
    /* renamed from: a */
    public final AbstractC5212a m8964a(int i, @NotNull ViewPager viewPager) {
        Intrinsics.checkParameterIsNotNull(viewPager, "viewPager");
        PagerAdapter adapter = viewPager.getAdapter();
        Object a = adapter != null ? adapter.mo6277a((ViewGroup) viewPager, i) : null;
        if (a instanceof AbstractC5212a) {
            return (AbstractC5212a) a;
        }
        return null;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    /* renamed from: a */
    public final void m8963a(@NotNull NoticeEvent event) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        if (event.getCode() == 7) {
            BanSlideViewPager controlViewPager = (BanSlideViewPager) m8965a(C5205R.C5207id.controlViewPager);
            Intrinsics.checkExpressionValueIsNotNull(controlViewPager, "controlViewPager");
            controlViewPager.setCurrentItem(1);
        }
    }

    /* renamed from: t */
    public final void m8957t() {
        BanSlideViewPager controlViewPager = (BanSlideViewPager) m8965a(C5205R.C5207id.controlViewPager);
        Intrinsics.checkExpressionValueIsNotNull(controlViewPager, "controlViewPager");
        if (controlViewPager.getCurrentItem() == 1) {
            BanSlideViewPager controlViewPager2 = (BanSlideViewPager) m8965a(C5205R.C5207id.controlViewPager);
            Intrinsics.checkExpressionValueIsNotNull(controlViewPager2, "controlViewPager");
            controlViewPager2.setCurrentItem(0);
            return;
        }
        this.f28719c.finish();
    }
}
