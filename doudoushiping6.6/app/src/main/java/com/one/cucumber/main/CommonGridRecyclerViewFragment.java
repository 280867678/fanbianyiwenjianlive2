package com.one.cucumber.main;

import android.os.Bundle;
import android.support.p022v7.widget.GridLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.cucumber.C8607R;
import com.one.cucumber.base.BaseFragment;
import com.one.cucumber.entity.main.MovBean;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.p292ui.video.VideoPlayActivity;
import com.one.cucumber.utils.C10714r;
import com.one.cucumber.widget.component.VideoTagView;
import java.util.List;

/* loaded from: classes4.dex */
public class CommonGridRecyclerViewFragment extends BaseFragment implements View.OnClickListener {

    /* renamed from: a */
    private static final String f30233a = "type";

    /* renamed from: b */
    private static final String f30234b = "column";

    /* renamed from: t */
    private static int f30235t;

    /* renamed from: u */
    private static int f30236u;

    /* renamed from: v */
    private static int f30237v;

    /* renamed from: w */
    private static int f30238w;

    /* renamed from: x */
    private static int f30239x;

    /* renamed from: y */
    private static int f30240y;

    /* renamed from: c */
    private RecyclerView f30241c;

    /* renamed from: d */
    private BaseQuickAdapter<MovBean, BaseViewHolder> f30242d;

    /* renamed from: e */
    private int f30243e;

    /* renamed from: g */
    private List<MovBean> f30245g;

    /* renamed from: h */
    private AbstractC9129a f30246h;

    /* renamed from: i */
    private int f30247i;

    /* renamed from: j */
    private String f30248j;

    /* renamed from: k */
    private String f30249k;

    /* renamed from: l */
    private boolean f30250l;

    /* renamed from: m */
    private boolean f30251m;

    /* renamed from: n */
    private boolean f30252n;

    /* renamed from: o */
    private LinearLayout f30253o;

    /* renamed from: p */
    private View f30254p;

    /* renamed from: q */
    private ImageView f30255q;

    /* renamed from: r */
    private boolean f30256r;

    /* renamed from: f */
    private int f30244f = 2;

    /* renamed from: s */
    private final float f30257s = C10714r.m36109b();

    /* renamed from: com.one.cucumber.main.CommonGridRecyclerViewFragment$a */
    /* loaded from: classes4.dex */
    public interface AbstractC9129a {
        /* renamed from: a */
        void mo36169a();

        /* renamed from: a */
        void mo36168a(MovBean movBean);

        /* renamed from: b */
        void mo36167b();
    }

    public CommonGridRecyclerViewFragment() {
        float f = this.f30257s;
        f30238w = (int) f;
        double d = f30238w;
        Double.isNaN(d);
        f30235t = (int) (d / 1.5d);
        f30239x = (int) (f / 2.0f);
        double d2 = f30239x;
        Double.isNaN(d2);
        f30236u = (int) (d2 * 0.67d);
        f30240y = (int) (f / 3.0f);
        double d3 = f30240y;
        Double.isNaN(d3);
        f30237v = (int) (d3 * 1.3d);
    }

    /* renamed from: a */
    public static CommonGridRecyclerViewFragment m41158a(int i) {
        CommonGridRecyclerViewFragment commonGridRecyclerViewFragment = new CommonGridRecyclerViewFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("type", i);
        commonGridRecyclerViewFragment.setArguments(bundle);
        return commonGridRecyclerViewFragment;
    }

    /* renamed from: a */
    public static CommonGridRecyclerViewFragment m41157a(int i, int i2) {
        CommonGridRecyclerViewFragment commonGridRecyclerViewFragment = new CommonGridRecyclerViewFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("type", i);
        bundle.putInt(f30234b, i2);
        commonGridRecyclerViewFragment.setArguments(bundle);
        return commonGridRecyclerViewFragment;
    }

    /* renamed from: a */
    public void m41156a(int i, String str) {
        this.f30247i = i;
        this.f30249k = str;
        this.f30250l = true;
        this.f30256r = true;
    }

    /* renamed from: a */
    public void m41153a(String str, String str2) {
        this.f30248j = str;
        this.f30249k = str2;
        this.f30250l = true;
        this.f30256r = false;
    }

