package com.niming.weipa.widget;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.niming.framework.base.BaseDialogFragment;
import com.wechat.gogogo_0423.R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: VideoTipsDialogFragment.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 )2\u00020\u0001:\u0002)*B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u001b\u001a\u00020\u001cH\u0016J\b\u0010\u001d\u001a\u00020\u001eH\u0016J\b\u0010\u001f\u001a\u00020\u001eH\u0014J\u0012\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#H\u0014J\u0010\u0010$\u001a\u00020!2\u0006\u0010%\u001a\u00020&H\u0014J\u000e\u0010'\u001a\u00020!2\u0006\u0010(\u001a\u00020\u0004R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\nX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000eR\u001a\u0010\u0012\u001a\u00020\u0013X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\u0013X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0015\"\u0004\b\u001a\u0010\u0017¨\u0006+"}, m3940d2 = {"Lcom/niming/weipa/widget/VideoTipsDialogFragment;", "Lcom/niming/framework/base/BaseDialogFragment;", "()V", "clickMakeSure", "Lcom/niming/weipa/widget/VideoTipsDialogFragment$OnClickMakeSure;", "getClickMakeSure", "()Lcom/niming/weipa/widget/VideoTipsDialogFragment$OnClickMakeSure;", "setClickMakeSure", "(Lcom/niming/weipa/widget/VideoTipsDialogFragment$OnClickMakeSure;)V", "makeSure", "", "getMakeSure", "()Ljava/lang/String;", "setMakeSure", "(Ljava/lang/String;)V", "tips", "getTips", "setTips", "tvMakeSure", "Landroid/widget/TextView;", "getTvMakeSure", "()Landroid/widget/TextView;", "setTvMakeSure", "(Landroid/widget/TextView;)V", "tvTips", "getTvTips", "setTvTips", "getDimAmount", "", "getGravity", "", "getViewRes", "initBundle", "", "bundle", "Landroid/os/Bundle;", "initView", "view", "Landroid/view/View;", "setOnClickMakeSure", "onClickMakeSure", "Companion", "OnClickMakeSure", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* loaded from: classes2.dex */
public final class VideoTipsDialogFragment extends BaseDialogFragment {

    /* renamed from: g */
    public static final C6603a f32941g = new C6603a(null);
    @NotNull

    /* renamed from: a */
    public TextView f32942a;
    @NotNull

    /* renamed from: b */
    public TextView f32943b;
    @NotNull

    /* renamed from: d */
    public String f32944d;
    @NotNull

    /* renamed from: e */
    public String f32945e;
    @NotNull

    /* renamed from: f */
    public AbstractC6604b f32946f;

    /* renamed from: h */
    private HashMap f32947h;

    /* compiled from: VideoTipsDialogFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, m3940d2 = {"Lcom/niming/weipa/widget/VideoTipsDialogFragment$OnClickMakeSure;", "", "clickMakeSure", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.widget.VideoTipsDialogFragment$b */
    /* loaded from: classes2.dex */
    public interface AbstractC6604b {
        /* renamed from: a */
        void mo6206a();
    }

    /* renamed from: a */
    public View m6220a(int i) {
        if (this.f32947h == null) {
            this.f32947h = new HashMap();
        }
        View view = (View) this.f32947h.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f32947h.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: c */
    public float mo6178c() {
        return 0.5f;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: d */
    public int mo6177d() {
        return 17;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: f */
    protected int mo6175f() {
        return R.layout.dialog_fragment_video_tips;
    }

    /* renamed from: n */
    public void m6208n() {
        HashMap hashMap = this.f32947h;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.BaseDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        m6208n();
    }

    /* renamed from: a */
    public final void m6219a(@NotNull TextView textView) {
        Intrinsics.checkParameterIsNotNull(textView, "<set-?>");
        this.f32942a = textView;
    }

    @NotNull
    /* renamed from: e */
    public final TextView m6213e() {
        TextView textView = this.f32942a;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTips");
        }
        return textView;
    }

    /* renamed from: b */
    public final void m6216b(@NotNull TextView textView) {
        Intrinsics.checkParameterIsNotNull(textView, "<set-?>");
        this.f32943b = textView;
    }

    @NotNull
    /* renamed from: g */
    public final TextView m6212g() {
        TextView textView = this.f32943b;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvMakeSure");
        }
        return textView;
    }

    /* renamed from: a */
    public final void m6217a(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.f32944d = str;
    }

    @NotNull
    /* renamed from: h */
    public final String m6211h() {
        String str = this.f32944d;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tips");
        }
        return str;
    }

