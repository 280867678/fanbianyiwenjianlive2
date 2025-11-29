package com.niming.weipa.p298ui.focus_on.widget;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.ConvertUtils;
import com.blankj.utilcode.util.SizeUtils;
import com.lzy.okgo.model.Progress;
import com.niming.baseadapter.BaseAdapter;
import com.niming.framework.base.BaseView;
import com.niming.framework.p291a.C5132b;
import com.niming.weipa.C5205R;
import com.niming.weipa.model.CategoriesVideoModel;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p298ui.focus_on.activity.VideoDetailActivity;
import com.niming.weipa.p298ui.search.adapter.CommonLongVideoAdapter;
import com.niming.weipa.widget.SpaceViewItemLine;
import com.wechat.gogogo_0423.R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: CategorieLongVideoView.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\f\u001a\u00020\rH\u0014J\b\u0010\u000e\u001a\u00020\u000fH\u0014J\b\u0010\u0010\u001a\u00020\u000fH\u0014R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u0011"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/widget/CategorieLongVideoView;", "Lcom/niming/framework/base/BaseView;", "Lcom/niming/weipa/model/CategoriesVideoModel;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "adapter", "Lcom/niming/weipa/ui/search/adapter/CommonLongVideoAdapter;", "getAdapter", "()Lcom/niming/weipa/ui/search/adapter/CommonLongVideoAdapter;", "setAdapter", "(Lcom/niming/weipa/ui/search/adapter/CommonLongVideoAdapter;)V", "getViewRes", "", "initView", "", "update", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.widget.CategorieLongVideoView */
/* loaded from: classes2.dex */
public final class CategorieLongVideoView extends BaseView<CategoriesVideoModel> {
    @Nullable

    /* renamed from: a */
    private CommonLongVideoAdapter f30311a;

    /* renamed from: b */
    private HashMap f30312b;

    /* renamed from: a */
    public View m9688a(int i) {
        if (this.f30312b == null) {
            this.f30312b = new HashMap();
        }
        View view = (View) this.f30312b.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f30312b.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: a */
    public void m9689a() {
        HashMap hashMap = this.f30312b;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.item_view_categories_long_video;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CategorieLongVideoView(@NotNull Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }

    /* renamed from: b */
    public static final /* synthetic */ CategoriesVideoModel m9684b(CategorieLongVideoView categorieLongVideoView) {
        return (CategoriesVideoModel) categorieLongVideoView.data;
    }

    @Nullable
    public final CommonLongVideoAdapter getAdapter() {
        return this.f30311a;
    }

    public final void setAdapter(@Nullable CommonLongVideoAdapter aVar) {
        this.f30311a = aVar;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        Context context = this.context;
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        this.f30311a = new CommonLongVideoAdapter(context);
        RecyclerView recyclerView = (RecyclerView) m9688a(C5205R.C5207id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "recyclerView");
        recyclerView.setLayoutManager(new LinearLayoutManager(this.context));
        RecyclerView recyclerView2 = (RecyclerView) m9688a(C5205R.C5207id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView2, "recyclerView");
        recyclerView2.setAdapter(this.f30311a);
        SpaceViewItemLine fVar = new SpaceViewItemLine(ConvertUtils.m29091a(10.0f));
        fVar.m6066a(false);
        fVar.m6065b(false);
        ((RecyclerView) m9688a(C5205R.C5207id.recyclerView)).setPadding(SizeUtils.m30309a(10.0f), SizeUtils.m30309a(10.0f), SizeUtils.m30309a(10.0f), SizeUtils.m30309a(10.0f));
        ((RecyclerView) m9688a(C5205R.C5207id.recyclerView)).addItemDecoration(fVar);
        CommonLongVideoAdapter aVar = this.f30311a;
        if (aVar != null) {
            aVar.setOnItemClickListener(new C5675a());
        }
    }

    /* compiled from: CategorieLongVideoView.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0006"}, m3940d2 = {"<anonymous>", "", "position", "", Progress.TAG, "id", "onItemClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.CategorieLongVideoView$a */
    /* loaded from: classes2.dex */
    static final class C5675a implements BaseAdapter.AbstractC5107a {
        C5675a() {
        }

        @Override // com.niming.baseadapter.BaseAdapter.AbstractC5107a
        /* renamed from: a */
        public final void mo6818a(int i, int i2, int i3) {
            C5132b b = C5132b.m12191b();
            Intrinsics.checkExpressionValueIsNotNull(b, "ClickUtils.getInstance()");
            if (!b.m12190c()) {
                VideoDetailActivity.C5539a aVar = VideoDetailActivity.f29995c;
                Context context = CategorieLongVideoView.this.context;
                Intrinsics.checkExpressionValueIsNotNull(context, "context");
                CategoriesVideoModel data = CategorieLongVideoView.m9684b(CategorieLongVideoView.this);
                Intrinsics.checkExpressionValueIsNotNull(data, "data");
                VideoInfo2 videoInfo2 = data.getVideoList().get(i);
                Intrinsics.checkExpressionValueIsNotNull(videoInfo2, "data.videoList[position]");
                VideoDetailActivity.C5539a.m10228a(aVar, context, videoInfo2, 0, 4, null);
            }
        }
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        T data = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data, "data");
        if (((CategoriesVideoModel) data).isAdd()) {
            CommonLongVideoAdapter aVar = this.f30311a;
            if (aVar != null) {
                T data2 = this.data;
                Intrinsics.checkExpressionValueIsNotNull(data2, "data");
                aVar.addAll(((CategoriesVideoModel) data2).getVideoList());
                return;
            }
            return;
        }
        CommonLongVideoAdapter aVar2 = this.f30311a;
        if (aVar2 != null) {
            T data3 = this.data;
            Intrinsics.checkExpressionValueIsNotNull(data3, "data");
            aVar2.replaceAll(((CategoriesVideoModel) data3).getVideoList());
        }
    }
}
