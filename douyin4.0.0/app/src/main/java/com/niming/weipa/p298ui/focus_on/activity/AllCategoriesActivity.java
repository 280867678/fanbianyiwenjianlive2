package com.niming.weipa.p298ui.focus_on.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.p298ui.focus_on.AllCategoriesFragment;
import com.wechat.gogogo_0423.R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: AllCategoriesActivity.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\u0012\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¨\u0006\n"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/activity/AllCategoriesActivity;", "Lcom/niming/weipa/base/BaseActivity;", "()V", "getViewRes", "", "initView", "", "savedInstanceState", "Landroid/os/Bundle;", "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.activity.AllCategoriesActivity */
/* loaded from: classes2.dex */
public final class AllCategoriesActivity extends BaseActivity {

    /* renamed from: a */
    public static final C5495a f29916a = new C5495a(null);

    /* renamed from: b */
    private HashMap f29917b;

    /* renamed from: a */
    public View m10450a(int i) {
        if (this.f29917b == null) {
            this.f29917b = new HashMap();
        }
        View view = (View) this.f29917b.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f29917b.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: a */
    public void m10451a() {
        HashMap hashMap = this.f29917b;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.IActivity
    public int getViewRes() {
        return R.layout.activity_all_categories;
    }

    /* compiled from: AllCategoriesActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/activity/AllCategoriesActivity$Companion;", "", "()V", TtmlNode.f19458L, "", "context", "Landroid/content/Context;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.activity.AllCategoriesActivity$a */
    /* loaded from: classes2.dex */
    public static final class C5495a {
        private C5495a() {
        }

        public /* synthetic */ C5495a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final void m10449a(@NotNull Context context) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            context.startActivity(new Intent(context, AllCategoriesActivity.class));
        }
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void initView(@Nullable Bundle bundle) {
        super.initView(bundle);
        AllCategoriesFragment a = AllCategoriesFragment.f29830z.m10546a(true);
        getSupportFragmentManager().mo37677a().m37528a(R.id.fl_content, a, a.getClass().getSimpleName()).mo37503h();
    }
}
