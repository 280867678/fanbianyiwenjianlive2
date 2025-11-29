package com.niming.weipa.p298ui.profile.widget;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.niming.framework.base.BaseAdapterView;
import com.niming.weipa.C5205R;
import com.niming.weipa.model.Ad2;
import com.niming.weipa.p294b.ImageLoaderUtils;
import com.niming.weipa.utils.ActivityJumpUtil;
import com.niming.weipa.utils.C6545i;
import com.wechat.gogogo_0423.R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

/* compiled from: LongAdItemView.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0014J\b\u0010\b\u001a\u00020\tH\u0014J\b\u0010\n\u001a\u00020\tH\u0014¨\u0006\u000b"}, m3940d2 = {"Lcom/niming/weipa/ui/profile/widget/LongAdItemView;", "Lcom/niming/framework/base/BaseAdapterView;", "Lcom/niming/weipa/model/Ad2;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "getViewRes", "", "initView", "", "update", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.profile.widget.LongAdItemView */
/* loaded from: classes2.dex */
public final class LongAdItemView extends BaseAdapterView<Ad2> {

    /* renamed from: a */
    private HashMap f31558a;

    /* renamed from: a */
    public View m7959a(int i) {
        if (this.f31558a == null) {
            this.f31558a = new HashMap();
        }
        View view = (View) this.f31558a.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f31558a.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: a */
    public void m7960a() {
        HashMap hashMap = this.f31558a;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.view_item_long_ad;
    }

    /* compiled from: LongAdItemView.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroidx/constraintlayout/widget/ConstraintLayout;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.widget.LongAdItemView$a */
    /* loaded from: classes2.dex */
    static final class C6143a extends Lambda implements Function1<ConstraintLayout, Unit> {
        C6143a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(ConstraintLayout constraintLayout) {
            m7954a(constraintLayout);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m7954a(ConstraintLayout constraintLayout) {
            Context context = LongAdItemView.this.context;
            if (context != null) {
                Activity activity = (Activity) context;
                Ad2 data = LongAdItemView.m7955b(LongAdItemView.this);
                Intrinsics.checkExpressionValueIsNotNull(data, "data");
                String link = data.getLink();
                Intrinsics.checkExpressionValueIsNotNull(link, "data.link");
                ActivityJumpUtil.m6610a(activity, link, false, false, 12, null);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type android.app.Activity");
        }
    }

    public LongAdItemView(@Nullable Context context) {
        super(context);
    }

    /* renamed from: b */
    public static final /* synthetic */ Ad2 m7955b(LongAdItemView longAdItemView) {
        return (Ad2) longAdItemView.data;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        C6545i.m6557a((ConstraintLayout) m7959a(C5205R.C5207id.rootContainer), 0L, new C6143a(), 1, null);
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        Context context = this.context;
        T data = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data, "data");
        ImageLoaderUtils.m11497g(context, ((Ad2) data).getCover(), (ImageView) m7959a(C5205R.C5207id.iv_cover));
        TextView tvVideoTitle = (TextView) m7959a(C5205R.C5207id.tvVideoTitle);
        Intrinsics.checkExpressionValueIsNotNull(tvVideoTitle, "tvVideoTitle");
        T data2 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data2, "data");
        tvVideoTitle.setText(((Ad2) data2).getTitle());
    }
}
