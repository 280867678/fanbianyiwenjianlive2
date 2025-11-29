package com.niming.weipa.p298ui.focus_on;

import android.os.Bundle;
import android.view.View;
import com.niming.weipa.base.AbstractC5212a;
import com.wechat.gogogo_0423.R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: ErrorFragment.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\u0012\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¨\u0006\n"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/ErrorFragment;", "Lcom/niming/weipa/base/BaseFragment;", "()V", "getViewRes", "", "onClick", "", "v", "Landroid/view/View;", "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.e  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class ErrorFragment extends AbstractC5212a {

    /* renamed from: j */
    public static final C5611a f30194j = new C5611a(null);

    /* renamed from: k */
    private HashMap f30195k;

    /* renamed from: a */
    public View m9942a(int i) {
        if (this.f30195k == null) {
            this.f30195k = new HashMap();
        }
        View view = (View) this.f30195k.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f30195k.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.framework.base.IFragment
    /* renamed from: i */
    public int mo6927i() {
        return R.layout.fragment_error;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View view) {
    }

    @Override // com.niming.weipa.base.AbstractC5212a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        m9941r();
    }

    /* renamed from: r */
    public void m9941r() {
        HashMap hashMap = this.f30195k;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* compiled from: ErrorFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/ErrorFragment$Companion;", "", "()V", "newInstance", "Lcom/niming/weipa/ui/focus_on/ErrorFragment;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.e$a */
    /* loaded from: classes2.dex */
    public static final class C5611a {
        private C5611a() {
        }

        public /* synthetic */ C5611a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final ErrorFragment m9940a() {
            Bundle bundle = new Bundle();
            ErrorFragment eVar = new ErrorFragment();
            eVar.setArguments(bundle);
            return eVar;
        }
    }
}
