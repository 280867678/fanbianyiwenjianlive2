package com.niming.weipa.p274ui.search.fragment;

import android.view.View;
import com.lzy.okgo.cache.CacheEntity;
import com.niming.weipa.base.AbstractC4808a;
import java.util.HashMap;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: BaseSearchFragment.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b&\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H&¨\u0006\u0007"}, m3936d2 = {"Lcom/niming/weipa/ui/search/fragment/BaseSearchFragment;", "Lcom/niming/weipa/base/BaseFragment;", "()V", "searchTheKey", "", CacheEntity.KEY, "", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.search.fragment.a  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public abstract class BaseSearchFragment extends AbstractC4808a {

    /* renamed from: j */
    private HashMap f28529j;

    /* renamed from: a */
    public View m7065a(int i) {
        if (this.f28529j == null) {
            this.f28529j = new HashMap();
        }
        View view = (View) this.f28529j.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f28529j.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: b */
    public abstract void m7064b(@NotNull String str);

    @Override // com.niming.weipa.base.AbstractC4808a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        m7063s();
    }

    /* renamed from: s */
    public void m7063s() {
        HashMap hashMap = this.f28529j;
        if (hashMap != null) {
            hashMap.clear();
        }
    }
}
