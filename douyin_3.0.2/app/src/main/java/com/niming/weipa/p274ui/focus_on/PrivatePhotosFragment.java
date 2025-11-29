package com.niming.weipa.p274ui.focus_on;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;
import com.alipay.sdk.util.C1496j;
import com.blankj.utilcode.util.ToastUtils;
import com.lili.dwalulu.R;
import com.lzy.okgo.OkGo;
import com.niming.framework.net.Result;
import com.niming.framework.p267a.JSONUtil;
import com.niming.weipa.base.AbstractC4808a;
import com.niming.weipa.model.PhotosSearchTypeModel;
import com.niming.weipa.p272d.AbsHttpCallback;
import com.niming.weipa.p272d.HttpHelper2;
import com.niming.weipa.p274ui.focus_on.adapter.PrivatePhotosAdapter;
import com.ogaclejapan.smarttablayout.SmartTabLayout;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: PrivatePhotosFragment.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0002J\u0010\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0016\u0010\u0016\u001a\u00020\u00122\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0002J\u0006\u0010\u001a\u001a\u00020\u0012J\u0012\u0010\u001b\u001a\u00020\u00122\b\u0010\u001c\u001a\u0004\u0018\u00010\u0015H\u0016J\b\u0010\u001d\u001a\u00020\u0012H\u0016J\u0006\u0010\u001e\u001a\u00020\u0012R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006 "}, m3936d2 = {"Lcom/niming/weipa/ui/focus_on/PrivatePhotosFragment;", "Lcom/niming/weipa/base/BaseFragment;", "()V", "tabLayout", "Lcom/ogaclejapan/smarttablayout/SmartTabLayout;", "getTabLayout", "()Lcom/ogaclejapan/smarttablayout/SmartTabLayout;", "setTabLayout", "(Lcom/ogaclejapan/smarttablayout/SmartTabLayout;)V", "viewpager", "Landroidx/viewpager/widget/ViewPager;", "getViewpager", "()Landroidx/viewpager/widget/ViewPager;", "setViewpager", "(Landroidx/viewpager/widget/ViewPager;)V", "getViewRes", "", "initTabLayout", "", "initView", "view", "Landroid/view/View;", "initViewpager", "dataType", "", "Lcom/niming/weipa/model/PhotosSearchTypeModel;", "loadData", "onClick", "v", "onDestroy", "photosSearchType", "Companion", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.l  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class PrivatePhotosFragment extends AbstractC4808a {

    /* renamed from: j */
    public static final C5046a f27602j = new C5046a(null);
    @Nullable

    /* renamed from: k */
    private SmartTabLayout f27603k;
    @Nullable

    /* renamed from: l */
    private ViewPager f27604l;

    /* renamed from: m */
    private HashMap f27605m;

    /* renamed from: a */
    public View m8186a(int i) {
        if (this.f27605m == null) {
            this.f27605m = new HashMap();
        }
        View view = (View) this.f27605m.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f27605m.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.framework.base.IFragment
    /* renamed from: i */
    public int mo6860i() {
        return R.layout.fragment_private_photos;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View view) {
    }

    @Override // com.niming.weipa.base.AbstractC4808a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        m8177w();
    }

    /* renamed from: w */
    public void m8177w() {
        HashMap hashMap = this.f27605m;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* renamed from: a */
    public final void m8183a(@Nullable SmartTabLayout smartTabLayout) {
        this.f27603k = smartTabLayout;
    }

    @Nullable
    /* renamed from: s */
    public final SmartTabLayout m8181s() {
        return this.f27603k;
    }

    /* renamed from: a */
    public final void m8185a(@Nullable ViewPager viewPager) {
        this.f27604l = viewPager;
    }

    @Nullable
    /* renamed from: t */
    public final ViewPager m8180t() {
        return this.f27604l;
    }

    /* compiled from: PrivatePhotosFragment.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, m3936d2 = {"Lcom/niming/weipa/ui/focus_on/PrivatePhotosFragment$Companion;", "", "()V", "newInstance", "Lcom/niming/weipa/ui/focus_on/PrivatePhotosFragment;", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.l$a */
    /* loaded from: classes2.dex */
    public static final class C5046a {
        private C5046a() {
        }

        public /* synthetic */ C5046a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final PrivatePhotosFragment m8175a() {
            Bundle bundle = new Bundle();
            PrivatePhotosFragment lVar = new PrivatePhotosFragment();
            lVar.setArguments(bundle);
            return lVar;
        }
    }

    @Override // com.niming.weipa.base.AbstractC4808a, com.niming.framework.base.IFragment
    /* renamed from: a */
    public void mo6868a(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        super.mo6868a(view);
        this.f27603k = (SmartTabLayout) view.findViewById(R.id.tabLayout);
        this.f27604l = (ViewPager) view.findViewById(R.id.viewpager);
        m8179u();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m8182a(List<? extends PhotosSearchTypeModel> list) {
        ViewPager viewPager = this.f27604l;
        if (viewPager != null) {
            FragmentManager childFragmentManager = getChildFragmentManager();
            Intrinsics.checkExpressionValueIsNotNull(childFragmentManager, "childFragmentManager");
            viewPager.setAdapter(new PrivatePhotosAdapter(list, childFragmentManager));
        }
        m8176x();
    }

    /* renamed from: x */
    private final void m8176x() {
        SmartTabLayout smartTabLayout = this.f27603k;
        if (smartTabLayout != null) {
            smartTabLayout.setViewPager(this.f27604l);
        }
    }

    /* renamed from: u */
    public final void m8179u() {
        m8178v();
    }

    /* compiled from: PrivatePhotosFragment.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3936d2 = {"com/niming/weipa/ui/focus_on/PrivatePhotosFragment$photosSearchType$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1496j.f10018c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.l$b */
    /* loaded from: classes2.dex */
    public static final class C5047b extends AbsHttpCallback {
        C5047b() {
        }

        @Override // com.niming.weipa.p272d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List parseArray = JSONUtil.m9778b(result.getData(), PhotosSearchTypeModel.class);
                PhotosSearchTypeModel photosSearchTypeModel = new PhotosSearchTypeModel();
                photosSearchTypeModel.setImages_type("全部");
                parseArray.add(0, photosSearchTypeModel);
                PrivatePhotosFragment lVar = PrivatePhotosFragment.this;
                Intrinsics.checkExpressionValueIsNotNull(parseArray, "parseArray");
                lVar.m8182a((List<? extends PhotosSearchTypeModel>) parseArray);
                return;
            }
            ToastUtils.m26594a(result.getMessage(), new Object[0]);
        }
    }

    /* renamed from: v */
    public final void m8178v() {
        HttpHelper2.m8877a().m8799r(new C5047b());
    }

    @Override // com.niming.weipa.base.AbstractC4808a, com.niming.framework.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        OkGo.m10376a().m10369a((Object) "photosSearchType");
    }
}
