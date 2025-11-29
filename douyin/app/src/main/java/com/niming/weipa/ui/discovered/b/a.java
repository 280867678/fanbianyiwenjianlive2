package com.niming.weipa.ui.discovered.b;

import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.m;
import com.niming.weipa.R;
import com.niming.weipa.utils.j;
import com.niming.weipa.widget.TabClickOnlyLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: BaseCustomLabFragment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\u000fH&J\b\u0010\u0010\u001a\u00020\u000fH&J\b\u0010\u0011\u001a\u00020\u000fH\u0002J\u000e\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H&J\u0012\u0010\u0015\u001a\u00020\u000f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\u0012\u0010\u0018\u001a\u00020\u000f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0017H\u0016J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0004H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0006j\b\u0012\u0004\u0012\u00020\u0004`\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/niming/weipa/ui/discovered/fragment/BaseCustomLabFragment;", "Lcom/niming/weipa/base/BaseFragment;", "()V", "currentFragment", "Landroidx/fragment/app/Fragment;", "fragmentList", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "getFragmentList", "()Ljava/util/ArrayList;", "setFragmentList", "(Ljava/util/ArrayList;)V", "getViewRes", "", "initBundle", "", "initFragment", "initTab", "initTabTitle", "", "", "initView", "view", "Landroid/view/View;", "onClick", "v", "switchFragment", "Landroidx/fragment/app/FragmentTransaction;", "targetFragment", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public abstract class a extends com.niming.weipa.base.a {
    @NotNull
    private ArrayList<Fragment> B0 = j.a(new Fragment[0]);
    private Fragment C0 = new Fragment();
    private HashMap D0;

    /* compiled from: BaseCustomLabFragment.kt */
    /* renamed from: com.niming.weipa.ui.discovered.b.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0298a implements TabClickOnlyLayout.a {
        C0298a() {
        }

        @Override // com.niming.weipa.widget.TabClickOnlyLayout.a
        public void a(int i) {
            a aVar = a.this;
            Fragment fragment = aVar.u().get(i);
            Intrinsics.checkExpressionValueIsNotNull(fragment, "fragmentList[position]");
            aVar.a(fragment).f();
        }
    }

    private final void y() {
        ((TabClickOnlyLayout) a(R.id.tabClickOnlyLayout)).a(x());
        ((TabClickOnlyLayout) a(R.id.tabClickOnlyLayout)).setOnClickListener(new C0298a());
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

    @Override // com.niming.framework.base.f
    public int getViewRes() {
        return com.wechat.zeroone_twenty_five_0125.R.layout.fragment_discovered_detail3;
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
    public final ArrayList<Fragment> u() {
        return this.B0;
    }

    public abstract void v();

    public abstract void w();

    @NotNull
    public abstract List<String> x();

    public final void a(@NotNull ArrayList<Fragment> arrayList) {
        Intrinsics.checkParameterIsNotNull(arrayList, "<set-?>");
        this.B0 = arrayList;
    }

    @Override // com.niming.weipa.base.a, com.niming.framework.base.f
    public void a(@Nullable View view) {
        super.a(view);
        v();
        y();
        this.B0.clear();
        w();
        if (this.B0.size() > 0) {
            Fragment fragment = this.B0.get(0);
            Intrinsics.checkExpressionValueIsNotNull(fragment, "fragmentList[0]");
            a(fragment).f();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final m a(Fragment fragment) {
        m a2 = getChildFragmentManager().a();
        Intrinsics.checkExpressionValueIsNotNull(a2, "childFragmentManager.beginTransaction()");
        if (!fragment.isAdded()) {
            a2.c(this.C0);
            a2.a(com.wechat.zeroone_twenty_five_0125.R.id.fragment_container, fragment, fragment.getClass().getSimpleName());
        } else {
            a2.c(this.C0).f(fragment);
        }
        this.C0 = fragment;
        return a2;
    }
}
