package com.niming.weipa.ui.profile.widget;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.niming.weipa.R;
import com.niming.weipa.model.RecommendBinderModel;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.ui.focus_on.widget.d;
import com.niming.weipa.utils.NumericFormatUtils;
import com.niming.weipa.utils.b;
import com.niming.weipa.utils.i;
import com.niming.weipa.widget.DiamondLabelView;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;

/* compiled from: ShortVideoWaterFallItemView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0010\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u0002H\u0016J$\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u00022\u0006\u0010$\u001a\u00020\r2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00020\u0013R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R \u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00020\u0013X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R*\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u00190\u0013j\b\u0012\u0004\u0012\u00020\u0019`\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0015\"\u0004\b\u001c\u0010\u0017R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006%"}, d2 = {"Lcom/niming/weipa/ui/profile/widget/ShortVideoWaterFallItemView;", "Lcom/niming/weipa/ui/focus_on/widget/BaseViewHolderViewHolder;", "Lcom/niming/weipa/model/RecommendBinderModel;", "context", "Landroid/content/Context;", "view", "Landroid/view/View;", "(Landroid/content/Context;Landroid/view/View;)V", "getContext", "()Landroid/content/Context;", "setContext", "(Landroid/content/Context;)V", "currentPosition", "", "getCurrentPosition", "()I", "setCurrentPosition", "(I)V", "datas", "Ljava/util/ArrayList;", "getDatas", "()Ljava/util/ArrayList;", "setDatas", "(Ljava/util/ArrayList;)V", "videoInfo2List", "Lcom/niming/weipa/model/VideoInfo2;", "Lkotlin/collections/ArrayList;", "getVideoInfo2List", "setVideoInfo2List", "getView", "()Landroid/view/View;", "setView", "(Landroid/view/View;)V", "update", "", "d", "position", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class j extends d<RecommendBinderModel> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private ArrayList<VideoInfo2> f9038a = com.niming.weipa.utils.j.a(new VideoInfo2[0]);

    /* renamed from: b  reason: collision with root package name */
    private int f9039b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public ArrayList<RecommendBinderModel> f9040c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private Context f9041d;
    @NotNull
    private View e;

    /* compiled from: ShortVideoWaterFallItemView.kt */
    /* loaded from: classes2.dex */
    static final class a extends Lambda implements Function1<View, Unit> {
        final /* synthetic */ Ref.IntRef $modulNum;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Ref.IntRef intRef) {
            super(1);
            this.$modulNum = intRef;
        }

        public final void a(@NotNull View it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            this.$modulNum.element = 0;
            j.this.d().clear();
            for (RecommendBinderModel recommendBinderModel : j.this.c()) {
                if (recommendBinderModel.getVideoInfo2() != null) {
                    j.this.d().add(recommendBinderModel.getVideoInfo2());
                } else if (recommendBinderModel.getRecommendModel() != null) {
                    this.$modulNum.element++;
                }
            }
            b.a(b.f9284a, j.this.a(), (ArrayList) j.this.d(), j.this.b() - this.$modulNum.element, false, 8, (Object) null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            a(view);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(@NotNull Context context, @NotNull View view) {
        super(view);
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(view, "view");
        this.f9041d = context;
        this.e = view;
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = 0;
        i.a(this.itemView, 0L, new a(intRef), 1, null);
    }

    @NotNull
    public final Context a() {
        return this.f9041d;
    }

    public final void b(@NotNull ArrayList<VideoInfo2> arrayList) {
        Intrinsics.checkParameterIsNotNull(arrayList, "<set-?>");
        this.f9038a = arrayList;
    }

    @NotNull
    public final ArrayList<RecommendBinderModel> c() {
        ArrayList<RecommendBinderModel> arrayList = this.f9040c;
        if (arrayList == null) {
            Intrinsics.throwUninitializedPropertyAccessException("datas");
        }
        return arrayList;
    }

    @NotNull
    public final ArrayList<VideoInfo2> d() {
        return this.f9038a;
    }

    @NotNull
    public final View e() {
        return this.e;
    }

    public final void a(@NotNull Context context) {
        Intrinsics.checkParameterIsNotNull(context, "<set-?>");
        this.f9041d = context;
    }

    public final int b() {
        return this.f9039b;
    }

    public final void a(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "<set-?>");
        this.e = view;
    }

    public final void a(int i) {
        this.f9039b = i;
    }

    public final void a(@NotNull ArrayList<RecommendBinderModel> arrayList) {
        Intrinsics.checkParameterIsNotNull(arrayList, "<set-?>");
        this.f9040c = arrayList;
    }

    public final void a(@NotNull RecommendBinderModel d2, int i, @NotNull ArrayList<RecommendBinderModel> datas) {
        Intrinsics.checkParameterIsNotNull(d2, "d");
        Intrinsics.checkParameterIsNotNull(datas, "datas");
        this.f9039b = i;
        this.f9040c = datas;
        a(d2);
    }

    public void a(@NotNull RecommendBinderModel d2) {
        Intrinsics.checkParameterIsNotNull(d2, "d");
        VideoInfo2 data = d2.getVideoInfo2();
        View itemView = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView, "itemView");
        TextView textView = (TextView) itemView.findViewById(R.id.tvDuration);
        Intrinsics.checkExpressionValueIsNotNull(textView, "itemView.tvDuration");
        Intrinsics.checkExpressionValueIsNotNull(data, "data");
        textView.setText(com.shuyu.gsyvideoplayer.k.b.a(data.getDuration()));
        Context applicationContext = this.f9041d.getApplicationContext();
        String cover = data.getCover();
        View itemView2 = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView2, "itemView");
        com.niming.weipa.c.a.e(applicationContext, cover, (ImageView) itemView2.findViewById(R.id.iv_cover));
        View itemView3 = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView3, "itemView");
        TextView textView2 = (TextView) itemView3.findViewById(R.id.tv_like_num);
        Intrinsics.checkExpressionValueIsNotNull(textView2, "itemView.tv_like_num");
        StringBuilder sb = new StringBuilder();
        boolean z = false;
        sb.append(String.valueOf(data.getHot() < 0 ? 0 : data.getHot()));
        sb.append("");
        textView2.setText(NumericFormatUtils.a(sb.toString()));
        View itemView4 = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView4, "itemView");
        TextView textView3 = (TextView) itemView4.findViewById(R.id.tv_play_num);
        Intrinsics.checkExpressionValueIsNotNull(textView3, "itemView.tv_play_num");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(String.valueOf(data.getPlay() < 0 ? 0 : data.getPlay()));
        sb2.append("");
        textView3.setText(NumericFormatUtils.a(sb2.toString()));
        View itemView5 = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView5, "itemView");
        TextView textView4 = (TextView) itemView5.findViewById(R.id.tvVideoTitle);
        Intrinsics.checkExpressionValueIsNotNull(textView4, "itemView.tvVideoTitle");
        textView4.setText(data.getTitle());
        if (data.isHiddenAvatar()) {
            View itemView6 = this.itemView;
            Intrinsics.checkExpressionValueIsNotNull(itemView6, "itemView");
            ImageView imageView = (ImageView) itemView6.findViewById(R.id.ivAvatar);
            Intrinsics.checkExpressionValueIsNotNull(imageView, "itemView.ivAvatar");
            imageView.setVisibility(8);
        } else {
            Context applicationContext2 = this.f9041d.getApplicationContext();
            VideoInfo2.UserBean user = data.getUser();
            String avatar = user != null ? user.getAvatar() : null;
            View itemView7 = this.itemView;
            Intrinsics.checkExpressionValueIsNotNull(itemView7, "itemView");
            com.niming.weipa.c.a.a(applicationContext2, avatar, (ImageView) itemView7.findViewById(R.id.ivAvatar));
            View itemView8 = this.itemView;
            Intrinsics.checkExpressionValueIsNotNull(itemView8, "itemView");
            ImageView imageView2 = (ImageView) itemView8.findViewById(R.id.ivAvatar);
            Intrinsics.checkExpressionValueIsNotNull(imageView2, "itemView.ivAvatar");
            imageView2.setVisibility(0);
        }
        View itemView9 = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView9, "itemView");
        DiamondLabelView diamondLabelView = (DiamondLabelView) itemView9.findViewById(R.id.llDiamondContainer);
        int coins = data.getCoins();
        if (data.getIs_free() == 1) {
            z = true;
        }
        diamondLabelView.a(coins, z);
        if (data.getUser() != null) {
            VideoInfo2.UserBean user2 = data.getUser();
            Intrinsics.checkExpressionValueIsNotNull(user2, "data.user");
            if (user2.getNick() != null) {
                View itemView10 = this.itemView;
                Intrinsics.checkExpressionValueIsNotNull(itemView10, "itemView");
                TextView textView5 = (TextView) itemView10.findViewById(R.id.tvNickname);
                Intrinsics.checkExpressionValueIsNotNull(textView5, "itemView.tvNickname");
                VideoInfo2.UserBean user3 = data.getUser();
                Intrinsics.checkExpressionValueIsNotNull(user3, "data.user");
                textView5.setText(user3.getNick());
                return;
            }
        }
        View itemView11 = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView11, "itemView");
        TextView textView6 = (TextView) itemView11.findViewById(R.id.tvNickname);
        Intrinsics.checkExpressionValueIsNotNull(textView6, "itemView.tvNickname");
        textView6.setText("");
    }
}
