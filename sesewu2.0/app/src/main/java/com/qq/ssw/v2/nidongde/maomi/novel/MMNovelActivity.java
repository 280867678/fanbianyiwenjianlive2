package com.qq.ssw.v2.nidongde.maomi.novel;

import android.content.res.ColorStateList;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;

import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import tencent.p112ct.SwipeBackActivity;
import tencent.p127dc.C1559v;
import tencent.p486os.C4211b;
import tencent.p538qi.MMApi;
import tencent.p703vs.C5964j;

/* compiled from: MMNovelActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.maomi.novel.MMNovelActivity */
/* loaded from: classes.dex */
public final class MMNovelActivity extends SwipeBackActivity {

    /* renamed from: s */
    public static final /* synthetic */ int f2880s = 0;

    /* renamed from: q */
    public FragmentStateAdapter f2883q;

    /* renamed from: o */
    public Map<Integer, View> f2881o = new LinkedHashMap();

    /* renamed from: p */
    public final ArrayList<Integer> f2882p = C4211b.m5270a(7, 8, 12, 13, 14, 32, 33, 34);

    /* renamed from: r */
    public String f2884r = "";

    @Override // tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().getDecorView().setSystemUiVisibility(RecyclerView.AbstractC0155d0.FLAG_BOUNCED_FROM_HIDDEN_LIST);
        getWindow().setStatusBarColor(getColor(R.color.novel_tool_bar_color));
        String stringExtra = getIntent().getStringExtra("key_activity_param_1");
        C5964j.m2155c(stringExtra);
        this.f2884r = stringExtra;
        setContentView(R.layout.activity_mm_novel);
        View z = m11525z(R.id.app_bar);
        C5964j.m2154d(z, "app_bar");
        TextView textView = (TextView) m11525z(R.id.nav_title);
        C5964j.m2154d(textView, "nav_title");
        ImageView imageView = (ImageView) m11525z(R.id.nav_back);
        C5964j.m2154d(imageView, "nav_back");
        z.setBackgroundColor(getResources().getColor(R.color.novel_tool_bar_color));
        textView.setTextColor(getResources().getColor(R.color.black));
        imageView.setImageTintList(ColorStateList.valueOf(getResources().getColor(R.color.black)));
        textView.setText(this.f2884r);
        imageView.setOnClickListener(new View.OnClickListener() { // from class: tencent.wi.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MMNovelActivity mMNovelActivity = MMNovelActivity.this;
                int i = MMNovelActivity.f2880s;
                C5964j.m2153e(mMNovelActivity, "this$0");
                mMNovelActivity.finish();
            }
        });
        MMApi.C4647a aVar = MMApi.f18193a;
        String str = C1559v.f7747d;
        C5964j.m2154d(str, "fetchMaoMiBaseUrl()");
        aVar.m4506a(str);
        ((RadioGroup) m11525z(R.id.labels)).setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: tencent.wi.a
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public final void onCheckedChanged(RadioGroup radioGroup, int i) {
                int i2;
                MMNovelActivity mMNovelActivity = MMNovelActivity.this;
                int i3 = MMNovelActivity.f2880s;
                C5964j.m2153e(mMNovelActivity, "this$0");
                switch (i) {
                    case R.id.eight /* 2131362069 */:
                        i2 = 7;
                        break;
                    case R.id.five /* 2131362142 */:
                        i2 = 4;
                        break;
                    case R.id.four /* 2131362149 */:
                        i2 = 3;
                        break;
                    case R.id.second /* 2131362484 */:
                        i2 = 1;
                        break;
                    case R.id.seven /* 2131362499 */:
                        i2 = 6;
                        break;
                    case R.id.six /* 2131362519 */:
                        i2 = 5;
                        break;
                    case R.id.third /* 2131362609 */:
                        i2 = 2;
                        break;
                    default:
                        i2 = 0;
                        break;
                }
                ((ViewPager2) mMNovelActivity.m11525z(R.id.novel_container)).setCurrentItem(i2, false);
            }
        });
        ((RadioGroup) m11525z(R.id.labels)).check(R.id.first);
        ((ViewPager2) m11525z(R.id.novel_container)).setUserInputEnabled(false);
        this.f2883q = new tencent.p724wi.MMNovelActivity(this);
        ViewPager2 viewPager2 = (ViewPager2) m11525z(R.id.novel_container);
        FragmentStateAdapter fragmentStateAdapter = this.f2883q;
        if (fragmentStateAdapter != null) {
            viewPager2.setAdapter(fragmentStateAdapter);
        } else {
            C5964j.m2147k("adapter");
            throw null;
        }
    }

    /* renamed from: z */
    public View m11525z(int i) {
        Map<Integer, View> map = this.f2881o;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        if (findViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }
}
