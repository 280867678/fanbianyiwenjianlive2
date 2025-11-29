package com.niming.weipa.ui.focus_on.widget;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.t;
import com.blankj.utilcode.util.z0;
import com.niming.baseadapter.a;
import com.niming.framework.b.b;
import com.niming.framework.base.BaseView;
import com.niming.weipa.model.CategoriesVideoModel;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.ui.focus_on.activity.VideoDetailActivity;
import com.niming.weipa.widget.f;
import com.wechat.zeroone_twenty_five_0125.R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: CategorieLongVideoView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\f\u001a\u00020\rH\u0014J\b\u0010\u000e\u001a\u00020\u000fH\u0014J\b\u0010\u0010\u001a\u00020\u000fH\u0014R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u0011"}, d2 = {"Lcom/niming/weipa/ui/focus_on/widget/CategorieLongVideoView;", "Lcom/niming/framework/base/BaseView;", "Lcom/niming/weipa/model/CategoriesVideoModel;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "adapter", "Lcom/niming/weipa/ui/search/adapter/CommonLongVideoAdapter;", "getAdapter", "()Lcom/niming/weipa/ui/search/adapter/CommonLongVideoAdapter;", "setAdapter", "(Lcom/niming/weipa/ui/search/adapter/CommonLongVideoAdapter;)V", "getViewRes", "", "initView", "", "update", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class CategorieLongVideoView extends BaseView<CategoriesVideoModel> {
    @Nullable
    private com.niming.weipa.f.b.b.a o0;
    private HashMap p0;

    /* compiled from: CategorieLongVideoView.kt */
    /* loaded from: classes2.dex */
    static final class a implements a.b {
        a() {
        }

        @Override // com.niming.baseadapter.a.b
        public final void a(int i, int i2, int i3) {
            b b2 = b.b();
            Intrinsics.checkExpressionValueIsNotNull(b2, "ClickUtils.getInstance()");
            if (!b2.a()) {
                VideoDetailActivity.a aVar = VideoDetailActivity.C0;
                Context context = ((BaseView) CategorieLongVideoView.this).context;
                Intrinsics.checkExpressionValueIsNotNull(context, "context");
                CategoriesVideoModel data = CategorieLongVideoView.b(CategorieLongVideoView.this);
                Intrinsics.checkExpressionValueIsNotNull(data, "data");
                VideoInfo2 videoInfo2 = data.getVideoList().get(i);
                Intrinsics.checkExpressionValueIsNotNull(videoInfo2, "data.videoList[position]");
                VideoDetailActivity.a.a(aVar, context, videoInfo2, 0, 4, null);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CategorieLongVideoView(@NotNull Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }

    public static final /* synthetic */ CategoriesVideoModel b(CategorieLongVideoView categorieLongVideoView) {
        return (CategoriesVideoModel) categorieLongVideoView.data;
    }

    public View a(int i) {
        if (this.p0 == null) {
            this.p0 = new HashMap();
        }
        View view = (View) this.p0.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.p0.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public void a() {
        HashMap hashMap = this.p0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Nullable
    public final com.niming.weipa.f.b.b.a getAdapter() {
        return this.o0;
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.item_view_categories_long_video;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        Context context = this.context;
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        this.o0 = new com.niming.weipa.f.b.b.a(context);
        RecyclerView recyclerView = (RecyclerView) a(com.niming.weipa.R.id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "recyclerView");
        recyclerView.setLayoutManager(new LinearLayoutManager(this.context));
        RecyclerView recyclerView2 = (RecyclerView) a(com.niming.weipa.R.id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView2, "recyclerView");
        recyclerView2.setAdapter(this.o0);
        f fVar = new f(t.a(10.0f));
        fVar.b(false);
        fVar.d(false);
        ((RecyclerView) a(com.niming.weipa.R.id.recyclerView)).setPadding(z0.a(10.0f), z0.a(10.0f), z0.a(10.0f), z0.a(10.0f));
        ((RecyclerView) a(com.niming.weipa.R.id.recyclerView)).addItemDecoration(fVar);
        com.niming.weipa.f.b.b.a aVar = this.o0;
        if (aVar != null) {
            aVar.setOnItemClickListener(new a());
        }
    }

    public final void setAdapter(@Nullable com.niming.weipa.f.b.b.a aVar) {
        this.o0 = aVar;
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        T data = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data, "data");
        if (((CategoriesVideoModel) data).isAdd()) {
            com.niming.weipa.f.b.b.a aVar = this.o0;
            if (aVar != null) {
                T data2 = this.data;
                Intrinsics.checkExpressionValueIsNotNull(data2, "data");
                aVar.addAll(((CategoriesVideoModel) data2).getVideoList());
                return;
            }
            return;
        }
        com.niming.weipa.f.b.b.a aVar2 = this.o0;
        if (aVar2 != null) {
            T data3 = this.data;
            Intrinsics.checkExpressionValueIsNotNull(data3, "data");
            aVar2.replaceAll(((CategoriesVideoModel) data3).getVideoList());
        }
    }
}
