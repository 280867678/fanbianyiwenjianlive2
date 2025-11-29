package com.niming.weipa.p298ui.welfare_cards.dialog_fragment;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.ConvertUtils;
import com.niming.baseadapter.BaseAdapter;
import com.niming.framework.base.BaseDialogFragment;
import com.niming.weipa.model.AvatarModel;
import com.niming.weipa.model.VideoDetails;
import com.niming.weipa.p298ui.welfare_cards.p314a.ChooseAvatarAdapter;
import com.niming.weipa.utils.AvatarUtils;
import com.niming.weipa.widget.SpaceViewItemLine;
import com.wechat.gogogo_0423.R;
import java.util.ArrayList;

/* renamed from: com.niming.weipa.ui.welfare_cards.dialog_fragment.ChooseAvatarDialogFragment */
/* loaded from: classes2.dex */
public class ChooseAvatarDialogFragment extends BaseDialogFragment {

    /* renamed from: a */
    AbstractC6491b f32411a;

    /* renamed from: b */
    private RecyclerView f32412b;

    /* renamed from: d */
    private TextView f32413d;

    /* renamed from: e */
    private TextView f32414e;

    /* renamed from: f */
    private ArrayList<AvatarModel> f32415f = new ArrayList<>();

    /* renamed from: g */
    private boolean f32416g;

    /* renamed from: h */
    private boolean f32417h;

    /* renamed from: i */
    private float f32418i;

    /* renamed from: j */
    private int f32419j;

    /* renamed from: com.niming.weipa.ui.welfare_cards.dialog_fragment.ChooseAvatarDialogFragment$b */
    /* loaded from: classes2.dex */
    public interface AbstractC6491b {
        /* renamed from: a */
        void mo6809a(int i);
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: d */
    public int mo6177d() {
        return 17;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: f */
    protected int mo6175f() {
        return R.layout.dialog_fragment_choose_dialog;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static ChooseAvatarDialogFragment m6821b(C6490a aVar) {
        Bundle bundle = new Bundle();
        bundle.putFloat("dimamount", aVar.f32427d);
        bundle.putBoolean("isCancelableOutside", aVar.f32425b);
        bundle.putBoolean("isCancelable", aVar.f32424a);
        ChooseAvatarDialogFragment chooseAvatarDialogFragment = new ChooseAvatarDialogFragment();
        chooseAvatarDialogFragment.setArguments(bundle);
        return chooseAvatarDialogFragment;
    }

    /* renamed from: a */
    public void m6826a(Activity activity) {
        if (activity instanceof FragmentActivity) {
            show(((FragmentActivity) activity).getSupportFragmentManager(), getClass().getSimpleName());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    public void mo6184a(Bundle bundle) {
        super.mo6184a(bundle);
        if (bundle != null) {
            this.f32417h = bundle.getBoolean("isCancelableOutside", true);
            this.f32416g = bundle.getBoolean("isCancelable", true);
            this.f32418i = bundle.getFloat("dimamount", 0.5f);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    public boolean mo6186a() {
        return this.f32416g;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: b */
    public boolean mo6180b() {
        return this.f32417h;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: c */
    public float mo6178c() {
        return this.f32418i;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    protected void mo6183a(View view) {
        this.f32412b = (RecyclerView) view.findViewById(R.id.recyclerView);
        this.f32413d = (TextView) view.findViewById(R.id.tvCancel);
        this.f32414e = (TextView) view.findViewById(R.id.tvMakeSure);
        m6819e();
        this.f32413d.setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.ui.welfare_cards.dialog_fragment.ChooseAvatarDialogFragment.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                ChooseAvatarDialogFragment.this.dismissAllowingStateLoss();
            }
        });
        this.f32414e.setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.ui.welfare_cards.dialog_fragment.ChooseAvatarDialogFragment.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (ChooseAvatarDialogFragment.this.f32411a != null) {
                    ChooseAvatarDialogFragment.this.f32411a.mo6809a(ChooseAvatarDialogFragment.this.f32419j);
                }
                ChooseAvatarDialogFragment.this.dismissAllowingStateLoss();
            }
        });
    }

    /* renamed from: e */
    private void m6819e() {
        SpaceViewItemLine fVar = new SpaceViewItemLine(ConvertUtils.m29091a(20.0f));
        fVar.m6066a(false);
        fVar.m6065b(false);
        this.f32412b.addItemDecoration(fVar);
        this.f32412b.setLayoutManager(new GridLayoutManager(getContext(), 3));
        final ChooseAvatarAdapter aVar = new ChooseAvatarAdapter(getContext());
        this.f32412b.setAdapter(aVar);
        aVar.setOnItemClickListener(new BaseAdapter.AbstractC5107a() { // from class: com.niming.weipa.ui.welfare_cards.dialog_fragment.ChooseAvatarDialogFragment.3
            @Override // com.niming.baseadapter.BaseAdapter.AbstractC5107a
            /* renamed from: a */
            public void mo6818a(int i, int i2, int i3) {
                int i4 = 0;
                while (i4 < ChooseAvatarDialogFragment.this.f32415f.size()) {
                    ((AvatarModel) ChooseAvatarDialogFragment.this.f32415f.get(i4)).setSelected(i4 == i);
                    i4++;
                }
                ChooseAvatarDialogFragment.this.f32419j = i;
                aVar.notifyDataSetChanged();
            }
        });
        ArrayList<Integer> a = AvatarUtils.f32633a.m6596a().m6599a();
        for (int i = 0; i < a.size(); i++) {
            this.f32415f.add(new AvatarModel(a.get(i).intValue()));
        }
        aVar.replaceAll(this.f32415f);
    }

    /* renamed from: a */
    public ChooseAvatarDialogFragment m6824a(AbstractC6491b bVar) {
        this.f32411a = bVar;
        return this;
    }

    /* renamed from: com.niming.weipa.ui.welfare_cards.dialog_fragment.ChooseAvatarDialogFragment$a */
    /* loaded from: classes2.dex */
    public static class C6490a {

        /* renamed from: c */
        private VideoDetails f32426c;

        /* renamed from: a */
        private boolean f32424a = true;

        /* renamed from: b */
        private boolean f32425b = true;

        /* renamed from: d */
        private float f32427d = 0.5f;

        /* renamed from: a */
        public C6490a m6815a(VideoDetails videoDetails) {
            this.f32426c = videoDetails;
            return this;
        }

        /* renamed from: a */
        public C6490a m6813a(boolean z) {
            this.f32424a = z;
            return this;
        }

        /* renamed from: b */
        public C6490a m6811b(boolean z) {
            this.f32425b = z;
            return this;
        }

        /* renamed from: a */
        public C6490a m6816a(float f) {
            this.f32427d = f;
            return this;
        }

        /* renamed from: a */
        public ChooseAvatarDialogFragment m6817a() {
            return ChooseAvatarDialogFragment.m6821b(this);
        }
    }
}
