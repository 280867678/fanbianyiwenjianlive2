package com.niming.weipa.notice;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.alipay.sdk.widget.C1721d;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.niming.framework.base.BaseDialogFragment;
import com.wechat.gogogo_0423.R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: TitleDialogFragment.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 62\u00020\u0001:\u000267B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010'\u001a\u00020(H\u0016J\b\u0010)\u001a\u00020*H\u0016J\b\u0010+\u001a\u00020*H\u0014J\u0010\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020/H\u0014J\u0010\u00100\u001a\u00020-2\u0006\u00101\u001a\u000202H\u0014J\u0010\u00103\u001a\u00020-2\u0006\u00104\u001a\u000202H\u0016J\u000e\u00105\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0010R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001a\u0010\f\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0006\"\u0004\b\u0017\u0010\bR\u001a\u0010\u0018\u001a\u00020\u0019X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001e\u001a\u00020\u0019X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u001b\"\u0004\b \u0010\u001dR\u001a\u0010!\u001a\u00020\u0019X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u001b\"\u0004\b#\u0010\u001dR\u001a\u0010$\u001a\u00020\u0019X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u001b\"\u0004\b&\u0010\u001d¨\u00068"}, m3940d2 = {"Lcom/niming/weipa/notice/TitleDialogFragment;", "Lcom/niming/framework/base/BaseDialogFragment;", "()V", "cancel", "", "getCancel", "()Ljava/lang/String;", "setCancel", "(Ljava/lang/String;)V", FirebaseAnalytics.C4375b.f24926N, "getContent", "setContent", "makeSure", "getMakeSure", "setMakeSure", "onAlterClickListener", "Lcom/niming/weipa/notice/TitleDialogFragment$OnAlterClickListener;", "getOnAlterClickListener", "()Lcom/niming/weipa/notice/TitleDialogFragment$OnAlterClickListener;", "setOnAlterClickListener", "(Lcom/niming/weipa/notice/TitleDialogFragment$OnAlterClickListener;)V", "title", "getTitle", C1721d.f11582f, "tvCancel", "Landroid/widget/TextView;", "getTvCancel", "()Landroid/widget/TextView;", "setTvCancel", "(Landroid/widget/TextView;)V", "tvContent", "getTvContent", "setTvContent", "tvMakeSure", "getTvMakeSure", "setTvMakeSure", "tvtTitle", "getTvtTitle", "setTvtTitle", "getDimAmount", "", "getGravity", "", "getViewRes", "initBundle", "", "bundle", "Landroid/os/Bundle;", "initView", "view", "Landroid/view/View;", "onClick", "v", "setOnClickListener", "Companion", "OnAlterClickListener", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* loaded from: classes2.dex */
public final class TitleDialogFragment extends BaseDialogFragment {

    /* renamed from: f */
    public static final C5276a f29404f = new C5276a(null);
    @NotNull

    /* renamed from: a */
    public TextView f29405a;
    @NotNull

    /* renamed from: b */
    public TextView f29406b;
    @NotNull

    /* renamed from: d */
    public TextView f29407d;
    @NotNull

    /* renamed from: e */
    public TextView f29408e;
    @NotNull

    /* renamed from: g */
    private String f29409g = "";
    @NotNull

    /* renamed from: h */
    private String f29410h = "";
    @NotNull

    /* renamed from: i */
    private String f29411i = "";
    @NotNull

    /* renamed from: j */
    private String f29412j = "";
    @Nullable

    /* renamed from: k */
    private AbstractC5277b f29413k;

    /* renamed from: l */
    private HashMap f29414l;

    /* compiled from: TitleDialogFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&¨\u0006\u0005"}, m3940d2 = {"Lcom/niming/weipa/notice/TitleDialogFragment$OnAlterClickListener;", "", "onCancelClick", "", "onMakeSureClick", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.notice.TitleDialogFragment$b */
    /* loaded from: classes2.dex */
    public interface AbstractC5277b {
        /* renamed from: a */
        void mo7629a();

        /* renamed from: b */
        void mo7628b();
    }

