package com.limit.cache.p348ui.fragment;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.basics.frame.base.BaseFragment;
import com.basics.frame.widget.C3412i;
import com.blankj.utilcode.util.C3476p;
import com.bumptech.glide.ComponentCallbacks2C3509c;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.limit.cache.ApplicationC5437b;
import com.limit.cache.adapter.FeedBackTypeAdapter;
import com.limit.cache.bean.FeedBackType;
import com.limit.cache.bean.ListEntity;
import com.limit.cache.p341d.C5494r;
import com.limit.cache.p343f.AbstractC5583c;
import com.limit.cache.p343f.C5594i;
import com.p490wr.p491xf0493707.R;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.greenrobot.eventbus.C8162c;
import p063c.p089d.p090a.p093l.C1465a0;
import p063c.p089d.p090a.p093l.C1467b0;
import p063c.p089d.p090a.p093l.C1484o;
import p063c.p089d.p090a.p093l.C1493w;
import p063c.p221k.p222a.C3128b;
import p063c.p221k.p222a.p224l.AbstractC3139b;
import p063c.p221k.p222a.p226n.p228b.p229b.C3148c;
import p451h.AbstractC7656d0;
import p451h.C7924y;
import p451h.C7926z;
import p481l.p482a.p483a.AbstractC8146f;
import p481l.p482a.p483a.C8142e;

/* renamed from: com.limit.cache.ui.fragment.FeedBackFragment */
/* loaded from: classes.dex */
public class FeedBackFragment extends BaseFragment implements View.OnClickListener {

    /* renamed from: c */
    private View f23591c;

    /* renamed from: d */
    private RecyclerView f23592d;

    /* renamed from: e */
    private EditText f23593e;

    /* renamed from: f */
    private ImageView f23594f;

    /* renamed from: g */
    private FrameLayout f23595g;

    /* renamed from: h */
    private LinearLayout f23596h;

    /* renamed from: i */
    private Button f23597i;

    /* renamed from: j */
    private FeedBackTypeAdapter f23598j;

    /* renamed from: k */
    private Uri f23599k;

    /* renamed from: l */
    private String f23600l;

    /* renamed from: m */
    private boolean f23601m;

