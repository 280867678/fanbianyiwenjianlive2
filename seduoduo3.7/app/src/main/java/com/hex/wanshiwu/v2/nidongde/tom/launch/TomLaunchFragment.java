package com.hex.wanshiwu.v2.nidongde.tom.launch;

import android.os.Bundle;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.aiyouni.sdd67.R;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.core.component.BaseFragment;
import com.hex.wanshiwu.v2.nidongde.tom.api.TomApi;
import com.hex.wanshiwu.v2.nidongde.tom.api.model.response.TomCategoryAndTag;
import com.hex.wanshiwu.v2.nidongde.tom.api.model.response.TomResponse;
import com.hex.wanshiwu.v2.nidongde.tom.model.TomCategoryWrapper;
import com.hex.wanshiwu.v2.nidongde.tom.util.TomHandler;
import com.hex.wanshiwu.v2.nidongde.tom.video.TomVideosTabActivity;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.repository.SPRepo;
import com.hex.wanshiwu.v2.util.RandomStringGenerator;
import com.hex.wanshiwu.v2.util.ToastUtil;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import us.ljj.vip01.C5413R;

/* compiled from: TomLaunchFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.tom.launch.TomLaunchFragment */
/* loaded from: classes2.dex */
public final class TomLaunchFragment extends BaseFragment {
    @NotNull

    /* renamed from: da */
    public static final Companion f31460da = new Companion(null);
    @NotNull

    /* renamed from: ea */
    public final String f31461ea;

    /* renamed from: fa */
    public int f31462fa = Platform.TOM.f31561ua;