    /* renamed from: a */
    public View m11081a(int i) {
        if (this.f29414l == null) {
            this.f29414l = new HashMap();
        }
        View view = (View) this.f29414l.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f29414l.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: c */
    public float mo6178c() {
        return 0.7f;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: d */
    public int mo6177d() {
        return 17;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: f */
    protected int mo6175f() {
        return R.layout.dialog_fragment_title;
    }

    @Override // com.niming.framework.base.BaseDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        m11061r();
    }

    /* renamed from: r */
    public void m11061r() {
        HashMap hashMap = this.f29414l;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* renamed from: a */
    public final void m11080a(@NotNull TextView textView) {
        Intrinsics.checkParameterIsNotNull(textView, "<set-?>");
        this.f29405a = textView;
    }

    @NotNull
    /* renamed from: e */
    public final TextView m11070e() {
        TextView textView = this.f29405a;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvtTitle");
        }
        return textView;
    }

    /* renamed from: b */
    public final void m11077b(@NotNull TextView textView) {
        Intrinsics.checkParameterIsNotNull(textView, "<set-?>");
        this.f29406b = textView;
    }

    @NotNull
    /* renamed from: g */
    public final TextView m11069g() {
        TextView textView = this.f29406b;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvContent");
        }
        return textView;
    }

    /* renamed from: c */
    public final void m11074c(@NotNull TextView textView) {
        Intrinsics.checkParameterIsNotNull(textView, "<set-?>");
        this.f29407d = textView;
    }

    @NotNull
    /* renamed from: h */
    public final TextView m11068h() {
        TextView textView = this.f29407d;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvMakeSure");
        }
        return textView;
    }

    /* renamed from: d */
    public final void m11072d(@NotNull TextView textView) {
        Intrinsics.checkParameterIsNotNull(textView, "<set-?>");
        this.f29408e = textView;
    }

