package com.niming.weipa.p274ui.focus_on;

import android.os.Bundle;
import android.view.View;
import com.lili.dwalulu.R;
import com.niming.weipa.base.AbstractC4808a;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: ErrorFragment.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\u0012\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¨\u0006\n"}, m3936d2 = {"Lcom/niming/weipa/ui/focus_on/ErrorFragment;", "Lcom/niming/weipa/base/BaseFragment;", "()V", "getViewRes", "", "onClick", "", "v", "Landroid/view/View;", "Companion", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.a  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class ErrorFragment extends AbstractC4808a {

    /* renamed from: j */
    public static final C4977a f27433j = new C4977a(null);

    /* renamed from: k */
    private HashMap f27434k;

    /* renamed from: a */
    public View m8482a(int i) {
        if (this.f27434k == null) {
            this.f27434k = new HashMap();
        }
        View view = (View) this.f27434k.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f27434k.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.framework.base.IFragment
    /* renamed from: i */
    public int mo6860i() {
        return R.layout.fragment_error;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View view) {
    }

    @Override // com.niming.weipa.base.AbstractC4808a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        m8481s();
    }

    /* renamed from: s */
    public void m8481s() {
        HashMap hashMap = this.f27434k;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* compiled from: ErrorFragment.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, m3936d2 = {"Lcom/niming/weipa/ui/focus_on/ErrorFragment$Companion;", "", "()V", "newInstance", "Lcom/niming/weipa/ui/focus_on/ErrorFragment;", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.a$a */
    /* loaded from: classes2.dex */
    public static final class C4977a {
        private C4977a() {
        }

        public /* synthetic */ C4977a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final ErrorFragment m8480a() {
            Bundle bundle = new Bundle();
            ErrorFragment aVar = new ErrorFragment();
            aVar.setArguments(bundle);
            return aVar;
        }
    }
}
