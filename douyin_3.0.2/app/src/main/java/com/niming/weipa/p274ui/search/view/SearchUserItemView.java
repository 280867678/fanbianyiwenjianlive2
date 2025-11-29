package com.niming.weipa.p274ui.search.view;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alipay.sdk.util.C1496j;
import com.blankj.utilcode.util.ConvertUtils;
import com.lili.dwalulu.R;
import com.niming.framework.base.BaseAdapterView;
import com.niming.framework.basedb.ConfigUtil;
import com.niming.framework.net.Result;
import com.niming.framework.widget.TextDrawable;
import com.niming.weipa.model.UserInfo;
import com.niming.weipa.model.VideoInfo;
import com.niming.weipa.model.VideoUserData;
import com.niming.weipa.p268a.AbstractC4806a;
import com.niming.weipa.p270b.ImageLoaderUtils;
import com.niming.weipa.p272d.AbsHttpCallback;
import com.niming.weipa.p272d.HttpHelper;
import com.niming.weipa.p274ui.profile.FocusOnActivity;
import com.niming.weipa.p274ui.search.model.SearchUserModel;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchUserItemView.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\b\u0010\u001f\u001a\u00020 H\u0002J\u0018\u0010!\u001a\u00020\u001c2\u0006\u0010\"\u001a\u00020 2\u0006\u0010#\u001a\u00020 H\u0002J\u0018\u0010$\u001a\u00020\u001c2\u0006\u0010\"\u001a\u00020 2\u0006\u0010#\u001a\u00020 H\u0002J\b\u0010%\u001a\u00020\u001eH\u0014J\b\u0010&\u001a\u00020\u001cH\u0014J\u0010\u0010'\u001a\u00020\u001c2\u0006\u0010(\u001a\u00020)H\u0002J\b\u0010*\u001a\u00020\u001cH\u0014J\u0010\u0010+\u001a\u00020\u001c2\u0006\u0010,\u001a\u00020 H\u0002R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\u0013X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0015\"\u0004\b\u001a\u0010\u0017¨\u0006-"}, m3936d2 = {"Lcom/niming/weipa/ui/search/view/SearchUserItemView;", "Lcom/niming/framework/base/BaseAdapterView;", "Lcom/niming/weipa/ui/search/model/SearchUserModel;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "ivAvatar", "Landroid/widget/ImageView;", "getIvAvatar", "()Landroid/widget/ImageView;", "setIvAvatar", "(Landroid/widget/ImageView;)V", "llFocusContainer", "Landroid/widget/LinearLayout;", "getLlFocusContainer", "()Landroid/widget/LinearLayout;", "setLlFocusContainer", "(Landroid/widget/LinearLayout;)V", "tvNickname", "Landroid/widget/TextView;", "getTvNickname", "()Landroid/widget/TextView;", "setTvNickname", "(Landroid/widget/TextView;)V", "tvRelationship", "getTvRelationship", "setTvRelationship", "dealRelationship", "", "state", "", "getCurrentId", "", "getUserFollow", FocusOnActivity.f28185e, "current_uid", "getUserUnFollow", "getViewRes", "initView", "switchFollow", "isFollow", "", "update", "updateUI", "flag", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.search.view.SearchUserItemView */
/* loaded from: classes2.dex */
public final class SearchUserItemView extends BaseAdapterView<SearchUserModel> {
    @NotNull

    /* renamed from: a */
    public ImageView f28648a;
    @NotNull

    /* renamed from: b */
    public TextView f28649b;
    @NotNull

    /* renamed from: c */
    public TextView f28650c;
    @NotNull

    /* renamed from: d */
    public LinearLayout f28651d;

    /* renamed from: e */
    private HashMap f28652e;

    /* renamed from: a */
    public View m6897a(int i) {
        if (this.f28652e == null) {
            this.f28652e = new HashMap();
        }
        View view = (View) this.f28652e.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f28652e.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: a */
    public void m6898a() {
        HashMap hashMap = this.f28652e;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.layout_focus_on_item_view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchUserItemView(@NotNull Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }

    /* renamed from: a */
    public static final /* synthetic */ SearchUserModel m6896a(SearchUserItemView searchUserItemView) {
        return (SearchUserModel) searchUserItemView.data;
    }

    @NotNull
    public final ImageView getIvAvatar() {
        ImageView imageView = this.f28648a;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivAvatar");
        }
        return imageView;
    }

    public final void setIvAvatar(@NotNull ImageView imageView) {
        Intrinsics.checkParameterIsNotNull(imageView, "<set-?>");
        this.f28648a = imageView;
    }

    @NotNull
    public final TextView getTvNickname() {
        TextView textView = this.f28649b;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvNickname");
        }
        return textView;
    }

    public final void setTvNickname(@NotNull TextView textView) {
        Intrinsics.checkParameterIsNotNull(textView, "<set-?>");
        this.f28649b = textView;
    }

    @NotNull
    public final TextView getTvRelationship() {
        TextView textView = this.f28650c;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvRelationship");
        }
        return textView;
    }

    public final void setTvRelationship(@NotNull TextView textView) {
        Intrinsics.checkParameterIsNotNull(textView, "<set-?>");
        this.f28650c = textView;
    }

    @NotNull
    public final LinearLayout getLlFocusContainer() {
        LinearLayout linearLayout = this.f28651d;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llFocusContainer");
        }
        return linearLayout;
    }

    public final void setLlFocusContainer(@NotNull LinearLayout linearLayout) {
        Intrinsics.checkParameterIsNotNull(linearLayout, "<set-?>");
        this.f28651d = linearLayout;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        View findViewById = findViewById(R.id.ivAvatar);
        Intrinsics.checkExpressionValueIsNotNull(findViewById, "findViewById(R.id.ivAvatar)");
        this.f28648a = (ImageView) findViewById;
        View findViewById2 = findViewById(R.id.tvNickname);
        Intrinsics.checkExpressionValueIsNotNull(findViewById2, "findViewById(R.id.tvNickname)");
        this.f28649b = (TextView) findViewById2;
        View findViewById3 = findViewById(R.id.tvRelationship);
        Intrinsics.checkExpressionValueIsNotNull(findViewById3, "findViewById(R.id.tvRelationship)");
        this.f28650c = (TextView) findViewById3;
        View findViewById4 = findViewById(R.id.llFocusContainer);
        Intrinsics.checkExpressionValueIsNotNull(findViewById4, "findViewById(R.id.llFocusContainer)");
        this.f28651d = (LinearLayout) findViewById4;
        TextView textView = this.f28650c;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvRelationship");
        }
        textView.setOnClickListener(new View$OnClickListenerC5350c());
        LinearLayout linearLayout = this.f28651d;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llFocusContainer");
        }
        linearLayout.setOnClickListener(new View$OnClickListenerC5351d());
    }

    /* compiled from: SearchUserItemView.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3936d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m3935k = 3, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.search.view.SearchUserItemView$c */
    /* loaded from: classes2.dex */
    static final class View$OnClickListenerC5350c implements View.OnClickListener {
        View$OnClickListenerC5350c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            SearchUserModel data = SearchUserItemView.m6896a(SearchUserItemView.this);
            Intrinsics.checkExpressionValueIsNotNull(data, "data");
            SearchUserModel.RealationBean realationBean = data.get_realation();
            Intrinsics.checkExpressionValueIsNotNull(realationBean, "data._realation");
            int flag = realationBean.getFlag();
            if (flag != 4) {
                if (flag == 0 || flag == 2) {
                    SearchUserItemView.this.m6890a(false);
                } else if (flag == 1 || flag == 3) {
                    SearchUserItemView.this.m6890a(true);
                }
            }
        }
    }

    /* compiled from: SearchUserItemView.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3936d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m3935k = 3, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.search.view.SearchUserItemView$d */
    /* loaded from: classes2.dex */
    static final class View$OnClickListenerC5351d implements View.OnClickListener {
        View$OnClickListenerC5351d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            VideoInfo videoInfo = new VideoInfo();
            VideoUserData videoUserData = new VideoUserData();
            SearchUserModel data = SearchUserItemView.m6896a(SearchUserItemView.this);
            Intrinsics.checkExpressionValueIsNotNull(data, "data");
            videoUserData.setNikename(data.getNikename());
            SearchUserModel data2 = SearchUserItemView.m6896a(SearchUserItemView.this);
            Intrinsics.checkExpressionValueIsNotNull(data2, "data");
            videoUserData.setId(data2.getId());
            SearchUserModel data3 = SearchUserItemView.m6896a(SearchUserItemView.this);
            Intrinsics.checkExpressionValueIsNotNull(data3, "data");
            videoUserData.setCover_path(data3.getCover_path());
            videoInfo.setUser(videoUserData);
        }
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        String str;
        String desc;
        T data = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data, "data");
        if (TextUtils.isEmpty(((SearchUserModel) data).getCover_path())) {
            T data2 = this.data;
            Intrinsics.checkExpressionValueIsNotNull(data2, "data");
            if (TextUtils.isEmpty(((SearchUserModel) data2).getNikename())) {
                desc = "老湿";
            } else {
                T data3 = this.data;
                Intrinsics.checkExpressionValueIsNotNull(data3, "data");
                desc = ((SearchUserModel) data3).getNikename();
            }
            if (desc.length() > 2) {
                Intrinsics.checkExpressionValueIsNotNull(desc, "desc");
                if (desc != null) {
                    desc = desc.substring(0, 2);
                    Intrinsics.checkExpressionValueIsNotNull(desc, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                }
            }
            TextDrawable b = TextDrawable.m9335a().mo9307c().mo9311f(ConvertUtils.m26031c(14.0f)).mo9316b().mo9314c(Color.argb(255, 235, 214, 11)).mo9312e(ConvertUtils.m26054a(1.0f)).mo9313d().mo9308b(desc, Color.argb(255, 60, 60, 72));
            ImageView imageView = this.f28648a;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivAvatar");
            }
            if (imageView == null) {
                Intrinsics.throwNpe();
            }
            imageView.setImageDrawable(b);
        } else {
            Context context = this.context;
            String cover_path = ((SearchUserModel) this.data).getCover_path();
            ImageView imageView2 = this.f28648a;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivAvatar");
            }
            if (imageView2 == null) {
                Intrinsics.throwNpe();
            }
            T data4 = this.data;
            Intrinsics.checkExpressionValueIsNotNull(data4, "data");
            ImageLoaderUtils.m9155a(context, cover_path, imageView2, String.valueOf(((SearchUserModel) data4).getId()));
        }
        TextView textView = this.f28649b;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvNickname");
        }
        if (textView == null) {
            Intrinsics.throwNpe();
        }
        T data5 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data5, "data");
        if (TextUtils.isEmpty(((SearchUserModel) data5).getNikename())) {
            str = "老湿";
        } else {
            T data6 = this.data;
            Intrinsics.checkExpressionValueIsNotNull(data6, "data");
            str = ((SearchUserModel) data6).getNikename();
        }
        textView.setText(str);
        T data7 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data7, "data");
        SearchUserModel.RealationBean realationBean = ((SearchUserModel) data7).get_realation();
        Intrinsics.checkExpressionValueIsNotNull(realationBean, "data._realation");
        m6889b(realationBean.getFlag());
    }

    /* renamed from: b */
    private final void m6889b(int i) {
        switch (i) {
            case 0:
                TextView textView = this.f28650c;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvRelationship");
                }
                textView.setText("关注");
                TextView textView2 = this.f28650c;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvRelationship");
                }
                Context context = this.context;
                Intrinsics.checkExpressionValueIsNotNull(context, "context");
                textView2.setBackground(context.getResources().getDrawable(R.drawable.shape_origin_blue_radiu_3));
                return;
            case 1:
                TextView textView3 = this.f28650c;
                if (textView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvRelationship");
                }
                textView3.setText("取消关注");
                TextView textView4 = this.f28650c;
                if (textView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvRelationship");
                }
                Context context2 = this.context;
                Intrinsics.checkExpressionValueIsNotNull(context2, "context");
                textView4.setBackground(context2.getResources().getDrawable(R.drawable.shape_gray2_radiu_3));
                return;
            case 2:
                TextView textView5 = this.f28650c;
                if (textView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvRelationship");
                }
                textView5.setText("关注");
                TextView textView6 = this.f28650c;
                if (textView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvRelationship");
                }
                Context context3 = this.context;
                Intrinsics.checkExpressionValueIsNotNull(context3, "context");
                textView6.setBackground(context3.getResources().getDrawable(R.drawable.shape_origin_blue_radiu_3));
                return;
            case 3:
                TextView textView7 = this.f28650c;
                if (textView7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvRelationship");
                }
                textView7.setText("互相关注");
                TextView textView8 = this.f28650c;
                if (textView8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvRelationship");
                }
                Context context4 = this.context;
                Intrinsics.checkExpressionValueIsNotNull(context4, "context");
                textView8.setBackground(context4.getResources().getDrawable(R.drawable.shape_gray2_radiu_3));
                return;
            case 4:
                TextView textView9 = this.f28650c;
                if (textView9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvRelationship");
                }
                textView9.setText("自己");
                TextView textView10 = this.f28650c;
                if (textView10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvRelationship");
                }
                Context context5 = this.context;
                Intrinsics.checkExpressionValueIsNotNull(context5, "context");
                textView10.setBackground(context5.getResources().getDrawable(R.drawable.shape_gray2_radiu_3));
                return;
            default:
                return;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m6892a(String str) {
        T data = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data, "data");
        SearchUserModel.RealationBean realationBean = ((SearchUserModel) data).get_realation();
        Intrinsics.checkExpressionValueIsNotNull(realationBean, "data._realation");
        Integer valueOf = Integer.valueOf(str);
        Intrinsics.checkExpressionValueIsNotNull(valueOf, "Integer.valueOf(flag)");
        realationBean.setFlag(valueOf.intValue());
        this.adapter.notifyDataSetChanged();
    }

    private final String getCurrentId() {
        Object a = ConfigUtil.m9667a().m9665a(AbstractC4806a.f26848d, (Class<Object>) UserInfo.class);
        if (a == null) {
            Intrinsics.throwNpe();
        }
        return ((UserInfo) a).getId().toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m6890a(boolean z) {
        if (z) {
            T data = this.data;
            Intrinsics.checkExpressionValueIsNotNull(data, "data");
            m6888b(String.valueOf(((SearchUserModel) data).getId()), getCurrentId());
            return;
        }
        T data2 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data2, "data");
        m6891a(String.valueOf(((SearchUserModel) data2).getId()), getCurrentId());
    }

    /* compiled from: SearchUserItemView.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3936d2 = {"com/niming/weipa/ui/search/view/SearchUserItemView$getUserFollow$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1496j.f10018c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.search.view.SearchUserItemView$a */
    /* loaded from: classes2.dex */
    public static final class C5348a extends AbsHttpCallback {
        C5348a() {
        }

        @Override // com.niming.weipa.p272d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                String flag = result.getResultStr("flag");
                SearchUserItemView searchUserItemView = SearchUserItemView.this;
                Intrinsics.checkExpressionValueIsNotNull(flag, "flag");
                searchUserItemView.m6892a(flag);
            }
        }
    }

    /* renamed from: a */
    private final void m6891a(String str, String str2) {
        HttpHelper.m9008a().m8952d(str, str2, new C5348a());
    }

    /* compiled from: SearchUserItemView.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3936d2 = {"com/niming/weipa/ui/search/view/SearchUserItemView$getUserUnFollow$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1496j.f10018c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.search.view.SearchUserItemView$b */
    /* loaded from: classes2.dex */
    public static final class C5349b extends AbsHttpCallback {
        C5349b() {
        }

        @Override // com.niming.weipa.p272d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                String flag = result.getResultStr("flag");
                SearchUserItemView searchUserItemView = SearchUserItemView.this;
                Intrinsics.checkExpressionValueIsNotNull(flag, "flag");
                searchUserItemView.m6892a(flag);
            }
        }
    }

    /* renamed from: b */
    private final void m6888b(String str, String str2) {
        HttpHelper.m9008a().m8946e(str, str2, new C5349b());
    }
}
