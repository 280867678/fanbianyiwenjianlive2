package com.niming.weipa.p298ui.publish.view;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.alipay.sdk.util.C1708j;
import com.niming.framework.base.BaseAdapterView;
import com.niming.framework.net.Result;
import com.niming.framework.widget.dialog.AlertSheetDialogFragment3;
import com.niming.weipa.C5205R;
import com.niming.weipa.model.AddLadyModel;
import com.niming.weipa.model.LoufenModel2;
import com.niming.weipa.notice.AlterDialogFragment;
import com.niming.weipa.p294b.ImageLoaderUtils;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.publish.AddLadyActivity;
import com.niming.weipa.utils.C6545i;
import com.niming.weipa.utils.CommonExt;
import com.wechat.gogogo_0423.R;
import java.util.ArrayList;
import java.util.HashMap;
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

/* compiled from: DateCenterItemView.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\u000b\u001a\u00020\fH\u0014J\b\u0010\r\u001a\u00020\u000eH\u0014J\u0010\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0002H\u0002J\b\u0010\u0011\u001a\u00020\u000eH\u0014J\u0010\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\fH\u0002R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u0014"}, m3940d2 = {"Lcom/niming/weipa/ui/publish/view/DateCenterItemView;", "Lcom/niming/framework/base/BaseAdapterView;", "Lcom/niming/weipa/model/LoufenModel2;", "context", "Landroid/content/Context;", "isShowMenu", "", "(Landroid/content/Context;Z)V", "()Z", "setShowMenu", "(Z)V", "getViewRes", "", "initView", "", "showSheetDialog", "data", "update", "yuepaShopMMDel", "id", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.publish.view.DateCenterItemView */
/* loaded from: classes2.dex */
public final class DateCenterItemView extends BaseAdapterView<LoufenModel2> {

    /* renamed from: a */
    private boolean f31796a;

    /* renamed from: b */
    private HashMap f31797b;

