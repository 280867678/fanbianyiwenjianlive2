package com.niming.weipa.p298ui.focus_on.widget;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.alipay.sdk.util.C1708j;
import com.chad.library.adapter.base.binder.QuickItemBinder;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.niming.framework.net.Result;
import com.niming.framework.widget.dialog.AlertSheetDialogFragment3;
import com.niming.weipa.model.AddLadyModel;
import com.niming.weipa.model.LoufenModel2;
import com.niming.weipa.notice.AlterDialogFragment;
import com.niming.weipa.p294b.ImageLoaderUtils;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.focus_on.activity.MMShowDetailsActivity;
import com.niming.weipa.p298ui.publish.AddLadyActivity;
import com.niming.weipa.utils.C6545i;
import com.niming.weipa.utils.CommonExt;
import com.wechat.gogogo_0423.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* compiled from: FenLouXiYuViewBinder2.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0002H\u0016J\b\u0010\r\u001a\u00020\u000eH\u0016J(\u0010\u000f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u000eH\u0016J\u0010\u0010\u0013\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0002H\u0002J\u0010\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u000eH\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0003\u0010\u0006\"\u0004\b\u0007\u0010\u0005¨\u0006\u0016"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/widget/FenLouXiYuViewBinder2;", "Lcom/chad/library/adapter/base/binder/QuickItemBinder;", "Lcom/niming/weipa/model/LoufenModel2;", "isShowMenu", "", "(Z)V", "()Z", "setShowMenu", "convert", "", "holder", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "data", "getLayoutId", "", "onClick", "view", "Landroid/view/View;", "position", "showSheetDialog", "yuepaShopMMDel", "id", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.widget.i  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class FenLouXiYuViewBinder2 extends QuickItemBinder<LoufenModel2> {

    /* renamed from: a */
    private boolean f30453a;

    public FenLouXiYuViewBinder2() {
        this(false, 1, null);
    }

    @Override // com.chad.library.adapter.base.binder.QuickItemBinder
    /* renamed from: h */
    public int mo6120h() {
        return R.layout.item_view_fen_lou_xiyu2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FenLouXiYuViewBinder2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/ImageView;", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.i$a */
    /* loaded from: classes2.dex */
    public static final class C5738a extends Lambda implements Function1<ImageView, Unit> {
        final /* synthetic */ LoufenModel2 $data;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5738a(LoufenModel2 loufenModel2) {
            super(1);
            this.$data = loufenModel2;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(ImageView imageView) {
            m9442a(imageView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m9442a(@NotNull ImageView it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            FenLouXiYuViewBinder2.this.m9447a(this.$data);
        }
    }

    public FenLouXiYuViewBinder2(boolean z) {
        this.f30453a = z;
    }

    public /* synthetic */ FenLouXiYuViewBinder2(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z);
    }

    /* renamed from: a */
    public final void m9444a(boolean z) {
        this.f30453a = z;
    }

    /* renamed from: i */
    public final boolean m9443i() {
        return this.f30453a;
    }

    /* renamed from: a */
    public void mo6125a(@NotNull BaseViewHolder holder, @NotNull LoufenModel2 data) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        Intrinsics.checkParameterIsNotNull(data, "data");
        ImageView imageView = (ImageView) holder.getView(R.id.ivVideo);
        TextView textView = (TextView) holder.getView(R.id.tvTitle);
        TextView textView2 = (TextView) holder.getView(R.id.tvAddress);
        ImageLoaderUtils.m11503c(m27143d(), data.getCover(), (ImageView) holder.getView(R.id.ivCover), 6);
        if (TextUtils.isEmpty(data.getVideo())) {
            imageView.setVisibility(8);
        } else {
            imageView.setVisibility(0);
        }
        ArrayList a = CommonExt.m6539a(data.getProvince(), data.getCity());
        textView.setText(data.getTitle());
        textView2.setText(CollectionsKt.joinToString$default(a, "·", null, null, 0, null, null, 62, null));
        if (this.f30453a) {
            ((ImageView) holder.getView(R.id.ivMenu)).setVisibility(0);
            C6545i.m6557a(holder.getView(R.id.ivMenu), 0L, new C5738a(data), 1, null);
        }
    }

    /* renamed from: a */
    public void mo7866a(@NotNull BaseViewHolder holder, @NotNull View view, @NotNull LoufenModel2 data, int i) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        Intrinsics.checkParameterIsNotNull(view, "view");
        Intrinsics.checkParameterIsNotNull(data, "data");
        super.mo7866a((FenLouXiYuViewBinder2) holder, view, (View) data, i);
        MMShowDetailsActivity.f29989a.m10280a(m27143d(), data);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m9447a(LoufenModel2 loufenModel2) {
        ArrayList arrayList = new ArrayList();
        arrayList.add("删除");
        arrayList.add("编辑");
        arrayList.add("取消");
        new AlertSheetDialogFragment3.C5189a().m11597b(true).m11595c(true).m11601a(arrayList).m11605a().m11609a(new C5739b(arrayList, loufenModel2)).m11611a((Activity) m27143d());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FenLouXiYuViewBinder2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "position", "", "clickCell"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.i$b */
    /* loaded from: classes2.dex */
    public static final class C5739b implements AlertSheetDialogFragment3.AbstractC5193c {

        /* renamed from: b */
        final /* synthetic */ ArrayList f30455b;

        /* renamed from: c */
        final /* synthetic */ LoufenModel2 f30456c;

        C5739b(ArrayList arrayList, LoufenModel2 loufenModel2) {
            this.f30455b = arrayList;
            this.f30456c = loufenModel2;
        }

        @Override // com.niming.framework.widget.dialog.AlertSheetDialogFragment3.AbstractC5193c
        /* renamed from: a */
        public final void mo7594a(int i) {
            Object obj = this.f30455b.get(i);
            Intrinsics.checkExpressionValueIsNotNull(obj, "temp[position]");
            String str = (String) obj;
            int hashCode = str.hashCode();
            if (hashCode != 690244) {
                if (hashCode == 693362) {
                    str.equals("取消");
                } else if (hashCode == 1045307 && str.equals("编辑")) {
                    AddLadyModel addLadyModel = new AddLadyModel();
                    addLadyModel.setId(this.f30456c.getId());
                    addLadyModel.setTitle(this.f30456c.getTitle());
                    addLadyModel.setCity(this.f30456c.getCity());
                    addLadyModel.setProvince(this.f30456c.getProvince());
                    addLadyModel.setVideo(this.f30456c.getVideo());
                    List<String> images = this.f30456c.getImages();
                    Intrinsics.checkExpressionValueIsNotNull(images, "data.images");
                    addLadyModel.setImages(CollectionsKt.joinToString$default(images, ",", null, null, 0, null, null, 62, null));
                    addLadyModel.setIs_top(this.f30456c.getIs_top());
                    AddLadyActivity.C6171a aVar = AddLadyActivity.f31678c;
                    Context d = FenLouXiYuViewBinder2.this.m27143d();
                    if (d != null) {
                        aVar.m7761a((Activity) d, addLadyModel, true);
                        return;
                    }
                    throw new TypeCastException("null cannot be cast to non-null type android.app.Activity");
                }
            } else if (str.equals("删除")) {
                AlterDialogFragment b = AlterDialogFragment.f29350e.m11122a("确定要删除吗", "删除", "取消").m11137b(new AlterDialogFragment.AbstractC5261b() { // from class: com.niming.weipa.ui.focus_on.widget.i.b.1
                    @Override // com.niming.weipa.notice.AlterDialogFragment.AbstractC5261b
                    /* renamed from: b */
                    public void mo6424b() {
                    }

                    @Override // com.niming.weipa.notice.AlterDialogFragment.AbstractC5261b
                    /* renamed from: a */
                    public void mo6425a() {
                        FenLouXiYuViewBinder2.this.m9450a(C5739b.this.f30456c.getId());
                    }
                });
                Context d2 = FenLouXiYuViewBinder2.this.m27143d();
                if (d2 != null) {
                    b.show(((FragmentActivity) d2).getSupportFragmentManager(), "AlterDialogFragment");
                    return;
                }
                throw new TypeCastException("null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            }
        }
    }

    /* compiled from: FenLouXiYuViewBinder2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/focus_on/widget/FenLouXiYuViewBinder2$yuepaShopMMDel$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.i$c */
    /* loaded from: classes2.dex */
    public static final class C5741c extends AbsHttpCallback {

        /* renamed from: b */
        final /* synthetic */ int f30459b;

        C5741c(int i) {
            this.f30459b = i;
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            LoufenModel2 loufenModel2 = null;
            for (Object obj : FenLouXiYuViewBinder2.this.m27145c().m27247b()) {
                if (obj != null) {
                    LoufenModel2 loufenModel22 = (LoufenModel2) obj;
                    if (loufenModel22.getId() == this.f30459b) {
                        loufenModel2 = loufenModel22;
                    }
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.model.LoufenModel2");
                }
            }
            if (loufenModel2 != null) {
                FenLouXiYuViewBinder2.this.m27145c().m27247b().remove(loufenModel2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m9450a(int i) {
        HttpHelper2.m11293a().m11294P(i, new C5741c(i));
    }
}
