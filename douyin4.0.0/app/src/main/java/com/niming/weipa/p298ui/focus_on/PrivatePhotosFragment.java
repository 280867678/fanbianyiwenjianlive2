package com.niming.weipa.p298ui.focus_on;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;
import com.alipay.sdk.util.C1708j;
import com.blankj.utilcode.util.ToastUtils;
import com.lzy.okgo.OkGo;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.JSONUtil;
import com.niming.weipa.base.AbstractC5212a;
import com.niming.weipa.model.PhotosSearchTypeModel;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.focus_on.adapter.PrivatePhotosAdapter;
import com.ogaclejapan.smarttablayout.SmartTabLayout;
import com.wechat.gogogo_0423.R;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: PrivatePhotosFragment.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0002J\u0010\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0016\u0010\u0016\u001a\u00020\u00122\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0002J\u0006\u0010\u001a\u001a\u00020\u0012J\u0012\u0010\u001b\u001a\u00020\u00122\b\u0010\u001c\u001a\u0004\u0018\u00010\u0015H\u0016J\b\u0010\u001d\u001a\u00020\u0012H\u0016J\u0006\u0010\u001e\u001a\u00020\u0012R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006 "}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/PrivatePhotosFragment;", "Lcom/niming/weipa/base/BaseFragment;", "()V", "tabLayout", "Lcom/ogaclejapan/smarttablayout/SmartTabLayout;", "getTabLayout", "()Lcom/ogaclejapan/smarttablayout/SmartTabLayout;", "setTabLayout", "(Lcom/ogaclejapan/smarttablayout/SmartTabLayout;)V", "viewpager", "Landroidx/viewpager/widget/ViewPager;", "getViewpager", "()Landroidx/viewpager/widget/ViewPager;", "setViewpager", "(Landroidx/viewpager/widget/ViewPager;)V", "getViewRes", "", "initTabLayout", "", "initView", "view", "Landroid/view/View;", "initViewpager", "dataType", "", "Lcom/niming/weipa/model/PhotosSearchTypeModel;", "loadData", "onClick", "v", "onDestroy", "photosSearchType", "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.z  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class PrivatePhotosFragment extends AbstractC5212a {

    /* renamed from: j */
    public static final C5792a f30563j = new C5792a(null);
    @Nullable

    /* renamed from: k */
    private SmartTabLayout f30564k;
    @Nullable

    /* renamed from: l */
    private ViewPager f30565l;

    /* renamed from: m */
    private HashMap f30566m;

    /* renamed from: a */
    public View m9256a(int i) {
        if (this.f30566m == null) {
            this.f30566m = new HashMap();
        }
        View view = (View) this.f30566m.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f30566m.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.framework.base.IFragment
    /* renamed from: i */
    public int mo6927i() {
        return R.layout.fragment_private_photos;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View view) {
    }

    @Override // com.niming.weipa.base.AbstractC5212a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        m9247v();
    }

    /* renamed from: v */
    public void m9247v() {
        HashMap hashMap = this.f30566m;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* renamed from: a */
    public final void m9253a(@Nullable SmartTabLayout smartTabLayout) {
        this.f30564k = smartTabLayout;
    }

    @Nullable
    /* renamed from: r */
    public final SmartTabLayout m9251r() {
        return this.f30564k;
    }

    /* renamed from: a */
    public final void m9255a(@Nullable ViewPager viewPager) {
        this.f30565l = viewPager;
    }

    @Nullable
    /* renamed from: s */
    public final ViewPager m9250s() {
        return this.f30565l;
    }

    /* compiled from: PrivatePhotosFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/PrivatePhotosFragment$Companion;", "", "()V", "newInstance", "Lcom/niming/weipa/ui/focus_on/PrivatePhotosFragment;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.z$a */
    /* loaded from: classes2.dex */
    public static final class C5792a {
        private C5792a() {
        }

        public /* synthetic */ C5792a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final PrivatePhotosFragment m9245a() {
            Bundle bundle = new Bundle();
            PrivatePhotosFragment zVar = new PrivatePhotosFragment();
            zVar.setArguments(bundle);
            return zVar;
        }
    }

    @Override // com.niming.weipa.base.AbstractC5212a, com.niming.framework.base.IFragment
    /* renamed from: a */
    public void mo6934a(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        super.mo6934a(view);
        this.f30564k = (SmartTabLayout) view.findViewById(R.id.tabLayout);
        this.f30565l = (ViewPager) view.findViewById(R.id.viewpager);
        m9249t();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m9252a(List<? extends PhotosSearchTypeModel> list) {
        ViewPager viewPager = this.f30565l;
        if (viewPager != null) {
            FragmentManager childFragmentManager = getChildFragmentManager();
            Intrinsics.checkExpressionValueIsNotNull(childFragmentManager, "childFragmentManager");
            viewPager.setAdapter(new PrivatePhotosAdapter(list, childFragmentManager));
        }
        m9246w();
    }

    /* renamed from: w */
    private final void m9246w() {
        SmartTabLayout smartTabLayout = this.f30564k;
        if (smartTabLayout != null) {
            smartTabLayout.setViewPager(this.f30565l);
        }
    }

    /* renamed from: t */
    public final void m9249t() {
        m9248u();
    }

    /* compiled from: PrivatePhotosFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/focus_on/PrivatePhotosFragment$photosSearchType$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.z$b */
    /* loaded from: classes2.dex */
    public static final class C5793b extends AbsHttpCallback {
        C5793b() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List parseArray = JSONUtil.m12168b(result.getData(), PhotosSearchTypeModel.class);
                PhotosSearchTypeModel photosSearchTypeModel = new PhotosSearchTypeModel();
                photosSearchTypeModel.setImages_type("全部");
                parseArray.add(0, photosSearchTypeModel);
                PrivatePhotosFragment zVar = PrivatePhotosFragment.this;
                Intrinsics.checkExpressionValueIsNotNull(parseArray, "parseArray");
                zVar.m9252a((List<? extends PhotosSearchTypeModel>) parseArray);
                return;
            }
            ToastUtils.m30052a(result.getMessage(), new Object[0]);
        }
    }

    /* renamed from: u */
    public final void m9248u() {
        HttpHelper2.m11293a().m11162s(new C5793b());
    }

    @Override // com.niming.weipa.base.AbstractC5212a, com.niming.framework.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        OkGo.m12789a().m12782a((Object) "photosSearchType");
    }
}
