package com.niming.weipa.p298ui.focus_on.widget;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import cc.shinichi.library.p070a.p072b.p073a.OnProgressListener;
import cc.shinichi.library.p070a.p072b.p073a.ProgressManager;
import com.blankj.utilcode.util.SizeUtils;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.core.ImageViewerPopupView;
import com.lxj.xpopup.p276b.XPopupImageLoader;
import com.lzy.okgo.model.Progress;
import com.niming.baseadapter.BaseAdapter;
import com.niming.framework.base.BaseView;
import com.niming.framework.image.GlideApp;
import com.niming.framework.p291a.C5132b;
import com.niming.weipa.C5205R;
import com.niming.weipa.model.FloorFeelModel;
import com.niming.weipa.p294b.ImageLoaderUtils;
import com.niming.weipa.p298ui.focus_on.activity.LouFengDetailActivity2;
import com.niming.weipa.p298ui.focus_on.adapter.YuePaoImageAdapter;
import com.niming.weipa.utils.CommonUtils;
import com.niming.weipa.widget.MarqueeTextView;
import com.niming.weipa.widget.SpaceViewItemLine;
import com.wechat.gogogo_0423.R;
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
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\u0012\u001a\u00020\u0013H\u0014J\b\u0010\u0014\u001a\u00020\u0015H\u0002J\b\u0010\u0016\u001a\u00020\u0015H\u0014J\u001e\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u001aJ\b\u0010\u001b\u001a\u00020\u0015H\u0014R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/widget/YuePaoTiYanItemView;", "Lcom/niming/framework/base/BaseView;", "Lcom/niming/weipa/model/FloorFeelModel;", "context", "Landroid/content/Context;", "showUserInfo", "", "(Landroid/content/Context;Z)V", "adapter", "Lcom/niming/weipa/ui/focus_on/adapter/YuePaoImageAdapter;", "getAdapter", "()Lcom/niming/weipa/ui/focus_on/adapter/YuePaoImageAdapter;", "setAdapter", "(Lcom/niming/weipa/ui/focus_on/adapter/YuePaoImageAdapter;)V", "getShowUserInfo", "()Z", "setShowUserInfo", "(Z)V", "getViewRes", "", "initRecyclerView", "", "initView", "itemClick", "position", "imageView", "Landroid/widget/ImageView;", "update", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.widget.YuePaoTiYanItemView */
/* loaded from: classes2.dex */
public final class YuePaoTiYanItemView extends BaseView<FloorFeelModel> {
    @Nullable

    /* renamed from: a */
    private YuePaoImageAdapter f30427a;

    /* renamed from: b */
    private boolean f30428b;

    /* renamed from: c */
    private HashMap f30429c;

    /* renamed from: a */
    public View m9498a(int i) {
        if (this.f30429c == null) {
            this.f30429c = new HashMap();
        }
        View view = (View) this.f30429c.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f30429c.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: a */
    public void m9499a() {
        HashMap hashMap = this.f30429c;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.item_view_yue_pao_tiyan;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public YuePaoTiYanItemView(@NotNull Context context, boolean z) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.f30428b = z;
    }

    public /* synthetic */ YuePaoTiYanItemView(Context context, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? true : z);
    }

    /* renamed from: b */
    public static final /* synthetic */ FloorFeelModel m9492b(YuePaoTiYanItemView yuePaoTiYanItemView) {
        return (FloorFeelModel) yuePaoTiYanItemView.data;
    }

    public final boolean getShowUserInfo() {
        return this.f30428b;
    }

    public final void setShowUserInfo(boolean z) {
        this.f30428b = z;
    }

    @Nullable
    public final YuePaoImageAdapter getAdapter() {
        return this.f30427a;
    }

    public final void setAdapter(@Nullable YuePaoImageAdapter aeVar) {
        this.f30427a = aeVar;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        m9493b();
        m9498a(C5205R.C5207id.viewContainer).setOnClickListener(new View$OnClickListenerC5731b());
    }

