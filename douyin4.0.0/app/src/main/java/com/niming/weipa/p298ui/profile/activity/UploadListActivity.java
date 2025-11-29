package com.niming.weipa.p298ui.profile.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.SizeUtils;
import com.chad.library.adapter.base.BaseBinderAdapter;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.niming.framework.widget.TitleView;
import com.niming.weipa.C5205R;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.PostWork;
import com.niming.weipa.model.WordManagerModel;
import com.niming.weipa.p297db.PostWorkUtil;
import com.niming.weipa.p298ui.profile.widget.WorkManagerChildBinderView;
import com.niming.weipa.utils.CommonExt;
import com.niming.weipa.widget.OnlyOneTextEmptyView;
import com.niming.weipa.widget.SpaceViewItemLine;
import com.wechat.gogogo_0423.R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: UploadListActivity.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0014H\u0002J\b\u0010\u0015\u001a\u00020\u0014H\u0002J\u0012\u0010\u0016\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u0014H\u0016J\u0016\u0010\u001a\u001a\u00020\u00142\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u000bH\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR&\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u001e"}, m3940d2 = {"Lcom/niming/weipa/ui/profile/activity/UploadListActivity;", "Lcom/niming/weipa/base/BaseActivity;", "()V", "adapter", "Lcom/chad/library/adapter/base/BaseBinderAdapter;", "getAdapter", "()Lcom/chad/library/adapter/base/BaseBinderAdapter;", "setAdapter", "(Lcom/chad/library/adapter/base/BaseBinderAdapter;)V", "observerList", "Landroidx/lifecycle/Observer;", "", "Lcom/niming/weipa/model/PostWork;", "getObserverList", "()Landroidx/lifecycle/Observer;", "setObserverList", "(Landroidx/lifecycle/Observer;)V", "getViewRes", "", "initRecyclerView", "", "initRefresh", "initView", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "updateLocalWork", "list", "Lcom/niming/weipa/model/WordManagerModel;", "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.profile.activity.UploadListActivity */
/* loaded from: classes2.dex */
public final class UploadListActivity extends BaseActivity {

    /* renamed from: a */
    public static final C6029a f31302a = new C6029a(null);
    @NotNull

    /* renamed from: b */
    private BaseBinderAdapter f31303b = new BaseBinderAdapter(null, 1, null);
    @NotNull

    /* renamed from: c */
    private Observer<List<PostWork>> f31304c = new C6030b();

    /* renamed from: d */
    private HashMap f31305d;

    @JvmStatic
    /* renamed from: a */
    public static final void m8387a(@NotNull Context context) {
        f31302a.m8378a(context);
    }

    /* renamed from: e */
    private final void m8379e() {
    }

