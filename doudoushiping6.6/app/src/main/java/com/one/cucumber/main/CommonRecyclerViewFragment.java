package com.one.cucumber.main;

import android.app.Fragment;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.one.cucumber.C8607R;
import com.one.cucumber.entity.Mov;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class CommonRecyclerViewFragment extends Fragment {

    /* renamed from: a */
    private CommonRecyclerViewAdapter f30262a;

    /* renamed from: a */
    public static CommonRecyclerViewFragment m41135a() {
        Bundle bundle = new Bundle();
        CommonRecyclerViewFragment commonRecyclerViewFragment = new CommonRecyclerViewFragment();
        commonRecyclerViewFragment.setArguments(bundle);
        return commonRecyclerViewFragment;
    }

    @Override // android.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 10; i++) {
            Mov mov = new Mov();
            mov.setMovName(i + "");
            arrayList.add(mov);
        }
        this.f30262a = new CommonRecyclerViewAdapter(C8607R.C8611layout.item_grid_view, arrayList);
        return layoutInflater.inflate(C8607R.C8611layout.fragment_common_recyclerview, viewGroup, false);
    }
}