    /* renamed from: f */
    private void m41142f() {
        this.f30253o.setVisibility(0);
        ImageView imageView = (ImageView) this.f30253o.findViewById(C8607R.C8610id.iv_icon);
        TextView textView = (TextView) this.f30253o.findViewById(C8607R.C8610id.tv_title);
        int i = this.f30247i;
        if (i == -1) {
            imageView.setVisibility(8);
        } else if (this.f30256r) {
            imageView.setImageResource(i);
        }
        textView.setText(this.f30249k);
        this.f30255q.setOnClickListener(this);
    }

    /* renamed from: g */
    private void m41141g() {
        this.f30254p.setVisibility(0);
        this.f30254p.setOnClickListener(this);
    }

    /* renamed from: a */
    public void m41159a() {
        this.f30251m = true;
    }

    public void setClickListener(AbstractC9129a aVar) {
        this.f30246h = aVar;
    }

    /* renamed from: a */
    public void m41151a(boolean z) {
        this.f30252n = z;
    }

    /* renamed from: b */
    private void m41147b(boolean z) {
        this.f30255q.setVisibility(z ? 0 : 4);
    }

    /* renamed from: a */
    public void m41152a(List<MovBean> list) {
        this.f30245g = list;
    }

    /* renamed from: b */
    private void m41149b(int i) {
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this.mContext, i, 1, false);
        this.f30241c.setLayoutManager(gridLayoutManager);
        this.f30241c.setFocusableInTouchMode(false);
        this.f30241c.requestFocus();
        gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: com.one.cucumber.main.CommonGridRecyclerViewFragment.1
            @Override // android.support.p022v7.widget.GridLayoutManager.SpanSizeLookup
            public int getSpanSize(int i2) {
                int i3 = CommonGridRecyclerViewFragment.this.f30243e;
                if (i3 != 0) {
                    return i3 != 1 ? (i3 == 2 && i2 == 0) ? 2 : 1 : i2 == 0 ? 3 : 1;
                }
                return 1;
            }
        });
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getArguments() != null) {
            this.f30243e = getArguments().getInt("type");
            this.f30244f = getArguments().getInt(f30234b);
        }
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View onCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        m41155a(onCreateView);
        this.f30242d = new BaseQuickAdapter<MovBean, BaseViewHolder>(C8607R.C8611layout.layout_movie_item, this.f30245g) { // from class: com.one.cucumber.main.CommonGridRecyclerViewFragment.2
            /* JADX INFO: Access modifiers changed from: protected */
            /* renamed from: a */
            public void convert(BaseViewHolder baseViewHolder, final MovBean movBean) {
                TextView textView = (TextView) baseViewHolder.getView(C8607R.C8610id.tv_name);
                textView.setText(movBean.getMovName());
                VideoTagView videoTagView = (VideoTagView) baseViewHolder.getView(C8607R.C8610id.video_tag_view);
                if (videoTagView != null) {
                    videoTagView.m34956a(movBean);
                }
                baseViewHolder.setText(C8607R.C8610id.tv_score, movBean.getMins());
                ImageView imageView = (ImageView) baseViewHolder.getView(C8607R.C8610id.iv_img);
                int i = CommonGridRecyclerViewFragment.this.f30243e;
                if (i == 0) {
                    int i2 = CommonGridRecyclerViewFragment.this.f30244f;
                    if (i2 == 1) {
                        C8930b.m41335b(imageView, movBean.getAllCovers().getHorizontal_large(), C8930b.m41352a(10));
                        imageView.getLayoutParams().width = CommonGridRecyclerViewFragment.f30238w;
                        imageView.getLayoutParams().height = CommonGridRecyclerViewFragment.f30235t;
                        textView.setGravity(3);
                    } else if (i2 == 2) {
                        if (movBean.getAllCovers() == null || TextUtils.isEmpty(movBean.getAllCovers().getVertical_small())) {
                            C8930b.m41335b(imageView, movBean.getCover(), C8930b.m41352a(10));
                        } else {
                            C8930b.m41335b(imageView, movBean.getAllCovers().getHorizontal_small(), C8930b.m41352a(10));
                        }
                        imageView.getLayoutParams().height = CommonGridRecyclerViewFragment.f30236u;
                        textView.setGravity(3);
                    } else if (i2 == 3) {
                        if (movBean.getAllCovers() == null || TextUtils.isEmpty(movBean.getAllCovers().getVertical_small())) {
                            C8930b.m41335b(imageView, movBean.getCover(), C8930b.m41352a(10));
                        } else {
                            C8930b.m41335b(imageView, movBean.getAllCovers().getVertical_small(), C8930b.m41352a(10));
                        }
                        imageView.getLayoutParams().height = CommonGridRecyclerViewFragment.f30237v;
                    }
                } else if (i != 1) {
                    if (i == 2) {
                        if (baseViewHolder.getAdapterPosition() == 0) {
                            C8930b.m41335b(imageView, movBean.getAllCovers().getHorizontal_large(), C8930b.m41352a(10));
                            imageView.getLayoutParams().width = CommonGridRecyclerViewFragment.f30238w;
                            imageView.getLayoutParams().height = CommonGridRecyclerViewFragment.f30235t;
                        } else {
                            if (movBean.getAllCovers() == null || TextUtils.isEmpty(movBean.getAllCovers().getVertical_small())) {
                                C8930b.m41335b(imageView, movBean.getCover(), C8930b.m41352a(10));
                            } else {
                                C8930b.m41335b(imageView, movBean.getAllCovers().getHorizontal_small(), C8930b.m41352a(10));
                            }
                            imageView.getLayoutParams().height = CommonGridRecyclerViewFragment.f30236u;
                            textView.setGravity(3);
                        }
                        textView.setGravity(3);
                    }
                } else if (baseViewHolder.getAdapterPosition() == 0) {
                    C8930b.m41335b(imageView, movBean.getAllCovers().getHorizontal_large(), C8930b.m41352a(10));
                    imageView.getLayoutParams().width = CommonGridRecyclerViewFragment.f30238w;
                    imageView.getLayoutParams().height = CommonGridRecyclerViewFragment.f30235t;
                    textView.setGravity(3);
                } else {
                    if (movBean.getAllCovers() == null || TextUtils.isEmpty(movBean.getAllCovers().getVertical_small())) {
                        C8930b.m41335b(imageView, movBean.getCover(), C8930b.m41352a(10));
                    } else {
                        C8930b.m41335b(imageView, movBean.getAllCovers().getVertical_small(), C8930b.m41352a(10));
                    }
                    imageView.getLayoutParams().height = CommonGridRecyclerViewFragment.f30237v;
                }
                baseViewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.main.CommonGridRecyclerViewFragment.2.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        VideoPlayActivity.m37181a(C91272.this.mContext, movBean.getId(), movBean.getMovName(), movBean.getAddress());
                        if (CommonGridRecyclerViewFragment.this.f30246h != null) {
                            CommonGridRecyclerViewFragment.this.f30246h.mo36168a(movBean);
                        }
                    }
                });
            }
        };
        this.f30241c.setAdapter(this.f30242d);
        m41139i();
        m41140h();
        m41147b(this.f30252n);
        return onCreateView;
    }

    /* renamed from: h */
    private void m41140h() {
        if (this.f30250l) {
            m41142f();
        }
        if (this.f30251m) {
            m41141g();
        }
    }

    /* renamed from: i */
    private void m41139i() {
        int i = this.f30243e;
        if (i == 0) {
            m41149b(this.f30244f);
        } else if (i == 1) {
            m41149b(3);
        } else if (i == 2) {
            m41149b(2);
        }
    }

    /* renamed from: a */
    private void m41155a(View view) {
        this.f30255q = (ImageView) view.findViewById(C8607R.C8610id.iv_more);
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.fragment_custom_recycler_view;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f30241c = (RecyclerView) findViewById(C8607R.C8610id.recyclerview);
        this.f30253o = (LinearLayout) findViewById(C8607R.C8610id.layout_header);
        this.f30254p = findViewById(C8607R.C8610id.layout_footer);
        this.f30255q = (ImageView) findViewById(C8607R.C8610id.iv_more);
    }

    @Override // com.one.cucumber.base.BaseFragment, android.view.View.OnClickListener, com.one.cucumber.base.AbstractC8854b
    public void onClick(View view) {
        AbstractC9129a aVar;
        int id = view.getId();
        if (id == C8607R.C8610id.iv_more) {
            AbstractC9129a aVar2 = this.f30246h;
            if (aVar2 != null) {
                aVar2.mo36169a();
            }
        } else if (id == C8607R.C8610id.layout_footer && (aVar = this.f30246h) != null) {
            aVar.mo36167b();
        }
    }
}
