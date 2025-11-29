package com.niming.weipa.ui.profile.widget;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.niming.framework.base.BaseAdapterView;
import com.niming.framework.base.BaseView;
import com.niming.weipa.model.Ad2;
import com.niming.weipa.utils.b;
import com.niming.weipa.utils.i;
import com.wechat.zeroone_twenty_five_0125.R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

/* compiled from: LongAdItemView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0014J\b\u0010\b\u001a\u00020\tH\u0014J\b\u0010\n\u001a\u00020\tH\u0014¨\u0006\u000b"}, d2 = {"Lcom/niming/weipa/ui/profile/widget/LongAdItemView;", "Lcom/niming/framework/base/BaseAdapterView;", "Lcom/niming/weipa/model/Ad2;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "getViewRes", "", "initView", "", "update", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class LongAdItemView extends BaseAdapterView<Ad2> {
    private HashMap o0;

    /* compiled from: LongAdItemView.kt */
    /* loaded from: classes2.dex */
    static final class a extends Lambda implements Function1<ConstraintLayout, Unit> {
        a() {
            super(1);
        }

        public final void a(ConstraintLayout constraintLayout) {
            Context context = ((BaseView) LongAdItemView.this).context;
            if (context != null) {
                Activity activity = (Activity) context;
                Ad2 data = LongAdItemView.b(LongAdItemView.this);
                Intrinsics.checkExpressionValueIsNotNull(data, "data");
                String link = data.getLink();
                Intrinsics.checkExpressionValueIsNotNull(link, "data.link");
                Ad2 data2 = LongAdItemView.b(LongAdItemView.this);
                Intrinsics.checkExpressionValueIsNotNull(data2, "data");
                b.a(activity, link, false, false, data2.getPosition(), 12, (Object) null);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type android.app.Activity");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstraintLayout constraintLayout) {
            a(constraintLayout);
            return Unit.INSTANCE;
        }
    }

    public LongAdItemView(@Nullable Context context) {
        super(context);
    }

    public static final /* synthetic */ Ad2 b(LongAdItemView longAdItemView) {
        return (Ad2) longAdItemView.data;
    }

    public View a(int i) {
        if (this.o0 == null) {
            this.o0 = new HashMap();
        }
        View view = (View) this.o0.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.o0.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public void a() {
        HashMap hashMap = this.o0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.view_item_long_ad;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        i.a((ConstraintLayout) a(com.niming.weipa.R.id.rootContainer), 0L, new a(), 1, null);
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        Context context = this.context;
        T data = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data, "data");
        com.niming.weipa.c.a.e(context, ((Ad2) data).getCover(), (ImageView) a(com.niming.weipa.R.id.iv_cover));
        TextView tvVideoTitle = (TextView) a(com.niming.weipa.R.id.tvVideoTitle);
        Intrinsics.checkExpressionValueIsNotNull(tvVideoTitle, "tvVideoTitle");
        T data2 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data2, "data");
        tvVideoTitle.setText(((Ad2) data2).getTitle());
    }
}
