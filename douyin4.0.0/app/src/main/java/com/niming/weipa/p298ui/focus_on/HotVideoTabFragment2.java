package com.niming.weipa.p298ui.focus_on;

import android.os.Bundle;
import android.view.View;
import com.niming.weipa.p298ui.discovered.fragment.BaseCustomLabFragment;
import com.niming.weipa.utils.CommonExt;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: HotVideoTabFragment2.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\u000e\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016¨\u0006\n"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/HotVideoTabFragment2;", "Lcom/niming/weipa/ui/discovered/fragment/BaseCustomLabFragment;", "()V", "initBundle", "", "initFragment", "initTabTitle", "", "", "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.o  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class HotVideoTabFragment2 extends BaseCustomLabFragment {

    /* renamed from: j */
    public static final C5633a f30234j = new C5633a(null);

    /* renamed from: k */
    private HashMap f30235k;

    @Override // com.niming.weipa.p298ui.discovered.fragment.BaseCustomLabFragment
    /* renamed from: a */
    public View mo8221a(int i) {
        if (this.f30235k == null) {
            this.f30235k = new HashMap();
        }
        View view = (View) this.f30235k.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f30235k.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.weipa.p298ui.discovered.fragment.BaseCustomLabFragment, com.niming.weipa.base.AbstractC5212a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        mo8216v();
    }

    @Override // com.niming.weipa.p298ui.discovered.fragment.BaseCustomLabFragment
    /* renamed from: t */
    public void mo8218t() {
    }

    @Override // com.niming.weipa.p298ui.discovered.fragment.BaseCustomLabFragment
    /* renamed from: v */
    public void mo8216v() {
        HashMap hashMap = this.f30235k;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* compiled from: HotVideoTabFragment2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/HotVideoTabFragment2$Companion;", "", "()V", "newInstance", "Lcom/niming/weipa/ui/focus_on/HotVideoTabFragment2;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.o$a */
    /* loaded from: classes2.dex */
    public static final class C5633a {
        private C5633a() {
        }

        public /* synthetic */ C5633a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final HotVideoTabFragment2 m9850a() {
            Bundle bundle = new Bundle();
            HotVideoTabFragment2 oVar = new HotVideoTabFragment2();
            oVar.setArguments(bundle);
            return oVar;
        }
    }

    @Override // com.niming.weipa.p298ui.discovered.fragment.BaseCustomLabFragment
    /* renamed from: s */
    public void mo8219s() {
        m10933r().add(HotVideoShortVideoFragment.f30225j.m9865a());
        m10933r().add(HotVideoLongVideoFragment.f30222j.m9874a());
    }

    @Override // com.niming.weipa.p298ui.discovered.fragment.BaseCustomLabFragment
    @NotNull
    /* renamed from: u */
    public List<String> mo8217u() {
        return CommonExt.m6539a("小视频", "影片");
    }
}
