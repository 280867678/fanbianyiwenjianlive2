package com.niming.weipa.notice;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.niming.framework.base.BaseDialogFragment;
import com.wechat.gogogo_0423.R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: AlterDialogFragment.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 72\u00020\u0001:\u000278B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010&\u001a\u00020'H\u0016J\b\u0010(\u001a\u00020)H\u0016J\b\u0010*\u001a\u00020\rH\u0014J\b\u0010+\u001a\u00020)H\u0014J\u0010\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020/H\u0014J\u0010\u00100\u001a\u00020-2\u0006\u00101\u001a\u000202H\u0014J\b\u00103\u001a\u00020\rH\u0014J\u0010\u00104\u001a\u00020-2\u0006\u00105\u001a\u000202H\u0016J\u000e\u00106\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0015R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0006\"\u0004\b\u0013\u0010\bR\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\u00020\u001bX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001a\u0010 \u001a\u00020\u001bX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u001d\"\u0004\b\"\u0010\u001fR\u001a\u0010#\u001a\u00020\u001bX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u001d\"\u0004\b%\u0010\u001f¨\u00069"}, m3940d2 = {"Lcom/niming/weipa/notice/AlterDialogFragment;", "Lcom/niming/framework/base/BaseDialogFragment;", "()V", "cancelContent", "", "getCancelContent", "()Ljava/lang/String;", "setCancelContent", "(Ljava/lang/String;)V", FirebaseAnalytics.C4375b.f24926N, "getContent", "setContent", "isCancel", "", "()Z", "setCancel", "(Z)V", "makeSureContent", "getMakeSureContent", "setMakeSureContent", "onAlterClickListener", "Lcom/niming/weipa/notice/AlterDialogFragment$OnAlterClickListener;", "getOnAlterClickListener", "()Lcom/niming/weipa/notice/AlterDialogFragment$OnAlterClickListener;", "setOnAlterClickListener", "(Lcom/niming/weipa/notice/AlterDialogFragment$OnAlterClickListener;)V", "tvCancel", "Landroid/widget/TextView;", "getTvCancel", "()Landroid/widget/TextView;", "setTvCancel", "(Landroid/widget/TextView;)V", "tvContent", "getTvContent", "setTvContent", "tvMakeSure", "getTvMakeSure", "setTvMakeSure", "getDimAmount", "", "getGravity", "", "getIsCancelable", "getViewRes", "initBundle", "", "bundle", "Landroid/os/Bundle;", "initView", "view", "Landroid/view/View;", "isCancelableOutside", "onClick", "v", "setOnClickListener", "Companion", "OnAlterClickListener", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* loaded from: classes2.dex */
public final class AlterDialogFragment extends BaseDialogFragment {

    /* renamed from: e */
    public static final C5260a f29350e = new C5260a(null);
    @NotNull

    /* renamed from: a */
    public TextView f29351a;
    @NotNull

    /* renamed from: b */
    public TextView f29352b;
    @NotNull

    /* renamed from: d */
    public TextView f29353d;
    @NotNull

    /* renamed from: f */
    private String f29354f = "";
    @NotNull

    /* renamed from: g */
    private String f29355g = "";
    @NotNull

    /* renamed from: h */
    private String f29356h = "";

    /* renamed from: i */
    private boolean f29357i = true;
    @Nullable

    /* renamed from: j */
    private AbstractC5261b f29358j;

    /* renamed from: k */
    private HashMap f29359k;

    /* compiled from: AlterDialogFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&¨\u0006\u0005"}, m3940d2 = {"Lcom/niming/weipa/notice/AlterDialogFragment$OnAlterClickListener;", "", "onCancelClick", "", "onMakeSureClick", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.notice.AlterDialogFragment$b */
    /* loaded from: classes2.dex */
    public interface AbstractC5261b {
        /* renamed from: a */
        void mo6425a();

        /* renamed from: b */
        void mo6424b();
    }

    /* renamed from: a */
    public View m11143a(int i) {
        if (this.f29359k == null) {
            this.f29359k = new HashMap();
        }
        View view = (View) this.f29359k.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f29359k.put(Integer.valueOf(i), findViewById);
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
        return R.layout.dialog_fragment_alter;
    }

