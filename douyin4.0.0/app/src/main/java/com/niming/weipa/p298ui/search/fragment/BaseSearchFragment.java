package com.niming.weipa.p298ui.search.fragment;

import android.view.View;
import com.lzy.okgo.cache.CacheEntity;
import com.niming.weipa.base.AbstractC5212a;
import java.util.HashMap;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: BaseSearchFragment.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\b&\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\t"}, m3940d2 = {"Lcom/niming/weipa/ui/search/fragment/BaseSearchFragment;", "Lcom/niming/weipa/base/BaseFragment;", "()V", "searchTheKey", "", CacheEntity.KEY, "", "isByInput", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.search.fragment.a  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public abstract class BaseSearchFragment extends AbstractC5212a {

    /* renamed from: j */
    private HashMap f31943j;

    /* renamed from: a */
    public View mo7324a(int i) {
        if (this.f31943j == null) {
            this.f31943j = new HashMap();
        }
        View view = (View) this.f31943j.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f31943j.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: a */
    public abstract void mo7316a(@NotNull String str, boolean z);

    @Override // com.niming.weipa.base.AbstractC5212a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        mo7306r();
    }

    /* renamed from: r */
    public void mo7306r() {
        HashMap hashMap = this.f31943j;
        if (hashMap != null) {
            hashMap.clear();
        }
    }
}
