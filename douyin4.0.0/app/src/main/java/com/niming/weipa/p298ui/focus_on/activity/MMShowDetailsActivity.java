package com.niming.weipa.p298ui.focus_on.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import com.blankj.utilcode.util.LogUtils;
import com.liulishuo.filedownloader.services.FileDownloadBroadcastHandler;
import com.niming.framework.p291a.EventUtils;
import com.niming.weipa.C5205R;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.LoufenModel2;
import com.niming.weipa.model.RefreshEvent;
import com.niming.weipa.p298ui.focus_on.adapter.LouFengDetailAdapter;
import com.niming.weipa.p298ui.focus_on.adapter.LouFengVideoView;
import com.niming.weipa.utils.C6545i;
import com.wechat.gogogo_0423.R;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: MMShowDetailsActivity.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u000f\u001a\u00020\u0004H\u0016J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\nH\u0002J\u0012\u0010\u0012\u001a\u00020\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u0011H\u0016J\b\u0010\u0016\u001a\u00020\u0011H\u0014J\b\u0010\u0017\u001a\u00020\u0011H\u0014J\u0010\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u0004H\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u001b"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/activity/MMShowDetailsActivity;", "Lcom/niming/weipa/base/BaseActivity;", "()V", "currentPosition", "", "getCurrentPosition", "()I", "setCurrentPosition", "(I)V", FileDownloadBroadcastHandler.f27633b, "Lcom/niming/weipa/model/LoufenModel2;", "getModel", "()Lcom/niming/weipa/model/LoufenModel2;", "setModel", "(Lcom/niming/weipa/model/LoufenModel2;)V", "getViewRes", "initPhotoViewPager", "", "initView", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "onPause", "onResume", "sendIsResumeMessage", "videoState", "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.activity.MMShowDetailsActivity */
/* loaded from: classes2.dex */
public final class MMShowDetailsActivity extends BaseActivity {

    /* renamed from: a */
    public static final C5536a f29989a = new C5536a(null);

    /* renamed from: b */
    private int f29990b;
    @Nullable

    /* renamed from: c */
    private LoufenModel2 f29991c;

    /* renamed from: d */
    private HashMap f29992d;