    @Override // com.niming.framework.base.BaseDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        m11125q();
    }

    /* renamed from: q */
    public void m11125q() {
        HashMap hashMap = this.f29359k;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* renamed from: a */
    public final void m11142a(@NotNull TextView textView) {
        Intrinsics.checkParameterIsNotNull(textView, "<set-?>");
        this.f29351a = textView;
    }

    @NotNull
    /* renamed from: e */
    public final TextView m11133e() {
        TextView textView = this.f29351a;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvContent");
        }
        return textView;
    }

    /* renamed from: b */
    public final void m11138b(@NotNull TextView textView) {
        Intrinsics.checkParameterIsNotNull(textView, "<set-?>");
        this.f29352b = textView;
    }

    @NotNull
    /* renamed from: g */
    public final TextView m11132g() {
        TextView textView = this.f29352b;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvMakeSure");
        }
        return textView;
    }

    /* renamed from: c */
    public final void m11135c(@NotNull TextView textView) {
        Intrinsics.checkParameterIsNotNull(textView, "<set-?>");
        this.f29353d = textView;
    }

    @NotNull
    /* renamed from: h */
    public final TextView m11131h() {
        TextView textView = this.f29353d;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvCancel");
        }
        return textView;
    }

    /* renamed from: a */
    public final void m11140a(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.f29354f = str;
    }

    @NotNull
    /* renamed from: l */
    public final String m11130l() {
        return this.f29354f;
    }

    /* renamed from: b */
    public final void m11136b(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.f29355g = str;
    }

    @NotNull
    /* renamed from: m */
    public final String m11129m() {
        return this.f29355g;
    }

    /* renamed from: c */
    public final void m11134c(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.f29356h = str;
    }

    @NotNull
    /* renamed from: n */
    public final String m11128n() {
        return this.f29356h;
    }

    /* compiled from: AlterDialogFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u001e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006J(\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\n¨\u0006\u000b"}, m3940d2 = {"Lcom/niming/weipa/notice/AlterDialogFragment$Companion;", "", "()V", "instance", "Lcom/niming/weipa/notice/AlterDialogFragment;", FirebaseAnalytics.C4375b.f24926N, "", "makeSureContent", "cancelContent", "isCancel", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.notice.AlterDialogFragment$a */
    /* loaded from: classes2.dex */
    public static final class C5260a {
        private C5260a() {
        }

        public /* synthetic */ C5260a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final AlterDialogFragment m11123a(@NotNull String content) {
            Intrinsics.checkParameterIsNotNull(content, "content");
            AlterDialogFragment alterDialogFragment = new AlterDialogFragment();
            Bundle bundle = new Bundle();
            bundle.putString(FirebaseAnalytics.C4375b.f24926N, content);
            alterDialogFragment.setArguments(bundle);
            return alterDialogFragment;
        }

        @NotNull
        /* renamed from: a */
        public final AlterDialogFragment m11122a(@NotNull String content, @NotNull String makeSureContent, @NotNull String cancelContent) {
            Intrinsics.checkParameterIsNotNull(content, "content");
            Intrinsics.checkParameterIsNotNull(makeSureContent, "makeSureContent");
            Intrinsics.checkParameterIsNotNull(cancelContent, "cancelContent");
            AlterDialogFragment alterDialogFragment = new AlterDialogFragment();
            Bundle bundle = new Bundle();
            bundle.putString(FirebaseAnalytics.C4375b.f24926N, content);
            bundle.putString("makeSureContent", makeSureContent);
            bundle.putString("cancelContent", cancelContent);
            bundle.putBoolean("isCancel", true);
            alterDialogFragment.setArguments(bundle);
            return alterDialogFragment;
        }

        @NotNull
        /* renamed from: a */
        public static /* synthetic */ AlterDialogFragment m11124a(C5260a aVar, String str, String str2, String str3, boolean z, int i, Object obj) {
            if ((i & 8) != 0) {
                z = true;
            }
            return aVar.m11121a(str, str2, str3, z);
        }

        @NotNull
        /* renamed from: a */
        public final AlterDialogFragment m11121a(@NotNull String content, @NotNull String makeSureContent, @NotNull String cancelContent, boolean z) {
            Intrinsics.checkParameterIsNotNull(content, "content");
            Intrinsics.checkParameterIsNotNull(makeSureContent, "makeSureContent");
            Intrinsics.checkParameterIsNotNull(cancelContent, "cancelContent");
            AlterDialogFragment alterDialogFragment = new AlterDialogFragment();
            Bundle bundle = new Bundle();
            bundle.putString(FirebaseAnalytics.C4375b.f24926N, content);
            bundle.putString("makeSureContent", makeSureContent);
            bundle.putString("cancelContent", cancelContent);
            bundle.putBoolean("isCancel", z);
            alterDialogFragment.setArguments(bundle);
            return alterDialogFragment;
        }
    }

    /* renamed from: a */
    public final void m11139a(boolean z) {
        this.f29357i = z;
    }

    /* renamed from: o */
    public final boolean m11127o() {
        return this.f29357i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    public boolean mo6186a() {
        return this.f29357i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: b */
    public boolean mo6180b() {
        return this.f29357i;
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
        this.f29354f = string;
        String string2 = bundle.getString("cancelContent");
        if (string2 == null) {
            string2 = "";
        }
        this.f29356h = string2;
        String string3 = bundle.getString("makeSureContent");
        if (string3 == null) {
            string3 = "";
        }
        this.f29355g = string3;
        this.f29357i = bundle.getBoolean("isCancel");
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    protected void mo6183a(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        View findViewById = view.findViewById(R.id.tvContent);
        Intrinsics.checkExpressionValueIsNotNull(findViewById, "view.findViewById(R.id.tvContent)");
        this.f29351a = (TextView) findViewById;
        View findViewById2 = view.findViewById(R.id.tvMakeSure);
        Intrinsics.checkExpressionValueIsNotNull(findViewById2, "view.findViewById(R.id.tvMakeSure)");
        this.f29352b = (TextView) findViewById2;
        View findViewById3 = view.findViewById(R.id.tvCancel);
        Intrinsics.checkExpressionValueIsNotNull(findViewById3, "view.findViewById(R.id.tvCancel)");
        this.f29353d = (TextView) findViewById3;
        TextView textView = this.f29352b;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvMakeSure");
        }
        AlterDialogFragment alterDialogFragment = this;
        textView.setOnClickListener(alterDialogFragment);
        TextView textView2 = this.f29353d;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvCancel");
        }
        textView2.setOnClickListener(alterDialogFragment);
        TextView textView3 = this.f29351a;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvContent");
        }
        textView3.setText(this.f29354f);
        boolean z = true;
        if (this.f29356h.length() > 0) {
            TextView textView4 = this.f29353d;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvCancel");
            }
            textView4.setText(this.f29356h);
        }
        if (this.f29355g.length() <= 0) {
            z = false;
        }
        if (z) {
            TextView textView5 = this.f29352b;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvMakeSure");
            }
            textView5.setText(this.f29355g);
        }
    }

    @Override // com.niming.framework.base.BaseDialogFragment, android.view.View.OnClickListener
    public void onClick(@NotNull View v) {
        Intrinsics.checkParameterIsNotNull(v, "v");
        super.onClick(v);
        int id = v.getId();
        if (id == R.id.tvCancel) {
            dismiss();
            AbstractC5261b bVar = this.f29358j;
            if (bVar != null) {
                bVar.mo6424b();
            }
        } else if (id == R.id.tvMakeSure) {
            dismiss();
            AbstractC5261b bVar2 = this.f29358j;
            if (bVar2 != null) {
                bVar2.mo6425a();
            }
        }
    }

    /* renamed from: a */
    public final void m11141a(@Nullable AbstractC5261b bVar) {
        this.f29358j = bVar;
    }

    @Nullable
    /* renamed from: p */
    public final AbstractC5261b m11126p() {
        return this.f29358j;
    }

    @NotNull
    /* renamed from: b */
    public final AlterDialogFragment m11137b(@NotNull AbstractC5261b onAlterClickListener) {
        Intrinsics.checkParameterIsNotNull(onAlterClickListener, "onAlterClickListener");
        this.f29358j = onAlterClickListener;
        return this;
    }
}
