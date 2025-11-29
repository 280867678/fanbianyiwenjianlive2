package com.hex.wanshiwu.v2.nidongde.maomi.novel;

import android.app.Activity;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.aiyouni.sdd67.R;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.nidongde.maomi.api.MMApi;

import java.util.ArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import me.imid.swipebacklayout.lib.app.SwipeBackActivity;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import us.ljj.vip01.C5413R;

/* compiled from: MMNovelActivity.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.maomi.novel.MMNovelActivity */
/* loaded from: classes2.dex */
public final class MMNovelActivity extends SwipeBackActivity {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull

    /* renamed from: t */
    public final ArrayList<Integer> f31002t = CollectionsKt__CollectionsKt.m4210a((Object[]) new Integer[]{7, 8, 12, 13, 14, 32, 33, 34});

    /* renamed from: u */
    public FragmentStateAdapter f31003u;

    /* compiled from: MMNovelActivity.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.maomi.novel.MMNovelActivity$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final Intent m11913a(@NotNull Activity activity) {
            Intrinsics.m3923c(activity, "activity");
            return new Intent(activity, MMNovelActivity.class);
        }
    }

    public void _$_clearFindViewByIdCache() {
    }

    /* renamed from: a */
    public final void m11919a(View view, TextView textView, ImageView imageView) {
        view.setBackgroundColor(getResources().getColor(R.color.novel_tool_bar_color));
        textView.setTextColor(getResources().getColor(R.color.black));
        imageView.setImageTintList(ColorStateList.valueOf(getResources().getColor(R.color.black)));
        textView.setText("小说");
        imageView.setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.t.c.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                MMNovelActivity.m11918a(MMNovelActivity.this, view2);
            }
        });
    }

    /* renamed from: g */
    public final void m11916g() {
        this.f31003u = new FragmentStateAdapter() { // from class: com.hex.wanshiwu.v2.nidongde.maomi.novel.MMNovelActivity$initAdapter$1
            {
                super(MMNovelActivity.this);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            /* renamed from: b */
            public int mo8888b() {
                ArrayList arrayList;
                arrayList = MMNovelActivity.this.f31002t;
                return arrayList.size();
            }

            @Override // androidx.viewpager2.adapter.FragmentStateAdapter
            @NotNull
            /* renamed from: f */
            public Fragment mo9246f(int i) {
                ArrayList arrayList;
                NovelListFragment.Companion companion = NovelListFragment.f31005fa;
                arrayList = MMNovelActivity.this.f31002t;
                Object obj = arrayList.get(i);
                Intrinsics.m3926b(obj, "paths[position]");
                return companion.m11904a(((Number) obj).intValue());
            }
        };
        ViewPager2 viewPager2 = (ViewPager2) findViewById(C5413R.C5417id.novel_container);
        FragmentStateAdapter fragmentStateAdapter = this.f31003u;
        if (fragmentStateAdapter != null) {
            viewPager2.setAdapter(fragmentStateAdapter);
        } else {
            Intrinsics.m3918f("adapter");
            throw null;
        }
    }

    /* renamed from: h */
    public final void m11915h() {
        ((RadioGroup) findViewById(C5413R.C5417id.labels)).setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: c.c.a.g.c.t.c.f
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public final void onCheckedChanged(RadioGroup radioGroup, int i) {
                MMNovelActivity.m11917a(MMNovelActivity.this, radioGroup, i);
            }
        });
        ((RadioGroup) findViewById(C5413R.C5417id.labels)).check(R.id.first);
    }

    /* renamed from: i */
    public final void m11914i() {
        ((ViewPager2) findViewById(C5413R.C5417id.novel_container)).setUserInputEnabled(false);
    }

    public final void initConfigStatusBar() {
        getWindow().getDecorView().setSystemUiVisibility(8192);
        getWindow().setStatusBarColor(getColor(R.color.novel_tool_bar_color));
    }

    @Override // me.imid.swipebacklayout.lib.app.SwipeBackActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 23) {
            initConfigStatusBar();
        }
        setContentView(R.layout.activity_mm_novel);
        View app_bar = findViewById(C5413R.C5417id.app_bar);
        Intrinsics.m3926b(app_bar, "app_bar");
        TextView nav_title = (TextView) findViewById(C5413R.C5417id.nav_title);
        Intrinsics.m3926b(nav_title, "nav_title");
        ImageView nav_back = (ImageView) findViewById(C5413R.C5417id.nav_back);
        Intrinsics.m3926b(nav_back, "nav_back");
        m11919a(app_bar, nav_title, nav_back);
        MMApi.Companion companion = MMApi.f30970a;
        String a = AppConst.MaoMiConfig.m14667a();
        Intrinsics.m3926b(a, "fetchMaoMiBaseUrl()");
        companion.m11957a(a);
        m11915h();
        m11914i();
        m11916g();
    }

    /* renamed from: a */
    public static final void m11918a(MMNovelActivity this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.finish();
    }

    /* renamed from: a */
    public static final void m11917a(MMNovelActivity this$0, RadioGroup radioGroup, int i) {
        int i2;
        Intrinsics.m3923c(this$0, "this$0");
        switch (i) {
            case R.id.eight /* 2131362062 */:
                i2 = 7;
                break;
            case R.id.first /* 2131362134 */:
            default:
                i2 = 0;
                break;
            case R.id.five /* 2131362139 */:
                i2 = 4;
                break;
            case R.id.four /* 2131362146 */:
                i2 = 3;
                break;
            case R.id.second /* 2131362484 */:
                i2 = 1;
                break;
            case R.id.seven /* 2131362496 */:
                i2 = 6;
                break;
            case R.id.six /* 2131362510 */:
                i2 = 5;
                break;
            case R.id.third /* 2131362600 */:
                i2 = 2;
                break;
        }
        ((ViewPager2) this$0.findViewById(C5413R.C5417id.novel_container)).m36162a(i2, false);
    }
}
