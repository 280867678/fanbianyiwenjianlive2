package com.niming.weipa.widget;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.niming.framework.base.BaseDialogFragment;
import com.wechat.zeroone_twenty_five_0125.R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: VideoTipsDialogFragment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 )2\u00020\u0001:\u0002)*B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u001b\u001a\u00020\u001cH\u0016J\b\u0010\u001d\u001a\u00020\u001eH\u0016J\b\u0010\u001f\u001a\u00020\u001eH\u0014J\u0012\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#H\u0014J\u0010\u0010$\u001a\u00020!2\u0006\u0010%\u001a\u00020&H\u0014J\u000e\u0010'\u001a\u00020!2\u0006\u0010(\u001a\u00020\u0004R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\nX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000eR\u001a\u0010\u0012\u001a\u00020\u0013X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\u0013X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0015\"\u0004\b\u001a\u0010\u0017¨\u0006+"}, d2 = {"Lcom/niming/weipa/widget/VideoTipsDialogFragment;", "Lcom/niming/framework/base/BaseDialogFragment;", "()V", "clickMakeSure", "Lcom/niming/weipa/widget/VideoTipsDialogFragment$OnClickMakeSure;", "getClickMakeSure", "()Lcom/niming/weipa/widget/VideoTipsDialogFragment$OnClickMakeSure;", "setClickMakeSure", "(Lcom/niming/weipa/widget/VideoTipsDialogFragment$OnClickMakeSure;)V", "makeSure", "", "getMakeSure", "()Ljava/lang/String;", "setMakeSure", "(Ljava/lang/String;)V", "tips", "getTips", "setTips", "tvMakeSure", "Landroid/widget/TextView;", "getTvMakeSure", "()Landroid/widget/TextView;", "setTvMakeSure", "(Landroid/widget/TextView;)V", "tvTips", "getTvTips", "setTvTips", "getDimAmount", "", "getGravity", "", "getViewRes", "initBundle", "", "bundle", "Landroid/os/Bundle;", "initView", "view", "Landroid/view/View;", "setOnClickMakeSure", "onClickMakeSure", "Companion", "OnClickMakeSure", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class VideoTipsDialogFragment extends BaseDialogFragment {
    public static final a w0 = new a(null);
    @NotNull
    public TextView q0;
    @NotNull
    public TextView r0;
    @NotNull
    public String s0;
    @NotNull
    public String t0;
    @NotNull
    public b u0;
    private HashMap v0;

    /* compiled from: VideoTipsDialogFragment.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        private a() {
        }

        @NotNull
        public final VideoTipsDialogFragment a(@NotNull String tips, @NotNull String makeSure) {
            Intrinsics.checkParameterIsNotNull(tips, "tips");
            Intrinsics.checkParameterIsNotNull(makeSure, "makeSure");
            Bundle bundle = new Bundle();
            bundle.putString("tips", tips);
            bundle.putString("makeSure", makeSure);
            VideoTipsDialogFragment videoTipsDialogFragment = new VideoTipsDialogFragment();
            videoTipsDialogFragment.setArguments(bundle);
            return videoTipsDialogFragment;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* compiled from: VideoTipsDialogFragment.kt */
    /* loaded from: classes2.dex */
    public interface b {
        void a();
    }

    /* compiled from: VideoTipsDialogFragment.kt */
    /* loaded from: classes2.dex */
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            VideoTipsDialogFragment.this.p().a();
            VideoTipsDialogFragment.this.dismissAllowingStateLoss();
        }
    }

    public View a(int i) {
        if (this.v0 == null) {
            this.v0 = new HashMap();
        }
        View view = (View) this.v0.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.v0.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public final void a(@NotNull TextView textView) {
        Intrinsics.checkParameterIsNotNull(textView, "<set-?>");
        this.r0 = textView;
    }

    public final void b(@NotNull TextView textView) {
        Intrinsics.checkParameterIsNotNull(textView, "<set-?>");
        this.q0 = textView;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    protected int getViewRes() {
        return R.layout.dialog_fragment_video_tips;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    public float j() {
        return 0.5f;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    public int k() {
        return 17;
    }

    public void o() {
        HashMap hashMap = this.v0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.BaseDialogFragment, androidx.fragment.app.b, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        o();
    }

    @NotNull
    public final b p() {
        b bVar = this.u0;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clickMakeSure");
        }
        return bVar;
    }

    @NotNull
    public final String q() {
        String str = this.t0;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("makeSure");
        }
        return str;
    }

    @NotNull
    public final String r() {
        String str = this.s0;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tips");
        }
        return str;
    }

    @NotNull
    public final TextView s() {
        TextView textView = this.r0;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvMakeSure");
        }
        return textView;
    }

    @NotNull
    public final TextView t() {
        TextView textView = this.q0;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTips");
        }
        return textView;
    }

    public final void a(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.t0 = str;
    }

    public final void b(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.s0 = str;
    }

    public final void a(@NotNull b bVar) {
        Intrinsics.checkParameterIsNotNull(bVar, "<set-?>");
        this.u0 = bVar;
    }

    public final void b(@NotNull b onClickMakeSure) {
        Intrinsics.checkParameterIsNotNull(onClickMakeSure, "onClickMakeSure");
        this.u0 = onClickMakeSure;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    public void a(@Nullable Bundle bundle) {
        super.a(bundle);
        String str = null;
        this.s0 = String.valueOf(bundle != null ? bundle.getString("tips") : null);
        if (bundle != null) {
            str = bundle.getString("makeSure");
        }
        this.t0 = String.valueOf(str);
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    protected void a(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        View findViewById = view.findViewById(R.id.tvTips);
        Intrinsics.checkExpressionValueIsNotNull(findViewById, "view.findViewById(R.id.tvTips)");
        this.q0 = (TextView) findViewById;
        View findViewById2 = view.findViewById(R.id.tvMakeSure);
        Intrinsics.checkExpressionValueIsNotNull(findViewById2, "view.findViewById(R.id.tvMakeSure)");
        this.r0 = (TextView) findViewById2;
        TextView textView = this.q0;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTips");
        }
        String str = this.s0;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tips");
        }
        textView.setText(str);
        TextView textView2 = this.r0;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvMakeSure");
        }
        String str2 = this.t0;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("makeSure");
        }
        textView2.setText(str2);
        TextView textView3 = this.r0;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvMakeSure");
        }
        textView3.setOnClickListener(new c());
    }
}