    /* renamed from: com.limit.cache.ui.fragment.FeedBackFragment$a */
    /* loaded from: classes.dex */
    public class C5706a extends AbstractC5583c<ListEntity<FeedBackType>> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5706a(Activity activity, boolean z) {
            super(activity, z);
            FeedBackFragment.this = r1;
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(ListEntity<FeedBackType> listEntity) {
            if (listEntity == null || listEntity.getList() == null) {
                return;
            }
            FeedBackFragment.this.m7545f0(listEntity.getList());
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.FeedBackFragment$b */
    /* loaded from: classes.dex */
    public class C5707b extends AbstractC5583c<Object> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5707b(Activity activity, boolean z) {
            super(activity, z);
            FeedBackFragment.this = r1;
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: f */
        public void mo5536f(String str) {
            super.mo5536f(str);
            FeedBackFragment.this.f23601m = false;
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: i */
        protected void mo5480i(Object obj) {
            FeedBackFragment.this.m7546e0();
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.FeedBackFragment$c */
    /* loaded from: classes.dex */
    public class C5708c implements AbstractC8146f {

        /* renamed from: a */
        final /* synthetic */ FeedBackType f23604a;

        /* renamed from: b */
        final /* synthetic */ String f23605b;

        /* renamed from: com.limit.cache.ui.fragment.FeedBackFragment$c$a */
        /* loaded from: classes.dex */
        class C5709a extends AbstractC5583c<Object> {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C5709a(Activity activity, boolean z) {
                super(activity, z);
                C5708c.this = r1;
            }

            @Override // com.limit.cache.p343f.AbstractC5583c
            /* renamed from: i */
            protected void mo5480i(Object obj) {
                FeedBackFragment.this.m7546e0();
            }
        }

        C5708c(FeedBackType feedBackType, String str) {
            FeedBackFragment.this = r1;
            this.f23604a = feedBackType;
            this.f23605b = str;
        }

        @Override // p481l.p482a.p483a.AbstractC8146f
        /* renamed from: a */
        public void mo212a(Throwable th) {
            C1467b0.m21713e(FeedBackFragment.this.f13691b, th.getMessage());
            FeedBackFragment.this.f23601m = false;
        }

        @Override // p481l.p482a.p483a.AbstractC8146f
        /* renamed from: b */
        public void mo211b() {
        }

        @Override // p481l.p482a.p483a.AbstractC8146f
        /* renamed from: c */
        public void mo210c(File file) {
            C7926z.C7929c m740c = C7926z.C7929c.m740c("pic", file.getName(), AbstractC7656d0.m1750c(C7924y.m753g("multipart/form-data"), file));
            C5594i.m7839b().m7954K(C7926z.C7929c.m741b("feedback_type", this.f23604a.getId()), C7926z.C7929c.m741b("content", this.f23605b), m740c).m2583k(C1493w.m21633g(FeedBackFragment.this)).mo2505d(new C5709a(FeedBackFragment.this.getActivity(), true));
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.FeedBackFragment$d */
    /* loaded from: classes.dex */
    public class C5710d implements C3476p.AbstractC3478b {

        /* renamed from: com.limit.cache.ui.fragment.FeedBackFragment$d$a */
        /* loaded from: classes.dex */
        class C5711a extends AbstractC3139b {
            C5711a() {
                C5710d.this = r1;
            }

            @Override // p063c.p221k.p222a.p224l.AbstractC3139b
            /* renamed from: a */
            public void mo5632a(ArrayList<C3148c> arrayList, boolean z) {
                FeedBackFragment.this.f23599k = arrayList.get(0).f13121a;
                FeedBackFragment.this.f23600l = arrayList.get(0).f13123c;
                FeedBackFragment.this.f23594f.setVisibility(0);
                ComponentCallbacks2C3509c.m15083u(ApplicationC5437b.f23061h).mo8361t(FeedBackFragment.this.f23599k).mo8397h().mo8408c0(R.drawable.publish_add_img).m14929B0(FeedBackFragment.this.f23594f);
            }
        }

        C5710d() {
            FeedBackFragment.this = r1;
        }

        @Override // com.blankj.utilcode.util.C3476p.AbstractC3478b
        /* renamed from: a */
        public void mo5629a(List<String> list) {
            C3128b.m16053a(FeedBackFragment.this.f13691b, true, C1484o.m21662e()).m16063j(1).m16061l(false).m16062k("com.wr.h1812e6ae8aa74cd2b6ebff763a677839.fileProvider").m16060m(false).m16064i(false).m16056q(new C5711a());
        }

        @Override // com.blankj.utilcode.util.C3476p.AbstractC3478b
        /* renamed from: b */
        public void mo5628b(List<String> list, List<String> list2) {
            C1467b0.m21713e(FeedBackFragment.this.f13691b, "请打开相机和存储权限");
        }
    }

    @SuppressLint({"CheckResult"})
    /* renamed from: W */
    private void m7554W() {
        C3476p.m15173x("CAMERA").m15183n(new C5710d()).m15171z();
    }

    /* renamed from: X */
    private void m7553X() {
        FeedBackType feedBackType;
        Context context;
        int i;
        String string;
        if (this.f23593e.getText().toString().length() < 10) {
            context = this.f13691b;
            string = "请输入10-100字符";
        } else {
            if (C1465a0.m21730a(this.f23593e.getText().toString())) {
                context = this.f13691b;
                i = R.string.input_contains_emoji;
            } else {
                FeedBackTypeAdapter feedBackTypeAdapter = this.f23598j;
                if (feedBackTypeAdapter != null) {
                    Iterator<FeedBackType> it = feedBackTypeAdapter.getData().iterator();
                    while (it.hasNext()) {
                        feedBackType = it.next();
                        if (feedBackType.isSelected()) {
                            break;
                        }
                    }
                }
                feedBackType = null;
                if (feedBackType != null) {
                    String trim = this.f23593e.getText().toString().trim();
                    if (trim == null || trim.isEmpty()) {
                        trim = " ";
                    }
                    this.f23601m = true;
                    if (this.f23599k == null) {
                        C5594i.m7839b().m7921a0(feedBackType.getId(), trim).m2583k(C1493w.m21633g(this)).mo2505d(new C5707b(getActivity(), true));
                        return;
                    } else {
                        C8142e.m227j(getActivity()).m217j(this.f23600l).m219h(100).m215l(false).m216k(new C5708c(feedBackType, trim)).m218i();
                        return;
                    }
                }
                context = ApplicationC5437b.f23061h;
                i = R.string.choose_type;
            }
            string = getString(i);
        }
        C1467b0.m21713e(context, string);
    }

    /* renamed from: Y */
    private void m7552Y() {
        C5594i.m7839b().m7972B().m2583k(C1493w.m21633g(this)).mo2505d(new C5706a(getActivity(), false));
    }

    /* renamed from: Z */
    private void m7551Z() {
        this.f23597i.setOnClickListener(this);
        this.f23594f.setOnClickListener(this);
        this.f23595g.setOnClickListener(this);
    }

    /* renamed from: a0 */
    private void m7550a0() {
        this.f23592d = (RecyclerView) this.f23591c.findViewById(R.id.recyclerview);
        this.f23593e = (EditText) this.f23591c.findViewById(R.id.et_feedback);
        this.f23594f = (ImageView) this.f23591c.findViewById(R.id.iv_img);
        this.f23596h = (LinearLayout) this.f23591c.findViewById(R.id.ll_picker);
        this.f23597i = (Button) this.f23591c.findViewById(R.id.bt_submit);
        this.f23595g = (FrameLayout) this.f23591c.findViewById(R.id.flPicker);
    }

    /* renamed from: b0 */
    public static BaseFragment m7549b0() {
        return new FeedBackFragment();
    }

    /* renamed from: c0 */
    public /* synthetic */ void m7547d0(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        List<FeedBackType> data = this.f23598j.getData();
        for (int i2 = 0; i2 < data.size(); i2++) {
            FeedBackType feedBackType = data.get(i2);
            if (i2 == i) {
                feedBackType.setSelected(!feedBackType.isSelected());
            } else {
                feedBackType.setSelected(false);
            }
        }
        this.f23598j.notifyDataSetChanged();
    }

    /* renamed from: e0 */
    public void m7546e0() {
        C1467b0.m21713e(ApplicationC5437b.f23061h, getString(R.string.feedback_success));
        this.f23599k = null;
        FeedBackTypeAdapter feedBackTypeAdapter = this.f23598j;
        if (feedBackTypeAdapter != null) {
            for (FeedBackType feedBackType : feedBackTypeAdapter.getData()) {
                feedBackType.setSelected(false);
            }
            this.f23598j.notifyDataSetChanged();
        }
        this.f23601m = false;
        this.f23593e.setText("");
        this.f23594f.setVisibility(8);
        this.f23596h.setVisibility(0);
        C8162c.m177c().m168l(new C5494r());
    }

    /* renamed from: f0 */
    public void m7545f0(List<FeedBackType> list) {
        this.f23592d.setLayoutManager(new GridLayoutManager(getActivity(), 4));
        FeedBackTypeAdapter feedBackTypeAdapter = new FeedBackTypeAdapter(R.layout.item_feedback_type, list);
        this.f23598j = feedBackTypeAdapter;
        this.f23592d.setAdapter(feedBackTypeAdapter);
        this.f23598j.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.fragment.c
            {
                FeedBackFragment.this = this;
            }

            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                FeedBackFragment.this.m7547d0(baseQuickAdapter, view, i);
            }
        });
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (!C3412i.m15482a()) {
            return;
        }
        int id = view.getId();
        if (id == R.id.bt_submit) {
            if (this.f23601m) {
                return;
            }
            m7553X();
        } else if (id != R.id.flPicker && id != R.id.iv_img) {
        } else {
            m7554W();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.fragment_feedback, viewGroup, false);
        this.f23591c = inflate;
        return inflate;
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        m7550a0();
        m7551Z();
        m7552Y();
    }
}
