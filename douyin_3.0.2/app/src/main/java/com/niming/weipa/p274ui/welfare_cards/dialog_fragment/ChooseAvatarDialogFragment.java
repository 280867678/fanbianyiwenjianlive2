package com.niming.weipa.p274ui.welfare_cards.dialog_fragment;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.ConvertUtils;
import com.lili.dwalulu.R;
import com.niming.baseadapter.BaseAdapter;
import com.niming.framework.base.BaseDialogFragment;
import com.niming.weipa.model.AvatarModel;
import com.niming.weipa.model.VideoDetails;
import com.niming.weipa.p274ui.welfare_cards.p286a.ChooseAvatarAdapter;
import com.niming.weipa.utils.AvatarUtils;
import com.niming.weipa.widget.SpaceViewItemLine;
import java.util.ArrayList;

/* renamed from: com.niming.weipa.ui.welfare_cards.dialog_fragment.ChooseAvatarDialogFragment */
/* loaded from: classes2.dex */
public class ChooseAvatarDialogFragment extends BaseDialogFragment {

    /* renamed from: b */
    AbstractC5455b f28925b;

    /* renamed from: c */
    private RecyclerView f28926c;

    /* renamed from: d */
    private TextView f28927d;

    /* renamed from: e */
    private TextView f28928e;

    /* renamed from: f */
    private ArrayList<AvatarModel> f28929f = new ArrayList<>();

    /* renamed from: g */
    private boolean f28930g;

    /* renamed from: h */
    private boolean f28931h;

    /* renamed from: i */
    private float f28932i;

    /* renamed from: j */
    private int f28933j;

    /* renamed from: com.niming.weipa.ui.welfare_cards.dialog_fragment.ChooseAvatarDialogFragment$b */
    /* loaded from: classes2.dex */
    public interface AbstractC5455b {
        /* renamed from: a */
        void mo6633a(int i);
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: c */
    public int mo6226c() {
        return 17;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: h */
    protected int mo6222h() {
        return R.layout.dialog_fragment_choose_dialog;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static ChooseAvatarDialogFragment m6646b(C5454a aVar) {
        Bundle bundle = new Bundle();
        bundle.putFloat("dimamount", aVar.f28941d);
        bundle.putBoolean("isCancelableOutside", aVar.f28939b);
        bundle.putBoolean("isCancelable", aVar.f28938a);
        ChooseAvatarDialogFragment chooseAvatarDialogFragment = new ChooseAvatarDialogFragment();
        chooseAvatarDialogFragment.setArguments(bundle);
        return chooseAvatarDialogFragment;
    }

    /* renamed from: c */
    public void m6644c(Activity activity) {
        if (activity instanceof FragmentActivity) {
            show(((FragmentActivity) activity).getSupportFragmentManager(), getClass().getSimpleName());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    public void mo6231a(Bundle bundle) {
        super.mo6231a(bundle);
        if (bundle != null) {
            this.f28931h = bundle.getBoolean("isCancelableOutside", true);
            this.f28930g = bundle.getBoolean("isCancelable", true);
            this.f28932i = bundle.getFloat("dimamount", 0.5f);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    public boolean mo6232a() {
        return this.f28930g;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: g */
    public boolean mo6223g() {
        return this.f28931h;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: d */
    public float mo6224d() {
        return this.f28932i;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    protected void mo6230a(View view) {
        this.f28926c = (RecyclerView) view.findViewById(R.id.recyclerView);
        this.f28927d = (TextView) view.findViewById(R.id.tvCancel);
        this.f28928e = (TextView) view.findViewById(R.id.tvMakeSure);
        m6643i();
        this.f28927d.setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.ui.welfare_cards.dialog_fragment.ChooseAvatarDialogFragment.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                ChooseAvatarDialogFragment.this.dismissAllowingStateLoss();
            }
        });
        this.f28928e.setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.ui.welfare_cards.dialog_fragment.ChooseAvatarDialogFragment.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (ChooseAvatarDialogFragment.this.f28925b != null) {
                    ChooseAvatarDialogFragment.this.f28925b.mo6633a(ChooseAvatarDialogFragment.this.f28933j);
                }
                ChooseAvatarDialogFragment.this.dismissAllowingStateLoss();
            }
        });
    }

    /* renamed from: i */
    private void m6643i() {
        SpaceViewItemLine cVar = new SpaceViewItemLine(ConvertUtils.m26054a(20.0f));
        cVar.m6141a(false);
        cVar.m6140b(false);
        this.f28926c.m32970a(cVar);
        this.f28926c.setLayoutManager(new GridLayoutManager(getContext(), 3));
        final ChooseAvatarAdapter aVar = new ChooseAvatarAdapter(getContext());
        this.f28926c.setAdapter(aVar);
        aVar.setOnItemClickListener(new BaseAdapter.AbstractC4722a() { // from class: com.niming.weipa.ui.welfare_cards.dialog_fragment.ChooseAvatarDialogFragment.3
            @Override // com.niming.baseadapter.BaseAdapter.AbstractC4722a
            /* renamed from: a */
            public void mo6642a(int i, int i2, int i3) {
                int i4 = 0;
                while (i4 < ChooseAvatarDialogFragment.this.f28929f.size()) {
                    ((AvatarModel) ChooseAvatarDialogFragment.this.f28929f.get(i4)).setSelected(i4 == i);
                    i4++;
                }
                ChooseAvatarDialogFragment.this.f28933j = i;
                aVar.notifyDataSetChanged();
            }
        });
        ArrayList<Integer> a = AvatarUtils.f29111a.m6486a().m6489a();
        for (int i = 0; i < a.size(); i++) {
            this.f28929f.add(new AvatarModel(a.get(i).intValue()));
        }
        aVar.replaceAll(this.f28929f);
    }

    /* renamed from: a */
    public ChooseAvatarDialogFragment m6649a(AbstractC5455b bVar) {
        this.f28925b = bVar;
        return this;
    }

    /* renamed from: com.niming.weipa.ui.welfare_cards.dialog_fragment.ChooseAvatarDialogFragment$a */
    /* loaded from: classes2.dex */
    public static class C5454a {

        /* renamed from: c */
        private VideoDetails f28940c;

        /* renamed from: a */
        private boolean f28938a = true;

        /* renamed from: b */
        private boolean f28939b = true;

        /* renamed from: d */
        private float f28941d = 0.5f;

        /* renamed from: a */
        public C5454a m6639a(VideoDetails videoDetails) {
            this.f28940c = videoDetails;
            return this;
        }

        /* renamed from: a */
        public C5454a m6637a(boolean z) {
            this.f28938a = z;
            return this;
        }

        /* renamed from: b */
        public C5454a m6635b(boolean z) {
            this.f28939b = z;
            return this;
        }

        /* renamed from: a */
        public C5454a m6640a(float f) {
            this.f28941d = f;
            return this;
        }

        /* renamed from: a */
        public ChooseAvatarDialogFragment m6641a() {
            return ChooseAvatarDialogFragment.m6646b(this);
        }
    }
}
