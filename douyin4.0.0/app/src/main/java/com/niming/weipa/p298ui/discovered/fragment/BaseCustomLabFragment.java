package com.niming.weipa.p298ui.discovered.fragment;

import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import com.niming.weipa.C5205R;
import com.niming.weipa.base.AbstractC5212a;
import com.niming.weipa.utils.CommonExt;
import com.niming.weipa.widget.TabClickOnlyLayout;
import com.wechat.gogogo_0423.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: BaseCustomLabFragment.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\u000fH&J\b\u0010\u0010\u001a\u00020\u000fH&J\b\u0010\u0011\u001a\u00020\u000fH\u0002J\u000e\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H&J\u0012\u0010\u0015\u001a\u00020\u000f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\u0012\u0010\u0018\u001a\u00020\u000f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0017H\u0016J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0004H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0006j\b\u0012\u0004\u0012\u00020\u0004`\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u001d"}, m3940d2 = {"Lcom/niming/weipa/ui/discovered/fragment/BaseCustomLabFragment;", "Lcom/niming/weipa/base/BaseFragment;", "()V", "currentFragment", "Landroidx/fragment/app/Fragment;", "fragmentList", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "getFragmentList", "()Ljava/util/ArrayList;", "setFragmentList", "(Ljava/util/ArrayList;)V", "getViewRes", "", "initBundle", "", "initFragment", "initTab", "initTabTitle", "", "", "initView", "view", "Landroid/view/View;", "onClick", "v", "switchFragment", "Landroidx/fragment/app/FragmentTransaction;", "targetFragment", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.discovered.b.a  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public abstract class BaseCustomLabFragment extends AbstractC5212a {
    @NotNull

    /* renamed from: j */
    private ArrayList<Fragment> f29478j = CommonExt.m6539a(new Fragment[0]);

    /* renamed from: k */
    private Fragment f29479k = new Fragment();

    /* renamed from: l */
    private HashMap f29480l;

    /* renamed from: a */
    public View mo8221a(int i) {
        if (this.f29480l == null) {
            this.f29480l = new HashMap();
        }
        View view = (View) this.f29480l.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f29480l.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.framework.base.IFragment
    /* renamed from: i */
    public int mo6927i() {
        return R.layout.fragment_discovered_detail3;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View view) {
    }

    @Override // com.niming.weipa.base.AbstractC5212a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        mo8216v();
    }

    /* renamed from: s */
    public abstract void mo8219s();

    /* renamed from: t */
    public abstract void mo8218t();

    @NotNull
    /* renamed from: u */
    public abstract List<String> mo8217u();

    /* renamed from: v */
    public void mo8216v() {
        HashMap hashMap = this.f29480l;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* renamed from: a */
    public final void m10934a(@NotNull ArrayList<Fragment> arrayList) {
        Intrinsics.checkParameterIsNotNull(arrayList, "<set-?>");
        this.f29478j = arrayList;
    }

    @NotNull
    /* renamed from: r */
    public final ArrayList<Fragment> m10933r() {
        return this.f29478j;
    }

    @Override // com.niming.weipa.base.AbstractC5212a, com.niming.framework.base.IFragment
    /* renamed from: a */
    public void mo6934a(@Nullable View view) {
        super.mo6934a(view);
        mo8218t();
        m10932w();
        this.f29478j.clear();
        mo8219s();
        if (this.f29478j.size() > 0) {
            Fragment fragment = this.f29478j.get(0);
            Intrinsics.checkExpressionValueIsNotNull(fragment, "fragmentList[0]");
            m10936a(fragment).mo37504g();
        }
    }

    /* compiled from: BaseCustomLabFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/discovered/fragment/BaseCustomLabFragment$initTab$1", "Lcom/niming/weipa/widget/TabClickOnlyLayout$OnTabClickListener;", "onTabClick", "", "position", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.discovered.b.a$a */
    /* loaded from: classes2.dex */
    public static final class C5332a implements TabClickOnlyLayout.AbstractC6597a {
        C5332a() {
        }

        @Override // com.niming.weipa.widget.TabClickOnlyLayout.AbstractC6597a
        /* renamed from: a */
        public void mo6241a(int i) {
            BaseCustomLabFragment aVar = BaseCustomLabFragment.this;
            Fragment fragment = aVar.m10933r().get(i);
            Intrinsics.checkExpressionValueIsNotNull(fragment, "fragmentList[position]");
            aVar.m10936a(fragment).mo37504g();
        }
    }

    /* renamed from: w */
    private final void m10932w() {
        ((TabClickOnlyLayout) mo8221a(C5205R.C5207id.tabClickOnlyLayout)).m6246a(mo8217u());
        ((TabClickOnlyLayout) mo8221a(C5205R.C5207id.tabClickOnlyLayout)).setOnClickListener(new C5332a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final FragmentTransaction m10936a(Fragment fragment) {
        FragmentTransaction a = getChildFragmentManager().mo37677a();
        Intrinsics.checkExpressionValueIsNotNull(a, "childFragmentManager.beginTransaction()");
        if (!fragment.isAdded()) {
            a.mo37516b(this.f29479k);
            a.m37528a(R.id.fragment_container, fragment, fragment.getClass().getSimpleName());
        } else {
            a.mo37516b(this.f29479k).mo37513c(fragment);
        }
        this.f29479k = fragment;
        return a;
    }
}