    /* renamed from: a */
    public View m7608a(int i) {
        if (this.f31797b == null) {
            this.f31797b = new HashMap();
        }
        View view = (View) this.f31797b.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f31797b.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: b */
    public void m7601b() {
        HashMap hashMap = this.f31797b;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.item_view_fen_lou_xiyu2;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
    }

    /* compiled from: DateCenterItemView.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/ImageView;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.publish.view.DateCenterItemView$b */
    /* loaded from: classes2.dex */
    static final class C6240b extends Lambda implements Function1<ImageView, Unit> {
        C6240b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(ImageView imageView) {
            m7593a(imageView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m7593a(ImageView imageView) {
            DateCenterItemView dateCenterItemView = DateCenterItemView.this;
            LoufenModel2 data = DateCenterItemView.m7606a(dateCenterItemView);
            Intrinsics.checkExpressionValueIsNotNull(data, "data");
            dateCenterItemView.m7607a(data);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DateCenterItemView(@NotNull Context context, boolean z) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.f31796a = z;
    }

    public /* synthetic */ DateCenterItemView(Context context, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? false : z);
    }

    /* renamed from: a */
    public static final /* synthetic */ LoufenModel2 m7606a(DateCenterItemView dateCenterItemView) {
        return (LoufenModel2) dateCenterItemView.data;
    }

    /* renamed from: a */
    public final boolean m7609a() {
        return this.f31796a;
    }

    public final void setShowMenu(boolean z) {
        this.f31796a = z;
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        Context context = this.context;
        T data = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data, "data");
        ImageLoaderUtils.m11503c(context, ((LoufenModel2) data).getCover(), (ImageView) m7608a(C5205R.C5207id.ivCover), 6);
        T data2 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data2, "data");
        if (TextUtils.isEmpty(((LoufenModel2) data2).getVideo())) {
            ImageView ivVideo = (ImageView) m7608a(C5205R.C5207id.ivVideo);
            Intrinsics.checkExpressionValueIsNotNull(ivVideo, "ivVideo");
            ivVideo.setVisibility(8);
        } else {
            ImageView ivVideo2 = (ImageView) m7608a(C5205R.C5207id.ivVideo);
            Intrinsics.checkExpressionValueIsNotNull(ivVideo2, "ivVideo");
            ivVideo2.setVisibility(0);
        }
        T data3 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data3, "data");
        T data4 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data4, "data");
        ArrayList a = CommonExt.m6539a(((LoufenModel2) data3).getProvince(), ((LoufenModel2) data4).getCity());
        TextView tvTitle = (TextView) m7608a(C5205R.C5207id.tvTitle);
        Intrinsics.checkExpressionValueIsNotNull(tvTitle, "tvTitle");
        T data5 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data5, "data");
        tvTitle.setText(((LoufenModel2) data5).getTitle());
        TextView tvAddress = (TextView) m7608a(C5205R.C5207id.tvAddress);
        Intrinsics.checkExpressionValueIsNotNull(tvAddress, "tvAddress");
        tvAddress.setText(CollectionsKt.joinToString$default(a, "·", null, null, 0, null, null, 62, null));
        if (this.f31796a) {
            ImageView ivMenu = (ImageView) m7608a(C5205R.C5207id.ivMenu);
            Intrinsics.checkExpressionValueIsNotNull(ivMenu, "ivMenu");
            ivMenu.setVisibility(0);
            C6545i.m6557a((ImageView) m7608a(C5205R.C5207id.ivMenu), 0L, new C6240b(), 1, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m7607a(LoufenModel2 loufenModel2) {
        ArrayList arrayList = new ArrayList();
        arrayList.add("删除");
        arrayList.add("编辑");
        arrayList.add("取消");
        new AlertSheetDialogFragment3.C5189a().m11597b(true).m11595c(true).m11601a(arrayList).m11605a().m11609a(new C6238a(arrayList, loufenModel2)).m11611a((Activity) this.context);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DateCenterItemView.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "position", "", "clickCell"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.publish.view.DateCenterItemView$a */
    /* loaded from: classes2.dex */
    public static final class C6238a implements AlertSheetDialogFragment3.AbstractC5193c {

        /* renamed from: b */
        final /* synthetic */ ArrayList f31799b;

        /* renamed from: c */
        final /* synthetic */ LoufenModel2 f31800c;

        C6238a(ArrayList arrayList, LoufenModel2 loufenModel2) {
            this.f31799b = arrayList;
            this.f31800c = loufenModel2;
        }

        @Override // com.niming.framework.widget.dialog.AlertSheetDialogFragment3.AbstractC5193c
        /* renamed from: a */
        public final void mo7594a(int i) {
            Object obj = this.f31799b.get(i);
            Intrinsics.checkExpressionValueIsNotNull(obj, "temp[position]");
            String str = (String) obj;
            int hashCode = str.hashCode();
            if (hashCode != 690244) {
                if (hashCode == 693362) {
                    str.equals("取消");
                } else if (hashCode == 1045307 && str.equals("编辑")) {
                    AddLadyModel addLadyModel = new AddLadyModel();
                    addLadyModel.setId(this.f31800c.getId());
                    addLadyModel.setTitle(this.f31800c.getTitle());
                    addLadyModel.setCity(this.f31800c.getCity());
                    addLadyModel.setProvince(this.f31800c.getProvince());
                    addLadyModel.setVideo(this.f31800c.getVideo());
                    List<String> images = this.f31800c.getImages();
                    Intrinsics.checkExpressionValueIsNotNull(images, "data.images");
                    addLadyModel.setImages(CollectionsKt.joinToString$default(images, ",", null, null, 0, null, null, 62, null));
                    addLadyModel.setIs_top(this.f31800c.getIs_top());
                    AddLadyActivity.C6171a aVar = AddLadyActivity.f31678c;
                    Context context = DateCenterItemView.this.context;
                    if (context != null) {
                        aVar.m7761a((Activity) context, addLadyModel, true);
                        return;
                    }
                    throw new TypeCastException("null cannot be cast to non-null type android.app.Activity");
                }
            } else if (str.equals("删除")) {
                AlterDialogFragment b = AlterDialogFragment.f29350e.m11122a("确定要删除吗", "删除", "取消").m11137b(new AlterDialogFragment.AbstractC5261b() { // from class: com.niming.weipa.ui.publish.view.DateCenterItemView.a.1
                    @Override // com.niming.weipa.notice.AlterDialogFragment.AbstractC5261b
                    /* renamed from: b */
                    public void mo6424b() {
                    }

                    @Override // com.niming.weipa.notice.AlterDialogFragment.AbstractC5261b
                    /* renamed from: a */
                    public void mo6425a() {
                        DateCenterItemView.this.m7600b(C6238a.this.f31800c.getId());
                    }
                });
                Context context2 = DateCenterItemView.this.context;
                if (context2 != null) {
                    b.show(((FragmentActivity) context2).getSupportFragmentManager(), "AlterDialogFragment");
                    return;
                }
                throw new TypeCastException("null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            }
        }
    }

    /* compiled from: DateCenterItemView.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/publish/view/DateCenterItemView$yuepaShopMMDel$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.publish.view.DateCenterItemView$c */
    /* loaded from: classes2.dex */
    public static final class C6241c extends AbsHttpCallback {
        C6241c() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            DateCenterItemView.this.adapter.remove(DateCenterItemView.this.index);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public final void m7600b(int i) {
        HttpHelper2.m11293a().m11294P(i, new C6241c());
    }
}
