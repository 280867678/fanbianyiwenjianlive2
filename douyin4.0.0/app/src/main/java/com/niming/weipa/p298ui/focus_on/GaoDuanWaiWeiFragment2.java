package com.niming.weipa.p298ui.focus_on;

import android.os.Bundle;
import android.view.View;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: GaoDuanWaiWeiFragment2.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/GaoDuanWaiWeiFragment2;", "Lcom/niming/weipa/ui/focus_on/BaseWaiWeiFragment;", "()V", "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.k  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public class GaoDuanWaiWeiFragment2 extends BaseWaiWeiFragment {

    /* renamed from: j */
    public static final C5627a f30220j = new C5627a(null);

    /* renamed from: k */
    private HashMap f30221k;

    @Override // com.niming.weipa.p298ui.focus_on.BaseWaiWeiFragment
    /* renamed from: A */
    public void mo8099A() {
        HashMap hashMap = this.f30221k;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.weipa.p298ui.focus_on.BaseWaiWeiFragment
    /* renamed from: c */
    public View mo8096c(int i) {
        if (this.f30221k == null) {
            this.f30221k = new HashMap();
        }
        View view = (View) this.f30221k.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f30221k.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.weipa.p298ui.focus_on.BaseWaiWeiFragment, com.niming.weipa.base.AbstractC5212a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        mo8099A();
    }

    /* compiled from: GaoDuanWaiWeiFragment2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/GaoDuanWaiWeiFragment2$Companion;", "", "()V", "newInstance", "Lcom/niming/weipa/ui/focus_on/GaoDuanWaiWeiFragment2;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.k$a */
    /* loaded from: classes2.dex */
    public static final class C5627a {
        private C5627a() {
        }

        public /* synthetic */ C5627a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final GaoDuanWaiWeiFragment2 m9884a() {
            Bundle bundle = new Bundle();
            GaoDuanWaiWeiFragment2 kVar = new GaoDuanWaiWeiFragment2();
            kVar.setArguments(bundle);
            return kVar;
        }
    }
}
