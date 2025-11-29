package com.blmvl.blvl.fragment;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.blmvl.blvl.activity.TagVideoActivity;
import com.blmvl.blvl.fragment.SortTagFragment;
import com.comod.baselib.fragment.AbsLazyFragment;
import com.comod.baselib.view.flow.AutoFlowLayout;
import java.util.ArrayList;
import java.util.List;
import p067e.p130f.p131a.p136e.p142d.FlowAdapter;
import us.ceubf.qeqeff.R;

/* loaded from: classes.dex */
public class SortTagFragment extends AbsLazyFragment {

    /* renamed from: e */
    public AutoFlowLayout f1354e;

    /* renamed from: com.blmvl.blvl.fragment.SortTagFragment$a */
    /* loaded from: classes.dex */
    public class C0778a extends FlowAdapter<String> {

        /* renamed from: b */
        public final /* synthetic */ List f1355b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0778a(List list, List list2) {
            super(list);
            this.f1355b = list2;
        }

        @Override // p067e.p130f.p131a.p136e.p142d.FlowAdapter
        /* renamed from: a */
        public View mo9017a(int i) {
            try {
                if (!TextUtils.isEmpty(((String) this.f1355b.get(i)).trim())) {
                    View inflate = LayoutInflater.from(SortTagFragment.this.getContext()).inflate(R.layout.item_bg_sort_tag, (ViewGroup) null, false);
                    ((TextView) inflate.findViewById(R.id.text_tag)).setText(String.format("%s", ((String) this.f1355b.get(i)).trim()));
                    return inflate;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            return null;
        }
    }

    /* renamed from: a */
    public static SortTagFragment m20305a(ArrayList<String> arrayList) {
        SortTagFragment sortTagFragment = new SortTagFragment();
        Bundle bundle = new Bundle();
        bundle.putStringArrayList("key_list_data", arrayList);
        sortTagFragment.setArguments(bundle);
        return sortTagFragment;
    }

    /* renamed from: b */
    public final void m20302b(final List<String> list) {
        try {
            this.f1354e.m20028a();
            this.f1354e.setAdapter(new C0778a(list, list));
            this.f1354e.setOnItemClickListener(new AutoFlowLayout.AbstractC0912c() { // from class: e.c.a.g.x
                @Override // com.comod.baselib.view.flow.AutoFlowLayout.AbstractC0912c
                /* renamed from: a */
                public final void mo9803a(int i, View view) {
                    SortTagFragment.this.m20304a(list, i, view);
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void initView(View view) {
        Bundle arguments = getArguments();
        if (arguments != null) {
            ArrayList<String> stringArrayList = arguments.getStringArrayList("key_list_data");
            m20303b(view);
            m20302b(stringArrayList);
        }
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void onLazyLoad() {
    }

    @Override // com.comod.baselib.fragment.AbsFragment
    /* renamed from: r */
    public int mo20158r() {
        return R.layout.fragment_sort_tag;
    }

    /* renamed from: a */
    public /* synthetic */ void m20304a(List list, int i, View view) {
        try {
            if (i < list.size()) {
                TagVideoActivity.m20797a(getContext(), (String) list.get(i));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: b */
    public final void m20303b(View view) {
        this.f1354e = (AutoFlowLayout) view.findViewById(R.id.layout_tags);
    }
}
