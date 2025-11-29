package com.one.cucumber.p292ui.common;

import android.os.Bundle;
import android.support.annotation.AbstractC0209ag;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import com.one.cucumber.C8932e;
import com.one.cucumber.adapter.C8775e;
import com.one.cucumber.base.BaseFragment;
import com.one.cucumber.entity.GridItem;
import com.one.cucumber.entity.GridViewBean;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.p292ui.NavActivity;
import com.one.cucumber.p292ui.classify.ClassifyActivity;
import com.one.cucumber.p292ui.classify.LittleClassifyActivity;
import com.one.cucumber.p292ui.main.ChannelActivity;
import com.one.cucumber.widget.NoScrollGridView;
import java.util.ArrayList;

/* renamed from: com.one.cucumber.ui.common.ContentGridFragment */
/* loaded from: classes4.dex */
public class ContentGridFragment extends BaseFragment {

    /* renamed from: a */
    public static final String f31639a = "BEAN";

    /* renamed from: b */
    public static final int f31640b = 1;

    /* renamed from: c */
    public static final int f31641c = 2;

    /* renamed from: d */
    public static final int f31642d = 3;

    /* renamed from: e */
    public static final int f31643e = 4;

    /* renamed from: f */
    public static final int f31644f = 5;

    /* renamed from: g */
    public static final int f31645g = 0;

    /* renamed from: h */
    public static final int f31646h = 0;

    /* renamed from: i */
    public static final int f31647i = 1;

    /* renamed from: j */
    public static final int f31648j = 2;

    /* renamed from: A */
    private int f31649A;

    /* renamed from: B */
    private int f31650B;

    /* renamed from: C */
    private int f31651C;

    /* renamed from: D */
    private int f31652D;

    /* renamed from: E */
    private String f31653E;

    /* renamed from: F */
    private boolean f31654F;

    /* renamed from: G */
    private int f31655G;

    /* renamed from: H */
    private String f31656H;

    /* renamed from: I */
    private int f31657I;

    /* renamed from: J */
    private int f31658J;

    /* renamed from: K */
    private int f31659K;

    /* renamed from: L */
    private int f31660L;

    /* renamed from: M */
    private int f31661M;

    /* renamed from: N */
    private boolean f31662N;

    /* renamed from: k */
    private NoScrollGridView f31663k;

    /* renamed from: l */
    private RelativeLayout f31664l;

    /* renamed from: m */
    private TextView f31665m;

    /* renamed from: n */
    private TextView f31666n;

    /* renamed from: o */
    private ImageView f31667o;

    /* renamed from: p */
    private ImageView f31668p;

    /* renamed from: q */
    private ImageView f31669q;

    /* renamed from: r */
    private int f31670r;

    /* renamed from: s */
    private ArrayList<GridItem> f31671s;

    /* renamed from: t */
    private int f31672t;

    /* renamed from: u */
    private int f31673u;

    /* renamed from: v */
    private C8775e f31674v;

    /* renamed from: w */
    private boolean f31675w;

    /* renamed from: x */
    private String f31676x;

    /* renamed from: y */
    private int f31677y;

