package com.niming.weipa.notice;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.lili.dwalulu.R;
import com.niming.framework.base.BaseDialogFragment;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: AlterDialogFragment.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 *2\u00020\u0001:\u0002*+B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u001b\u001a\u00020\u001cH\u0016J\b\u0010\u001d\u001a\u00020\u001eH\u0016J\b\u0010\u001f\u001a\u00020\u001eH\u0014J\u0010\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0014J\u0010\u0010$\u001a\u00020!2\u0006\u0010%\u001a\u00020&H\u0014J\u0010\u0010'\u001a\u00020!2\u0006\u0010(\u001a\u00020&H\u0016J\u000e\u0010)\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\nR\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u0010X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0012\"\u0004\b\u0017\u0010\u0014R\u001a\u0010\u0018\u001a\u00020\u0010X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0012\"\u0004\b\u001a\u0010\u0014¨\u0006,"}, m3936d2 = {"Lcom/niming/weipa/notice/AlterDialogFragment;", "Lcom/niming/framework/base/BaseDialogFragment;", "()V", FirebaseAnalytics.C4012b.f22900N, "", "getContent", "()Ljava/lang/String;", "setContent", "(Ljava/lang/String;)V", "onAlterClickListener", "Lcom/niming/weipa/notice/AlterDialogFragment$OnAlterClickListener;", "getOnAlterClickListener", "()Lcom/niming/weipa/notice/AlterDialogFragment$OnAlterClickListener;", "setOnAlterClickListener", "(Lcom/niming/weipa/notice/AlterDialogFragment$OnAlterClickListener;)V", "tvCancel", "Landroid/widget/TextView;", "getTvCancel", "()Landroid/widget/TextView;", "setTvCancel", "(Landroid/widget/TextView;)V", "tvContent", "getTvContent", "setTvContent", "tvMakeSure", "getTvMakeSure", "setTvMakeSure", "getDimAmount", "", "getGravity", "", "getViewRes", "initBundle", "", "bundle", "Landroid/os/Bundle;", "initView", "view", "Landroid/view/View;", "onClick", "v", "setOnClickListener", "Companion", "OnAlterClickListener", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
/* loaded from: classes2.dex */
public final class AlterDialogFragment extends BaseDialogFragment {

    /* renamed from: e */
    public static final C4848a f27073e = new C4848a(null);
    @NotNull

    /* renamed from: b */
    public TextView f27074b;
    @NotNull

    /* renamed from: c */
    public TextView f27075c;
    @NotNull

    /* renamed from: d */
    public TextView f27076d;
    @NotNull

    /* renamed from: f */
    private String f27077f = "";
    @Nullable

    /* renamed from: g */
    private AbstractC4849b f27078g;

    /* renamed from: h */
    private HashMap f27079h;

    /* compiled from: AlterDialogFragment.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&¨\u0006\u0005"}, m3936d2 = {"Lcom/niming/weipa/notice/AlterDialogFragment$OnAlterClickListener;", "", "onCancelClick", "", "onMakeSureClick", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.notice.AlterDialogFragment$b */
    /* loaded from: classes2.dex */
    public interface AbstractC4849b {
        /* renamed from: a */
        void mo7456a();

        /* renamed from: b */
        void mo7454b();
    }

    /* renamed from: a */
    public View m8791a(int i) {
        if (this.f27079h == null) {
            this.f27079h = new HashMap();
        }
        View view = (View) this.f27079h.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f27079h.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: c */
    public int mo6226c() {
        return 17;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: d */
    public float mo6224d() {
        return 0.7f;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: h */
    protected int mo6222h() {
        return R.layout.dialog_fragment_alter;
    }

    /* renamed from: n */
    public void m8779n() {
        HashMap hashMap = this.f27079h;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.BaseDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        m8779n();
    }

    /* renamed from: a */
    public final void m8790a(@NotNull TextView textView) {
        Intrinsics.checkParameterIsNotNull(textView, "<set-?>");
        this.f27074b = textView;
    }

    @NotNull
    /* renamed from: i */
    public final TextView m8784i() {
        TextView textView = this.f27074b;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvContent");
        }
        return textView;
    }

    /* renamed from: b */
    public final void m8787b(@NotNull TextView textView) {
        Intrinsics.checkParameterIsNotNull(textView, "<set-?>");
        this.f27075c = textView;
    }

    @NotNull
    /* renamed from: j */
    public final TextView m8783j() {
        TextView textView = this.f27075c;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvMakeSure");
        }
        return textView;
    }

    /* renamed from: c */
    public final void m8785c(@NotNull TextView textView) {
        Intrinsics.checkParameterIsNotNull(textView, "<set-?>");
        this.f27076d = textView;
    }

    @NotNull
    /* renamed from: k */
    public final TextView m8782k() {
        TextView textView = this.f27076d;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvCancel");
        }
        return textView;
    }

