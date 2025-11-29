package com.one.cucumber.p292ui.main;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import com.one.cucumber.base.BaseActivity;
import com.one.cucumber.base.BaseFragment;
import com.one.cucumber.entity.GridItem;
import com.one.cucumber.entity.GridViewBean;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.p292ui.common.ContentGridFragment;
import com.one.cucumber.utils.C10621ae;
import com.zhihu.matisse.internal.p455a.C17393g;
import java.util.ArrayList;

/* renamed from: com.one.cucumber.ui.main.ChannelActivity */
/* loaded from: classes4.dex */
public class ChannelActivity extends BaseActivity {

    /* renamed from: a */
    public static final String f32217a = "title";

    /* renamed from: b */
    public static final String f32218b = "items";

    /* renamed from: c */
    ArrayList<GridItem> f32219c;

    /* renamed from: d */
    String f32220d;

    /* renamed from: e */
    private ImageView f32221e;

    /* renamed from: f */
    private TextView f32222f;

    /* renamed from: g */
    private LinearLayout f32223g;

    /* renamed from: a */
    public static void m39653a(Context context, String str, ArrayList<GridItem> arrayList) {
        Intent intent = new Intent();
        intent.setClass(context, ChannelActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("title", str);
        bundle.putSerializable(f32218b, arrayList);
        intent.putExtras(bundle);
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStatusBarFullScreen();
        Bundle extras = getIntent().getExtras();
        this.f32221e.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.main.ChannelActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ChannelActivity.this.onBackPressed();
            }
        });
        this.f32220d = (String) extras.get("title");
        this.f32219c = (ArrayList) extras.getSerializable(f32218b);
        this.f32222f.setText(this.f32220d);
        int i = 8;
        int size = this.f32219c.size() / 8;
        if (this.f32219c.size() % 8 != 0) {
            size++;
        }
        int i2 = 0;
        while (i2 < size) {
            FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(this.mContext).inflate(C8607R.C8611layout.channel_backview, (ViewGroup) this.f32223g, false);
            int a = C10621ae.m36669a();
            frameLayout.setId(a);
            this.f32223g.addView(frameLayout);
            ArrayList arrayList = new ArrayList();
            for (int i3 = 0; i3 < i; i3++) {
                int i4 = (i2 * 8) + i3;
                if (i4 >= this.f32219c.size()) {
                    break;
                }
                arrayList.add(this.f32219c.get(i4));
            }
            GridViewBean gridViewBean = new GridViewBean(4, 8, 1002, false, 2, "", (int) C17393g.m18468a(this.mContext, 85.0f), (int) C17393g.m18468a(this.mContext, 85.0f), 10, arrayList);
            gridViewBean.setType(3);
            gridViewBean.setNeedBar(true);
            gridViewBean.setShowMore(false);
            gridViewBean.setChannel(true);
            gridViewBean.setNavName(C9025c.C9058c.C9063e.f29911c);
            gridViewBean.setMoreType(5);
            int i5 = i2 % 3;
            if (i5 == 0) {
                gridViewBean.setIcon(C8607R.C8609drawable.column_list_heart);
            } else if (i5 == 1) {
                gridViewBean.setIcon(C8607R.C8609drawable.column_list_paper);
            } else if (i5 == 2) {
                gridViewBean.setIcon(C8607R.C8609drawable.column_list_lock);
            }
            m39652a(new ContentGridFragment(), a, gridViewBean);
            i2++;
            i = 8;
        }
    }

    /* renamed from: a */
    public void m39652a(BaseFragment baseFragment, int i, GridViewBean gridViewBean) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("BEAN", gridViewBean);
        baseFragment.setArguments(bundle);
        getSupportFragmentManager().beginTransaction().replace(i, baseFragment).commit();
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_channel_more;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f32221e = (ImageView) findViewById(C8607R.C8610id.classify_back);
        this.f32222f = (TextView) findViewById(C8607R.C8610id.mian_search_text);
        this.f32223g = (LinearLayout) findViewById(C8607R.C8610id.image_container);
    }
}
