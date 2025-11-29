package com.niming.weipa.p298ui.focus_on;

import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.SizeUtils;
import com.niming.weipa.C5205R;
import com.niming.weipa.model.LoufenModel;
import com.niming.weipa.p298ui.focus_on.widget.FenLouXiYuViewBinder;
import com.niming.weipa.widget.SpaceViewItemLine;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FenLouXiYuFragment.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\b\u0010\u0005\u001a\u00020\u0004H\u0016¨\u0006\u0007"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/FenLouXiYuFragment;", "Lcom/niming/weipa/ui/focus_on/BaseWaiWeiFragment;", "()V", "initRecyclerView", "", "loadData", "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.f  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class FenLouXiYuFragment extends BaseWaiWeiFragment {

    /* renamed from: j */
    public static final C5612a f30196j = new C5612a(null);

    /* renamed from: k */
    private HashMap f30197k;

    @Override // com.niming.weipa.p298ui.focus_on.BaseWaiWeiFragment
    /* renamed from: A */
    public void mo8099A() {
        HashMap hashMap = this.f30197k;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.weipa.p298ui.focus_on.BaseWaiWeiFragment
    /* renamed from: c */
    public View mo8096c(int i) {
        if (this.f30197k == null) {
            this.f30197k = new HashMap();
        }
        View view = (View) this.f30197k.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f30197k.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.weipa.p298ui.focus_on.BaseWaiWeiFragment, com.niming.weipa.base.AbstractC5212a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        mo8099A();
    }

    /* compiled from: FenLouXiYuFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/FenLouXiYuFragment$Companion;", "", "()V", "newInstance", "Lcom/niming/weipa/ui/focus_on/FenLouXiYuFragment;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.f$a */
    /* loaded from: classes2.dex */
    public static final class C5612a {
        private C5612a() {
        }

        public /* synthetic */ C5612a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final FenLouXiYuFragment m9939a() {
            Bundle bundle = new Bundle();
            FenLouXiYuFragment fVar = new FenLouXiYuFragment();
            fVar.setArguments(bundle);
            return fVar;
        }
    }

    @Override // com.niming.weipa.p298ui.focus_on.BaseWaiWeiFragment
    /* renamed from: x */
    public void mo8094x() {
        mo8097a(m9961s(), m9960t(), 2, m9958v(), m9957w());
    }

    @Override // com.niming.weipa.p298ui.focus_on.BaseWaiWeiFragment
    /* renamed from: y */
    public void mo8093y() {
        RecyclerView recyclerView = (RecyclerView) mo8096c(C5205R.C5207id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "recyclerView");
        recyclerView.setAdapter(m9962r());
        RecyclerView recyclerView2 = (RecyclerView) mo8096c(C5205R.C5207id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView2, "recyclerView");
        recyclerView2.setLayoutManager(new LinearLayoutManager(this.f28719c));
        SpaceViewItemLine fVar = new SpaceViewItemLine(SizeUtils.m30309a(17.0f));
        fVar.m6065b(true);
        fVar.m6066a(true);
        ((RecyclerView) mo8096c(C5205R.C5207id.recyclerView)).addItemDecoration(fVar);
        m9962r().m27167a(LoufenModel.class, new FenLouXiYuViewBinder(), (DiffUtil.AbstractC1018e) null);
    }
}