    /* compiled from: TomLaunchFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.tom.launch.TomLaunchFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final TomLaunchFragment m10847a(int i) {
            TomLaunchFragment tomLaunchFragment = new TomLaunchFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("key_activity_param_platform", i);
            tomLaunchFragment.m38703m(bundle);
            return tomLaunchFragment;
        }
    }

    public TomLaunchFragment() {
        String simpleName = TomLaunchFragment.class.getSimpleName();
        Intrinsics.m3926b(simpleName, "TomLaunchFragment::class.java.simpleName");
        this.f31461ea = simpleName;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ia */
    public int mo8968Ia() {
        return R.layout.fragment_lt_launch;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ka */
    public void mo8967Ka() {
        super.mo8967Ka();
        if (TomApi.f31447a.m10862a() == null) {
            m10856La();
            return;
        }
        m10855Ma();
        String DEVICE_ID = AppConst.TomConfig.f28929b;
        Intrinsics.m3926b(DEVICE_ID, "DEVICE_ID");
        m10849c(DEVICE_ID);
    }

    /* renamed from: La */
    public final void m10856La() {
        ToastUtil.m8893a("获取配置失败,请稍后重试");
        m38814Ca().finish();
    }

    /* renamed from: Ma */
    public final void m10855Ma() {
        AppConst.TomConfig.f28929b = m10853Oa();
    }

    /* renamed from: Na */
    public final void m10854Na() {
        this.f31462fa = m38812Da().getInt("key_activity_param_platform");
    }

    /* renamed from: Oa */
    public final String m10853Oa() {
        String deviceId = SPRepo.m9034S().m9053H();
        Intrinsics.m3926b(deviceId, "deviceId");
        if (deviceId.length() == 0) {
            deviceId = RandomStringGenerator.m8911c(15);
            SPRepo.m9034S().m9058E(deviceId);
        }
        Intrinsics.m3926b(deviceId, "deviceId");
        return deviceId;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment, androidx.fragment.app.Fragment
    /* renamed from: a */
    public void mo9235a(@NotNull View view, @Nullable Bundle bundle) {
        Intrinsics.m3923c(view, "view");
        super.mo9235a(view, bundle);
        View R = m38794R();
        ((ConstraintLayout) (R == null ? null : R.findViewById(C5413R.C5417id.root))).setBackgroundResource(R.drawable.tom_launch);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment, androidx.fragment.app.Fragment
    /* renamed from: c */
    public void mo362c(@Nullable Bundle bundle) {
        super.mo362c(bundle);
        m10854Na();
    }

    /* renamed from: a */
    public static final void m10851a(TomLaunchFragment this$0, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3926b(it, "it");
        this$0.m10850a(it);
    }

    /* renamed from: c */
    public final void m10849c(String str) {
        if (TomApi.f31447a.m10862a() == null) {
            m10856La();
            return;
        }
        TomApi a = TomApi.f31447a.m10862a();
        if (a != null) {
            this.f29027ca.mo5602b(Single.m5668a(a.m10867a(TomHandler.f31472a.m10810a()), a.m10863e(TomHandler.f31472a.m10810a()), new BiFunction<TomResponse<List<? extends TomCategoryAndTag>>, TomResponse<List<? extends TomCategoryAndTag>>, List<? extends TomCategoryWrapper>>() { // from class: com.hex.wanshiwu.v2.nidongde.tom.launch.TomLaunchFragment$fetchCategoryAndTag$1$1
                @NotNull
                /* renamed from: a */
                public List<TomCategoryWrapper> apply(@NotNull TomResponse<List<TomCategoryAndTag>> categories, @NotNull TomResponse<List<TomCategoryAndTag>> tags) {
                    Intrinsics.m3923c(categories, "categories");
                    Intrinsics.m3923c(tags, "tags");
                    ArrayList arrayList = new ArrayList();
                    for (TomCategoryAndTag tomCategoryAndTag : categories.getData()) {
                        arrayList.add(new TomCategoryWrapper(tomCategoryAndTag.getId(), tomCategoryAndTag.getTitle(), false, 4, null));
                    }
                    ArrayList<TomCategoryAndTag> arrayList2 = new ArrayList();
                    Iterator<T> it = tags.getData().iterator();
                    while (true) {
                        boolean z = false;
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        TomCategoryAndTag tomCategoryAndTag2 = (TomCategoryAndTag) next;
                        if (!StringsKt__StringsKt.m3696a((CharSequence) tomCategoryAndTag2.getTitle(), (CharSequence) "美乳", false, 2, (Object) null) && !StringsKt__StringsKt.m3696a((CharSequence) tomCategoryAndTag2.getTitle(), (CharSequence) "美臀", false, 2, (Object) null) && !StringsKt__StringsKt.m3696a((CharSequence) tomCategoryAndTag2.getTitle(), (CharSequence) "美臀", false, 2, (Object) null) && !StringsKt__StringsKt.m3696a((CharSequence) tomCategoryAndTag2.getTitle(), (CharSequence) "呻吟", false, 2, (Object) null) && !StringsKt__StringsKt.m3696a((CharSequence) tomCategoryAndTag2.getTitle(), (CharSequence) "女优", false, 2, (Object) null) && !StringsKt__StringsKt.m3696a((CharSequence) tomCategoryAndTag2.getTitle(), (CharSequence) "荡妇", false, 2, (Object) null) && !Intrinsics.m3933a((Object) tomCategoryAndTag2.getTitle(), (Object) "自拍")) {
                            z = true;
                        }
                        if (z) {
                            arrayList2.add(next);
                        }
                    }
                    for (TomCategoryAndTag tomCategoryAndTag3 : arrayList2) {
                        arrayList.add(new TomCategoryWrapper(tomCategoryAndTag3.getId(), tomCategoryAndTag3.getTitle(), false));
                    }
                    return arrayList;
                }
            }).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.E.a.b
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    TomLaunchFragment.m10851a(TomLaunchFragment.this, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.E.a.a
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    TomLaunchFragment.m10852a(TomLaunchFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    /* renamed from: a */
    public static final void m10852a(TomLaunchFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m10856La();
    }

    /* renamed from: a */
    public final void m10850a(List<TomCategoryWrapper> list) {
        TomVideosTabActivity.Companion companion = TomVideosTabActivity.Companion;
        FragmentActivity Ca = m38814Ca();
        Intrinsics.m3926b(Ca, "requireActivity()");
        m38757b(companion.m10795a(Ca, new ArrayList<>(list)));
        m38814Ca().finish();
    }
}