    /* renamed from: a */
    public final void m8788a(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.f27077f = str;
    }

    @NotNull
    /* renamed from: l */
    public final String m8781l() {
        return this.f27077f;
    }

    /* compiled from: AlterDialogFragment.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, m3936d2 = {"Lcom/niming/weipa/notice/AlterDialogFragment$Companion;", "", "()V", "instance", "Lcom/niming/weipa/notice/AlterDialogFragment;", FirebaseAnalytics.C4012b.f22900N, "", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.notice.AlterDialogFragment$a */
    /* loaded from: classes2.dex */
    public static final class C4848a {
        private C4848a() {
        }

        public /* synthetic */ C4848a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final AlterDialogFragment m8778a(@NotNull String content) {
            Intrinsics.checkParameterIsNotNull(content, "content");
            AlterDialogFragment alterDialogFragment = new AlterDialogFragment();
            Bundle bundle = new Bundle();
            bundle.putString(FirebaseAnalytics.C4012b.f22900N, content);
            alterDialogFragment.setArguments(bundle);
            return alterDialogFragment;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    public void mo6231a(@NotNull Bundle bundle) {
        Intrinsics.checkParameterIsNotNull(bundle, "bundle");
        super.mo6231a(bundle);
        String string = bundle.getString(FirebaseAnalytics.C4012b.f22900N);
        Intrinsics.checkExpressionValueIsNotNull(string, "bundle.getString(\"content\")");
        this.f27077f = string;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    protected void mo6230a(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        View findViewById = view.findViewById(R.id.tvContent);
        Intrinsics.checkExpressionValueIsNotNull(findViewById, "view.findViewById(R.id.tvContent)");
        this.f27074b = (TextView) findViewById;
        View findViewById2 = view.findViewById(R.id.tvMakeSure);
        Intrinsics.checkExpressionValueIsNotNull(findViewById2, "view.findViewById(R.id.tvMakeSure)");
        this.f27075c = (TextView) findViewById2;
        View findViewById3 = view.findViewById(R.id.tvCancel);
        Intrinsics.checkExpressionValueIsNotNull(findViewById3, "view.findViewById(R.id.tvCancel)");
        this.f27076d = (TextView) findViewById3;
        TextView textView = this.f27075c;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvMakeSure");
        }
        AlterDialogFragment alterDialogFragment = this;
        textView.setOnClickListener(alterDialogFragment);
        TextView textView2 = this.f27076d;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvCancel");
        }
        textView2.setOnClickListener(alterDialogFragment);
        TextView textView3 = this.f27074b;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvContent");
        }
        textView3.setText(this.f27077f);
    }

    @Override // com.niming.framework.base.BaseDialogFragment, android.view.View.OnClickListener
    public void onClick(@NotNull View v) {
        Intrinsics.checkParameterIsNotNull(v, "v");
        super.onClick(v);
        int id = v.getId();
        if (id == R.id.tvCancel) {
            dismiss();
            AbstractC4849b bVar = this.f27078g;
            if (bVar != null) {
                bVar.mo7454b();
            }
        } else if (id == R.id.tvMakeSure) {
            dismiss();
            AbstractC4849b bVar2 = this.f27078g;
            if (bVar2 != null) {
                bVar2.mo7456a();
            }
        }
    }

    /* renamed from: a */
    public final void m8789a(@Nullable AbstractC4849b bVar) {
        this.f27078g = bVar;
    }

    @Nullable
    /* renamed from: m */
    public final AbstractC4849b m8780m() {
        return this.f27078g;
    }

    @NotNull
    /* renamed from: b */
    public final AlterDialogFragment m8786b(@NotNull AbstractC4849b onAlterClickListener) {
        Intrinsics.checkParameterIsNotNull(onAlterClickListener, "onAlterClickListener");
        this.f27078g = onAlterClickListener;
        return this;
    }
}
