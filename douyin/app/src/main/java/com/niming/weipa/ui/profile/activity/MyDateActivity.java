package com.niming.weipa.ui.profile.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.i;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.z0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.niming.framework.net.Result;
import com.niming.framework.widget.TitleView;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.R;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.db.PublishDateDao;
import com.niming.weipa.model.FloorAuthority;
import com.niming.weipa.model.LouFengDetailModel;
import com.niming.weipa.model.MyFloorListModel;
import com.niming.weipa.model.PublishFloorModel;
import com.niming.weipa.model.UserInfo2;
import com.niming.weipa.notice.AlterDialogFragment;
import com.niming.weipa.ui.feedback.FeedbackReplyActivity;
import com.niming.weipa.ui.focus_on.activity.LouFengDetailActivity2;
import com.niming.weipa.ui.profile.widget.h;
import com.niming.weipa.ui.publish.PublishPaDateActivity;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsJvmKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: MyDateActivity.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 )2\u00020\u0001:\u0001)B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0012J\b\u0010\u0013\u001a\u00020\rH\u0002J\u0010\u0010\u0014\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0010\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\b\u0010\u0018\u001a\u00020\rH\u0002J\u0018\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u0017H\u0002J\b\u0010\u001b\u001a\u00020\u0017H\u0016J\b\u0010\u001c\u001a\u00020\rH\u0002J\b\u0010\u001d\u001a\u00020\rH\u0002J\b\u0010\u001e\u001a\u00020\rH\u0002J\b\u0010\u001f\u001a\u00020\rH\u0002J\u0012\u0010 \u001a\u00020\r2\b\u0010!\u001a\u0004\u0018\u00010\"H\u0016J\u0012\u0010#\u001a\u00020\r2\b\u0010$\u001a\u0004\u0018\u00010%H\u0014J\b\u0010&\u001a\u00020\rH\u0014J\b\u0010'\u001a\u00020\rH\u0002J\u0010\u0010(\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\b¨\u0006*"}, d2 = {"Lcom/niming/weipa/ui/profile/activity/MyDateActivity;", "Lcom/niming/weipa/base/BaseActivity;", "()V", "adapter", "Lcom/chad/library/adapter/base/BaseBinderAdapter;", "getAdapter", "()Lcom/chad/library/adapter/base/BaseBinderAdapter;", "setAdapter", "(Lcom/chad/library/adapter/base/BaseBinderAdapter;)V", "authorityAdapter", "getAuthorityAdapter", "setAuthorityAdapter", "deleteFloor", "", "floor_id", "", "deleteLocalFloor", "data", "Lcom/niming/weipa/model/MyFloorListModel;", "floorAuthority", "floorDeleteInfo", "floorInfo", "id", "", "floorListMy", "floorSetStatus", "position", "getViewRes", "initDraftLoufeng", "initHeader", "initRecyclerView", "initRefreshLayout", "initView", "savedInstanceState", "Landroid/os/Bundle;", "onNewIntent", "intent", "Landroid/content/Intent;", "onResume", "showCheckVipAlterDialog", "showDeleteAlter", "Companion", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class MyDateActivity extends BaseActivity {
    public static final a r0 = new a(null);
    @NotNull
    private com.chad.library.adapter.base.a o0 = new com.chad.library.adapter.base.a(null, 1, null);
    @NotNull
    private com.chad.library.adapter.base.a p0 = new com.chad.library.adapter.base.a(null, 1, null);
    private HashMap q0;

    /* compiled from: MyDateActivity.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        private a() {
        }

        @JvmStatic
        public final void a(@NotNull Context context) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            context.startActivity(new Intent(context, MyDateActivity.class));
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* compiled from: MyDateActivity.kt */
    /* loaded from: classes2.dex */
    public static final class b extends com.niming.weipa.e.a {
        b() {
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List parseArray = com.niming.framework.b.g.a(result.getData(), FloorAuthority.class);
                MyDateActivity.this.d().getData().clear();
                com.chad.library.adapter.base.a d2 = MyDateActivity.this.d();
                Intrinsics.checkExpressionValueIsNotNull(parseArray, "parseArray");
                d2.a((Collection) parseArray);
                return;
            }
            ToastUtils.c(result.getMessage(), new Object[0]);
        }
    }

    /* compiled from: MyDateActivity.kt */
    /* loaded from: classes2.dex */
    public static final class c extends com.niming.weipa.e.a {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f8946b;

        c(String str) {
            this.f8946b = str;
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                MyDateActivity.this.b(this.f8946b);
            } else {
                ToastUtils.c(result.getMessage(), new Object[0]);
            }
        }
    }

    /* compiled from: MyDateActivity.kt */
    /* loaded from: classes2.dex */
    public static final class d extends com.niming.weipa.e.a {
        d() {
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            MyDateActivity.this.setStatusComplete();
            if (result.isOk()) {
                PublishFloorModel publishFloorModel = new PublishFloorModel((LouFengDetailModel) com.niming.framework.b.g.b(result.getData(), LouFengDetailModel.class));
                PublishPaDateActivity.a aVar = PublishPaDateActivity.J0;
                Activity activity = ((com.niming.framework.base.BaseActivity) MyDateActivity.this).activity;
                Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                PublishPaDateActivity.a.a(aVar, activity, publishFloorModel, true, false, 8, null);
                return;
            }
            ToastUtils.c(result.getMessage(), new Object[0]);
        }
    }

    /* compiled from: MyDateActivity.kt */
    /* loaded from: classes2.dex */
    public static final class e extends com.niming.weipa.e.a {
        e() {
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            boolean z = false;
            if (result.isOk()) {
                List parseArray = com.niming.framework.b.g.a(result.getDataStr("data"), MyFloorListModel.class);
                XRefreshLayout xRefreshLayout = (XRefreshLayout) MyDateActivity.this.a(R.id.refreshLayout);
                if (xRefreshLayout != null) {
                    if (parseArray.size() >= 15) {
                        z = true;
                    }
                    xRefreshLayout.s(z);
                }
                if (parseArray.isEmpty()) {
                    if (((BaseActivity) MyDateActivity.this).currentPage != 1) {
                        MyDateActivity myDateActivity = MyDateActivity.this;
                        ((BaseActivity) myDateActivity).currentPage--;
                    } else if (PublishDateDao.INSTANCE.getPublishFloorModelListList().size() > 0) {
                        MyDateActivity.this.c().getData().clear();
                        MyDateActivity.this.i();
                    } else {
                        MyDateActivity.this.c().a((com.chad.library.adapter.base.a) "暂无约啪信息");
                    }
                } else if (((BaseActivity) MyDateActivity.this).currentPage == 1) {
                    MyDateActivity.this.c().getData().clear();
                    MyDateActivity.this.i();
                    com.chad.library.adapter.base.a c2 = MyDateActivity.this.c();
                    Intrinsics.checkExpressionValueIsNotNull(parseArray, "parseArray");
                    c2.a((Collection) parseArray);
                } else {
                    com.chad.library.adapter.base.a c3 = MyDateActivity.this.c();
                    Intrinsics.checkExpressionValueIsNotNull(parseArray, "parseArray");
                    c3.a((Collection) parseArray);
                }
            } else {
                ToastUtils.c(result.getMessage(), new Object[0]);
            }
            MyDateActivity.this.setStatusComplete();
            XRefreshLayout xRefreshLayout2 = (XRefreshLayout) MyDateActivity.this.a(R.id.refreshLayout);
            if (xRefreshLayout2 != null) {
                xRefreshLayout2.b();
            }
            XRefreshLayout xRefreshLayout3 = (XRefreshLayout) MyDateActivity.this.a(R.id.refreshLayout);
            if (xRefreshLayout3 != null) {
                xRefreshLayout3.g();
            }
        }
    }

    /* compiled from: MyDateActivity.kt */
    /* loaded from: classes2.dex */
    public static final class f extends com.niming.weipa.e.a {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ MyFloorListModel f8950b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef f8951c;

        f(MyFloorListModel myFloorListModel, Ref.ObjectRef objectRef) {
            this.f8950b = myFloorListModel;
            this.f8951c = objectRef;
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                this.f8950b.setStatus(Integer.parseInt((String) this.f8951c.element));
                if (this.f8950b.getStatus() == 1) {
                    this.f8950b.setStatus_text("已上架");
                } else {
                    this.f8950b.setStatus_text("未上架");
                }
                MyDateActivity.this.c().notifyDataSetChanged();
                return;
            }
            ToastUtils.c(result.getMessage(), new Object[0]);
        }
    }

    /* compiled from: MyDateActivity.kt */
    /* loaded from: classes2.dex */
    public static final class g implements h.a {
        g() {
        }

        @Override // com.niming.weipa.ui.profile.widget.h.a
        public void a(@NotNull MyFloorListModel data, int i) {
            Intrinsics.checkParameterIsNotNull(data, "data");
            MyDateActivity.this.b(data);
        }

        @Override // com.niming.weipa.ui.profile.widget.h.a
        public void b(@NotNull MyFloorListModel data, int i) {
            Intrinsics.checkParameterIsNotNull(data, "data");
            UserInfo2 userInfo2 = MyDateActivity.this.getUserInfo2();
            Intrinsics.checkExpressionValueIsNotNull(userInfo2, "userInfo2");
            if (userInfo2.getIs_user_auth() == 1) {
                MyDateActivity.this.a(data, i);
            } else {
                ToastUtils.c("认证用户才能操作呢", new Object[0]);
            }
        }

        @Override // com.niming.weipa.ui.profile.widget.h.a
        public void c(@NotNull MyFloorListModel data, int i) {
            Intrinsics.checkParameterIsNotNull(data, "data");
            if (data.getCheck() == -1) {
                PublishFloorModel publishFloorModel = data.getPublishFloorModel();
                PublishPaDateActivity.a aVar = PublishPaDateActivity.J0;
                Activity activity = ((com.niming.framework.base.BaseActivity) MyDateActivity.this).activity;
                Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                PublishPaDateActivity.a.a(aVar, activity, publishFloorModel, false, true, 4, null);
                return;
            }
            MyDateActivity.this.b(data.getId());
        }

        @Override // com.niming.weipa.ui.profile.widget.h.a
        public void d(@NotNull MyFloorListModel data, int i) {
            Intrinsics.checkParameterIsNotNull(data, "data");
            if (data.getCheck() == 1) {
                LouFengDetailActivity2.a aVar = LouFengDetailActivity2.y0;
                Activity activity = ((com.niming.framework.base.BaseActivity) MyDateActivity.this).activity;
                Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                String user_code = data.getUser_code();
                Intrinsics.checkExpressionValueIsNotNull(user_code, "data.user_code");
                aVar.a(activity, user_code);
                return;
            }
            ToastUtils.c("审核通过后才可查看", new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MyDateActivity.kt */
    /* loaded from: classes2.dex */
    public static final class h implements com.scwang.smartrefresh.layout.c.d {
        h() {
        }

        @Override // com.scwang.smartrefresh.layout.c.d
        public final void a(@NotNull com.scwang.smartrefresh.layout.b.j it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            ((BaseActivity) MyDateActivity.this).currentPage = 1;
            MyDateActivity.this.h();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MyDateActivity.kt */
    /* loaded from: classes2.dex */
    public static final class i implements com.scwang.smartrefresh.layout.c.b {
        i() {
        }

        @Override // com.scwang.smartrefresh.layout.c.b
        public final void b(@NotNull com.scwang.smartrefresh.layout.b.j it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            ((BaseActivity) MyDateActivity.this).currentPage++;
            MyDateActivity.this.h();
        }
    }

    /* compiled from: MyDateActivity.kt */
    /* loaded from: classes2.dex */
    static final class j extends Lambda implements Function1<TextView, Unit> {
        j() {
            super(1);
        }

        public final void a(TextView textView) {
            UserInfo2 userInfo2 = MyDateActivity.this.getUserInfo2();
            Intrinsics.checkExpressionValueIsNotNull(userInfo2, "userInfo2");
            if (userInfo2.getIs_user_auth() == 1) {
                PublishPaDateActivity.a aVar = PublishPaDateActivity.J0;
                Activity activity = ((com.niming.framework.base.BaseActivity) MyDateActivity.this).activity;
                Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                PublishPaDateActivity.a.a(aVar, activity, null, false, false, 14, null);
                return;
            }
            MyDateActivity.this.m();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TextView textView) {
            a(textView);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: MyDateActivity.kt */
    /* loaded from: classes2.dex */
    public static final class k implements AlterDialogFragment.b {
        k() {
        }

        @Override // com.niming.weipa.notice.AlterDialogFragment.b
        public void a() {
        }

        @Override // com.niming.weipa.notice.AlterDialogFragment.b
        public void b() {
            FeedbackReplyActivity.a(((com.niming.framework.base.BaseActivity) MyDateActivity.this).activity);
        }
    }

    /* compiled from: MyDateActivity.kt */
    /* loaded from: classes2.dex */
    public static final class l implements AlterDialogFragment.b {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ MyFloorListModel f8955b;

        l(MyFloorListModel myFloorListModel) {
            this.f8955b = myFloorListModel;
        }

        @Override // com.niming.weipa.notice.AlterDialogFragment.b
        public void a() {
        }

        @Override // com.niming.weipa.notice.AlterDialogFragment.b
        public void b() {
            if (this.f8955b.getCheck() == -1) {
                MyDateActivity.this.a(this.f8955b);
            } else {
                MyDateActivity.this.c(String.valueOf(this.f8955b.getId()));
            }
        }
    }

    @JvmStatic
    public static final void a(@NotNull Context context) {
        r0.a(context);
    }

    private final void g() {
        com.niming.weipa.e.c.b().c(new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h() {
        com.niming.weipa.e.c.b().h(((BaseActivity) this).currentPage, new e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i() {
        ArrayList<PublishFloorModel> publishFloorModelListList = PublishDateDao.INSTANCE.getPublishFloorModelListList();
        CollectionsKt___CollectionsJvmKt.reverse(publishFloorModelListList);
        ArrayList a2 = com.niming.weipa.utils.j.a(new MyFloorListModel[0]);
        for (PublishFloorModel publishFloorModel : publishFloorModelListList) {
            MyFloorListModel myFloorListModel = new MyFloorListModel();
            myFloorListModel.publishFloorModelAdapter(publishFloorModel, myFloorListModel);
            myFloorListModel.setPublishFloorModel(publishFloorModel);
            a2.add(myFloorListModel);
        }
        if (a2.size() > 0) {
            this.o0.a(0, (Collection) a2);
        }
    }

    private final void j() {
        View inflate = LayoutInflater.from(this.activity).inflate(com.wechat.zeroone_twenty_five_0125.R.layout.view_header_my_date, (ViewGroup) null);
        RecyclerView authorityRecyclerView = (RecyclerView) inflate.findViewById(com.wechat.zeroone_twenty_five_0125.R.id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(authorityRecyclerView, "authorityRecyclerView");
        authorityRecyclerView.setLayoutManager(new GridLayoutManager(this.activity, 2));
        authorityRecyclerView.setAdapter(this.p0);
        com.niming.weipa.widget.f fVar = new com.niming.weipa.widget.f(z0.a(22.0f));
        fVar.b(false);
        fVar.d(true);
        authorityRecyclerView.addItemDecoration(fVar);
        this.p0.a(FloorAuthority.class, new com.niming.weipa.ui.profile.widget.a(), (i.f) null);
        ImageView imageView = (ImageView) inflate.findViewById(com.wechat.zeroone_twenty_five_0125.R.id.ivIsAttest);
        UserInfo2 userInfo2 = getUserInfo2();
        Intrinsics.checkExpressionValueIsNotNull(userInfo2, "userInfo2");
        if (userInfo2.getIs_user_auth() == 1) {
            imageView.setImageResource(com.wechat.zeroone_twenty_five_0125.R.drawable.bg_date_is_attest);
        } else {
            imageView.setImageResource(com.wechat.zeroone_twenty_five_0125.R.drawable.bg_date_unattest);
        }
        com.chad.library.adapter.base.a aVar = this.o0;
        Intrinsics.checkExpressionValueIsNotNull(inflate, "inflate");
        BaseQuickAdapter.b(aVar, inflate, 0, 0, 6, null);
    }

    private final void k() {
        RecyclerView recyclerView = (RecyclerView) a(R.id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "recyclerView");
        recyclerView.setAdapter(this.o0);
        RecyclerView recyclerView2 = (RecyclerView) a(R.id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView2, "recyclerView");
        recyclerView2.setLayoutManager(new LinearLayoutManager(this.activity));
        com.niming.weipa.ui.profile.widget.h hVar = new com.niming.weipa.ui.profile.widget.h();
        hVar.a(new g());
        this.o0.a(MyFloorListModel.class, hVar, (i.f) null);
        this.o0.a(String.class, new com.niming.weipa.ui.profile.widget.c(), (i.f) null);
        j();
    }

    private final void l() {
        ((XRefreshLayout) a(R.id.refreshLayout)).a((com.scwang.smartrefresh.layout.c.d) new h());
        ((XRefreshLayout) a(R.id.refreshLayout)).a((com.scwang.smartrefresh.layout.c.b) new i());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m() {
        AlterDialogFragment.z0.a("通过官方认证后可发布约啪信息，快去联系客服认证吧", "立即认证", "取消").b(new k()).show(getSupportFragmentManager(), "AlterDialogFragment");
    }

    public View a(int i2) {
        if (this.q0 == null) {
            this.q0 = new HashMap();
        }
        View view = (View) this.q0.get(Integer.valueOf(i2));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i2);
        this.q0.put(Integer.valueOf(i2), findViewById);
        return findViewById;
    }

    public void b() {
        HashMap hashMap = this.q0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.e
    public int getViewRes() {
        return com.wechat.zeroone_twenty_five_0125.R.layout.activity_title_refresh;
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.e
    public void initView(@Nullable Bundle bundle) {
        super.initView(bundle);
        initTitle((TitleView) a(R.id.titleView), "我的约啪");
        k();
        l();
        g();
        com.niming.weipa.utils.i.a((TextView) a(R.id.tvPublish), 0L, new j(), 1, null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onNewIntent(@Nullable Intent intent) {
        super.onNewIntent(intent);
        LogUtils.b("onNewIntent");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.weipa.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        LogUtils.b("onResume");
        h();
    }

    @NotNull
    public final com.chad.library.adapter.base.a c() {
        return this.o0;
    }

    @NotNull
    public final com.chad.library.adapter.base.a d() {
        return this.p0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(String str) {
        com.niming.weipa.e.c.b().g(str, new c(str));
    }

    public final void b(@NotNull com.chad.library.adapter.base.a aVar) {
        Intrinsics.checkParameterIsNotNull(aVar, "<set-?>");
        this.p0 = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(MyFloorListModel myFloorListModel) {
        AlterDialogFragment b2 = AlterDialogFragment.z0.a("确定要删除吗", "删除", "取消").b(new l(myFloorListModel));
        androidx.fragment.app.g supportFragmentManager = getSupportFragmentManager();
        if (supportFragmentManager == null) {
            Intrinsics.throwNpe();
        }
        b2.show(supportFragmentManager, "AlterDialogFragment");
    }

    public final void a(@NotNull com.chad.library.adapter.base.a aVar) {
        Intrinsics.checkParameterIsNotNull(aVar, "<set-?>");
        this.o0 = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void a(MyFloorListModel myFloorListModel, int i2) {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        objectRef.element = myFloorListModel.getStatus() == 1 ? "0" : "1";
        com.niming.weipa.e.c.b().b((String) objectRef.element, String.valueOf(myFloorListModel.getId()), new f(myFloorListModel, objectRef));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(int i2) {
        com.niming.weipa.e.c.b().d(i2, new d());
    }

    public final void b(@NotNull String floor_id) {
        Intrinsics.checkParameterIsNotNull(floor_id, "floor_id");
        ArrayList a2 = com.niming.weipa.utils.j.a(new MyFloorListModel[0]);
        for (Object obj : this.o0.getData()) {
            if (obj == null) {
                throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.model.MyFloorListModel");
            } else if (Intrinsics.areEqual(String.valueOf(((MyFloorListModel) obj).getId()), floor_id)) {
                a2.add(obj);
            }
        }
        this.o0.getData().removeAll(a2);
        this.o0.notifyDataSetChanged();
    }

    public final void a(@NotNull MyFloorListModel data) {
        Intrinsics.checkParameterIsNotNull(data, "data");
        PublishDateDao.INSTANCE.deleteByCreateTime(data.getCreateTime());
        this.o0.remove((com.chad.library.adapter.base.a) data);
        this.o0.notifyDataSetChanged();
    }
}