    @NotNull
    /* renamed from: l */
    public final TextView m11067l() {
        TextView textView = this.f29408e;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvCancel");
        }
        return textView;
    }

    /* renamed from: a */
    public final void m11078a(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.f29409g = str;
    }

    @NotNull
    /* renamed from: m */
    public final String m11066m() {
        return this.f29409g;
    }

    /* renamed from: b */
    public final void m11075b(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.f29410h = str;
    }

    @NotNull
    /* renamed from: n */
    public final String m11065n() {
        return this.f29410h;
    }

    /* renamed from: c */
    public final void m11073c(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.f29411i = str;
    }

    @NotNull
    /* renamed from: o */
    public final String m11064o() {
        return this.f29411i;
    }

    /* renamed from: d */
    public final void m11071d(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.f29412j = str;
    }

    @NotNull
    /* renamed from: p */
    public final String m11063p() {
        return this.f29412j;
    }

    /* compiled from: TitleDialogFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J*\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u0006¨\u0006\n"}, m3940d2 = {"Lcom/niming/weipa/notice/TitleDialogFragment$Companion;", "", "()V", "instance", "Lcom/niming/weipa/notice/TitleDialogFragment;", FirebaseAnalytics.C4375b.f24926N, "", "title", "cancel", "makeSure", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.notice.TitleDialogFragment$a */
    /* loaded from: classes2.dex */
    public static final class C5276a {
        private C5276a() {
        }

        public /* synthetic */ C5276a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public static /* synthetic */ TitleDialogFragment m11060a(C5276a aVar, String str, String str2, String str3, String str4, int i, Object obj) {
            if ((i & 4) != 0) {
                str3 = "取消";
            }
            if ((i & 8) != 0) {
                str4 = "保存";
            }
            return aVar.m11059a(str, str2, str3, str4);
        }

        @NotNull
        /* renamed from: a */
        public final TitleDialogFragment m11059a(@NotNull String content, @NotNull String title, @NotNull String cancel, @NotNull String makeSure) {
            Intrinsics.checkParameterIsNotNull(content, "content");
            Intrinsics.checkParameterIsNotNull(title, "title");
            Intrinsics.checkParameterIsNotNull(cancel, "cancel");
            Intrinsics.checkParameterIsNotNull(makeSure, "makeSure");
            TitleDialogFragment titleDialogFragment = new TitleDialogFragment();
            Bundle bundle = new Bundle();
            bundle.putString(FirebaseAnalytics.C4375b.f24926N, content);
            bundle.putString("title", title);
            bundle.putString("cancel", cancel);
            bundle.putString("makeSure", makeSure);
            titleDialogFragment.setArguments(bundle);
            return titleDialogFragment;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    public void mo6184a(@NotNull Bundle bundle) {
        Intrinsics.checkParameterIsNotNull(bundle, "bundle");
        super.mo6184a(bundle);
        String string = bundle.getString(FirebaseAnalytics.C4375b.f24926N);
        if (string == null) {
            string = "";
        }
        this.f29409g = string;
        String string2 = bundle.getString("title");
        if (string2 == null) {
            string2 = "";
        }
        this.f29410h = string2;
        String string3 = bundle.getString("makeSure");
        if (string3 == null) {
            string3 = "";
        }
        this.f29412j = string3;
        String string4 = bundle.getString("cancel");
        if (string4 == null) {
            string4 = "";
        }
        this.f29411i = string4;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    protected void mo6183a(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        View findViewById = view.findViewById(R.id.tvtTitle);
        Intrinsics.checkExpressionValueIsNotNull(findViewById, "view.findViewById(R.id.tvtTitle)");
        this.f29405a = (TextView) findViewById;
        View findViewById2 = view.findViewById(R.id.tvContent);
        Intrinsics.checkExpressionValueIsNotNull(findViewById2, "view.findViewById(R.id.tvContent)");
        this.f29406b = (TextView) findViewById2;
        View findViewById3 = view.findViewById(R.id.tvMakeSure);
        Intrinsics.checkExpressionValueIsNotNull(findViewById3, "view.findViewById(R.id.tvMakeSure)");
        this.f29407d = (TextView) findViewById3;
        View findViewById4 = view.findViewById(R.id.tvCancel);
        Intrinsics.checkExpressionValueIsNotNull(findViewById4, "view.findViewById(R.id.tvCancel)");
        this.f29408e = (TextView) findViewById4;
        TextView textView = this.f29407d;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvMakeSure");
        }
        TitleDialogFragment titleDialogFragment = this;
        textView.setOnClickListener(titleDialogFragment);
        TextView textView2 = this.f29408e;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvCancel");
        }
        textView2.setOnClickListener(titleDialogFragment);
        if (!TextUtils.isEmpty(this.f29409g)) {
            TextView textView3 = this.f29406b;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvContent");
            }
            textView3.setText(this.f29409g);
        }
        if (!TextUtils.isEmpty(this.f29410h)) {
            TextView textView4 = this.f29405a;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvtTitle");
            }
            textView4.setText(this.f29410h);
        }
        if (!TextUtils.isEmpty(this.f29411i)) {
            TextView textView5 = this.f29408e;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvCancel");
            }
            textView5.setText(this.f29411i);
        }
        if (!TextUtils.isEmpty(this.f29412j)) {
            TextView textView6 = this.f29407d;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvMakeSure");
            }
            textView6.setText(this.f29412j);
        }
    }

    @Override // com.niming.framework.base.BaseDialogFragment, android.view.View.OnClickListener
    public void onClick(@NotNull View v) {
        Intrinsics.checkParameterIsNotNull(v, "v");
        super.onClick(v);
        int id = v.getId();
        if (id == R.id.tvCancel) {
            dismiss();
            AbstractC5277b bVar = this.f29413k;
            if (bVar != null) {
                bVar.mo7628b();
            }
        } else if (id == R.id.tvMakeSure) {
            dismiss();
            AbstractC5277b bVar2 = this.f29413k;
            if (bVar2 != null) {
                bVar2.mo7629a();
            }
        }
    }

    /* renamed from: a */
    public final void m11079a(@Nullable AbstractC5277b bVar) {
        this.f29413k = bVar;
    }

    @Nullable
    /* renamed from: q */
    public final AbstractC5277b m11062q() {
        return this.f29413k;
    }

    @NotNull
    /* renamed from: b */
    public final TitleDialogFragment m11076b(@NotNull AbstractC5277b onAlterClickListener) {
        Intrinsics.checkParameterIsNotNull(onAlterClickListener, "onAlterClickListener");
        this.f29413k = onAlterClickListener;
        return this;
    }
}
