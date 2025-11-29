package com.hex.wanshiwu.v2.nidongde.p358kh.label;

import android.app.Activity;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.aiyouni.sdd67.R;
import com.hex.wanshiwu.v2.core.utils.SizeUtil;
import com.hex.wanshiwu.v2.nidongde.p358kh.api.KHApi;
import com.hex.wanshiwu.v2.nidongde.p358kh.api.model.KHCommonRequest;
import com.hex.wanshiwu.v2.nidongde.p358kh.api.model.KHResponse;
import com.hex.wanshiwu.v2.nidongde.p358kh.api.model.KHZQLabel;
import com.hex.wanshiwu.v2.nidongde.p358kh.api.model.KHZQLabelsResponse;
import com.hex.wanshiwu.v2.nidongde.p358kh.util.KHUtil;
import com.hjq.toast.ToastUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import me.imid.swipebacklayout.lib.app.SwipeBackActivity;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p013c.p059c.p060a.p072g.p077c.p227l.p231d.C1947b;
import p013c.p059c.p060a.p072g.p077c.p227l.p231d.C1950e;
import us.ljj.vip01.C5413R;

/* compiled from: KHLabelsActivity.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.kh.label.KHLabelsActivity */
/* loaded from: classes2.dex */
public final class KHLabelsActivity extends SwipeBackActivity {
    @NotNull
    public static final Companion Companion = new Companion(null);

    /* renamed from: u */
    public FragmentStateAdapter f30036u;
    @NotNull

    /* renamed from: t */
    public final CompositeDisposable f30035t = new CompositeDisposable();

    /* renamed from: v */
    public int f30037v = 1;
    @NotNull

    /* renamed from: w */
    public String f30038w = "";

    /* renamed from: x */
    public final int f30039x = (int) SizeUtil.m14510a(16);

    /* renamed from: y */
    public final int f30040y = (int) SizeUtil.m14510a(4);
    @NotNull

    /* renamed from: z */
    public final List<KHZQLabel> f30041z = new ArrayList();

    /* compiled from: KHLabelsActivity.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.kh.label.KHLabelsActivity$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final Intent m13190a(@NotNull Activity activity, int i) {
            Intrinsics.m3923c(activity, "activity");
            Intent intent = new Intent(activity, KHLabelsActivity.class);
            intent.putExtra("key_activity_param_1", i);
            return intent;
        }
    }

    /* renamed from: a */
    public static final List m13203a(KHResponse it) {
        Intrinsics.m3923c(it, "it");
        return ((KHZQLabelsResponse) it.getData()).getRecords();
    }

    public void _$_clearFindViewByIdCache() {
    }