    /* renamed from: b */
    public View m10284b(int i) {
        if (this.f29992d == null) {
            this.f29992d = new HashMap();
        }
        View view = (View) this.f29992d.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f29992d.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: c */
    public void m10282c() {
        HashMap hashMap = this.f29992d;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.IActivity
    public int getViewRes() {
        return R.layout.activity_mm_show_details;
    }

    /* compiled from: MMShowDetailsActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/FrameLayout;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.activity.MMShowDetailsActivity$c */
    /* loaded from: classes2.dex */
    static final class C5538c extends Lambda implements Function1<FrameLayout, Unit> {
        C5538c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(FrameLayout frameLayout) {
            m10279a(frameLayout);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m10279a(FrameLayout frameLayout) {
            MMShowDetailsActivity.this.finish();
        }
    }

    /* renamed from: a */
    public final int m10289a() {
        return this.f29990b;
    }

    /* renamed from: a */
    public final void m10288a(int i) {
        this.f29990b = i;
    }

    /* renamed from: a */
    public final void m10287a(@Nullable LoufenModel2 loufenModel2) {
        this.f29991c = loufenModel2;
    }

    @Nullable
    /* renamed from: b */
    public final LoufenModel2 m10285b() {
        return this.f29991c;
    }

    /* compiled from: MMShowDetailsActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b¨\u0006\t"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/activity/MMShowDetailsActivity$Companion;", "", "()V", "startIntent", "", "context", "Landroid/content/Context;", FileDownloadBroadcastHandler.f27633b, "Lcom/niming/weipa/model/LoufenModel2;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.activity.MMShowDetailsActivity$a */
    /* loaded from: classes2.dex */
    public static final class C5536a {
        private C5536a() {
        }

        public /* synthetic */ C5536a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final void m10280a(@NotNull Context context, @NotNull LoufenModel2 model) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intrinsics.checkParameterIsNotNull(model, "model");
            Intent intent = new Intent(context, MMShowDetailsActivity.class);
            intent.putExtra("LoufenModel2", model);
            context.startActivity(intent);
        }
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void initView(@Nullable Bundle bundle) {
        List<String> images;
        super.initView(bundle);
        Serializable serializableExtra = getIntent().getSerializableExtra("LoufenModel2");
        if (serializableExtra != null) {
            if (serializableExtra != null) {
                this.f29991c = (LoufenModel2) serializableExtra;
                LoufenModel2 loufenModel2 = this.f29991c;
                if (loufenModel2 == null) {
                    Intrinsics.throwNpe();
                }
                m10283b(loufenModel2);
                TextView tvTitle = (TextView) m10284b(C5205R.C5207id.tvTitle);
                Intrinsics.checkExpressionValueIsNotNull(tvTitle, "tvTitle");
                LoufenModel2 loufenModel22 = this.f29991c;
                Integer num = null;
                tvTitle.setText(loufenModel22 != null ? loufenModel22.getTitle() : null);
                TextView tvPagerIndicator = (TextView) m10284b(C5205R.C5207id.tvPagerIndicator);
                Intrinsics.checkExpressionValueIsNotNull(tvPagerIndicator, "tvPagerIndicator");
                StringBuilder sb = new StringBuilder();
                sb.append("1/");
                LoufenModel2 loufenModel23 = this.f29991c;
                if (!(loufenModel23 == null || (images = loufenModel23.getImages()) == null)) {
                    num = Integer.valueOf(images.size());
                }
                sb.append(num);
                tvPagerIndicator.setText(sb.toString());
            } else {
                throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.model.LoufenModel2");
            }
        }
        C6545i.m6557a((FrameLayout) m10284b(C5205R.C5207id.backContainer), 0L, new C5538c(), 1, null);
    }

    /* renamed from: b */
    private final void m10283b(LoufenModel2 loufenModel2) {
        List<String> images = loufenModel2.getImages();
        if (!TextUtils.isEmpty(loufenModel2.getVideo())) {
            images.add(0, loufenModel2.getVideo());
        }
        if (images != null) {
            LouFengDetailAdapter rVar = new LouFengDetailAdapter((ArrayList) images);
            rVar.m10055a(false);
            ViewPager vpPhotoContainer = (ViewPager) m10284b(C5205R.C5207id.vpPhotoContainer);
            Intrinsics.checkExpressionValueIsNotNull(vpPhotoContainer, "vpPhotoContainer");
            vpPhotoContainer.setOffscreenPageLimit(images.size());
            ViewPager vpPhotoContainer2 = (ViewPager) m10284b(C5205R.C5207id.vpPhotoContainer);
            Intrinsics.checkExpressionValueIsNotNull(vpPhotoContainer2, "vpPhotoContainer");
            vpPhotoContainer2.setAdapter(rVar);
            ((ViewPager) m10284b(C5205R.C5207id.vpPhotoContainer)).m35130a(new C5537b(images));
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.ArrayList<kotlin.String> /* = java.util.ArrayList<kotlin.String> */");
    }

    /* compiled from: MMShowDetailsActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J \u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005H\u0016J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0005H\u0016¨\u0006\f"}, m3940d2 = {"com/niming/weipa/ui/focus_on/activity/MMShowDetailsActivity$initPhotoViewPager$1", "Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;", "onPageScrollStateChanged", "", "state", "", "onPageScrolled", "position", "positionOffset", "", "positionOffsetPixels", "onPageSelected", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.activity.MMShowDetailsActivity$b */
    /* loaded from: classes2.dex */
    public static final class C5537b implements ViewPager.AbstractC1246d {

        /* renamed from: b */
        final /* synthetic */ List f29994b;

        @Override // androidx.viewpager.widget.ViewPager.AbstractC1246d
        /* renamed from: a */
        public void mo6018a(int i, float f, int i2) {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC1246d
        /* renamed from: b */
        public void mo6017b(int i) {
        }

        C5537b(List list) {
            this.f29994b = list;
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC1246d
        /* renamed from: a */
        public void mo6019a(int i) {
            MMShowDetailsActivity.this.m10288a(i);
            if (i == 0) {
                MMShowDetailsActivity.this.m10281c(LouFengVideoView.f30032a.m10200a());
            } else {
                MMShowDetailsActivity.this.m10281c(LouFengVideoView.f30032a.m10198b());
            }
            TextView tvPagerIndicator = (TextView) MMShowDetailsActivity.this.m10284b(C5205R.C5207id.tvPagerIndicator);
            Intrinsics.checkExpressionValueIsNotNull(tvPagerIndicator, "tvPagerIndicator");
            StringBuilder sb = new StringBuilder();
            sb.append(i + 1);
            sb.append('/');
            sb.append(this.f29994b.size());
            tvPagerIndicator.setText(sb.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public final void m10281c(int i) {
        int i2;
        LoufenModel2 loufenModel2 = this.f29991c;
        if (!TextUtils.isEmpty(loufenModel2 != null ? loufenModel2.getVideo() : null)) {
            if (this.f29990b == 0 && i == LouFengVideoView.f30032a.m10200a()) {
                i2 = LouFengVideoView.f30032a.m10200a();
            } else if (i == LouFengVideoView.f30032a.m10198b()) {
                i2 = LouFengVideoView.f30032a.m10198b();
            } else if (i == LouFengVideoView.f30032a.m10196c()) {
                i2 = LouFengVideoView.f30032a.m10196c();
            } else {
                i2 = LouFengVideoView.f30032a.m10198b();
            }
            LogUtils.m31413b("state = " + i2);
            EventUtils.m12180c(new RefreshEvent(29, Integer.valueOf(i2)));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.weipa.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        m10281c(LouFengVideoView.f30032a.m10198b());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.weipa.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        m10281c(LouFengVideoView.f30032a.m10200a());
    }

    @Override // com.niming.weipa.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        m10281c(LouFengVideoView.f30032a.m10196c());
    }
}
