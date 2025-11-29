package com.niming.weipa.ui.discovered.b;

import android.os.Bundle;
import android.view.View;
import com.niming.weipa.utils.j;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: DiscoveredDetailLittleVideoFragment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\nH\u0016J\u000e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\rH\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u000f"}, d2 = {"Lcom/niming/weipa/ui/discovered/fragment/DiscoveredDetailLittleVideoFragment;", "Lcom/niming/weipa/ui/discovered/fragment/BaseCustomLabFragment;", "()V", "targetId", "", "getTargetId", "()Ljava/lang/String;", "setTargetId", "(Ljava/lang/String;)V", "initBundle", "", "initFragment", "initTabTitle", "", "Companion", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class b extends com.niming.weipa.ui.discovered.b.a {
    public static final a G0 = new a(null);
    @NotNull
    private String E0 = "";
    private HashMap F0;

    /* compiled from: DiscoveredDetailLittleVideoFragment.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        private a() {
        }

        @NotNull
        public final b a(@Nullable String str) {
            Bundle bundle = new Bundle();
            b bVar = new b();
            bundle.putString("targetId", str);
            bVar.setArguments(bundle);
            return bVar;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // com.niming.weipa.ui.discovered.b.a
    public View a(int i) {
        if (this.F0 == null) {
            this.F0 = new HashMap();
        }
        View view = (View) this.F0.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.F0.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public final void b(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.E0 = str;
    }

    @Override // com.niming.weipa.ui.discovered.b.a, com.niming.weipa.base.a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        t();
    }

    @Override // com.niming.weipa.ui.discovered.b.a
    public void t() {
        HashMap hashMap = this.F0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.weipa.ui.discovered.b.a
    public void v() {
        String str;
        Bundle arguments = getArguments();
        if (arguments == null || (str = arguments.getString("targetId")) == null) {
            str = "";
        }
        this.E0 = str;
    }

    @Override // com.niming.weipa.ui.discovered.b.a
    public void w() {
        u().add(d.G0.a(this.E0, "hot"));
        u().add(d.G0.a(this.E0, "latest"));
    }

    @Override // com.niming.weipa.ui.discovered.b.a
    @NotNull
    public List<String> x() {
        return j.a("最热", "最新");
    }

    @NotNull
    public final String y() {
        return this.E0;
    }
}