    /* renamed from: a */
    public View m8388a(int i) {
        if (this.f31305d == null) {
            this.f31305d = new HashMap();
        }
        View view = (View) this.f31305d.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f31305d.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: c */
    public void m8381c() {
        HashMap hashMap = this.f31305d;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.IActivity
    public int getViewRes() {
        return R.layout.activity_upload_list;
    }

    @NotNull
    /* renamed from: a */
    public final BaseBinderAdapter m8389a() {
        return this.f31303b;
    }

    /* renamed from: a */
    public final void m8385a(@NotNull BaseBinderAdapter aVar) {
        Intrinsics.checkParameterIsNotNull(aVar, "<set-?>");
        this.f31303b = aVar;
    }

    /* compiled from: UploadListActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, m3940d2 = {"Lcom/niming/weipa/ui/profile/activity/UploadListActivity$Companion;", "", "()V", TtmlNode.f19458L, "", "context", "Landroid/content/Context;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.activity.UploadListActivity$a */
    /* loaded from: classes2.dex */
    public static final class C6029a {
        private C6029a() {
        }

        public /* synthetic */ C6029a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        /* renamed from: a */
        public final void m8378a(@NotNull Context context) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            context.startActivity(new Intent(context, UploadListActivity.class));
        }
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void initView(@Nullable Bundle bundle) {
        super.initView(bundle);
        initTitle((TitleView) m8388a(C5205R.C5207id.titleView), "上传列表");
        m8379e();
        m8380d();
    }

    /* renamed from: d */
    private final void m8380d() {
        RecyclerView recyclerView = (RecyclerView) m8388a(C5205R.C5207id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "recyclerView");
        recyclerView.setAdapter(this.f31303b);
        RecyclerView recyclerView2 = (RecyclerView) m8388a(C5205R.C5207id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView2, "recyclerView");
        recyclerView2.setLayoutManager(new LinearLayoutManager(this.activity));
        SpaceViewItemLine fVar = new SpaceViewItemLine(SizeUtils.m30309a(15.0f));
        fVar.m6065b(true);
        fVar.m6066a(true);
        ((RecyclerView) m8388a(C5205R.C5207id.recyclerView)).addItemDecoration(fVar);
        this.f31303b.m27167a(WordManagerModel.class, new WorkManagerChildBinderView(), (DiffUtil.AbstractC1018e) null);
        LiveData<List<PostWork>> allByLiveData = PostWorkUtil.getAllByLiveData();
        Intrinsics.checkExpressionValueIsNotNull(allByLiveData, "PostWorkUtil.getAllByLiveData()");
        allByLiveData.m37197a(this, this.f31304c);
    }

    /* compiled from: UploadListActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001J\u0016\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¨\u0006\u0007"}, m3940d2 = {"com/niming/weipa/ui/profile/activity/UploadListActivity$observerList$1", "Landroidx/lifecycle/Observer;", "", "Lcom/niming/weipa/model/PostWork;", "onChanged", "", "t", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.activity.UploadListActivity$b */
    /* loaded from: classes2.dex */
    public static final class C6030b implements Observer<List<? extends PostWork>> {
        C6030b() {
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo8377a(@NotNull List<? extends PostWork> t) {
            Intrinsics.checkParameterIsNotNull(t, "t");
            ArrayList a = CommonExt.m6539a(new WordManagerModel[0]);
            for (PostWork postWork : t) {
                WordManagerModel wordManagerModel = new WordManagerModel();
                wordManagerModel.setCheck(3);
                wordManagerModel.setPostWork(postWork);
                a.add(wordManagerModel);
            }
            LogUtils.m31413b("list size = " + a.size() + " t.size = " + t.size());
            if (a.size() > 0) {
                StringBuilder sb = new StringBuilder();
                sb.append("上传进度 = ");
                Object obj = a.get(a.size() - 1);
                Intrinsics.checkExpressionValueIsNotNull(obj, "list[list.size - 1]");
                PostWork postWork2 = ((WordManagerModel) obj).getPostWork();
                Intrinsics.checkExpressionValueIsNotNull(postWork2, "list[list.size - 1].postWork");
                sb.append(postWork2.getProgress());
                LogUtils.m31413b(sb.toString());
            }
            UploadListActivity.this.m8383a(a);
        }
    }

    /* renamed from: a */
    public final void m8386a(@NotNull Observer<List<PostWork>> pVar) {
        Intrinsics.checkParameterIsNotNull(pVar, "<set-?>");
        this.f31304c = pVar;
    }

    @NotNull
    /* renamed from: b */
    public final Observer<List<PostWork>> m8382b() {
        return this.f31304c;
    }

    @Override // com.niming.weipa.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        PostWorkUtil.getAllByLiveData().mo37087b(this.f31304c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m8383a(List<? extends WordManagerModel> list) {
        for (Object obj : list) {
            if (obj != null) {
                WordManagerModel wordManagerModel = (WordManagerModel) obj;
                if (wordManagerModel.getCheck() == 3) {
                    PostWork postWork = wordManagerModel.getPostWork();
                    Intrinsics.checkExpressionValueIsNotNull(postWork, "next.postWork");
                    if (postWork.getStatus() == 2) {
                        PostWorkUtil.deleteWork(wordManagerModel.getPostWork());
                    }
                }
            } else {
                throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.model.WordManagerModel");
            }
        }
        if (list.isEmpty()) {
            Activity activity = this.activity;
            Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
            OnlyOneTextEmptyView onlyOneTextEmptyView = new OnlyOneTextEmptyView(activity, null, 0, 6, null);
            onlyOneTextEmptyView.setContent("空空如也～");
            this.f31303b.m27199h(onlyOneTextEmptyView);
        }
        this.f31303b.mo27094a((Collection) list);
    }
}
