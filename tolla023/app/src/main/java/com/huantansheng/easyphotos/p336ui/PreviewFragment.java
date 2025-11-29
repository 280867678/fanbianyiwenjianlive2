package com.huantansheng.easyphotos.p336ui;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.huantansheng.easyphotos.p336ui.p337a.C5271d;
import p063c.p221k.p222a.C3132f;
import p063c.p221k.p222a.C3134h;

/* renamed from: com.huantansheng.easyphotos.ui.PreviewFragment */
/* loaded from: classes.dex */
public class PreviewFragment extends Fragment implements C5271d.AbstractC5273b {

    /* renamed from: a */
    private AbstractC5239a f20259a;

    /* renamed from: b */
    private RecyclerView f20260b;

    /* renamed from: c */
    private C5271d f20261c;

    /* renamed from: com.huantansheng.easyphotos.ui.PreviewFragment$a */
    /* loaded from: classes.dex */
    public interface AbstractC5239a {
        /* renamed from: D */
        void mo8927D(int i);
    }

    /* renamed from: L */
    public void m8929L() {
        this.f20261c.notifyDataSetChanged();
    }

    /* renamed from: M */
    public void m8928M(int i) {
        this.f20261c.m8846d(i);
        if (i != -1) {
            this.f20260b.m24726u1(i);
        }
    }

    @Override // com.huantansheng.easyphotos.p336ui.p337a.C5271d.AbstractC5273b
    /* renamed from: b */
    public void mo8845b(int i) {
        this.f20259a.mo8927D(i);
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        if (context instanceof AbstractC5239a) {
            this.f20259a = (AbstractC5239a) context;
            return;
        }
        throw new RuntimeException(context.toString() + " must implement OnPreviewFragmentClickListener");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(C3134h.f12988e, viewGroup, false);
        this.f20260b = (RecyclerView) inflate.findViewById(C3132f.f12939c0);
        this.f20261c = new C5271d(getActivity(), this);
        this.f20260b.setLayoutManager(new LinearLayoutManager(getActivity(), 0, false));
        this.f20260b.setAdapter(this.f20261c);
        return inflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.f20259a = null;
    }
}