    /* renamed from: b */
    public final void m6214b(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.f32945e = str;
    }

    @NotNull
    /* renamed from: l */
    public final String m6210l() {
        String str = this.f32945e;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("makeSure");
        }
        return str;
    }

    /* renamed from: a */
    public final void m6218a(@NotNull AbstractC6604b bVar) {
        Intrinsics.checkParameterIsNotNull(bVar, "<set-?>");
        this.f32946f = bVar;
    }

    @NotNull
    /* renamed from: m */
    public final AbstractC6604b m6209m() {
        AbstractC6604b bVar = this.f32946f;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clickMakeSure");
        }
        return bVar;
    }

    /* compiled from: VideoTipsDialogFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006¨\u0006\b"}, m3940d2 = {"Lcom/niming/weipa/widget/VideoTipsDialogFragment$Companion;", "", "()V", "instance", "Lcom/niming/weipa/widget/VideoTipsDialogFragment;", "tips", "", "makeSure", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.widget.VideoTipsDialogFragment$a */
    /* loaded from: classes2.dex */
    public static final class C6603a {
        private C6603a() {
        }

        public /* synthetic */ C6603a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final VideoTipsDialogFragment m6207a(@NotNull String tips, @NotNull String makeSure) {
            Intrinsics.checkParameterIsNotNull(tips, "tips");
            Intrinsics.checkParameterIsNotNull(makeSure, "makeSure");
            Bundle bundle = new Bundle();
            bundle.putString("tips", tips);
            bundle.putString("makeSure", makeSure);
            VideoTipsDialogFragment videoTipsDialogFragment = new VideoTipsDialogFragment();
            videoTipsDialogFragment.setArguments(bundle);
            return videoTipsDialogFragment;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    public void mo6184a(@Nullable Bundle bundle) {
        super.mo6184a(bundle);
        String str = null;
        this.f32944d = String.valueOf(bundle != null ? bundle.getString("tips") : null);
        if (bundle != null) {
            str = bundle.getString("makeSure");
        }
        this.f32945e = String.valueOf(str);
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    protected void mo6183a(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        View findViewById = view.findViewById(R.id.tvTips);
        Intrinsics.checkExpressionValueIsNotNull(findViewById, "view.findViewById(R.id.tvTips)");
        this.f32942a = (TextView) findViewById;
        View findViewById2 = view.findViewById(R.id.tvMakeSure);
        Intrinsics.checkExpressionValueIsNotNull(findViewById2, "view.findViewById(R.id.tvMakeSure)");
        this.f32943b = (TextView) findViewById2;
        TextView textView = this.f32942a;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTips");
        }
        String str = this.f32944d;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tips");
        }
        textView.setText(str);
        TextView textView2 = this.f32943b;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvMakeSure");
        }
        String str2 = this.f32945e;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("makeSure");
        }
        textView2.setText(str2);
        TextView textView3 = this.f32943b;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvMakeSure");
        }
        textView3.setOnClickListener(new View$OnClickListenerC6605c());
    }

    /* compiled from: VideoTipsDialogFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.widget.VideoTipsDialogFragment$c */
    /* loaded from: classes2.dex */
    static final class View$OnClickListenerC6605c implements View.OnClickListener {
        View$OnClickListenerC6605c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            VideoTipsDialogFragment.this.m6209m().mo6206a();
            VideoTipsDialogFragment.this.dismissAllowingStateLoss();
        }
    }

    /* renamed from: b */
    public final void m6215b(@NotNull AbstractC6604b onClickMakeSure) {
        Intrinsics.checkParameterIsNotNull(onClickMakeSure, "onClickMakeSure");
        this.f32946f = onClickMakeSure;
    }
}
