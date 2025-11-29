package com.niming.weipa.ui.focus_on.widget;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.z0;
import com.bumptech.glide.load.engine.j;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.lxj.xpopup.b;
import com.lxj.xpopup.core.ImageViewerPopupView;
import com.lxj.xpopup.d.k;
import com.niming.baseadapter.a;
import com.niming.framework.base.BaseView;
import com.niming.weipa.R;
import com.niming.weipa.model.FloorFeelModel;
import com.niming.weipa.ui.focus_on.activity.LouFengDetailActivity2;
import com.niming.weipa.ui.focus_on.adapter.e0;
import com.niming.weipa.widget.MarqueeTextView;
import com.niming.weipa.widget.f;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: YuePaoTiYanItemView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\u0012\u001a\u00020\u0013H\u0014J\b\u0010\u0014\u001a\u00020\u0015H\u0002J\b\u0010\u0016\u001a\u00020\u0015H\u0014J\u001e\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u001aJ\b\u0010\u001b\u001a\u00020\u0015H\u0014R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/niming/weipa/ui/focus_on/widget/YuePaoTiYanItemView;", "Lcom/niming/framework/base/BaseView;", "Lcom/niming/weipa/model/FloorFeelModel;", "context", "Landroid/content/Context;", "showUserInfo", "", "(Landroid/content/Context;Z)V", "adapter", "Lcom/niming/weipa/ui/focus_on/adapter/YuePaoImageAdapter;", "getAdapter", "()Lcom/niming/weipa/ui/focus_on/adapter/YuePaoImageAdapter;", "setAdapter", "(Lcom/niming/weipa/ui/focus_on/adapter/YuePaoImageAdapter;)V", "getShowUserInfo", "()Z", "setShowUserInfo", "(Z)V", "getViewRes", "", "initRecyclerView", "", "initView", "itemClick", "position", "imageView", "Landroid/widget/ImageView;", "update", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class YuePaoTiYanItemView extends BaseView<FloorFeelModel> {
    @Nullable
    private e0 o0;
    private boolean p0;
    private HashMap q0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: YuePaoTiYanItemView.kt */
    /* loaded from: classes2.dex */
    public static final class a implements a.b {
        a() {
        }

        @Override // com.niming.baseadapter.a.b
        public final void a(int i, int i2, int i3) {
            com.niming.framework.b.b b2 = com.niming.framework.b.b.b();
            Intrinsics.checkExpressionValueIsNotNull(b2, "ClickUtils.getInstance()");
            if (!b2.a()) {
                ImageView findViewById = (ImageView) ((RecyclerView) YuePaoTiYanItemView.this.a(R.id.recyclerView)).getChildAt(i).findViewById(com.wechat.zeroone_twenty_five_0125.R.id.ivImage);
                YuePaoTiYanItemView yuePaoTiYanItemView = YuePaoTiYanItemView.this;
                Context context = ((BaseView) yuePaoTiYanItemView).context;
                Intrinsics.checkExpressionValueIsNotNull(context, "context");
                Intrinsics.checkExpressionValueIsNotNull(findViewById, "findViewById");
                yuePaoTiYanItemView.a(context, i, findViewById);
            }
        }
    }

    /* compiled from: YuePaoTiYanItemView.kt */
    /* loaded from: classes2.dex */
    static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            LouFengDetailActivity2.a aVar = LouFengDetailActivity2.y0;
            Context context = ((BaseView) YuePaoTiYanItemView.this).context;
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            FloorFeelModel data = YuePaoTiYanItemView.b(YuePaoTiYanItemView.this);
            Intrinsics.checkExpressionValueIsNotNull(data, "data");
            String user_code = data.getUser_code();
            Intrinsics.checkExpressionValueIsNotNull(user_code, "data.user_code");
            aVar.a(context, user_code);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: YuePaoTiYanItemView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\n¢\u0006\u0002\b\t"}, d2 = {"<anonymous>", "", "curentPosition", "", FirebaseAnalytics.b.Y, "uri", "", "imageView", "Landroid/widget/ImageView;", "loadImage"}, k = 3, mv = {1, 1, 15})
    /* loaded from: classes2.dex */
    public static final class c implements k {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef f8690a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Context f8691b;

        /* compiled from: YuePaoTiYanItemView.kt */
        /* loaded from: classes2.dex */
        public static final class a implements cc.shinichi.library.a.e.a.a {
            a() {
            }

            @Override // cc.shinichi.library.a.e.a.a
            public void a(@Nullable String str, boolean z, int i, long j, long j2) {
                ((ImageViewerPopupView) c.this.f8690a.element).h(false);
            }
        }

        c(Ref.ObjectRef objectRef, Context context) {
            this.f8690a = objectRef;
            this.f8691b = context;
        }

        @Override // com.lxj.xpopup.d.k
        public final void a(int i, int i2, @NotNull Object uri, @NotNull ImageView imageView) {
            Intrinsics.checkParameterIsNotNull(uri, "uri");
            Intrinsics.checkParameterIsNotNull(imageView, "imageView");
            cc.shinichi.library.a.e.a.b.a(uri.toString(), new a());
            com.niming.framework.image.a.c(this.f8691b).a(uri.toString()).e((int) com.wechat.zeroone_twenty_five_0125.R.drawable.icon_img_placeholder).a(j.f3828a).h().a(imageView);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public YuePaoTiYanItemView(@NotNull Context context, boolean z) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.p0 = z;
    }

    public static final /* synthetic */ FloorFeelModel b(YuePaoTiYanItemView yuePaoTiYanItemView) {
        return (FloorFeelModel) yuePaoTiYanItemView.data;
    }

    public View a(int i) {
        if (this.q0 == null) {
            this.q0 = new HashMap();
        }
        View view = (View) this.q0.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.q0.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public void a() {
        HashMap hashMap = this.q0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Nullable
    public final e0 getAdapter() {
        return this.o0;
    }

    public final boolean getShowUserInfo() {
        return this.p0;
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return com.wechat.zeroone_twenty_five_0125.R.layout.item_view_yue_pao_tiyan;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        b();
        a(R.id.viewContainer).setOnClickListener(new b());
    }

    public final void setAdapter(@Nullable e0 e0Var) {
        this.o0 = e0Var;
    }

    public final void setShowUserInfo(boolean z) {
        this.p0 = z;
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        Context context = this.context;
        T data = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data, "data");
        FloorFeelModel.UserInfoBean user_info = ((FloorFeelModel) data).getUser_info();
        Intrinsics.checkExpressionValueIsNotNull(user_info, "data.user_info");
        com.niming.weipa.c.a.a(context, user_info.getAvatar(), (ImageView) a(R.id.ivUserHeader));
        TextView tvTitle = (TextView) a(R.id.tvTitle);
        Intrinsics.checkExpressionValueIsNotNull(tvTitle, "tvTitle");
        T data2 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data2, "data");
        FloorFeelModel.UserInfoBean user_info2 = ((FloorFeelModel) data2).getUser_info();
        Intrinsics.checkExpressionValueIsNotNull(user_info2, "data.user_info");
        tvTitle.setText(user_info2.getNick());
        TextView tvTime = (TextView) a(R.id.tvTime);
        Intrinsics.checkExpressionValueIsNotNull(tvTime, "tvTime");
        T data3 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data3, "data");
        tvTime.setText(((FloorFeelModel) data3).getTime_string());
        T data4 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data4, "data");
        FloorFeelModel.UserInfoBean user_info3 = ((FloorFeelModel) data4).getUser_info();
        Intrinsics.checkExpressionValueIsNotNull(user_info3, "data.user_info");
        boolean z = false;
        if (user_info3.getRank_type() == 0) {
            ImageView ivVipLevel = (ImageView) a(R.id.ivVipLevel);
            Intrinsics.checkExpressionValueIsNotNull(ivVipLevel, "ivVipLevel");
            ivVipLevel.setVisibility(4);
        } else {
            T data5 = this.data;
            Intrinsics.checkExpressionValueIsNotNull(data5, "data");
            FloorFeelModel.UserInfoBean user_info4 = ((FloorFeelModel) data5).getUser_info();
            Intrinsics.checkExpressionValueIsNotNull(user_info4, "data.user_info");
            int a2 = com.niming.weipa.utils.k.a(user_info4.getRank_type());
            ImageView ivVipLevel2 = (ImageView) a(R.id.ivVipLevel);
            Intrinsics.checkExpressionValueIsNotNull(ivVipLevel2, "ivVipLevel");
            ivVipLevel2.setVisibility(0);
            ((ImageView) a(R.id.ivVipLevel)).setImageResource(a2);
        }
        TextView tvContent = (TextView) a(R.id.tvContent);
        Intrinsics.checkExpressionValueIsNotNull(tvContent, "tvContent");
        T data6 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data6, "data");
        tvContent.setText(((FloorFeelModel) data6).getComment_msg());
        if (this.p0) {
            View viewContainer = a(R.id.viewContainer);
            Intrinsics.checkExpressionValueIsNotNull(viewContainer, "viewContainer");
            viewContainer.setVisibility(0);
            ImageView ivFloorHeart = (ImageView) a(R.id.ivFloorHeart);
            Intrinsics.checkExpressionValueIsNotNull(ivFloorHeart, "ivFloorHeart");
            ivFloorHeart.setVisibility(0);
            TextView tvFloorContentText = (TextView) a(R.id.tvFloorContentText);
            Intrinsics.checkExpressionValueIsNotNull(tvFloorContentText, "tvFloorContentText");
            tvFloorContentText.setVisibility(0);
            MarqueeTextView tvFloorPrice = (MarqueeTextView) a(R.id.tvFloorPrice);
            Intrinsics.checkExpressionValueIsNotNull(tvFloorPrice, "tvFloorPrice");
            tvFloorPrice.setVisibility(0);
            TextView tvAddress = (TextView) a(R.id.tvAddress);
            Intrinsics.checkExpressionValueIsNotNull(tvAddress, "tvAddress");
            tvAddress.setVisibility(0);
        } else {
            View viewContainer2 = a(R.id.viewContainer);
            Intrinsics.checkExpressionValueIsNotNull(viewContainer2, "viewContainer");
            viewContainer2.setVisibility(8);
            ImageView ivFloorHeart2 = (ImageView) a(R.id.ivFloorHeart);
            Intrinsics.checkExpressionValueIsNotNull(ivFloorHeart2, "ivFloorHeart");
            ivFloorHeart2.setVisibility(8);
            TextView tvFloorContentText2 = (TextView) a(R.id.tvFloorContentText);
            Intrinsics.checkExpressionValueIsNotNull(tvFloorContentText2, "tvFloorContentText");
            tvFloorContentText2.setVisibility(8);
            MarqueeTextView tvFloorPrice2 = (MarqueeTextView) a(R.id.tvFloorPrice);
            Intrinsics.checkExpressionValueIsNotNull(tvFloorPrice2, "tvFloorPrice");
            tvFloorPrice2.setVisibility(8);
            TextView tvAddress2 = (TextView) a(R.id.tvAddress);
            Intrinsics.checkExpressionValueIsNotNull(tvAddress2, "tvAddress");
            tvAddress2.setVisibility(8);
        }
        Context context2 = this.context;
        T data7 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data7, "data");
        FloorFeelModel.FloorInfoBean floor_info = ((FloorFeelModel) data7).getFloor_info();
        Intrinsics.checkExpressionValueIsNotNull(floor_info, "data.floor_info");
        com.niming.weipa.c.a.e(context2, floor_info.getCover(), (ImageView) a(R.id.ivFloorHeart));
        TextView tvFloorContentText3 = (TextView) a(R.id.tvFloorContentText);
        Intrinsics.checkExpressionValueIsNotNull(tvFloorContentText3, "tvFloorContentText");
        T data8 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data8, "data");
        FloorFeelModel.FloorInfoBean floor_info2 = ((FloorFeelModel) data8).getFloor_info();
        Intrinsics.checkExpressionValueIsNotNull(floor_info2, "data.floor_info");
        tvFloorContentText3.setText(floor_info2.getTitle());
        T data9 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data9, "data");
        FloorFeelModel.FloorInfoBean floor_info3 = ((FloorFeelModel) data9).getFloor_info();
        Intrinsics.checkExpressionValueIsNotNull(floor_info3, "data.floor_info");
        if (floor_info3.getServing_money().size() == 0) {
            MarqueeTextView tvFloorPrice3 = (MarqueeTextView) a(R.id.tvFloorPrice);
            Intrinsics.checkExpressionValueIsNotNull(tvFloorPrice3, "tvFloorPrice");
            tvFloorPrice3.setText("面谈");
        } else {
            MarqueeTextView tvFloorPrice4 = (MarqueeTextView) a(R.id.tvFloorPrice);
            Intrinsics.checkExpressionValueIsNotNull(tvFloorPrice4, "tvFloorPrice");
            T data10 = this.data;
            Intrinsics.checkExpressionValueIsNotNull(data10, "data");
            FloorFeelModel.FloorInfoBean floor_info4 = ((FloorFeelModel) data10).getFloor_info();
            Intrinsics.checkExpressionValueIsNotNull(floor_info4, "data.floor_info");
            List<String> serving_money = floor_info4.getServing_money();
            Intrinsics.checkExpressionValueIsNotNull(serving_money, "data.floor_info.serving_money");
            Iterator<T> it = serving_money.iterator();
            if (it.hasNext()) {
                Object next = it.next();
                while (it.hasNext()) {
                    next = ((String) next) + ((String) it.next());
                }
                tvFloorPrice4.setText((CharSequence) next);
            } else {
                throw new UnsupportedOperationException("Empty collection can't be reduced.");
            }
        }
        T data11 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data11, "data");
        FloorFeelModel.FloorInfoBean floor_info5 = ((FloorFeelModel) data11).getFloor_info();
        Intrinsics.checkExpressionValueIsNotNull(floor_info5, "data.floor_info");
        String province = floor_info5.getProvince();
        Intrinsics.checkExpressionValueIsNotNull(province, "data.floor_info.province");
        if (province.length() == 0) {
            z = true;
        }
        if (z) {
            TextView tvAddress3 = (TextView) a(R.id.tvAddress);
            Intrinsics.checkExpressionValueIsNotNull(tvAddress3, "tvAddress");
            T data12 = this.data;
            Intrinsics.checkExpressionValueIsNotNull(data12, "data");
            FloorFeelModel.FloorInfoBean floor_info6 = ((FloorFeelModel) data12).getFloor_info();
            Intrinsics.checkExpressionValueIsNotNull(floor_info6, "data.floor_info");
            tvAddress3.setText(floor_info6.getCity());
        } else {
            TextView tvAddress4 = (TextView) a(R.id.tvAddress);
            Intrinsics.checkExpressionValueIsNotNull(tvAddress4, "tvAddress");
            StringBuilder sb = new StringBuilder();
            T data13 = this.data;
            Intrinsics.checkExpressionValueIsNotNull(data13, "data");
            FloorFeelModel.FloorInfoBean floor_info7 = ((FloorFeelModel) data13).getFloor_info();
            Intrinsics.checkExpressionValueIsNotNull(floor_info7, "data.floor_info");
            sb.append(floor_info7.getProvince());
            sb.append(".");
            T data14 = this.data;
            Intrinsics.checkExpressionValueIsNotNull(data14, "data");
            FloorFeelModel.FloorInfoBean floor_info8 = ((FloorFeelModel) data14).getFloor_info();
            Intrinsics.checkExpressionValueIsNotNull(floor_info8, "data.floor_info");
            sb.append(floor_info8.getCity());
            tvAddress4.setText(sb.toString());
        }
        e0 e0Var = this.o0;
        if (e0Var != null) {
            T data15 = this.data;
            Intrinsics.checkExpressionValueIsNotNull(data15, "data");
            e0Var.replaceAll(((FloorFeelModel) data15).getComment_image());
        }
    }

    public /* synthetic */ YuePaoTiYanItemView(Context context, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? true : z);
    }

    private final void b() {
        Context context = this.context;
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        this.o0 = new e0(context);
        RecyclerView recyclerView = (RecyclerView) a(R.id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "recyclerView");
        recyclerView.setLayoutManager(new GridLayoutManager(this.context, 3));
        RecyclerView recyclerView2 = (RecyclerView) a(R.id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView2, "recyclerView");
        recyclerView2.setAdapter(this.o0);
        f fVar = new f(z0.a(6.5f));
        fVar.b(false);
        fVar.d(false);
        ((RecyclerView) a(R.id.recyclerView)).addItemDecoration(fVar);
        e0 e0Var = this.o0;
        if (e0Var != null) {
            e0Var.setOnItemClickListener(new a());
        }
    }

    /* JADX WARN: Type inference failed for: r6v1, types: [T, com.lxj.xpopup.core.ImageViewerPopupView] */
    public final void a(@NotNull Context context, int i, @NotNull ImageView imageView) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(imageView, "imageView");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        b.a aVar = new b.a(context);
        T data = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data, "data");
        objectRef.element = aVar.a(imageView, i, ((FloorFeelModel) data).getComment_image());
        ((ImageViewerPopupView) objectRef.element).a(new c(objectRef, context));
        ((ImageViewerPopupView) objectRef.element).r();
    }
}
