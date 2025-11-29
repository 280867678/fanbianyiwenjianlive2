package com.niming.weipa.p298ui.profile.widget;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.niming.weipa.C5205R;
import com.niming.weipa.model.RecommendBinderModel;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p294b.ImageLoaderUtils;
import com.niming.weipa.p298ui.focus_on.widget.BaseViewHolderViewHolder;
import com.niming.weipa.utils.ActivityJumpUtil;
import com.niming.weipa.utils.C6545i;
import com.niming.weipa.utils.CommonExt;
import com.niming.weipa.utils.NumericFormatUtils;
import com.niming.weipa.widget.DiamondLabelView;
import com.shuyu.gsyvideoplayer.p325f.CommonUtil;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;

/* compiled from: ShortVideoWaterFallItemView.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0010\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u0002H\u0016J$\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u00022\u0006\u0010$\u001a\u00020\r2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00020\u0013R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R \u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00020\u0013X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R*\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u00190\u0013j\b\u0012\u0004\u0012\u00020\u0019`\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0015\"\u0004\b\u001c\u0010\u0017R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006%"}, m3940d2 = {"Lcom/niming/weipa/ui/profile/widget/ShortVideoWaterFallItemView;", "Lcom/niming/weipa/ui/focus_on/widget/BaseViewHolderViewHolder;", "Lcom/niming/weipa/model/RecommendBinderModel;", "context", "Landroid/content/Context;", "view", "Landroid/view/View;", "(Landroid/content/Context;Landroid/view/View;)V", "getContext", "()Landroid/content/Context;", "setContext", "(Landroid/content/Context;)V", "currentPosition", "", "getCurrentPosition", "()I", "setCurrentPosition", "(I)V", "datas", "Ljava/util/ArrayList;", "getDatas", "()Ljava/util/ArrayList;", "setDatas", "(Ljava/util/ArrayList;)V", "videoInfo2List", "Lcom/niming/weipa/model/VideoInfo2;", "Lkotlin/collections/ArrayList;", "getVideoInfo2List", "setVideoInfo2List", "getView", "()Landroid/view/View;", "setView", "(Landroid/view/View;)V", "update", "", "d", "position", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.profile.widget.j  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class ShortVideoWaterFallItemView extends BaseViewHolderViewHolder<RecommendBinderModel> {
    @NotNull

    /* renamed from: a */
    public ArrayList<RecommendBinderModel> f31631a;
    @NotNull

    /* renamed from: b */
    private ArrayList<VideoInfo2> f31632b = CommonExt.m6539a(new VideoInfo2[0]);

    /* renamed from: c */
    private int f31633c;
    @NotNull

    /* renamed from: d */
    private Context f31634d;
    @NotNull

    /* renamed from: e */
    private View f31635e;

    /* compiled from: ShortVideoWaterFallItemView.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.widget.j$1 */
    /* loaded from: classes2.dex */
    static final class C61601 extends Lambda implements Function1<View, Unit> {
        final /* synthetic */ Ref.IntRef $modulNum;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C61601(Ref.IntRef intRef) {
            super(1);
            this.$modulNum = intRef;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(View view) {
            m7851a(view);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m7851a(@NotNull View it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            this.$modulNum.element = 0;
            ShortVideoWaterFallItemView.this.m7864a().clear();
            for (RecommendBinderModel recommendBinderModel : ShortVideoWaterFallItemView.this.m7854c()) {
                if (recommendBinderModel.getVideoInfo2() != null) {
                    ShortVideoWaterFallItemView.this.m7864a().add(recommendBinderModel.getVideoInfo2());
                } else if (recommendBinderModel.getRecommendModel() != null) {
                    this.$modulNum.element++;
                }
            }
            ActivityJumpUtil.m6605a(ActivityJumpUtil.f32629a, ShortVideoWaterFallItemView.this.m7853d(), ShortVideoWaterFallItemView.this.m7864a(), ShortVideoWaterFallItemView.this.m7856b() - this.$modulNum.element, false, 8, null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShortVideoWaterFallItemView(@NotNull Context context, @NotNull View view) {
        super(view);
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(view, "view");
        this.f31634d = context;
        this.f31635e = view;
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = 0;
        C6545i.m6557a(this.itemView, 0L, new C61601(intRef), 1, null);
    }

    /* renamed from: a */
    public final void m7862a(@NotNull Context context) {
        Intrinsics.checkParameterIsNotNull(context, "<set-?>");
        this.f31634d = context;
    }

    /* renamed from: a */
    public final void m7861a(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "<set-?>");
        this.f31635e = view;
    }

    @NotNull
    /* renamed from: d */
    public final Context m7853d() {
        return this.f31634d;
    }

    @NotNull
    /* renamed from: e */
    public final View m7852e() {
        return this.f31635e;
    }

    @NotNull
    /* renamed from: a */
    public final ArrayList<VideoInfo2> m7864a() {
        return this.f31632b;
    }

    /* renamed from: a */
    public final void m7857a(@NotNull ArrayList<VideoInfo2> arrayList) {
        Intrinsics.checkParameterIsNotNull(arrayList, "<set-?>");
        this.f31632b = arrayList;
    }

    /* renamed from: a */
    public final void m7863a(int i) {
        this.f31633c = i;
    }

    /* renamed from: b */
    public final int m7856b() {
        return this.f31633c;
    }

    /* renamed from: b */
    public final void m7855b(@NotNull ArrayList<RecommendBinderModel> arrayList) {
        Intrinsics.checkParameterIsNotNull(arrayList, "<set-?>");
        this.f31631a = arrayList;
    }

    @NotNull
    /* renamed from: c */
    public final ArrayList<RecommendBinderModel> m7854c() {
        ArrayList<RecommendBinderModel> arrayList = this.f31631a;
        if (arrayList == null) {
            Intrinsics.throwUninitializedPropertyAccessException("datas");
        }
        return arrayList;
    }

    /* renamed from: a */
    public final void m7859a(@NotNull RecommendBinderModel d, int i, @NotNull ArrayList<RecommendBinderModel> datas) {
        Intrinsics.checkParameterIsNotNull(d, "d");
        Intrinsics.checkParameterIsNotNull(datas, "datas");
        this.f31633c = i;
        this.f31631a = datas;
        mo7858a(d);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo7858a(@NotNull RecommendBinderModel d) {
        Intrinsics.checkParameterIsNotNull(d, "d");
        VideoInfo2 data = d.getVideoInfo2();
        View itemView = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView, "itemView");
        TextView textView = (TextView) itemView.findViewById(C5205R.C5207id.tvDuration);
        Intrinsics.checkExpressionValueIsNotNull(textView, "itemView.tvDuration");
        Intrinsics.checkExpressionValueIsNotNull(data, "data");
        textView.setText(CommonUtil.m5519a(data.getDuration()));
        Context applicationContext = this.f31634d.getApplicationContext();
        String cover = data.getCover();
        View itemView2 = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView2, "itemView");
        ImageLoaderUtils.m11497g(applicationContext, cover, (ImageView) itemView2.findViewById(C5205R.C5207id.iv_cover));
        View itemView3 = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView3, "itemView");
        TextView textView2 = (TextView) itemView3.findViewById(C5205R.C5207id.tv_like_num);
        Intrinsics.checkExpressionValueIsNotNull(textView2, "itemView.tv_like_num");
        StringBuilder sb = new StringBuilder();
        boolean z = false;
        sb.append(String.valueOf(data.getHot() < 0 ? 0 : data.getHot()));
        sb.append("");
        textView2.setText(NumericFormatUtils.m6673a(sb.toString()));
        View itemView4 = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView4, "itemView");
        TextView textView3 = (TextView) itemView4.findViewById(C5205R.C5207id.tv_play_num);
        Intrinsics.checkExpressionValueIsNotNull(textView3, "itemView.tv_play_num");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(String.valueOf(data.getPlay() < 0 ? 0 : data.getPlay()));
        sb2.append("");
        textView3.setText(NumericFormatUtils.m6673a(sb2.toString()));
        View itemView5 = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView5, "itemView");
        TextView textView4 = (TextView) itemView5.findViewById(C5205R.C5207id.tvVideoTitle);
        Intrinsics.checkExpressionValueIsNotNull(textView4, "itemView.tvVideoTitle");
        textView4.setText(data.getTitle());
        if (data.isHiddenAvatar()) {
            View itemView6 = this.itemView;
            Intrinsics.checkExpressionValueIsNotNull(itemView6, "itemView");
            ImageView imageView = (ImageView) itemView6.findViewById(C5205R.C5207id.ivAvatar);
            Intrinsics.checkExpressionValueIsNotNull(imageView, "itemView.ivAvatar");
            imageView.setVisibility(8);
        } else {
            Context applicationContext2 = this.f31634d.getApplicationContext();
            VideoInfo2.UserBean user = data.getUser();
            String avatar = user != null ? user.getAvatar() : null;
            View itemView7 = this.itemView;
            Intrinsics.checkExpressionValueIsNotNull(itemView7, "itemView");
            ImageLoaderUtils.m11498f(applicationContext2, avatar, (ImageView) itemView7.findViewById(C5205R.C5207id.ivAvatar));
            View itemView8 = this.itemView;
            Intrinsics.checkExpressionValueIsNotNull(itemView8, "itemView");
            ImageView imageView2 = (ImageView) itemView8.findViewById(C5205R.C5207id.ivAvatar);
            Intrinsics.checkExpressionValueIsNotNull(imageView2, "itemView.ivAvatar");
            imageView2.setVisibility(0);
        }
        View itemView9 = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView9, "itemView");
        DiamondLabelView diamondLabelView = (DiamondLabelView) itemView9.findViewById(C5205R.C5207id.llDiamondContainer);
        int coins = data.getCoins();
        if (data.getIs_free() == 1) {
            z = true;
        }
        diamondLabelView.m6321a(coins, z);
        if (data.getUser() != null) {
            VideoInfo2.UserBean user2 = data.getUser();
            Intrinsics.checkExpressionValueIsNotNull(user2, "data.user");
            if (user2.getNick() != null) {
                View itemView10 = this.itemView;
                Intrinsics.checkExpressionValueIsNotNull(itemView10, "itemView");
                TextView textView5 = (TextView) itemView10.findViewById(C5205R.C5207id.tvNickname);
                Intrinsics.checkExpressionValueIsNotNull(textView5, "itemView.tvNickname");
                VideoInfo2.UserBean user3 = data.getUser();
                Intrinsics.checkExpressionValueIsNotNull(user3, "data.user");
                textView5.setText(user3.getNick());
                return;
            }
        }
        View itemView11 = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView11, "itemView");
        TextView textView6 = (TextView) itemView11.findViewById(C5205R.C5207id.tvNickname);
        Intrinsics.checkExpressionValueIsNotNull(textView6, "itemView.tvNickname");
        textView6.setText("");
    }
}
