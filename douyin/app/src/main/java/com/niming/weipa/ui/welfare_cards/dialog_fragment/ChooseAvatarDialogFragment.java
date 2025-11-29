package com.niming.weipa.ui.welfare_cards.dialog_fragment;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.t;
import com.niming.baseadapter.a;
import com.niming.framework.base.BaseDialogFragment;
import com.niming.weipa.model.AvatarModel;
import com.niming.weipa.model.VideoDetails;
import com.niming.weipa.widget.f;
import com.wechat.zeroone_twenty_five_0125.R;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public class ChooseAvatarDialogFragment extends BaseDialogFragment {
    private RecyclerView q0;
    private TextView r0;
    private TextView s0;
    private ArrayList<AvatarModel> t0 = new ArrayList<>();
    private boolean u0;
    private boolean v0;
    private float w0;
    private int x0;
    e y0;

    /* loaded from: classes2.dex */
    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ChooseAvatarDialogFragment.this.dismissAllowingStateLoss();
        }
    }

    /* loaded from: classes2.dex */
    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ChooseAvatarDialogFragment chooseAvatarDialogFragment = ChooseAvatarDialogFragment.this;
            e eVar = chooseAvatarDialogFragment.y0;
            if (eVar != null) {
                eVar.a(chooseAvatarDialogFragment.x0);
            }
            ChooseAvatarDialogFragment.this.dismissAllowingStateLoss();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class c implements a.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.niming.weipa.ui.welfare_cards.a.a f9239a;

        c(com.niming.weipa.ui.welfare_cards.a.a aVar) {
            this.f9239a = aVar;
        }

        @Override // com.niming.baseadapter.a.b
        public void a(int i, int i2, int i3) {
            int i4 = 0;
            while (i4 < ChooseAvatarDialogFragment.this.t0.size()) {
                ((AvatarModel) ChooseAvatarDialogFragment.this.t0.get(i4)).setSelected(i4 == i);
                i4++;
            }
            ChooseAvatarDialogFragment.this.x0 = i;
            this.f9239a.notifyDataSetChanged();
        }
    }

    /* loaded from: classes2.dex */
    public static class d {

        /* renamed from: c  reason: collision with root package name */
        private VideoDetails f9243c;

        /* renamed from: a  reason: collision with root package name */
        private boolean f9241a = true;

        /* renamed from: b  reason: collision with root package name */
        private boolean f9242b = true;

        /* renamed from: d  reason: collision with root package name */
        private float f9244d = 0.5f;

        public d a(VideoDetails videoDetails) {
            this.f9243c = videoDetails;
            return this;
        }

        public d b(boolean z) {
            this.f9242b = z;
            return this;
        }

        public d a(boolean z) {
            this.f9241a = z;
            return this;
        }

        public d a(float f) {
            this.f9244d = f;
            return this;
        }

        public ChooseAvatarDialogFragment a() {
            return ChooseAvatarDialogFragment.b(this);
        }
    }

    /* loaded from: classes2.dex */
    public interface e {
        void a(int i);
    }

    private void o() {
        f fVar = new f(t.a(20.0f));
        fVar.b(false);
        fVar.d(false);
        this.q0.addItemDecoration(fVar);
        this.q0.setLayoutManager(new GridLayoutManager(getContext(), 3));
        com.niming.weipa.ui.welfare_cards.a.a aVar = new com.niming.weipa.ui.welfare_cards.a.a(getContext());
        this.q0.setAdapter(aVar);
        aVar.setOnItemClickListener(new c(aVar));
        ArrayList<Integer> a2 = com.niming.weipa.utils.c.f9289c.a().a();
        for (int i = 0; i < a2.size(); i++) {
            this.t0.add(new AvatarModel(a2.get(i).intValue()));
        }
        aVar.replaceAll(this.t0);
    }

    public void c(Activity activity) {
        if (activity instanceof FragmentActivity) {
            show(((FragmentActivity) activity).getSupportFragmentManager(), ChooseAvatarDialogFragment.class.getSimpleName());
        }
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    protected int getViewRes() {
        return R.layout.dialog_fragment_choose_dialog;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    public float j() {
        return this.w0;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    public int k() {
        return 17;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    public boolean l() {
        return this.u0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    public boolean n() {
        return this.v0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static ChooseAvatarDialogFragment b(d dVar) {
        Bundle bundle = new Bundle();
        bundle.putFloat("dimamount", dVar.f9244d);
        bundle.putBoolean("isCancelableOutside", dVar.f9242b);
        bundle.putBoolean("isCancelable", dVar.f9241a);
        ChooseAvatarDialogFragment chooseAvatarDialogFragment = new ChooseAvatarDialogFragment();
        chooseAvatarDialogFragment.setArguments(bundle);
        return chooseAvatarDialogFragment;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    public void a(Bundle bundle) {
        super.a(bundle);
        if (bundle != null) {
            this.v0 = bundle.getBoolean("isCancelableOutside", true);
            this.u0 = bundle.getBoolean("isCancelable", true);
            this.w0 = bundle.getFloat("dimamount", 0.5f);
        }
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    protected void a(View view) {
        this.q0 = (RecyclerView) view.findViewById(R.id.recyclerView);
        this.r0 = (TextView) view.findViewById(R.id.tvCancel);
        this.s0 = (TextView) view.findViewById(R.id.tvMakeSure);
        o();
        this.r0.setOnClickListener(new a());
        this.s0.setOnClickListener(new b());
    }

    public ChooseAvatarDialogFragment a(e eVar) {
        this.y0 = eVar;
        return this;
    }
}
