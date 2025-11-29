package com.niming.weipa.p298ui.profile.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alipay.sdk.util.C1708j;
import com.alipay.sdk.widget.C1721d;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.SizeUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.chad.library.adapter.base.BaseBinderAdapter;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.JSONUtil;
import com.niming.framework.widget.TitleView;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.C5205R;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.FloorAuthority;
import com.niming.weipa.model.LouFengDetailModel;
import com.niming.weipa.model.MyFloorListModel;
import com.niming.weipa.model.PublishFloorModel;
import com.niming.weipa.model.UserInfo2;
import com.niming.weipa.notice.AlterDialogFragment;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p297db.PublishDateDao;
import com.niming.weipa.p298ui.feedback.FeedbackReplyActivity;
import com.niming.weipa.p298ui.focus_on.activity.LouFengDetailActivity2;
import com.niming.weipa.p298ui.profile.widget.AuthorityViewBind;
import com.niming.weipa.p298ui.profile.widget.EmptyBindView;
import com.niming.weipa.p298ui.profile.widget.MyDateItemBindView;
import com.niming.weipa.p298ui.publish.PublishPaDateActivity;
import com.niming.weipa.utils.C6545i;
import com.niming.weipa.utils.CommonExt;
import com.niming.weipa.widget.SpaceViewItemLine;
import com.scwang.smartrefresh.layout.p317a.RefreshLayout;
import com.scwang.smartrefresh.layout.p318b.AbstractC6691b;
import com.scwang.smartrefresh.layout.p318b.OnRefreshListener;
import com.wechat.gogogo_0423.R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: MyDateActivity.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 )2\u00020\u0001:\u0001)B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0012J\b\u0010\u0013\u001a\u00020\rH\u0002J\u0010\u0010\u0014\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0010\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\b\u0010\u0018\u001a\u00020\rH\u0002J\u0018\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u0017H\u0002J\b\u0010\u001b\u001a\u00020\u0017H\u0016J\b\u0010\u001c\u001a\u00020\rH\u0002J\b\u0010\u001d\u001a\u00020\rH\u0002J\b\u0010\u001e\u001a\u00020\rH\u0002J\b\u0010\u001f\u001a\u00020\rH\u0002J\u0012\u0010 \u001a\u00020\r2\b\u0010!\u001a\u0004\u0018\u00010\"H\u0016J\u0012\u0010#\u001a\u00020\r2\b\u0010$\u001a\u0004\u0018\u00010%H\u0014J\b\u0010&\u001a\u00020\rH\u0014J\b\u0010'\u001a\u00020\rH\u0002J\u0010\u0010(\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\b¨\u0006*"}, m3940d2 = {"Lcom/niming/weipa/ui/profile/activity/MyDateActivity;", "Lcom/niming/weipa/base/BaseActivity;", "()V", "adapter", "Lcom/chad/library/adapter/base/BaseBinderAdapter;", "getAdapter", "()Lcom/chad/library/adapter/base/BaseBinderAdapter;", "setAdapter", "(Lcom/chad/library/adapter/base/BaseBinderAdapter;)V", "authorityAdapter", "getAuthorityAdapter", "setAuthorityAdapter", "deleteFloor", "", "floor_id", "", "deleteLocalFloor", "data", "Lcom/niming/weipa/model/MyFloorListModel;", "floorAuthority", "floorDeleteInfo", "floorInfo", "id", "", "floorListMy", "floorSetStatus", "position", "getViewRes", "initDraftLoufeng", "initHeader", "initRecyclerView", "initRefreshLayout", "initView", "savedInstanceState", "Landroid/os/Bundle;", "onNewIntent", "intent", "Landroid/content/Intent;", "onResume", "showCheckVipAlterDialog", "showDeleteAlter", "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.profile.activity.MyDateActivity */
/* loaded from: classes2.dex */
public final class MyDateActivity extends BaseActivity {

    /* renamed from: a */
    public static final C6001a f31255a = new C6001a(null);
    @NotNull

    /* renamed from: b */
    private BaseBinderAdapter f31256b = new BaseBinderAdapter(null, 1, null);
    @NotNull

    /* renamed from: c */
    private BaseBinderAdapter f31257c = new BaseBinderAdapter(null, 1, null);

    /* renamed from: d */
    private HashMap f31258d;

    @JvmStatic
    /* renamed from: a */
    public static final void m8463a(@NotNull Context context) {
        f31255a.m8434a(context);
    }

    /* renamed from: a */
    public View m8464a(int i) {
        if (this.f31258d == null) {
            this.f31258d = new HashMap();
        }
        View view = (View) this.f31258d.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f31258d.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: c */
    public void m8445c() {
        HashMap hashMap = this.f31258d;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.IActivity
    public int getViewRes() {
        return R.layout.activity_title_refresh;
    }

    /* compiled from: MyDateActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.activity.MyDateActivity$j */
    /* loaded from: classes2.dex */
    static final class C6010j extends Lambda implements Function1<TextView, Unit> {
        C6010j() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(TextView textView) {
            m8433a(textView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m8433a(TextView textView) {
            UserInfo2 userInfo2 = MyDateActivity.this.getUserInfo2();
            Intrinsics.checkExpressionValueIsNotNull(userInfo2, "userInfo2");
            if (userInfo2.getIs_user_auth() == 1) {
                PublishPaDateActivity.C6210a aVar = PublishPaDateActivity.f31749c;
                Activity activity = MyDateActivity.this.activity;
                Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                PublishPaDateActivity.C6210a.m7640a(aVar, activity, null, false, false, 14, null);
                return;
            }
            MyDateActivity.this.m8443d();
        }
    }

    @NotNull
    /* renamed from: a */
    public final BaseBinderAdapter m8465a() {
        return this.f31256b;
    }

    /* renamed from: a */
    public final void m8462a(@NotNull BaseBinderAdapter aVar) {
        Intrinsics.checkParameterIsNotNull(aVar, "<set-?>");
        this.f31256b = aVar;
    }

    @NotNull
    /* renamed from: b */
    public final BaseBinderAdapter m8452b() {
        return this.f31257c;
    }

    /* renamed from: b */
    public final void m8450b(@NotNull BaseBinderAdapter aVar) {
        Intrinsics.checkParameterIsNotNull(aVar, "<set-?>");
        this.f31257c = aVar;
    }

    /* compiled from: MyDateActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, m3940d2 = {"Lcom/niming/weipa/ui/profile/activity/MyDateActivity$Companion;", "", "()V", TtmlNode.f19458L, "", "context", "Landroid/content/Context;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.activity.MyDateActivity$a */
    /* loaded from: classes2.dex */
    public static final class C6001a {
        private C6001a() {
        }

        public /* synthetic */ C6001a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        /* renamed from: a */
        public final void m8434a(@NotNull Context context) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            context.startActivity(new Intent(context, MyDateActivity.class));
        }
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void initView(@Nullable Bundle bundle) {
        super.initView(bundle);
        initTitle((TitleView) m8464a(C5205R.C5207id.titleView), "我的约啪");
        m8438g();
        m8439f();
        m8436i();
        C6545i.m6557a((TextView) m8464a(C5205R.C5207id.tvPublish), 0L, new C6010j(), 1, null);
    }

    /* compiled from: MyDateActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016¨\u0006\u0005"}, m3940d2 = {"com/niming/weipa/ui/profile/activity/MyDateActivity$showCheckVipAlterDialog$1", "Lcom/niming/weipa/notice/AlterDialogFragment$OnAlterClickListener;", "onCancelClick", "", "onMakeSureClick", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.activity.MyDateActivity$k */
    /* loaded from: classes2.dex */
    public static final class C6011k implements AlterDialogFragment.AbstractC5261b {
        @Override // com.niming.weipa.notice.AlterDialogFragment.AbstractC5261b
        /* renamed from: b */
        public void mo6424b() {
        }

        C6011k() {
        }

        @Override // com.niming.weipa.notice.AlterDialogFragment.AbstractC5261b
        /* renamed from: a */
        public void mo6425a() {
            FeedbackReplyActivity.m10755a(MyDateActivity.this.activity);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public final void m8443d() {
        AlterDialogFragment.f29350e.m11122a("通过官方认证后可发布约啪信息，快去联系客服认证吧", "立即认证", "取消").m11137b(new C6011k()).show(getSupportFragmentManager(), "AlterDialogFragment");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onNewIntent(@Nullable Intent intent) {
        super.onNewIntent(intent);
        LogUtils.m31413b("onNewIntent");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.weipa.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        LogUtils.m31413b("onResume");
        m8435j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public final void m8441e() {
        ArrayList<PublishFloorModel> publishFloorModelListList = PublishDateDao.INSTANCE.getPublishFloorModelListList();
        CollectionsKt.reverse(publishFloorModelListList);
        ArrayList a = CommonExt.m6539a(new MyFloorListModel[0]);
        for (PublishFloorModel publishFloorModel : publishFloorModelListList) {
            MyFloorListModel myFloorListModel = new MyFloorListModel();
            myFloorListModel.publishFloorModelAdapter(publishFloorModel, myFloorListModel);
            myFloorListModel.setPublishFloorModel(publishFloorModel);
            a.add(myFloorListModel);
        }
        if (a.size() > 0) {
            this.f31256b.mo27116a(0, (Collection) a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MyDateActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", C1721d.f11583g}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.activity.MyDateActivity$h */
    /* loaded from: classes2.dex */
    public static final class C6008h implements OnRefreshListener {
        C6008h() {
        }

        @Override // com.scwang.smartrefresh.layout.p318b.OnRefreshListener
        /* renamed from: a_ */
        public final void mo5809a_(@NotNull RefreshLayout it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            MyDateActivity.this.currentPage = 1;
            MyDateActivity.this.m8435j();
        }
    }

    /* renamed from: f */
    private final void m8439f() {
        ((XRefreshLayout) m8464a(C5205R.C5207id.refreshLayout)).mo5849b(new C6008h());
        ((XRefreshLayout) m8464a(C5205R.C5207id.refreshLayout)).mo5851b(new C6009i());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MyDateActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", "onLoadMore"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.activity.MyDateActivity$i */
    /* loaded from: classes2.dex */
    public static final class C6009i implements AbstractC6691b {
        C6009i() {
        }

        @Override // com.scwang.smartrefresh.layout.p318b.AbstractC6691b
        /* renamed from: a */
        public final void mo5810a(@NotNull RefreshLayout it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            MyDateActivity.this.currentPage++;
            MyDateActivity.this.m8435j();
        }
    }

    /* renamed from: g */
    private final void m8438g() {
        RecyclerView recyclerView = (RecyclerView) m8464a(C5205R.C5207id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "recyclerView");
        recyclerView.setAdapter(this.f31256b);
        RecyclerView recyclerView2 = (RecyclerView) m8464a(C5205R.C5207id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView2, "recyclerView");
        recyclerView2.setLayoutManager(new LinearLayoutManager(this.activity));
        MyDateItemBindView hVar = new MyDateItemBindView();
        hVar.m7872a(new C6007g());
        DiffUtil.AbstractC1018e eVar = null;
        this.f31256b.m27167a(MyFloorListModel.class, hVar, eVar);
        this.f31256b.m27167a(String.class, new EmptyBindView(), eVar);
        m8437h();
    }

    /* compiled from: MyDateActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0018\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0018\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\u000b"}, m3940d2 = {"com/niming/weipa/ui/profile/activity/MyDateActivity$initRecyclerView$1", "Lcom/niming/weipa/ui/profile/widget/MyDateItemBindView$OnItemClickListener;", "onDeleteClick", "", "data", "Lcom/niming/weipa/model/MyFloorListModel;", "position", "", "onEditClick", "onSwitchStateClick", "onViewClick", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.activity.MyDateActivity$g */
    /* loaded from: classes2.dex */
    public static final class C6007g implements MyDateItemBindView.AbstractC6159a {
        C6007g() {
        }

        @Override // com.niming.weipa.p298ui.profile.widget.MyDateItemBindView.AbstractC6159a
        /* renamed from: a */
        public void mo7871a(@NotNull MyFloorListModel data, int i) {
            Intrinsics.checkParameterIsNotNull(data, "data");
            if (data.getCheck() == 1) {
                LouFengDetailActivity2.C5527a aVar = LouFengDetailActivity2.f29968a;
                Activity activity = MyDateActivity.this.activity;
                Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                String user_code = data.getUser_code();
                Intrinsics.checkExpressionValueIsNotNull(user_code, "data.user_code");
                aVar.m10290a(activity, user_code);
                return;
            }
            ToastUtils.m30052a("审核通过后才可查看", new Object[0]);
        }

        @Override // com.niming.weipa.p298ui.profile.widget.MyDateItemBindView.AbstractC6159a
        /* renamed from: b */
        public void mo7870b(@NotNull MyFloorListModel data, int i) {
            Intrinsics.checkParameterIsNotNull(data, "data");
            if (data.getCheck() == -1) {
                PublishFloorModel publishFloorModel = data.getPublishFloorModel();
                PublishPaDateActivity.C6210a aVar = PublishPaDateActivity.f31749c;
                Activity activity = MyDateActivity.this.activity;
                Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                PublishPaDateActivity.C6210a.m7640a(aVar, activity, publishFloorModel, false, true, 4, null);
                return;
            }
            MyDateActivity.this.m8451b(data.getId());
        }

        @Override // com.niming.weipa.p298ui.profile.widget.MyDateItemBindView.AbstractC6159a
        /* renamed from: c */
        public void mo7869c(@NotNull MyFloorListModel data, int i) {
            Intrinsics.checkParameterIsNotNull(data, "data");
            MyDateActivity.this.m8449b(data);
        }

        @Override // com.niming.weipa.p298ui.profile.widget.MyDateItemBindView.AbstractC6159a
        /* renamed from: d */
        public void mo7868d(@NotNull MyFloorListModel data, int i) {
            Intrinsics.checkParameterIsNotNull(data, "data");
            UserInfo2 userInfo2 = MyDateActivity.this.getUserInfo2();
            Intrinsics.checkExpressionValueIsNotNull(userInfo2, "userInfo2");
            if (userInfo2.getIs_user_auth() == 1) {
                MyDateActivity.this.m8460a(data, i);
            } else {
                ToastUtils.m30052a("认证用户才能操作呢", new Object[0]);
            }
        }
    }

    /* renamed from: h */
    private final void m8437h() {
        View inflate = LayoutInflater.from(this.activity).inflate(R.layout.view_header_my_date, (ViewGroup) null);
        RecyclerView authorityRecyclerView = (RecyclerView) inflate.findViewById(R.id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(authorityRecyclerView, "authorityRecyclerView");
        authorityRecyclerView.setLayoutManager(new GridLayoutManager(this.activity, 2));
        authorityRecyclerView.setAdapter(this.f31257c);
        SpaceViewItemLine fVar = new SpaceViewItemLine(SizeUtils.m30309a(22.0f));
        fVar.m6066a(false);
        fVar.m6065b(true);
        authorityRecyclerView.addItemDecoration(fVar);
        this.f31257c.m27167a(FloorAuthority.class, new AuthorityViewBind(), (DiffUtil.AbstractC1018e) null);
        ImageView imageView = (ImageView) inflate.findViewById(R.id.ivIsAttest);
        UserInfo2 userInfo2 = getUserInfo2();
        Intrinsics.checkExpressionValueIsNotNull(userInfo2, "userInfo2");
        if (userInfo2.getIs_user_auth() == 1) {
            imageView.setImageResource(R.drawable.bg_date_is_attest);
        } else {
            imageView.setImageResource(R.drawable.bg_date_unattest);
        }
        BaseBinderAdapter aVar = this.f31256b;
        Intrinsics.checkExpressionValueIsNotNull(inflate, "inflate");
        BaseQuickAdapter.m27259a(aVar, inflate, 0, 0, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public final void m8449b(MyFloorListModel myFloorListModel) {
        AlterDialogFragment b = AlterDialogFragment.f29350e.m11122a("确定要删除吗", "删除", "取消").m11137b(new C6012l(myFloorListModel));
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        if (supportFragmentManager == null) {
            Intrinsics.throwNpe();
        }
        b.show(supportFragmentManager, "AlterDialogFragment");
    }

    /* compiled from: MyDateActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016¨\u0006\u0005"}, m3940d2 = {"com/niming/weipa/ui/profile/activity/MyDateActivity$showDeleteAlter$1", "Lcom/niming/weipa/notice/AlterDialogFragment$OnAlterClickListener;", "onCancelClick", "", "onMakeSureClick", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.activity.MyDateActivity$l */
    /* loaded from: classes2.dex */
    public static final class C6012l implements AlterDialogFragment.AbstractC5261b {

        /* renamed from: b */
        final /* synthetic */ MyFloorListModel f31272b;

        @Override // com.niming.weipa.notice.AlterDialogFragment.AbstractC5261b
        /* renamed from: b */
        public void mo6424b() {
        }

        C6012l(MyFloorListModel myFloorListModel) {
            this.f31272b = myFloorListModel;
        }

        @Override // com.niming.weipa.notice.AlterDialogFragment.AbstractC5261b
        /* renamed from: a */
        public void mo6425a() {
            if (this.f31272b.getCheck() == -1) {
                MyDateActivity.this.m8461a(this.f31272b);
            } else {
                MyDateActivity.this.m8446b(String.valueOf(this.f31272b.getId()));
            }
        }
    }

    /* compiled from: MyDateActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/profile/activity/MyDateActivity$floorAuthority$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.activity.MyDateActivity$b */
    /* loaded from: classes2.dex */
    public static final class C6002b extends AbsHttpCallback {
        C6002b() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List parseArray = JSONUtil.m12168b(result.getData(), FloorAuthority.class);
                MyDateActivity.this.m8452b().m27247b().clear();
                BaseBinderAdapter b = MyDateActivity.this.m8452b();
                Intrinsics.checkExpressionValueIsNotNull(parseArray, "parseArray");
                b.mo27079b((Collection) parseArray);
                return;
            }
            ToastUtils.m30052a(result.getMessage(), new Object[0]);
        }
    }

    /* renamed from: i */
    private final void m8436i() {
        HttpHelper2.m11293a().m11228d(new C6002b());
    }

    /* compiled from: MyDateActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/profile/activity/MyDateActivity$floorInfo$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.activity.MyDateActivity$d */
    /* loaded from: classes2.dex */
    public static final class C6004d extends AbsHttpCallback {
        C6004d() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            MyDateActivity.this.setStatusComplete();
            if (result.isOk()) {
                PublishFloorModel publishFloorModel = new PublishFloorModel((LouFengDetailModel) JSONUtil.m12169a(result.getData(), LouFengDetailModel.class));
                PublishPaDateActivity.C6210a aVar = PublishPaDateActivity.f31749c;
                Activity activity = MyDateActivity.this.activity;
                Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                PublishPaDateActivity.C6210a.m7640a(aVar, activity, publishFloorModel, true, false, 8, null);
                return;
            }
            ToastUtils.m30052a(result.getMessage(), new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public final void m8451b(int i) {
        HttpHelper2.m11293a().m11145z(i, new C6004d());
    }

    /* compiled from: MyDateActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/profile/activity/MyDateActivity$floorListMy$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.activity.MyDateActivity$e */
    /* loaded from: classes2.dex */
    public static final class C6005e extends AbsHttpCallback {
        C6005e() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            boolean z = false;
            if (result.isOk()) {
                List parseArray = JSONUtil.m12168b(result.getDataStr("data"), MyFloorListModel.class);
                XRefreshLayout xRefreshLayout = (XRefreshLayout) MyDateActivity.this.m8464a(C5205R.C5207id.refreshLayout);
                if (xRefreshLayout != null) {
                    if (parseArray.size() >= 15) {
                        z = true;
                    }
                    xRefreshLayout.mo5865N(z);
                }
                if (parseArray.isEmpty()) {
                    if (MyDateActivity.this.currentPage != 1) {
                        MyDateActivity myDateActivity = MyDateActivity.this;
                        myDateActivity.currentPage--;
                    } else if (PublishDateDao.INSTANCE.getPublishFloorModelListList().size() > 0) {
                        MyDateActivity.this.m8465a().m27247b().clear();
                        MyDateActivity.this.m8441e();
                    } else {
                        MyDateActivity.this.m8465a().mo27095a((BaseBinderAdapter) "暂无约啪信息");
                    }
                } else if (MyDateActivity.this.currentPage == 1) {
                    MyDateActivity.this.m8465a().m27247b().clear();
                    MyDateActivity.this.m8441e();
                    BaseBinderAdapter a = MyDateActivity.this.m8465a();
                    Intrinsics.checkExpressionValueIsNotNull(parseArray, "parseArray");
                    a.mo27079b((Collection) parseArray);
                } else {
                    BaseBinderAdapter a2 = MyDateActivity.this.m8465a();
                    Intrinsics.checkExpressionValueIsNotNull(parseArray, "parseArray");
                    a2.mo27079b((Collection) parseArray);
                }
            } else {
                ToastUtils.m30052a(result.getMessage(), new Object[0]);
            }
            MyDateActivity.this.setStatusComplete();
            XRefreshLayout xRefreshLayout2 = (XRefreshLayout) MyDateActivity.this.m8464a(C5205R.C5207id.refreshLayout);
            if (xRefreshLayout2 != null) {
                xRefreshLayout2.mo5828p();
            }
            XRefreshLayout xRefreshLayout3 = (XRefreshLayout) MyDateActivity.this.m8464a(C5205R.C5207id.refreshLayout);
            if (xRefreshLayout3 != null) {
                xRefreshLayout3.mo5826q();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public final void m8435j() {
        HttpHelper2.m11293a().m11295O(this.currentPage, new C6005e());
    }

    /* compiled from: MyDateActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/profile/activity/MyDateActivity$floorDeleteInfo$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.activity.MyDateActivity$c */
    /* loaded from: classes2.dex */
    public static final class C6003c extends AbsHttpCallback {

        /* renamed from: b */
        final /* synthetic */ String f31261b;

        C6003c(String str) {
            this.f31261b = str;
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                MyDateActivity.this.m8453a(this.f31261b);
            } else {
                ToastUtils.m30052a(result.getMessage(), new Object[0]);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public final void m8446b(String str) {
        HttpHelper2.m11293a().m11155u(str, new C6003c(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public final void m8460a(MyFloorListModel myFloorListModel, int i) {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        objectRef.element = myFloorListModel.getStatus() == 1 ? "0" : "1";
        HttpHelper2.m11293a().m11216e((String) objectRef.element, String.valueOf(myFloorListModel.getId()), new C6006f(myFloorListModel, objectRef));
    }

    /* compiled from: MyDateActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/profile/activity/MyDateActivity$floorSetStatus$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.activity.MyDateActivity$f */
    /* loaded from: classes2.dex */
    public static final class C6006f extends AbsHttpCallback {

        /* renamed from: b */
        final /* synthetic */ MyFloorListModel f31265b;

        /* renamed from: c */
        final /* synthetic */ Ref.ObjectRef f31266c;

        C6006f(MyFloorListModel myFloorListModel, Ref.ObjectRef objectRef) {
            this.f31265b = myFloorListModel;
            this.f31266c = objectRef;
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                this.f31265b.setStatus(Integer.parseInt((String) this.f31266c.element));
                if (this.f31265b.getStatus() == 1) {
                    this.f31265b.setStatus_text("已上架");
                } else {
                    this.f31265b.setStatus_text("未上架");
                }
                MyDateActivity.this.m8465a().notifyDataSetChanged();
                return;
            }
            ToastUtils.m30052a(result.getMessage(), new Object[0]);
        }
    }

    /* renamed from: a */
    public final void m8453a(@NotNull String floor_id) {
        Intrinsics.checkParameterIsNotNull(floor_id, "floor_id");
        ArrayList a = CommonExt.m6539a(new MyFloorListModel[0]);
        for (Object obj : this.f31256b.m27247b()) {
            if (obj == null) {
                throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.model.MyFloorListModel");
            } else if (Intrinsics.areEqual(String.valueOf(((MyFloorListModel) obj).getId()), floor_id)) {
                a.add(obj);
            }
        }
        this.f31256b.m27247b().removeAll(a);
        this.f31256b.notifyDataSetChanged();
    }

    /* renamed from: a */
    public final void m8461a(@NotNull MyFloorListModel data) {
        Intrinsics.checkParameterIsNotNull(data, "data");
        PublishDateDao.INSTANCE.deleteByCreateTime(data.getCreateTime());
        this.f31256b.m27228c((BaseBinderAdapter) data);
        this.f31256b.notifyDataSetChanged();
    }
}