    /* compiled from: YuePaoTiYanItemView.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.YuePaoTiYanItemView$b */
    /* loaded from: classes2.dex */
    static final class View$OnClickListenerC5731b implements View.OnClickListener {
        View$OnClickListenerC5731b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            LouFengDetailActivity2.C5527a aVar = LouFengDetailActivity2.f29968a;
            Context context = YuePaoTiYanItemView.this.context;
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            FloorFeelModel data = YuePaoTiYanItemView.m9492b(YuePaoTiYanItemView.this);
            Intrinsics.checkExpressionValueIsNotNull(data, "data");
            String user_code = data.getUser_code();
            Intrinsics.checkExpressionValueIsNotNull(user_code, "data.user_code");
            aVar.m10290a(context, user_code);
        }
    }

    /* renamed from: b */
    private final void m9493b() {
        Context context = this.context;
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        this.f30427a = new YuePaoImageAdapter(context);
        RecyclerView recyclerView = (RecyclerView) m9498a(C5205R.C5207id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "recyclerView");
        recyclerView.setLayoutManager(new GridLayoutManager(this.context, 3));
        RecyclerView recyclerView2 = (RecyclerView) m9498a(C5205R.C5207id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView2, "recyclerView");
        recyclerView2.setAdapter(this.f30427a);
        SpaceViewItemLine fVar = new SpaceViewItemLine(SizeUtils.m30309a(6.5f));
        fVar.m6066a(false);
        fVar.m6065b(false);
        ((RecyclerView) m9498a(C5205R.C5207id.recyclerView)).addItemDecoration(fVar);
        YuePaoImageAdapter aeVar = this.f30427a;
        if (aeVar != null) {
            aeVar.setOnItemClickListener(new C5730a());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: YuePaoTiYanItemView.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0006"}, m3940d2 = {"<anonymous>", "", "position", "", Progress.TAG, "id", "onItemClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.YuePaoTiYanItemView$a */
    /* loaded from: classes2.dex */
    public static final class C5730a implements BaseAdapter.AbstractC5107a {
        C5730a() {
        }

        @Override // com.niming.baseadapter.BaseAdapter.AbstractC5107a
        /* renamed from: a */
        public final void mo6818a(int i, int i2, int i3) {
            C5132b b = C5132b.m12191b();
            Intrinsics.checkExpressionValueIsNotNull(b, "ClickUtils.getInstance()");
            if (!b.m12190c()) {
                ImageView findViewById = (ImageView) ((RecyclerView) YuePaoTiYanItemView.this.m9498a(C5205R.C5207id.recyclerView)).getChildAt(i).findViewById(R.id.ivImage);
                YuePaoTiYanItemView yuePaoTiYanItemView = YuePaoTiYanItemView.this;
                Context context = yuePaoTiYanItemView.context;
                Intrinsics.checkExpressionValueIsNotNull(context, "context");
                Intrinsics.checkExpressionValueIsNotNull(findViewById, "findViewById");
                yuePaoTiYanItemView.m9497a(context, i, findViewById);
            }
        }
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        Context context = this.context;
        T data = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data, "data");
        FloorFeelModel.UserInfoBean user_info = ((FloorFeelModel) data).getUser_info();
        Intrinsics.checkExpressionValueIsNotNull(user_info, "data.user_info");
        ImageLoaderUtils.m11498f(context, user_info.getAvatar(), (ImageView) m9498a(C5205R.C5207id.ivUserHeader));
        TextView tvTitle = (TextView) m9498a(C5205R.C5207id.tvTitle);
        Intrinsics.checkExpressionValueIsNotNull(tvTitle, "tvTitle");
        T data2 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data2, "data");
        FloorFeelModel.UserInfoBean user_info2 = ((FloorFeelModel) data2).getUser_info();
        Intrinsics.checkExpressionValueIsNotNull(user_info2, "data.user_info");
        tvTitle.setText(user_info2.getNick());
        TextView tvTime = (TextView) m9498a(C5205R.C5207id.tvTime);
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
            ImageView ivVipLevel = (ImageView) m9498a(C5205R.C5207id.ivVipLevel);
            Intrinsics.checkExpressionValueIsNotNull(ivVipLevel, "ivVipLevel");
            ivVipLevel.setVisibility(4);
        } else {
            T data5 = this.data;
            Intrinsics.checkExpressionValueIsNotNull(data5, "data");
            FloorFeelModel.UserInfoBean user_info4 = ((FloorFeelModel) data5).getUser_info();
            Intrinsics.checkExpressionValueIsNotNull(user_info4, "data.user_info");
            int a = CommonUtils.m6532a(user_info4.getRank_type());
            ImageView ivVipLevel2 = (ImageView) m9498a(C5205R.C5207id.ivVipLevel);
            Intrinsics.checkExpressionValueIsNotNull(ivVipLevel2, "ivVipLevel");
            ivVipLevel2.setVisibility(0);
            ((ImageView) m9498a(C5205R.C5207id.ivVipLevel)).setImageResource(a);
        }
        TextView tvContent = (TextView) m9498a(C5205R.C5207id.tvContent);
        Intrinsics.checkExpressionValueIsNotNull(tvContent, "tvContent");
        T data6 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data6, "data");
        tvContent.setText(((FloorFeelModel) data6).getComment_msg());
        if (this.f30428b) {
            View viewContainer = m9498a(C5205R.C5207id.viewContainer);
            Intrinsics.checkExpressionValueIsNotNull(viewContainer, "viewContainer");
            viewContainer.setVisibility(0);
            ImageView ivFloorHeart = (ImageView) m9498a(C5205R.C5207id.ivFloorHeart);
            Intrinsics.checkExpressionValueIsNotNull(ivFloorHeart, "ivFloorHeart");
            ivFloorHeart.setVisibility(0);
            TextView tvFloorContentText = (TextView) m9498a(C5205R.C5207id.tvFloorContentText);
            Intrinsics.checkExpressionValueIsNotNull(tvFloorContentText, "tvFloorContentText");
            tvFloorContentText.setVisibility(0);
            MarqueeTextView tvFloorPrice = (MarqueeTextView) m9498a(C5205R.C5207id.tvFloorPrice);
            Intrinsics.checkExpressionValueIsNotNull(tvFloorPrice, "tvFloorPrice");
            tvFloorPrice.setVisibility(0);
            TextView tvAddress = (TextView) m9498a(C5205R.C5207id.tvAddress);
            Intrinsics.checkExpressionValueIsNotNull(tvAddress, "tvAddress");
            tvAddress.setVisibility(0);
        } else {
            View viewContainer2 = m9498a(C5205R.C5207id.viewContainer);
            Intrinsics.checkExpressionValueIsNotNull(viewContainer2, "viewContainer");
            viewContainer2.setVisibility(8);
            ImageView ivFloorHeart2 = (ImageView) m9498a(C5205R.C5207id.ivFloorHeart);
            Intrinsics.checkExpressionValueIsNotNull(ivFloorHeart2, "ivFloorHeart");
            ivFloorHeart2.setVisibility(8);
            TextView tvFloorContentText2 = (TextView) m9498a(C5205R.C5207id.tvFloorContentText);
            Intrinsics.checkExpressionValueIsNotNull(tvFloorContentText2, "tvFloorContentText");
            tvFloorContentText2.setVisibility(8);
            MarqueeTextView tvFloorPrice2 = (MarqueeTextView) m9498a(C5205R.C5207id.tvFloorPrice);
            Intrinsics.checkExpressionValueIsNotNull(tvFloorPrice2, "tvFloorPrice");
            tvFloorPrice2.setVisibility(8);
            TextView tvAddress2 = (TextView) m9498a(C5205R.C5207id.tvAddress);
            Intrinsics.checkExpressionValueIsNotNull(tvAddress2, "tvAddress");
            tvAddress2.setVisibility(8);
        }
        Context context2 = this.context;
        T data7 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data7, "data");
        FloorFeelModel.FloorInfoBean floor_info = ((FloorFeelModel) data7).getFloor_info();
        Intrinsics.checkExpressionValueIsNotNull(floor_info, "data.floor_info");
        ImageLoaderUtils.m11497g(context2, floor_info.getCover(), (ImageView) m9498a(C5205R.C5207id.ivFloorHeart));
        TextView tvFloorContentText3 = (TextView) m9498a(C5205R.C5207id.tvFloorContentText);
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
            MarqueeTextView tvFloorPrice3 = (MarqueeTextView) m9498a(C5205R.C5207id.tvFloorPrice);
            Intrinsics.checkExpressionValueIsNotNull(tvFloorPrice3, "tvFloorPrice");
            tvFloorPrice3.setText("面谈");
        } else {
            MarqueeTextView tvFloorPrice4 = (MarqueeTextView) m9498a(C5205R.C5207id.tvFloorPrice);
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
            TextView tvAddress3 = (TextView) m9498a(C5205R.C5207id.tvAddress);
            Intrinsics.checkExpressionValueIsNotNull(tvAddress3, "tvAddress");
            T data12 = this.data;
            Intrinsics.checkExpressionValueIsNotNull(data12, "data");
            FloorFeelModel.FloorInfoBean floor_info6 = ((FloorFeelModel) data12).getFloor_info();
            Intrinsics.checkExpressionValueIsNotNull(floor_info6, "data.floor_info");
            tvAddress3.setText(floor_info6.getCity());
        } else {
            TextView tvAddress4 = (TextView) m9498a(C5205R.C5207id.tvAddress);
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
        YuePaoImageAdapter aeVar = this.f30427a;
        if (aeVar != null) {
            T data15 = this.data;
            Intrinsics.checkExpressionValueIsNotNull(data15, "data");
            aeVar.replaceAll(((FloorFeelModel) data15).getComment_image());
        }
    }

    /* JADX WARN: Type inference failed for: r6v1, types: [T, com.lxj.xpopup.core.ImageViewerPopupView] */
    /* renamed from: a */
    public final void m9497a(@NotNull Context context, int i, @NotNull ImageView imageView) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(imageView, "imageView");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        XPopup.C4900a aVar = new XPopup.C4900a(context);
        T data = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data, "data");
        objectRef.element = aVar.m13177a(imageView, i, ((FloorFeelModel) data).getComment_image());
        ((ImageViewerPopupView) objectRef.element).m13039a(new C5732c(objectRef, context));
        ((ImageViewerPopupView) objectRef.element).m13063f();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: YuePaoTiYanItemView.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\n¢\u0006\u0002\b\t"}, m3940d2 = {"<anonymous>", "", "curentPosition", "", FirebaseAnalytics.C4375b.f24937Y, "uri", "", "imageView", "Landroid/widget/ImageView;", "loadImage"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.YuePaoTiYanItemView$c */
    /* loaded from: classes2.dex */
    public static final class C5732c implements XPopupImageLoader {

        /* renamed from: a */
        final /* synthetic */ Ref.ObjectRef f30432a;

        /* renamed from: b */
        final /* synthetic */ Context f30433b;

        C5732c(Ref.ObjectRef objectRef, Context context) {
            this.f30432a = objectRef;
            this.f30433b = context;
        }

        @Override // com.lxj.xpopup.p276b.XPopupImageLoader
        /* renamed from: a */
        public final void mo6385a(int i, int i2, @NotNull Object uri, @NotNull ImageView imageView) {
            Intrinsics.checkParameterIsNotNull(uri, "uri");
            Intrinsics.checkParameterIsNotNull(imageView, "imageView");
            ProgressManager.m34240a(uri.toString(), new OnProgressListener() { // from class: com.niming.weipa.ui.focus_on.widget.YuePaoTiYanItemView.c.1
                @Override // cc.shinichi.library.p070a.p072b.p073a.OnProgressListener
                /* renamed from: a */
                public void mo6384a(@Nullable String str, boolean z, int i3, long j, long j2) {
                    ((ImageViewerPopupView) C5732c.this.f30432a.element).m13025h(false);
                }
            });
            GlideApp.m12024c(this.f30433b).mo11805b(uri.toString()).mo11943a((int) R.drawable.icon_img_placeholder).mo11933a(DiskCacheStrategy.f13698a).mo11826s().m28499a(imageView);
        }
    }
}