    /* renamed from: g */
    public final void m13196g() {
        KHApi a = KHApi.f29992a.m13265a();
        if (a != null) {
            Map<String, String> headers = KHUtil.m13048c();
            TreeMap treeMap = new TreeMap();
            treeMap.put("flag", "0");
            treeMap.put("pageIndex", "1");
            treeMap.put("pageSize", "30");
            KHCommonRequest a2 = KHUtil.m13050a(treeMap);
            Intrinsics.m3934a(a2);
            Intrinsics.m3926b(a2, "buildRequestParams(extraParam)!!");
            CompositeDisposable compositeDisposable = this.f30035t;
            Intrinsics.m3926b(headers, "headers");
            compositeDisposable.mo5602b(a.m13273e(headers, a2).m5665a(C1947b.f8012a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.l.d.j
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    KHLabelsActivity.m13200a(KHLabelsActivity.this, (List) obj);
                }
            }, C1950e.f8015a));
        }
    }

    /* renamed from: h */
    public final void m13195h() {
        this.f30036u = new FragmentStateAdapter() { // from class: com.hex.wanshiwu.v2.nidongde.kh.label.KHLabelsActivity$initAdapter$1
            {
                super(KHLabelsActivity.this);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            /* renamed from: b */
            public int mo8888b() {
                List list;
                list = KHLabelsActivity.this.f30041z;
                return list.size();
            }

            @Override // androidx.viewpager2.adapter.FragmentStateAdapter
            @NotNull
            /* renamed from: f */
            public Fragment mo9246f(int i) {
                List list;
                KHLabelContentFragment.Companion companion = KHLabelContentFragment.f30032fa;
                list = KHLabelsActivity.this.f30041z;
                return companion.m13206a(((KHZQLabel) list.get(i)).getLabelClassifyId());
            }
        };
        ViewPager2 viewPager2 = (ViewPager2) findViewById(C5413R.C5417id.novel_container);
        FragmentStateAdapter fragmentStateAdapter = this.f30036u;
        if (fragmentStateAdapter != null) {
            viewPager2.setAdapter(fragmentStateAdapter);
        } else {
            Intrinsics.m3918f("adapter");
            throw null;
        }
    }

    /* renamed from: i */
    public final void m13194i() {
        this.f30037v = getIntent().getIntExtra("key_activity_param_1", 1);
        int i = this.f30037v;
        this.f30038w = i != 1 ? i != 2 ? "人物" : "频道" : "专区";
    }

    public final void initConfigStatusBar() {
        getWindow().getDecorView().setSystemUiVisibility(8192);
        getWindow().setStatusBarColor(getColor(R.color.novel_tool_bar_color));
    }

    /* renamed from: j */
    public final void m13193j() {
        ViewPager2 viewPager2 = (ViewPager2) findViewById(C5413R.C5417id.novel_container);
        viewPager2.setOffscreenPageLimit(this.f30041z.size());
        viewPager2.setUserInputEnabled(false);
    }

    @Override // me.imid.swipebacklayout.lib.app.SwipeBackActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        m13194i();
        if (Build.VERSION.SDK_INT >= 23) {
            initConfigStatusBar();
        }
        setContentView(R.layout.activity_kh_labels);
        View app_bar = findViewById(C5413R.C5417id.app_bar);
        Intrinsics.m3926b(app_bar, "app_bar");
        TextView nav_title = (TextView) findViewById(C5413R.C5417id.nav_title);
        Intrinsics.m3926b(nav_title, "nav_title");
        ImageView nav_back = (ImageView) findViewById(C5413R.C5417id.nav_back);
        Intrinsics.m3926b(nav_back, "nav_back");
        m13205a(app_bar, nav_title, nav_back);
        m13196g();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        this.f30035t.mo124a();
        super.onDestroy();
    }

    /* renamed from: a */
    public static final void m13200a(KHLabelsActivity this$0, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3926b(it, "it");
        this$0.m13198a(it);
    }

    /* renamed from: a */
    public static final void m13199a(Throwable th) {
        ToastUtils.m8718a((CharSequence) "获取分类失败");
    }

    /* renamed from: a */
    public final void m13205a(View view, TextView textView, ImageView imageView) {
        view.setBackgroundColor(getResources().getColor(R.color.novel_tool_bar_color));
        textView.setTextColor(getResources().getColor(R.color.black));
        imageView.setImageTintList(ColorStateList.valueOf(getResources().getColor(R.color.black)));
        textView.setText(this.f30038w);
        imageView.setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.l.d.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                KHLabelsActivity.m13201a(KHLabelsActivity.this, view2);
            }
        });
    }

    /* renamed from: a */
    public static final void m13201a(KHLabelsActivity this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.finish();
    }

    /* renamed from: a */
    public final void m13198a(List<KHZQLabel> list) {
        this.f30041z.clear();
        this.f30041z.addAll(list);
        KHZQLabel kHZQLabel = list.get(0);
        RadioGroup labels = (RadioGroup) findViewById(C5413R.C5417id.labels);
        Intrinsics.m3926b(labels, "labels");
        ((RadioGroup) findViewById(C5413R.C5417id.labels)).check(m13204a(labels, kHZQLabel.getLabelClassifyName(), kHZQLabel, new KHLabelsActivity$initLabels$1(this)));
        for (KHZQLabel kHZQLabel2 : list.subList(1, list.size())) {
            RadioGroup labels2 = (RadioGroup) findViewById(C5413R.C5417id.labels);
            Intrinsics.m3926b(labels2, "labels");
            m13204a(labels2, kHZQLabel2.getLabelClassifyName(), kHZQLabel2, new KHLabelsActivity$initLabels$3$1(this));
        }
        m13193j();
        m13195h();
    }

    /* renamed from: a */
    public final void m13202a(KHZQLabel kHZQLabel) {
        ((ViewPager2) findViewById(C5413R.C5417id.novel_container)).m36162a(this.f30041z.indexOf(kHZQLabel), false);
    }

    /* renamed from: a */
    public final int m13204a(RadioGroup radioGroup, String str, final KHZQLabel kHZQLabel, final Function1<? super KHZQLabel, Unit> function1) {
        RadioButton radioButton = new RadioButton(this);
        radioButton.setBackgroundResource(R.drawable.mm_novel_left_menu_bg_selector);
        radioButton.setButtonDrawable((Drawable) null);
        radioButton.setId(View.generateViewId());
        radioButton.setText(str);
        radioButton.setTextSize(14.0f);
        radioButton.setTextColor(getResources().getColorStateList(R.color.mm_novel_left_menu_text_color_selector));
        radioButton.setLayoutParams(new RadioGroup.LayoutParams((int) SizeUtil.m14510a(85), (int) SizeUtil.m14510a(50)));
        int i = this.f30039x;
        int i2 = this.f30040y;
        radioButton.setPadding(i, i2, i, i2);
        radioButton.setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.l.d.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KHLabelsActivity.m13197a(Function1.this, kHZQLabel, view);
            }
        });
        radioGroup.addView(radioButton);
        return radioButton.getId();
    }

    /* renamed from: a */
    public static final void m13197a(Function1 onRBClick, KHZQLabel label, View view) {
        Intrinsics.m3923c(onRBClick, "$onRBClick");
        Intrinsics.m3923c(label, "$label");
        onRBClick.mo238a(label);
    }
}
