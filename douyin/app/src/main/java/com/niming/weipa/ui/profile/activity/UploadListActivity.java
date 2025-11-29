package com.niming.weipa.ui.profile.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.o;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.i;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.z0;
import com.niming.framework.widget.TitleView;
import com.niming.weipa.R;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.db.PostWorkUtil;
import com.niming.weipa.model.PostWork;
import com.niming.weipa.model.WordManagerModel;
import com.niming.weipa.ui.profile.widget.k;
import com.niming.weipa.utils.j;
import com.niming.weipa.widget.OnlyOneTextEmptyView;
import com.niming.weipa.widget.f;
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
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0014H\u0002J\b\u0010\u0015\u001a\u00020\u0014H\u0002J\u0012\u0010\u0016\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u0014H\u0016J\u0016\u0010\u001a\u001a\u00020\u00142\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u000bH\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR&\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u001e"}, d2 = {"Lcom/niming/weipa/ui/profile/activity/UploadListActivity;", "Lcom/niming/weipa/base/BaseActivity;", "()V", "adapter", "Lcom/chad/library/adapter/base/BaseBinderAdapter;", "getAdapter", "()Lcom/chad/library/adapter/base/BaseBinderAdapter;", "setAdapter", "(Lcom/chad/library/adapter/base/BaseBinderAdapter;)V", "observerList", "Landroidx/lifecycle/Observer;", "", "Lcom/niming/weipa/model/PostWork;", "getObserverList", "()Landroidx/lifecycle/Observer;", "setObserverList", "(Landroidx/lifecycle/Observer;)V", "getViewRes", "", "initRecyclerView", "", "initRefresh", "initView", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "updateLocalWork", "list", "Lcom/niming/weipa/model/WordManagerModel;", "Companion", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class UploadListActivity extends BaseActivity {
    public static final a r0 = new a(null);
    @NotNull
    private com.chad.library.adapter.base.a o0 = new com.chad.library.adapter.base.a(null, 1, null);
    @NotNull
    private o<List<PostWork>> p0 = new b();
    private HashMap q0;

    /* compiled from: UploadListActivity.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        private a() {
        }

        @JvmStatic
        public final void a(@NotNull Context context) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            context.startActivity(new Intent(context, UploadListActivity.class));
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* compiled from: UploadListActivity.kt */
    /* loaded from: classes2.dex */
    public static final class b implements o<List<? extends PostWork>> {
        b() {
        }

        public void a(@NotNull List<? extends PostWork> t) {
            Intrinsics.checkParameterIsNotNull(t, "t");
            ArrayList a2 = j.a(new WordManagerModel[0]);
            for (PostWork postWork : t) {
                WordManagerModel wordManagerModel = new WordManagerModel();
                wordManagerModel.setCheck(3);
                wordManagerModel.setPostWork(postWork);
                a2.add(wordManagerModel);
            }
            LogUtils.b("list size = " + a2.size() + " t.size = " + t.size());
            if (a2.size() > 0) {
                StringBuilder sb = new StringBuilder();
                sb.append("上传进度 = ");
                Object obj = a2.get(a2.size() - 1);
                Intrinsics.checkExpressionValueIsNotNull(obj, "list[list.size - 1]");
                PostWork postWork2 = ((WordManagerModel) obj).getPostWork();
                Intrinsics.checkExpressionValueIsNotNull(postWork2, "list[list.size - 1].postWork");
                sb.append(postWork2.getProgress());
                LogUtils.b(sb.toString());
            }
            UploadListActivity.this.c(a2);
        }
    }

    @JvmStatic
    public static final void a(@NotNull Context context) {
        r0.a(context);
    }

    private final void g() {
        RecyclerView recyclerView = (RecyclerView) a(R.id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "recyclerView");
        recyclerView.setAdapter(this.o0);
        RecyclerView recyclerView2 = (RecyclerView) a(R.id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView2, "recyclerView");
        recyclerView2.setLayoutManager(new LinearLayoutManager(this.activity));
        f fVar = new f(z0.a(15.0f));
        fVar.d(true);
        fVar.b(true);
        ((RecyclerView) a(R.id.recyclerView)).addItemDecoration(fVar);
        this.o0.a(WordManagerModel.class, new k(), (i.f) null);
        LiveData<List<PostWork>> allByLiveData = PostWorkUtil.getAllByLiveData();
        Intrinsics.checkExpressionValueIsNotNull(allByLiveData, "PostWorkUtil.getAllByLiveData()");
        allByLiveData.a(this, this.p0);
    }

    private final void h() {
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

    public void b() {
        HashMap hashMap = this.q0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @NotNull
    public final com.chad.library.adapter.base.a c() {
        return this.o0;
    }

    @NotNull
    public final o<List<PostWork>> d() {
        return this.p0;
    }

    @Override // com.niming.framework.base.e
    public int getViewRes() {
        return com.wechat.zeroone_twenty_five_0125.R.layout.activity_upload_list;
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.e
    public void initView(@Nullable Bundle bundle) {
        super.initView(bundle);
        initTitle((TitleView) a(R.id.titleView), "上传列表");
        h();
        g();
    }

    @Override // com.niming.weipa.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        PostWorkUtil.getAllByLiveData().b(this.p0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(List<? extends WordManagerModel> list) {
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
            this.o0.d(onlyOneTextEmptyView);
        }
        this.o0.c((Collection) list);
    }

    public final void a(@NotNull com.chad.library.adapter.base.a aVar) {
        Intrinsics.checkParameterIsNotNull(aVar, "<set-?>");
        this.o0 = aVar;
    }

    public final void a(@NotNull o<List<PostWork>> oVar) {
        Intrinsics.checkParameterIsNotNull(oVar, "<set-?>");
        this.p0 = oVar;
    }
}