    /* renamed from: z */
    private int f31678z;

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onCreate(@AbstractC0209ag Bundle bundle) {
        super.onCreate(bundle);
        GridViewBean gridViewBean = (GridViewBean) getArguments().getSerializable("BEAN");
        this.f31670r = gridViewBean.getmNumColumns();
        this.f31672t = gridViewBean.getMaxItem();
        this.f31673u = gridViewBean.getServer();
        this.f31675w = gridViewBean.isNeedBar();
        this.f31671s = gridViewBean.getItems();
        this.f31676x = gridViewBean.getTitle();
        this.f31677y = gridViewBean.getColumnWidth();
        this.f31678z = gridViewBean.getWidth();
        this.f31649A = gridViewBean.getHeight();
        this.f31650B = gridViewBean.getItemClass();
        this.f31651C = gridViewBean.getMoreType();
        this.f31652D = gridViewBean.getNavId();
        this.f31653E = gridViewBean.getNavName();
        this.f31654F = gridViewBean.isShowMore();
        this.f31655G = gridViewBean.getType();
        this.f31656H = gridViewBean.getLittleImage();
        this.f31657I = gridViewBean.getMarginsTop();
        this.f31658J = gridViewBean.getMarginsBottom();
        this.f31659K = gridViewBean.getMarginsLeft();
        this.f31660L = gridViewBean.getMarginsRight();
        this.f31661M = gridViewBean.getIcon();
        this.f31662N = gridViewBean.isChannel();
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i;
        int i2;
        View onCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        this.f31663k.setNumColumns(this.f31670r);
        if (!this.f31675w) {
            this.f31664l.setVisibility(8);
        }
        String str = this.f31676x;
        if (str != null) {
            this.f31665m.setText(str);
        }
        ArrayList arrayList = new ArrayList();
        int size = this.f31671s.size();
        int i3 = this.f31672t;
        if (size <= i3) {
            i3 = this.f31671s.size();
        }
        if (!this.f31654F) {
            this.f31666n.setVisibility(8);
            this.f31667o.setVisibility(8);
        }
        int i4 = this.f31655G;
        if (i4 == 2) {
            this.f31668p.setVisibility(8);
            this.f31665m.setTextColor(getResources().getColor(C8607R.color.color_d2B588));
        } else if (i4 == 3) {
            C8930b.m41336b(this.f31668p, this.f31656H);
            this.f31668p.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(40, 40);
            layoutParams.setMargins(0, 10, 0, 0);
            this.f31668p.setLayoutParams(layoutParams);
        }
        int i5 = this.f31661M;
        if (i5 != 0) {
            this.f31669q.setImageResource(i5);
            this.f31669q.setVisibility(0);
        } else {
            this.f31669q.setVisibility(8);
        }
        for (int i6 = 0; i6 < i3; i6++) {
            GridItem gridItem = new GridItem();
            gridItem.setTitle(this.f31671s.get(i6).getTitle());
            gridItem.setImage(this.f31671s.get(i6).getImage());
            gridItem.setMovid(this.f31671s.get(i6).getMovid());
            gridItem.setNavid(this.f31671s.get(i6).getNavid());
            gridItem.setNavCls(this.f31671s.get(i6).getNavCls());
            gridItem.setClassId(this.f31671s.get(i6).getClassId());
            gridItem.setNavLink(this.f31671s.get(i6).getNavLink());
            gridItem.setMovScore(this.f31671s.get(i6).getMovScore());
            arrayList.add(gridItem);
        }
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f31663k.getLayoutParams();
        layoutParams2.setMargins(this.f31659K, this.f31657I, this.f31660L, this.f31658J);
        this.f31663k.setLayoutParams(layoutParams2);
        this.f31674v = new C8775e(this.mContext, C8607R.C8611layout.item_grid_view, arrayList, this.f31673u, this.f31678z, this.f31649A, this.f31650B);
        if (this.f31676x.equals("最新片源")) {
            this.f31674v = new C8775e(this.mContext, C8607R.C8611layout.item_grid_view, arrayList, this.f31673u, this.f31678z, this.f31649A, this.f31650B, false);
        }
        if (this.f31662N) {
            i2 = 2;
            i = 3;
            this.f31674v = new C8775e(this.mContext, C8607R.C8611layout.item_grid_view, arrayList, this.f31673u, this.f31678z, this.f31649A, this.f31650B, false, this.f31653E, 2, true);
        } else {
            i2 = 2;
            i = 3;
        }
        int i7 = this.f31655G;
        if (i7 == i) {
            this.f31674v.m41635a(i2);
        } else if (i7 == i2) {
            this.f31674v.m41635a(i2);
        }
        this.f31663k.setAdapter((ListAdapter) this.f31674v);
        this.f31663k.setOnItemClickListener(this.f31674v);
        int i8 = this.f31677y;
        if (i8 != 0) {
            this.f31663k.setHorizontalSpacing(i8);
        }
        this.f31666n.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.common.ContentGridFragment.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ContentGridFragment.this.m39982c();
            }
        });
        this.f31667o.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.common.ContentGridFragment.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ContentGridFragment.this.m39982c();
            }
        });
        return onCreateView;
    }

    /* renamed from: a */
    public C8775e m39984a() {
        return this.f31674v;
    }

    /* renamed from: b */
    public void m39983b() {
        this.f31674v.notifyDataSetChanged();
    }

    /* renamed from: c */
    public void m39982c() {
        int i = this.f31651C;
        if (i == 1) {
            GridItem gridItem = new GridItem();
            gridItem.setFilter(2);
            gridItem.setClassId(0);
            ClassifyActivity.m40173a(this.mContext, gridItem);
        } else if (i == 2) {
            NavActivity.m40359a(this.mContext, this.f31652D, 1, this.f31653E);
        } else if (i == 3) {
            LittleClassifyActivity.m40153a(this.mContext, this.f31653E, 1);
        } else if (i == 4) {
            LittleClassifyActivity.m40153a(this.mContext, this.f31653E, 2);
        } else if (i == 5) {
            C8932e.m41311a("发现", C9025c.C9058c.C9063e.f29909a, C9025c.C9058c.C9063e.f29910b);
            ChannelActivity.m39653a(this.mContext, this.f31676x, this.f31671s);
        }
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.fragment_common_grid;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f31663k = (NoScrollGridView) findViewById(C8607R.C8610id.common_grid);
        this.f31664l = (RelativeLayout) findViewById(C8607R.C8610id.content_toolbar);
        this.f31665m = (TextView) findViewById(C8607R.C8610id.content_name);
        this.f31666n = (TextView) findViewById(C8607R.C8610id.more_type);
        this.f31667o = (ImageView) findViewById(C8607R.C8610id.more);
        this.f31668p = (ImageView) findViewById(C8607R.C8610id.main_label);
        this.f31669q = (ImageView) findViewById(C8607R.C8610id.iv_icon);
    }
}
